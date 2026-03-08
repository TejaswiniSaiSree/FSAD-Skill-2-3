

import org.hibernate.Session;
import org.hibernate.query.Query;

public class AggregateQueries {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        // Count total number of products
        Query<Long> totalQuery = session.createQuery(
                "SELECT COUNT(*) FROM Product", Long.class);

        Long total = totalQuery.uniqueResult();
        System.out.println("Total products: " + total);


        // Count products where quantity > 0
        Query<Long> availableQuery = session.createQuery(
                "SELECT COUNT(*) FROM Product WHERE quantity > 0", Long.class);

        Long available = availableQuery.uniqueResult();
        System.out.println("Products with quantity > 0: " + available);


        // Minimum and Maximum price
        Query<Object[]> priceQuery = session.createQuery(
                "SELECT MIN(price), MAX(price) FROM Product", Object[].class);

        Object[] result = priceQuery.uniqueResult();

        System.out.println("Minimum price: " + result[0]);
        System.out.println("Maximum price: " + result[1]);

        session.close();
    }
}