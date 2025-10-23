import app_name.utilities.APP_NAME
import app_name.utilities.APP_NAME_LOWERCASE

fun welcomeUserV2HTMLgenerator(firstName: String, verificationUrl: String): String {

    val IMAGE_SONIO_OG_TRANSPARENT = ""
    return """
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8"/>
    <meta name="viewport" content="width=device-width, initial-scale=1.0"/>
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;700&display=swap" rel="stylesheet"/>
    <title>Welcome to $APP_NAME</title>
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

        .welcome-image {
            width: 250px;
            height: auto;
            align-self: center;
            margin: 0 auto;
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



        .verify-button {
            background-color: #4F46E5;
            color: white;
            padding: 12px 24px;
            border-radius: 6px;
            text-decoration: none;
            font-weight: 600;
            margin: 16px 0;
            display: inline-block;
            width: fit-content;
        }

        .verify-button:hover {
            background-color: #4338CA;
        }

        .verification-note {
            font-size: 14px;
            color: #4B5563;
            margin-top: 8px;
        }

        .feature-list {
            margin: 16px 0;
            padding-left: 20px;
        }

        .feature-list li {
            margin-bottom: 8px;
            color: #374151;
        }


        @media screen and (max-width: 768px) {
            .main {
                gap: 1rem;
            }

            .logo {
                width: 100px;
            }

            .welcome-image {
                width: 200px;
            }
        }
    </style>
</head>
<body>
<div class="main">
    <div class="section">
        <img
                src="$IMAGE_SONIO_OG_TRANSPARENT"
                alt="$APP_NAME Logo"
                class="logo"
                fetchpriority="high"
        />
    </div>

    <img
            class="welcome-image"
            src="$IMAGE_SONIO_OG_TRANSPARENT"
            alt="Welcome to $APP_NAME"
            fetchpriority="high"
    />

    <div class="section">
        <h1>Hello $firstName!</h1>
        <p>
            Welcome to $APP_NAME! We're excited to have you on board. To get started, please verify your email address:
        </p>
    </div>

    <div class="section">
        <a href="$verificationUrl" class="verify-button">
            Verify Email Address
        </a>
        <p class="verification-note">
            This link will expire in 48 hours. You can still use $APP_NAME in the meantime!
        </p>
    </div>

    <div class="section">
        <p>
            While you're here, check out what you can do on $APP_NAME:
        </p>
        <ul class="feature-list">
            <li>Discover new music from creators worldwide</li>
            <li>Create and share your own music</li>
            <li>Connect with other music enthusiasts</li>
            <li>Build your personalized music library</li>
        </ul>
    </div>

    <div class="section">
        <p>
            Our support team is here if you need any help getting started or have questions about $APP_NAME's features.
        </p>
    </div>

    <div class="section">
        <p>
            Turn up the volume,<br/>
            The $APP_NAME Team
        </p>
    </div>

    <div class="section">
        <p>
            Visit us: <a href="https://$APP_NAME_LOWERCASE.fm">https://$APP_NAME_LOWERCASE.fm</a>
        </p>
    </div>

    <div class="divider"></div>

    <div class="section">
        <p class="footer-text">
            $APP_NAME - Your platform for creating, sharing, and discovering incredible music.
        </p>
        <p class="footer-text">
            If you didn't create this account, please ignore this email or contact support.
        </p>
    </div>
</div>
</body>
</html>

        """.trimIndent()
}