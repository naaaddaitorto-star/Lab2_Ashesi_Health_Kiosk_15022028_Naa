import java.util.Scanner;
import java.util.Random;
public class HealthKiosk {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random_cha = new Random();

        System.out.println("Welcome to the Ashesi Health Kiosk!");

        //Task 1
        System.out.println("Services offered include;");
        System.out.println("""
                P → Pharmacy
                L → Lab
                T → Triage
                C → Counseling
                """);
        System.out.println("Enter service code (P/L/T/C):");
        char serviceCode = sc.next().charAt(0);
        serviceCode = Character. toUpperCase(serviceCode);

        String serviceName = " " ;
        switch (serviceCode){
            case 'P':
                serviceName = "Pharmacy ";
                System.out.println("Go to: Pharmacy Desk ");
                break;

            case 'L':
                serviceName = "Lab";
                System.out.println("Go to:Lab Desk");
                break;

            case 'T':
                serviceName = "Triage";
                System.out.println("Go to: Triage Desk");
                break;

            case 'C':
                serviceName ="Counseling";
                System.out.println("Go to: Counseling Desk");
                break;

            default:
                System.out.println("Invalid service code!");
        }

        //Task 2

        double metricValue=0;
        String extraMetric="";
        if (serviceCode == 'T') {
            System.out.println("Choose the metric you want");
            System.out.println("""
                    1. BMI
                    2. Dosage round- up
                    3. Trig Helper
                    """);

            int choice = sc.nextInt();

            if (choice == 1){
                System.out.println("Enter weight(kg)");
                double weight = sc.nextDouble();
                System.out.println("Enter height(m) ");
                double height = sc.nextDouble();

                double bmi;
                bmi = weight / Math.pow(height,2);
                bmi = Math.round(bmi*10)/10.0;
                metricValue = bmi;

                String category;
                if(bmi < 18.5){
                    category= "Underweight";
                }
                else if (bmi<=24.9){
                    category = "Normal";
                }
                else if (bmi<30){
                    category = "Overweight";
                }
                else{
                    category = "Obese";
                }

                System.out.println("BMI : "+ bmi + " " + "Category : "+ category);
                extraMetric = "BMI : "+ bmi ;


            }
            else if (choice == 2){

                double dosage;
                int tablets;

                System.out.println("Enter required dosage (mg) ");
                dosage = sc.nextDouble();

                tablets = (int)Math.ceil(dosage/250);
                int numberOfTablets = tablets;
                System.out.println(" Number of tablets : " + numberOfTablets);

                extraMetric = "Dosage " + numberOfTablets;

                //Trig Helper
                System.out.println("Enter an angle in degrees: ");
                double angle = sc.nextDouble();
                double radians = Math.toRadians(angle);

                double  degrees_cos = Math.cos(radians);
                double  degrees_sin = Math.sin(radians);

                double rounded_degrees_cos = (Math.round(degrees_cos * 1000) / 1000.0);
                double rounded_degrees_sin = (Math.round(degrees_sin * 1000) / 1000.0);
                extraMetric = "Trig";


            }

        }

        //Task 3

        char randomCharacter = (char) ('A' + random_cha.nextInt(26));
        String id = ""+ randomCharacter;

        int num1 = random_cha.nextInt(7)+3;
        int num2 = random_cha.nextInt(7)+3;
        int num3 = random_cha.nextInt(7)+3;
        int num4 = random_cha.nextInt(7)+3;

        id += num1;
        id += num2;
        id += num3;
        id += num4;

        System.out.println(id);

        if(id.length() != 5){
            System.out.println("ID is invalid!");
            return;
            }
            else if(!Character.isLetter(id.charAt(0))){
            System.out.println("The ID must begin with a letter");
            }
            else if(!Character.isDigit(id.charAt(1)) &&
                Character.isDigit(id.charAt(2)) &&
                Character.isDigit(id.charAt(3))&&
                Character.isDigit(id.charAt(4))){
            System.out.println("The ID's should have four digits");
            }
            else{
            System.out.println("ID ok");
        }


        //Task 5

        String fName;
        System.out.println("Enter your first name:");
        fName = sc.next();

        char baseCode = Character.toUpperCase(fName.charAt(0));
        char shift_baseCode = (char) ('A' + (baseCode - 'A' + 2 ) % 26);

        String lastTwo_cha = id.substring(3,5);

        //rounding BMI
        int roundedBmi = (int) Math.round(metricValue);
        String displayCode = shift_baseCode + lastTwo_cha + "-" + roundedBmi;

        //Print
        System.out.println("Base code = " + baseCode );
        System.out.println("Shifted letter of base code = " + shift_baseCode);
        System.out.println("Last two characters for ID (task 3): " + lastTwo_cha);
        System.out.println("Display code for ID (task 3): " + displayCode );


        //Task 5

        String summary = serviceName.toUpperCase() + " | ID = " + id + " | " ;
        if(serviceCode == 'T'){
            summary += extraMetric + " | ";
        }
        summary += "Code = " + displayCode;

        System.out.println("Summary: " + summary);


    }
}
