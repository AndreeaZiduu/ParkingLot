package org.parkinglot.lab4parkinglot1.servlets.users;

import jakarta.inject.Inject;
import jakarta.servlet.annotation.HttpConstraint;
import jakarta.servlet.annotation.ServletSecurity;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import org.parkinglot.lab4parkinglot1.common.UserDto;
import org.parkinglot.lab4parkinglot1.ejb.UsersBean;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import java.io.IOException;

@ServletSecurity(value = @HttpConstraint(rolesAllowed = {"WRITE_USERS"}))
    @WebServlet(name = "EditUser", value = "/EditUser")
    public class EditUser extends HttpServlet {

        @Inject
        UsersBean usersBean;

        @Override
        protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
            Long userId = Long.parseLong(request.getParameter("id"));
            UserDto user = usersBean.findById(userId);
            request.setAttribute("user", user);

            request.getRequestDispatcher("/WEB-INF/pages/users/editUser.jsp").forward(request, response);
        }

        @Override
        protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
            String username = request.getParameter("username");
            String email = request.getParameter("email");
            String password = request.getParameter("password");
            Long userId = Long.parseLong(request.getParameter("user_id"));

            usersBean.updateUser(userId, username, email, password);

            response.sendRedirect(request.getContextPath() + "/Users");
        }
    }

