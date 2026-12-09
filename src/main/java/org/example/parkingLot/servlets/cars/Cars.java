package org.example.parkingLot.servlets.cars;
import jakarta.annotation.security.DeclareRoles;
import jakarta.inject.Inject;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import org.example.parkingLot.common.CarDTO;
import org.example.parkingLot.ejb.CarsBean;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@DeclareRoles({"READ_CARS", "WRITE_CARS"})
@ServletSecurity(value = @HttpConstraint(rolesAllowed={"READ_CARS"}),
        httpMethodConstraints = {@HttpMethodConstraint(value = "POST", rolesAllowed = {"WRITE_CARS"})})
@WebServlet(name = "Cars", value = "/Cars")
public class Cars extends HttpServlet
{
    @Inject
    CarsBean carsBean;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws
            ServletException, IOException
    {
        List<CarDTO> cars = carsBean.findAllCars();
        request.setAttribute("cars", cars);

        request.setAttribute("freeParkingSpots",carsBean.freeParkingSpots(CarsBean.PARKING_CAPACITY));
        request.getRequestDispatcher("/WEB-INF/pages/cars/cars.jsp").forward(request,response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws
            ServletException, IOException
    {
        String[] carIDsAsString = request.getParameterValues("car_ids");

        if(carIDsAsString != null)
        {
            List<Long> carIDs = new ArrayList<>();

            for(String carIDAsString : carIDsAsString)
                carIDs.add(Long.parseLong(carIDAsString));

            carsBean.deleteCarsByIDs(carIDs);
        }

        response.sendRedirect(request.getContextPath() + "/Cars");
    }
}