package org.example.parkingLot.servlets.cars;

import jakarta.ejb.EJBException;
import jakarta.inject.Inject;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import org.example.parkingLot.common.UserDTO;
import org.example.parkingLot.ejb.ValidationBean;
import org.example.parkingLot.ejb.CarsBean;
import org.example.parkingLot.ejb.UsersBean;

import java.io.IOException;
import java.util.List;

@ServletSecurity(value = @HttpConstraint(rolesAllowed = {"WRITE_CARS"}))
@WebServlet(name = "AddCar", value = "/AddCar")
public class AddCar extends HttpServlet
{
    @Inject
    UsersBean usersBean;

    @Inject
    CarsBean carsBean;

    @Inject
    ValidationBean validationBean;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws
            ServletException, IOException
    {
        if(carsBean.freeParkingSpots(CarsBean.PARKING_CAPACITY) == 0)
        {
            response.sendRedirect(request.getContextPath() + "/Cars");
            return;
        }

        List<UserDTO> users = usersBean.findAllUsers();

        request.setAttribute("users", users);
        request.getRequestDispatcher("/WEB-INF/pages/cars/addCar.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException
    {
        if (carsBean.freeParkingSpots(CarsBean.PARKING_CAPACITY) == 0)
        {
            response.sendRedirect(request.getContextPath() + "/Cars");
            return;
        }

        String licensePlate = request.getParameter("license_plate");
        String parkingSpot = request.getParameter("parking_spot");
        Long userId = Long.parseLong(request.getParameter("owner_id"));

        try
        {
            carsBean.createCar(licensePlate, parkingSpot, userId);

            response.sendRedirect(request.getContextPath() + "/Cars");
        }
        catch (EJBException ex)
        {
            List<String> errors = validationBean.getValidationErrors(ex);

            if (errors.isEmpty())
                throw ex;

            request.setAttribute("errors", errors);
            request.setAttribute("users", usersBean.findAllUsers());

            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);

            request.getRequestDispatcher("/WEB-INF/pages/cars/addCar.jsp")
                    .forward(request, response);
        }
    }
}