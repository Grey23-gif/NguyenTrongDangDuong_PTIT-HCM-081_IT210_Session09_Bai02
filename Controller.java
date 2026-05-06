public class Controller {
    @GetMapping("/home")
    public String homePage(
            @CookieValue(name = "guest_name", defaultValue = "Khách lạ") String guestName,
            Model model
    ) {
        // Không cần dùng if-else để kiểm tra null hay gán "Khách lạ" nữa
        if (guestName.equals("Khách lạ")) {
            model.addAttribute("msg", "Chào khách lạ!");
        } else {
            model.addAttribute("msg", "Chào mừng " + guestName + " trở lại!");
        }

        return "home-page";
    }
}
