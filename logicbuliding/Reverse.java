import java.util.Scanner;

class Reverse {

    public int reverseDigits(int n) {

        int num = 0, s = 0;

        while(n > 0)
        {
            num = n % 10;
            n = n / 10;
            s = s * 10 + num;
        }

        return s;
    }

    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        Reverse obj = new Reverse();

        int ans = obj.reverseDigits(n);

        System.out.println(ans);
    }
}