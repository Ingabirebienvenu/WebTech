package com.agecolor;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;



public class AgeColor extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String firstName = request.getParameter("firstName");
        String lastName = request.getParameter("lastName");
        String ageStr = request.getParameter("age");
        String color = request.getParameter("color");

        String message = "";

        if (firstName == null || firstName.trim().isEmpty() || lastName == null || lastName.trim().isEmpty()) {
            message = "Please enter your full name.";
        } else {
            int age = Integer.parseInt(ageStr);
            if (age < 18) {
                message = "Hello " + firstName + " " + lastName + ", you are still a minor.";
            } else {
                message = "Hello " + firstName + " " + lastName + ", you are adult.";
            }
            message += "<br>Your favorite color is " + color + ".";
        }

        request.setAttribute("resultMessage", message);
        RequestDispatcher dispatcher = request.getRequestDispatcher("result.jsp");
        dispatcher.forward(request, response);
    }
}
