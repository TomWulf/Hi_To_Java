public class SimpleMath
{
    public static void main(String[] args)
    {
        int valA = 56;
        int valB = 69;
        int valC = 67;
        int valD = 27;

        int sum = 0;
        int product = 0;
        int difference = 0;
        int quotient = 0;
        int modulo = 0;

        sum = valA + valB;
        System.out.println("The sum of " + valA + " and " + valB + " = " + sum);

        sum = valA + valB + valC;
        System.out.println("The sum of " + valA + " and " + valB +  " and " + valC + " = " + sum);

        product = valA * valC;

        System.out.println("The product of " + valA + " and " + valC + " is " + product);

        quotient = valA / valD;
        modulo = valA % valD;  // valA mod valB
        System.out.println("The quotient is " + quotient);
        System.out.println("The remainder is " + modulo);



    }
}
