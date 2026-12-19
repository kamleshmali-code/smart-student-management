
package com.e_commerce.store.controller;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.security.Principal;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.e_commerce.store.entity.Category;
import com.e_commerce.store.entity.Product;
import com.e_commerce.store.entity.User;
import com.e_commerce.store.service.CartService;
import com.e_commerce.store.service.CategoryService;
import com.e_commerce.store.service.ProductService;
import com.e_commerce.store.service.UserService;
import com.e_commerce.store.utils.CommonUtils;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
public class HomeViewController {

    @Autowired
    private ProductService productService;

    @Autowired
    private CategoryService categoryService;

    @Autowired
    private UserService userService;

    @Autowired
    private CommonUtils commonUtils;

    @Autowired
    private CartService cartService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // Common user details for all controller requests
    @ModelAttribute
    public void getUserDetails(Principal principal, Model model) {

        if (principal != null) {

            String currentLoggedInUserEmail = principal.getName();

            User currentUserDetails =
                    userService.getUserByEmail(currentLoggedInUserEmail);

            if (currentUserDetails != null) {

                model.addAttribute(
                        "currentLoggedInUserDetails",
                        currentUserDetails
                );

                Long countCartForUser =
                        cartService.getCounterCart(currentUserDetails.getId());

                model.addAttribute("countCartForUser", countCartForUser);
            }
        }

        List<Category> allActiveCategory =
                categoryService.findAllActiveCategory();

        model.addAttribute("allActiveCategory", allActiveCategory);
    }

    // HOME PAGE
    @GetMapping("/")
    public String homeIndex(Model model) {

        List<Category> allActiveCategory =
                categoryService.findAllActiveCategory();

        List<Category> latestSixActiveCategory =
                allActiveCategory.stream()
                        .sorted((cat1, cat2) ->
                                cat2.getId().compareTo(cat1.getId()))
                        .limit(6)
                        .toList();

        List<Product> latestEightActiveProducts =
                productService.findAllActiveProducts("")
                        .stream()
                        .sorted((p1, p2) ->
                                p2.getId().compareTo(p1.getId()))
                        .limit(8)
                        .toList();

        model.addAttribute(
                "latestEightActiveProducts",
                latestEightActiveProducts
        );

        model.addAttribute(
                "latestSixActiveCategory",
                latestSixActiveCategory
        );

        return "index.html";
    }

    // LOGIN PAGE
    @GetMapping("/signin")
    public String login() {
        return "login";
    }

    // REGISTER PAGE
    @GetMapping("/register")
    public String register() {
        return "register";
    }

    // PRODUCT LIST
    @GetMapping("/products")
    public String product(
            Model model,
            @RequestParam(name = "category", defaultValue = "") String category) {

        List<Category> allActiveCategory =
                categoryService.findAllActiveCategory();

        List<Product> allActiveProducts =
                productService.findAllActiveProducts(category);

        model.addAttribute("allActiveCategory", allActiveCategory);
        model.addAttribute("allActiveProducts", allActiveProducts);
        model.addAttribute("paramValue", category);

        return "product";
    }

    // PRODUCT DETAILS
    @GetMapping("/product/{id}")
    public String viewProduct(
            @PathVariable long id,
            Model model) {

        Product productById = productService.getProductById(id);

        model.addAttribute("product", productById);

        return "view-product";
    }

    // SAVE USER / REGISTRATION
    @PostMapping("/save-user")
    public String saveUserDetails(
            @ModelAttribute User user,
            @RequestParam("file") MultipartFile file,
            HttpSession session) throws IOException {

        String profileImage = file.isEmpty()
                ? "default.jpg"
                : file.getOriginalFilename();

        user.setProfileImage(profileImage);

        User saveUser = userService.saveUser(user);

        if (!ObjectUtils.isEmpty(saveUser)) {

            if (!file.isEmpty()) {

                File saveFile =
                        new ClassPathResource("static/img").getFile();

                Path uploadDirectory = Paths.get(
                        saveFile.getAbsolutePath(),
                        "profile_img"
                );

                Files.createDirectories(uploadDirectory);

                Path path = uploadDirectory.resolve(profileImage);

                Files.copy(
                        file.getInputStream(),
                        path,
                        StandardCopyOption.REPLACE_EXISTING
                );
            }

            session.setAttribute(
                    "successMsg",
                    "User Registered Successfully"
            );

        } else {

            session.setAttribute(
                    "errorMsg",
                    "Something wrong on server!"
            );
        }

        return "redirect:/register";
    }

    // FORGOT PASSWORD PAGE
    @GetMapping("/forgot-password")
    public String forgotPassword() {
        return "forget-password";
    }

    // FORGOT PASSWORD PROCESSING
    @PostMapping("/forgot-password")
    public String forgetPasswordProcessing(
            @RequestParam String email,
            HttpSession session,
            HttpServletRequest request) {

        User user = userService.getUserByEmail(email);

        if (!ObjectUtils.isEmpty(user)) {

            String resetToken = UUID.randomUUID().toString();

            userService.updateUserResetTokenForSendingEmail(
                    email,
                    resetToken
            );

            String url = CommonUtils.generateUrl(request)
                    + "/reset-password?token=" + resetToken;

            // Display reset URL in console for testing
            System.out.println("Password Reset URL: " + url);

            session.setAttribute(
                    "successMsg",
                    "Password reset link generated successfully. Check console."
            );

            // Optional: store link for local testing
            session.setAttribute("resetLink", url);

        } else {

            session.setAttribute("errorMsg", "Invalid Email");
        }

        return "redirect:/forgot-password";
    }
    // RESET PASSWORD PAGE
    @GetMapping("/reset-password")
    public String resetPassword(
            @RequestParam String token,
            Model model) {

        User userByToken =
                userService.getUserByresetTokens(token);

        if (ObjectUtils.isEmpty(userByToken)) {

            model.addAttribute(
                    "msg",
                    "Your Link is invalid or expired!"
            );

            return "message";
        }

        model.addAttribute("token", token);

        return "reset-password";
    }

    // RESET PASSWORD PROCESSING
    @PostMapping("/reset-password")
    public String resetPasswordOperation(
            @RequestParam String token,
            @RequestParam String password,
            @RequestParam String confirmPassword,
            HttpSession session,
            Model model) {

        User userByToken =
                userService.getUserByresetTokens(token);

        if (ObjectUtils.isEmpty(userByToken)) {

            model.addAttribute(
                    "msg",
                    "Your Link is invalid or expired!"
            );

            return "message";
        }

        // Validate password confirmation
        if (!password.equals(confirmPassword)) {

            model.addAttribute("msg", "Password Mismatch.");
            model.addAttribute("token", token);

            return "reset-password";
        }

        // Encrypt new password
        userByToken.setPassword(passwordEncoder.encode(password));

        // Invalidate reset token after successful password update
        userByToken.setResetTokens(null);

        userService.updateUserWhileResetingPassword(userByToken);

        session.setAttribute(
                "successMsg",
                "Password Changed Successfully"
        );

        model.addAttribute(
                "msg",
                "Password Changed Successfully"
        );

        return "message";
    }
}
