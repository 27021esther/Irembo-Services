import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ApplicationManager manager = new ApplicationManager();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("1. Add Application");
            System.out.println("2. Approve Application");
            System.out.println("3. View Applications");
            System.out.println("4. Generate Revenue Report");
            System.out.println("5. Exit");

            int choice = scanner.nextInt();
            scanner.nextLine();

            try {
                if (choice == 1) {
                    System.out.print("Enter Application ID: ");
                    String appId = scanner.nextLine();

                    System.out.print("Enter Citizen ID: ");
                    String citizenId = scanner.nextLine();

                    System.out.print("Enter Citizen Name: ");
                    String name = scanner.nextLine();

                    System.out.println("Select Service: 1.Birth Certificate 2.Driving Test");
                    int serviceChoice = scanner.nextInt();
                    scanner.nextLine();

                    Citizen citizen = new Citizen(citizenId, name);
                    GovernmentService service;

                    if (serviceChoice == 1) {
                        service = new BirthCertificateService();
                    } else {
                        service = new DrivingTestService();
                    }

                    ServiceApplication app = new ServiceApplication(appId, citizen, service);
                    manager.addApplication(app);
                }

                else if (choice == 2) {
                    System.out.print("Enter Application ID to approve: ");
                    String id = scanner.nextLine();
                    manager.approveApplication(id);
                }

                else if (choice == 3) {
                    manager.displayAll();
                }

                else if (choice == 4) {
                    manager.generateRevenueReport();
                }

                else if (choice == 5) {
                    break;
                }

            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }

        scanner.close();
    }
}
