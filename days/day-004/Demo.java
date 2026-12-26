public final class Demo {
    static final class Cup {
        private final int capacityMl;
        private int ml;

        Cup(int capacityMl, int initialMl) {
            if (capacityMl <= 0) throw new IllegalArgumentException("容量は正の値でなければなりません");
            if (initialMl < 0 || initialMl > capacityMl) {
                throw new IllegalArgumentException("初期量は容量に収まらなければなりません");
            }
            this.capacityMl = capacityMl;
            this.ml = initialMl;
        }

        int amount() { return ml; }
        int capacity() { return capacityMl; }

        void pour(int added) {
            if (added <= 0) throw new IllegalArgumentException("注ぐ量は正の値でなければなりません");
            if (added > capacityMl - ml) throw new IllegalArgumentException("コップからあふれてしまいます");
            ml += added;
        }
    }

    static void check(boolean ok) {
        if (!ok) throw new AssertionError("コップの状態が予想と違います");
    }

    public static void main(String[] args) {
        Cup empty = new Cup(300, 0);
        Cup full = new Cup(300, 300);
        check(empty.amount() == 0 && full.amount() == 300);
        System.out.printf("空のコップ: %d / %d mL%n", empty.amount(), empty.capacity());
        System.out.printf("満杯のコップ: %d / %d mL%n", full.amount(), full.capacity());

        try {
            new Cup(300, 301);
            throw new AssertionError("容量を超えたコップが受け付けられてしまいました");
        } catch (IllegalArgumentException expected) {
            System.out.println("Cup(300, 301) は拒否されました: 初期量が容量を超えています");
        }

        empty.pour(300);
        check(empty.amount() == 300);
        System.out.printf("pour(300) の後: %d / %d mL%n", empty.amount(), empty.capacity());

        try {
            empty.pour(1);
            throw new AssertionError("あふれる追加が受け付けられてしまいました");
        } catch (IllegalArgumentException expected) {
            check(empty.amount() == 300);
            System.out.println("pour(1) は拒否されました: すでに満杯で、量は変わっていません");
        }
        System.out.println("すべての確認に合格しました。");
    }
}
