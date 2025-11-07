/**
 *
 *
 * @author Ken Wright (entire class)
 */
package Project;

import Interfaces.BeadColour;
import java.util.ArrayList;

    public class Spike {

        private ArrayList<BeadColour> beadColour;

        public Spike() {
            this.beadColour = new ArrayList<BeadColour>();

        }

        /**
         * returns the height.
         */

        public int height() {
            return beadColour.size();
        }

        /**
         * Sorts through the beadColour array and adds to the totalBlack counter if the Colour on the indices
         * is black, returns the total number of black beads.
         */
        public int numberOfBlack() {
            int totalBlack = 0;
            for (BeadColour var : beadColour) {
                if (var == BeadColour.B) {
                    totalBlack++;
                }
            }
            return totalBlack;
        }

        /**
         * Sorts through the beadColour array and adds to the totalWhite counter if the Colour on the indices
         * is white, returns the total number of white beads.
         */
        public int numberOfWhite() {
            int totalWhite = 0;
            for (BeadColour var : beadColour) {
                if (var == BeadColour.W) {
                    totalWhite++;
                }
            }
            return totalWhite;
        }

        /**
         * loops throughout beadColour array, checking if any object inside points to null, and will only return true
         * if all spots are null.
         * @return
         */
        public boolean isEmpty() {
            for (BeadColour var : beadColour) {
                if (var != null) {
                    return false;
                }
            }
            return true;
        }

        /**
         * Checks if the arraylist has a size of 4, return true or false accordingly.
         * @return
         */
        public boolean isFull() {
            return beadColour.size() == 4;
        }

        /**
         * returns the Colour of the given index on the spike.
         * @param i
         * @return
         */
        public BeadColour beadColourAt(int i) {
            if (i >= 0 && i < beadColour.size()) {
                return beadColour.get(i);
            } else {
                return null;
            }
        }

        /**
         * Loops through beadColour array and clears each index of the spike, as well has putting the height
         * back to 0.
         */
        public void clear(){
            beadColour.clear();
         }
        /**
         * Assigns temp variable to passed Bead value, checks if height range will allow for bead addition
         * and if the temp variable has been given a value to be added to the array, incrementing height.
         * @param b
         */

        public void addBead(BeadColour b) {
            int beadCapacity = 4;
            BeadColour beadToAdd = null;
            if (b == BeadColour.B) {
                beadToAdd = BeadColour.B;
            } else if (b == BeadColour.W) {
                beadToAdd = BeadColour.W;
            }
            if (beadToAdd != null && beadColour.size() < beadCapacity) {
                beadColour.add(beadToAdd);
            }
        }
        /**
         * Overrides the toString method and goes through the spike, assigning string values to the elements
         * of the BeadColour array to put in a viewable format.
         * @return
         */
        @Override
        public String toString() {
            String visSpike = "Spike = [";
            for (int i = 0; i < beadColour.size(); i++) {
                if (beadColour.get(i) == BeadColour.B){
                    visSpike += "B";
                }
                else if (beadColour.get(i) == BeadColour.W){
                    visSpike += "W";
                }
            }
            return visSpike + ']';
        }

        /**
         * Sorts through both beadColour arrays and checks if each element is the same as the corresponding
         * element, if it finds one false, returns false.
         * @param another
         * @return
         */
        public boolean equals(Spike another) {
            if (!(another instanceof Spike)) {
                return false;
            }
            if (this.height() != another.height()){
                return false;}
            Spike another1 = (Spike) another;
            for (int i = 0; i < beadColour.size(); i++) {
                if (this.beadColour.get(i) != another1.beadColour.get(i)) {
                   return false;
                }
            }
            return true;
            }

        /**
         * Special function to remove the highest bead on the spike specified.
         */
        public void removeBead() {
            if (!beadColour.isEmpty()) {
                beadColour.remove(beadColour.size() - 1);
            }
        }

        }