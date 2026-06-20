/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package tools;
/**
 *
 * @author Minh
 */
public interface Acceptable {
    String NOT_EMPTY = "^(?!\\s*$).+";
    String CLUB_ID = "^CL-\\d{4}$";
    String PLAYER_ID = "^P\\d{4}$";
    String POSITION = "^(?i)(Goalkeeper|Defender|Midfielder|Forward|Winger)$";
}