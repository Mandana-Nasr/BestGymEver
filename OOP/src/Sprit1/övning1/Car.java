package Sprit1.övning1;

public class Car {
    private String registration;
    private String model;
    private String manufacturer;
    private Carowner carOwner;

    public Car(Carowner carOwner, String registration, String model, String manufacturer) {
        this.carOwner = carOwner;
        this.registration = registration;
        this.model = model;
        this.manufacturer = manufacturer;
    }

    public String getRegistration() {
        return registration;
    }
    public void setRegistration(String registration) {
        this.registration = registration;
    }

    public String getModel() {
        return model;
    }
    public void setModel(String model) {
        this.model = model;
    }

    public String getManufacturer() {
        return manufacturer;
    }
    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public Carowner getCarOwner() {
        return carOwner;
    }
    public void setCarOwner(Carowner carOwner) {
        this.carOwner = carOwner;
    }

    @Override
    public String toString(){
        return "Car: " + getManufacturer()+" "+getModel()+" with "+getRegistration()+"owned by "+getCarOwner();
    }





}
