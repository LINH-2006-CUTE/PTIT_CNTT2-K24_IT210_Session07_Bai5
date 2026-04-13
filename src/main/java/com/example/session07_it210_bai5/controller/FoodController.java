import com.example.session07_it210_bai5.model.Combo;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@Controller
@RequestMapping("/food")
public class FoodController {

    @GetMapping("/add-combo")
    public String showForm(Model model) {
        model.addAttribute("combo", new Combo());
        return "food-add";
    }

    @PostMapping("/add-combo")
    public String saveCombo(@ModelAttribute("combo") Combo combo,
                            @RequestParam("banner") MultipartFile file,
                            Model model) {
        if (combo.getItemList() == null || combo.getItemList().size() < 2) {
            model.addAttribute("error", "Combo phải có ít nhất 2 món ăn!");
            return "food-add";
        }
        System.out.println("{ \"comboName\": \"" + combo.getComboName() + "\", \"items\": " + combo.getItemList() + " }");

        return "success";
    }
}