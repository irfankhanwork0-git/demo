/*
 * package com.example.demo.controller;
 * 
 * import org.springframework.beans.factory.annotation.Autowired; import
 * org.springframework.stereotype.Controller; import
 * org.springframework.ui.Model; import
 * org.springframework.web.bind.annotation.GetMapping; import
 * org.springframework.web.bind.annotation.PathVariable; import
 * org.springframework.web.bind.annotation.PostMapping; import
 * org.springframework.transaction.annotation.Transactional;
 * 
 * import com.example.demo.entity.Cart; import com.example.demo.entity.User;
 * import com.example.demo.entity.Order;
 * 
 * import com.example.demo.repository.CartRepository; import
 * com.example.demo.repository.OrderRepository;
 * 
 * import jakarta.servlet.http.HttpSession;
 * 
 * @Controller public class OrderController {
 * 
 * @Autowired private CartRepository cartRepo;
 * 
 * @Autowired private OrderRepository orderRepo;
 * 
 * 
 * // Place Order
 * 
 * @PostMapping("/placeOrder")
 * 
 * @Transactional public String placeOrder(HttpSession session) {
 * 
 * User user = (User) session.getAttribute("user");
 * 
 * if (user == null) { return "redirect:/login"; }
 * 
 * var cartItems = cartRepo.findByUserId(user.getId());
 * 
 * if (cartItems.isEmpty()) { return "redirect:/cart"; }
 * 
 * for (Cart c : cartItems) {
 * 
 * Order order = new Order();
 * 
 * order.setUserId(user.getId());
 * 
 * order.setProductId(c.getProductId());
 * 
 * order.setQuantity(c.getQuantity());
 * 
 * order.setTotalPrice( c.getProduct().getPrice() c.getQuantity() );
 * 
 * order.setStatus("Pending");
 * 
 * orderRepo.save(order); }
 * 
 * // Clear Cart cartRepo.deleteAll(cartItems);
 * 
 * return "redirect:/myOrders"; }
 * 
 * 
 * // My Orders
 * 
 * @GetMapping("/myOrders") public String myOrders( HttpSession session, Model
 * model) {
 * 
 * User user = (User) session.getAttribute("user");
 * 
 * if (user == null) { return "redirect:/login"; }
 * 
 * model.addAttribute( "orders", orderRepo.findByUserId(user.getId()) );
 * 
 * return "my-orders"; }
 * 
 * 
 * // Admin Orders
 * 
 * @GetMapping("/admin/orders") public String adminOrders(Model model) {
 * 
 * model.addAttribute( "orders", orderRepo.findAll() );
 * 
 * return "admin-orders"; }
 * 
 * 
 * 
 * 
 * // Update Order Status
 * 
 * @GetMapping("/updateOrderStatus/{id}") public String
 * updateOrderStatus(@PathVariable Long id) {
 * 
 * Order order = orderRepo.findById(id).orElse(null);
 * 
 * if (order != null) {
 * 
 * order.setStatus("Delivered");
 * 
 * orderRepo.save(order); }
 * 
 * return "redirect:/admin/orders"; } }
 */

package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.entity.Cart;
import com.example.demo.entity.Order;
import com.example.demo.entity.User;
import com.example.demo.repository.CartRepository;
import com.example.demo.repository.OrderRepository;

import jakarta.servlet.http.HttpSession;

@Controller
public class OrderController {

    @Autowired
    private CartRepository cartRepo;

    @Autowired
    private OrderRepository orderRepo;

    // ---------- Checkout page ----------
    @GetMapping("/checkout")
    public String checkout(HttpSession session, Model model) {

        User user = (User) session.getAttribute("user");

        if (user == null) {
            return "redirect:/login";
        }

        var cartItems = cartRepo.findByUserId(user.getId());

        if (cartItems.isEmpty()) {
            return "redirect:/cart";
        }

        double grandTotal = 0;
        for (Cart c : cartItems) {
            grandTotal += c.getProduct().getPrice() * c.getQuantity();
        }

        model.addAttribute("cartItems", cartItems);
        model.addAttribute("grandTotal", grandTotal);

        return "checkout";
    }

    // ---------- Place order (with delivery address) ----------
    @PostMapping("/placeOrder")
    @Transactional
    public String placeOrder(
            @RequestParam String fullName,
            @RequestParam String phone,
            @RequestParam String address,
            @RequestParam String city,
            @RequestParam String state,
            @RequestParam String pincode,
            HttpSession session) {

        User user = (User) session.getAttribute("user");

        if (user == null) {
            return "redirect:/login";
        }

        var cartItems = cartRepo.findByUserId(user.getId());

        if (cartItems.isEmpty()) {
            return "redirect:/cart";
        }

        if (fullName.isBlank() || address.isBlank() || city.isBlank()
                || state.isBlank() || !phone.matches("\\d{10}")
                || !pincode.matches("\\d{6}")) {
            return "redirect:/checkout";
        }

        for (Cart c : cartItems) {

            Order order = new Order();

            order.setUserId(user.getId());
            order.setProductId(c.getProductId());
            order.setQuantity(c.getQuantity());
            order.setTotalPrice(c.getProduct().getPrice() * c.getQuantity());
            order.setStatus("Pending");

            order.setFullName(fullName.trim());
            order.setPhone(phone.trim());
            order.setAddress(address.trim());
            order.setCity(city.trim());
            order.setState(state.trim());
            order.setPincode(pincode.trim());

            orderRepo.save(order);
        }

        cartRepo.deleteAll(cartItems);

        return "redirect:/myOrders";
    }

    // ---------- My orders ----------
    @GetMapping("/myOrders")
    public String myOrders(HttpSession session, Model model) {

        User user = (User) session.getAttribute("user");

        if (user == null) {
            return "redirect:/login";
        }

        model.addAttribute("orders", orderRepo.findByUserId(user.getId()));

        return "my-orders";
    }

    // ---------- Admin orders ----------
    @GetMapping("/admin/orders")
    public String adminOrders(HttpSession session, Model model) {

        if (!isAdmin(session)) {
            return "redirect:/login";
        }

        model.addAttribute("orders", orderRepo.findAll());

        return "admin-orders";
    }

    // ---------- Mark as delivered ----------
    @GetMapping("/updateOrderStatus/{id}")
    public String updateOrderStatus(@PathVariable Long id, HttpSession session) {

        if (!isAdmin(session)) {
            return "redirect:/login";
        }

        Order order = orderRepo.findById(id).orElse(null);

        if (order != null) {
            order.setStatus("Delivered");
            orderRepo.save(order);
        }

        return "redirect:/admin/orders";
    }

    // ---------- Helper ----------
    private boolean isAdmin(HttpSession session) {
        User user = (User) session.getAttribute("user");
        return user != null && "ADMIN".equals(user.getRole());
    }
}