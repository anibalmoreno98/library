package iesvigan.aed.library.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import iesvigan.aed.library.model.Person;
import iesvigan.aed.library.service.TestService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;



@Controller
@RequestMapping("/test")
public class TestController {

    private  TestService testService;

    public TestController (TestService testService) {
        this.testService = testService;
    }
    
    @GetMapping("/add/{dni}/{nombre}/{apellido}/{edad}")
    public String addPerson(@PathVariable String dni, @PathVariable String nombre, @PathVariable String apellido, @PathVariable int edad, Model model) {

        boolean resultado = this.testService.addPerson(dni, nombre, apellido, edad);
        model.addAttribute("anadido", resultado);
        return "anadirPersona";
        
    }

    @GetMapping("/find/{id}")
    public String findById(@PathVariable int id, Model model) {

        Person persona = this.testService.findById(id);
        model.addAttribute("person", persona);
        return "findById";
    }

    @GetMapping("/addCoche/{matricula}/{color}/{idPersona}")
    public String addCoche(@PathVariable String matricula, @PathVariable String color, @PathVariable int idPersona, Model model) {

        boolean resultado = this.testService.addCoche(matricula, color, idPersona);
        model.addAttribute("anadido", resultado);
        return "anadirCoche";
        
    }

    @GetMapping("/updateColorCoche/{matricula}/{nuevoColor}")
    public String updateColorCoche(@PathVariable String matricula, @PathVariable String nuevoColor, Model model) {

        boolean resultado = testService.updateColorCoche(matricula, nuevoColor);
        model.addAttribute("actualizado", resultado);
        return "actualizarCoche";
        
    }

    @GetMapping("/updateNombrePersona/{id}/{nuevoNombre}")
    public String updateNombrePersona(@PathVariable int id, @PathVariable String nuevoNombre, Model model) {

        boolean resultado = testService.updateNombrePersona(id, nuevoNombre);
        model.addAttribute("actualizado", resultado);

        return "actualizarPersona";
    }

    @GetMapping("/eliminarCoche/{matricula}")
    public String eliminarCoche(@PathVariable String matricula, Model model) {

        boolean resultado = testService.eliminarCoche(matricula);
        model.addAttribute("eliminado", resultado);

        return "eliminarCoche";
    }

    @GetMapping("/personasOrdenadasPorCoches")
    public String personasOrdenadasPorCoches(Model model) {

        List<Person> personas = testService.findAllOrderByNumCochesDesc();
        model.addAttribute("personas", personas);

        return "listaPersonasPorCoches";
    }
}
