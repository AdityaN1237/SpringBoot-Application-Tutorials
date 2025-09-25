package demo.crudOperation.tutorial;

import java.util.List;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TutorialRepository extends MongoRepository<TutorialModel, String> {
    List<TutorialModel> findByTitleContaining(String title);
    List<TutorialModel> findByPublished(boolean published);
}
