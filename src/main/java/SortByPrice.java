

import org.hibernate.Session;
import org.hibernate.query.Query;
import java.util.List;

public class SortByPrice {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        Query<Product> q = session.createQuery(
                "FROM Product ORDER BY price ASC", Product.class);

        List<Product> list = q.list();

        for(Product p : list){
            System.out.println(p.getName()+" "+p.getPrice());
        }

        session.close();
    }
}