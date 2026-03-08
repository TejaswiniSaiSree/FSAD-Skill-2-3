

import org.hibernate.Session;
import org.hibernate.Transaction;

public class UpdateProduct {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Product p = session.get(Product.class, 1);

        p.setPrice(65000);
        p.setQuantity(15);

        tx.commit();
        session.close();

        System.out.println("Product updated successfully");
    }
}