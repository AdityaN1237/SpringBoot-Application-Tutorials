package demo.crudOperation.tutorial;

import java.util.List;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "http://localhost:8081")
@RestController
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
@RequestMapping("/api/tutorials")
public class TutorialController {

    TutorialService tutorialService;

    // Single create
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TutorialDto createTutorial(@RequestBody TutorialDto dto) {
        return tutorialService.createTutorial(dto);
    }

    // Bulk create
    @PostMapping("/bulk")
    @ResponseStatus(HttpStatus.CREATED)
    public List<TutorialDto> createBulkTutorials(@RequestBody List<TutorialDto> dtos) {
        return tutorialService.createBulkTutorials(dtos);
    }

    // Get all / find
    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<TutorialDto> getAllTutorials(@RequestParam(required = false) String title) {
        return tutorialService.getAllTutorials(title);
    }

    // Get by ID
    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public TutorialDto getTutorialById(@PathVariable String id) {
        return tutorialService.getTutorialById(id);
    }

    // Update (PUT)
    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public TutorialDto updateTutorial(@PathVariable String id, @RequestBody TutorialDto dto) {
        return tutorialService.updateTutorial(id, dto);
    }

    // Patch update
    @PatchMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public TutorialDto patchUpdateTutorial(@PathVariable String id, @RequestBody TutorialDto dto) {
        return tutorialService.patchUpdateTutorial(id, dto);
    }

    // Delete single
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteTutorial(@PathVariable String id) {
        tutorialService.deleteTutorial(id);
    }

    // Bulk delete
    @DeleteMapping("/bulk")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteBulkTutorials(@RequestBody List<String> ids) {
        tutorialService.deleteBulkTutorials(ids);
    }

}
