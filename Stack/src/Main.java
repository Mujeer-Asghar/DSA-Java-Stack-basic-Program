import java.util.Scanner;

public class Main {
    public void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        StackArray skt = new StackArray();
        int ch;
        do {
            System.out.println("1 for add");
            System.out.println("2 for delete");
            System.out.println("1 for value of top");
            System.out.println("4 for Display all ");
            System.out.println("5 for Exit ");

            ch = sc.nextInt();
            if (ch == 1) {
                skt.push(6);
                System.out.println("added ");
            } else if (ch == 2) {
                skt.pop();
                System.out.print("value is deleted ");
            } else if (ch == 3) {
                System.out.print("value of top is " + skt.top());

            } else if (ch == 4) {
                skt.display();
            } else {
                System.out.println("thanks for using program  ");
            }

        } while (ch != 5);
    }
}
