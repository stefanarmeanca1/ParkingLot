package org.parkinglot.parkinglot.servlets;

import jakarta.annotation.security.DeclareRoles;
import jakarta.inject.Inject;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import org.parkinglot.parkinglot.common.UserDTO;
import org.parkinglot.parkinglot.ejb.InvoiceBean;
import org.parkinglot.parkinglot.ejb.UsersBean;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

@DeclareRoles({"READ_USERS", "WRITE_USERS"})
@ServletSecurity(value = @HttpConstraint(rolesAllowed={"READ_USERS"}),
        httpMethodConstraints = {@HttpMethodConstraint(value = "POST", rolesAllowed = {"WRITE_USERS"})})
@WebServlet(name = "Users", value = "/Users")
public class Users extends HttpServlet
{
    @Inject
    UsersBean usersBean;

    @Inject
    InvoiceBean invoiceBean;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws
            ServletException, IOException
    {
        List<UserDTO> users = usersBean.findAllUsers();
        request.setAttribute("users", users);

        if(!invoiceBean.getUserIDs().isEmpty())
        {
            Collection<String> usernames =
                usersBean.findUsernamesByUserIDs(invoiceBean.getUserIDs());

            request.setAttribute("invoices", usernames);
        }

        request.getRequestDispatcher("/WEB-INF/pages/users.jsp").forward(request,response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws
            ServletException, IOException
    {
        String[] userIDsAsString = request.getParameterValues("user_ids");

        if(userIDsAsString != null)
        {
            List<Long> userIDs = new ArrayList<>();

            for(String userIDAsString : userIDsAsString)
                userIDs.add(Long.parseLong(userIDAsString));

            invoiceBean.getUserIDs().addAll(userIDs);
        }

        response.sendRedirect(request.getContextPath() + "/Users");
    }
}