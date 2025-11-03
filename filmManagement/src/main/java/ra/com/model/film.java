package ra.com.model;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class film {
    private Long filmId;
    private String title;
    private String director;
    private String genre;
    private String description;
    private int duration;
    private String language;
}