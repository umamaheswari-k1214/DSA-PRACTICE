import java.util.Scanner;
class Armstrong {
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int s=0,num=0;
        int k = n;
        while(n>0)
        {
            num = n%10;
            n = n/10;
            s = s+(num*num*num);
        }
        if(k==s)
        {
          System.out.println("true");
        }
        else
        {
            System.out.println("false");
        }
    }
}
