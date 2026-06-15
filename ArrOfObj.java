 class Product {
    String st;
    int pr, qt, bill;

    Product(String st, int pr, int qt) {
        this.st = st;
        this.pr = pr;
        this.qt = qt;
        bill = pr * qt;
    }

    void show() {
        System.out.println("Product Name : " + st);
        System.out.println("Price        : " + pr);
        System.out.println("Quantity     : " + qt);
        System.out.println("Bill         : " + bill);
        System.out.println();
    }
}

class ArrOfObj {
    public static void main(String[] args) {

        Product p[] = {
            new Product("Pen", 10, 5),
            new Product("Book", 50, 2),
            new Product("Bag", 500, 1)
        };

        for (int i = 0; i < p.length; i++) {
            p[i].show();
        }
    }
}