package re.ss09bt01.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import re.ss09bt01.service.CartService;
import re.ss09bt01.model.Product;
import re.ss09bt01.respository.ProductRepository;

import java.util.List;

@Controller
public class CartController {
    private final CartService cartService = new CartService();
    private final ProductRepository productRepository = new ProductRepository();

    @GetMapping("/products")
    public String listProducts(Model model) {
        model.addAttribute("products", productRepository.findAll());
        return "products";
    }

    @PostMapping("/add-to-cart")
    public String addToCart(@RequestParam("productId") String productId, HttpSession session) {
        cartService.addToCart(productId, session);
        return "redirect:/checkout";
    }

    @GetMapping("/checkout")
    public String checkout(HttpSession session, Model model) {
        List<Product> cart = cartService.getCart(session);
        if (cart.isEmpty()) {
            model.addAttribute("message", "Giỏ hàng của bạn đang trống!");
        } else {
            model.addAttribute("message", "Bạn có " + cart.size() + " sản phẩm.");
            model.addAttribute("items", cart);
        }
        return "checkout-page";
    }

}
