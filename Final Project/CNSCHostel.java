import java.util.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;

public class CNSCHostel{

    public static final String RESET = "\u001B[0m";
    public static final String GREEN = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String BLUE = "\u001B[34m";
    public static final String RED = "\u001B[31m";
    public static final String ORANGE = "\u001B[38;5;214m";
    private static final String YO = "\u001B[38;5;178m";
    private static final String WHITE = "\u001B[37m";

    static final int consoleWidth = 160;
    static final int consoleWidthB = 165;
    static final int consoleWidthC = 165;
    static final int consoleWidthD = 175;

    static Scanner sc = new Scanner(System.in);

    static String userName = "admin"; 
    static String pass = "123";

    public static void main(String []args) {
        String startArt = """




        





                                                                      
                                                    ░██╗░░░░░░░██╗███████╗██╗░░░░░░█████╗░░█████╗░███╗░░░███╗███████╗   
                                                    ░██║░░██╗░░██║██╔════╝██║░░░░░██╔══██╗██╔══██╗████╗░████║██╔════╝   
                                                    ░╚██╗████╗██╔╝█████╗░░██║░░░░░██║░░╚═╝██║░░██║██╔████╔██║█████╗░░   
                                                    ░░████╔═████║░██╔══╝░░██║░░░░░██║░░██╗██║░░██║██║╚██╔╝██║██╔══╝░░   
                                                    ░░╚██╔╝░╚██╔╝░███████╗███████╗╚█████╔╝╚█████╔╝██║░╚═╝░██║███████╗   
                                                    ░░░╚═╝░░░╚═╝░░╚══════╝╚══════╝░╚════╝░░╚════╝░╚═╝░░░░░╚═╝╚══════╝   
                                                                        ┌──────────────────────────┐                     
                                                                        │ \u001B[37mType 'enter' to continue\u001B[0m \u001B[38;5;214m│                     
                                                                        └──────────────────────────┘\u001B[0m                     
    """;
            System.out.println(ORANGE+ startArt+ RESET);

            while (true) {
                System.out.print(" ".repeat(consoleWidthC / 2 - 5));  
                String enter = sc.nextLine().trim().toLowerCase();
    
                if (enter.equals("enter")) {
                    System.out.println(" ");
                    loadingScreen("Loading");
                    startInterface();
                    break; 
                } else {
                    System.out.println(centerText(RED+"Invalid input. Please type 'enter'."+RESET, consoleWidthD));
                }
            }
            sc.close();
    }

    public static void startInterface(){
        clearScreen();
      String msArt = """
                                                                                                                                                            
                                                             \u001B[38;5;178m┌────────┐  ┌──┐     ┌──┐  ┌────────┐   ┌────────┐               
                                                            ┌┘████████└┐ │██└┐    │██│ ┌┘████████└┐ ┌┘████████└┐              
                                                            │█├──────┐█│ │███└┐   │██│ │█┌──────┐█│ │█├──────┐█│              
                                                            │█│      │█│ │██ █└┐  │██│ │█│      └─┘ │█│      │█│              
                                                            │█│      └─┘ │██┌┐█└┐ │██│ │█└───────┐  │█│      └─┘              
                                                            │█│          │██│└┐█└┐│██│ └┐████████└┐ │█│                       
                                                            │█│      ┌─┐ │██│ └┐█└┘██│  └───────┐█│ │█│      ┌─┐              
                                                            │█│      │█│ │██│  └┐█ ██│ ┌─┐      │█│ │█│      │█│              
                                                            │█└──────┘█│ │██│   └┐███│ │█└──────┘█│ │█└──────┘█│              
                                                            └┐████████┌┘ │██│    └┐██│ └┐████████┌┘ └┐████████┌┘              
                                                             └────────┘  └──┘     └──┘  └────────┘   └────────┘               
                                                ┌──┐      ┌──┐  ┌────────┐   ┌────────┐  ┌──────────┐ ┌─────────┐ ┌──┐        
                                                │██│      │██│ ┌┘████████└┐ ┌┘████████└┐ │██████████│ │█████████│ │██│        
                                                │██│      │██│ │█┌──────┐█│ │█┌──────┐█│ └───┐██┌───┘ │█┌───────┘ │██│        
                                                │██│      │██│ │█│      │█│ │█│      └─┘     │██│     │█│         │██│        
                                                │██└──────┘██│ │█│      │█│ │█└───────┐      │██│     │█└────┐    │██│        
                                                │████████████│ │█│      │█│ └┐████████└┐     │██│     │██████│    │██│        
                                                │██┌──────┐██│ │█│      │█│  └───────┐█│     │██│     │█┌────┘    │██│        
                                                │██│      │██│ │█│      │█│ ┌─┐      │█│     │██│     │█│         │██│        
                                                │██│      │██│ │█└──────┘█│ │█└──────┘█│     │██│     │█└───────┐ │██└──────┐ 
                                                │██│      │██│ └┐████████┌┘ └┐████████┌┘     │██│     │█████████│ │█████████│ 
                                                └──┘      └──┘  └────────┘   └────────┘      └──┘     └─────────┘ └─────────┘\u001B[0m 
                                                                                                                            
                                                \u001B[31m│███████████████████████████████████████████████████████████████████████████│ 
                                                └─────────────────────┐                              ┌──────────────────────┘ 
                                                                      │█▀▀█ █▀▀█ █▀▀█ █ █ █ █▀▀▄ █▀▀▀│                        
                                                                      │█▀▀█ █  █ █  █ █▀▄ █ █  █ █ ▀█│                        
                                                                      │▀▀▀▀ ▀▀▀▀ ▀▀▀▀ ▀ ▀ ▀ ▀  ▀ ▀▀▀▀│                        
                                                                      │                              │                        
                                                                      │      \u001B[37m[1] Admin Login\u001B[0m         \u001B[31m│                        
                                                                      │                              │                        
                                                                      │\u001B[0m      \u001B[37m[2] Customer Service\u001B[0m    \u001B[31m│                        
                                                                      │                              │                        
                                                                      │\u001B[0m      \u001B[37m[3] Exit\u001B[0m                \u001B[31m│                        
                                                                      │                              │                        
                                                                      └──────────────────────────────┘\u001B[0m                                         
    """;
          System.out.println(RED + msArt + RESET);
          int choice;

while (true) {
    System.out.print(centerText("Choose an option: ", consoleWidthB));
    
    if (sc.hasNextInt()) {
        choice = sc.nextInt();
        sc.nextLine(); 

        if (choice == 1) {
            System.out.println(" ");
            loadingScreen("Loading");
            adminScreen();
            break;
        } else if (choice == 2) {
            System.out.println(" ");
            loadingScreen("Loading");
            hostelService.options();
            break;
        } else if (choice == 3) {
            System.out.println(" ");
            loadingScreen("Loading");
            if (confirmExit()) {
                System.out.println(" ");
                loadingScreen("Exiting the program");
                Exit();
                System.exit(0);
            } else {
                System.out.println(" ");
                loadingScreen("Returning to the menu");
                startInterface();
            }
        } else {
            System.out.println(centerText(RED + "Invalid input. Please try again." + RESET, consoleWidthD));
        }

    } else {
        sc.nextLine(); 
        System.out.println(centerText(RED + "Invalid input. Please enter a number." + RESET, consoleWidthD));
    }
}
}

      public static String format(String str) {
        String border = "      ──────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────\n";

        int spaces = (border.length() - str.length()) / 2;

        String centeredStr = String.format("%" + (spaces + str.length()) + "s", str);

        return border + "\n" + centeredStr + "\n\n" + border;
      }

      public static String centerText(String text, int width) {
        int padding = (width - text.length()) / 2;
        return " ".repeat(Math.max(0, padding)) + text;
      }

      public static void loadingScreen() {
          loadingScreen("\nLoading");
      }
  
      public static void loadingScreen(String message) {
          String[] loadingMessages = {".", "..", "..."};
  
          for (int i = 0; i < 10; i++) {
              String loadingText = message + loadingMessages[i % loadingMessages.length];
              System.out.print("\r" + centerText(loadingText, consoleWidthB));
              try {
                  Thread.sleep(500);
              } catch (InterruptedException e) {
                  Thread.currentThread().interrupt();
                  System.out.println("Thread interrupted.");
                  break;
              }
          }
          System.out.println();
      }

      public static void delayOneSecond() {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

      public static void waitForEnter() {
        System.out.print(centerText("Press 'enter' to continue ", consoleWidthC));
        sc.nextLine();
    }

        public static void clearScreen() {
    // For Windows
        if (System.getProperty("os.name").toLowerCase().contains("win")) {
            try {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } catch (Exception e) {
                System.out.println("Error clearing screen: " + e.getMessage());
            }
        } else { // For Unix/Linux/Mac
            System.out.print("\033[H\033[2J");
            System.out.flush();
        }
    }

    
      public static boolean confirmExit() {
        while (true) {
            System.out.println("\n" + centerText("Are you sure you want to exit?", consoleWidthC));
            System.out.println(centerText("[1] Confirm", consoleWidthC));
            System.out.println(centerText("[2] Cancel", consoleWidthC));
            System.out.print(centerText("> ", consoleWidthC));  
            System.out.flush();  

            if (!sc.hasNextInt()) {
                System.out.println(centerText(RED+"Invalid input. Please enter [1] or [2]."+RESET, consoleWidth));
                sc.next(); 
                continue;
            }

            int input = sc.nextInt();
            sc.nextLine(); 

            if (input == 1) {
                return true;
            } else if (input == 2) {
                System.out.println(" ");
                loadingScreen("Returning to the menu");
                startInterface();
            } else {
                System.out.println(centerText(RED+"Invalid input. Please enter [1] or [2]."+RESET, consoleWidthC));
            }
        }
    }

      public static void Exit() {
        clearScreen();
        String exitArt = """





                                           ░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░ 
                                          ░░░████████│░░░████████└┐░░████████└┐░████████└┐░████████└┐░██│░░░░░██│░████████│░██│░░
                                          ░░██┌──────┘░░██│░░░░░██│░██│░░░░░██│░██│░░░░██│░██│░░░░██│░██│░░░░░██│░██├─────┘░██│░░
                                          ░░██│░░░░░░░░░██│░░░░░██│░██│░░░░░██│░██│░░░░██│░██│░░░░██│░██│░░░░░██│░██│░░░░░░░██│░░
                                          ░░██│░░█████│░██│░░░░░██│░██│░░░░░██│░██│░░░░██│░████████─┤░░████████┌┘░██████│░░░██│░░
                                          ░░██│░░░░░██│░██│░░░░░██│░██│░░░░░██│░██│░░░░██│░██│░░░░██│░░░░░██┌──┘░░██├───┘░░░██│░░
                                          ░░██│░░░░░██│░██│░░░░░██│░██│░░░░░██│░██│░░░░██│░██│░░░░██│░░░░░██│░░░░░██│░░░░░░░──┤░░
                                          ░░░████████┌┘░░████████┌┘░░████████┌┘░████████┌┘░████████┌┘░░░░░██│░░░░░████████│░██│░░
                                          ░░░────────┘░░░────────┘░░░────────┘░░────────┘░░────────┘░░░░░░──┘░░░░░────────┘░──┘░░
                                           ░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░ 

    """;
        System.out.println(RED + exitArt + RESET);
    }

    public static void adminScreen(){
        clearScreen();

      String alert = "          Login failed, please try again.";
      String alertSuccess = "           Login successful.";

      String adminArt = """





                                                                            █   █ █▀▀ █   █▀▀▀ █▀▀█ █▀█▀█ █▀▀  
                                                                            █ █ █ █▀▀ █   █    █  █ █ █ █ █▀▀  
                                                                             ▀ ▀  ▀▀▀ ▀▀▀ ▀▀▀▀ ▀▀▀▀ ▀   ▀ ▀▀▀  
                                                                            █████████████████████████████████  
                                                                                                                
                                                                            \u001B[37mPlease enter the valid credentials\u001B[0m 
          """;
      System.out.println(YELLOW + adminArt + RESET);

      System.out.print(centerText("Enter admin username: ", consoleWidth));
      String inputUsername = sc.nextLine();

      System.out.print(centerText(" Enter system password: ", consoleWidth));
      String inputPass = sc.nextLine();

      int attempts = 0;

      while (!inputPass.trim().equals(pass) || !inputUsername.trim().equals(userName)){
        System.out.println(RED+format(alert)+RESET);

        System.out.print(centerText("Enter admin username: ", consoleWidthC));
        inputUsername = sc.nextLine();

        System.out.print(centerText(" Enter system password: ", consoleWidthC));
        inputPass = sc.nextLine();
        attempts++;
        if (attempts>3){
            System.out.println(centerText("Exceeded the number of attempts returning to home screen.", consoleWidthC));
            Returner();
        }
    }
    if (inputPass.equals(pass)&&inputUsername.equals(userName)){
        System.out.println(GREEN+format(alertSuccess)+RESET);
        new Admin();
    }else if (hostelService.names.isEmpty()){
        System.out.println(GREEN + format(" No Existing Request ") + RESET);
        Returner();
    }
  }

  public static void Returner(){

    System.out.println(" ");
    System.out.println(centerText("Would you like to return to home screen? ", consoleWidthC));
    System.out.println(centerText("[1] Yes", consoleWidthC));
    System.out.println(centerText("[2] No", consoleWidthC));

    System.out.print(centerText("Enter here: ", consoleWidthC));
    boolean run = false;
    int decision = 0;
    while (!run){
        try {
            decision = sc.nextInt();
            while (decision<1||decision>2){
                System.out.print(RED + centerText("Invalid input. Please enter [1] or [2]: ", consoleWidthB) + RESET);
                decision = sc.nextInt();
            }
            run = true;
        }catch (Exception e){
            System.out.print(RED + centerText( "Invalid input. Please try again: ", consoleWidthB) + RESET);
            sc.next();
        }
    }
    if (decision==1){
        System.out.println(" ");
            loadingScreen("Returning");
            startInterface();
    } else {
        Exit();
    }
  }

  public static void printInfo(String name) {
    System.out.println("");
    String[] data = hostelService.info.get(name);
    System.out.println(GREEN + centerText("The booking data for: ", consoleWidthC) + RESET);

    if (data == null) {
        System.out.println(RED + centerText("No booking data available.", consoleWidthC) + RESET);
        return;
    }

    boolean isRejected = name.endsWith(" Rejected");
    boolean isApproved = name.endsWith(" Approved");

    String displayName = isApproved ? GREEN + name + RESET :
                         isRejected ? RED + name + RESET :
                         name;

    System.out.println(GREEN + centerText("──────────────────────────────────────────────────────────", consoleWidthC) + RESET);
    System.out.println(centerText(displayName, consoleWidthC));
    System.out.println(centerText("Room Type: " + data[0], consoleWidthC));
    System.out.println(centerText("Date of Check-in: " + data[1], consoleWidthC));
    System.out.println(centerText("Date of Check-out: " + data[2], consoleWidthC));
    System.out.println(centerText("Occupants: " + data[3], consoleWidthC));

    try {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
        LocalDate checkIn = LocalDate.parse(data[1], formatter);
        LocalDate checkOut = LocalDate.parse(data[2], formatter);
        long days = ChronoUnit.DAYS.between(checkIn, checkOut);
        int rate = data[0].equalsIgnoreCase("Deluxe") ? 1000 : 800;
        long totalAmount = rate * days;
        System.out.println(centerText("Amount to be Paid: " + totalAmount + " pesos", consoleWidthC));
    } catch (Exception e) {
        System.out.println(centerText("Unable to calculate payment. Please check date format.", consoleWidthC));
    }

    if (Admin.remarkInfo.containsKey(name)) {
        System.out.println();
        System.out.println(RED + centerText("Feedback in regards to rejection.", consoleWidthC) + RESET);
        System.out.println(RED + centerText(Admin.remarkInfo.get(name), consoleWidthC) + RESET);
    }

    System.out.println(GREEN + centerText("──────────────────────────────────────────────────────────", consoleWidthC) + RESET);    
    }
    
}

class hostelService{
    
    public static Map<String,String[]> info = new HashMap<>();
    
    static Queue<String> names = new LinkedList<>(); //queue declaration

    public static  ArrayList<String> evalNames = new ArrayList<>();

    static Scanner sc = new Scanner(System.in);

    public static void options(){ 
        CNSCHostel.clearScreen();
        System.out.println("");
        System.out.println("");
        System.out.println(" ");
        String CSArt = """
                                                                            ┌────┌────┌────┌─────┌────┌─────┌───┌────┐ 
                                                                            │█▀▀█│█▀▀█│█▀▀▀│█▀█▀█│█  █│█▀█▀█│█▀▀│█▀▀█│ 
                                                                            │█   │█  █│▀▀▀█│  █  │█  █│█ █ █│█▀▀│█▀█▀│ 
                                                                            │▀▀▀▀│▀▀▀▀│▀▀▀▀│  ▀  │▀▀▀▀│▀ ▀ ▀│▀▀▀│▀  ▀│ 
                                                                            └────└┌────┌───┌────┌────┌─┌────┌───┐────┘ 
                                                                                  │█▀▀▀│█▀▀│█▀▀█│█  █│█│█▀▀█│█▀▀│      
                                                                                  │▀▀▀█│█▀▀│█▀█▀│█  █│█│█   │█▀▀│      
                                                                                  │▀▀▀▀│▀▀▀│▀  ▀│ ▀▀ │▀│▀▀▀▀│▀▀▀│      
                                                                                  └────└───└────└────└─└────└───┘      
                                               
              """;
        System.out.println(CNSCHostel.ORANGE+ CSArt+ CNSCHostel.RESET);
        System.out.println(CNSCHostel.centerText("Hello user, what would you like to do", CNSCHostel.consoleWidthC)+CNSCHostel.YELLOW);
        System.out.println(CNSCHostel.centerText("──────────────────────────────────────────────────────────", CNSCHostel.consoleWidthC));
        System.out.println(CNSCHostel.centerText("[1] Make a Booking", CNSCHostel.consoleWidthC));
        System.out.println(CNSCHostel.centerText("[2] Edit Booking", CNSCHostel.consoleWidthC));
        System.out.println(CNSCHostel.centerText("[3] View Booking Progress", CNSCHostel.consoleWidthC));
        System.out.println(CNSCHostel.centerText("[4] View Queue", CNSCHostel.consoleWidthC));
        System.out.println(CNSCHostel.centerText("[5] Return", CNSCHostel.consoleWidthC));
        System.out.println(CNSCHostel.centerText("──────────────────────────────────────────────────────────", CNSCHostel.consoleWidthC)+CNSCHostel.RESET);

        System.out.print(CNSCHostel.centerText("Enter here: ", CNSCHostel.consoleWidthC));
        int deci = 0;
        boolean run = false;

        while (!run){
            try {
                deci = sc.nextInt();
                sc.nextLine();
                while (deci<1||deci>5){
                    System.out.print(CNSCHostel.RED+"\n"+CNSCHostel.centerText("Invalid input, please try again: ", CNSCHostel.consoleWidthB)+CNSCHostel.RESET);
                    deci = sc.nextInt();
                    sc.nextLine();
                }
                run = true;
            }catch (Exception e){
                System.out.print(CNSCHostel.RED+"\n"+CNSCHostel.centerText("Invalid input, please select from the options above: ", CNSCHostel.consoleWidthB)+CNSCHostel.RESET);
                sc.next();
            }
        }

        switch (deci){
            case 1:
                costumerService();
                break;
            case 2:
                edit();
                break;
            case 3:
                viewBookings();
                break;
            case 4:
                CNSCHostel.clearScreen();
                int count = 0;
                for (String elements:names){
                    count++;
                    System.out.println(" ");
                    System.out.println("");
                    System.out.println("");
                    System.out.println(CNSCHostel.centerText("In queue: ", CNSCHostel.consoleWidthC));
                    System.out.println(CNSCHostel.centerText((count)+" - "+elements, CNSCHostel.consoleWidthC)+CNSCHostel.RESET);
                }
                if (names.isEmpty()){
                    System.out.println(CNSCHostel.YELLOW+CNSCHostel.format("            The queue is currently empty.")+ CNSCHostel.RESET);
                    CNSCHostel.waitForEnter();
                    System.out.println(" ");
                    CNSCHostel.loadingScreen("Returning to options");
                    options();
                }
                System.out.println(" ");
                CNSCHostel.waitForEnter();
                System.out.println(" ");
                CNSCHostel.loadingScreen("Returning to options");
                options();
                break;
            case 5:
                CNSCHostel.Returner();
                CNSCHostel.clearScreen();
                break;
            default:
                break;
        }

    }
    public static void costumerService() {
        CNSCHostel.clearScreen();
        System.out.println("");
        System.out.println("");
        System.out.println(" ");
        String serviceArt = """
                                                                                                                
                                            ┌─┐─────────────────────────────────────────────────────────────────────────────────────┌─┐  
                                            │ │ ░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░ │ │  
                                            │ │░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░█▀▀░█▀▀▄░▀█▀░█▀▀░█▀▀█░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░│ │  
                                            │ │░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░█▀▀░█░░█░░█░░█▀▀░█▀█▀░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░│ │  
                                            │ │░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░▀▀▀░▀░░▀░░▀░░▀▀▀░▀░░▀░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░│ │  
                                            │ │░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░│ │  
                                            │ │░░█▀▀█░█▀▀█░█▀▀█░█░█░█░█▀▀▄░█▀▀▀░░░█░█▀▀▄░█▀▀▀░█▀▀█░█▀▀█░█▀█▀█░█▀▀█░▀█▀░█░█▀▀█░█▀▀▄░░│ │  
                                            │ │░░█▀▀█░█░░█░█░░█░█▀▄░█░█░░█░█░▀█░░░█░█░░█░█▀▀░░█░░█░█▀█▀░█░█░█░█▀▀█░░█░░█░█░░█░█░░█░░│ │  
                                            │ │░░▀▀▀▀░▀▀▀▀░▀▀▀▀░▀░▀░▀░▀░░▀░▀▀▀▀░░░▀░▀░░▀░▀░░░░▀▀▀▀░▀░░▀░▀░▀░▀░▀░░▀░░▀░░▀░▀▀▀▀░▀░░▀░░│ │  
                                            │ │ ░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░ │ │  
                                            └─────────────────────────────────────────────────────────────────────────────────────────┘  
        """;
        System.out.println(CNSCHostel.YELLOW + serviceArt + CNSCHostel.RESET);
        System.out.print(CNSCHostel.centerText("Enter the name of the client: ", CNSCHostel.consoleWidthC));
        String name = sc.nextLine().trim();

        System.out.println(CNSCHostel.centerText("Deluxe room, 1000 per night.", CNSCHostel.consoleWidthC));
        System.out.println(CNSCHostel.centerText("Standard room, 800 per night.", CNSCHostel.consoleWidthC));
        System.out.println(CNSCHostel.centerText("Available Rooms:", CNSCHostel.consoleWidthC));
        System.out.println(CNSCHostel.centerText("Deluxe rooms left: " + (Admin.maxDeluxe - Admin.deluxeBooked), CNSCHostel.consoleWidthC));
        System.out.println(CNSCHostel.centerText("Standard rooms left: " + (Admin.maxStandard - Admin.standardBooked), CNSCHostel.consoleWidthC));

        String roomType = "";
        boolean validRoomType = false;

        while (!validRoomType) {
            System.out.print(CNSCHostel.centerText("Enter the type of room (Deluxe/Standard): ", CNSCHostel.consoleWidthC));
            roomType = sc.nextLine().trim();

            if (roomType.equalsIgnoreCase("Deluxe") || roomType.equalsIgnoreCase("Standard")) {
                validRoomType = true;
            } else {
                System.out.println(CNSCHostel.RED + CNSCHostel.centerText("Invalid input. Please enter 'Deluxe' or 'Standard'.", CNSCHostel.consoleWidthD) + CNSCHostel.RESET);
            }
        }

        if (roomType.equalsIgnoreCase("Deluxe") && Admin.deluxeBooked >= Admin.maxDeluxe) {
            System.out.println(CNSCHostel.RED + CNSCHostel.centerText("Deluxe rooms are full. ", CNSCHostel.consoleWidthC) + CNSCHostel.RESET);
            return;
        }

        if (roomType.equalsIgnoreCase("Standard") && Admin.standardBooked >= Admin.maxStandard) {
            System.out.println(CNSCHostel.RED + CNSCHostel.centerText("Standard rooms are full. ", CNSCHostel.consoleWidthC) + CNSCHostel.RESET);
            return;
        }

        String dateOfUse = "";
        while (true) {
            System.out.print(CNSCHostel.centerText("Enter your check-in date (MM/DD/YYYY): ", CNSCHostel.consoleWidthC));
            dateOfUse = sc.nextLine().trim();
            
            if (!isValidDateFormat(dateOfUse)) {
                System.out.println(CNSCHostel.RED + CNSCHostel.centerText("Invalid date format. Please use MM/DD/YYYY.", CNSCHostel.consoleWidthC) + CNSCHostel.RESET);
                continue;
            }
            
            if (isDateBeforeToday(dateOfUse)) {
                System.out.println(CNSCHostel.RED + CNSCHostel.centerText("Check-in date must not precede today's date.", CNSCHostel.consoleWidthC) + CNSCHostel.RESET);
                continue;
            }
            
            break;
        }

        // Get check-out date
        String dateOfOut = "";
        while (true) {
            System.out.print(CNSCHostel.centerText("Enter your check-out date (MM/DD/YYYY): ", CNSCHostel.consoleWidthC));
            dateOfOut = sc.nextLine().trim();
            
            if (!isValidDateFormat(dateOfOut)) {
                System.out.println(CNSCHostel.RED + CNSCHostel.centerText("Invalid date format. Please use MM/DD/YYYY.", CNSCHostel.consoleWidthC) + CNSCHostel.RESET);
                continue;
            }
            
            if (isDateBeforeToday(dateOfOut)) {
                System.out.println(CNSCHostel.RED + CNSCHostel.centerText("Check-out date must not precede today's date.", CNSCHostel.consoleWidthC) + CNSCHostel.RESET);
                continue;
            }
            
            if (isDateBefore(dateOfOut, dateOfUse)) {
                System.out.println(CNSCHostel.RED + CNSCHostel.centerText("Check-out date must not precede check-in date.", CNSCHostel.consoleWidthC) + CNSCHostel.RESET);
                continue;
            }
            
            break;
        }

        System.out.print(CNSCHostel.centerText("Enter estimated number of occupants: ", CNSCHostel.consoleWidthC));
        String estimatedNumberOfOccupants = sc.nextLine();

        names.offer(name);
        String[] array = {roomType, dateOfUse, dateOfOut, estimatedNumberOfOccupants};
        info.put(name, array);
        evalNames.add(name);

        System.out.println("");
        CNSCHostel.loadingScreen("Processing");
        System.out.println(" ");

        System.out.println(CNSCHostel.GREEN + CNSCHostel.format("        File successfully saved for checking!") + CNSCHostel.RESET);
        CNSCHostel.printInfo(name);

        CNSCHostel.waitForEnter();
        System.out.println(" ");
        CNSCHostel.loadingScreen("Returning to options");
        options();
    }
    
    public static void edit(){
        CNSCHostel.clearScreen();
        if (!names.isEmpty()){
            System.out.println("");
            System.out.println("");
            System.out.println("");
            System.out.println(CNSCHostel.YELLOW+CNSCHostel.format("         Pick the file you want to edit")+CNSCHostel.RESET);
            for (int i = 0; i < names.size(); i++) {
                String element = ((LinkedList<String>) names).get(i);
                System.out.println(CNSCHostel.centerText((i+1)+" - Costumer: "+element, CNSCHostel.consoleWidthC));
            }
            int dec = 0;
            boolean init = false;
            System.out.print("\n"+CNSCHostel.centerText("Enter here: ", CNSCHostel.consoleWidthC));
            while (!init){
                try {
                    dec = sc.nextInt();
                    while (dec<1||dec> names.size()){
                        System.out.println(CNSCHostel.RED+"\n"+CNSCHostel.centerText("Invalid input, please try again.", CNSCHostel.consoleWidthC)+CNSCHostel.RESET);
                        dec = sc.nextInt();
                    }
                    init = true;
                }catch (Exception e){
                    System.out.println(CNSCHostel.RED+"\n"+CNSCHostel.centerText("Invalid input, please select the right file.", CNSCHostel.consoleWidthC)+CNSCHostel.RESET);
                    sc.next();
                }
            }
            String key = ((LinkedList<String>) names).get(dec-1);
            CNSCHostel.clearScreen();
            System.out.println(CNSCHostel.YELLOW+CNSCHostel.format("            What do you want to edit?")+CNSCHostel.RESET);
            System.out.println(CNSCHostel.centerText("──────────────────────────────────────────────────────────", CNSCHostel.consoleWidthC));
            System.out.println(CNSCHostel.centerText("[1] Name of Client", CNSCHostel.consoleWidthC));
            System.out.println(CNSCHostel.centerText("[2] Type of Room (Deluxe/Standard)", CNSCHostel.consoleWidthC));
            System.out.println(CNSCHostel.centerText("[3] Date of Check-in", CNSCHostel.consoleWidthC));
            System.out.println(CNSCHostel.centerText("[4] Date of Check-out", CNSCHostel.consoleWidthC));
            System.out.println(CNSCHostel.centerText("[5] Number of Occupants", CNSCHostel.consoleWidthC));
            System.out.println(CNSCHostel.centerText("──────────────────────────────────────────────────────────", CNSCHostel.consoleWidthC)+CNSCHostel.RESET);

            int decision = 0;
            boolean run = false;
            System.out.print(CNSCHostel.centerText("Enter here: ", CNSCHostel.consoleWidthC));
            while (!run){
                try {
                    decision = sc.nextInt();
                    sc.nextLine();
                    while (decision<1||decision>5){
                        System.out.println(CNSCHostel.RED+"\n"+CNSCHostel.centerText("Invalid input, please try again.", CNSCHostel.consoleWidthC)+CNSCHostel.RESET);
                        decision = sc.nextInt();
                    }
                    run = true;
                }catch (Exception e){
                    System.out.println(CNSCHostel.RED+"\n"+CNSCHostel.centerText("Invalid input, please select an option above.", CNSCHostel.consoleWidthC)+CNSCHostel.RESET);
                    sc.next();
                }
            }

            switch (decision) {
                case 1:
                    changeName(key);
                    break;
                case 2:
                    change(key,0);
                    break;
                case 3:
                    change(key,1);
                    break;
                case 4:
                    change(key,2);
                    break;
                case 5: 
                    change(key, 3);
                default:
                    break;
            }
        }else{
            System.out.println(CNSCHostel.RED+CNSCHostel.format("             There are no existing booking")+CNSCHostel.RESET);
            CNSCHostel.waitForEnter();
            System.out.println(" ");
            CNSCHostel.loadingScreen("Returning to options");
            options();
        }
    }

    private static boolean isValidDateFormat(String dateStr) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
            LocalDate.parse(dateStr, formatter);
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    private static boolean isDateBeforeToday(String dateStr) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
        LocalDate date = LocalDate.parse(dateStr, formatter);
        return date.isBefore(LocalDate.now());
    }

    private static boolean isDateBefore(String dateStr1, String dateStr2) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
        LocalDate date1 = LocalDate.parse(dateStr1, formatter);
        LocalDate date2 = LocalDate.parse(dateStr2, formatter);
        return date1.isBefore(date2);
    }

    public static void changeName(String Key) {
        System.out.print("\n" + CNSCHostel.centerText("Enter the new name of the client: ", CNSCHostel.consoleWidthC));
        String name = sc.nextLine();
    
        for (int i = 0; i < evalNames.size(); i++) {
            if (evalNames.get(i).equals(Key)) {
                evalNames.set(i, name);
                break;
            }
        }
        replaceElement(names, Key, name);
    
        // Update the key in hostelService.info
        if (hostelService.info.containsKey(Key)) {
            hostelService.info.put(name, hostelService.info.remove(Key));
        }
    
        // Update the key in Admin.remarkInfo (if any)
        if (Admin.remarkInfo.containsKey(Key)) {
            Admin.remarkInfo.put(name, Admin.remarkInfo.remove(Key));
        }
    
        System.out.println(CNSCHostel.GREEN + CNSCHostel.format("         Process successful!") + CNSCHostel.RESET);
        CNSCHostel.waitForEnter();
        System.out.println(" ");
        CNSCHostel.loadingScreen("Returning to options");
        options();
    }
    
    public static void change(String key, int index) {
        System.out.println(" ");
        System.out.print(CNSCHostel.centerText("Enter the replacement: ", CNSCHostel.consoleWidthC));
        String change = sc.nextLine().trim();
    
        if (index == 1) {
            while (isDateFormat(change)) {
                System.out.println(CNSCHostel.RED + CNSCHostel.centerText("Please enter a valid date.", CNSCHostel.consoleWidthC) + CNSCHostel.RESET);
                System.out.print(CNSCHostel.centerText("Enter the replacement: ", CNSCHostel.consoleWidthC));
                change = sc.nextLine().trim();
            }
        }
    
        info.get(key)[index] = change;
    
        System.out.println(CNSCHostel.GREEN + CNSCHostel.format("               Process successful!") + CNSCHostel.RESET);
        System.out.println("");
        CNSCHostel.waitForEnter();
        System.out.println(" ");
        CNSCHostel.loadingScreen("Returning to options");
        options();
    }
    
    public static void viewBookings() {
        CNSCHostel.clearScreen();
        System.out.println("");
        System.out.println("");
        System.out.println("");
        System.out.println(CNSCHostel.YELLOW  + CNSCHostel.format("        BOOKING SECTION") + CNSCHostel.RESET);
    

        for (String name : hostelService.evalNames) {
            if (hostelService.info.containsKey(name)) {
                CNSCHostel.printInfo(name);
                System.out.println(); 
            }
        }
        CNSCHostel.waitForEnter();
        System.out.println("");
        CNSCHostel.loadingScreen("Returning to Options");
        options();
    }
    
    public static void replaceElement(Queue<String> queue, String oldElement, String newElement) {

        Queue<String> tempQueue = new LinkedList<>();

        String[] tempList = info.get(oldElement);
        info.remove(oldElement);
        info.put(newElement, tempList);

        while (!queue.isEmpty()) {
            String element = queue.poll(); 
            if (Objects.equals(element, oldElement)) {
                tempQueue.offer(newElement);
            } else {
                tempQueue.offer(element);
            }
        }

        while (!tempQueue.isEmpty()) {
            queue.offer(tempQueue.poll());
        }
    }

    public static boolean isDateFormat(String inputString) {
        List<String> dateFormats = List.of("MM/dd/yy", "MM/dd/yyyy", "dd/MM/yy", "dd/MM/yyyy", "yyyy-MM-dd");

        for (String format : dateFormats) {
            try{
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern(format);
                LocalDate date = LocalDate.parse(inputString, formatter);

                if (date.isBefore(LocalDate.now())) {
                    System.out.println(CNSCHostel.RED + CNSCHostel.centerText("The date of check-in must not precede the present.", CNSCHostel.consoleWidthC) + CNSCHostel.RESET);
                    return true;
                }

                return false;
            }catch(DateTimeParseException ignored) {
            }
    }
        System.out.println(CNSCHostel.RED + CNSCHostel.centerText("The date of check-in is not valid on a specified format (MM/DD/YYYY).", CNSCHostel.consoleWidthD) + CNSCHostel.RESET);
        return true;
    }

    public static boolean isOutdateFormat(String inputString) {
        List<String> dateFormats = List.of("MM/dd/yy", "MM/dd/yyyy", "dd/MM/yy", "dd/MM/yyyy", "yyyy-MM-dd");

        for (String format : dateFormats) {
            try{
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern(format);
                LocalDate Outdate = LocalDate.parse(inputString, formatter);

                if (Outdate.isBefore(LocalDate.now())) {
                    System.out.println(CNSCHostel.RED + CNSCHostel.centerText("The date of check-out must not precede the present.", CNSCHostel.consoleWidthC) + CNSCHostel.RESET);
                    return true;
                }

                return false;
            }catch(DateTimeParseException ignored) {
                System.out.println(" ");
            }
    }
        System.out.println(CNSCHostel.RED + CNSCHostel.centerText("The date of check-out is not valid on a specified format (MM/DD/YYYY).", CNSCHostel.consoleWidthD) + CNSCHostel.RESET);
        return true;
    }

    public static String format(String input) {
        return input.toUpperCase();
    }
}
class Admin{

    public static int deluxeBooked = 0;
    public static int standardBooked = 0;
    public static final int maxDeluxe = 4;
    public static final int maxStandard = 4;

    public static final int minimumAttendees = 1;
    public static final int maximumCapacity = 7;

    public static ArrayList<String> takenDates = new ArrayList<>();

    public static Map<String, String> remarkInfo = new HashMap<>();

    static Scanner sc = new Scanner(System.in);

    public Admin(){
        Options();
    }

    public static void Options(){
        CNSCHostel.delayOneSecond();
        CNSCHostel.clearScreen();
        System.out.println("");
        System.out.println("");
        System.out.println("");
        System.out.println(CNSCHostel.YELLOW+CNSCHostel.format("            Greetings, Administrator. Please indicate your preferred course of action."));
        System.out.println(CNSCHostel.centerText("──────────────────────────────────────────────────────────", CNSCHostel.consoleWidthC));
        System.out.println(CNSCHostel.centerText("[1] Evaluate Clients", CNSCHostel.consoleWidthC));
        System.out.println(CNSCHostel.centerText("[2] Change password", CNSCHostel.consoleWidthC));
        System.out.println(CNSCHostel.centerText("[3] Exit", CNSCHostel.consoleWidthC));
        System.out.println(CNSCHostel.centerText("──────────────────────────────────────────────────────────", CNSCHostel.consoleWidthC)+CNSCHostel.RESET);

        boolean run = false;
        int deci = 0;

        while (!run){
            try{
                System.out.print(CNSCHostel.centerText("Enter Here: ", CNSCHostel.consoleWidthC));
                    deci = sc.nextInt();
                while (deci<1||deci>3){
                    System.out.print(CNSCHostel.RED+CNSCHostel.centerText("Invalid input. Please try again: ", CNSCHostel.consoleWidthB)+CNSCHostel.RESET);
                    deci = sc.nextInt();

                }
                run=true;
            }catch (Exception e){
                System.out.print(CNSCHostel.RED+CNSCHostel.centerText("Invalid input. Please enter a number: ", CNSCHostel.consoleWidthB)+CNSCHostel.RESET);
                sc.next();
            }
        }

        if (deci==1){
            Evaluation();
        }else if (deci==2){
            changePass();
        } else{
            CNSCHostel.Returner();
        }
    }

    public static void Evaluation() {
        CNSCHostel.clearScreen();
        String currentQueue = hostelService.names.peek();
    
        if (currentQueue == null) {
            System.out.println(CNSCHostel.GREEN + CNSCHostel.format("                   No Existing Request") + CNSCHostel.RESET);
            CNSCHostel.delayOneSecond();
            CNSCHostel.Returner();
            return;
        }
    
        String[] userInfo = hostelService.info.get(currentQueue);
        if (userInfo != null) {
            CNSCHostel.printInfo(currentQueue);
            System.out.println("");
            System.out.println(CNSCHostel.centerText("These are the automated evaluation.", CNSCHostel.consoleWidthC));
            System.out.println(" ");
            autoEval(currentQueue);
            CNSCHostel.delayOneSecond();
            adminEval(currentQueue);
        }
    }

    public static void adminEval(String name) {
        System.out.println(CNSCHostel.format("              Do you approve the client's registration?"));
        System.out.println(CNSCHostel.centerText("[1] Yes", CNSCHostel.consoleWidthC));
        System.out.println(CNSCHostel.centerText("[2] No", CNSCHostel.consoleWidthC));
    
        System.out.print(CNSCHostel.centerText("Enter here: ", CNSCHostel.consoleWidthC));
        int decision = 0;
        boolean run = false;
    
        while (!run) {
            try {
                decision = sc.nextInt();
                while (decision < 1 || decision > 2) {
                    System.out.print(CNSCHostel.RED + "\n" + CNSCHostel.centerText("Invalid input. Please enter [1] or [2]:", CNSCHostel.consoleWidthC) + CNSCHostel.RESET);
                    decision = sc.nextInt();
                }
                run = true;
            } catch (Exception e) {
                System.out.print(CNSCHostel.RED + "\n" + CNSCHostel.centerText("Invalid input. Please try again: ", CNSCHostel.consoleWidthC) + CNSCHostel.RESET);
                sc.next();
            }
        }
        sc.nextLine(); 
    
        switch (decision) {
            case 1:
  
                String approvedKey = name + " Approved";
                hostelService.evalNames.add(approvedKey);
                Admin.takenDates.add(hostelService.info.get(name)[1]);
                Admin.takenDates.add(hostelService.info.get(name)[2]); 
                Admin.replaceKeys(hostelService.info, name, approvedKey);
                hostelService.names.poll();

            String roomType = hostelService.info.get(approvedKey)[0].trim();
            if (roomType.equalsIgnoreCase("Deluxe")) {
                deluxeBooked++;
                if (deluxeBooked > maxDeluxe) {
                    System.out.println(CNSCHostel.RED + CNSCHostel.centerText("Warning: Deluxe room capacity exceeded!", CNSCHostel.consoleWidthC) + CNSCHostel.RESET);
                }
            } else if (roomType.equalsIgnoreCase("Standard")) {
                standardBooked++;
                if (standardBooked > maxStandard) {
                    System.out.println(CNSCHostel.RED + CNSCHostel.centerText("Warning: Standard room capacity exceeded!", CNSCHostel.consoleWidthC) + CNSCHostel.RESET);
                }
            }
    
                System.out.println(CNSCHostel.GREEN + CNSCHostel.format("          Evaluation successful.") + CNSCHostel.RESET);
                CNSCHostel.waitForEnter();
                System.out.println("");
                CNSCHostel.loadingScreen("Returning to Options.");
                Options();
                break;
    
            case 2:
                String rejectedKey = name + " Rejected";
                hostelService.evalNames.add(rejectedKey);
                Admin.replaceKeys(hostelService.info, name, rejectedKey);
    
                System.out.print(CNSCHostel.YELLOW + CNSCHostel.centerText("Add Remarks: ", CNSCHostel.consoleWidth) + CNSCHostel.RESET);
                String remark = sc.nextLine();
                Admin.remarkInfo.put(rejectedKey, remark);
    
                hostelService.names.poll();
                System.out.println(CNSCHostel.GREEN + CNSCHostel.format("             Evaluation successful.") + CNSCHostel.RESET);
                CNSCHostel.waitForEnter();
                System.out.println("");
                CNSCHostel.loadingScreen("Returning to Options");
                Options();
                break;
            default:
                break;
        }
    }

    public static void replaceKeys(Map<String, String[]> map, String oldKey, String newKey) {

        if (map.containsKey(oldKey)) {
            String[] value = map.remove(oldKey);

            map.put(newKey, value);
        } else {
            System.out.println();
        }
    }

    public static boolean isRoomAvailable(String type) {
        if (type.equalsIgnoreCase("Deluxe")) {
            return deluxeBooked < maxDeluxe;
        } else if (type.equalsIgnoreCase("Standard")) {
            return standardBooked < maxStandard;
        }
        return false;
    }

    public static void autoEval(String name) {
        String[] data = hostelService.info.get(name);
        String guestCountStr = data[3].trim();
    
        if (guestCountStr.isEmpty()) {
            System.out.println(CNSCHostel.RED + CNSCHostel.centerText("Guest count is missing. Cannot evaluate.", CNSCHostel.consoleWidthC) + CNSCHostel.RESET);
        } else {
            try {
                int guestCount = Integer.parseInt(guestCountStr);
                if (guestCount < minimumAttendees) {
                    System.out.println(CNSCHostel.RED + CNSCHostel.centerText("Guest count is below minimum of " + guestCount + "/" + minimumAttendees, CNSCHostel.consoleWidthC) + CNSCHostel.RESET);
                } else if (guestCount > maximumCapacity) {
                    System.out.println(CNSCHostel.RED + CNSCHostel.centerText("Guest count is above maximum of " + guestCount + "/" + maximumCapacity, CNSCHostel.consoleWidthC) + CNSCHostel.RESET);
                } else {
                    System.out.println(CNSCHostel.GREEN + CNSCHostel.centerText("The size of the number of guests is acceptable.", CNSCHostel.consoleWidthC) + CNSCHostel.RESET);
                }
            } catch (NumberFormatException e) {
                System.out.println(CNSCHostel.RED + CNSCHostel.centerText("Guest count format is invalid. Cannot evaluate.", CNSCHostel.consoleWidthC) + CNSCHostel.RESET);
            }
        }
        String date = data[1].trim();
        if (takenDates.contains(date)) {
            System.out.println(CNSCHostel.RED + CNSCHostel.centerText("The check-in date has already been reserved.", CNSCHostel.consoleWidthC) + CNSCHostel.RESET);
        } else {
            System.out.println(CNSCHostel.GREEN + CNSCHostel.centerText("The check-in date " + date + " is still available", CNSCHostel.consoleWidthC) + CNSCHostel.RESET);
        }
        String outDate = data[2].trim();
        if (takenDates.contains(outDate)) {
            System.out.println(CNSCHostel.RED + CNSCHostel.centerText("The check-out date has already been reserved.", CNSCHostel.consoleWidthC) + CNSCHostel.RESET);
        } else {
            System.out.println(CNSCHostel.GREEN + CNSCHostel.centerText("The check-out date " + outDate + " is acceptable", CNSCHostel.consoleWidthC) + CNSCHostel.RESET);
            System.out.println(" ");
        }
    }
    
 public static void changePass() {
        CNSCHostel.clearScreen();
        System.out.println("\n\n");

        if (sc.hasNextLine()) sc.nextLine(); 

        String changePArt = """

                                                                    █▀▀█ █  █ █▀▀█ █▀▀▄ █▀▀▀ █▀▀  █▀▀█ █▀▀█ █▀▀▀ █▀▀▀ 
                                                                    █    █▀▀█ █▀▀█ █  █ █ ▀█ █▀▀  █▀▀▀ █▀▀█ ▀▀▀█ ▀▀▀█ 
                                                                    ▀▀▀▀ ▀  ▀ ▀  ▀ ▀  ▀ ▀▀▀▀ ▀▀▀  ▀    ▀  ▀ ▀▀▀▀ ▀▀▀▀ 
                                                                   ███████████████████████████████████████████████████

        """;
        System.out.println(CNSCHostel.YELLOW + changePArt + CNSCHostel.RESET);

        while (true) {
            System.out.print(CNSCHostel.centerText("Enter new password: ", CNSCHostel.consoleWidthC));
            String newPass = sc.nextLine().trim();

            System.out.print(CNSCHostel.centerText("Confirm the new password: ", CNSCHostel.consoleWidthC));
            String confirmPass = sc.nextLine().trim();

            if (!Objects.equals(newPass, confirmPass)) {
                System.out.println();
                System.out.println(CNSCHostel.RED + CNSCHostel.centerText("Passwords mismatch, please try again.\n", CNSCHostel.consoleWidthC) + CNSCHostel.RESET);
            } else {
                CNSCHostel.pass = newPass;
                System.out.println();
                CNSCHostel.loadingScreen("Processing");
                System.out.println(CNSCHostel.GREEN + CNSCHostel.format("           Password successfully changed!") + CNSCHostel.RESET);
                CNSCHostel.waitForEnter();
                System.out.println();
                CNSCHostel.loadingScreen("Returning to Options");
                Options(); 
                break;
            }
        }
    }
}