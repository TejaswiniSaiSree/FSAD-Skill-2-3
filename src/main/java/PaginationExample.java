

import org.hibernate.Session;
import org.hibernate.query.Query;
import java.util.List;

public class PaginationExample {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        Query<Product> q = session.createQuery("FROM Product", Product.class);

        q.setFirstResult(0);
        q.setMaxResults(3);

        List<Product> list = q.list();

        for(Product p:list){
            System.out.println(p.getName());
        }

        session.close();
    }
}