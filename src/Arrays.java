// ফাইলের নাম: Arrays.java
// টপিক: Java Arrays
//
// ==================== ব্যাখ্যা (Description) ====================
// 1. Array দিয়ে একটা ভ্যারিয়েবলে অনেকগুলো মান একসাথে রাখা যায়।
//    প্রতিটা মানের জন্য আলাদা ভ্যারিয়েবল বানাতে হয় না।
//
// 2. Array declare করা: টাইপের পরে বর্গ বন্ধনী [ ] দিতে হয়।
//      String[] cars;
//
// 3. মান বসানো: কমা দিয়ে আলাদা করে কোঁকড়া বন্ধনী { } এর ভেতরে লিখতে হয়।
//      String[] cars = {"Volvo", "BMW", "Ford", "Mazda"};
//      int[] myNum = {10, 20, 30, 40};   (সংখ্যার array)
//
// 4. উপাদান (element) পড়া: index নম্বর দিয়ে।
//      Index গোনা শুরু হয় 0 থেকে।
//      [0] = প্রথম উপাদান, [1] = দ্বিতীয়, [2] = তৃতীয়, ...
//      Array কে নম্বর দেওয়া বাক্সের মতো ভাবা যায়:
//          Index 0 -> Volvo
//          Index 1 -> BMW
//          Index 2 -> Ford
//          Index 3 -> Mazda
//
// 5. উপাদান বদলানো: index নম্বর দিয়ে নতুন মান বসাতে হয়।
//      cars[0] = "Opel";
//
// 6. Array এর দৈর্ঘ্য: length প্রপার্টি দিয়ে কয়টা উপাদান আছে জানা যায়।
//      cars.length
//    সতর্কতা: array তে length এর পরে বন্ধনী নেই। (String এ length() তে বন্ধনী আছে)
//
// 7. new কিওয়ার্ড দিয়ে array বানানোর নিয়ম:
//      (ক) আকার দিয়ে ফাঁকা array, পরে মান বসানো:
//            String[] cars = new String[4];
//      (খ) আকার না দিয়ে, একসাথে মান দিয়ে:
//            String[] cars = new String[] {"Volvo", "BMW", "Ford", "Mazda"};
//      (গ) শর্টকাট (সবচেয়ে প্রচলিত), মান আগে থেকে জানা থাকলে new লাগে না:
//            String[] cars = {"Volvo", "BMW", "Ford", "Mazda"};
//
// 8. ভুল নিয়ম: new String[4] {"Volvo", ...} লেখা যায় না।
//    new দিয়ে হয় আকার দাও (new String[4]), নয়তো মান দাও (new String[] {...})।
//    দুটো একসাথে নয়।
//
// 9. টিপ: মান শুরুতেই জানা থাকলে শর্টকাট ব্যবহার করো।
//    ফাঁকা array বানিয়ে পরে ভরতে চাইলে আকারসহ new ব্যবহার করো।
// ================================================================

public class Arrays {
    public static void main(String[] args) {

        // ==================== উদাহরণ ১: Array বানানো ও index দিয়ে পড়া ====================
        String[] cars = {"Volvo", "BMW", "Ford", "Mazda"};
        System.out.println(cars[0]); // প্রথম উপাদান। আউটপুট: Volvo

        // সংখ্যার array
        int[] myNum = {10, 20, 30, 40};
        System.out.println(myNum[0]); // প্রথম উপাদান। আউটপুট: 10

        // সব উপাদান ও তাদের index একসাথে দেখা (for-each এর বদলে সাধারণ for লুপ,
        // কারণ এতে index (i) পাওয়া যায়)
        for (int i = 0; i < cars.length; i++) {
            System.out.println("Index " + i + " -> " + cars[i]);
        }

        // ==================== উদাহরণ ২: উপাদান বদলানো ====================
        String[] cars2 = {"Volvo", "BMW", "Ford", "Mazda"};
        cars2[0] = "Opel"; // index 0 এর মান বদলে গেল
        System.out.println(cars2[0]); // এখন Volvo এর বদলে Opel। আউটপুট: Opel

        // ==================== উদাহরণ ৩: Array এর দৈর্ঘ্য ====================
        String[] cars3 = {"Volvo", "BMW", "Ford", "Mazda"};
        System.out.println(cars3.length); // কয়টা উপাদান আছে। আউটপুট: 4

        // ==================== উদাহরণ ৪: new দিয়ে আকারসহ ফাঁকা array ====================
        String[] cars4 = new String[4]; // 4টা ফাঁকা জায়গা (আকার 4)

        // পরে একে একে মান বসানো হলো
        cars4[0] = "Volvo";
        cars4[1] = "BMW";
        cars4[2] = "Ford";
        cars4[3] = "Mazda";

        System.out.println(cars4[0]); // আউটপুট: Volvo

        // ==================== উদাহরণ ৫: new দিয়ে মানসহ array (আকার না দিয়ে) ====================
        String[] cars5 = new String[] {"Volvo", "BMW", "Ford", "Mazda"};
        System.out.println(cars5[1]); // index 1 হলো দ্বিতীয় উপাদান। আউটপুট: BMW

        // ==================== উদাহরণ ৬: শর্টকাট (সবচেয়ে প্রচলিত) ====================
        // উদাহরণ ৫ আর এটা একই array বানায়
        String[] cars6 = {"Volvo", "BMW", "Ford", "Mazda"};
        System.out.println(cars6[1]); // আউটপুট: BMW

        // ==================== ভুল নিয়মের নমুনা (কমেন্ট করা) ====================
        // নিচের লাইন চালু করলে compile error আসবে,
        // কারণ new এর সাথে আকার (4) এবং মান ({...}) একসাথে দেওয়া যায় না।
        // String[] wrong = new String[4] {"Volvo", "BMW", "Ford", "Mazda"};
    }
}