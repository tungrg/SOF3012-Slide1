package com.slide1.Controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.slide1.Entity.User;
import com.slide1.Services.UserService;

@WebServlet("/users")
public class UserController extends HttpServlet {
    // This servlet can be expanded to handle HTTP requests for user operations
    private UserService userService = new UserService();
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        // Handle GET requests to retrieve user information
        // Implementation for retrieving user information goes here
        List<User> users = userService.getAllUsers();
        response.setStatus(HttpServletResponse.SC_OK);
        response.setContentType("text/plain charset=UTF-8");
        response.getWriter().write("Users:\n");
        for (User user : users) {
            response.getWriter().write("ID: " + user.getId() + ", Full Name: " + user.getFullName() + ", Email: " + user.getEmail() + ", Admin: " + user.isAdmin() + "\n");
        }
        response.getWriter().flush();
    }
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) {
        // Handle POST requests to create a new user
        // Implementation for creating a new user goes here
        String id = request.getParameter("id");
        String password = request.getParameter("password");
        String fullName = request.getParameter("fullName");
        String email = request.getParameter("email");
        boolean admin = Boolean.parseBoolean(request.getParameter("admin"));
        User user = new User();
        user.setId(id);
        user.setPassword(password);
        user.setFullName(fullName);
        user.setEmail(email);
        user.setAdmin(admin);
        userService.createUser(user);
        response.setStatus(HttpServletResponse.SC_CREATED);
    }
    @Override
    protected void doPut(HttpServletRequest request, HttpServletResponse response) {
        // Handle PUT requests to update existing user information
        // Implementation for updating user information goes here
        String id = request.getParameter("id");
        User user = userService.findUserById(id);
        if (user != null) {
            String password = request.getParameter("password");
            String fullName = request.getParameter("fullName");
            String email = request.getParameter("email");
            boolean admin = Boolean.parseBoolean(request.getParameter("admin"));
            user.setPassword(password);
            user.setFullName(fullName);
            user.setEmail(email);
            user.setAdmin(admin);
            userService.updateUser(user);
            response.setStatus(HttpServletResponse.SC_OK);
        } else {
            response.setStatus(HttpServletResponse.SC_NOT_FOUND);
        }
    }
    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response) {
        // Handle DELETE requests to remove a user
        // Implementation for deleting a user goes here
        String id = request.getParameter("id");
        User user = userService.findUserById(id);
        if (user != null) {
            userService.deleteUser(user);
            response.setStatus(HttpServletResponse.SC_NO_CONTENT);
        } else {
            response.setStatus(HttpServletResponse.SC_NOT_FOUND); 
        }
    }

}
