package demo.crudOperation.tutorial;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import lombok.*;

@Document(collection = "tutorials")
@Data                     // generates getters, setters, toString, equals, hashCode
@NoArgsConstructor        // no-args constructor
@AllArgsConstructor       // all-args constructor
@Builder                  // builder pattern support

public class TutorialModel {
    @Id
    private String id;
    private String title;
    private String description;
    private boolean published;
}
