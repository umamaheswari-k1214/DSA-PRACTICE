import java.util.Scanner;

class GreatestCommon{

    public static int gcd(int a, int b) {

        if(a % b == 0)
        {
            return b;
        }

        return gcd(b, a % b);
    }

    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();

        int ans = gcd(a, b);

        System.out.println(ans);
    }
}