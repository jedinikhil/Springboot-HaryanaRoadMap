package in.sp.main.controller;

import in.sp.main.beans.Question;
import in.sp.main.beans.User;
import in.sp.main.service.ExamService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.List;

@Controller
public class ExamController {
    @Autowired
    private ExamService examService;

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @GetMapping("/register")
    public String registerForm() {
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(@ModelAttribute User user, Model model) {
        // Check if user is already registered using the isUserRegistered method
        if (examService.isUserRegistered(user.getEmail())) {
            model.addAttribute("error", "Email already registered. Please use a different email.");
            return "register";
        }

        // Register the new user
        String status = examService.registerUser(user);

        // If registration fails for any reason (you may want to handle this case)
        if ("exists".equals(status)) {
            model.addAttribute("error", "Email already registered. Please use a different email.");
            return "register";
        }

        return "redirect:/login";
    }


    
    @GetMapping("/login")
    public String loginForm() {
        return "login";
    }

    @PostMapping("/login")
    public String loginUser(@RequestParam String email, @RequestParam String password, HttpSession session, Model model) {
        User user = examService.validateUser(email, password);
        if (user != null) {
            session.setAttribute("user", user);
            return "redirect:/test";  // Redirect to test instructions
        }
        model.addAttribute("error", "Invalid email or password");
        return "login";
    }


    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }

    @GetMapping("/test")
    public String testInstructions(HttpSession session) {
        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }
        return "testInstructions";  // Show instructions before starting the test
    }

    @GetMapping("/startTest")
    public String startTest(Model model, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }
        model.addAttribute("questions", examService.getAllQuestions());
        return "test";  // Ensure this matches `test.jsp`
    }


    @PostMapping("/submitTest")
    public String submitTest(@RequestParam Map<String, String> answers, HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }

        List<Question> questions = examService.getAllQuestions();
        int correctCount = 0, incorrectCount = 0;

        for (Question question : questions) {
            String selectedAnswer = answers.get("answer_" + question.getId());
            if (selectedAnswer != null && selectedAnswer.equals(question.getCorrectAnswer())) {
                correctCount++;
            } else {
                incorrectCount++;
            }
        }

        model.addAttribute("userName", user.getName());
        model.addAttribute("correctCount", correctCount);
        model.addAttribute("incorrectCount", incorrectCount);

        return "submitTest";
    }
}
