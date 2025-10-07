public class Fibbonacci 

{
    public static void main (String[] args) {
        Scanner sc = new Scanner (System.in);
    System.out.println("Enter the number of terms:");
     int n = sc.nextInt();
    Fibbonacci(n);
    
    }

    

    int a = 0, b = 1, c;
    System.out.println("Fibbonacci series:" + a + " " + b);
    for (int i = 2; i< n; i++){
        c = a+ b;
        System.out.println(" " + c);
        a = b;
        b = c; 
    }
    System.out.println();    
    }
}