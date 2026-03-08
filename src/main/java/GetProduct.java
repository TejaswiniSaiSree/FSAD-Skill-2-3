

import org.hibernate.Session;

public class GetProduct {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        Product p = session.get(Product.class, 1);

        System.out.println("Product Name: " + p.getName());
        System.out.println("Description: " + p.getDescription());
        System.out.println("Price: " + p.getPrice());
        System.out.println("Quantity: " + p.getQuantity());

        session.close();
    }
}