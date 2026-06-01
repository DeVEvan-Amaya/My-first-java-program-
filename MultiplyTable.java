import java.util.Scanner;

void main (){
    Scanner teclado = new Scanner(System.in);
    System.out.print("Enter a number you wish to multiply:  ");

    int resultNumber = teclado.nextInt();


    for (int i = 1; i <= 10; i++) {
        int number = resultNumber * i;
        System.out.println(resultNumber + " x " + i + " = " + number);
    }

}