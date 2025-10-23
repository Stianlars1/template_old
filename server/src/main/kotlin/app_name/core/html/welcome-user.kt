import app_name.utilities.APP_NAME
import app_name.utilities.APP_NAME_LOWERCASE
import app_name.utilities.IMAGE_CHECKMARK_TRANSPARENT

fun welcomeUserHTMLgenerator(firstName: String): String {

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
                src="$IMAGE_CHECKMARK_TRANSPARENT"
                alt="$APP_NAME Logo"
                class="logo"
                fetchpriority="high"
        />
    </div>

    <img
            class="welcome-image"
            src="$IMAGE_CHECKMARK_TRANSPARENT"
            alt="Welcome to $APP_NAME"
            fetchpriority="high"
    />

    <div class="section">
        <h1>Hello $firstName!</h1>
        <p>
            Welcome to $APP_NAME! We're excited to have you on board. $APP_NAME is your new
            home for music creation, sharing, and discovery.
        </p>
    </div>

    <div class="section">
        <p>
            To get started, explore your personalized dashboard and discover new music
            from creators worldwide. Whether you're a listener or creator, $APP_NAME is
            designed to enhance your music experience.
        </p>
    </div>

    <div class="section">
        <p>
            If you have any questions about features or need assistance, our support
            team is here to help you make the most of your $APP_NAME experience.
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
    </div>
</div>
</body>
</html>

        """.trimIndent()
}