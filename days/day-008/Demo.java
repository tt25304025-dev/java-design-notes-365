// Day 008: 合成 — コーヒーの注文は何を持つか
import java.util.List;

public final class Demo {
    // 注文明細: 名前・単価・数量を持つ小さな値
    record OrderLine(String name, int unitPriceYen, int quantity) {
        OrderLine {
            if (unitPriceYen < 0) throw new IllegalArgumentException("単価は負の値にできません");
            if (quantity <= 0) throw new IllegalArgumentException("数量は正の値でなければなりません");
        }
        int subtotalYen() { return Math.multiplyExact(unitPriceYen, quantity); }
    }

    // 注文: 明細を「持つ」ことで成り立つ（継承ではない）
    static final class Order {
        private final List<OrderLine> lines;
        Order(List<OrderLine> lines) { this.lines = List.copyOf(lines); }
        int lineCount() { return lines.size(); }
        int totalYen() {
            int total = 0;
            for (OrderLine line : lines) total = Math.addExact(total, line.subtotalYen());
            return total;
        }
    }

    static void check(boolean ok) {
        if (!ok) throw new AssertionError("予想と違う結果になりました");
    }

    public static void main(String[] args) {
        Order order = new Order(List.of(
            new OrderLine("コーヒー", 450, 2),
            new OrderLine("ケーキ", 380, 1)));
        check(order.lineCount() == 2);
        check(order.totalYen() == 1280);
        System.out.println("コーヒー 450円 × 2 = 900円");
        System.out.println("ケーキ 380円 × 1 = 380円");
        System.out.println("注文の合計: 1280円（明細は 2 件）");

        Order empty = new Order(List.of());
        check(empty.totalYen() == 0);
        System.out.println("明細が 0 件の注文の合計: 0円");

        try {
            new OrderLine("コーヒー", 450, 0);
            throw new AssertionError("数量0が受け付けられてしまいました");
        } catch (IllegalArgumentException expected) {
            System.out.println("数量0の明細は拒否されました");
        }
        System.out.println("すべての確認に合格しました。");
    }
}
