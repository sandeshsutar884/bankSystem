package Bank_System.Service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import Bank_System.DTO.BankRequestDTO;
import Bank_System.DTO.BankResponseDTO;
import Bank_System.DTO.CustomerResponseDTO;
import Bank_System.DTO.CustomerReuqestDTO;
import Bank_System.Model.Bank;
import Bank_System.Model.Customer;
import Bank_System.Repositiory.CustomerRepository;
import Bank_System.Repositiory.bankRepositories;

@Service
public class BankService {

    private final bankRepositories bankrepo;
    private final CustomerRepository custrepo;

    public BankService(bankRepositories bankrepo, CustomerRepository custrepo) {
        this.bankrepo = bankrepo;
        this.custrepo = custrepo;
    }

    public CustomerResponseDTO addCustomer(CustomerReuqestDTO dto) {
        Customer customer = new Customer();
        customer.setName(dto.getName());
        Customer saved = custrepo.save(customer);

        return new CustomerResponseDTO(saved.getCustID(), saved.getName());
    }

    public CustomerResponseDTO getCustomerById(Long custID) {
        Customer customer = custrepo.findById(custID)
                .orElse(null);
        if (customer == null) {
            throw new RuntimeException("Id not found " + custID);
        }

        return new CustomerResponseDTO(customer.getCustID(), customer.getName());
    }

    public List<CustomerResponseDTO> getAllCustomer() {
        List<Customer> customers = custrepo.findAll();
        if (customers.isEmpty()) {
            throw new RuntimeException("Customer not found in lits");
        }
        List<CustomerResponseDTO> responseDTOs = new ArrayList<>();
        for (Customer customer : customers) {
            responseDTOs.add(new CustomerResponseDTO(customer.getCustID(), customer.getName()));
        }
        return responseDTOs;
    }

    public CustomerResponseDTO updateCustomerById(Long custId, CustomerReuqestDTO dto) {
        Customer customer = custrepo.findById(custId)
                .orElse(null);
        if (customer == null) {
            throw new RuntimeException("Customer id not found " + custId);
        }
        customer.setName(dto.getName());
        Customer updated = custrepo.save(customer);

        return new CustomerResponseDTO(updated.getCustID(), updated.getName());
    }

    public void deleteById(Long custId) {
        Customer customer = custrepo.findById(custId)
                .orElse(null);
        if (customer == null) {
            throw new RuntimeException("Customer not found " + custId);
        }
        custrepo.delete(customer);
    }

    public BankResponseDTO addBank(BankRequestDTO dto) {
        Bank bank = new Bank();
        bank.setAccountNumber(dto.getAccountNumber());
        Bank saved = bankrepo.save(bank);

        return new BankResponseDTO(saved.getTransId(), saved.getAccountNumber());
    }

    public BankResponseDTO getAccountbyId(Long transId) {
        Bank bank = bankrepo.findById(transId)
                .orElse(null);
        if (bank == null) {
            throw new RuntimeException("Account not found " + transId);
        }
        return new BankResponseDTO(bank.getTransId(), bank.getAccountNumber());
    }

    public List<BankResponseDTO> getAllAccount() {
        List<Bank> banks = bankrepo.findAll();
        if (banks.isEmpty()) {
            throw new RuntimeException("Account list not found");
        }
        List<BankResponseDTO> response = new ArrayList<>();

        for (Bank bank : banks) {
            response.add(new BankResponseDTO(bank.getTransId(), bank.getAccountNumber()));
        }
        return response;
    }

    public BankResponseDTO updateAccount(Long transId, BankRequestDTO dto){
        Bank bank = bankrepo.findById(transId)
        .orElse(null);
        if(bank == null){
            throw new RuntimeException("Account not found"+transId);
        }
        bank.setAccountNumber(dto.getAccountNumber());
        Bank updated = bankrepo.save(bank);
        return new BankResponseDTO(updated.getTransId(), updated.getAccountNumber());
    }

    public void deleteAccount(Long transId){
        Bank bank = bankrepo.findById(transId).orElse(null);
        if(bank == null){
            throw new RuntimeException("Account not found "+transId);
        }
        bankrepo.delete(bank);
    }
}
