
class Main {
  public static void main(String[] args) {
    (new Main()).init();
  }
  void print(Object o){ System.out.println(o);}
  void printt(Object o){ System.out.print(o);}

  void init(){
    String msg = "Romeo and Juliet";
    String bld = "";
    char ch;

    for(int x=0; x<=msg.length()-1; x++){
      ch = msg.charAt(x);
      int ascii = (int)ch;

      bld += ascii + "  ";
    }

    print("Original message:  " + msg);
    print("ASCII encoded message:  " + bld);

  
    String decoded = "";
    String[] numbers = bld.trim().split("\\s+");

    for(int x=0; x<numbers.length; x++){
      int ascii = Integer.parseInt(numbers[x]);
      ch = (char)ascii;

      decoded += ch;
    }

    print("ASCII decoded message:  " + decoded);
  }

  int randInt(int lower, int upper){
    int range = upper - lower;
    return (int)(Math.random()*range+lower);
  }
}
