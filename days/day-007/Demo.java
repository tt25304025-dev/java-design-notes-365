// Day 007: 不変性 — 過去の計量結果をどう残すか
public final class Demo {
    // 値そのものを表す不変の型。変えるときは新しい値を返す
    record Volume(int ml) {
        Volume {
            if (ml < 0) throw new IllegalArgumentException("水量は負の値にできません");
        }

        Volume plus(int added) {
            if (added < 0) throw new IllegalArgumentException("足す量は負の値にできません");
            return new Volume(Math.addExact(ml, added));
        }
    }

    static void check(boolean ok) {
        if (!ok) throw new AssertionError("予想と違う結果になりました");
    }

    public static void main(String[] args) {
        Volume before = new Volume(150);
        Volume after = before.plus(50);
        check(before.ml() == 150);
        check(after.ml() == 200);
        check(before != after);
        System.out.println("追加前: " + before.ml() + " mL");
        System.out.println("50 mL 足した新しい値: " + after.ml() + " mL");
        System.out.println("追加前の値は " + before.ml() + " mL のまま変わっていません");

        Volume total = before.plus(50).plus(100);
        check(total.ml() == 300);
        check(before.ml() == 150);
        System.out.println("続けて 100 mL 足すと: " + total.ml() + " mL（元の値はまだ " + before.ml() + " mL）");

        try {
            before.plus(-1);
            throw new AssertionError("負の追加が受け付けられてしまいました");
        } catch (IllegalArgumentException expected) {
            check(before.ml() == 150);
            System.out.println("plus(-1) は拒否されました。元の値は " + before.ml() + " mL のままです");
        }
        System.out.println("すべての確認に合格しました。");
    }
}
