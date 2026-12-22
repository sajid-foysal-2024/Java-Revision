// ফাইলের নাম: MethodParameters.java
// টপিক: Java Method Parameters
//
// ==================== ব্যাখ্যা (Description) ====================
// 1. মেথডে তথ্য পাঠানো যায় parameter হিসেবে।
//    Parameter মেথডের ভেতরে ভ্যারিয়েবলের মতো কাজ করে।
//
// 2. Parameter মেথডের নামের পরে, বন্ধনী () এর ভেতরে লিখতে হয়।
//    যত খুশি parameter রাখা যায়, শুধু কমা (,) দিয়ে আলাদা করতে হয়।
//
// 3. উদাহরণ ১: একটা String parameter (fname) নেওয়া মেথড।
//    ডাকার সময় একটা প্রথম নাম পাঠালে সেটা মেথডের ভেতরে
//    ব্যবহার হয়ে পুরো নাম প্রিন্ট করে।
//
// 4. Parameter বনাম Argument:
//      Parameter -> মেথড বানানোর সময় বন্ধনীর ভেতরের ভ্যারিয়েবল (fname)
//      Argument  -> মেথড ডাকার সময় যে আসল মান পাঠানো হয় ("Liam", "Jenny", "Anja")
//    উপমা: parameter হলো ফর্মের ফাঁকা ঘর, argument হলো সেই ঘরে যা লিখে দাও।
//
// 5. উদাহরণ ২: একাধিক parameter (fname ও age)।
//
// 6. একাধিক parameter এর দুটো নিয়ম:
//      (ক) সংখ্যা সমান হতে হবে:
//          মেথড যতগুলো parameter চায়, ডাকার সময় ঠিক ততগুলো argument দিতে হবে।
//      (খ) ক্রম একই হতে হবে:
//          argument গুলো parameter এর একই ক্রমে দিতে হবে।
//          এখানে আগে String, পরে int। উল্টো করলে টাইপ না মেলায় error আসে।
// ================================================================

public class MethodParameters {

    // ==================== মেথড ১: একটা parameter ====================
    // fname হলো parameter (String টাইপ)
    static void printName(String fname) {
        System.out.println(fname + " Refsnes");
    }

    // ==================== মেথড ২: দুটো parameter ====================
    // fname (String) ও age (int), কমা দিয়ে আলাদা
    static void printNameAndAge(String fname, int age) {
        System.out.println(fname + " is " + age);
    }

    public static void main(String[] args) {

        // ==================== উদাহরণ ১: একটা argument পাঠানো ====================
        // "Liam", "Jenny", "Anja" হলো argument
        System.out.println("--- একটা parameter ---");
        printName("Liam");
        printName("Jenny");
        printName("Anja");

        // ==================== উদাহরণ ২: একাধিক argument পাঠানো ====================
        // argument এর সংখ্যা ও ক্রম parameter এর সাথে মিলতে হবে (আগে String, পরে int)
        System.out.println("--- দুটো parameter ---");
        printNameAndAge("Liam", 5);
        printNameAndAge("Jenny", 8);
        printNameAndAge("Anja", 31);

        // ==================== ভুলের নমুনা (কমেন্ট করা) ====================
        // নিচের লাইনগুলো চালু করলে compile error আসবে।

        // ক্রম উল্টো, int আগে String পরে, টাইপ মেলে না:
        // printNameAndAge(5, "Liam");

        // argument কম, দুটো লাগে কিন্তু একটা দেওয়া হয়েছে:
        // printNameAndAge("Liam");
    }
}