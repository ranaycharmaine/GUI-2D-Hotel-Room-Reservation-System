package JOptionPane;
import javax.swing.JOptionPane;
public class JOptionPane_Ranay {

	public static void main(String[] args) {
		int[][] hotel = new int[7][5];
        boolean running = true;

        while (running) {
            String menu = "=== HOTEL RESERVATION SYSTEM ===\n"
                        + "1. View Rooms\n"
                        + "2. Check In\n"
                        + "3. Check Out\n"
                        + "4. Exit";
            
            String choiceStr = JOptionPane.showInputDialog(null, menu + "\nEnter choice:");
            
            if (choiceStr == null) {
                running = false;
                break;
            }

            int choice;
            try {
                choice = Integer.parseInt(choiceStr);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Invalid input. Please enter a number 1-4.");
                continue;
            }

            switch (choice) {
                case 1:
                    viewRooms(hotel);
                    break;
                case 2:
                    checkIn(hotel);
                    break;
                case 3:
                    checkOut(hotel);
                    break;
                case 4:
                    running = false;
                    JOptionPane.showMessageDialog(null, "Exiting program...");
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Invalid choice. Please try again.");
            }
        }
    }

    public static void viewRooms(int[][] hotel) {
        StringBuilder sb = new StringBuilder();
        for (int i = hotel.length - 1; i >= 0; i--) {
            sb.append("Floor ").append(i + 1).append(": ");
            for (int j = 0; j < hotel[i].length; j++) {
                sb.append("[").append(hotel[i][j]).append("]");
            }
            sb.append("\n");
        }
        JOptionPane.showMessageDialog(null, sb.toString(), "View Rooms", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void checkIn(int[][] hotel) {
        int[] roomInfo = getRoomInput();
        if (roomInfo == null) return;
        
        int floor = roomInfo[0];
        int room = roomInfo[1];

        if (hotel[floor][room] == 0) {
            int confirm = JOptionPane.showConfirmDialog(null, 
                "Check-in to Floor " + (floor + 1) + ", Room " + (room + 1) + "?", 
                "Confirm Check-In", JOptionPane.YES_NO_OPTION);
            
            if (confirm == JOptionPane.YES_OPTION) {
                hotel[floor][room] = 1;
                JOptionPane.showMessageDialog(null, "Check-in successful!");
            }
        } else {
            JOptionPane.showMessageDialog(null, "Room already occupied.");
        }
    }

    public static void checkOut(int[][] hotel) {
        int[] roomInfo = getRoomInput();
        if (roomInfo == null) return;
        
        int floor = roomInfo[0];
        int room = roomInfo[1];

        if (hotel[floor][room] == 1) {
            int confirm = JOptionPane.showConfirmDialog(null, 
                "Check-out from Floor " + (floor + 1) + ", Room " + (room + 1) + "?", 
                "Confirm Check-Out", JOptionPane.YES_NO_OPTION);
            
            if (confirm == JOptionPane.YES_OPTION) {
                hotel[floor][room] = 0;
                JOptionPane.showMessageDialog(null, "Check-out successful!");
            }
        } else {
            JOptionPane.showMessageDialog(null, "Room already empty.");
        }
    }

    public static int[] getRoomInput() {
        try {
            String floorStr = JOptionPane.showInputDialog(null, "Enter floor (1-7):");
            if (floorStr == null) return null;
            int floor = Integer.parseInt(floorStr) - 1;

            String roomStr = JOptionPane.showInputDialog(null, "Enter room (1-5):");
            if (roomStr == null) return null;
            int room = Integer.parseInt(roomStr) - 1;

            if (floor < 0 || floor > 6 || room < 0 || room > 4) {
                JOptionPane.showMessageDialog(null, "Invalid floor or room number.");
                return null;
            }
            return new int[]{floor, room};
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Invalid input. Please enter numbers only.");
            return null;
        }
    }


	}


