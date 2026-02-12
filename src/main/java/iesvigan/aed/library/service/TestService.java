package iesvigan.aed.library.service;

import java.util.List;

import org.springframework.stereotype.Service;

import iesvigan.aed.library.model.Coche;
import iesvigan.aed.library.model.Person;
import iesvigan.aed.library.repository.TestRepository;

@Service
public class TestService {

    private TestRepository testRepository;

    public TestService (TestRepository testRepository) {
        this.testRepository = testRepository;
    }
    
    public boolean addPerson (String dni, String nombre, String apellido, int edad) {
        Person nuevaPersona = new Person(dni, nombre, apellido, edad);
        return this.testRepository.anadir(nuevaPersona);
    }

    public Person findById (int id) {
        return this.testRepository.findByID(id);

    }

    public boolean addCoche(String matricula, String color, int idPersona) {

        Person propietario = testRepository.findByID(idPersona);

        if (propietario == null) {
            return false;
        }

        Coche coche = new Coche(matricula, color);
        coche.setPropietario(propietario);

        return testRepository.anadirCoche(coche);
    }

    public boolean updateColorCoche(String matricula, String nuevoColor) {
        return testRepository.updateColorCoche(matricula, nuevoColor);
    }

    public boolean updateNombrePersona(int id, String nuevoNombre) {
        return testRepository.updateNombrePersona(id, nuevoNombre);
    }

    public boolean eliminarCoche(String matricula) {
        return testRepository.eliminarCoche(matricula);
    }

    public List<Person> findAllOrderByNumCochesDesc() {
        return testRepository.findAllOrderByNumCochesDesc();
    }

}
