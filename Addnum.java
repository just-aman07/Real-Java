//Comand line run as java Addnum.java 5 10 to get output

class Addnum {
    public static void main(String [] args)
    {
        int sum = Integer.parseInt(args[0]) + Integer.parseInt(args[1]);
        System.out.println("Sum = " + sum);
    }
}
