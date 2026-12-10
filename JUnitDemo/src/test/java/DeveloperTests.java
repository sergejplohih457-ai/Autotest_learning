





import develop.Developer;
import develop.DeveloperLogik;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DeveloperTests {
    Developer developer = new Developer();
    DeveloperLogik logic = new DeveloperLogik();

    @BeforeEach
    public void setUp(){
        developer.setFirsName("Mark");
        developer.setLastName("Developer");
        developer.setSpecialty("JAVA");
        developer.setSalary(2000_00);
    }
    @AfterEach


    @Test
    public void shouldCreateDeveloperInstanceTest(){
        assertEquals("Simple", developer.getFirsName());
        assertEquals("Developer", developer.getLastName());
        assertEquals("Specialty", developer.getSpecialty());
        assertEquals(2000_00, developer.getSalary());
        System.out.println("Всё окей!");
    }


    @Test
    public void shouldCalculateAnnualSalaryTest(){
        assertEquals(24_000_00, logic.calculateAnnualSalary(developer));
    }

    @Test
    public void shouldCalculateHourRateTest(){
        assertEquals(12, logic.calculateHourRate(developer));
    }
}

