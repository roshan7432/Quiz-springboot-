package in.sp.main.entities;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.util.List;

@Entity
public class Question 
{
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   
   private long id;
   private String questionText;
   
   @ElementCollection
   private List<String> options;
   private String correctAnswer;
   public long getId() {
	return id;
   }
   public void setId(long id) {
	this.id = id;
   }
   public String getQuestionText() {
	return questionText;
   }
   public void setQuestionText(String questionText) {
	this.questionText = questionText;
   }
   public List<String> getOptions() {
	return options;
   }
   public void setOptions(List<String> options) {
	this.options = options;
   }
   public String getCorrectAnswer() {
	return correctAnswer;
   }
   public void setCorrectAnswer(String correctAnswer) {
	this.correctAnswer = correctAnswer;
   }
   public Object getCorrectAnswer1() {
	// TODO Auto-generated method stub
	return null;
   }
   
}
