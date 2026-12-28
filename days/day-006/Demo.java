// Day 006: 同一性と等価性 — 同じ量なら同じコップか
public final class Demo {
    static final class Cup {
        private int ml;
        Cup(int ml) {
            if (ml < 0) throw new IllegalArgumentException("水量は負の値にできません");
            this.ml = ml;
        }
        int amount() { return ml; }
    }

    // 値そのものを表す型。equals は中身で比べる
    record Volume(int ml) {
        Volume {
            if (ml < 0) throw new IllegalArgumentException("水量は負の値にできません");
        }
    }

    static void check(boolean ok) {
        if (!ok) throw new AssertionError("予想と違う結果になりました");
    }

    public static void main(String[] args) {
        Cup a = new Cup(150);
        Cup b = new Cup(150);
        Cup c = a;
        check(a.amount() == 150 && b.amount() == 150);
        check(a != b);
        check(!a.equals(b));
        check(a == c);
        System.out.println("A と B: どちらも 150 mL、でも別のコップです");
        System.out.println("a == b は false、a.equals(b) も false です");
        System.out.println("a == c は true です（同じコップを指しています）");

        Volume v1 = new Volume(150);
        Volume v2 = new Volume(150);
        check(v1 != v2);
        check(v1.equals(v2));
        System.out.println("Volume(150) 同士: 別のオブジェクトでも equals は true です");

        try {
            new Volume(-1);
            throw new AssertionError("負の水量が受け付けられてしまいました");
        } catch (IllegalArgumentException expected) {
            System.out.println("Volume(-1) は拒否されました");
        }
        System.out.println("すべての確認に合格しました。");
    }
}
