package org.parkinglot.parkinglot.servlets;

import jakarta.inject.Inject;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import org.parkinglot.parkinglot.common.CarPictureDTO;
import org.parkinglot.parkinglot.ejb.CarsBean;

import java.io.IOException;

@WebServlet(name = "CarPictures", value = "/CarPictures")
public class CarPictures extends HttpServlet
{
    @Inject
    CarsBean carsBean;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws
            ServletException, IOException
    {
        Integer carID = Integer.parseInt(request.getParameter("id"));
        CarPictureDTO picture = carsBean.findPictureByCarID(carID);

        if(picture != null)
        {
            response.setContentType(picture.getFileType());
            response.setContentLength(picture.getFileContent().length);
            response.getOutputStream().write(picture.getFileContent());
        }

        else
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws
            ServletException, IOException
    {
    }
}