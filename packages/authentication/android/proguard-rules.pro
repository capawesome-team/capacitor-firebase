# The plugin brings the Facebook SDK only when the app sets rgcfaIncludeFacebook.
# ALWAYS list every Facebook class the compiled plugin references, also those used without an import.
-dontwarn com.facebook.AccessToken
-dontwarn com.facebook.CallbackManager
-dontwarn com.facebook.CallbackManager$Factory
-dontwarn com.facebook.FacebookCallback
-dontwarn com.facebook.FacebookException
-dontwarn com.facebook.login.LoginManager
-dontwarn com.facebook.login.LoginResult
