public class Car {
    String brand;
    String model;
    int year;


    public Car(){
        brand="toyota";
        model="carolla";
        year=2015;
    }

    public Car(String brand,String model,int year){
        this.brand = brand;
        this.model = model;
        this.year = year;
    }


    void displayCar() {
        System.out.println("bran:"  + brand);
        System.out.println("model:"  + model);
        System.out.println("year:"  + year);

    }

    public static void main(String[] args) {
        Car car1 = new Car("Toyota", "Corolla", 2015);
        car1.displayCar();

        System.out.println();

        Car car2 = new Car();
        car2.displayCar();
    }
}