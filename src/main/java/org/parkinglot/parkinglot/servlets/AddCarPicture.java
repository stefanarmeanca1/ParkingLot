package org.parkinglot.parkinglot.servlets;

import jakarta.inject.Inject;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import org.parkinglot.parkinglot.common.CarDTO;
import org.parkinglot.parkinglot.ejb.CarsBean;

import java.io.IOException;

@MultipartConfig
@WebServlet(name = "AddCarPicture", value = "/AddCarPicture")
public class AddCarPicture extends HttpServlet
{
    @Inject
    CarsBean carsBean;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws
            ServletException, IOException
    {
        Long carID = Long.parseLong(request.getParameter("id"));
        CarDTO car = carsBean.findByID(carID);

        request.setAttribute("car",car);
        request.getRequestDispatcher("/WEB-INF/pages/addCarPicture.jsp")
                .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws
            ServletException, IOException
    {
        Long carID = Long.parseLong(request.getParameter("car_id"));
        Part filePart = request.getPart("file");
        String fileName = filePart.getSubmittedFileName();
        String fileType =  filePart.getContentType();
        long fileSize = filePart.getSize();
        byte[] fileContent = new byte[(int)fileSize];
        filePart.getInputStream().read(fileContent);

        carsBean.addPictureToCar(carID, fileName, fileType, fileContent);
        response.sendRedirect(request.getContextPath() + "/Cars");
    }
}