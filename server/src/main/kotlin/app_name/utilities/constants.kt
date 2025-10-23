package app_name.utilities

val INC_NAME_Full = "Our App";
val INC_NAME = "Our_App";
val INC_NAME_LOWER = INC_NAME.uppercase();
val INC_NAME_UPPER = INC_NAME.lowercase();
val APP_NAME = INC_NAME;
val APP_NAME_LOWERCASE = INC_NAME_LOWER;
val APP_NAME_UPPERCASE = INC_NAME_UPPER;

val DOMAIN = "com";
val DOMAIN_FULL = "$APP_NAME.$DOMAIN";


val postMail = "post@$APP_NAME_LOWERCASE.$DOMAIN"
val POST_EMAIL = "post@$APP_NAME_LOWERCASE.$DOMAIN"
val URL_RESET_PASSWORD = "https://$INC_NAME.$DOMAIN/reset-password?token="
val URL_VERIFICATION = "https://$INC_NAME.$DOMAIN/verify"


// TODO: Update links to https://sonio.fm/<public>...
val OUR_APP_LOGO =
    "https://$DOMAIN_FULL/logo/$APP_NAME.png"

val IMAGE_CHECKMARK = "https://sonio.fm/static/images/checkmark.png" // swap to own
val IMAGE_CHECKMARK_TRANSPARENT = "https://sonio.fm/static/images/checkmark_transparent.svg" // swap to own
