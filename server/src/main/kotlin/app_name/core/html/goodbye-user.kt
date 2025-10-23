import app_name.utilities.APP_NAME
import app_name.utilities.DOMAIN
import app_name.utilities.IMAGE_CHECKMARK_TRANSPARENT

fun goodbyeUserHTMLgenerator(firstName: String): String {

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

    <title>Goodbye from $.$DOMAIN</title>

    <style>
      body {
        height: 100%;
        margin: 0;
        padding: 0;
        width: 100%;
        background: #ffffff;
      }

      * p,
      h1,
      h2,
      h3,
      h4 {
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

      body .main .section {
        display: flex;
        flex-direction: column;
        justify-content: flex-start;
      }
      body .main .section img {
        width: 150px;
        height: auto;
      }

      body .main img {
        margin-top: -24px;
        width: 250px;
        height: auto;
        align-self: center;
        margin: 0 auto;
      }

      body .main .section .checkMarkImage {
        width: 250px;
        margin: 0 auto;
        align-self: center;
        justify-self: center;
        height: auto;
        margin-bottom: 2rem;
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

      @media screen and (max-width: 768px) {
        body .main {
          gap: 1rem;
        }

        body .main .section img {
          width: 100px;
        }
        body .main img {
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
          alt="$APP_NAME.$DOMAIN Logo"
        />
      </div>

      <img
        class="checkMarkImage"
        src="$IMAGE_CHECKMARK_TRANSPARENT"
        alt="Farewell"
      />

      <div class="section">
        <h1>We're sorry to see you go, ${firstName}!</h1>
        <p>
          Your $APP_NAME.$DOMAIN account has been successfully deleted. We're sorry to
          see you leave, but we respect your decision.
        </p>
      </div>
      
      <div class="section">
        <p>
          All your playlists, music preferences, and data have been <strong>permanently</strong> deleted
          from our servers.
        </p>
      </div>

      <div class="section">
        <p>
          If you ever change your mind, we're always here to welcome you back.
          Your music journey with $APP_NAME.$DOMAIN doesn't have to end here.
        </p>
      </div>

      <div class="section">
        <p>
          Should you need any assistance or have any feedback, please don't
          hesitate to reach out. We would love to hear from you.
        </p>
      </div>

      <div class="section">
        <p>Best wishes,<br />The $APP_NAME.$DOMAIN Team</p>
      </div>

      <div class="section">
        <p>
          Visit us: <a href="https://sonio.$DOMAIN">https://sonio.$DOMAIN</a>
        </p>
      </div>

      <div class="divider"></div>
      <div class="section">
        <p class="footer-text">
          Thank you for using $APP_NAME.$DOMAIN to discover and share music. We hope to see you
          again in the future.
        </p>
      </div>
    </div>
  </body>
</html>

        """.trimIndent()
}