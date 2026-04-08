 package com.claimsteam.screenshots.garantiePortal.repository;

/*import entity.ScreenshotRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ScreenshotRepository extends JpaRepository<ScreenshotRecord, Long> {

    /**
     * Find all screenshot records for a given SRN.
     */
   // List<ScreenshotRecord> findBySrn(String srn);

    /**
     * Optional: find all records created after a certain time.
     */
   // List<ScreenshotRecord> findByCreatedAtAfter(java.time.LocalDateTime dateTime);
//}
 

 import com.claimsteam.screenshots.garantiePortal.entity.ScreenshotRecord;
 import com.fasterxml.jackson.databind.ObjectMapper;

 import java.io.File;
 import java.io.IOException;
 import java.util.*;

 public class ScreenshotRepository {

     private static final String BASE_PATH = "screenshots_metadata/";

     public void save(ScreenshotRecord record) {
         try {
             File srnFile = new File(BASE_PATH + record.getSrn() + ".json");
             ObjectMapper mapper = new ObjectMapper();

             List<ScreenshotRecord> records = new ArrayList<>();
             if (srnFile.exists()) {
                 records = Arrays.asList(mapper.readValue(srnFile, ScreenshotRecord[].class));
                 records = new ArrayList<>(records); // make mutable
             }
             records.add(record);

             mapper.writeValue(srnFile, records);
         } catch (Exception e) {
             e.printStackTrace();
         }
     }

     public List<ScreenshotRecord> findBySrn(String srn) {
         try {
             File srnFile = new File(BASE_PATH + srn + ".json");
             if (!srnFile.exists()) return Collections.emptyList();

             ObjectMapper mapper = new ObjectMapper();
             return Arrays.asList(mapper.readValue(srnFile, ScreenshotRecord[].class));
         } catch (Exception e) {
             e.printStackTrace();
             return Collections.emptyList();
         }
     }
 }

