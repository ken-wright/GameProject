/**
 * This file is a part of:
 * CPSC101 January 2024
 * Team Hola Score-4 project
 *
 * Creates an Interface to be used by the human player and AI player.
 *
 * @author Ken Wright
 */
package Interfaces;

import Project.Spike;
import Project.Game;
public interface Player {


    abstract public void playerMove(Spike s, Game game);

    abstract public void removeBead(Spike s);






}