abstract class Logger {
    protected Logger next;

    public void setNext(Logger next) {
        this.next = next;
    }

    public abstract void log(String message, int level);
}

class InfoLogger extends Logger {
    public void log(String message, int level) {
        if (level <= 1) {
            System.out.println("INFO: " + message);
        }
        if (next != null) {
            next.log(message, level);
        }
    }
}

class ErrorLogger extends Logger {
    public void log(String message, int level) {
        if (level <= 2) {
            System.out.println("ERROR: " + message);
        }
        if (next != null) {
            next.log(message, level);
        }
    }
}

public class ChainExample {
    public static void main(String[] args) {
        Logger info = new InfoLogger();
        Logger error = new ErrorLogger();
        info.setNext(error);

        info.log("This is an info message", 1);
        info.log("This is an error message", 2);
    }
}