public class Main {
    public static void main(String[] args){
        Product p1 = new Product(1, "Яблоко", 90, "Фрукты");
        Product p2 = new Product(1, "Яблоко", 90, "Фрукты");
        Product p3 = new Product(3, "Груша", 70, "Фрукты");
        Product p4 = new Product(3, "Груша", 80, "Фрукты");
        Product p5 = new Product(2, "Банан", 150, "Фрукты");
        Product p6 = new Product(7, "Ананас", 200, "Фрукты");


        System.out.println("\nТовары:");
        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p3);
        System.out.println(p4);
        System.out.println(p5);
        System.out.println(p6);

        System.out.println("\nСравнение товаров:");
        System.out.println("p1.equals(p2): " + p1.equals(p2));
        System.out.println("p3.equals(p4): " + p3.equals(p4));
        System.out.println("p5.equals(p6): " + p5.equals(p6));

        Order o1 = new Order("Анастасия", new Product[]{p1, p3});
        Order o2 = new Order("Роман", new Product[]{p4, p5});
        Order o3 = new Order("Роман", new  Product[]{p4, p5});
        Order o4 = new Order("Анастасия", new Product[]{p2, p6});

        System.out.println("\nСрвнение корзин:");
        System.out.println("o1.equals(o2): " + o1.equals(o2));
        System.out.println("o2.equals(o3): " + o2.equals(o3));
        System.out.println("o3.equals(o4): " + o3.equals(o4));
        System.out.println("o1.equals(o4): " + o1.equals(o4));
    }
}
