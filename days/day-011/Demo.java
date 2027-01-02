// Day 011: 継承 — すべての飲み物は温められるか
import java.util.List;

public final class Demo {
    // 壊れた継承: 親が「温められる」と約束したため、冷たい飲み物も例外で逃げるしかない
    static class HotDrink {
        private int temperatureC;
        HotDrink(int temperatureC) { this.temperatureC = temperatureC; }
        int temperatureC() { return temperatureC; }
        void heat(int degrees) { temperatureC += degrees; }
    }
    static final class BrokenIcedTea extends HotDrink {
        BrokenIcedTea() { super(5); }
        @Override void heat(int degrees) {
            throw new UnsupportedOperationException("冷たい飲み物は温められません");
        }
    }

    // 直した設計: 温める能力だけを別の型にする
    interface Heatable {
        int temperatureC();
        void heat(int degrees);
    }
    static final class Coffee implements Heatable {
        private int temperatureC = 20;
        public int temperatureC() { return temperatureC; }
        public void heat(int degrees) {
            if (degrees <= 0) throw new IllegalArgumentException("温める温度は正の値でなければなりません");
            if (temperatureC + degrees > 100) throw new IllegalArgumentException("100℃を超えて温められません");
            temperatureC += degrees;
        }
    }
    // 冷たいお茶は Heatable を実装しない。温める入口そのものがない
    record IcedTea(int temperatureC) {}

    static void check(boolean ok) {
        if (!ok) throw new AssertionError("予想と違う結果になりました");
    }

    public static void main(String[] args) {
        BrokenIcedTea broken = new BrokenIcedTea();
        try {
            broken.heat(60);
            throw new AssertionError("冷たい飲み物が温められてしまいました");
        } catch (UnsupportedOperationException expected) {
            System.out.println("継承した冷たいお茶を温めようとすると: 例外（5℃のまま）");
        }
        check(broken.temperatureC() == 5);

        Coffee coffee = new Coffee();
        IcedTea icedTea = new IcedTea(5);
        long heatableCount = List.of(coffee, icedTea).stream()
                .filter(drink -> drink instanceof Heatable).count();
        check(heatableCount == 1);
        System.out.println("飲み物2つのうち温められるもの: " + heatableCount + "つ");

        coffee.heat(60);
        check(coffee.temperatureC() == 80);
        System.out.println("コーヒーを60℃温めると: 20℃ → " + coffee.temperatureC() + "℃");
        System.out.println("冷たいお茶は: " + icedTea.temperatureC() + "℃のまま（温める入口がありません）");

        try {
            coffee.heat(30);
            throw new AssertionError("100℃を超えて温められてしまいました");
        } catch (IllegalArgumentException expected) {
            System.out.println("80℃から30℃足そうとすると: 拒否され80℃のまま");
        }
        check(coffee.temperatureC() == 80);
        System.out.println("すべての確認に合格しました。");
    }
}
