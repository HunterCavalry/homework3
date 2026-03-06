class Car {
    private String engine;
    private String color;
    private int doors;
    private boolean sunroof;

    private Car(Builder builder) {
        this.engine = builder.engine;
        this.color = builder.color;
        this.doors = builder.doors;
        this.sunroof = builder.sunroof;
    }

    public static class Builder {
        private String engine;
        private String color;
        private int doors;
        private boolean sunroof;

        public Builder setEngine(String engine) {
            this.engine = engine;
            return this;
        }

        public Builder setColor(String color) {
            this.color = color;
            return this;
        }

        public Builder setDoors(int doors) {
            this.doors = doors;
            return this;
        }

        public Builder setSunroof(boolean sunroof) {
            this.sunroof = sunroof;
            return this;
        }

        public Car build() {
            return new Car(this);
        }
    }

    @Override
    public String toString() {
        return "Car [engine=" + engine + ", color=" + color + ", doors=" + doors + ", sunroof=" + sunroof + "]";
    }
}

public class BuilderExample {
    public static void main(String[] args) {
        Car car = new Car.Builder()
                .setEngine("V8")
                .setColor("Black")
                .setDoors(2)
                .setSunroof(true)
                .build();

        System.out.println(car);

        Car car2 = new Car.Builder()
                .setEngine("I4")
                .setColor("Blue")
                .setDoors(4)
                .setSunroof(false)
                .build();

        System.out.println(car2);
    }
}