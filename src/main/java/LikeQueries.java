

import org.hibernate.Session;
import java.util.List;

public class LikeQueries {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        // Names starting with M
        List<Product> list = session.createQuery(
                "FROM Product WHERE name LIKE 'M%'", Product.class)
                .list();

        for(Product p : list){
            System.out.println(p.getName());
        }

        session.close();
    }
}