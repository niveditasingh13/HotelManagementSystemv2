package repository.RepositoryImpl;

import model.entity.Room;
import repository.IRepository.RoomRepository;
import jakarta.persistence.EntityManager;
import utility.JPAUtil;
import java.util.Optional;
import java.util.List;

public class RoomRepositoryImpl implements RoomRepository {


    @Override
    public Room save(Room room) {

        EntityManager em =
                JPAUtil.getEntityManagerFactory()
                        .createEntityManager();

        try {

            em.getTransaction().begin();

            em.persist(room);

            em.getTransaction().commit();

            return room;

        } catch (Exception e) {

            em.getTransaction().rollback();

            throw e;

        } finally {

            em.close();
        }
    }

    @Override
    public Room update(Room room) {

        EntityManager em =
                JPAUtil.getEntityManagerFactory()
                        .createEntityManager();

        try {

            em.getTransaction().begin();

            Room updated = em.merge(room);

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

            Room room = em.find(Room.class, id);

            if (room != null) {
                em.remove(room);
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
    public Optional<Room> findById(Long id) {

        EntityManager em =
                JPAUtil.getEntityManagerFactory()
                        .createEntityManager();

        try {

            return Optional.ofNullable(
                    em.find(Room.class, id));

        } finally {

            em.close();
        }
    }

    @Override
    public List<Room> findAll() {

        EntityManager em =
                JPAUtil.getEntityManagerFactory()
                        .createEntityManager();

        try {

            return em.createQuery(
                            "SELECT r FROM Room r",
                            Room.class)
                    .getResultList();

        } finally {

            em.close();
        }
    }

    @Override
    public Room findByRoomNumber(String roomNumber) {

        EntityManager em =
                JPAUtil.getEntityManagerFactory()
                        .createEntityManager();

        try {

            return em.createQuery(
                            "SELECT r FROM Room r WHERE r.roomNumber = :roomNumber",
                            Room.class)
                    .setParameter("roomNumber", roomNumber)
                    .getSingleResult();

        } catch (Exception e) {

            return null;

        } finally {

            em.close();
        }

    }

    @Override
    public List<Room> findAvailableRooms() {

        EntityManager em =
                JPAUtil.getEntityManagerFactory()
                        .createEntityManager();

        try {

            return em.createQuery(
                            "SELECT r FROM Room r WHERE r.status='AVAILABLE'",
                            Room.class)
                    .getResultList();

        }
        finally {

            em.close();
        }
    }

}
