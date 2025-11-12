public class Temperature {
    double celsius;

    public Temperature(double celsius) {
        this.celsius = celsius;
    }

    public double toFahrenheit() {
        return (celsius * 9 / 5) + 32;
    }


    public void display() {
        System.out.println("Température en Celsius : " + celsius + " °C");
        System.out.println("Température en Fahrenheit : " + toFahrenheit() + " °F");
    }

    public static void main(String[] args) {
        Temperature temp1 = new Temperature(25);
        Temperature temp2 = new Temperature(0);
        Temperature temp3 = new Temperature(-10);

        temp1.display();
        System.out.println("----------------");
        temp2.display();
        System.out.println("----------------");
        temp3.display();
    }
}

