public final class Demo {
    static final class InstanceCup {
        private int ml;

        int amount() { return ml; }

        void pour(int added) {
            if (added <= 0) throw new IllegalArgumentException("注ぐ量は正の値でなければなりません");
            ml = Math.addExact(ml, added);
        }
    }

    static final class StaticCup {
        private static int ml;

        int amount() { return ml; }

        void pour(int added) {
            if (added <= 0) throw new IllegalArgumentException("注ぐ量は正の値でなければなりません");
            ml = Math.addExact(ml, added);
        }
    }

    static void check(boolean ok) {
        if (!ok) throw new AssertionError("コップの状態が予想と違います");
    }

    public static void main(String[] args) {
        InstanceCup a = new InstanceCup();
        InstanceCup b = new InstanceCup();
        a.pour(150);
        check(a.amount() == 150 && b.amount() == 0);
        System.out.printf("インスタンスフィールド: A=%d mL, B=%d mL%n", a.amount(), b.amount());

        StaticCup c = new StaticCup();
        StaticCup d = new StaticCup();
        check(c != d && c.amount() == 0 && d.amount() == 0);
        c.pour(150);
        check(c.amount() == 150 && d.amount() == 150);
        System.out.printf("staticフィールド: C=%d mL, D=%d mL%n", c.amount(), d.amount());

        d.pour(50);
        check(c.amount() == 200 && d.amount() == 200);
        System.out.printf("Dから50 mL注いだ後: C=%d mL, D=%d mL%n", c.amount(), d.amount());

        for (int invalid : new int[]{0, -1}) {
            try {
                a.pour(invalid);
                throw new AssertionError("無効な追加が受け付けられてしまいました");
            } catch (IllegalArgumentException expected) {
                check(a.amount() == 150 && b.amount() == 0);
            }
            try {
                c.pour(invalid);
                throw new AssertionError("無効な追加が受け付けられてしまいました");
            } catch (IllegalArgumentException expected) {
                check(c.amount() == 200 && d.amount() == 200);
            }
        }
        System.out.println("すべての確認に合格しました。");
    }
}
