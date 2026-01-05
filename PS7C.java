import java.util.ArrayList;
public class PS7C
{
    public static void main (String[] args) {
        /*for (int n : sieve(30)) {
            System.out.println(n);
        }*/
        //goldbach(6);
        //goldbach(10);
        ArrayList<Integer> a = new ArrayList<Integer>();
        ArrayList<Integer> b = new ArrayList<Integer>();
        for (int i = 1; i <= 4; i++) {
            a.add(i);
        }
        for (int i = 5; i <= 8; i++) {
            b.add(i);
        }
        for (int n : add(a, b)) {
            System.out.print(n);
        }
    }
    
    public static ArrayList<Integer> sieve(int n) {
        ArrayList<Integer> nums = new ArrayList<Integer>();
        for (int i = 0; i <= n; i++) {
            nums.add(i);
        }
        
        int p = 2;
        while (p < n) {
            for (int i = nums.size()-1; i > p; i--) {
                if (nums.get(i) % p == 0) nums.remove(i);
            }
            p++;
        }
        nums.remove(0);
        nums.remove(0);
        return nums;
    }
    
    public static void goldbach(int n) {
        ArrayList<Integer> primes = sieve(n);
        for (int out : primes) {
            for (int in : primes) {
                if (out + in == n) {
                   System.out.println(out + " " + in);
                   return; 
                }
            }
        }
    }
    
    public static ArrayList<Integer> add(ArrayList<Integer> a, ArrayList<Integer> b) {
        ArrayList<Integer> result = new ArrayList<Integer>();
        int addlength = Math.min(a.size(), b.size());
        int tens = 0;
        for (int i = addlength-1; i >= 0; i--) {
            int avalue = a.get(i);
            int bvalue = b.get(i);
            int sum = avalue + bvalue + tens;
            if (sum < 10) {
                result.add(0, sum);
                tens = 0;
            } else {
                tens = sum/10;
                int ones = sum%10;
                result.add(0, ones);
            }
        }
        return result;
        }
        
        
    }