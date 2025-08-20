package in.sp.main.service;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.stereotype.Service;

import in.sp.main.entities.Question;
import in.sp.main.repository.QuestionRepository;

@Service
public class QuestionService 
{
   private final QuestionRepository repository;
   
   public QuestionService(QuestionRepository repository)
   {
       this.repository = repository;
   }
   
   public Question addQuestion(Question question)
   {
       return repository.save(question);
   }
   
   public List<Question> getAllQuestions()
   {
       return repository.findAll();
   }
   
   public List<Question> getRandomQuestions(int num)
   {
       List<Question> all = repository.findAll();
       Collections.shuffle(all);  // ✅ now correct
       return all.subList(0, Math.min(num, all.size()));
   }
   
   public int evaluateQuiz(Map<Long, String> answers) {
       int score = 0;
       for (Map.Entry<Long, String> entry : answers.entrySet()) {
           Optional<Question> q = repository.findById(entry.getKey());
           if (q.isPresent() && q.get().getCorrectAnswer().equals(entry.getValue())) {
               score++;
           }
       }
       return score;
   }
}
