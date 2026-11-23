 public class LoopsAssignment {

    public static void main(String[] args) {
        System.out.println("=== FOR LOOP ===");
        forVersion();

        System.out.println("\n=== WHILE LOOP ===");
        whileVersion();

        System.out.println("\n=== DO...WHILE LOOP ===");
        doWhileVersion();
    }

    // ---------- FOR LOOP ----------
    static void forVersion() {
        System.out.println("-- Integers 1-10 --");
        for (int i = 1; i <= 10; i++) {
            System.out.print(i + " ");
        }
        System.out.println();

        System.out.println("-- Evens 1-100 --");
        for (int i = 2; i <= 100; i += 2) {
            System.out.print(i + " ");
        }
        System.out.println();

        System.out.println("-- Divisible by 3 and 5, 1-100 --");
        for (int i = 1; i <= 100; i++) {
            if (i % 3 == 0 && i % 5 == 0) {
                System.out.print(i + " ");
            }
        }
        System.out.println();

        System.out.println("-- Pattern --");
        for (int i = 1; i <= 8; i++) {
            printPatternRow(i);
        }
    }

    // ---------- WHILE LOOP ----------
    static void whileVersion() {
        System.out.println("-- Integers 1-10 --");
        int i = 1;
        while (i <= 10) {
            System.out.print(i + " ");
            i++;
        }
        System.out.println();

        System.out.println("-- Evens 1-100 --");
        i = 2;
        while (i <= 100) {
            System.out.print(i + " ");
            i += 2;
        }
        System.out.println();

        System.out.println("-- Divisible by 3 and 5, 1-100 --");
        i = 1;
        while (i <= 100) {
            if (i % 3 == 0 && i % 5 == 0) {
                System.out.print(i + " ");
            }
            i++;
        }
        System.out.println();

        System.out.println("-- Pattern --");
        i = 1;
        while (i <= 8) {
            printPatternRow(i);
            i++;
        }
    }

    // ---------- DO...WHILE LOOP ----------
    static void doWhileVersion() {
        System.out.println("-- Integers 1-10 --");
        int i = 1;
        do {
            System.out.print(i + " ");
            i++;
        } while (i <= 10);
        System.out.println();

        System.out.println("-- Evens 1-100 --");
        i = 2;
        do {
            System.out.print(i + " ");
            i += 2;
        } while (i <= 100);
        System.out.println();

        System.out.println("-- Divisible by 3 and 5, 1-100 --");
        i = 1;
        do {
            if (i % 3 == 0 && i % 5 == 0) {
                System.out.print(i + " ");
            }
            i++;
        } while (i <= 100);
        System.out.println();

        System.out.println("-- Pattern --");
        i = 1;
        do {
            printPatternRow(i);
            i++;
        } while (i <= 8);
    }

    // Shared helper: prints one row of the 4-part mirrored pattern (n = 8 rows total)
    static void printPatternRow(int row) {
        int n = 8;
        StringBuilder sb = new StringBuilder();

        appendHashes(sb, row);              // segment 1: grows
        appendSpaces(sb, 2 * (n - row));
        appendHashes(sb, n - row + 1);       // segment 2: shrinks
        appendSpaces(sb, 2 * row);
        appendHashes(sb, n - row + 1);       // segment 3: shrinks
        appendSpaces(sb, 2 * (n - row));
        appendHashes(sb, row);               // segment 4: grows

        System.out.println(sb.toString());
    }

    static void appendHashes(StringBuilder sb, int count) {
        for (int k = 0; k < count; k++) {
            sb.append("# ");
        }
    }

    static void appendSpaces(StringBuilder sb, int count) {
        for (int k = 0; k < count; k++) {
            sb.append(" ");
        }
    }
}
