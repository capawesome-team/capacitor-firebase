package io.capawesome.capacitorjs.plugins.firebase.authentication.classes.results;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.getcapacitor.JSObject;
import com.google.firebase.auth.AdditionalUserInfo;
import com.google.firebase.auth.AuthCredential;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseUser;
import io.capawesome.capacitorjs.plugins.firebase.authentication.FirebaseAuthenticationHelper;
import io.capawesome.capacitorjs.plugins.firebase.authentication.interfaces.Result;

public class SignInResult implements Result {

    @Nullable
    private FirebaseUser user;

    @Nullable
    private AuthCredential credential;

    @Nullable
    private AdditionalUserInfo additionalUserInfo;

    @Nullable
    private String nonce;

    @Nullable
    private String idToken;

    @Nullable
    private String accessToken;

    @Nullable
    private String serverAuthCode;

    public SignInResult(@NonNull AuthCredential credential) {
        this.credential = credential;
    }

    public SignInResult(@NonNull AuthResult authResult) {
        setAuthResult(authResult);
    }

    public SignInResult(@NonNull AuthResult authResult, @Nullable String nonce) {
        this(authResult);
        this.nonce = nonce;
    }

    public SignInResult(@Nullable FirebaseUser user, @Nullable AuthCredential credential, @Nullable AdditionalUserInfo additionalUserInfo) {
        this.user = user;
        this.credential = credential;
        this.additionalUserInfo = additionalUserInfo;
    }

    @Nullable
    public FirebaseUser getUser() {
        return user;
    }

    @Nullable
    public AuthCredential getCredential() {
        return credential;
    }

    @Nullable
    public AdditionalUserInfo getAdditionalUserInfo() {
        return additionalUserInfo;
    }

    public void setAccessToken(@Nullable String accessToken) {
        this.accessToken = accessToken;
    }

    public void setAuthResult(@NonNull AuthResult authResult) {
        this.user = authResult.getUser();
        this.credential = authResult.getCredential();
        this.additionalUserInfo = authResult.getAdditionalUserInfo();
    }

    public void setIdToken(@Nullable String idToken) {
        this.idToken = idToken;
    }

    public void setServerAuthCode(@Nullable String serverAuthCode) {
        this.serverAuthCode = serverAuthCode;
    }

    @Override
    @NonNull
    public JSObject toJSObject() {
        return FirebaseAuthenticationHelper.createSignInResult(
            this.user,
            this.credential,
            this.idToken,
            this.nonce,
            this.accessToken,
            this.serverAuthCode,
            this.additionalUserInfo
        );
    }
}
