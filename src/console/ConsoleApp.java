package console;

import java.util.Scanner;
import model.*;
import repository.*;
import service.*;
import concurrency.KitchenQueue;

public class ConsoleApp {

    private Scanner sc = new Scanner(System.in);

    public void startApplication() {

        UserRepository userRepository = new UserRepository();
        MenuRepository menuRepository = new MenuRepository();
        OrderRepository orderRepository = new OrderRepository();
        PaymentRepository paymentRepository = new PaymentRepository();

        AuthService authService = new AuthService(userRepository);
        MenuService menuService = new MenuService(menuRepository);
        CartService cartService = new CartService();
        PaymentService paymentService = new PaymentService(paymentRepository);
        TokenService tokenService = new TokenService();

        OrderService orderService = new OrderService(
                orderRepository,
                cartService,
                paymentService,
                tokenService);

        TrackingService trackingService = new TrackingService(orderRepository);

        KitchenQueue kitchenQueue = new KitchenQueue(orderRepository);

        KitchenMenu kitchenMenu = new KitchenMenu(
                kitchenQueue,
                orderRepository,
                sc);

        int choice;

        do {

            System.out.println("\n==================================");
            System.out.println(" COLLEGE CANTEEN MANAGEMENT SYSTEM");
            System.out.println("==================================");

            System.out.println("1. Student Registration");
            System.out.println("2. Student Login");
            System.out.println("3. Staff Login");
            System.out.println("4. Kitchen Dashboard");
            System.out.println("5. Exit");

            choice = readInt("Enter your choice: ");

            switch (choice) {                

case 1: 
    String name;

    do {
        System.out.print("Enter name: ");
        name = sc.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Name cannot be empty. Try again.");
        }
    } while (name.isEmpty());

    String email;

    while (true) {
        System.out.print("Enter Gmail: ");
        email = sc.nextLine().trim();

        if (!email.matches("^[A-Za-z0-9._%+-]+@gmail\\.com$")) {
            System.out.println("Invalid Gmail. Use a valid @gmail.com format.");
            continue;
        }

        if (userRepository.emailExists(email)) {
            System.out.println("Gmail already registered. Try another.");
            continue;
        }

        break;
    }

    String password;

    do {
        System.out.print("Enter password (minimum 8 characters): ");
        password = sc.nextLine();

        if (password.length() < 8) {
            System.out.println("Password must contain at least 8 characters.");
        }
    } while (password.length() < 8);

    String studentId;

    while (true) {
        System.out.print("Enter student ID (e.g. ST001): ");
        studentId = sc.nextLine().trim();

        if (!studentId.matches("ST\\d{3}")) {
            System.out.println("Invalid ID. Format must be ST followed by 3 digits.");
            continue;
        }

        if (userRepository.studentIdExists(studentId)) {
            System.out.println("Student ID already exists. Try another.");
            continue;
        }

        break;
    }

    String course;

    do {
        System.out.print("Enter course: ");
        course = sc.nextLine().trim();

        if (course.isEmpty()) {
            System.out.println("Course cannot be empty. Try again.");
        }
    } while (course.isEmpty());

    int year;

    while (true) {
        year = readInt("Enter year (4 digits): ");

        if (year >= 1000 && year <= 9999) {
            break;
        }

        System.out.println("Year must contain exactly 4 digits. Try again.");
    }

    authService.registerStudent(
        name, email, password, studentId, course, year
    );

    break;

                case 2:

                    System.out.print("Enter email: ");
                    email = sc.nextLine();

                    System.out.print("Enter password: ");
                    password = sc.nextLine();

                    User studentUser = authService.login(email, password);

                    if (studentUser instanceof Student) {

                        Student student = (Student) studentUser;

                        StudentMenu studentMenu = new StudentMenu(
                                menuService,
                                sc,
                                student,
                                cartService,
                                orderService,
                                trackingService,
                                kitchenQueue);

                        studentMenu.displayMenu();

                    } else if (studentUser != null) {

                        System.out.println(
                                "This account is not a student account.");
                    }

                    break;

                case 3:

                    System.out.print("Enter staff email: ");
                    email = sc.nextLine();

                    System.out.print("Enter password: ");
                    password = sc.nextLine();

                    User staffUser = authService.login(email, password);

                    if (staffUser instanceof Staff) {

                        StaffMenu staffMenu = new StaffMenu(menuService, sc);

                        staffMenu.displayMenu();

                    } else if (staffUser != null) {

                        System.out.println(
                                "This account is not a staff account.");
                    }

                    break;

                case 4:

                    kitchenMenu.showKitchenMenu();

                    break;

                case 5:

                    System.out.println(
                            "Thank you for using our application!");

                    break;

                default:

                    System.out.println("Invalid choice!");

            }

        } while (choice != 5);

    }

    private int readInt(String message) {

        while (true) {

            try {

                System.out.print(message);

                return Integer.parseInt(sc.nextLine());

            } catch (NumberFormatException e) {

                System.out.println("Please enter a valid number.");

            }
        }
    }
}