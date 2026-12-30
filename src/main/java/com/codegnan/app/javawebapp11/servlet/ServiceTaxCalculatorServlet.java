package com.codegnan.app.javawebapp11.servlet;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;

public class ServiceTaxCalculatorServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        HttpSession session = req.getSession();
        double sanctionedAmount  = (Double) session.getAttribute("SANCTIONAMOUNT");

        double serviceTaxAmount = sanctionedAmount * 0.2 / 100;

        session.setAttribute("SERVICETAXAMOUNT", serviceTaxAmount);


        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<body>");
        out.println("<h1>");
        out.println("This is Vinith's 11th WebApplicatin");
        out.println("</h1>");
        out.println("<h3>");
        out.println("This content is generated from ServiceTaxCalculatorServlet");
        out.println("</h3>");
        out.println("<hr>");

        out.println("<p>");
        out.println("Service Tax Amount Calculated");
        out.println("<br><br><a href=\"repayableamount\">Calculate Total Repayable Amount on Sanctioned Loan </a>");
        out.println("</p>");
        out.println("</body>");
        out.println("</html>");

        RequestDispatcher rd = req.getRequestDispatcher("repayableamount");
       // rd.forward(req, resp);
        rd.include(req, resp);
    }

}
