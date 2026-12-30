# Java Web Application 11 – Loan Calculator Using Servlets

## 🚀 Project Overview

This project demonstrates the implementation of a Loan Calculator using Java Web Technologies (Jakarta Servlets).

The application accepts a sanctioned loan amount from the user and calculates:

1. Interest Amount
2. Central GST (CGST)
3. State GST (SGST)
4. Service Tax
5. Total Repayable Loan Amount

This project demonstrates practical implementation of Java Servlets, HttpSession, RequestDispatcher, HTTP GET requests, and servlet-to-servlet communication.

## 🛠️ Technologies Used

- Java
- Jakarta Servlet API
- HTML5
- Apache Tomcat 10.1
- HttpSession
- RequestDispatcher
- Eclipse IDE

## 📂 Project Structure

```text
javawebapp11/
│
├── src/main/java/
│   └── com/codegnan/app/javawebapp11/servlet/
│       ├── InterestAmountCalculatorServlet.java
│       ├── CentralGstCalculatorServlet.java
│       ├── StateGstCalculatorServlet.java
│       ├── ServiceTaxCalculatorServlet.java
│       └── RepayableLoanCalculatorServlet.java
│
├── src/main/webapp/
│   └── index.html
│
└── README.md
```

*Note: The structure above represents a typical Maven-style web project. Adjust the folders according to your actual Eclipse project structure.*

## 🔄 Project Workflow

The application follows this execution sequence:

```text
                  index.html
                      |
                      v
       InterestAmountCalculatorServlet
                      |
                      v
        CentralGstCalculatorServlet
                      |
                      v
         StateGstCalculatorServlet
                      |
                      v
        ServiceTaxCalculatorServlet
                      |
                      v
       RepayableLoanCalculatorServlet
                      |
                      v
          Display Final Result
```

## 📌 Servlet Descriptions

### 1. InterestAmountCalculatorServlet

- Accepts the sanctioned loan amount from the HTML form.
- Retrieves the input using `getParameter()`.
- Calculates interest at 8%.
- Stores the sanctioned amount and interest amount in HttpSession.
- Provides a link to calculate Central GST.

### 2. CentralGstCalculatorServlet

- Retrieves the sanctioned loan amount from HttpSession.
- Calculates CGST at 3%.
- Stores the calculated CGST amount in HttpSession.
- Provides a link to calculate State GST.

### 3. StateGstCalculatorServlet

- Retrieves the sanctioned loan amount from HttpSession.
- Calculates SGST at 2.5%.
- Stores the calculated SGST amount in HttpSession.
- Provides a link to calculate Service Tax.

### 4. ServiceTaxCalculatorServlet

- Retrieves the sanctioned loan amount from HttpSession.
- Calculates Service Tax at 0.2%.
- Stores the calculated Service Tax amount in HttpSession.
- Provides a link to calculate the total repayable amount.

### 5. RepayableLoanCalculatorServlet

- Retrieves all calculated amounts from HttpSession.
- Calculates the total repayable loan amount.
- Displays the sanctioned amount, interest, CGST, SGST, Service Tax, and final repayable amount.

## 🔐 HttpSession in This Project

HttpSession is used to maintain and share calculated values between multiple servlet requests.

The following session attributes are used:

| Session Attribute | Description |
|---|---|
| SANCTIONAMOUNT | Sanctioned Loan Amount |
| INTERESTAMOUNT | Interest Amount |
| CGSTAMOUNT | Central GST Amount |
| SGSTAMOUNT | State GST Amount |
| SERVICETAXAMOUNT | Service Tax Amount |

### Example:

```java
HttpSession session = req.getSession();

session.setAttribute("SANCTIONAMOUNT", sanctionAmount);

Double amount =
    (Double) session.getAttribute("SANCTIONAMOUNT");
```

**Key Learning:** The attribute names used in `setAttribute()` and `getAttribute()` must match exactly.

## 🔀 RequestDispatcher in Java Servlets

RequestDispatcher is an interface in the Jakarta Servlet API used to communicate between server-side resources such as Servlets and JSP pages.

It provides two important methods:

1. `forward()`
2. `include()`

### 1. forward()

The `forward()` method transfers request processing from the current servlet to another server-side resource.

**Syntax:**

```java
RequestDispatcher rd =
    req.getRequestDispatcher("sgstamount");

rd.forward(req, resp);
```

**Real-world scenarios:**

- Login authentication.
- Registration success pages.
- Form validation.
- Displaying database results.
- Transferring processing to another servlet.

### 2. include()

The `include()` method includes the output of another servlet or resource in the current response.

**Syntax:**

```java
RequestDispatcher rd =
    req.getRequestDispatcher("sgstamount");

rd.include(req, resp);
```

**Real-world scenarios:**

- Including website headers and footers.
- Displaying dashboard components.
- Combining outputs from multiple servlets.
- Including additional information in reports.
- Reusing common page content.

### RequestDispatcher Code Implementation

The following code demonstrates the use of RequestDispatcher:

```java
RequestDispatcher rd =
    req.getRequestDispatcher("sgstamount");

// rd.forward(req, resp);

rd.include(req, resp);
```

**My Understanding:**

- `forward()` transfers request processing to another resource.
- `include()` includes another resource's output and allows the current servlet to continue execution.

### Differences Between forward() and include()

| forward() | include() |
|---|---|
| Transfers request processing to another resource. | Includes another resource's output. |
| Current servlet does not continue normal response processing after forwarding. | Current servlet continues execution after inclusion. |
| Target resource generates the forwarded response. | Both resources can contribute to the response body. |
| Used for navigation and request processing. | Used for reusable content and combining output. |
| Uses the same request and response objects. | Uses the same request and response objects. |
| Browser URL generally remains unchanged. | Browser URL generally remains unchanged. |

### RequestDispatcher vs sendRedirect()

| RequestDispatcher | sendRedirect() |
|---|---|
| Server-side operation. | Browser-side redirect instruction. |
| Uses the existing request. | Browser makes a new request. |
| Request attributes remain available to the target. | Request attributes are not carried over. |
| Browser URL generally remains unchanged. | Browser URL changes. |

Example:

```java
resp.sendRedirect("login.jsp");
```

## 🧮 Sample Calculation

Suppose the user enters a sanctioned loan amount of ₹1,00,000.

| Description | Amount |
|---|---:|
| Sanctioned Loan Amount | ₹1,00,000 |
| Interest (8%) | ₹8,000 |
| CGST (3%) | ₹3,000 |
| SGST (2.5%) | ₹2,500 |
| Service Tax (0.2%) | ₹200 |
| **Total Repayable Amount** | **₹1,13,700** |

Calculation:

```text
Total Repayable Amount =
Sanctioned Amount + Interest + CGST + SGST + Service Tax

= 100000 + 8000 + 3000 + 2500 + 200

= ₹1,13,700
```

## ⚙️ How to Run the Project

Follow these steps to configure and execute the project using Eclipse IDE and Apache Tomcat.

### Prerequisites

Install the following software:

1. JDK 17 or above.
2. Eclipse IDE for Enterprise Java and Web Developers.
3. Apache Tomcat 10.1.
4. Jakarta Servlet API compatible with Tomcat 10.

### Step 1: Clone the GitHub Repository

Open your terminal or command prompt.

```bash
git clone <your-github-repository-url>
```

Navigate to the project directory:

```bash
cd javawebapp11
```

Alternatively, download the repository as a ZIP file and extract it.

### Step 2: Import the Project into Eclipse

1. Open Eclipse IDE.
2. Select File → Import.
3. Choose General → Existing Projects into Workspace.
4. Click Next.
5. Browse and select the downloaded project folder.
6. Click Finish.

### Step 3: Configure Apache Tomcat

1. Open the Servers tab in Eclipse.
2. Click on the link to create a new server.
3. Select Apache → Tomcat v10.1 Server.
4. Click Next.
5. Browse and select the installed Tomcat directory.
6. Select the appropriate JDK.
7. Click Finish.

### Step 4: Add the Project to Tomcat

1. Right-click the configured Tomcat server.
2. Select Add and Remove Projects.
3. Select your Java Web Application.
4. Click Add.
5. Click Finish.

### Step 5: Verify Servlet URL Mappings

Make sure each servlet has the correct URL mapping using `@WebServlet` or `web.xml`.

Example:

```java
@WebServlet("/interestamount")
public class InterestAmountCalculatorServlet extends HttpServlet {
    // Servlet implementation
}
```

The following URL mappings should be configured:

| Servlet | URL Mapping |
|---|---|
| InterestAmountCalculatorServlet | `/interestamount` |
| CentralGstCalculatorServlet | `/cgstamount` |
| StateGstCalculatorServlet | `/sgstamount` |
| ServiceTaxCalculatorServlet | `/servicetaxtamount` |
| RepayableLoanCalculatorServlet | `/repayableamount` |

**Important:** The URL mappings must match the form action and hyperlinks used in the application.

### Step 6: Run the Application

1. Right-click the project in Eclipse.
2. Select Run As → Run on Server.
3. Select Apache Tomcat 10.1.
4. Click Finish.
5. Wait until the Tomcat server starts successfully.
6. Open your browser.

Example URL:

```text
http://localhost:8080/javawebapp11/
```

Replace `javawebapp11` with your actual application context path if it is different.

### Step 7: Test the Application

1. Open the application's home page.
2. Enter the sanctioned loan amount.
3. Click Calculate Interest Amount.
4. Click Calculate Central GST.
5. Click Calculate State GST.
6. Click Calculate Service Tax.
7. Click Calculate Total Repayable Amount.

The application displays all calculated amounts and the final repayable loan amount.

## 🛠️ Troubleshooting

| Error | Possible Solution |
|---|---|
| HTTP 404 | Verify servlet URL mappings and application context path. |
| HTTP 500 | Check the Tomcat console for exceptions. |
| NullPointerException | Verify session attributes are initialized before retrieving them. |
| ClassNotFoundException | Check the project build path and dependencies. |
| Tomcat startup failure | Check whether the configured port is already in use. |

**Important:** This project uses the `jakarta.servlet` package, so Apache Tomcat 10 or a compatible Jakarta Servlet container is required. Tomcat 9 uses the older `javax.servlet` namespace.

## 📚 Key Learnings

Through this project, I learned:

- Creating and implementing Java Servlets.
- Handling HTTP GET requests.
- Retrieving HTML form data using `getParameter()`.
- Using HttpSession to maintain data between servlet requests.
- Using `setAttribute()` and `getAttribute()`.
- Understanding servlet-to-servlet communication.
- Implementing RequestDispatcher.
- Understanding the difference between `forward()` and `include()`.
- Understanding the difference between RequestDispatcher and sendRedirect().
- Configuring and running Java web applications using Apache Tomcat.

## 🎯 Conclusion

This project helped me understand the fundamentals of Java Web Development and how multiple servlets communicate to process user requests.

I gained practical knowledge of HttpSession, RequestDispatcher, and servlet request-response handling.

This is one more step forward in my Java Development learning journey!

**Learning | Practicing | Building | Growing** 🚀

---

**Author:** Vinith

**Project:** Java Web Application 11

**Technologies:** Java | Jakarta Servlets | HTML | Apache Tomcat
