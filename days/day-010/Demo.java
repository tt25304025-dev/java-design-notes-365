// Day 010: ポリモーフィズム — 注文側が割引の種類を知らなくても動くか
public final class Demo {
    // 割引の約束。種類ごとの計算は実装側が持つ
    interface Discount {
        int apply(int totalYen);
    }

    // 割合で引く割引。1000円の10%引きは900円
    record PercentDiscount(int percent) implements Discount {
        PercentDiscount {
            if (percent < 0 || percent > 100) {
                throw new IllegalArgumentException("割引率は0から100の間にしてください");
            }
        }

        public int apply(int totalYen) {
            if (totalYen < 0) throw new IllegalArgumentException("合計は負の値にできません");
            return totalYen - totalYen * percent / 100;
        }
    }

    // 金額で引く割引。1000円から200円引くと800円、合計を超えても0円で止まる
    record FixedDiscount(int amountYen) implements Discount {
        FixedDiscount {
            if (amountYen < 0) throw new IllegalArgumentException("割引額は負の値にできません");
        }

        public int apply(int totalYen) {
            if (totalYen < 0) throw new IllegalArgumentException("合計は負の値にできません");
            return Math.max(0, totalYen - amountYen);
        }
    }

    // 注文側は Discount という約束だけを知っている
    static int checkout(Discount discount, int totalYen) {
        return discount.apply(totalYen);
    }

    static void check(boolean ok) {
        if (!ok) throw new AssertionError("予想と違う結果になりました");
    }

    public static void main(String[] args) {
        int total = 1000;
        int percentResult = checkout(new PercentDiscount(10), total);
        int fixedResult = checkout(new FixedDiscount(200), total);
        check(percentResult == 900);
        check(fixedResult == 800);
        System.out.println("合計1000円に10%引き: " + percentResult + "円");
        System.out.println("合計1000円から200円引き: " + fixedResult + "円");
        System.out.println("注文側の checkout はどちらも同じ1行です");

        int floorResult = checkout(new FixedDiscount(1500), total);
        check(floorResult == 0);
        System.out.println("1000円から1500円引いても: " + floorResult + "円（負にはなりません）");

        try {
            new PercentDiscount(101);
            throw new AssertionError("101%引きが受け付けられてしまいました");
        } catch (IllegalArgumentException expected) {
            System.out.println("101%引きは拒否されました");
        }
        System.out.println("すべての確認に合格しました。");
    }
}
