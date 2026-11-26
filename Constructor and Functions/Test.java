/*mcq day 5*/
// public class mcqday5 {
 // public static void main(String[] args) {
 // String s = "aaabbc";
 // String ans = "";
 // int count = 1;
 // for(int i=0;i<s.length()-1;i++) {
 // if(s.charAt(i)==s.charAt(i+1)) {
 // count++;
 // } else {
 // ans = ans + s.charAt(i) + count;
 // count = 1;
 // }
 // }
 // ans = ans + s.charAt(s.length()-1) + count;
 // System.out.println(ans);
 // }
// }
// public class mcqday5 {
 // public static void main(String[] args) {
 // String s = "abcd";                      //true
 // String r = "cdab";
 // System.out.println((s+s).contains(r));
 // }
// }
// public class mcqday5 {
 // public static void main(String[] args) {
 // String s = "abc";
 // for(int i=0;i<s.length();i++) {
 // for(int j=i+1;j<=s.length();j++) {
 // System.out.print(s.substring(i,j)+" ");
 // }
 // }
 // }
// }
// public class mcqday5 {
 // public static void main(String[] args) {
 // String s = "flower";
 // String t = "flow";
 // int i=0;
 // while(i<s.length() && i<t.length()
 // && s.charAt(i)==t.charAt(i)) {
 // i++;
 // }
 // System.out.println(s.substring(0,i));
 // }
// }
// public class mcqday5 {
 // public static void main(String[] args) {
 // String s = "123";
 // int num = Integer.parseInt(s);
 // System.out.println(num + 10);
 // }
// }
// public class mcqday5 {
 // public static void main(String[] args) {
 // int num = 45;
 // String s = String.valueOf(num);
 // System.out.println(s + 5);
 // }
// }
// import java.util.*;
// public class mcqday5 {
 // public static void main(String[] args) {
 // Stack<Character> st = new Stack<>();
 // String s = "(){}";
 // boolean flag = true;
 // for(int i=0;i<s.length();i++) {
 // char ch = s.charAt(i);
 // if(ch=='(' || ch=='{' || ch=='[') {
 // st.push(ch);
 // } else {
 // if(st.isEmpty()) {
 // flag=false;
 // break;
 // }
 // st.pop();
 // }
 // }
 // System.out.println(flag && st.isEmpty());
 // }
// }
// public class mcqday5 {
 // public static void main(String[] args) {
 // String s = "madam";
 // String rev = "";
 // for(int i=s.length()-1;i>=0;i--) {
 // rev = rev + s.charAt(i);
 // }
 // System.out.println(s.equals(rev));
 // }
// }
// public class mcqday5{
 // public static void main(String[] args) {
 // String s = "aabbcc";
 // String ans = "";
 // for(int i=0;i<s.length();i++) {
 // char ch = s.charAt(i);
 // if(ans.indexOf(ch)==-1) {
 // ans = ans + ch;
 // }
 // }
 // System.out.println(ans);
 // }
// }
// public class  mcqday5 {
 // public static void main(String[] args) {
 // String s = "hellohello";
 // String sub = "lo";
 // int count = 0;
 // for(int i=0;i<=s.length()-sub.length();i++) {
 // if(s.substring(i,i+sub.length()).equals(sub)) {
 // count++;
 // }
 // }
 // System.out.println(count);
 // }
// }
// public class Test {
 // public static void main(String[] args) {
 // String s = "AABABBA";
 // int max = 0;
 // int count = 1;
 // for(int i=0;i<s.length()-1;i++) {
 // if(s.charAt(i)==s.charAt(i+1)) {
 // count++;
 // } else {
 // if(count>max) {
 // max = count;
 // }
 // count = 1;
 // }
 // }
 // if(count>max) {
 // max = count;
 // }
 // System.out.println(max);
 // }
// }
// public class Test {
 // public static void main(String[] args) {
 // String s = "the sky is blue";
 // String arr[] = s.split(" ");
 // for(int i=arr.length-1;i>=0;i--) {
 // System.out.print(arr[i]+" ");
 // }
 // }
// }
// import java.util.*;
// public class Test {
 // public static void main(String[] args) {
 // String arr[] = {"eat","tea","tan","ate"};
 // Arrays.sort(arr);
 // for(String s : arr) {
 // System.out.print(s+" ");
 // }
 // }
// }


// public class Test {
 // public static void main(String[] args) {
 // String s = "abc";
 // for(int i=0;i<s.length();i++) {
 // for(int j=i+1;j<=s.length();j++) {
 // String sub = s.substring(i,j);
 // String rev = "";
 // for(int k=sub.length()-1;k>=0;k--) {
 // rev = rev + sub.charAt(k);
 // }
 // if(sub.equals(rev)) {
 // System.out.print(sub+" ");
 // }
 // }
 // }
 // }
//}

// public class Test {
 // public static void main(String[] args) {
 // String s = "a#b$c";
 // int count = 0;
 // for(int i=0;i<s.length();i++) {
 // char ch = s.charAt(i);
 // if(!Character.isLetterOrDigit(ch)) {
 // count++;
 // }
 // }
 // System.out.println(count);
 // }
// }
// public class Test {
 // static void perm(String s, String ans) {
 // if(s.length()==0) {
 // System.out.print(ans+" ");
 // return;
 // }
 // for(int i=0;i<s.length();i++) {
 // char ch = s.charAt(i);
 // String ros = s.substring(0,i)+s.substring(i+1);
 // perm(ros, ans+ch);
 // }
 // }
 // public static void main(String[] args) {
 // perm("ab","");
 // }
// }
// public class Test {
 // public static void main(String[] args) {
 // String s = "abcd";
 // System.out.println(s.substring(1,3));
 // }
// }
// public class Test {
 // public static void main(String[] args) {
 // String s = "listen";
 // String t = "silent";
 // char a[] = s.toCharArray();
 // char b[] = t.toCharArray();
 // java.util.Arrays.sort(a);
 // java.util.Arrays.sort(b);
 // System.out.println(java.util.Arrays.equals(a,b));
 // }
// }
// public class Test {
 // public static void main(String[] args) {
 // String s = "ababab";
 // String sub = "ab";
 // System.out.println(s.replace(sub,""));
 // System.out.println("output");
 // }
 
// }






