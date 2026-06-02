package repository.RepositoryImpl;

import jakarta.persistence.EntityManager;
import model.entity.Payment;
import repository.IRepository.PaymentRepository;
import utility.JPAUtil;

import java.util.List;
import java.util.Optional;

public class PaymentRepositoryImpl implements PaymentRepository {

    @Override
    public Payment save(Payment payment) {

        EntityManager em =
                JPAUtil.getEntityManagerFactory()
                        .createEntityManager();

        try {

            em.getTransaction().begin();

            em.persist(payment);

            em.getTransaction().commit();

            return payment;

        } catch (Exception e) {

            em.getTransaction().rollback();

            throw e;

        } finally {

            em.close();
        }
    }
    @Override
    public Payment update(Payment payment) {

        EntityManager em =
                JPAUtil.getEntityManagerFactory()
                        .createEntityManager();

        try {

            em.getTransaction().begin();

            Payment updated =
                    em.merge(payment);

            em.getTransaction().commit();

            return updated;

        } catch (Exception e) {

            em.getTransaction().rollback();

            throw e;

        } finally {

            em.close();
        }
    }
    @Override
    public void delete(Long id) {

        EntityManager em =
                JPAUtil.getEntityManagerFactory()
                        .createEntityManager();

        try {

            em.getTransaction().begin();

            Payment payment =
                    em.find(Payment.class, id);

            if (payment != null) {

                em.remove(payment);
            }

            em.getTransaction().commit();

        } catch (Exception e) {

            em.getTransaction().rollback();

            throw e;

        } finally {

            em.close();
        }
    }
    @Override
    public Optional<Payment> findById(Long id) {

        EntityManager em =
                JPAUtil.getEntityManagerFactory()
                        .createEntityManager();

        try {

            return Optional.ofNullable(
                    em.find(Payment.class, id));

        } finally {

            em.close();
        }
    }

    @Override
    public List<Payment> findAll() {

        EntityManager em =
                JPAUtil.getEntityManagerFactory()
                        .createEntityManager();

        try {

            return em.createQuery(
                            "SELECT p FROM Payment p",
                            Payment.class)
                    .getResultList();

        } finally {

            em.close();
        }
    }
}
