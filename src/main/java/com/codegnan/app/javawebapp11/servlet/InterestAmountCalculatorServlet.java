package com.codegnan.app.javawebapp11.servlet;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;

public class InterestAmountCalculatorServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        String sanctinedAmount = req.getParameter("sanctionAmount");

        double sanctionAmount = Double.parseDouble(sanctinedAmount);

        HttpSession session = req.getSession();

        session.setAttribute("SANCTIONAMOUNT", sanctionAmount);

        double interestAmount = sanctionAmount * 8 / 100;

        session.setAttribute("INTERESTAMOUNT", interestAmount);

        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<body>");
        out.println("<h1>");
        out.println("This is Vinith's 11th WebApplicatin");
        out.println("</h1>");
        out.println("<h3>");
        out.println("This content is generated from InterestAmountCalculatorServlet");
        out.println("</h3>");
        out.println("<hr>");
        out.println("<p>");
        out.println("Interest Amount Calculated");
        out.println("<br><br><a href=\"cgstamount\">Calculate Central GST on Loan Sanctioned Amount </a>");
        out.println("</p>");
        out.println("</body>");
        out.println("</html>");

        RequestDispatcher rd = req.getRequestDispatcher("cgstamount");
        //rd.forward(req, resp);
        rd.include(req, resp);
    }

}
