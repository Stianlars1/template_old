import app_name.utilities.APP_NAME
import app_name.utilities.IMAGE_CHECKMARK_TRANSPARENT

fun verifyEmailHTMLgenerator(firstName: String, ACTIVATION_LINK: String, RESEND_LINK: String): String {

    return """

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8"/>
    <meta name="viewport" content="width=device-width, initial-scale=1.0"/>
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;700&display=swap" rel="stylesheet"/>
    <title>Verify Your $APP_NAME Account</title>
    <style>
        body {
            height: 100%;
            margin: 0;
            padding: 0;
            width: 100%;
            background: #ffffff;
        }
        * {
            font-family: "Inter", sans-serif;
            font-size: 16px;
            line-height: 24px;
        }
        p {
            margin: 0;
            padding: 0;
            color: rgb(0, 0, 0);
        }
        .main {
            max-width: 660px;
            margin: 0 auto;
            background-color: rgb(255, 255, 255);
            padding: 24px;
            display: flex;
            flex-direction: column;
            align-items: flex-start;
            justify-content: flex-start;
            gap: 24px;
        }
        .section {
            display: flex;
            flex-direction: column;
            justify-content: flex-start;
        }
        .logo {
            width: 150px;
            height: auto;
        }
        .verification-image {
            width: 200px;
            height: auto;
            align-self: center;
            margin: 0 auto;
        }
        .verify-button {
            background-color: #000000;
            color: #ffffff;
            padding: 12px 24px;
            text-decoration: none;
            border-radius: 4px;
            align-self: flex-start;
            font-weight: 700;
        }
        .resend-link {
            color: #000000;
            text-decoration: underline;
        }
        .divider {
            min-width: 100%;
            padding: 0 24px;
            background-color: #71717a7f;
            height: 2px;
        }
        .footer-text {
            color: #71717a;
            font-size: 14px;
        }
        @media screen and (max-width: 768px) {
            .main {
                gap: 1rem;
            }
            .logo {
                width: 100px;
            }
            .verification-image {
                width: 150px;
            }
        }
    </style>
</head>
<body>
<div class="main">
    <div class="section">
        <img src="$IMAGE_CHECKMARK_TRANSPARENT" alt="$APP_NAME Logo" class="logo" fetchpriority="high" />
    </div>
    <img class="verification-image" src="$IMAGE_CHECKMARK_TRANSPARENT" alt="Verify Your Account" fetchpriority="high" />
    <div class="section">
        <h1>Verify Your Email</h1>
        <p>
            Hi $firstName, please verify your email address to complete your $APP_NAME account setup.
        </p>
    </div>
    <div class="section">
        <a href="$ACTIVATION_LINK" class="verify-button">Verify Email</a>
    </div>
    <div class="section">
        <p>
            This verification link will expire in 24 hours. If the link has expired, you can
            <a href="$RESEND_LINK" class="resend-link">request a new verification link</a>.
        </p>
    </div>
    <div class="section">
        <p>
            Best regards,<br/>
            The $APP_NAME Team
        </p>
    </div>
    <div class="divider"></div>
    <div class="section">
        <p class="footer-text">
            If you didn't create a $APP_NAME account, please ignore this email.
        </p>
    </div>
</div>
</body>
</html>

        """.trimIndent()
}