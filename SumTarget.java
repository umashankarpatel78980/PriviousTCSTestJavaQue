import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;

public class SumTarget {
  public static void main(String args[]) {

    // int arr[]={3,4,-7,1,3,3,1,-4};
    // int target=7;
    // for(int i=0;i<arr.length-1;i++){
    // int sum = 0;
    // for(int j=i;j<arr.length;j++){
    // sum+=arr[j];
    // if(sum==target){
    // System.out.println(i+","+j);
    // }
    // }
    // }

    // int n=4, m=9;
    // int sum=0;
    // for(int i=n;i<=m;i++){
    // sum+=i*i*i;
    // }
    // System.out.println(sum);

    // int input=10;
    // int n=1;
    // int sum=0 ;
    // while(n<=input){
    // sum+=input*n;
    // n++;
    // }
    // System.out.println(sum);

    // int arr[]={2,4,7,1,6,3};
    // int k=3;
    // ArrayList<Integer> result = new ArrayList<>();
    // for(int i=0;i<arr.length-2;i++){
    // int max=arr[i];
    // for(int j=i;j<i+k;j++){
    // if(max<arr[j]){
    // max=arr[j];
    // }
    // }
    // result.add(max);
    // }
    // System.out.println(result);

    // int first=0,second=1,Input=5,next=0,sum=0;
    // ArrayList <Integer> a=new ArrayList<>();
    // a.add(first);
    // a.add(second);
    // sum=first+second;
    // for(int i=0;i<Input-2;i++){
    // if(sum>next){
    // next=first+second;
    // sum=sum+next;
    // a.add(next);
    // first=second;
    // second=next;
    // }
    // }
    // System.out.println(sum+"=>"+a);

    /*
     * in the database there are n student. the field of the table are name , age ,
     * grade,
     * your task is to return the students name who are greter than 20 years old &
     * calculate
     * the average of grads using ascii value of female candidates,
     * AAA 21 A female
     * BBB 22 B male
     * CCC 24 C female
     */
    // Scanner sc = new Scanner(System.in);
    // int n = 3; // You can make this dynamic
    // List<String> namesOver20 = new ArrayList<>();
    // int gradeSum = 0;
    // int femaleCount = 0;
    // for (int i = 0; i < n; i++) {
    // String name = sc.next();
    // int age = sc.nextInt();
    // String grade = sc.next();
    // String gender = sc.next();
    // if (age > 20) {
    // namesOver20.add(name);
    // }
    // if (gender.equalsIgnoreCase("female")) {
    // gradeSum += grade.charAt(0); // ASCII value of grade character
    // femaleCount++;
    // }
    // }
    // double avg = (femaleCount > 0) ? (gradeSum * 1.0 / femaleCount) : 0;
    // System.out.println("Names: " + namesOver20);
    // System.out.println("Average ASCII (female grades): " + (int)avg);

    // int arr[] = { 3, 2, 3, 3 };
    // HashSet<Integer> a = new HashSet<>();
    // for (int i = 0; i < arr.length; i++) {
    // int count = 1;
    // if (!a.contains(arr[i])) {
    // for (int j = i + 1; j < arr.length; j++) {
    // if (arr[i] == arr[j]) {
    // count++;
    // }
    // }
    // if (count > (arr.length / 3)) {
    // a.add(arr[i]);
    // }
    // }
    // }
    // System.out.println(a);

    // ArrayList <Integer> arr=new ArrayList<>();
    // String input="uma36shan5kar";
    // for(char c:input.toCharArray()){
    // if(Character.isDigit(c)){
    // int num =Character.getNumericValue(c);
    // arr.add(num);
    // }
    // }
    // System.out.println(arr);

    // int input = 236;
    // int num = 9;
    // if (num >= 100 && num <= 999) {
    // if (input % num == 0) {
    // System.out.println("Number " + input + " is divisible by " + num);
    // } else {
    // System.out.println("Number " + input + " is not divisible by " + num);
    // }
    // }

    // int arr[]={-3,-5,1,6,-7,8,11};
    // int max=0;
    // for(int i=0;i<arr.length-1;i++){
    // for(int j=i+1;j<arr.length;j++){
    // if(arr[i]<arr[j]){
    // int diffrent=arr[j]-arr[i];
    // if(max<diffrent){
    // max=diffrent;
    // }
    // }
    // }
    // }
    // System.out.println(max);

    // int arr[] = {2, 2, 4, 3, 4, 2, 2, 8, 3, 3 };
    // ArrayList<Integer> pair = new ArrayList<>();
    // HashSet<Integer> shoes = new HashSet<>();
    // for (int i = 0; i < arr.length; i++) {
    // if (!shoes.contains(arr[i])){ // skip if already counted
    // int count = 1;
    // for (int j = i + 1; j < arr.length; j++) {
    // if (arr[i] == arr[j]) {
    // count++;
    // }
    // }
    // int loop = count / 2;
    // for (int k = 0; k < loop; k++) {
    // pair.add(arr[i]);
    // }
    // shoes.add(arr[i]); // mark as counted
    // }
    // }
    // System.out.println(pair);

    // int n=5;
    // int employee=3;
    // int arr[]={3,-2,-8,4,1};
    // int maxmulti=0,multi=1;
    // for(int i=0;i<arr.length-employee;i++){
    // multi=1;
    // for(int j=i;j<i+employee;j++){
    // multi=multi*arr[j];
    // }
    // if(maxmulti< multi){
    // maxmulti=multi;
    // }
    // }
    // System.out.println(maxmulti);

    // int arr[] = { 3, 6, 3, 7, 6, 3, 7 };
    // for (int i = 0; i < arr.length - 1; i++) {
    // for (int j = i + 1; j < arr.length; j++) {
    // if (arr[i] > arr[j]) {
    // int temp = arr[i];
    // arr[i] = arr[j];
    // arr[j] = temp;
    // }
    // }
    // }
    // for (int i = 0; i < arr.length; i++) {
    // System.out.print(arr[i] + " ");
    // }

    // int[] arr = { 3, 6, 3, 7, 6, 3, 7 };
    // int low = 0, mid = 0, high = arr.length - 1;
    // while (mid <= high) {
    // if (arr[mid] == 3) { // Red
    // int temp = arr[low];
    // arr[low] = arr[mid];
    // arr[mid] = temp;
    // low++;
    // mid++;
    // } else if (arr[mid] == 6) { // White
    // mid++;
    // } else if (arr[mid] == 7) { // Blue
    // int temp = arr[mid];
    // arr[mid] = arr[high];
    // arr[high] = temp;
    // high--;
    // }
    // }
    // for (int i = 0; i < arr.length; i++) {
    // System.out.print(arr[i] + " ");
    // }

    // int arr[]={1,2,3};
    // int input=3;
    // int totalSum=0,sum=0;
    // totalSum=((input+1)*(input+1+1))/2;
    // for(int i=0;i<arr.length;i++){
    // sum=sum+arr[i];
    // }
    // System.out.println("missing element is :"+(totalSum-sum));

    // int startingValue=20;
    // int endingValue=25;
    // for(int i=startingValue;i<=endingValue;i++){
    // // while(startingValue!=endingValue){
    // int count=0;
    // for(int j=2;j<i;j++){
    // if(i%j==0){
    // count++;
    // }
    // }
    // if(count==0){
    // System.out.println("number is prime:"+startingValue);
    // }
    // }

    // int x=13;
    // int y=3;
    // int minDiv=(x/y)*3;
    // int maxDiv=(minDiv+y);
    // int nearestValue = (x-minDiv <= maxDiv-x) ? minDiv : maxDiv;
    // System.out.println("result : "+nearestValue);

    // String password = "Abc@12345";
    // if (password.length() > 8 &&
    // password.matches(".*[A-Z].*") &&
    // password.matches(".*[a-z].*") &&
    // password.matches(".*[0-9].*") &&
    // password.matches(".*[@#].*")) {
    // StringBuilder updated = new StringBuilder();
    // for (char ch : password.toCharArray()) {
    // if (ch == '@')
    // updated.append('#');
    // else if (ch == '#')
    // updated.append('@');
    // else
    // updated.append((char) (ch + 2));
    // }
    // System.out.println("Updated password: " + updated);
    // } else {
    // System.out.println("Invalid password");
    // }

    // int arr[] = { 3, 4 ,15, 3,5 };
    // // ArrayList a = new ArrayList<>();
    // for (int i : arr) {
    // if (i % 3 == 0 && i % 5 == 0) {
    // System.out.print("ThreeFive "); // a.add("ThreeFive");
    // } else if (i % 3 == 0) {
    // System.out.print("Three "); // a.add("Three");
    // } else if (i % 5 == 0) {
    // System.out.print("Five "); // a.add("Five");
    // } else {
    // System.out.print(i+" "); // a.add(i);
    // }
    // } // System.out.println(a);

    // int input = 5, even = 0, odd = 0;
    // ArrayList a = new ArrayList<>();
    // a.add(input);
    // for (int i = 5; i >= 1; i--) {
    // if (input % 2 == 1) {
    // odd = 3 * i + 1;
    // a.add(odd);
    // input = odd;
    // } else {
    // even = input / 2;
    // a.add(even);
    // input = even;
    // }
    // }
    // System.out.println(a);

    // int arr[] = { 153, 371, 108 };
    // for (int i = 0; i < arr.length; i++) {
    // int num = arr[i];
    // int num1 = num;
    // int num2=num;
    // int length = 0, rem = 0, mul = 0;
    // while (num > 0) {
    // rem = num % 10;
    // length++;
    // num = num / 10;
    // }
    // int arm = 0;
    // while (num1 > 0) {
    // rem = 0;
    // rem = num1 % 10;
    // mul = 1;
    // for (int j = 0; j < length; j++) {
    // mul = mul * rem;
    // }
    // arm= arm+mul;
    // num1 = num1 / 10;
    // }
    // if(num2==arm){
    // System.out.print(arr[i]+" ");
    // }
    // }

    // String
    // String arr[]={"watermelon","apple","orange","banana","orange","lemon","apple"};
    // TreeSet<String> h=new TreeSet<>();
    // for(int i=0;i<arr.length-1;i++){
    // for(int j=i+1;j<arr.length;j++){
    // if(arr[i].compareTo(arr[j])<0){
    // String temp=arr[i];
    // arr[i]=arr[j];
    // arr[j]=temp;
    // }
    // }
    // }
    // for(int j=0;j<arr.length;j++){
    // h.add(arr[j]);
    // }
    // System.out.println(h);

    // int a=22;
    // int b=44;
    // int c=a;a=b; b=c;
    // System.out.println("a : "+a +" b : "+b);
    // a=a+b;
    // b=a-b;
    // a=a-b;
    // System.out.println("a : "+a +" b : "+b);
    // a=a^b;
    // b=a^b;
    // a=a^b;
    // System.out.println("a : "+a +" b : "+b);

    // String input="Hello, How are you";
    // char target='o';
    // int count=0;
    // for(int i=0;i<input.length();i++){
    // if(input.charAt(i)==target){
    // count++;
    // }
    // }
    // System.out.println("frequency of "+target+" in string is "+count);

    // String input="hello123world";
    // char c='3';
    // StringBuilder str=new StringBuilder();
    // for(int i=0;i<input.length();i++){
    // if(input.charAt(i)!=c){
    // str.append(input.charAt(i));
    // }
    // }
    // System.out.println(str);

    // String str="abc";
    // char arr[]=str.toCharArray();
    // for(int i=0;i<str.length();i++){
    // for(int j=0;j<str.length();j++){
    // if(j==i) continue;
    // for(int k=0;k<str.length();k++){
    // if(k==i||k==j) continue;
    // System.out.println(""+arr[i]+arr[j]+arr[k]);
    // }
    // }
    // }

    // String str="programming";
    // StringBuilder str1=new StringBuilder();
    // Set<Character> h=new LinkedHashSet();
    // for(int i=0;i<str.length();i++){
    // h.add(str.charAt(i));
    // }
    // for(Character c:h){
    // str1.append(c);
    // }
    // System.out.println(str1);

    String str= "hello world java";
    String str2="";
    String word="";
    for(int i=0;i<str.length();i++){
    char ch=str.charAt(i);
    if(ch!=' '){
    word=ch+ word;
    }else{
    str2+=word+" ";
    word="";
    }
    }
    System.out.println(str2+word);

    String st = "hello world java";
    StringBuilder s = new StringBuilder(st);
    StringBuffer s1 = new StringBuffer(st);
    System.out.println(s.reverse()+"   "+s1.reverse());
    String st2 = "";
    for (int i = 0; i < st.length(); i++) {
      char ch = st.charAt(i);
      st2 = ch + st2;
    }
    System.out.println(st2);


    

  }

}
