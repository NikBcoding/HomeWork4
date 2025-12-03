// ArrayQueueDriver.java
// Starter file for the Queue portion of the Data Structures assignment.
// DO NOT change the class name or the signature of main().
// Implement ONLY the method for your assigned task (e.g., runQ2_CallCenterQueue).

public class ArrayQueueDriver {

    public static void main(String[] args) {
        // TODO: Uncomment EXACTLY ONE of the following lines,
        // then implement that method below.

        //runQ1_PrintQueue();
        //runQ2_CallCenterQueue();
        //runQ3_ThemeParkRideLine();
        //runQ4_CustomerServiceTickets();
        //runQ5_TaskSchedulingQueue();
        //runQ6_CheckoutLine();
        //runQ7_MessageQueueChatApp();
        //runQ8_PrintSpoolingBurst();
        //runQ9_RoundRobinService();
    }



    // Print the contents of the queue front → back, but restore it afterward.
    private static <E> void printQueueSnapshot(ArrayQueue<E> queue) {
        ArrayQueue<E> temp = new ArrayQueue<>();
        System.out.print("[front] ");

        // Move all items to temp while printing them
        while (!queue.isEmpty()) {
            E item = queue.dequeue();
            System.out.print(item + " ");
            temp.enqueue(item);
        }

        System.out.println("[back]");

        // Restore items back into original queue
        while (!temp.isEmpty()) {
            queue.enqueue(temp.dequeue());
        }
    }
    //=================================================================================================

    // Q1 – Print Queue
    private static void runQ1_PrintQueue() {
        // Q1 – Print Queue
        System.out.println("===== Q1 – Print Queue =====");

        ArrayQueue<String> printQueue = new ArrayQueue<>();
        printQueue.enqueue("Essay.docx");
        printQueue.enqueue("LectureNotes.pdf");
        printQueue.enqueue("Resume.pdf");
        printQueue.enqueue("Photo.png");

        System.out.println(printQueue);
        for (int i = 0; i < printQueue.size(); i++) {
            System.out.println(i);
        }

        System.out.println("Jobs waiting to print:");
        printQueueSnapshot(printQueue);      // show queue without removing

        System.out.println("\nPrinting jobs in order:");
        while (!printQueue.isEmpty()) {
            String job = printQueue.dequeue();
            System.out.println("Printing: " + job);
        }

        System.out.println("\nAll jobs printed. Queue empty? " + true);
    }

    //=================================================================================================

    // Q2 – Call Center Queue
    private static void runQ2_CallCenterQueue() {
        // Q2 – Call Center Queue
        System.out.println("\n===== Q2 – Call Center Queue =====");

        ArrayQueue<String> callers = new ArrayQueue<>();
        callers.enqueue("Caller #1 – Alice");
        callers.enqueue("Caller #2 – Bob");
        callers.enqueue("Caller #3 – Charlie");
        callers.enqueue("Caller #4 – Diana");

        System.out.println("Callers waiting:");
        printQueueSnapshot(callers);

        while (!callers.isEmpty()) {
            System.out.println("\nNext caller waiting: " + callers.peek());
            String served = callers.dequeue();
            System.out.println("Serving: " + served);
            System.out.println("Remaining in queue:");
            printQueueSnapshot(callers);
        }
    }

    //=================================================================================================

    // Q3 – Theme Park Ride Line
    private static void runQ3_ThemeParkRideLine() {
        // Q3 – Theme Park Ride Line
            System.out.println("\n===== Q3 – Theme Park Ride Line =====");

            ArrayQueue<String> rideLine = new ArrayQueue<>();
            rideLine.enqueue("Guest A");
            rideLine.enqueue("Guest B");
            rideLine.enqueue("Guest C");
            rideLine.enqueue("Guest D");
            rideLine.enqueue("Guest E");

            System.out.println("Initial line:");
            printQueueSnapshot(rideLine);

            System.out.println("\nFirst ride launches, boarding first 3 guests:");
            for (int i = 0; i < 3 && !rideLine.isEmpty(); i++) {
                System.out.println("Boarding: " + rideLine.dequeue());
            }

            System.out.println("\nGuests still in line:");
            printQueueSnapshot(rideLine);

            System.out.println("\nNew guests arrive:");
            rideLine.enqueue("Guest F");
            rideLine.enqueue("Guest G");
            printQueueSnapshot(rideLine);
        }

    //=================================================================================================

    // Q4 – Customer Service Tickets
    private static void runQ4_CustomerServiceTickets() {
        // Q4 – Customer Service Tickets
            System.out.println("\n===== Q4 – Customer Service Tickets =====");

            ArrayQueue<String> tickets = new ArrayQueue<>();
            tickets.enqueue("Ticket 101 – Password reset");
            tickets.enqueue("Ticket 102 – Billing issue");
            tickets.enqueue("Ticket 103 – Cannot login");
            tickets.enqueue("Ticket 104 – Bug report");

            System.out.println("Tickets waiting:");
            printQueueSnapshot(tickets);

            // Process two tickets
            System.out.println("\nProcessing two tickets:");
            for (int i = 0; i < 2 && !tickets.isEmpty(); i++) {
                String t = tickets.dequeue();
                System.out.println("Resolved: " + t);
            }

            System.out.println("\nRemaining tickets:");
            printQueueSnapshot(tickets);

            // New ticket arrives
            tickets.enqueue("Ticket 105 – Feature request");
            System.out.println("\nAfter new ticket comes in:");
            printQueueSnapshot(tickets);
        }

    //=================================================================================================

    // Q5 – Task Scheduling Queue
    private static void runQ5_TaskSchedulingQueue() {
        // Q5 – Task Scheduling Queue
            System.out.println("\n===== Q5 – Task Scheduling Queue =====");

            ArrayQueue<String> tasks = new ArrayQueue<>();
            tasks.enqueue("Backup database");
            tasks.enqueue("Send daily report");
            tasks.enqueue("Run analytics job");
            tasks.enqueue("Clean temp files");

            System.out.println("Tasks waiting to run:");
            printQueueSnapshot(tasks);

            System.out.println("\nRunning tasks in arrival order:");
            while (!tasks.isEmpty()) {
                String task = tasks.dequeue();
                System.out.println("Running task: " + task);
            }

            System.out.println("\nAll tasks completed. Queue empty? " + true);
        }

    //=================================================================================================

    // Q6 – Checkout Line at a Store
    private static void runQ6_CheckoutLine() {
        // Q6 – Checkout Line at a Store
            System.out.println("\n===== Q6 – Checkout Line at a Store =====");

            ArrayQueue<String> checkoutLine = new ArrayQueue<>();
            checkoutLine.enqueue("Customer 1 (2 items)");
            checkoutLine.enqueue("Customer 2 (5 items)");
            checkoutLine.enqueue("Customer 3 (1 item)");

            System.out.println("Current line:");
            printQueueSnapshot(checkoutLine);

            System.out.println("\nCashier serves first customer:");
            System.out.println("Served: " + checkoutLine.dequeue());

            System.out.println("\nLine after serving one customer:");
            printQueueSnapshot(checkoutLine);

            System.out.println("\nTwo more customers join the line:");
            checkoutLine.enqueue("Customer 4 (10 items)");
            checkoutLine.enqueue("Customer 5 (3 items)");
            printQueueSnapshot(checkoutLine);

            System.out.println("\nServing remaining customers:");
            while (!checkoutLine.isEmpty()) {
                System.out.println("Served: " + checkoutLine.dequeue());
            }

            System.out.println("\nAll customers done. Queue empty? " + true);
        }

    //=================================================================================================

    // Q7 – Message Queue in a Chat App
    private static void runQ7_MessageQueueChatApp() {
        // Q7 – Message Queue in a Chat App
            System.out.println("===== Q7 – Message Queue in a Chat App =====");

            ArrayQueue<String> msgQueue = new ArrayQueue<>();

            // Messages arrive from different users
            msgQueue.enqueue("Alice: Hey, are you free to talk?");
            msgQueue.enqueue("Bob: Don’t forget the meeting at 3 PM.");
            msgQueue.enqueue("Charlie: Can you review my code?");
            msgQueue.enqueue("Diana: I uploaded the assignment.");

            System.out.println("\nMessages waiting to be delivered:");
            printQueueSnapshot(msgQueue);

            System.out.println("\nDelivering messages in FIFO order:");
            while (!msgQueue.isEmpty()) {
                String msg = msgQueue.dequeue();
                System.out.println("Delivered -> " + msg);
            }

            System.out.println("\nAll messages delivered. Queue empty? " + true);
        }

    //=================================================================================================

    // Q8 – Print Spooling with Burst of Jobs
    private static void runQ8_PrintSpoolingBurst() {
        // Q8 – Print Spooling with Burst of Jobs
            System.out.println("\n===== Q8 – Print Spooling with Burst of Jobs =====");

            ArrayQueue<String> spool = new ArrayQueue<>();

            // First burst of jobs
            spool.enqueue("Job 1 – CS homework");
            spool.enqueue("Job 2 – Lab report");
            spool.enqueue("Job 3 – Slides for presentation");

            System.out.println("\nInitial burst of print jobs:");
            printQueueSnapshot(spool);

            // Printer starts working and prints 2 jobs
            System.out.println("\nPrinter starts, processing first 2 jobs:");
            for (int i = 0; i < 2 && !spool.isEmpty(); i++) {
                System.out.println("Printing: " + spool.dequeue());
            }

            // Second burst arrives while printer is busy
            System.out.println("\nNew burst of jobs arrives:");
            spool.enqueue("Job 4 – Invoice");
            spool.enqueue("Job 5 – Poster");
            spool.enqueue("Job 6 – Photos");

            System.out.println("Spool queue after new burst:");
            printQueueSnapshot(spool);

            // Finish everything
            System.out.println("\nPrinter continues until queue empty:");
            while (!spool.isEmpty()) {
                System.out.println("Printing: " + spool.dequeue());
            }

            System.out.println("\nAll jobs done. Spool empty? " + true);
        }

    //=================================================================================================

    // Q9 – Round-Robin Service (Single Queue Version)
    private static void runQ9_RoundRobinService() {
        // Q9 – Round-Robin Service (Single Queue Version)
            System.out.println("\n===== Q9 – Round-Robin Service (Single Queue) =====");

            ArrayQueue<Task> rrQueue = new ArrayQueue<>();

            // Each task needs a certain number of time slices
            rrQueue.enqueue(new Task("Task A", 3));
            rrQueue.enqueue(new Task("Task B", 2));
            rrQueue.enqueue(new Task("Task C", 4));

            System.out.println("\nInitial tasks in queue:");
            printQueueSnapshot(rrQueue);

            int quantum = 1; // each turn gives 1 time slice

            System.out.println("\nStarting round-robin processing (quantum = " + quantum + "):");
            while (!rrQueue.isEmpty()) {
                Task t = rrQueue.dequeue();              // next task gets CPU
                System.out.println("Serving " + t.name + " for " + quantum + " time slice(s).");

                // Use its slice
                t.remainingSlices -= quantum;

                if (t.remainingSlices > 0) {
                    // Not finished, go to the back of the queue
                    System.out.println("  " + t.name + " not finished, re-queue with " +
                            t.remainingSlices + " remaining.");
                    rrQueue.enqueue(t);
                } else {
                    // Task completed
                    System.out.println("  " + t.name + " completed!");
                }

                System.out.println("Current queue state:");
                printQueueSnapshot(rrQueue);
                System.out.println();
            }

            System.out.println("All tasks completed. Round-robin queue empty? " + true);
        }

    // Helper class for Q9: one task with some remaining time slices
    private static class Task {
        String name;
        int remainingSlices;

        Task(String name, int slices) {
            this.name = name;
            this.remainingSlices = slices;
        }

        @Override
        public String toString() {
            return name + "(remaining=" + remainingSlices + ")";
        }
    }
}



