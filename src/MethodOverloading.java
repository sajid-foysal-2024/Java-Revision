// ফাইলের নাম: MethodOverloading.java
// টপিক: Java Method Overloading
//
// ==================== ব্যাখ্যা (Description) ====================
// 1. Method overloading মানে একই নামে একাধিক মেথড রাখা,
//    শর্ত হলো তাদের parameter আলাদা হতে হবে।
//    উদাহরণ:
//      int myMethod(int x)
//      float myMethod(float x)
//      double myMethod(double x, double y)
//
// 2. সমস্যা (overloading ছাড়া):
//    int আর double যোগ করার জন্য আলাদা নামের দুটো মেথড বানাতে হয়
//    (plusMethodInt, plusMethodDouble)। দুটোর কাজ একই, তবুও দুটো নাম
//    মনে রাখতে হয়।
//
// 3. সমাধান (overloading):
//    একই কাজের জন্য একটাই নাম plusMethod রেখে parameter আলাদা করা হয়।
//
// 4. Java কীভাবে বোঝে কোনটা ডাকতে হবে?
//    তুমি যে argument পাঠাও, তার টাইপ দেখে:
//      plusMethod(8, 5)       -> দুটোই int, তাই int সংস্করণ চলে
//      plusMethod(4.3, 6.26)  -> দুটোই double, তাই double সংস্করণ চলে
//
// 5. নিয়ম: একই নামের একাধিক মেথড থাকতে পারে,
//    যতক্ষণ parameter এর সংখ্যা এবং/অথবা টাইপ আলাদা হয়।
//
// 6. সতর্কতা: শুধু return টাইপ আলাদা হলে overloading হয় না।
//    যেমন int test(int x) আর double test(int x) একসাথে রাখা যায় না,
//    কারণ parameter একই। Java ডাকার সময় argument দেখে বেছে নেয়,
//    return টাইপ দেখে নয়।
// ================================================================

public class MethodOverloading {

    // ==================== overloading ছাড়া: আলাদা আলাদা নাম ====================
    // int যোগ করার মেথড
    static int plusMethodInt(int x, int y) {
        return x + y;
    }

    // double যোগ করার মেথড (কাজ একই, শুধু টাইপ আলাদা বলে আলাদা নাম দিতে হলো)
    static double plusMethodDouble(double x, double y) {
        return x + y;
    }

    // ==================== overloading সহ: একই নাম plusMethod ====================
    // সংস্করণ ১: দুটো int parameter
    static int plusMethod(int x, int y) {
        return x + y;
    }

    // সংস্করণ ২: দুটো double parameter (নাম একই, parameter এর টাইপ আলাদা)
    static double plusMethod(double x, double y) {
        return x + y;
    }

    public static void main(String[] args) {

        // ==================== উদাহরণ ১: overloading ছাড়া (দুটো আলাদা নাম) ====================
        System.out.println("--- overloading ছাড়া ---");
        int myNum1 = plusMethodInt(8, 5);
        double myNum2 = plusMethodDouble(4.3, 6.26);
        System.out.println("int: " + myNum1);
        System.out.println("double: " + myNum2);

        // ==================== উদাহরণ ২: overloading সহ (একটাই নাম) ====================
        // argument এর টাইপ দেখে Java নিজেই ঠিক সংস্করণ বেছে নেয়
        System.out.println("--- overloading সহ ---");
        int num1 = plusMethod(8, 5);         // দুটোই int, তাই int সংস্করণ চলবে
        double num2 = plusMethod(4.3, 6.26); // দুটোই double, তাই double সংস্করণ চলবে
        System.out.println("int: " + num1);
        System.out.println("double: " + num2);
    }
}