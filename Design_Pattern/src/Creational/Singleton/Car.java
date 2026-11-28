package Creational.Singleton;

public class Car {

    private static volatile Car instance; // volatile : that for shearing memory (when tow thread access to the stored memory)
    private String title ;
    private String manufacturer;
    private int release_date ;

    private Car(String title , String manufacturer , int release_date){
        this.manufacturer = manufacturer;
        this.release_date = release_date;
        this.title = title;
    }

    public static Car getInstance(String title  , String manufacturer  , int release_date){
        Car result = instance; // to do not access the memory twice , just one time
        if (result == null){ // this for make sure that other threads which the result is not null to do not wait
            synchronized (Car.class){ // this synchronized Block for multithreading when they try to access to this
                result = instance;
                if (result == null){
                    instance = result = new Car(title,manufacturer,release_date);
                }
            }
        }
        return result;
    }



    public String getTitle() {
        return title;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public int getRelease_date() {
        return release_date;
    }
}
