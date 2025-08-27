package app.DAO;

import app.entities.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.TypedQuery;
import org.hibernate.query.sqm.tuple.internal.AnonymousTupleBasicEntityIdentifierMapping;

import java.lang.reflect.Type;
import java.util.List;

public class StudentDAO {
    private final EntityManagerFactory emf;

    public StudentDAO(EntityManagerFactory emf){
        this.emf = emf;
    }

    public Student createStudent(Student student){
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.persist(student);
        em.getTransaction().commit();
        em.close();
        return  student;
    }

    public Student findById(Student student){
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        Student found = em.find(Student.class, student.getId());
        em.getTransaction().commit();
        em.close();
        return found;
    }

    public List<Student> findAll(){
        EntityManager em = emf.createEntityManager();
        TypedQuery<Student> query= em.createQuery("SELECT s FROM Student s", Student.class);
        List<Student> result = query.getResultList();
        em.close();
        return result;
    }

    public Student studentUpdate(Student s){
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        Student updated = em.merge(s);
        em.getTransaction().commit();
        em.close();
        return  s;
    }

    public Boolean deleteById(int id){
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        Student student  = em.find(Student.class, id);
        boolean deleted = false;
        if(student != null){
            em.remove(student);
            deleted = false;
        }
        em.getTransaction().commit();
        em.close();
        return  deleted;

    }


}
