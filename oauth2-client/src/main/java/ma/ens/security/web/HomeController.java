package ma.ens.security.web;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    // Page d'accueil - accessible à tous
    @GetMapping("/")
    public String home() {
        return "index";
    }

    // Page de profil - affiche les infos de l'utilisateur connecté
    // Spring injecte automatiquement l'utilisateur OAuth2
    @GetMapping("/profile")
    public String profile(Model model, @AuthenticationPrincipal OAuth2User user) {

        // On vérifie si l'utilisateur est connecté
        if (user != null) {
            // On récupère les attributs fournis par Google
            model.addAttribute("name", user.getAttribute("name"));
            model.addAttribute("email", user.getAttribute("email"));
            model.addAttribute("picture", user.getAttribute("picture"));
        }

        return "profile";
    }
}