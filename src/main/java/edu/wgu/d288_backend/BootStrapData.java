package edu.wgu.d288_backend;

import edu.wgu.d288_backend.dao.CustomerRepository;
import edu.wgu.d288_backend.dao.DivisionRepository;
import edu.wgu.d288_backend.entities.Customer;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class BootStrapData implements CommandLineRunner {

    private final CustomerRepository customerRepository;
    private final DivisionRepository divisionRepository;

    public BootStrapData(CustomerRepository customerRepository, DivisionRepository divisionRepository) {
        this.customerRepository = customerRepository;
        this.divisionRepository = divisionRepository;
    }

    @Override
    public void run(String... args) throws Exception {

        if (customerRepository.count() == 1) {
            Customer travis = new Customer();
            travis.setFirstName("Travis");
            travis.setLastName("Morgan");
            travis.setAddress("123 Morgan Rd.");
            travis.setPhone("7774444");
            travis.setPostal_code("77744");
            travis.setDivision(divisionRepository.getReferenceById(2L));

            customerRepository.save(travis);

            Customer ed = new Customer();
            ed.setFirstName("Ed");
            ed.setLastName("Sheldon");
            ed.setAddress("591 Sheldon Street");
            ed.setPhone("5555555");
            ed.setPostal_code("55555");
            ed.setDivision(divisionRepository.getReferenceById(67L));

            customerRepository.save(ed);

            Customer juan = new Customer();
            juan.setFirstName("Juan");
            juan.setLastName("Ruiz");
            juan.setAddress("385 Western Road");
            juan.setPhone("4820000");
            juan.setPostal_code("98765");
            juan.setDivision(divisionRepository.getReferenceById(3L));

            customerRepository.save(juan);

            Customer bruno = new Customer();
            bruno.setFirstName("Bruno");
            bruno.setLastName("Maroon");
            bruno.setAddress("JD11 Downing Street");
            bruno.setPhone("9855467");
            bruno.setPostal_code("45251");
            bruno.setDivision(divisionRepository.getReferenceById(12L));

            customerRepository.save(bruno);

            Customer anna = new Customer();
            anna.setFirstName("Anna");
            anna.setLastName("Doe");
            anna.setAddress("223A Cook Street");
            anna.setPhone("1234567");
            anna.setPostal_code("12345");
            anna.setDivision(divisionRepository.getReferenceById(101L));

            customerRepository.save(anna);
        }
    }
}