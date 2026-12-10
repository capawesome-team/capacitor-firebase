package io.capawesome.capacitorjs.plugins.firebase.authentication.handlers;

import androidx.annotation.NonNull;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.OAuthProvider;
import io.capawesome.capacitorjs.plugins.firebase.authentication.FirebaseAuthentication;
import io.capawesome.capacitorjs.plugins.firebase.authentication.FirebaseAuthenticationHelper.ProviderId;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.CustomExceptions;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.options.SignInWithOAuthOptions;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.results.SignInResult;
import io.capawesome.capacitorjs.plugins.firebase.authentication.interfaces.NonEmptyResultCallback;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CodingErrorAction;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.List;

public class AppleAuthProviderHandler {

    @NonNull
    private final FirebaseAuthentication pluginImplementation;

    public AppleAuthProviderHandler(@NonNull FirebaseAuthentication pluginImplementation) {
        this.pluginImplementation = pluginImplementation;
    }

    public void link(@NonNull SignInWithOAuthOptions options, @NonNull NonEmptyResultCallback<SignInResult> callback) {
        OAuthProvider.Builder provider = OAuthProvider.newBuilder(ProviderId.APPLE);
        applySignInOptions(provider, options);
        Task<AuthResult> pendingResultTask = pluginImplementation.getFirebaseAuthInstance().getPendingAuthResult();
        if (pendingResultTask == null) {
            startActivityForLink(provider, callback);
        } else {
            finishActivity(pendingResultTask, callback);
        }
    }

    public void signIn(@NonNull SignInWithOAuthOptions options, @NonNull NonEmptyResultCallback<SignInResult> callback) {
        OAuthProvider.Builder provider = OAuthProvider.newBuilder(ProviderId.APPLE);
        applySignInOptions(provider, options);
        Task<AuthResult> pendingResultTask = pluginImplementation.getFirebaseAuthInstance().getPendingAuthResult();
        if (pendingResultTask == null) {
            startActivityForSignIn(provider, callback);
        } else {
            finishActivity(pendingResultTask, callback);
        }
    }

    private void applySignInOptions(@NonNull OAuthProvider.Builder provider, @NonNull SignInWithOAuthOptions options) {
        provider.addCustomParameters(options.getCustomParameters());
        List<String> scopes = options.getScopes();
        if (scopes != null) {
            provider.setScopes(scopes);
        }
    }

    private void finishActivity(@NonNull Task<AuthResult> pendingResultTask, @NonNull NonEmptyResultCallback<SignInResult> callback) {
        pendingResultTask
            // NEVER bind these listeners to the activity. The Custom Tab stops it, and an activity scoped listener is then removed.
            .addOnSuccessListener(authResult -> callback.success(new SignInResult(authResult)))
            .addOnFailureListener(exception -> callback.error(exception));
    }

    // From https://firebase.google.com/docs/auth/android/apple#advanced_handle_the_sign-in_flow_manually
    private String generateNonce(int length) {
        SecureRandom generator = new SecureRandom();

        CharsetDecoder charsetDecoder = StandardCharsets.US_ASCII.newDecoder();
        charsetDecoder.onUnmappableCharacter(CodingErrorAction.IGNORE);
        charsetDecoder.onMalformedInput(CodingErrorAction.IGNORE);

        byte[] bytes = new byte[length];
        ByteBuffer inBuffer = ByteBuffer.wrap(bytes);
        CharBuffer outBuffer = CharBuffer.allocate(length);
        while (outBuffer.hasRemaining()) {
            generator.nextBytes(bytes);
            inBuffer.rewind();
            charsetDecoder.reset();
            charsetDecoder.decode(inBuffer, outBuffer, false);
        }
        outBuffer.flip();
        return outBuffer.toString();
    }

    private String sha256(String s) throws NoSuchAlgorithmException {
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        byte[] digest = md.digest(s.getBytes());
        StringBuilder hash = new StringBuilder();
        for (byte c : digest) {
            hash.append(String.format("%02x", c));
        }
        return hash.toString();
    }

    private void startActivityForLink(@NonNull OAuthProvider.Builder provider, @NonNull NonEmptyResultCallback<SignInResult> callback) {
        if (!pluginImplementation.isBrowserAvailable()) {
            callback.error(CustomExceptions.NO_BROWSER_AVAILABLE);
            return;
        }
        FirebaseUser user = pluginImplementation.getFirebaseAuthInstance().getCurrentUser();
        if (user == null) {
            callback.error(CustomExceptions.NO_USER_SIGNED_IN);
            return;
        }
        String nonce = generateNonce(32);
        try {
            provider.addCustomParameter("nonce", sha256(nonce));
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
        }
        user.startActivityForLinkWithProvider(pluginImplementation.getPlugin().getActivity(), provider.build())
            // NEVER bind these listeners to the activity. The Custom Tab stops it, and an activity scoped listener is then removed.
            .addOnSuccessListener(authResult -> callback.success(new SignInResult(authResult, nonce)))
            .addOnFailureListener(exception -> callback.error(exception));
    }

    private void startActivityForSignIn(@NonNull OAuthProvider.Builder provider, @NonNull NonEmptyResultCallback<SignInResult> callback) {
        if (!pluginImplementation.isBrowserAvailable()) {
            callback.error(CustomExceptions.NO_BROWSER_AVAILABLE);
            return;
        }
        String nonce = generateNonce(32);
        try {
            provider.addCustomParameter("nonce", sha256(nonce));
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
        }
        pluginImplementation
            .getFirebaseAuthInstance()
            .startActivityForSignInWithProvider(pluginImplementation.getPlugin().getActivity(), provider.build())
            // NEVER bind these listeners to the activity. The Custom Tab stops it, and an activity scoped listener is then removed.
            .addOnSuccessListener(authResult -> callback.success(new SignInResult(authResult, nonce)))
            .addOnFailureListener(exception -> callback.error(exception));
    }
}
