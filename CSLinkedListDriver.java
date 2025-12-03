// CSLinkedListDriver.java
// Starter file for the Linked List portion of the Data Structures assignment.
// DO NOT change the class name or the signature of main().
// Implement ONLY the method for your assigned task (e.g., runLL3_CourseWaitlist).

import org.w3c.dom.ls.LSOutput;

import java.util.Comparator;

import static jdk.javadoc.internal.doclets.formats.html.markup.HtmlStyle.index;


public static void main(String[] args) {
        // TODO: Uncomment EXACTLY ONE of the following lines,
        // then implement that method below.
        //runLL1_Playlist();
        //runLL2_TodoList();
        //runLL3_CourseWaitlist();
        //runLL4_TextEditorLines();
        //runLL5_RecentlyContacted();
        //runLL6_ShoppingListAddAfter();
        //runLL7_BusRouteStops();
        //runLL8_EventScheduleSorted();
        //runLL9_BugTrackerRemoveById();
        //runLL10_PlaylistShuffleCopy();
    }

// Move the first occurrence of item to the front of the list.
private static <E> void moveToFront(CSLinkedList<E> list, E item) {
    int idx = list.indexOf(item);
    if (idx > 0) {                     // if -1 (not found) or already first, do nothing
        E value = list.remove(idx);    // remove at current index
        list.addFirst(value);            // insert at the front
    }
}

// Insert newItem immediately AFTER the first target in the list.
private static <E> void addAfter(CSLinkedList<E> list, E target, E newItem) {
    int idx = list.indexOf(target);
    if (idx != -1) {
        list.add(idx + 1, newItem);
    }
}

// Insert item into list so that it stays sorted according to cmp.
private static <E> void addInOrder(CSLinkedList<E> list, E item,
                                   java.util.Comparator<E> cmp) {
    int i = 0;
    while (i < list.size() && cmp.compare(list.get(i), item) <= 0) {
        i++;
    }
    list.add(i, item);
}

// Remove the first occurrence of item from list, if present.
private static <E> boolean removeFirstOccurrence(CSLinkedList<E> list, E item) {
    int idx = list.indexOf(item);
    if (idx == -1) return false;
    list.remove(idx);
    return true;
}

// Make a shallow copy of a CSLinkedList
private static <E> CSLinkedList<E> copyList(CSLinkedList<E> src) {
    CSLinkedList<E> copy = new CSLinkedList<>();
    for (E item : src) {      // uses your iterator
        copy.add(item);
    }
    return copy;
}


//==================================================================================================================
    // LL1 – Music Playlist Manager
    private static void runLL1_Playlist() {
        CSLinkedList<String> playlist = new CSLinkedList<>();

        playlist.addLast("Let it Snow");
        System.out.println(playlist);
        playlist.addLast("Jingle Bells");
        System.out.println(playlist);
        playlist.addLast("All I Want For Christmas");
        System.out.println(playlist);
        playlist.addLast("Deck the Halls");
        System.out.println(playlist);
        playlist.addLast("Silent Night");
        System.out.println(playlist);
        playlist.addLast("Rudolf the Red Nosed Reindeer");
        System.out.println(playlist);
        int half = playlist.size() / 2; // this would half the size of our playlist
        playlist.remove(half);
        System.out.println("Playlist after removal:" + playlist);
    }

//==================================================================================================================
     //LL2 – To-Do List with Priorities
    private static void runLL2_TodoList() {
        CSLinkedList<String> todoList = new CSLinkedList<>();

        todoList.add("Breakfast"); // adding PRIORITY a task list
        System.out.println(todoList);
        todoList.addFirst("Coffee"); // adding a task
        System.out.println(todoList);
        todoList.addLast("Lunch"); // adding a task
        System.out.println(todoList);
        todoList.addFirst("Pay Bills"); // adding PRIORITY a task
        System.out.println(todoList);
        todoList.addLast("Grocery Shopping"); // adding a task
        System.out.println(todoList);

        System.out.println("After finishing priority tasks:");
        todoList.removeFirst();
        todoList.removeFirst();
        System.out.println(todoList);
    }

//==================================================================================================================
    private static final int COURSE_CAPACITY = 10;
    private static final String[] enrolled = new String[COURSE_CAPACITY];
    private static int enrolledCount = 0;
    // LL3 – Course Waitlist (No Duplicates)
    private static void runLL3_CourseWaitlist() {
                CSLinkedList<String> waitlist = new CSLinkedList<>();

                // Fill the class first up to capacity
                addStudent("A", waitlist);
                addStudent("B", waitlist);
                addStudent("C", waitlist);
                addStudent("D", waitlist);
                addStudent("E", waitlist);
                addStudent("F", waitlist);
                addStudent("G", waitlist);
                addStudent("H", waitlist);
                addStudent("I", waitlist);
                addStudent("J", waitlist); // this is 10th student enrolled, maxes out the capacity.
                addStudent("K", waitlist); // starting here would be the waitlist students.
                addStudent("L", waitlist);
                addStudent("M", waitlist);

                // Print initial enrolled students
                System.out.println("==Enrolled Students==");
                for (int i = 0; i < enrolledCount; i++) {
                    System.out.println(enrolled[i]);
                }

                // Print waitlist, if any
                System.out.println("--Waitlist--");
                for (String name : waitlist) {
                    System.out.println(name);
                }

                // Remove a student from enrolled
                if (enrolledCount < COURSE_CAPACITY) {
                    System.out.println("\nThere is room available");
                } else {
                    removeStudent(3, waitlist);   // remove 4th student (index 3)
                    removeStudent(4, waitlist);   // remove 5th student (index 4)
                    System.out.println("\nStudent(s) dropped the class...");
                }

                // Print updated enrolled
                System.out.println("\n==Enrolled Students After Roster Update==");
                for (int i = 0; i < enrolledCount; i++) {
                    System.out.println(enrolled[i]);
                }

                // Print updated waitlist
                System.out.println("\nWaitlist After Update");
                for (String name : waitlist) {
                    System.out.println(name);
                }
            }

            // ADD STUDENT (enroll or waitlist)
            private static void addStudent(String name, CSLinkedList<String> waitlist) {

                // If there's room in the course → enroll them
                if (enrolledCount < COURSE_CAPACITY) {
                    enrolled[enrolledCount++] = name;
                    return;
                }

                // Course is full → add to waitlist if not already there
                if (!waitlist.contains(name)) {
                    waitlist.add(name);
                }
            }

            // REMOVE STUDENT FROM ENROLLED
            private static void removeStudent(int index, CSLinkedList<String> waitlist) {

                // Validate index
                if (index < 0 || index >= enrolledCount) {
                    System.out.println("Invalid index");
                    return;
                }

                // Shift enrolled array left
                for (int i = index; i < enrolledCount - 1; i++) {
                    enrolled[i] = enrolled[i + 1];
                }

                // Remove last slot
                enrolled[--enrolledCount] = null;

                // Someone is waiting? then put them in
                if (!waitlist.isEmpty()) {
                    String next = waitlist.removeFirst();   // get FIRST waitlisted student
                    enrolled[enrolledCount++] = next;   // add to class
                }
            }

//==================================================================================================================
    // LL4 – Text Editor Line Manager
    private static void runLL4_TextEditorLines() {
        CSLinkedList<String> editor = new CSLinkedList<>();
        editor.add("My Name: Nik");
        editor.add("My Age: ???");
        editor.add("My Major: Computer Science");
        System.out.println("\n Initial Text Lines");
        for (String line : editor) {
            System.out.println(line);
        }

        editor.add(1,"My Last Name: Bagramyan");
        System.out.println("\n After Inserting a Line");
        for (String line : editor) {
            System.out.println(line);
        }

        // Delete a line
        String removed = editor.remove(2); // removes "My Age"
        System.out.println("\n Final Document");
        for (String line : editor) {
            System.out.println(line);
        }
    }

//==================================================================================================================
    // LL5 – Recently Contacted Friends (Move to Front)
    private static void runLL5_RecentlyContacted() {
        // LL5 – Recently Contacted Friends (Move to Front)
            System.out.println("===== Recently Contacted Friends =====");

            CSLinkedList<String> contacts = new CSLinkedList<>();
            contacts.add("Jack");
            contacts.add("Queen");
            contacts.add("King");
            contacts.add("Ace");

            System.out.println("Call log:");
            for (int i = 0; i < contacts.size(); i++) {
                System.out.println(contacts.get(i));
            }

            // You contact Carlos → move Carlos to the front.
            moveToFront(contacts, "King");
            System.out.println("\nAfter contacting King:");
            for (int i = 0; i < contacts.size(); i++) {
                System.out.println(contacts.get(i));
            }

            // Then you contact Diana → move Diana to the front.
            moveToFront(contacts, "Ace");
            System.out.println("\nAfter contacting Ace:");
            for (int i = 0; i < contacts.size(); i++) {
                System.out.println(contacts.get(i));
            }
        }
        // You may add a helper method addAfter(E target, E newItem) to CSLinkedList if needed.

//==================================================================================================================
    // LL6 – Shopping List: Insert After Item
    private static void runLL6_ShoppingListAddAfter() {
        // LL6 – Shopping List: Insert After Item

            CSLinkedList<String> shopping = new CSLinkedList<>();
            shopping.add("Milk");
            shopping.add("Bread");
            shopping.add("Eggs");

            System.out.println("\nOriginal list: " + shopping);

            // We remember that Butter should be right after Bread.
            addAfter(shopping, "Bread", "Butter");
            System.out.println("\nAfter inserting Butter after Bread: " + shopping);

            addAfter(shopping, "Milk", "Chicken");
            System.out.println("\nAfter inserting Chicken after Milk: " + shopping);
        }

//==================================================================================================================

        // LL7 – Bus Route Stops
        private static void runLL7_BusRouteStops() {
            System.out.println("===== Bus 123 Route Stops =====");

            CSLinkedList<String> route = new CSLinkedList<>();
            route.add("Starts: Santa Clarita");
            route.add("Stop: Northridge");
            route.add("Stop: North Hollywood");
            route.add("Stop: Glendale");
            route.add("Destination: Downtown LA");

            System.out.println("Original route: ");
            for (int i = 0; i < route.size(); i++) {
                System.out.println(route.get(i));
            }

            // County adds a new stop "Burbank" between "North Hollywood" and "Glendale".
            addAfter(route, "Stop: North Hollywood", "Stop: Burbank");
            System.out.println("\nAfter adding Burbank:");
            System.out.println("New route: ");
            for (int i = 0; i < route.size(); i++) {
                System.out.println(route.get(i));
            }

            // County removes the old "North Hollywood" stop from the route.
            int idx = route.indexOf("Stop: North Hollywood");
            if (idx != -1) {
                route.remove(idx);
            }
            // Prints out the new route for our bus
            System.out.println("\nAfter removing North Hollywood:");
            for (int i = 0; i < route.size(); i++) {
                System.out.println(route.get(i));
            }
        }

//==================================================================================================================
    // LL8 – Event Schedule (Insert by Time)
    private static void runLL8_EventScheduleSorted() {
        // LL8 – Event Schedule (Insert by Time)
            System.out.println("===== Event Schedule (Sorted Insert) =====");

            CSLinkedList<Integer> schedule = new CSLinkedList<>();
            Comparator<Integer> byTime = Integer::compareTo;

            // Add some events (times in HHMM)
            addInOrder(schedule,  900, byTime);   //  9:00 gets added first
            addInOrder(schedule, 1400, byTime);   // 14:00 gets added second because bigger than 9:00
            addInOrder(schedule, 1100, byTime);   // 11:00 → should go between 9:00 and 14:00
            addInOrder(schedule,  730, byTime);   //  7:30 → should go to the very front

            System.out.println("Times in order (HHMM):");
            for (int i = 0; i < schedule.size(); i++) {
                System.out.println(schedule.get(i));
            }
        }
        // You may add a helper method addInOrder(E item, Comparator<E> cmp) to CSLinkedList if needed.

//==================================================================================================================
    // LL9 – Bug Tracker List (Remove by ID)
    private static void runLL9_BugTrackerRemoveById() {
        // LL9 – Bug Tracker List (Remove by ID)
            System.out.println("===== Bug Tracker (Remove by ID) =====");

            CSLinkedList<Integer> bugIds = new CSLinkedList<>();
            bugIds.add(101);
            bugIds.add(102);
            bugIds.add(103);
            bugIds.add(104);

            System.out.println("Initial bug IDs:");
            for (int i = 0; i < bugIds.size(); i++) {
                System.out.println(bugIds.get(i));
         }

            int idToRemove = 102;
            boolean removed = removeFirstOccurrence(bugIds, idToRemove);

            if (removed) {
                System.out.println("\nRemoved bug #" + idToRemove);
            } else {
                System.out.println("\nBug #" + idToRemove + " not found.");
            }

            System.out.println("\nRemaining bug IDs:");
            for (int i = 0; i < bugIds.size(); i++) {
             System.out.println(bugIds.get(i));
            }
        }
        // You may add a helper method removeFirstOccurrence(E item) to CSLinkedList if needed.

//==================================================================================================================
    // LL10 – Playlist Shuffle Copy
    private static void runLL10_PlaylistShuffleCopy() {
        // LL10 – Playlist Shuffle Copy
            System.out.println("===== Playlist Shuffle Copy =====");

            // Original playlist in order
            CSLinkedList<String> playlist = new CSLinkedList<>();
            playlist.add("Song: I Just Called");
            playlist.add("Song: Bohemian Rhapsody");
            playlist.add("Song: Billie Jean");
            playlist.add("Song: Hotel California");
            playlist.add("Song: Shape of You");

            System.out.println("\nOriginal playlist:");
            for (int i = 0; i < playlist.size(); i++) {
                System.out.println((i + 1) + ". " + playlist.get(i));
            }

            // Make a copy, then shuffle the copy
            CSLinkedList<String> shuffled = copyList(playlist);

            // You can use Collections.shuffle because CSLinkedList extends AbstractList
            java.util.Collections.shuffle(shuffled);

            System.out.println("\nShuffled copy:");
            for (int i = 0; i < shuffled.size(); i++) {
                System.out.println((i + 1) + ". " + shuffled.get(i));
            }

            // Show that the original is unchanged
            System.out.println("\nOriginal playlist again (unchanged):");
            for (int i = 0; i < playlist.size(); i++) {
                System.out.println((i + 1) + ". " + playlist.get(i));
            }
        }
        // You may add a helper method copy() to CSLinkedList if needed.

