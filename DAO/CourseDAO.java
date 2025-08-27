package app.DAO;

import app.entities.Course;
import app.entities.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.TypedQuery;

import java.util.List;

public class CourseDAO {
    private final EntityManagerFactory emf;

    public CourseDAO
            (EntityManagerFactory emf){
        this.emf = emf;
    }

    public Course createCourse(Course c){
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.persist(c);
        em.getTransaction().commit();
        em.close();
        return c;
    }

    public Course findById(Course c){
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        Course found = em.find(Course.class, c.getId());
        em.getTransaction().commit();
        em.close();
        return found;
    }

    public List<Course> findAll(){
        EntityManager em = emf.createEntityManager();
        TypedQuery<Course> query= em.createQuery("SELECT c FROM Course c", Course.class);
        List<Course> result = query.getResultList();
        em.close();
        return result;
    }

    public Course courseUpdate(Course c){
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        Course updated = em.merge(c);
        em.getTransaction().commit();
        em.close();
        return  c;
    }

    public Boolean deleteById(int id){
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        Course course  = em.find(Course.class, id);
        boolean deleted = false;
        if(course != null){
            em.remove(course);
            deleted = false;
        }
        em.getTransaction().commit();
        em.close();
        return  deleted;

    }



}
