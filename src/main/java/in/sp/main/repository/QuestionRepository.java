package in.sp.main.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import in.sp.main.entities.Question;

public interface QuestionRepository extends JpaRepository<Question, Long>
{

}
