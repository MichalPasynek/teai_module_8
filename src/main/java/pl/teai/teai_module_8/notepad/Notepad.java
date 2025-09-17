package pl.teai.teai_module_8.notepad;

import jakarta.persistence.*;

@Entity
@Table(name = "notepad")
public class Notepad {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String value_data;

    public Notepad() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getValue() {
        return value_data;
    }

    public void setValue(String value) {
        this.value_data = value;
    }
}
