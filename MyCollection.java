
import java.util.HashMap;
import java.util.Map;

// public class MyCollection {
//     public static void main(String[] args) {
//         // Collection<Integer> Nums = new ArrayList<Integer>();
//         //  To get the index of the values we can use the List:
//         List<Integer> Nums = new ArrayList<Integer>();
//         Nums.add(10);
//         Nums.add(15);
//         Nums.add(25);
//         Nums.add(21);
//         System.out.println(Nums.get(1));
//         for (int n : Nums) {
//             System.out.println(n);
//         }
//     }
// };
// public class MyCollection {
//     public static void main(String[] args) {
//         Set<Integer> Numbers = new HashSet<Integer>();
//         Numbers.add(25);
//         Numbers.add(26);
//         Numbers.add(21);
//         Numbers.add(125);
//         Numbers.add(85);
//         Numbers.add(25);
//         for (int N : Numbers) {
//             System.out.println(N);
//         }
//     }
// }
// public class MyCollection {
//     public static void main(String[] args) {
//         Set<Integer> Numbers = new TreeSet<Integer>();
//         Numbers.add(25);
//         Numbers.add(26);
//         Numbers.add(21);
//         Numbers.add(125);
//         Numbers.add(85);
//         Numbers.add(25);
//         // for (int N : Numbers) {
//         //     System.out.println(N);
//         // }
//         // You can use the Iterator to print the values
//         Iterator<Integer> values = Numbers.iterator();
//         System.out.println(values.next());
//         while (values.hasNext()) {
//             System.out.println(values.next());
//         }
//     }
// }
public class MyCollection {

    public static void main(String[] args) {
        Map<String, Integer> MyMarks = new HashMap<>();
        MyMarks.put("Maths", 25);
        MyMarks.put("Science", 26);
        MyMarks.put("Social", 27);
        MyMarks.put("Maths", 48);

        System.out.println(MyMarks);

        System.out.println(MyMarks.get("Social"));

        System.out.println(MyMarks.keySet());

        for (String KEYNAME : MyMarks.keySet()) {
            System.out.println(KEYNAME + " " + MyMarks.get(KEYNAME));
        }
    }
}
