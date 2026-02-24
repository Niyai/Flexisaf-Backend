interface TimeCalculator {
    int calculateHours(int days);
    void displayTime(int hours);
}

class CalculatorImpl implements TimeCalculator {
    @Override
    public int calculateHours(int days) {
        return days * 24;
    }

    @Override
    public void displayTime(int hours) {
        System.out.println("Calculated Total Hours: " + hours);
    }
}

public class InterfaceApp {
    public static void main(String[] args) {
        CalculatorImpl calc = new CalculatorImpl();
        int result = calc.calculateHours(5);
        calc.displayTime(result);
    }
}