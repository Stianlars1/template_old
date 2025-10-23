# This is a NextJS frontend Template

Includes:
- Kotlin
- Spring Boot
- Auth:
  - Google Sign In
  - Google's Recaptcha
  - Email Verification
  - Password Reset
  - Password Change
  - Sign Up
  - Sign In
  - User Profile
  
  
## Hosting and ``before you begin`` setup:
1. Get a VPS, or a hosting service that supports Java
2. Install Java 17. 
3. Set up a new Postgresql database
4. Set up your domain to point to the VPS you have running (the public URL)
   - This you can do from you domain name provider.
   ### NameCheap: 
   - domains -> manage -> advanced DNS -> Add new record -> A record -> Host: @, Value: YOUR_PUBLIC_IP
   - domains -> manage -> advanced DNS -> Add new record -> A record -> Host: www, Value: YOUR_PUBLIC_IP


### Setting up a database and get the login credentials:
Here's the complete step-by-step guide:

#### 1. Initial Setup

```bash
# SSH into VPS instance, in my example I'm using AWS Lightsail
ssh ubuntu@YOUR_LIGHTSAIL_IP

# Update system & install requirements
sudo apt update
sudo apt install postgresql postgresql-contrib net-tools -y

# Check PostgreSQL version
psql --version
```


#### 2. Configure PostgreSQL
```
# Edit postgresql.conf
sudo nano /etc/postgresql/$(psql --version | cut -d ' ' -f3 | cut -d. -f1)/main/postgresql.conf
# Change: listen_addresses = '*'

# Edit pg_hba.conf
sudo nano /etc/postgresql/$(psql --version | cut -d ' ' -f3 | cut -d. -f1)/main/pg_hba.conf
# Add: host    all    all    0.0.0.0/0    md5
```

#### 3.Create Database & Admin Super-User
```bash
# Access PostgreSQL
sudo -i -u postgres
# then
psql

# Create database and user
# First
CREATE DATABASE <yourDB>;
# Second
CREATE USER <yourAppUser> WITH ENCRYPTED PASSWORD 'your_secure_password (ex: "yourAppUser@1234")' CREATEDB;
# Third
GRANT ALL PRIVILEGES ON DATABASE <yourDB> TO <yourAppUser>;
# Fourth
REVOKE CONNECT ON DATABASE <yourDB> FROM PUBLIC;
# Fifth
\q
# Exit
exit
```

#### 4. Start & Verify
```bash

# Restart PostgreSQL
sudo systemctl restart postgresql
sudo systemctl enable postgresql

# Verify
sudo systemctl status postgresql
sudo netstat -plunt | grep postgres
```

#### 5. Needed Configuration
* Add Custom TCP rule to allow Port `5432`

#### 6. Connection Details (For IntelliJ IDEA)
```bash
Host: YOUR_PUBLIC_IP_THE_APP_RUNS_ON
Port: 5432
Database: <yourDB>
User: <yourAppUser>
Password: <your_secure_password>
```

#### 7. For Spring Boot (application.properties):
```bash
spring.application.name=yourAppName
spring.datasource.url=jdbc:postgresql://YOUR_LIGHTSAIL_IP:5432/<yourDB>
spring.datasource.username=<yourAppUser>
spring.datasource.password=<your_secure_password>
spring.datasource.driver-class-name=org.postgresql.Driver
```



## Things to do

### Really Important
- [ ] Read the whole `README.md` file
- [ ] Check out the User entity and see if it has the things you need. Update the `User entity` to your liking (Not a must, its pretty general) `(this requires frontend sync-changes)`
  If you did change the `user` entity:
  1. the user entity is expected **as is** in the Front-end, please also sync the type there.
  - Update `AuthUserDTO` 
  - Update `UserDTO`
  - Check the usage of googles user type `OAuth2UserInfo` to your new type. make sure the mapping from google to your new user type or user auth type is ok.
    
      1. UserDTO: This is the object that is sent to the front-end when calling the restAPI with a GET request ``/api/user``
      2. AuthUserDTO: This is the object that is sent to the front-end when calling the restAPI with a POST request ``/api/auth/sign-up`` or ``/api/auth/sign-in``
  
- [ ] Update the ``application.properties`` with correct values
- [ ] Update the `allowedOrigins`in the `../common/config/WebConfig.kt` 
- [ ] Update the `allowedOrigins`in the `../common/config/SecurityConfig.kt`
- [ ] Add tools to command line (CLI):
  ```bash
  # update the apps on the vps server
  sudo apt update
  
  # install git
  sudo apt install git
  
  # install java 17
  sudo apt install openjdk-17-jdk
  
  # install image processing cli tools
  sudo apt install imagemagick dwebp
  # imageMagick should run with the command `convert` and `identify`
   
  # check if the tools are installed
  convert -version
  identify -version
  dwebp -version
  ```
- [] Update the HTML templates found in ``../html/<file>.kt``
  - Change image urls
  - Change text
  - Change links
  I recommend copy the files into its own .html files, and then open those fiels in ex VSCode and do live preview to see the changes.  
  - Swap out the app name, and all other places tehre is left overs. 

### Left overs
My app was previously called "Sonion", so you might find some left overs of that name.

### Database

## Problem solving
If something should be wrong with the JWT, it could be that you need to add the ``JWT SECRED`` to the Applications environmental variables :
```bash
# Add the JWT_SECRET to the applications configuration 
1. Open the `application.properties` file
2. set `jwt.secret=<your_secret>`
    # or
    # set `jwt.key=${JWT_KEY}`, where the JWT_KEY is the secret you set in the environmental variables through the IDE or the terminal

# Add the JWT_SECRET to the environmental variables of your system
export JWT_SECRET=your_secret

```
