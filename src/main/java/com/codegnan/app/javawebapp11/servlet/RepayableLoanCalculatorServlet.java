package com.codegnan.app.javawebapp11.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;

public class RepayableLoanCalculatorServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<body>");
        out.println("<h1>");
        out.println("This is Vinith's 11th WebApplicatin");
        out.println("</h1>");
        out.println("<h3>");
        out.println("This content is generated from RepayableLoanCalculatorServlet");
        out.println("</h3>");
        out.println("<hr>");

        HttpSession session = req.getSession();
        double sanctionedAmount = 0.0, interestAmount = 0.0,cgstAmount = 0.0,sgstAmount = 0.0,serviceTaxAmount = 0.0;
        try {
            sanctionedAmount = (Double) session.getAttribute("SANCTIONAMOUNT");
            interestAmount = (Double) session.getAttribute("INTERESTAMOUNT");
            cgstAmount = (Double) session.getAttribute("CGSTAMOUNT");
            sgstAmount = (Double) session.getAttribute("SGSTAMOUNT");
            serviceTaxAmount = (Double) session.getAttribute("SERVICETAXAMOUNT");
        } catch (NumberFormatException exception) {
            exception.printStackTrace(out);
        }




        out.println("<p>");
        out.println("<br>Sanctioned Loan Amount in INR: " + sanctionedAmount);
        out.println("<br>Interest Amount calculated on Sanctioned Loan in INR: " + interestAmount);
        out.println("<br>Central Gst Amount calculated on Sanctioned Loan in INR: " + cgstAmount);
        out.println("<br>State Gst Amount Calculated on Sanctioned Loan in INR: " + sgstAmount);
        out.println("<br>Service Tax Amount Calculated on Sanctioned Loan in INR: " + serviceTaxAmount);
        out.println("<br><b>Total Repayable Amount on Sanctioned Loan in INR: " + (sanctionedAmount + interestAmount + cgstAmount + sgstAmount + serviceTaxAmount)+ "<b>");

        out.println("</p>");
        out.println("</body>");
        out.println("</html>");
    }

}
