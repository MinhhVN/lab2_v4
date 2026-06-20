package validator;
/**
 *
 * @author Minh
 */
import java.util.List;
import models.Club;

public class ClubsValid {
    
     public void checkDuplicateID(String id, List<Club> list) throws Exception {
        for (Club c : list) {
            if (c.getClubID().equalsIgnoreCase(id)) {
                throw new Exception("This club ID already exists!");
            }
        }
    }
}