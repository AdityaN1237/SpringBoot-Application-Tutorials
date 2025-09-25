package demo.crudOperation.tutorial;

import java.util.List;

public interface TutorialService {
    TutorialDto createTutorial(TutorialDto tutorialInDto);

    List<TutorialDto> createBulkTutorials(List<TutorialDto> tutorials);

    List<TutorialDto> getAllTutorials(String title);

    TutorialDto getTutorialById(String id);

    TutorialDto updateTutorial(String id, TutorialDto tutorialInDto);

    TutorialDto patchUpdateTutorial(String id, TutorialDto tutorialInDto);

    void deleteTutorial(String id);

    void deleteBulkTutorials(List<String> ids);
}
