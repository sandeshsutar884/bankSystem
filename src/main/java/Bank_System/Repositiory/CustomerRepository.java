package Bank_System.Repositiory;

import org.springframework.data.jpa.repository.JpaRepository;

import Bank_System.Model.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

}
