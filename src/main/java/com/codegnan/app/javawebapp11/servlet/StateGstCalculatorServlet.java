package com.codegnan.app.javawebapp11.servlet;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;

public class StateGstCalculatorServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        HttpSession session = req.getSession();
        double sanctionedAmount =(Double) session.getAttribute("SANCTIONAMOUNT");

        double stateGstAmount = sanctionedAmount * 2.5 / 100;

        session.setAttribute("SGSTAMOUNT", stateGstAmount);

        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<body>");
        out.println("<h1>");
        out.println("This is Vinith's 11th WebApplicatin");
        out.println("</h1>");
        out.println("<h3>");
        out.println("This content is generated from StateGstCalculatorServlet");
        out.println("</h3>");

        out.println("<p>");
        out.println("State Gst Amount Calculated");
        out.println("<br><br><a href=\"servicetaxtamount\">Calculate Service Tax on Loan Sanctioned Amount </a>");
        out.println("</p>");
        out.println("</body>");
        out.println("</html>");

        RequestDispatcher rd = req.getRequestDispatcher("servicetaxtamount");
        //rd.forward(req, resp);
        rd.include(req, resp);
    }

}
