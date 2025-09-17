package pl.teai.teai_module_8.notepad;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class NotepadController {
    private NotepadService notepadService;

    public NotepadController(NotepadService notepadService) {
        this.notepadService = notepadService;
    }

    @PostMapping("/notepadData/add")
    public String addNote(@RequestParam("newNoteName") String newNoteName,
                          @RequestParam("newNoteValue") String newNoteValue) {
        Notepad newNote = new Notepad();
        newNote.setName(newNoteName);
        newNote.setValue(newNoteValue);
        notepadService.saveNote(newNote);

        return "redirect:/notepadData";
    }

    @PostMapping("/notepadData/save")
    public String save(@RequestParam("noteId") String noteId, @RequestParam("noteName") String noteName,
                       @RequestParam("noteValue") String noteValue) {
        Notepad newNote = new Notepad();
        newNote.setId(Long.valueOf(noteId));
        newNote.setName(noteName);
        newNote.setValue(noteValue);
        notepadService.saveNote(newNote);

        return "redirect:/notepadData";
    }

    @GetMapping("/notepadData/delete/{id}")
    public String save(@PathVariable Long id) {
        notepadService.deleteNoteById(id);

        return "redirect:/notepadData";
    }

    @GetMapping("/notepadData")
    public String getNotepad(Model model) {

        List<Notepad> notepadList = notepadService.notepadRepository.findAll();

        model.addAttribute("notepadList", notepadList);
        return "notepadData";
    }
}
