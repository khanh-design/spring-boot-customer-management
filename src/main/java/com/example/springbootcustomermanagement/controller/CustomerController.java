package com.example.springbootcustomermanagement.controller;

import com.example.springbootcustomermanagement.model.Customer;
import com.example.springbootcustomermanagement.service.impl.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.util.Optional;

@Controller
@RequestMapping("/customers")
public class CustomerController {
    @Autowired
    private CustomerService customerService;

    @GetMapping("")
    public ModelAndView showIndex() {
        Iterable<Customer> customers = customerService.findAll();
        ModelAndView modelAndView = new ModelAndView("/customer/index");
        modelAndView.addObject("customers", customers);
        return modelAndView;
    }

    @GetMapping("/create")
    public String showCreate(Model model) {
        model.addAttribute("customer", new Customer());
        return "/customer/create";
    }

    @PostMapping("/create")
    public ModelAndView create(@ModelAttribute("customer") Customer customer) {
        customerService.save(customer);
        ModelAndView modelAndView = new ModelAndView("/customer/create");
        modelAndView.addObject("customer", new Customer());
        modelAndView.addObject("message", "New customer created successfully");
        return modelAndView;
    }

    @GetMapping("/edit/{id}")
    public String showEdit(Model model, @PathVariable Long id) {
        Optional<Customer> customer = customerService.findById(id);
        if (customer.isPresent()) {
            model.addAttribute("customer", customer.get());
            return "/customer/edit";
        }
        return "/error_404";
    }

    @RequestMapping("/edit")
    public ModelAndView edit(@ModelAttribute("customer") Customer customer) {
        customerService.save(customer);
        ModelAndView modelAndView = new ModelAndView("/customer/edit");
        modelAndView.addObject("message", "Customer updated successfully");
        modelAndView.addObject("customer", customer);
        return modelAndView;
    }

    @RequestMapping("/delete")
    public String delete(Model model, @ModelAttribute Customer customer) {
        customerService.delete(customer.getId());
        model.addAttribute("message", "Customer deleted successfully");
        return "redirect:/customers";
    }

    @GetMapping("/view/{id}")
    public String showView(Model model, @PathVariable Long id) {
        Optional<Customer> customer = customerService.findById(id);
        if (customer.isPresent()) {
            model.addAttribute("customer", customer.get());
            model.addAttribute("message", "Customer view successfully");
            return "/customer/view";
        }
        return "/error_404";
    }
}
