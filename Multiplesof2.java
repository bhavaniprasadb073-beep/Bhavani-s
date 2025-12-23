public class Multiplesof2 {
    public static void main(String[] args) {
        int[] multiples=new int[100];
        System.out.println("The multiples of 2 are: ");
        for(int i=1; i<100; i++){
            multiples[i]=2*i;
            System.out.print(" "+multiples[i] );
        }   
    }   
}