# This is a NextJS frontend Template

Includes:

- NextJS
- Typescript
- Custom CSS (colors and fonts)
    - These are defined in the `globals.css` folder

## Things to do

### Really Important

- [ ] When you change the User entity in the backend, you must update the `User` type in `./src/types/auth.ts`
  #### Auth
  If you change the `AuthUserDTO` type in the backend, you must:
    1. Update the expected `field` in the following files:
        - `./src/app/actions/signUp.ts`
        - `./src/app/actions/signIn.ts`

    - [ ] Swap out the credentials in the root `.env` file:
      These you can easily get from a google search and follow googles steps.
      ```
      NEXT_PUBLIC_GOOGLE_CLIENT_ID=<your_values_here>
      NEXT_PUBLIC_RECAPTCHA_SITE_KEY=<your_values_here>
      NEXT_PUBLIC_RECAPTCHA_SECRET_KEY=<your_values_here>
      ```
        - [ ] Change the needed `inputs`, `steps`, `etc..` in the sign-up step at:
            - `./src/app/(auth)/sign-up/signUpPage.tsx`
            - `./src/app/(auth)/sign-up/stepIndicator/stepIndicator.tsx`
    
**Favicon and Images for browsers and phones etc..**</br>
These you can get generated from [realfavicongenerator.net](https://realfavicongenerator.net/favicon-generator/nextjs)
with the nextjs template

- [ ] Switch out the favicons and the other images in the `./public` and `./src/app`

### Must do

- [ ] Swap out the main `app name` and `inc name` in `./src/lib/config.ts`
- [ ] Add the `favicon.ico` in the `app` folder OR in the `public` folder (not both)
- [ ] See what images are needed in the `public` folder
- [ ] Add the right `title` and `description` in the `./src/app/metadata.tsx` file.


- Right now the urls are already set up to match the backend, so swap / change both apps if you do change naming or
  urls.
  #### Protected Routes
- [ ] For custom protected routes you must update the protectedRoutes array in `./src/middleware.ts`

### Optional

#### Custom Colors / Custom Palette

- The colors can easily be generated from [ColorPalette.dev](https://colorpalette.dev)

- **`Important!`** You need to export the colors from ColorPalette in these steps:
    1. Generate palette
    1. Click on the `Export` button
    2. Choose the `SHADCN` preset
    3. Choose the ``HSL VALUES`` option
    4. Copy the output and replace the current colors in the `globals.css` file
    5. Go back to ColorPalette and also select the `RADIX` option with `HSL VALUES`
    6. Copy the output and replace the current colors in the `globals.css` file
    7. Save the file and you are good to go!

## Getting Started

You can start by cloning this repository and running the following commands:

```bash
npm install
# or
yarn install
```

After that, you can run the development server:

```bash
npm run dev
# or
yarn dev
```

Open [http://localhost:3000](http://localhost:3000) with your browser to see the result.

