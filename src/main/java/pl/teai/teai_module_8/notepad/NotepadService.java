package pl.teai.teai_module_8.notepad;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NotepadService {

    public final NotepadRepository notepadRepository;

    public NotepadService(NotepadRepository notepadRepository) {
        this.notepadRepository = notepadRepository;
    }

    public List<Notepad> getAllNotes() {
        return notepadRepository.findAll();
    }

    public void saveNote(Notepad notepad) {
        notepadRepository.save(notepad);
    }

    public void deleteNoteById(Long id) {
        notepadRepository.deleteById(id);
    }

}
