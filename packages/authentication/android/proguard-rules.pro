# The plugin brings the Facebook SDK only when the app sets rgcfaIncludeFacebook.
# ALWAYS list every Facebook class the compiled plugin references, also those used without an import.
-dontwarn com.facebook.AccessToken
-dontwarn com.facebook.CallbackManager
-dontwarn com.facebook.CallbackManager$Factory
-dontwarn com.facebook.FacebookCallback
-dontwarn com.facebook.FacebookException
-dontwarn com.facebook.login.LoginManager
-dontwarn com.facebook.login.LoginResult

# The plugin brings the Play Games Services SDK only when the app sets rgcfaIncludePlayGames.
# ALWAYS list every Play Games class the compiled plugin references, also those used without an import.
-dontwarn com.google.android.gms.games.AuthenticationResult
-dontwarn com.google.android.gms.games.GamesSignInClient
-dontwarn com.google.android.gms.games.PlayGames
-dontwarn com.google.android.gms.games.PlayGamesSdk
