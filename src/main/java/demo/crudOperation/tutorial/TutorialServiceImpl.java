package demo.crudOperation.tutorial;

import java.util.List;
import java.util.stream.Collectors;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

@Service
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
public class TutorialServiceImpl implements TutorialService {

    TutorialRepository tutorialRepository;

    @Override
    public TutorialDto createTutorial(TutorialDto dto) {
        TutorialModel tutorial = TutorialModel.builder()
                .title(dto.getTitle())
                .description(dto.getDescription())
                .published(dto.isPublished())
                .build();

        tutorial = tutorialRepository.save(tutorial);

        return TutorialDto.builder()
                .id(tutorial.getId())
                .title(tutorial.getTitle())
                .description(tutorial.getDescription())
                .published(tutorial.isPublished())
                .build();
    }

    @Override
    public List<TutorialDto> createBulkTutorials(List<TutorialDto> dtos) {
        List<TutorialModel> models = dtos.stream()
                .map(dto -> TutorialModel.builder()
                        .title(dto.getTitle())
                        .description(dto.getDescription())
                        .published(dto.isPublished())
                        .build())
                .collect(Collectors.toList());

        List<TutorialModel> saved = tutorialRepository.saveAll(models);

        return saved.stream()
                .map(t -> TutorialDto.builder()
                        .id(t.getId())
                        .title(t.getTitle())
                        .description(t.getDescription())
                        .published(t.isPublished())
                        .build())
                .collect(Collectors.toList());
    }


    @Override
    public List<TutorialDto> getAllTutorials(String title) {
        List<TutorialModel> tutorials = (title == null || title.isEmpty())
                ? tutorialRepository.findAll()
                : tutorialRepository.findByTitleContaining(title);

        return tutorials.stream()
                .map(t -> TutorialDto.builder()
                        .id(t.getId())
                        .title(t.getTitle())
                        .description(t.getDescription())
                        .published(t.isPublished())
                        .build())
                .collect(Collectors.toList());
    }

    @Override
    public TutorialDto getTutorialById(String id) {
        TutorialModel t = tutorialRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tutorial not found"));
        return TutorialDto.builder()
                .id(t.getId())
                .title(t.getTitle())
                .description(t.getDescription())
                .published(t.isPublished())
                .build();
    }

    @Override
    public TutorialDto updateTutorial(String id, TutorialDto dto) {
        TutorialModel tutorial = tutorialRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tutorial not found"));
        tutorial.setTitle(dto.getTitle());
        tutorial.setDescription(dto.getDescription());
        tutorial.setPublished(dto.isPublished());
        tutorial = tutorialRepository.save(tutorial);

        return TutorialDto.builder()
                .id(tutorial.getId())
                .title(tutorial.getTitle())
                .description(tutorial.getDescription())
                .published(tutorial.isPublished())
                .build();
    }

    @Override
    public TutorialDto patchUpdateTutorial(String id, TutorialDto dto) {
        TutorialModel tutorial = tutorialRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tutorial not found"));

        if (dto.getTitle() != null) tutorial.setTitle(dto.getTitle());
        if (dto.getDescription() != null) tutorial.setDescription(dto.getDescription());
        tutorial.setPublished(dto.isPublished()); // you may also check if field is null

        tutorial = tutorialRepository.save(tutorial);

        return TutorialDto.builder()
                .id(tutorial.getId())
                .title(tutorial.getTitle())
                .description(tutorial.getDescription())
                .published(tutorial.isPublished())
                .build();
    }

    @Override
    public void deleteTutorial(String id) {
        tutorialRepository.deleteById(id);
    }

    @Override
    public void deleteBulkTutorials(List<String> ids) {
        ids.forEach(tutorialRepository::deleteById);
    }
}
