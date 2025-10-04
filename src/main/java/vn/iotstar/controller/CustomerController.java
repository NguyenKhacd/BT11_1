package vn.iotstar.controller;

import vn.iotstar.models.Customer;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class CustomerController {

    private final List<Customer> customers = List.of(
            Customer.builder().id("001").name("Nguyễn Văn A").phoneNumber("0977693456")
                    .email("2311099@student.hcmute.edu.vn").build(),
            Customer.builder().id("002").name("Nguyễn Văn B").phoneNumber("0977693456")
                    .email("khacduong162005@gmail.com").build()
    );
    
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("title", "Trang chủ");
        return "index";
    }


    // Public API
    @GetMapping("/hello")
    public ResponseEntity<String> hello() {
        return ResponseEntity.ok("hello is Guest");
    }

    // Chỉ ADMIN mới xem được danh sách toàn bộ customer
    @GetMapping("/customer/all")
    @PreAuthorize("hasRole('ADMIN')")
    public String getCustomerList(Model model) {
        model.addAttribute("customers", customers);
        model.addAttribute("title", "Danh sách khách hàng");
        return "customer-list";
    }

    // USER và ADMIN đều xem được customer theo ID
    @GetMapping("/customer/{id}")
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    public String getCustomerById(@PathVariable("id") String id, Model model) {
        Customer customer = customers.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst()
                .orElse(null);
        
        if (customer != null) {
            model.addAttribute("customer", customer);
            model.addAttribute("title", "Chi tiết khách hàng");
            return "customer-detail";
        } else {
            return "error";
        }
    }
}
