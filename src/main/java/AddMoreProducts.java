

import org.hibernate.Session;
import org.hibernate.Transaction;

public class AddMoreProducts {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.persist(new Product("Laptop","Electronics",60000,10));
        session.persist(new Product("Phone","Electronics",30000,20));
        session.persist(new Product("Tablet","Electronics",25000,5));
        session.persist(new Product("Mouse","Accessories",800,50));
        session.persist(new Product("Keyboard","Accessories",1500,40));
        session.persist(new Product("Monitor","Electronics",12000,15));
        session.persist(new Product("Headphones","Accessories",2000,30));
        session.persist(new Product("Speaker","Accessories",3500,25));

        tx.commit();
        session.close();

        System.out.println("Products inserted");
    }
}