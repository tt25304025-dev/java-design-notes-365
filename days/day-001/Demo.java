public final class Demo {
    static final class Cup {
        private int ml;

        int amount() { return ml; }

        void pour(int added) {
            if (added <= 0) throw new IllegalArgumentException("Expected positive volume");
            ml = Math.addExact(ml, added);
        }
    }

    static void check(boolean ok) {
        if (!ok) throw new AssertionError("Unexpected cup state");
    }

    public static void main(String[] args) {
        Cup a = new Cup();
        Cup b = new Cup();
        check(a != b && a.amount() == 0 && b.amount() == 0);
        a.pour(150);
        check(a.amount() == 150 && b.amount() == 0);
        System.out.printf("A=%d mL, B=%d mL%n", a.amount(), b.amount());

        Cup c = a;
        c.pour(50);
        check(a == c && a.amount() == 200 && b.amount() == 0);
        System.out.printf("A=%d mL, B=%d mL, C=%d mL%n", a.amount(), b.amount(), c.amount());

        for (int invalid : new int[]{0, -1}) {
            try {
                a.pour(invalid);
                throw new AssertionError("Invalid pour accepted");
            } catch (IllegalArgumentException expected) {
                check(a.amount() == 200);
            }
        }
        System.out.println("All checks passed.");
    }
}
