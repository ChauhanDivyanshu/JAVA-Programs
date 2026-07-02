//How to Reverse a String:--

//Using a StringBuilder 
String string = "Hello";
String reversedString = new StringBuilder(string).reverse().toString();
System.out.println(reversedString);

//Using a Loop
String reversedString = "";
for (int i = String.length() - 1; i >= 0; i--){
    reversedSdtring += string.charAt(i);
}
System.out.println(reversedString);
