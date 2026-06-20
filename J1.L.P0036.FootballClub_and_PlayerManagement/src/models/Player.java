/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
 /*
 * package models;
 */
package models;
/**
 *
 * @author Minh
 */
import tools.Acceptable;

public class Player {

    private String playerID;
    private String clubID;
    private String playerName;
    private String position;
    private int shirtNumber;

    public Player() {
    }

    public Player(String playerID, String clubID, String playerName, String position, int shirtNumber) throws Exception {
        setPlayerID(playerID);
        setClubID(clubID);
        setPlayerName(playerName);
        setPosition(position);
        setShirtNumber(shirtNumber);
    }

    public String getPlayerID() {
        return playerID;
    }

    public String getClubID() {
        return clubID;
    }

    public String getPlayerName() {
        return playerName;
    }

    public String getPosition() {
        return position;
    }

    public int getShirtNumber() {
        return shirtNumber;
    }

   public void setPlayerID(String playerID) throws Exception {
        // Thay vì Acceptable.isValid(playerID, Acceptable.PLAYER_ID)
        // Dùng playerID.matches(...)
        if (playerID != null && playerID.matches(Acceptable.PLAYER_ID)) {
            this.playerID = playerID;
        } else {
            throw new Exception("Player ID must be in format Pxxxx");
        }
    }

    public void setClubID(String clubID) throws Exception {
        if (clubID != null && clubID.matches(Acceptable.CLUB_ID)) {
            this.clubID = clubID;
        } else {
            throw new Exception("Club ID must be in format CL-xxxx");
        }
    }

    public void setPlayerName(String playerName) throws Exception {
        if (playerName != null && playerName.matches(Acceptable.NOT_EMPTY)) {
            this.playerName = playerName;
        } else {
            throw new Exception("Player Name cannot be empty");
        }
    }

    public void setPosition(String position) throws Exception {
        if (position != null && position.matches(Acceptable.POSITION)) {
            // Chuẩn hóa format vị trí
            this.position = position.substring(0, 1).toUpperCase() + position.substring(1).toLowerCase();
        } else {
            throw new Exception("Position must be Goalkeeper, Defender, Midfielder, Forward, or Winger");
        }
    }

    public void setShirtNumber(int shirtNumber) throws Exception {
        if (shirtNumber >= 1 && shirtNumber <= 99) {
            this.shirtNumber = shirtNumber;
        } else {
            throw new Exception("Shirt number must be between 1 and 99");
        }
    }

    @Override
    public String toString() {
        return playerID + ", " + clubID + ", " + playerName + ", " + position + ", " + shirtNumber;
    }
}
