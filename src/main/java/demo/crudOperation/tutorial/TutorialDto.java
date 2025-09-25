package demo.crudOperation.tutorial;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class TutorialDto {
    String id;
    String title;
    String description;
    boolean published;
}
