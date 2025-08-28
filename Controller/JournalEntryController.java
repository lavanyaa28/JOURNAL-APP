package com.firstProject.myFirstProject.Controller;
import com.firstProject.myFirstProject.Entity.JournalEntry;
import com.firstProject.myFirstProject.Entity.User;
import com.firstProject.myFirstProject.Service.JournalEntryService;
import com.firstProject.myFirstProject.Service.UserService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/journal")
public class JournalEntryController {

    @Autowired
    private JournalEntryService journalEntryService;

    @Autowired
    private UserService userService;

    @GetMapping()
    public ResponseEntity<List<JournalEntry>> getAllJournalEntriesOfUser(){
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username= auth.getName();
        User user1=userService.findByUserName(username);
        List<JournalEntry> all=user1.getJournalEntries();
        if(all!=null && !all.isEmpty())
        {
            return new ResponseEntity<>(all,HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NO_CONTENT) ;
    }

    @PostMapping()
    public ResponseEntity<JournalEntry> createEntry(@RequestBody JournalEntry myEntry)
    {
        try {
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            String username= auth.getName();
            journalEntryService.SaveEntry(myEntry,username);
            return new ResponseEntity<>(myEntry,HttpStatus.CREATED);
        }
        catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/{myId}")
    public ResponseEntity<JournalEntry> getById(@PathVariable ObjectId myId) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();
        User user = userService.findByUserName(username);
        List<JournalEntry> journalEntryList = user.getJournalEntries().stream().filter(x -> x.getId().equals(myId)).collect(Collectors.toList());
        if (!journalEntryList.isEmpty())
        {
            Optional<JournalEntry> journalEntry = journalEntryService.getById(myId);
            if(journalEntry.isPresent())
            {
                return new ResponseEntity<>(journalEntry.get(), HttpStatus.OK);
            }
        }

        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/delete/{myId}")
    public ResponseEntity<JournalEntry> DeleteEntryById(@PathVariable ObjectId myId)
    {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username= auth.getName();
        Optional<JournalEntry> journalEntry = journalEntryService.getById(myId);
        if(journalEntry.isPresent())
        {
            boolean removed=journalEntryService.deleteById(myId,username);
            if(removed) {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }
        }
        return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    }

    @PutMapping("/update/{myId}")
    public ResponseEntity<JournalEntry> updateById(@PathVariable ObjectId myId, @RequestBody JournalEntry myEntry)
    {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username= auth.getName();
        User user = userService.findByUserName(username);
        List<JournalEntry> journalEntryList = user.getJournalEntries().stream().filter(x -> x.getId().equals(myId)).collect(Collectors.toList());
        if (!journalEntryList.isEmpty())
        {
            Optional<JournalEntry> journalEntry = journalEntryService.getById(myId);
            if(journalEntry.isPresent())
            {
                JournalEntry je=journalEntry.get();
                je.setContent(myEntry.getContent()!=null && !myEntry.getContent().equals("") ? myEntry.getContent() : je.getContent());
                je.setTitle(myEntry.getTitle()!=null && !myEntry.getTitle().equals("") ? myEntry.getTitle() : je.getTitle());
                journalEntryService.SaveEntry(je);
//                return new ResponseEntity<>(je,HttpStatus.OK);
                return new ResponseEntity<>(journalEntry.get(), HttpStatus.OK);
            }
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}
