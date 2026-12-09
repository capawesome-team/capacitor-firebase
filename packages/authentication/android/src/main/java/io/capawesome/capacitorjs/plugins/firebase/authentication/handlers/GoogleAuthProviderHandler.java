package io.capawesome.capacitorjs.plugins.firebase.authentication.handlers;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.IntentSenderRequest;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.IntentCompat;
import androidx.credentials.ClearCredentialStateRequest;
import androidx.credentials.Credential;
import androidx.credentials.CredentialManager;
import androidx.credentials.CredentialManagerCallback;
import androidx.credentials.GetCredentialRequest;
import androidx.credentials.GetCredentialResponse;
import androidx.credentials.exceptions.ClearCredentialException;
import androidx.credentials.exceptions.GetCredentialCancellationException;
import androidx.credentials.exceptions.GetCredentialException;
import androidx.credentials.exceptions.GetCredentialUnsupportedException;
import androidx.credentials.exceptions.NoCredentialException;
import com.google.android.gms.auth.api.identity.AuthorizationRequest;
import com.google.android.gms.auth.api.identity.AuthorizationResult;
import com.google.android.gms.auth.api.identity.Identity;
import com.google.android.gms.common.api.Scope;
import com.google.android.libraries.identity.googleid.GetSignInWithGoogleOption;
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential;
import com.google.firebase.auth.AuthCredential;
import com.google.firebase.auth.GoogleAuthProvider;
import io.capawesome.capacitorjs.plugins.firebase.authentication.FirebaseAuthentication;
import io.capawesome.capacitorjs.plugins.firebase.authentication.R;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.CustomException;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.CustomExceptions;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.options.SignInWithOAuthOptions;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.results.SignInResult;
import io.capawesome.capacitorjs.plugins.firebase.authentication.interfaces.NonEmptyCallback;
import io.capawesome.capacitorjs.plugins.firebase.authentication.interfaces.NonEmptyResultCallback;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public class GoogleAuthProviderHandler {

    // ALWAYS the exact texts that the Credential Manager reports when the user cancels.
    private static final String[] CREDENTIAL_MANAGER_CANCELLATION_MESSAGES = { "Cancelled by user", "activity is cancelled by the user" };

    private FirebaseAuthentication pluginImplementation;

    @Nullable
    private NonEmptyCallback<AuthorizationResult> pendingAuthorizationCallback;

    public GoogleAuthProviderHandler(FirebaseAuthentication pluginImplementation) {
        this.pluginImplementation = pluginImplementation;
    }

    public void handleAuthorizationActivityResult(@NonNull ActivityResult result) {
        NonEmptyCallback<AuthorizationResult> callback = pendingAuthorizationCallback;
        pendingAuthorizationCallback = null;
        if (callback == null) {
            return;
        }
        try {
            if (result.getResultCode() == Activity.RESULT_OK) {
                Intent intent = result.getData();
                AuthorizationResult authorizationResult = Identity.getAuthorizationClient(
                    pluginImplementation.getPlugin().getActivity()
                ).getAuthorizationResultFromIntent(intent);
                callback.success(authorizationResult);
            } else {
                callback.error(createCanceledResultException(result.getData()));
            }
        } catch (Exception exception) {
            callback.error(exception);
        }
    }

    public void signIn(@NonNull SignInWithOAuthOptions options, @NonNull NonEmptyResultCallback<SignInResult> callback) {
        Executor executor = Executors.newSingleThreadExecutor();
        GetSignInWithGoogleOption googleSignInOption = createSignInWithGoogleOptionBuilder(
            // Your server's client ID, not your Android client ID
            pluginImplementation
                .getPlugin()
                .getContext()
                .getString(R.string.default_web_client_id)
        ).build();
        GetCredentialRequest request = new GetCredentialRequest.Builder().addCredentialOption(googleSignInOption).build();
        CredentialManager credentialManager = CredentialManager.create(pluginImplementation.getPlugin().getActivity());
        credentialManager.getCredentialAsync(
            pluginImplementation.getPlugin().getContext(),
            request,
            null,
            executor,
            new CredentialManagerCallback<GetCredentialResponse, GetCredentialException>() {
                @Override
                public void onResult(GetCredentialResponse response) {
                    handleGetCredentialResult(response, options, callback);
                }

                @Override
                public void onError(@NonNull GetCredentialException exception) {
                    callback.error(convertGetCredentialException(exception));
                }
            }
        );
    }

    public void signOut() {
        ClearCredentialStateRequest request = new ClearCredentialStateRequest();
        Executor executor = Executors.newSingleThreadExecutor();
        CredentialManager credentialManager = CredentialManager.create(pluginImplementation.getPlugin().getActivity());
        credentialManager.clearCredentialStateAsync(
            request,
            null,
            executor,
            new CredentialManagerCallback<Void, ClearCredentialException>() {
                @Override
                public void onResult(Void result) {
                    // No-op
                }

                @Override
                public void onError(@NonNull ClearCredentialException exception) {
                    // No-op
                }
            }
        );
    }

    static GetSignInWithGoogleOption.Builder createSignInWithGoogleOptionBuilder(@NonNull String serverClientId) {
        return new GetSignInWithGoogleOption.Builder(serverClientId);
    }

    private List<Scope> buildScopeList(@Nullable List<String> scopes) {
        List<Scope> scopeList = new ArrayList<>();
        if (scopes != null) {
            for (String scope : scopes) {
                scopeList.add(new Scope(scope));
            }
        }
        return scopeList;
    }

    @NonNull
    private Exception convertGetCredentialException(@NonNull GetCredentialException exception) {
        if (isCanceledByUser(exception)) {
            return CustomExceptions.SIGN_IN_CANCELED;
        }
        if (exception instanceof NoCredentialException) {
            // The message of Credential Manager stays, because it names the cause.
            return new CustomException("CREDENTIAL_NOT_AVAILABLE", exception.getMessage());
        }
        if (exception instanceof GetCredentialUnsupportedException) {
            return CustomExceptions.UNAVAILABLE;
        }
        return exception;
    }

    /** The activity result is also RESULT_CANCELED if the consent screen could not be launched. */
    @NonNull
    private Exception createCanceledResultException(@Nullable Intent data) {
        if (data != null) {
            IntentSender.SendIntentException sendIntentException = IntentCompat.getSerializableExtra(
                data,
                ActivityResultContracts.StartIntentSenderForResult.EXTRA_SEND_INTENT_EXCEPTION,
                IntentSender.SendIntentException.class
            );
            if (sendIntentException != null) {
                return CustomExceptions.CONSENT_SCREEN_LAUNCH_FAILED;
            }
        }
        return CustomExceptions.SIGN_IN_CANCELED;
    }

    private void handleGetCredentialResult(
        @NonNull GetCredentialResponse response,
        @NonNull SignInWithOAuthOptions options,
        @NonNull NonEmptyResultCallback<SignInResult> callback
    ) {
        Credential credential = response.getCredential();
        if (!credential.getType().equals(GoogleIdTokenCredential.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL)) {
            callback.error(CustomExceptions.CREDENTIAL_NOT_GOOGLE_ID_TOKEN);
            return;
        }
        Bundle data = credential.getData();
        GoogleIdTokenCredential googleIdTokenCredential = GoogleIdTokenCredential.createFrom(data);
        String idToken = googleIdTokenCredential.getIdToken();
        AuthCredential authCredential = GoogleAuthProvider.getCredential(idToken, null);
        SignInResult signInResult = new SignInResult(authCredential);
        signInResult.setIdToken(idToken);
        List<Scope> scopes = buildScopeList(options.getScopes());
        if (scopes.isEmpty()) {
            callback.success(signInResult);
            return;
        }
        requestAuthorizationResult(
            scopes,
            new NonEmptyCallback<AuthorizationResult>() {
                @Override
                public void success(@NonNull AuthorizationResult result) {
                    signInResult.setAccessToken(result.getAccessToken());
                    signInResult.setServerAuthCode(result.getServerAuthCode());
                    callback.success(signInResult);
                }

                @Override
                public void error(Exception exception) {
                    callback.error(exception);
                }
            }
        );
    }

    /** Credential Manager also reports failures such as "[16] Account reauth failed." (wrong SHA-1) as a cancellation. */
    private boolean isCanceledByUser(@NonNull GetCredentialException exception) {
        String message = exception.getMessage();
        if (!(exception instanceof GetCredentialCancellationException) || message == null) {
            return false;
        }
        for (String cancellationMessage : CREDENTIAL_MANAGER_CANCELLATION_MESSAGES) {
            if (message.contains(cancellationMessage)) {
                return true;
            }
        }
        return false;
    }

    /** Request access token and server auth code. */
    private void requestAuthorizationResult(@NonNull final List<Scope> scopes, @NonNull NonEmptyCallback<AuthorizationResult> callback) {
        AuthorizationRequest authorizationRequest = AuthorizationRequest.builder()
            .requestOfflineAccess(pluginImplementation.getPlugin().getContext().getString(R.string.default_web_client_id), true)
            .setRequestedScopes(scopes)
            .build();
        Identity.getAuthorizationClient(pluginImplementation.getPlugin().getContext())
            .authorize(authorizationRequest)
            .addOnSuccessListener(authorizationResult -> {
                if (authorizationResult.hasResolution()) {
                    // Access needs to be granted by the user
                    PendingIntent pendingIntent = authorizationResult.getPendingIntent();
                    if (pendingIntent == null) {
                        callback.error(CustomExceptions.CONSENT_SCREEN_LAUNCH_FAILED);
                        return;
                    }
                    IntentSender intentSender = pendingIntent.getIntentSender();
                    IntentSenderRequest intentSenderRequest = new IntentSenderRequest.Builder(intentSender).build();
                    if (pendingAuthorizationCallback != null) {
                        pendingAuthorizationCallback.error(CustomExceptions.SIGN_IN_REPLACED);
                    }
                    pendingAuthorizationCallback = callback;
                    pluginImplementation.googleAuthorizationResultLauncher.launch(intentSenderRequest);
                } else {
                    // Access already granted, continue with user action
                    callback.success(authorizationResult);
                }
            })
            .addOnFailureListener(callback::error);
    }
}
