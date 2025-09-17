package pl.teai.teai_module_8.notepad;

import org.springframework.data.jpa.repository.JpaRepository;

public interface NotepadRepository extends JpaRepository<Notepad, Long> {
}
