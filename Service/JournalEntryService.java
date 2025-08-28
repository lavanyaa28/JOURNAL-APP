package com.firstProject.myFirstProject.Service;
import com.firstProject.myFirstProject.Entity.JournalEntry;
import com.firstProject.myFirstProject.Entity.User;
import com.firstProject.myFirstProject.repository.JournalEntryRepository;
import lombok.extern.slf4j.Slf4j;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class JournalEntryService {
    @Autowired
    private JournalEntryRepository journalEntryRepository;

    @Autowired
    private UserService userService;

    public void SaveEntry(JournalEntry journalEntry,String username){
        try{
            User user1=userService.findByUserName(username);
            journalEntry.setDate(LocalDateTime.now());
            JournalEntry saved = journalEntryRepository.save(journalEntry);
            user1.getJournalEntries().add(saved);
            userService.saveUser(user1);

        } catch (Exception e) {
            log.error("Exception",e);
        }
    }

    public void SaveEntry(JournalEntry journalEntry){
        try{
            JournalEntry saved = journalEntryRepository.save(journalEntry);

        }
        catch (Exception e) {
            log.error("Exception",e);
        }
    }

    public List<JournalEntry> getAll(){
        return journalEntryRepository.findAll();
    }

    public Optional<JournalEntry> getById(ObjectId myId){
        return journalEntryRepository.findById(myId);
    }

    @Transactional
    public boolean deleteById(ObjectId myId,String username)
    {
        boolean removed=false;
        try{
            journalEntryRepository.deleteById(myId);
            User user1=userService.findByUserName(username);
            removed = user1.getJournalEntries().removeIf(x-> x.getId().equals(myId));
            if(removed) {
                userService.saveUser(user1);
                journalEntryRepository.deleteById(myId);
            }
        } catch (Exception e) {
            throw new RuntimeException("An error occurred while deleting the entry",e);
        }
        return removed;
    }

//    public void deleteById(ObjectId myId)
//    {
//        journalEntryRepository.deleteById(myId);
//    }

//    public List<JournalEntry> findByUsername(String username)
//    {
//        return journalEntryRepository.findByUsername(username);
//    }
}
