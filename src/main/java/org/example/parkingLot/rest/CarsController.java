package org.example.parkingLot.rest;

import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import org.example.parkingLot.common.CarDTO;
import org.example.parkingLot.ejb.CarsBean;

import java.awt.*;
import java.util.List;

@Path("/cars")
@RolesAllowed("READ_CARS")
public class CarsController
{
    @Inject
    CarsBean carsBean;

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<CarDTO> findAllCars()
    {
        return carsBean.findAllCars();
    }

    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public CarDTO findCar(@PathParam("id") Long id)
    {
        return carsBean.findByID(id);
    }
}
