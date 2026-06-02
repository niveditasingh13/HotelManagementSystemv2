package repository.RepositoryImpl;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import model.entity.Customer;
import org.hibernate.Transaction;
import repository.IRepository.CustomerRepository;
import utility.JPAUtil;

import java.util.List;
import java.util.Optional;

public class CustomerRepositoryImpl implements CustomerRepository {

    @Override
    public Customer save(Customer customer) {

        EntityManager em =
                JPAUtil.getEntityManagerFactory()
                        .createEntityManager();

        EntityTransaction tx =
                em.getTransaction();

        try {

            tx.begin();

            em.persist(customer);

            tx.commit();

            return customer;

        } catch (Exception e) {

            if (tx.isActive()) {
                tx.rollback();
            }

            throw new RuntimeException(e);

        } finally {

            em.close();
        }
    }

    @Override
    public Customer update(Customer customer) {

        EntityManager em =
                JPAUtil.getEntityManagerFactory()
                        .createEntityManager();

        EntityTransaction tx =
                em.getTransaction();

        try {

            tx.begin();

            Customer updated =
                    em.merge(customer);

            tx.commit();

            return updated;

        } catch (Exception e) {

            if (tx.isActive()) {
                tx.rollback();
            }

            throw new RuntimeException(e);

        } finally {

            em.close();
        }
    }
    @Override
    public void delete(Long id) {

        EntityManager em =
                JPAUtil.getEntityManagerFactory()
                        .createEntityManager();

        EntityTransaction tx =
                em.getTransaction();

        try {

            tx.begin();

            Customer customer =
                    em.find(Customer.class, id);

            if (customer != null) {
                em.remove(customer);
            }

            tx.commit();

        } catch (Exception e) {

            if (tx.isActive()) {
                tx.rollback();
            }

            throw new RuntimeException(e);

        } finally {

            em.close();
        }
    }
    @Override
    public Optional<Customer> findById(Long id) {

        EntityManager em =
                JPAUtil.getEntityManagerFactory()
                        .createEntityManager();

        try {

            return Optional.ofNullable(
                    em.find(Customer.class, id));

        } finally {

            em.close();
        }
    }

    @Override
    public List<Customer> findAll() {

        EntityManager em =
                JPAUtil.getEntityManagerFactory()
                        .createEntityManager();

        try {

            return em.createQuery(
                            "SELECT c FROM Customer c",
                            Customer.class)
                    .getResultList();

        } finally {

            em.close();
        }
    }
    @Override
    public Customer findByEmail(String email) {

        EntityManager em =
                JPAUtil.getEntityManagerFactory()
                        .createEntityManager();

        try {

            return em.createQuery(
                            "SELECT c FROM Customer c WHERE c.email = :email",
                            Customer.class)
                    .setParameter("email", email)
                    .getSingleResult();

        } catch (Exception e) {

            return null;

        } finally {

            em.close();
        }
    }
}
