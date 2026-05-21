import java.util.Scanner;

class Fibonacci {

    public int nthFibonacci(int n) {

        if(n == 0)
        {
            return 0;
        }

        int f[] = new int[n + 1];

        f[0] = 0;
        f[1] = 1;

        for(int i = 2; i <= n; i++)
        {
            f[i] = f[i - 1] + f[i - 2];
        }

        return f[n];
    }

    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        Fibonacci obj = new Fibonacci();

        int ans = obj.nthFibonacci(n);

        System.out.println(ans);
    }
}