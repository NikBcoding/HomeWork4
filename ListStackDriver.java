// ListStackDriver.java
// Starter file for the Stack portion of the Data Structures assignment.
// DO NOT change the class name or the signature of main().
// Implement ONLY the method for your assigned task (e.g., runS4_ReverseWord).

public class ListStackDriver {

    public static void main(String[] args) {
        // TODO: Uncomment EXACTLY ONE of the following lines,
        // then implement that method below.

        //runS1_BrowserBackButton();
        //runS2_TextEditorUndo();
        //runS3_BalancedParentheses();
        //runS4_ReverseWord();
        //runS5_DirectoryNavigation();
        //runS6_CalculatorHistory();
        //runS7_PalindromeChecker();
        //runS8_FunctionCallStack();
        //runS9_StackOfPlates();
    }

    // Print stack from top to bottom but restore it afterward
    private static <E> void printStackSnapshot(ListStack<E> stack) {
        ListStack<E> temp = new ListStack<>();

        System.out.print("[top] ");
        while (!stack.isEmpty()) {
            E item = stack.pop();
            System.out.print(item + " ");
            temp.push(item);
        }
        System.out.println("[bottom]");

        // restore
        while (!temp.isEmpty()) {
            stack.push(temp.pop());
        }
    }
    //===============================================================================================
        // S1 – Browser Back Button
        private static void runS1_BrowserBackButton() {
            System.out.println("===== S1 – Browser Back Button =====");

            ListStack<String> history = new ListStack<>();

            // User visits pages
            history.push("google.com");
            history.push("canvas.csun.edu");
            history.push("github.com");
            history.push("stackoverflow.com");

            System.out.println("Current page: " + history.peek());
            System.out.println("History stack:");
            printStackSnapshot(history);

            // User presses Back twice
            System.out.println("\nUser presses Back:");
            String back1 = history.pop();
            System.out.println("Went back from " + back1 + " to " + history.peek());

            System.out.println("\nUser presses Back again:");
            String back2 = history.pop();
            System.out.println("Went back from " + back2 + " to " + history.peek());

            System.out.println("\nRemaining history:");
            printStackSnapshot(history);
        }

    //===============================================================================================
        // S2 – Undo in a Text Editor
        private static void runS2_TextEditorUndo() {
            System.out.println("\n===== S2 – Undo in a Text Editor =====");

            ListStack<String> undoStack = new ListStack<>();

            // Simulate document versions
            undoStack.push("Text: \"H\"");
            undoStack.push("Text: \"He\"");
            undoStack.push("Text: \"Hel\"");
            undoStack.push("Text: \"Hell\"");
            undoStack.push("Text: \"Hello\"");

            System.out.println("Current state: " + undoStack.peek());

            // Perform 2 undo operations
            System.out.println("\nUndo 1:");
            undoStack.pop(); // undo last change
            System.out.println("Current state: " + undoStack.peek());

            System.out.println("\nUndo 2:");
            undoStack.pop();
            System.out.println("Current state: " + undoStack.peek());

            System.out.println("\nAll states in undo stack (top to bottom):");
            printStackSnapshot(undoStack);
        }

    //===============================================================================================
        // S3 – Checking Balanced Parentheses
        private static void runS3_BalancedParentheses() {
            System.out.println("\n===== S3 – Checking Balanced Parentheses =====");

            String expr1 = "(a + b) * (c + d)";
            String expr2 = "((a + b) * c";
            String expr3 = "{[()]}";
            String expr4 = "{[(])}";

            checkAndPrintBalanced(expr1);
            checkAndPrintBalanced(expr2);
            checkAndPrintBalanced(expr3);
            checkAndPrintBalanced(expr4);
        }

        // helper for S3
        private static void checkAndPrintBalanced(String expr) {
            ListStack<Character> stack = new ListStack<>();

            boolean balanced = true;
            for (int i = 0; i < expr.length() && balanced; i++) {
                char ch = expr.charAt(i);
                if (ch == '(' || ch == '[' || ch == '{') {
                    stack.push(ch);
                } else if (ch == ')' || ch == ']' || ch == '}') {
                    if (stack.isEmpty()) {
                        balanced = false;
                    } else {
                        char open = stack.pop();
                        if (!matches(open, ch)) {
                            balanced = false;
                        }
                    }
                }
            }
            if (!stack.isEmpty()) balanced = false;

            System.out.println("Expression: \"" + expr + "\" -> balanced? " + balanced);
        }

        private static boolean matches(char open, char close) {
            return (open == '(' && close == ')') ||
                    (open == '[' && close == ']') ||
                    (open == '{' && close == '}');
        }
    //===============================================================================================
        // S4 – Reversing a Word Using a Stack
        private static void runS4_ReverseWord() {
            System.out.println("\n===== S4 – Reversing a Word Using a Stack =====");

            String word = "datastructures";
            ListStack<Character> stack = new ListStack<>();

            for (int i = 0; i < word.length(); i++) {
                stack.push(word.charAt(i));
            }

            StringBuilder reversed = new StringBuilder();
            while (!stack.isEmpty()) {
                reversed.append(stack.pop());
            }

            System.out.println("Original: " + word);
            System.out.println("Reversed: " + reversed);
        }

    //===============================================================================================
        // S5 – Directory Navigation (cd / cd ..)
        private static void runS5_DirectoryNavigation() {
            System.out.println("\n===== S5 – Directory Navigation =====");

            ListStack<String> dirs = new ListStack<>();

            // Start at root
            dirs.push("/");

            // cd into some directories
            changeDir(dirs, "home");
            changeDir(dirs, "user");
            changeDir(dirs, "projects");
            changeDir(dirs, "cs-course");

            System.out.println("\nCurrent path: " + currentPath(dirs));

            // cd ..
            System.out.println("\ncd .. (go up one folder)");
            dirs.pop();  // leave cs-course
            System.out.println("Current path: " + currentPath(dirs));

            System.out.println("\ncd .. (go up again)");
            dirs.pop();  // leave projects
            System.out.println("Current path: " + currentPath(dirs));
        }

        // helpers for S5
        private static void changeDir(ListStack<String> stack, String dir) {
            stack.push(dir);
            System.out.println("cd " + dir + " -> " + currentPath(stack));
        }

        private static String currentPath(ListStack<String> stack) {
            // copy stack to build path without destroying it
            ListStack<String> temp = new ListStack<>();
            StringBuilder sb = new StringBuilder();

            while (!stack.isEmpty()) {
                temp.push(stack.pop());
            }
            while (!temp.isEmpty()) {
                String part = temp.pop();
                stack.push(part); // restore
                if (part.equals("/")) {
                    sb.append("/");
                } else {
                    if (sb.length() > 1 && sb.charAt(sb.length() - 1) != '/') {
                        sb.append("/");
                    }
                    sb.append(part);
                }
            }
            return sb.toString();
        }

    //===============================================================================================
        // S6 – History of Calculator Operations
        private static void runS6_CalculatorHistory() {
                System.out.println("\n===== S6 – History of Calculator Operations =====");

            ListStack<String> history = new ListStack<>();

            // User performs some operations
            history.push("Start: 0");
            history.push("+ 5  -> 5");
            history.push("* 3  -> 15");
            history.push("- 4  -> 11");
            history.push("+ 10 -> 21");

            System.out.println("Operation history (top = most recent):");
            printStackSnapshot(history);

            // Undo last two operations
            System.out.println("\nUndo last operation:");
            System.out.println("Removed: " + history.pop());

            System.out.println("\nUndo one more:");
            System.out.println("Removed: " + history.pop());

            System.out.println("\nHistory after undos:");
            printStackSnapshot(history);
        }

    //===============================================================================================
        // S7 – Palindrome Checker
        private static void runS7_PalindromeChecker() {
            System.out.println("===== S7 – Palindrome Checker =====");

            String[] tests = {
                    "racecar",
                    "madam",
                    "hello",
                    "A man a plan a canal Panama",
                    "Stack cats",
                    "Java"
            };

            for (String s : tests) {
                boolean pal = isPalindromeUsingStack(s);
                System.out.println("\"" + s + "\" -> palindrome? " + pal);
            }
        }

        // helper for S7
        private static boolean isPalindromeUsingStack(String input) {
            // normalize: lowercase, keep only letters/digits
            StringBuilder cleaned = new StringBuilder();
            for (int i = 0; i < input.length(); i++) {
                char c = Character.toLowerCase(input.charAt(i));
                if (Character.isLetterOrDigit(c)) {
                    cleaned.append(c);
                }
            }
            String norm = cleaned.toString();

            ListStack<Character> stack = new ListStack<>();
            for (int i = 0; i < norm.length(); i++) {
                stack.push(norm.charAt(i));
            }

            StringBuilder reversed = new StringBuilder();
            while (!stack.isEmpty()) {
                reversed.append(stack.pop());
            }

            return norm.equals(reversed.toString());
        }

    //===============================================================================================
        // S8 – Function Call Stack Simulator
        private static void runS8_FunctionCallStack() {
            System.out.println("\n===== S8 – Function Call Stack Simulator =====");

            ListStack<String> callStack = new ListStack<>();

            // "main" calls f()
            pushFrame(callStack, "main()");
            pushFrame(callStack, "computeSum(int n)");
            pushFrame(callStack, "helper(int a, int b)");

            System.out.println("\nCurrent call stack (top is active function):");
            printStackSnapshot(callStack);

            // helper returns
            System.out.println("\nReturn from helper(int a, int b)");
            popFrame(callStack);

            System.out.println("Call stack now:");
            printStackSnapshot(callStack);

            // computeSum returns
            System.out.println("\nReturn from computeSum(int n)");
            popFrame(callStack);

            System.out.println("Call stack now:");
            printStackSnapshot(callStack);

            // main returns
            System.out.println("\nReturn from main()");
            popFrame(callStack);

            System.out.println("Program finished. Stack empty? " + callStack.isEmpty());
        }

        // helpers for S8
        private static void pushFrame(ListStack<String> stack, String frameName) {
            stack.push(frameName);
            System.out.println("CALL -> " + frameName);
        }

        private static void popFrame(ListStack<String> stack) {
            if (!stack.isEmpty()) {
                String frame = stack.pop();
                System.out.println("RETURN <- " + frame);
            }
        }

    //===============================================================================================
        // S9 – Stack of Plates (Capacity-Limited Stack)
        private static void runS9_StackOfPlates() {
            System.out.println("\n===== S9 – Stack of Plates (Capacity-Limited Stack) =====");

            final int CAPACITY = 3;
            ListStack<String> plates = new ListStack<>();

            // helper lambda-style method – or just inline logic if you prefer
            java.util.function.Consumer<String> pushPlate = plate -> {
                if (plates.size() >= CAPACITY) {
                    System.out.println("Cannot push \"" + plate +
                            "\" – stack is FULL (capacity " + CAPACITY + ").");
                } else {
                    plates.push(plate);
                    System.out.println("Pushed: " + plate + "   (size = " + plates.size() + ")");
                }
            };

            // Add some plates
            pushPlate.accept("Plate #1");
            pushPlate.accept("Plate #2");
            pushPlate.accept("Plate #3");
            // This one should fail because of capacity limit
            pushPlate.accept("Plate #4");

            System.out.println("\nCurrent stack of plates (top to bottom):");
            printStackSnapshot(plates);

            // Remove a couple of plates
            System.out.println("\nTaking plates off the stack:");
            while (!plates.isEmpty()) {
                System.out.println("Popped: " + plates.pop());
            }

            System.out.println("\nAll plates removed. Stack empty? " + plates.isEmpty());
        }
    }

