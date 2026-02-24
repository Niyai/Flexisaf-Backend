public class AdvancedApp {
    private String privateData = "Encapsulated Secret"; // Access modifier

    // Nested Class
    class InnerClass {
        void accessPrivate() {
            System.out.println("Inner class accessing: " + privateData);
        }
    }

    public void demo() {
        // Anonymous Class
        Runnable runner = new Runnable() {
            @Override
            public void run() {
                System.out.println("Anonymous class executing its own logic.");
            }
        };
        runner.run();
    }

    public static void main(String[] args) {
        AdvancedApp app = new AdvancedApp();
        
        // Instantiating Nested Class
        AdvancedApp.InnerClass inner = app.new InnerClass();
        inner.accessPrivate();
        
        // Running Anonymous Class
        app.demo();
    }
}