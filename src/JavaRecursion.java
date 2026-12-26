// ফাইলের নাম: JavaRecursion.java
// টপিক: Java Recursion
//
// ==================== ব্যাখ্যা (Description) ====================
// 1. Recursion মানে একটা মেথড নিজেই নিজেকে ডাকে।
//    এই কৌশলে জটিল সমস্যাকে ভেঙে ছোট ও সহজ সমস্যায় পরিণত করা হয়।
//
// 2. উদাহরণ ১: 1 থেকে 10 পর্যন্ত যোগফল।
//    sum(10) = 10 + sum(9) = 10 + 9 + sum(8) = ... = 10 + 9 + ... + 1 + sum(0)
//    k এর মান 0 হলে মেথড নিজেকে ডাকে না, শুধু 0 ফেরত দেয়, তখনই থামে।
//
// 3. Halting Condition (থামার শর্ত):
//    লুপের যেমন infinite loop হয়, রিকার্সিভ মেথডের তেমন infinite recursion হয়,
//    অর্থাৎ মেথড কখনো নিজেকে ডাকা বন্ধ করে না।
//    তাই প্রতিটা রিকার্সিভ মেথডে একটা halting condition থাকতে হবে।
//    থামার শর্ত না থাকলে মেমোরি ভরে গিয়ে StackOverflowError আসে।
//
// 4. উদাহরণ ২: একটা পরিসরের যোগফল (start থেকে end)।
//    halting condition: end এর মান start এর চেয়ে বড় না থাকা।
//    sum(5, 10) = 5+6+7+8+9+10 = 45
//    নোট: দুটো মেথডের নাম একই (sum), parameter আলাদা,
//    এটা method overloading।
//
// 5. উদাহরণ ৩: রিকার্শন দিয়ে উল্টো গণনা (countdown)।
//    মেথড n - 1 দিয়ে নিজেকে ডাকে, যতক্ষণ না n এর মান 0 হয়।
//
// 6. উদাহরণ ৪: Factorial।
//    Factorial মানে একটা সংখ্যাকে তার নিচের সব সংখ্যা দিয়ে 1 পর্যন্ত গুণ করা।
//    5! = 5 x 4 x 3 x 2 x 1 = 120। সংজ্ঞা অনুযায়ী 0! ও 1।
//
// 7. রিকার্শনের দুটো অংশ:
//      Base case      -> কখন নিজেকে ডাকা বন্ধ হবে (থামার শর্ত)
//      Recursive case -> ছোট সমস্যা নিয়ে নিজেকে ডাকা
//    প্রতিবার ডাকার সময় সমস্যাটা ছোট হতে হবে (যেমন k - 1),
//    নইলে base case এ কখনো পৌঁছানো যাবে না।
// ================================================================

public class JavaRecursion {

    // ==================== মেথড ১: 1 থেকে k পর্যন্ত যোগফল ====================
    public static int sum(int k) {
        if (k > 0) {
            // k এর সাথে (k - 1 পর্যন্ত যোগফল) যোগ: নিজেকে ডাকা হলো
            return k + sum(k - 1);
        } else {
            // k = 0, এটাই halting condition, আর ডাকা হবে না
            return 0;
        }
    }

    // ==================== মেথড ২: start থেকে end পর্যন্ত যোগফল ====================
    // মেথড ১ এর সাথে নাম একই, parameter আলাদা (overloading)
    public static int sum(int start, int end) {
        if (end > start) {
            // end এর সাথে (start থেকে end - 1 পর্যন্ত যোগফল) যোগ
            return end + sum(start, end - 1);
        } else {
            // end আর start এর চেয়ে বড় নয়, halting condition
            return end;
        }
    }

    // ==================== মেথড ৩: উল্টো গণনা (countdown) ====================
    static void countdown(int n) {
        if (n > 0) {
            System.out.print(n + " "); // বর্তমান মান প্রিন্ট (নতুন লাইনে যায় না)
            countdown(n - 1);          // নিজেকে ডাকা, n এক ধাপ কমিয়ে
        }
        // n = 0 হলে কিছুই হয় না, মেথড থেমে যায়
    }

    // ==================== মেথড ৪: factorial ====================
    static int factorial(int n) {
        if (n > 1) {
            return n * factorial(n - 1); // n * (n - 1)!
        } else {
            return 1; // halting condition: 1! = 1 এবং 0! = 1
        }
    }

    public static void main(String[] args) {

        // ==================== উদাহরণ ১: 1 থেকে 10 পর্যন্ত যোগফল ====================
        int result1 = sum(10);
        System.out.println("1 থেকে 10 এর যোগফল: " + result1); // 55

        // ==================== উদাহরণ ২: 5 থেকে 10 পর্যন্ত যোগফল ====================
        int result2 = sum(5, 10);
        System.out.println("5 থেকে 10 এর যোগফল: " + result2); // 45

        // ==================== উদাহরণ ৩: countdown ====================
        System.out.print("Countdown: ");
        countdown(5); // প্রিন্ট করে: 5 4 3 2 1
        System.out.println(); // লাইন শেষ করতে নতুন লাইনে যাওয়া

        // ==================== উদাহরণ ৪: factorial ====================
        System.out.println("Factorial of 5 is " + factorial(5)); // 120
    }
}