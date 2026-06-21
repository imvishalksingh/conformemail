# Excel Email Confirmation Application

This is a Spring Boot Java application designed to automate the process of confirming user email addresses. It reads user data from an Excel file, sends confirmation links to both of their registered email addresses, and updates the Excel file once a user clicks a confirmation link.

## How It Works (Application Flow)

1. **Application Startup (`EmailConfirmApplication.java`)**
   - This is the main entry point of the application.
   - When you start this class, Spring Boot launches a built-in web server (Tomcat) on port `8080` to listen for incoming web requests.

2. **Triggering the Process (`JobController.java`)**
   - The application waits for you to tell it to start sending emails.
   - You trigger it by visiting `http://localhost:8080/trigger` in your browser.
   - The `JobController` receives this request and asks the `ExcelService` to read the list of users.

3. **Reading the Excel File (`ExcelService.java`)**
   - The `ExcelService` uses the **Apache POI** library to open and read `users.xlsx`.
   - It extracts data from the columns (`sr_no`, `username`, `email1`, `email2`, `confirmed_email`) and creates a list of `User` objects.
   - Users who already have a value in the `confirmed_email` column are skipped.

4. **Sending Emails (`EmailService.java`)**
   - For every user that hasn't confirmed yet, the `JobController` passes their data to the `EmailService`.
   - The `EmailService` uses **Spring Mail** (connected to your Gmail account) to send an email to both `email1` and `email2`.
   - Each email contains a unique confirmation link (e.g., `http://localhost:8080/confirm?username=John&email=johndoe1@gmail.com`).

5. **Receiving Confirmations (`ConfirmationController.java`)**
   - When a user opens their email and clicks the link, their browser sends a request to your application at the `/confirm` endpoint.
   - The `ConfirmationController` intercepts this request, reads the `username` and `email` parameters from the URL, and passes them to the `ExcelService` to record the confirmation.

6. **Updating the Excel File (`ExcelService.java`)**
   - The `ExcelService` safely opens `users.xlsx` again.
   - It finds the row for the specific user and updates Column E (`confirmed_email`) with the email address they clicked.
   - Finally, the `ConfirmationController` returns a "Success!" HTML page to the user's browser.

## Setup Instructions

1. **Configure Your Email Credentials**
   - Open `src/main/resources/application.properties`.
   - Set `spring.mail.username` to your Gmail address.
   - Set `spring.mail.password` to your 16-character Gmail App Password.

2. **Prepare Your Excel File**
   - Create a file named `users.xlsx` in the root directory of this project.
   - Ensure it has the exact following columns:
     - **Column A:** `sr_no`
     - **Column B:** `username`
     - **Column C:** `email1`
     - **Column D:** `email2`
     - **Column E:** `confirmed_email` (Leave empty for new users)

3. **Run the Application**
   - **Using Maven:** Open a terminal in the project directory and run:
     ```bash
     mvn spring-boot:run
     ```
   - **Using an IDE:** Open the project in IntelliJ IDEA, Eclipse, or VS Code, and run `EmailConfirmApplication.java`.

4. **Send the Emails**
   - Open your browser and navigate to: `http://localhost:8080/trigger`
   - You will see a message indicating how many emails were sent.
