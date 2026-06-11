package repository.RepositoryImpl;
import jakarta.persistence.EntityManager;

import model.entity.Booking;
import repository.IRepository.BookingRepository;
import utility.JPAUtil;

import java.util.List;
import java.util.Optional;

public class BookingRepositoryImpl implements BookingRepository {

    @Override
    public Booking save(Booking booking) {

        EntityManager em =
                JPAUtil.getEntityManagerFactory()
                        .createEntityManager();

        try {

            em.getTransaction().begin();

            em.persist(booking);

            em.getTransaction().commit();

            return booking;

        } catch (Exception e) {

            em.getTransaction().rollback();

            throw e;

        } finally {

            em.close();
        }
    }

    @Override
    public Booking update(Booking booking) {

        EntityManager em =
                JPAUtil.getEntityManagerFactory()
                        .createEntityManager();

        try {

            em.getTransaction().begin();

            Booking updated =
                    em.merge(booking);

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

            Booking booking =
                    em.find(Booking.class, id);

            if (booking != null) {

                em.remove(booking);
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
    public Optional<Booking> findById(Long id) {

        EntityManager em =
                JPAUtil.getEntityManagerFactory()
                        .createEntityManager();

        try {

            return Optional.ofNullable(
                    em.find(Booking.class, id));

        } finally {

            em.close();
        }
    }

    @Override
    public List<Booking> findAll() {

        EntityManager em =
                JPAUtil.getEntityManagerFactory()
                        .createEntityManager();

        try {

            return em.createQuery(
                            "SELECT b FROM Booking b",
                            Booking.class)
                    .getResultList();

        } finally {

            em.close();
        }
    }
    @Override
    public List<Booking> findByCustomerId(
            Long customerId) {

        EntityManager em =
                JPAUtil.getEntityManagerFactory()
                        .createEntityManager();

        try {

            return em.createQuery(
                            "SELECT b FROM Booking b WHERE b.customer.customerId = :customerId",
                            Booking.class)
                    .setParameter(
                            "customerId",
                            customerId)
                    .getResultList();

        } finally {

            em.close();
        }
    }
    @Override
    public boolean existsByRoomId(Long roomId)
    {
        EntityManager em =
                JPAUtil.getEntityManagerFactory()
                        .createEntityManager();

        try {

            Long count =
                    em.createQuery(
                                    "SELECT COUNT(b) FROM Booking b WHERE b.room.roomId = :roomId",
                                    Long.class)
                            .setParameter("roomId", roomId)
                            .getSingleResult();

            return count > 0;
        }
        finally {
            em.close();
        }
    }



}
