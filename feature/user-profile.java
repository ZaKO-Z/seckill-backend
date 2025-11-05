@GetMapping("/profile")
public User getUserProfile(@RequestParam String username) {
    return userService.getUserByUsername(username);
}