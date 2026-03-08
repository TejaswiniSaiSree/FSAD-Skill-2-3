

import org.hibernate.Session;
import org.hibernate.query.Query;
import java.util.List;

public class GroupByExample {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        Query<Object[]> query = session.createQuery(
                "SELECT description, COUNT(*) FROM Product GROUP BY description",
                Object[].class);

        List<Object[]> list = query.list();

        for (Object[] row : list) {
            System.out.println(row[0] + " : " + row[1]);
        }

        session.close();
    }
}