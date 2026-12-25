public final class Demo {
    static final class Cup {
        private int ml;

        int amount() { return ml; }

        void pour(int added) {
            if (added <= 0) throw new IllegalArgumentException("注ぐ量は正の値でなければなりません");
            ml = Math.addExact(ml, added);
        }
    }

    static int addWithoutState(int current, int added) {
        if (added <= 0) throw new IllegalArgumentException("注ぐ量は正の値でなければなりません");
        return Math.addExact(current, added);
    }

    static void check(boolean ok) {
        if (!ok) throw new AssertionError("コップの状態が予想と違います");
    }

    public static void main(String[] args) {
        Cup cup = new Cup();
        check(cup.amount() == 0);
        System.out.printf("開始: %d mL%n", cup.amount());

        cup.pour(100);
        check(cup.amount() == 100);
        System.out.printf("pour(100) の後: %d mL%n", cup.amount());

        cup.pour(50);
        check(cup.amount() == 150);
        System.out.printf("pour(50) の後: %d mL%n", cup.amount());

        int manual = 0;
        manual = addWithoutState(manual, 100);
        manual = addWithoutState(manual, 50);
        check(manual == 150);
        System.out.printf("状態を持たず、毎回合計を渡した場合: %d mL%n", manual);

        for (int invalid : new int[]{0, -1}) {
            try {
                cup.pour(invalid);
                throw new AssertionError("無効な追加が受け付けられてしまいました");
            } catch (IllegalArgumentException expected) {
                check(cup.amount() == 150);
            }
        }
        System.out.println("すべての確認に合格しました。");
    }
}
