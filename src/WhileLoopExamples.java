// ফাইলের নাম: WhileLoopExamples.java
// টপিক: Java While Loop - Real-Life Examples
//
// ==================== ব্যাখ্যা (Description) ====================
// 1. এই ফাইলে while লুপের দুটো বাস্তব উদাহরণ আছে।
//
// 2. উদাহরণ ১: উল্টো গণনা (countdown)
//    countdown এর মান প্রতিবার 1 কমে (3 -> 2 -> 1 -> 0)।
//    মান 0 হলে countdown > 0 শর্ত মিথ্যা হয়, লুপ শেষ হয়।
//    লুপের বাইরের লাইন লুপ শেষ হওয়ার পর একবারই চলে।
//
// 3. উদাহরণ ২: Yatzy খেলা (while লুপ + if else)
//    Yatzy একটা ডাইস (ছক্কা) খেলা।
//    নিয়ম: ডাইসের সংখ্যা 6 হলে "Yatzy!" প্রিন্ট হবে, নইলে "No Yatzy."।
//      - while লুপ dice কে 1 থেকে 6 পর্যন্ত বারবার চালায়।
//      - if else প্রতিবার সিদ্ধান্ত নেয় কোন লেখা প্রিন্ট হবে।
//      - dice = dice + 1 লাইনটা না থাকলে dice কখনো বাড়ত না,
//        ফলে লুপ কখনো শেষ হতো না (infinite loop)।
//      - dice = dice + 1 আর dice++ একই কাজ করে।
// ================================================================

public class WhileLoopExamples {
    public static void main(String[] args) {

        // ==================== উদাহরণ ১: উল্টো গণনা (Countdown) ====================
        int countdown = 3; // 3 থেকে শুরু

        // countdown > 0 সত্য থাকা পর্যন্ত লুপ চলবে
        while (countdown > 0) {
            System.out.println(countdown); // বর্তমান মান প্রিন্ট
            countdown--;                   // মান 1 কমানো: 3 -> 2 -> 1 -> 0
        }

        // এই লাইনটা লুপের বাইরে, তাই লুপ শেষ হওয়ার পর একবারই চলবে
        System.out.println("Happy New Year!!");

        // ==================== উদাহরণ ২: Yatzy খেলা (while + if else) ====================
        // ডাইসের সংখ্যা 6 হলে "Yatzy!" প্রিন্ট হবে
        int dice = 1; // ডাইস 1 থেকে শুরু

        // dice <= 6 সত্য থাকা পর্যন্ত লুপ চলবে (1, 2, 3, 4, 5, 6)
        while (dice <= 6) {

            if (dice < 6) {
                // dice 1 থেকে 5 হলে এই ব্লক চলবে
                System.out.println("No Yatzy.");
            } else {
                // dice 6 হলে (অর্থাৎ dice < 6 মিথ্যা) else ব্লক চলবে
                System.out.println("Yatzy!");
            }

            dice = dice + 1; // dice এর মান 1 বাড়ানো (dice++ এর সমান)
        }
        // dice 7 হলে dice <= 6 মিথ্যা হয়, লুপ শেষ
    }
}