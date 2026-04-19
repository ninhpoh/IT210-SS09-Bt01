package re.ss09bt01.service;

import jakarta.servlet.http.HttpSession;
import re.ss09bt01.model.Product;
import re.ss09bt01.respository.ProductRepository;

import java.util.ArrayList;
import java.util.List;

public class CartService {
    private final ProductRepository productRepository = new ProductRepository();

    public List<Product> getCart(HttpSession session) {
        List<Product> cart = (List<Product>) session.getAttribute("myCart");
        if (cart == null) {
            cart = new ArrayList<>();
            session.setAttribute("myCart", cart);
        }
        return cart;
    }

    public void addToCart(String productId, HttpSession session) {
        Product product = productRepository.findById(productId);
        if (product != null) {
            List<Product> cart = getCart(session);
            cart.add(product);
        }
    }

}
