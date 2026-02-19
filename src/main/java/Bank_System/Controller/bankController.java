package Bank_System.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import Bank_System.DTO.BankRequestDTO;
import Bank_System.DTO.BankResponseDTO;
import Bank_System.DTO.CustomerResponseDTO;
import Bank_System.DTO.CustomerReuqestDTO;
import Bank_System.Service.BankService;




@RestController
@RequestMapping("/bank")
public class bankController {

    private final BankService bankService;

    public bankController(BankService bankService){
        this.bankService = bankService;
    }

    @PostMapping
    public CustomerResponseDTO addCustomer(@RequestBody CustomerReuqestDTO dto) {
        return bankService.addCustomer(dto);
    }

    @GetMapping("/{id}")
    public CustomerResponseDTO getCustomerById(@PathVariable Long id) {
        return bankService.getCustomerById(id);
    }

    @GetMapping
    public List<CustomerResponseDTO> getAllCustomer() {
        return bankService.getAllCustomer();
    }
     
    @PutMapping("/{id}")
    public CustomerResponseDTO updateCustomerById(@PathVariable Long id , CustomerReuqestDTO dto){
        return bankService.updateCustomerById(id, dto);
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id){
         bankService.deleteById(id);
    }

    @PostMapping
    public BankResponseDTO addBank(@RequestBody BankRequestDTO dto) {
        return bankService.addBank(dto);
    }

    @GetMapping("/{id}")
    public BankResponseDTO getAccountbyId(@PathVariable Long id) {
        return bankService.getAccountbyId(id);
    }

    @GetMapping
    public List<BankResponseDTO> getAllAccount() {
        return bankService.getAllAccount();
    }

    @PutMapping("/{id}")
    public BankResponseDTO updateAccount(@PathVariable Long id , BankRequestDTO dto) {
        return  bankService.updateAccount(id, dto);
    }
    
    @DeleteMapping("/{id}")
    public void deleteAccount(@PathVariable Long id){
        bankService.deleteAccount(id);
    }
}

