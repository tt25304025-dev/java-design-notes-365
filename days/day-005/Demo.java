// Day 005: カプセル化 — 残量を自由に書き換えられると何が壊れるか
public final class Demo {
    // 守られたコップ: フィールドは private、変更は pour を通る
    static final class Cup {
        private final int capacityMl;
        private int ml;

        Cup(int capacityMl) {
            if (capacityMl <= 0) throw new IllegalArgumentException("容量は正の値でなければなりません");
            this.capacityMl = capacityMl;
        }

        int amount() { return ml; }

        void pour(int added) {
            if (added <= 0) throw new IllegalArgumentException("注ぐ量は正の値でなければなりません");
            if (added > capacityMl - ml) throw new IllegalArgumentException("コップからあふれてしまいます");
            ml += added;
        }
    }

    // 守られていないコップ: 誰でも直接書き換えられる
    static final class OpenCup {
        public int ml;
    }

    static void check(boolean ok) {
        if (!ok) throw new AssertionError("コップの状態が予想と違います");
    }

    public static void main(String[] args) {
        Cup cup = new Cup(300);
        cup.pour(200);
        check(cup.amount() == 200);
        System.out.printf("pour(200) の後: %d / 300 mL%n", cup.amount());

        try {
            cup.pour(150);
            throw new AssertionError("注ぎ過ぎが受け付けられてしまいました");
        } catch (IllegalArgumentException expected) {
            check(cup.amount() == 200);
            System.out.println("pour(150) は拒否されました: あふれるため、水量は 200 mL のままです");
        }

        cup.pour(100);
        check(cup.amount() == 300);
        System.out.printf("pour(100) の後: %d / 300 mL（ちょうど満杯）%n", cup.amount());

        OpenCup open = new OpenCup();
        open.ml = 999;
        System.out.printf("public フィールドに直接書いた場合: %d mL%n", open.ml);
        open.ml = -50;
        check(open.ml == -50);
        System.out.printf("さらに書き換えた場合: %d mL（あり得ない値でも通ってしまいます）%n", open.ml);

        System.out.println("すべての確認に合格しました。");
    }
}
