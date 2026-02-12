import java.util.*;
import java.io.*;

public class ApplicationManager {
    private final List<ServiceApplication> applications;
    private final String fileName = "applications.txt";

    public ApplicationManager() {
        applications = new ArrayList<>();
        loadFromFile();
    }

    public void addApplication(ServiceApplication app) {
        applications.add(app);
        saveToFile();
    }

    public void approveApplication(String id) throws ApplicationNotFoundException, ServiceApplication.InvalidStatusException, RuntimeException {
        ServiceApplication app = findApplication(id);
        try {
            app.approve();
        } catch (ServiceApplication.InvalidStatusException e) {
            throw new RuntimeException(e);
        }
        saveToFile();
    }

    public ServiceApplication findApplication(String id) throws ApplicationNotFoundException {
        for (ServiceApplication app : applications) {
            if (app.getApplicationId().equals(id)) {
                return app;
            }
        }
        throw new ApplicationNotFoundException("Application not found");
    }

    public void displayAll() {
        for (ServiceApplication app : applications) {
            System.out.println(app);
        }
    }

    public double calculateTotalRevenue() {
        double total = 0;
        for (ServiceApplication app : applications) {
            if (app.getStatus() == ApplicationStatus.APPROVED) {
                total += app.getService().getServiceFee();
            }
        }
        return total;
    }

    public void generateRevenueReport() {
        double birthTotal = 0;
        double drivingTotal = 0;

        for (ServiceApplication app : applications) {
            if (app.getStatus() == ApplicationStatus.APPROVED) {
                if (app.getService() instanceof BirthCertificateService) {
                    birthTotal += app.getService().getServiceFee();
                } else if (app.getService() instanceof DrivingTestService) {
                    drivingTotal += app.getService().getServiceFee();
                }
            }
        }

        try {
            PrintWriter writer = new PrintWriter(new FileWriter("revenue_report.txt"));
            writer.println("Revenue Report");
            writer.println("Total Revenue: " + calculateTotalRevenue());
            writer.println("Birth Certificate Revenue: " + birthTotal);
            writer.println("Driving Test Revenue: " + drivingTotal);
            writer.close();
        } catch (IOException e) {
            System.out.println("Error writing report");
        }
    }

    private void saveToFile() {
        try {
            PrintWriter writer = new PrintWriter(new FileWriter(fileName));
            for (ServiceApplication app : applications) {
                writer.println(app.toFileString());
            }
            writer.close();
        } catch (IOException e) {
            System.out.println("Error saving file");
        }
    }

    private void loadFromFile() {
        try {
            File file = new File(fileName);
            if (!file.exists()) {
                return;
            }
            Scanner scanner = new Scanner(file);
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                ServiceApplication app = ServiceApplication.fromFileString(line);
                applications.add(app);
            }
            scanner.close();
        } catch (Exception e) {
            System.out.println("Error loading file");
        }
    }
}
