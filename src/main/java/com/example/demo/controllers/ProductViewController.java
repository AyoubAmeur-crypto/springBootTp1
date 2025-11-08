
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.demo.Repo;
import com.example.demo.models.Product;


@Controller
public class ProductViewController {

    private final Repo produitRepository;

    public ProductViewController(Repo produitRepository) {
        this.produitRepository = produitRepository;
    }

    @GetMapping("/ui/products")
    public String products(Model model) {
        List<Product> produits = produitRepository.findAll();
        model.addAttribute("produits", produits);
        return "index.html"; 
    }
}