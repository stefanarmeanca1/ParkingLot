package org.example.parkingLot.ejb;

import jakarta.ejb.EJBException;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.example.parkingLot.entities.Car;
import org.example.parkingLot.entities.CarPicture;
import org.example.parkingLot.entities.User;
import org.example.parkingLot.common.CarDTO;
import org.example.parkingLot.common.CarPictureDTO;

import java.util.Collection;
import java.util.List;
import java.util.ArrayList;
import java.util.logging.Logger;

@Stateless
public class CarsBean
{
    private static final Logger LOG = Logger.getLogger(CarsBean.class.getName());
    public static final int PARKING_CAPACITY = 50;

    @PersistenceContext
    EntityManager entitiyManager;

    public Long numberOfCars()
    {
        return entitiyManager.createQuery(
                "SELECT COUNT(c) FROM Car c",
                Long.class).getSingleResult();
    }

    public Long freeParkingSpots(int capacity)
    {
        return Math.max(0, capacity - numberOfCars());
    }

    List<CarDTO> copyCarsToDTO(List<Car> cars)
    {
        List<CarDTO> carDTOs = new ArrayList<>();

        for (Car car : cars) {
            CarDTO carDTO = new CarDTO(car.getId(),
                    car.getLicensePlate(),
                    car.getParkingSpot(),
                    car.getOwner().getUsername());

            carDTOs.add(carDTO);
        }

        return carDTOs;
    }

    public List<CarDTO> findAllCars()
    {
        LOG.info("findAllCars");

        try
        {
            TypedQuery<Car> typedQuery = entitiyManager.createQuery("SELECT c FROM Car c", Car.class);
            List<Car> cars = typedQuery.getResultList();

            return copyCarsToDTO(cars);
        }

        catch (Exception ex)
        {
            throw new EJBException(ex);
        }
    }

    public CarDTO findByID(Long id)
    {
        LOG.info("findByID");
        try
        {
            Car car = entitiyManager.find(Car.class, id);

            if(car == null) return null;
            return new CarDTO(car.getId(),
                              car.getLicensePlate(),
                              car.getParkingSpot(),
                              car.getOwner().getUsername());
        }


        catch (Exception ex)
        {
            throw new EJBException(ex);
        }
    }

    public void createCar(String licensePlate, String parkingSpot, Long userId)
    {
        LOG.info("createCar");

        if(freeParkingSpots(PARKING_CAPACITY) == 0)
            throw new IllegalStateException("The parking lot is full");

        Car car = new Car();
        car.setLicensePlate(licensePlate);
        car.setParkingSpot(parkingSpot);

        User user = entitiyManager.find(User.class, userId);
        user.getCars().add(car);
        car.setOwner(user);

        entitiyManager.persist(car);
    }

    public void updateCar
            (Long carId,
            String licensePlate,
            String parkingSpot,
            Long userId)
    {
        LOG.info("updateCar");

        Car car = entitiyManager.find(Car.class, carId);
        car.setLicensePlate(licensePlate);
        car.setParkingSpot(parkingSpot);

        // remove this car from the old owner
        User oldUser = car.getOwner();
        oldUser.getCars().remove(car);

        // add the car to its new owner
        User user = entitiyManager.find(User.class, userId);
        user.getCars().add(car);
        car.setOwner(user);
    }

    /*
    The delete written this way relies on the information
    that the relationship between the Car and the User
    is kept by the Car. If we no longer have this constraint,
    we need to also find the User and remove the Car from the
    user's list of Cars.
    */
    public void deleteCarsByIDs(Collection<Long> carIDs)
    {
        LOG.info("deleteCarsByIDs");

        for(Long carID : carIDs)
        {
            Car car = entitiyManager.find(Car.class, carID);
            entitiyManager.remove(car);
        }
    }

    public void addPictureToCar
            (Long carID,
             String fileName,
             String fileType,
             byte[] fileContent)
    {
        LOG.info("addPhotoToCar");

        CarPicture picture = new CarPicture();
        picture.setFileName(fileName);
        picture.setFileType(fileType);
        picture.setFileContent(fileContent);

        Car car = entitiyManager.find(Car.class, carID);
        if(car.getPicture() != null)
            entitiyManager.remove(car.getPicture());

        car.setPicture(picture);
        picture.setCar(car);

        entitiyManager.persist(picture);
    }

    public CarPictureDTO findPictureByCarID(Integer carID)
    {
        List<CarPicture> pictures = entitiyManager
                .createQuery("SELECT p FROM CarPicture p where p.car.id = :id", CarPicture.class)
                .setParameter("id", carID)
                .getResultList();

        if(pictures.isEmpty())
            return null;

        CarPicture picture = pictures.get(0);

        return new CarPictureDTO(picture.getId(),
                                 picture.getFileName(),
                                 picture.getFileType(),
                                 picture.getFileContent());
    }
}











































