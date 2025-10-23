package Sprit1.övning1;

import java.util.ArrayList;

public class Carowner extends Person{

    private ArrayList<Car> cars=new ArrayList<>();

    public void buyingCar(Car car){
        if (!cars.contains(car)) {
            cars.add(car);
            if (car.getCarOwner()!=this) {
                car.setCarOwner(this);
            }
        }
    }


    //OKOMPLETE
    public void salingCar(Car car){
        cars.remove(car);
    }


    public Carowner(String name, int age, String address){
        super(name, age, address);
    }

}
