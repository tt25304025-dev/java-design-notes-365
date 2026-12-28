# Day 006 — 同一性と等価性

昨日は、カプセル化で状態を守りました。今日は比べ方です。どちらも150 mLのコップが2つあったら、それは「同じ」でしょうか。

## 予想する

`Cup a = new Cup(150);` と `Cup b = new Cup(150);` を作ります。`a == b` と `a.equals(b)` はそれぞれ何になるでしょうか。次に、値そのものを表す `record Volume(int ml)` で同じことを試します。

![AとBはどちらも150 mLでも別のコップで、Volume(150)同士はequalsで等しくなる。](media/day-006-ja.jpg)

[アニメーションで見る](media/day-006-ja.webp) · [Javaのソースコード](Demo.java)

## 実行する

このフォルダで、JDK 17以降を使って次を実行します。

```sh
javac --release 17 -encoding UTF-8 -d out Demo.java
java -cp out Demo
```

実行結果

```text
A と B: どちらも 150 mL、でも別のコップです
a == b は false、a.equals(b) も false です
a == c は true です（同じコップを指しています）
Volume(150) 同士: 別のオブジェクトでも equals は true です
Volume(-1) は拒否されました
すべての確認に合格しました。
```

## なぜ結果が違うのか

`==` は「同じオブジェクトを指しているか」を比べます。AとBは量が同じでも別のコップなので `false` です。`c = a` としたときだけ、同じコップを指すので `true` になります。

`equals` の意味は型が決めます。普通のクラスでは、初期状態では `==` と同じく同一性で比べます。一方 `record` は中身の値で比べる `equals` を自動で用意するので、`Volume(150)` 同士は等しくなります。

「同じ量」と「同じコップ」は別の問いです。どちらを聞きたいかで、比べ方が変わります。

## 境界とトレードオフ

負の水量 `Volume(-1)` は例外で拒否されます。値の型でも、作る入口でルールを守れます。

`equals` を自分で書くときは `hashCode` との約束も守る必要があります。その話は後の回で扱います。まず今日は、同一性と等価性を分けて考えることが目的です。

## 試してみる

Aに50 mL足したら、BとCはそれぞれいくつになるでしょうか。次に `Volume` に足し算のメソッドを足すなら、元の値は変わるべきでしょうか。

## 参考資料

- [Dev.java — レコード](https://dev.java/learn/language/records/)
- [Java言語仕様17 第15.21節 — 等価演算子](https://docs.oracle.com/javase/specs/jls/se17/html/jls-15.html#jls-15.21)
