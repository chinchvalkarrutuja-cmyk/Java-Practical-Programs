import java.util.Scanner;
class Calculator {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String exitt="qq";
        String no1,no2,operand;
        float num1,num2;
        float total;
        do{
            System.out.println("Enter a:+,b:-,c:*,d:/ for operand or 'qq' for exit");
            operand=sc.nextLine();
            // xyz=operand!=exitt;
            // System.out.println(xyz);
            // System.out.println(operand);
            // System.out.println(exitt);
            switch(operand){
                case "qq":
                    System.out.print("hii");
                    break;
                // case operand when !operand.equals(exit)->
                default:
                    System.out.println("Enter num1 : ");
                    no1=sc.nextLine();
                    System.out.println("Enter num2 :");
                    no2=sc.nextLine();
                    num1=Float.parseFloat(no1);
                    num2=Float.parseFloat(no2);
        
                    switch(operand){
                        case "a":
                            total=num1+num2;
                            System.out.println("Addition : "+total);
                            break;
                        case "b":
                            total=num1-num2;
                            System.out.println("Substraction : "+total);
                            break;
                        case "c":
                            total=num1*num2;
                            System.out.println("Multiplication  :"+total);
                            break;
                        case "d":
                            total=num1/num2;
                            System.out.println("Division : "+total);
                            break;
                    }  
              }
        }while(!operand.equals(exitt));
    }
}