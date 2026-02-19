package Bank_System.Repositiory;

import org.springframework.data.jpa.repository.JpaRepository;

import Bank_System.Model.Bank;

public interface  bankRepositories extends JpaRepository<Bank, Long>{

}
