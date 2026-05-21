import java.util.Scanner;

class FactorialNumber {

    int factorial(int n) {

        int fact = 1;

        for(int i = 1; i <= n; i++)
        {
            fact = fact * i;
        }

        return fact;
    }

    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        FactorialNumber obj = new FactorialNumber();

        int ans = obj.factorial(n);

        System.out.println(ans);
    }
}