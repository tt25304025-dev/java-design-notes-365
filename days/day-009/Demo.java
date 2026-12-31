// Day 009: インターフェース — レシートの送り先を差し替える
import java.util.ArrayList;
import java.util.List;

public final class Demo {
    // 送り先の約束: 文面を受け取ることだけを決める
    interface ReceiptSink {
        void send(String text);
    }

    // 画面用: その場で表示する代わりに、受け取った文面を覚える
    static final class ScreenSink implements ReceiptSink {
        private final List<String> shown = new ArrayList<>();
        public void send(String text) { shown.add(text); }
        List<String> shown() { return List.copyOf(shown); }
    }

    // 記録用: 後で確認できるよう、受け取った文面を記録する
    static final class RecordSink implements ReceiptSink {
        private final List<String> recorded = new ArrayList<>();
        public void send(String text) { recorded.add(text); }
        List<String> recorded() { return List.copyOf(recorded); }
    }

    // 注文側は送り先の種類を知らない。約束だけを使う
    static void checkout(ReceiptSink sink, int totalYen) {
        if (totalYen < 0) throw new IllegalArgumentException("合計は負の値にできません");
        sink.send("合計 " + totalYen + "円");
    }

    static void check(boolean ok) {
        if (!ok) throw new AssertionError("予想と違う結果になりました");
    }

    public static void main(String[] args) {
        ScreenSink screen = new ScreenSink();
        RecordSink record = new RecordSink();

        checkout(screen, 1280);
        checkout(record, 1280);
        check(screen.shown().equals(List.of("合計 1280円")));
        check(record.recorded().equals(screen.shown()));
        System.out.println("画面用に届いた文面: 合計 1280円");
        System.out.println("記録用に届いた文面: 合計 1280円");
        System.out.println("送り先を替えても、注文側のコードは同じです");

        checkout(screen, 0);
        check(screen.shown().size() == 2);
        System.out.println("合計 0円のレシートも送れました");

        try {
            checkout(record, -1);
            throw new AssertionError("負の合計が受け付けられてしまいました");
        } catch (IllegalArgumentException expected) {
            check(record.recorded().size() == 1);
            System.out.println("合計 -1円は拒否され、記録は増えませんでした");
        }
        System.out.println("すべての確認に合格しました。");
    }
}
