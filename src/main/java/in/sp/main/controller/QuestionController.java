package in.sp.main.controller;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.sp.main.entities.Question;
import in.sp.main.service.QuestionService;
@CrossOrigin(origins = "http://127.0.0.1:5500")

@RestController
@RequestMapping("/quiz")
public class QuestionController 

{
	private QuestionService service = null;
	
	public QuestionController(QuestionService service)
	{
		this.service=service;
	}
	
	@PostMapping("/add")
	public Question addQuestion(@RequestBody Question question)
	{
		return service.addQuestion(question);
	}
	@GetMapping("/all")
	public List<Question> getAllQuestions() {
	    return service.getAllQuestions();
	}

	@GetMapping("/random/{num}")
	public List<Question> getRandomQuestions(@PathVariable int num) {
	    return service.getRandomQuestions(num);
	}

	@PostMapping("/submit")
	public String submitQuiz(@RequestBody Map<Long, String>answers)
	{
		int score=service.evaluateQuiz(answers);
		return "Your Score : "+score;
	}

}
