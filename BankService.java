package com.mycompany;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.GenericServlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/bank")
public class BankService extends GenericServlet {

    @Override
    public void service(ServletRequest request, ServletResponse response)
            throws ServletException, IOException {

        String accountNo = request.getParameter("account");
        String channel = request.getParameter("channel"); // ATM / WEB / INTERNAL

        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {

            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Bank Service</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Bank Service</h1>");

            if (channel == null || channel.isEmpty()) {
                out.println("<p>Use: ?account=12345&channel=ATM/WEB/INTERNAL</p>");
            } else {
                out.println("<p>Account: " + (accountNo != null ? accountNo : "N/A") + "</p>");
                switch (channel.toUpperCase()) {
                    case "ATM":
                        out.println("<p>ATM Response: Balance 50,000</p>");
                        break;
                    case "WEB":
                        out.println("<p>WEB Response: Balance PKR 50,000</p>");
                        break;
                    case "INTERNAL":
                        out.println("<p>INTERNAL System: Balance = 50,000</p>");
                        break;
                    default:
                        out.println("<p>Invalid Channel</p>");
                        break;
                }
            }

            out.println("</body>");
            out.println("</html>");
        }
    }
}
