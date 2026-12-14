// ফাইলের নাম: ForEachLoop.java
// টপিক: Java For-Each Loop
//
// ==================== ব্যাখ্যা (Description) ====================
// 1. for-each লুপ শুধু array (বা অন্য ডেটা স্ট্রাকচারের)
//    প্রতিটা উপাদান (element) এক এক করে ঘুরে দেখার জন্য ব্যবহার হয়।
//
// 2. Array হলো একটা ভ্যারিয়েবলে অনেকগুলো মান একসাথে রাখার উপায়।
//    (Array নিয়ে বিস্তারিত পরের চ্যাপ্টারে শিখবে, এখন না বুঝলেও সমস্যা নেই)
//
// 3. নিয়ম (syntax):
//      for (type variableName : arrayName) {
//        // কোড ব্লক
//      }
//    : চিহ্নকে পড়া যায় "এর প্রতিটা উপাদানের জন্য"।
//    যেমন: for (String car : cars) মানে "cars এর প্রতিটা car এর জন্য"।
//
// 4. সাধারণ for লুপের চেয়ে সুবিধা:
//    for-each সহজ ও পড়তে সুবিধাজনক, কারণ এতে counter লাগে না
//    (যেমন i < array.length), তাই গণনায় ভুল হওয়ার সুযোগ কম।
//
// 5. variableName এর টাইপ array এর উপাদানের টাইপের সাথে মিলতে হবে।
//    String[] এর জন্য String, int[] এর জন্য int।
// ================================================================

public class ForEachLoop {
    public static void main(String[] args) {

        // ==================== উদাহরণ ১: গাড়ির নামের array ====================
        // String[] মানে String টাইপের একটা array
        String[] cars = {"Volvo", "BMW", "Ford", "Mazda"};

        // cars এর প্রতিটা উপাদান একে একে car ভ্যারিয়েবলে আসবে
        for (String car : cars) {
            System.out.println(car);
        }
        // আউটপুট: Volvo BMW Ford Mazda (প্রতিটা আলাদা লাইনে)

        // ==================== উদাহরণ ২: সংখ্যার array ====================
        // int[] মানে int টাইপের একটা array
        int[] numbers = {10, 20, 30, 40};

        // numbers এর প্রতিটা উপাদান একে একে num ভ্যারিয়েবলে আসবে
        for (int num : numbers) {
            System.out.println(num);
        }
        // আউটপুট: 10 20 30 40 (প্রতিটা আলাদা লাইনে)
    }
}