package iesvigan.aed.library.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Coche {

    @Id
    @GeneratedValue
    private int id;
    private String matricula;
    private String color;

    @ManyToOne
    private Person propietario;

    public Coche() {
    }

    public Coche(String matricula, String color) {
        this.matricula = matricula;
        this.color = color;
    }
    public String getMatricula() {
        return matricula;
    }

    public String getColor() {
        return color;
    }
    public void setColor(String color) {
        this.color = color;
    }

    public int getId() {
        return id;
    }

    public Person getPropietario() {
        return propietario;
    }

    public void setPropietario(Person propietario) {
        this.propietario = propietario;
    }
}