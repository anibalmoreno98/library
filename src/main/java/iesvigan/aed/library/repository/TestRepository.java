package iesvigan.aed.library.repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import iesvigan.aed.library.model.Coche;
import iesvigan.aed.library.model.Person;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

@Repository
public class TestRepository {

    private EntityManagerFactory entityManagerFactory;
    private EntityManager entityManager;

    public TestRepository (){
        this.entityManagerFactory = null;
        this.entityManager = null;
    }

    private void abrirConexion() {
        this.entityManagerFactory = Persistence.createEntityManagerFactory("objectdb:libreria.db");
        this.entityManager =  this.entityManagerFactory.createEntityManager();
    }

    private void desconectar() {
        if (this.entityManager != null) {
            this.entityManager.close();
            this.entityManager = null;
        }
        if (this.entityManagerFactory != null) {
            this.entityManagerFactory.close();
            this.entityManagerFactory = null;
        }
    }

    public boolean anadir (Person persona) {

        abrirConexion();

        this.entityManager.getTransaction().begin();
        this.entityManager.persist(persona);
        this.entityManager.getTransaction().commit();

        desconectar();
        return true;
    }

    public Person findByID (int id) {
        abrirConexion();

        Person persona = this.entityManager.find(Person.class, id);

        desconectar();
        return persona;
    }

    public Coche findByMatricula (String matricula) {
        abrirConexion();

        Coche coche = this.entityManager.find(Coche.class, matricula);

        desconectar();
        return coche;
    }

    public boolean anadirCoche (Coche coche) {

        abrirConexion();

        this.entityManager.getTransaction().begin();
        this.entityManager.persist(coche);
        this.entityManager.getTransaction().commit();

        desconectar();
        return true;
    }

    public boolean updateColorCoche(String matricula, String nuevoColor) {
        abrirConexion();

        this.entityManager.getTransaction().begin();

        Coche coche = this.entityManager.find(Coche.class, matricula);
        if (coche == null) {
            this.entityManager.getTransaction().rollback();
            desconectar();
            return false;
        }

        coche.setColor(nuevoColor);
        this.entityManager.merge(coche);

        this.entityManager.getTransaction().commit();
        desconectar();
        return true;
    }

    public boolean save(Coche coche) {
        abrirConexion();

        this.entityManager.getTransaction().begin();
        this.entityManager.merge(coche);
        this.entityManager.getTransaction().commit();

        desconectar();
        return true;
    }

    public boolean updateNombrePersona(int id, String nuevoNombre) {
        abrirConexion();

        this.entityManager.getTransaction().begin();

        Person persona = this.entityManager.find(Person.class, id);

        if (persona == null) {
            this.entityManager.getTransaction().rollback();
            desconectar();
            return false;
        }

        persona.setNombre(nuevoNombre);
        this.entityManager.merge(persona);

        this.entityManager.getTransaction().commit();
        desconectar();
        return true;
    }

    public boolean eliminarCoche(String matricula) {
        abrirConexion();

        this.entityManager.getTransaction().begin();

        Coche coche = this.entityManager.find(Coche.class, matricula);

        if (coche == null) {
            this.entityManager.getTransaction().rollback();
            desconectar();
            return false;
        }

        this.entityManager.remove(coche);

        this.entityManager.getTransaction().commit();
        desconectar();
        return true;
    }

    public List<Person> findAllOrderByNumCochesDesc() {
        abrirConexion();

        List<Person> personas = this.entityManager
            .createQuery(
                "Select p FROM Person p LEFT JOIN p.coches c GROUP BY p ORDER BY COUNT(c) DESC",
                Person.class
            )
            .getResultList();
            desconectar();
            return personas;
    }
}
