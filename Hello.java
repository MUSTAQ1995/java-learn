class Hello 
{
    public static void  main(String args[])
    {
    //     int num2 = 10;
    //     int num1 = 11;
    //     int resule = +num2 + num1;
    //     short myShort = 7454;

    //     long myLong = 415l;
    //     byte myByte = 45;
       
    //    char myChar = 'a';
    //    float myFloat = 732.5f;

    //    boolean myBool = false;

   // converting from one form of number to another

//    byte myByte = 121;
//    int a = 128;
//    int mya = 12;

//    myByte = a this will not gone a work, where as reverse will work a = myBite, because the a is intiger and it has a bigger range, compare to byte,
// if the int number is less than the byte range then also it will not going to convert beacuse its int, but still we can to as explicite  intiger to byte and this method is called casting.

//  byte myBite = (byte)mya;
// System.out.println(myBite);

// float myFloat = 5.5f;
// int x= (int)myFloat;
// // in this method we will loose the decimal value, the value after the "."
// byte myBite = (byte)myFloat;
// System.out.println(myBite);

// int a = 200; 
// byte k = (byte)a;
// if the intiget number is greater then the range of the byte then its divides the initger with its range and 
// reminder will be the converted number, when you trying to convert from int to byte.
// a++;
// ++a;
 // what is the difference between post and pre incrments:
//  int result1 = a++;
  // here it first fetch the value then increment where as in pre incrment first increment then fetch the value
//  int result2 = ++a;

// System.out.println(result1);
// System.out.println(result2);

// IF else if
// int x = 30;
// int y = 35;
// int z = 25;

// if(x>y && x>z)
//     System.out.println(x);
// else if(y>x && y>z)
//     System.out.println(y);
// else 
// System.out.println(z);

// Switch case in Java:

// int n=8;

// switch(n){
//     case 1 :
//         System.out.println("Monday");
//         break;
//     case 2 :
//         System.out.println("Tuesday");
//         break;
//     case 3 :
//         System.out.println("Wednesday");
//         break;
//     case 4 :
//         System.out.println("Thursday");
//         break;
//     case 5 :
//         System.out.println("Friday");
//         break;
//     case 6 :
//         System.out.println("Satday");
//         break;
//     case 7 :
//         System.out.println("Sunday");
//         break;
//     default :
//         System.out.println("Enter Proper Number");
// }

// Update Switch :

// String Day = "Monday";

// switch (Day) {
//     case "Saturday", "Sunday":
//         System.out.println("6am Time");
//         break;
//     case "Monday":
//         System.out.println("8am Time");
//         break;
//     default :
//         System.out.println("There will be no time");
// }
// with arrow 
// switch (Day) {
//     case "Saturday", "Sunday" -> System.out.println("6am Time");

//     case "Monday" -> System.out.println("8am Time");

//     default -> System.out.println("There will be no time");
// }

// Switch as a expression, it will returns the value:
String Day = "Thursday";
String Result = "";

// switch (Day) {
//     case "Sunday", "SaturDay" -> Result = "At 6am";
//     case "Moday", "Tuesday" -> Result = "At 7am";
//     case "Wednesday", "Thursday", "Friday" -> Result = "At 8am";
//     default  -> Result = "At any time";
// }

// Result = switch (Day) {
//     case "Sunday", "SaturDay" -> "At 6am";
//     case "Moday", "Tuesday" -> "At 7am";
//     case "Wednesday", "Thursday", "Friday" -> "At 8am";
//     default  -> "At any time";
// };

Result = switch (Day) {
    case "Sunday", "SaturDay": yield "At 6am";
    case "Moday", "Tuesday": yield "At 7am";
    case "Wednesday", "Thursday", "Friday": yield "At 8am";
    default : yield "At any time";
};
System.out.println(Result);
    }
}