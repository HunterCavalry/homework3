interface NewCar {
    String getDescription();
    double getPrice();
}

class BasicNewCar implements NewCar {
    @Override
    public String getDescription() {
        return "Basic New Car";
    }

    @Override
    public double getPrice() {
        return 20000.0;
    }
}

abstract class NewCarDecorator implements NewCar {
    protected NewCar decoratedNewCar;

    public NewCarDecorator(NewCar newCar) {
        this.decoratedNewCar = newCar;
    }

    @Override
    public String getDescription() {
        return decoratedNewCar.getDescription();
    }

    @Override
    public double getPrice() {
        return decoratedNewCar.getPrice();
    }
}

class SunroofDecorator extends NewCarDecorator {
    public SunroofDecorator(NewCar newCar) {
        super(newCar);
    }

    @Override
    public String getDescription() {
        return decoratedNewCar.getDescription() + ", Sunroof";
    }

    @Override
    public double getPrice() {
        return decoratedNewCar.getPrice() + 1500.0;
    }
}

class LeatherSeatsDecorator extends NewCarDecorator {
    public LeatherSeatsDecorator(NewCar newCar) {
        super(newCar);
    }

    @Override
    public String getDescription() {
        return decoratedNewCar.getDescription() + ", Leather Seats";
    }

    @Override
    public double getPrice() {
        return decoratedNewCar.getPrice() + 1200.0;
    }
}

class SportsWheelsDecorator extends NewCarDecorator {
    public SportsWheelsDecorator(NewCar newCar) {
        super(newCar);
    }

    @Override
    public String getDescription() {
        return decoratedNewCar.getDescription() + ", Sports Wheels";
    }

    @Override
    public double getPrice() {
        return decoratedNewCar.getPrice() + 800.0;
    }
}

public class DecoratorExample {
    public static void main(String[] args) {
        NewCar basicNewCar = new BasicNewCar();
        System.out.println(basicNewCar.getDescription() + " costs $" + basicNewCar.getPrice());

        NewCar sunroofNewCar = new SunroofDecorator(basicNewCar);
        System.out.println(sunroofNewCar.getDescription() + " costs $" + sunroofNewCar.getPrice());

        NewCar leatherSeatsNewCar = new LeatherSeatsDecorator(basicNewCar);
        System.out.println(leatherSeatsNewCar.getDescription() + " costs $" + leatherSeatsNewCar.getPrice());

        NewCar sportsWheelsNewCar = new SportsWheelsDecorator(basicNewCar);
        System.out.println(sportsWheelsNewCar.getDescription() + " costs $" + sportsWheelsNewCar.getPrice());

        NewCar fullyLoadedNewCar = new SportsWheelsDecorator(new LeatherSeatsDecorator(sunroofNewCar));
        System.out.println(fullyLoadedNewCar.getDescription() + " costs $" + fullyLoadedNewCar.getPrice());
    }
}