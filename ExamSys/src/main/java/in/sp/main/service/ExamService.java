package in.sp.main.service;
import in.sp.main.beans.User;
import in.sp.main.beans.Question;
import in.sp.main.dao.UserRepository;
import in.sp.main.dao.QuestionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExamService {
    private final UserRepository userRepository;
    private final QuestionRepository questionRepository;

    @Autowired
    public ExamService(UserRepository userRepository, QuestionRepository questionRepository) {
        this.userRepository = userRepository;
        this.questionRepository = questionRepository;
    }

    public String registerUser(User user) {
        if (userRepository.existsByEmail(user.getEmail())) {
            return "exists";
        }
        userRepository.save(user);
        return "success";
    }
    public boolean isUserRegistered(String email) {
        return userRepository.findByEmail(email) != null;
    }


    public boolean isEmailRegistered(String email) {
        return userRepository.existsByEmail(email);
    }

    public User validateUser(String email, String password) {
        User user = userRepository.findByEmail(email);
        if (user != null && user.getPassword().equals(password)) {
            return user;
        }
        return null;
    }

    public List<Question> getAllQuestions() {
        return questionRepository.findAll();
    }
}

