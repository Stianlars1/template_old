import app_name.utilities.APP_NAME
import app_name.utilities.IMAGE_CHECKMARK_TRANSPARENT

fun resetPasswordHTMLgenerator(resetUrl: String): String {

    return """
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <link
            href="https://fonts.googleapis.com/css2?family=Inter:wght@400;700&display=swap"
            rel="stylesheet"
    />

    <title>$APP_NAME Reset Password</title>

    <style>
        body {
            height: 100%;
            margin: 0;
            padding: 0;
            width: 100%;
            background: #ffffff;
        }

        * p {
            font-family: "Inter", sans-serif;
            font-size: 16px;
            line-height: 24px;
        }

        p {
            margin: 0;
            padding: 0;
            color: rgb(0, 0, 0);
        }

        body .main {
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

        body .main .section img {
            width: 250px;
            height: auto;
        }
        body .main .section .reset-button {
            display: block;
            width: fit-content;
            height: auto;

            padding: 0.75rem 1rem;
            background-color: rgb(0, 0, 0);
            color: rgb(255, 255, 255);
            text-align: center;

            border-radius: 50px;

            font-size: 16px;
            font-weight: normal;
            font-style: normal;
            padding: 15px 28px;

            font-family: "Inter", Arial, Helvetica, sans-serif;
            text-decoration: none;
        }

        body .main .divider {
            min-width: 100%;
            padding: 0 24px;
            background-color: #71717a7f;
            height: 2px;
        }

        body .main .section .footer-text {
            color: #71717a;
            font-size: 14px;
        }
    </style>
</head>
<body>
<div class="main">
    <div class="section">
        <img
                src="$IMAGE_CHECKMARK_TRANSPARENT"
                alt="$APP_NAME Logo"
        />
    </div>

    <div class="section">
        <p>
            A request to reset your password was received from your $APP_NAME
            account. If you did not initiate this request, please ignore this
            email. Otherwise, you can set a new password by following the link
            below:
        </p>
    </div>

    <div class="section">
        <a class="reset-button" href="$resetUrl">Reset password</a>
    </div>

    <div class="section">
        <p>
            Thank you for using $APP_NAME to manage your tasks efficiently and
            effectively.
        </p>
    </div>

    <div class="section">
        <p>Warm regards,<br />The $APP_NAME Team</p>
    </div>

    <div class="section">
        <p>
            Visit us: <a href="https://$APP_NAME.fm">https://$APP_NAME.fm</a>
        </p>
    </div>

    <div class="divider"></div>
    <div class="section">
        <p class="footer-text">
            $APP_NAME.fm helps you discover, create, and share music seamlessly,
            ensuring your sound reaches the right audience.
        </p>
    </div>
</div>
</body>
</html>

        """.trimIndent()
}