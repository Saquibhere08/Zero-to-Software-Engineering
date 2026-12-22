package JavaProgramming.BasicMaths;

public class largestDigit {
    public static void main(String[] args) {
        int n=121;
        System.out.println("n: "+n);
        System.out.println("Largest Digit: "+largestDigitNumber(n));
    }
    static int largestDigitNumber(int n){
        int largest=0;
        while(n>0){
            int r=n%10;
            n=n/10;
            if(r>largest){
                largest=r;
        }
        
    }
    return largest;
}
}


