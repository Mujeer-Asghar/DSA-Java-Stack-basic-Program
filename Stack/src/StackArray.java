import java.util.Scanner;

public class StackArray {
    int[] stkArray;
    int top;
    int size;

    public StackArray() {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter size of array");
        size = sc.nextInt();
        stkArray = new int[size];
        this.top = -1;

    }

    public int top() {
        return stkArray[top];
    }

    public void push(int val) {
        stkArray[++top] = val;

    }

    public void pop() {

        stkArray[top] = 0;
        top--;

    }

    public void display() {
        for (int i = 0; i < top; i++) {
            System.out.println("value of index" + i + " " + stkArray[i]);
        }
    }
}
