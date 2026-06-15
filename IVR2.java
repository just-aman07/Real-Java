class Product
{
    int pr,qty;
    void billing()
    {
        System.out.println(pr*qty);
    }
}

class Mall
{
    static  Product penref = new Product();
}
public class IVR2
{
    public static void main(String[] args)
    {
        Mall.penref.pr = 20;
        Mall.penref.qty = 30;

        Mall.penref.billing();
    }
}