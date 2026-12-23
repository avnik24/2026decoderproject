
class Main {
  public static void main(String[] args) {
    (new Main()).init();
  }
  void print(Object o){ System.out.println(o);}
  void printt(Object o){ System.out.print(o);}

  void init(){
    String msg = "Romeo and Juliet";
    String encoded = "";
    String decoded = "";
    
    char ch;

    for(int x=0; x<=msg.length()-1; x++){
      ch = msg.charAt(x);
      int ascii = (int)ch;
      encoded += ascii + "   ";

      char original = (char)ascii;
      decoded += original

   
    }

    print("Original message:  " + msg);
    print("ASCII encoded message:  " + encoded);
    print("ASCII decoded message:  " + decoded);


  }
}
