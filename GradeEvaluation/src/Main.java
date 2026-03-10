import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        //input numbers 0 - 100
        //user can input as many as the user can, as long as its within the range,
        validateScore();
    }

    public static void validateScore(){
        Scanner sc = new Scanner(System.in);
        while(true){
            System.out.print("\"Enter score\" or \"Press 'x' to exit:\" ");
            String score = sc.nextLine();

            if(score.equals("x")){
                System.out.println("Goodbye!");
                break;
            }else{
                int grade  =Integer.parseInt(score);
                if(grade <= 100 && grade >=0){
                    System.out.println(gradeResult(grade));
                }else{
                    System.out.println("Invalid score!");
                    System.out.println("Please Try Again!");

                }
            }
        }
        sc.close();
    }


    public static String  gradeResult(int score){
        String grade = "";

        if(score >= 97){
            grade = "A+";
        }else if(score >= 93){
            grade = "A";
        }else if(score >= 90){
            grade = "A-";
        }else if(score >= 87){
            grade = "B+";
        }else if(score >= 83){
            grade = "B";
        }else if(score >= 80){
            grade = "B-";
        }else if(score >= 77){
            grade = "C+";
        }else if(score >= 73){
            grade = "C";
        }else if(score >= 70){
            grade = "C-";
        }else if(score >= 67){
            grade = "D+";
        }else if(score >= 63){
            grade = "D";
        }else if(score >= 60){
            grade = "D-";
        }else if(score >= 0){
            grade = "F";
        }

        return grade;
    }

}