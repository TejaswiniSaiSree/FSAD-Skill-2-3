
import org.hibernate.Session;
import org.hibernate.Transaction;

public class InsertProduct {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Product p1 = new Product("Laptop", "Dell Laptop", 60000.0, 10);
        Product p2 = new Product("Mobile", "Samsung Phone", 30000.0, 20);

        session.persist(p1);
        session.persist(p2);

        tx.commit();
        session.close();

        System.out.println("Products inserted successfully");
    }
}