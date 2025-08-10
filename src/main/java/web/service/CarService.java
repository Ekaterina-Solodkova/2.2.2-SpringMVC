package web.service;

import web.model.Car;

import java.util.List;

public interface CarService {
    int getNumberOfAllCars();

    List<Car> getCars(int count);
}
