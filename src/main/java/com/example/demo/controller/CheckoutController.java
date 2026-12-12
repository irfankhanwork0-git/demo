
package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.demo.entity.User;
import com.example.demo.entity.Cart;
import com.example.demo.repository.CartRepository;

import jakarta.servlet.http.HttpSession;

@Controller
public class CheckoutController {

    @Autowired
    private CartRepository cartRepo;

    // Open Checkout Page
    @GetMapping("/checkout")
    public String checkout(
            HttpSession session,
            Model model) {

        User user = (User) session.getAttribute("user");

        if (user == null) {
            return "redirect:/login";
        }

        List<Cart> cartItems =
                cartRepo.findByUserId(user.getId());

        double grandTotal = 0;

        for (Cart c : cartItems) {

            grandTotal +=
                    c.getProduct().getPrice()
                    * c.getQuantity();
        }

        model.addAttribute("cartItems", cartItems);

        model.addAttribute("grandTotal", grandTotal);

        return "checkout";
    }
}
