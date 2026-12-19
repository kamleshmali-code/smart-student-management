package com.e_commerce.store.controller;

import java.security.Principal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.e_commerce.store.entity.Cart;
import com.e_commerce.store.entity.Category;
import com.e_commerce.store.entity.User;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/user")
public class UserController {
	
	@Autowired
	com.e_commerce.store.service.CategoryService categoryService;
	
	@Autowired
	com.e_commerce.store.service.UserService userService;
	
	@Autowired
	com.e_commerce.store.service.CartService cartService;
	
	//to track which user is login right Now
	//by default call this method when any request come to this controller because of @ModelAttribut
	@ModelAttribute 
	public void getUserDetails(Principal principal, Model model) {
		if(principal != null) {
			String currenLoggedInUserEmail = principal.getName();
			User currentUserDetails = userService.getUserByEmail(currenLoggedInUserEmail);
			//System.out.println("Current Logged In User is :: USER Controller :: "+currentUserDetails.toString());
			model.addAttribute("currentLoggedInUserDetails",currentUserDetails);
			
			//for showing user cart count
			Long countCartForUser = cartService.getCounterCart(currentUserDetails.getId());
			//System.out.println("User Cart Count :"+countCartForUser);
			model.addAttribute("countCartForUser", countCartForUser);
		}
		
		List<Category> allActiveCategory = categoryService.findAllActiveCategory();
		model.addAttribute("allActiveCategory",allActiveCategory);
		
	}
	
	
	@GetMapping("/")
	public String home(){
		return "user/user-home";
	}
	
	
//	//ADD TO CART Module
//	@GetMapping("/add-to-cart")
//	String addToCart(@RequestParam Long productId, @RequestParam Long userId, HttpSession session) {
//		System.out.println("INSIDE ITS");
//		Cart saveCart = cartService.saveCart(productId, userId);
//		
//		//System.out.println("save Cart is :"+saveCart);
//		if(ObjectUtils.isEmpty(saveCart)) {
//			System.out.println("INSIDE Error");
//			session.setAttribute("errorMsg", "Failed Product add to Cart");
//		}else {
//			session.setAttribute("successMsg", "Successfully, Product added to Cart");
//		}
//		System.out.println("pid"+productId+" uid:"+userId);
//		return "redirect:/product/" + productId;
//	}
//	
	
	@GetMapping("/add-to-cart")
	public String addToCart(
	        @RequestParam Long productId,
	        Principal principal,
	        HttpSession session) {

	    User user = getLoggedUserDetails(principal);

	    Cart saveCart = cartService.saveCart(productId, user.getId());

	    if (ObjectUtils.isEmpty(saveCart)) {
	        session.setAttribute("errorMsg",
	                "Failed to add product to cart.");
	    } else {
	        session.setAttribute("successMsg",
	                "Product added to cart successfully.");
	    }

	    return "redirect:/product/" + productId;
	}
	@GetMapping("/cart")
	String loadCartPage(Principal principal, Model model) {
		//when load cart, it is showing logged in user cart details:
		
		
		User user = getLoggedUserDetails(principal);
		List<Cart> carts = cartService.getCartsByUser(user.getId());
		model.addAttribute("carts", carts);
		if(carts.size() > 0) {
			Double totalOrderPrice = carts.get(carts.size()-1).getTotalOrderPrice();
			model.addAttribute("totalOrderPrice", totalOrderPrice);
		}
		
		
		return "/user/cart";
	}

	@GetMapping("/cart-quantity-update")
	public String updateCartQuantity(
	        @RequestParam("symbol") String symbol,
	        @RequestParam("cartId") Long cartId,
	        HttpSession session) {

	    Boolean result = cartService.updateCartQuantity(symbol, cartId);

	    if (Boolean.TRUE.equals(result)) {
	        session.setAttribute("successMsg",
	                "Cart quantity updated successfully.");
	    } else {
	        session.setAttribute("errorMsg",
	                "Unable to update cart quantity.");
	    }

	    return "redirect:/user/cart";
	}
	private User getLoggedUserDetails(Principal principal) {
		String email = principal.getName();
		User user = userService.getUserByEmail(email);
		return user;
	}
	
	
	@GetMapping("/orders")
	public String orderPage(Principal principal, Model model) {
		//when load cart, it is showing logged in user cart details:
		
		
				User user = getLoggedUserDetails(principal);
				List<Cart> carts = cartService.getCartsByUser(user.getId());
				model.addAttribute("carts", carts);
				if(carts.size() > 0) {
					Double orderPrice = carts.get(carts.size()-1).getTotalOrderPrice();
					Double totalOrderPrice = carts.get(carts.size()-1).getTotalOrderPrice()+ 250+ 100;
					model.addAttribute("orderPrice", orderPrice);
					model.addAttribute("totalOrderPrice", totalOrderPrice);
				}
		return "/user/order";
	}



	
}
