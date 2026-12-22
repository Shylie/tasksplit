import lombok.*;

@Entity
@getters
@Setters
@NoArgsConstructor
@AllArgsConstructor

public class Task {
    @Id
    @GeneratedValue(Strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(ColumnDefinition = "text")
    private String details;
}
