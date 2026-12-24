import java.util.Random;
import java.util.Scanner;
public class RandomPassword {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        String uppercase = "";
        String lowercase = "";
        String numbers = "0123456789";
        for(int i = 0; i<26; i++){
            uppercase += (char)(i+65);
            lowercase += (char)(i+97);
        }
        System.out.print("How many passwords do you want to create: ");
        int p_count = scanner.nextInt();
        System.out.print("What is the length?: ");
        int length = scanner.nextInt();
        for(int i = 0; i<p_count; i++){
            for(int j = 0; j<length; j++){
                System.out.print(generate_random(uppercase, lowercase, numbers));
            }
            System.out.println();
        }

    }
    public static char generate_random(String l1, String l2, String l3){
        Random rnd = new Random();
        switch (rnd.nextInt(1,4)){
            case 1:
                return l1.charAt(rnd.nextInt(0,26));
            case 2:
                return l2.charAt(rnd.nextInt(0,26));
            default:
                return l3.charAt(rnd.nextInt(0,10));
        }
    }
}
