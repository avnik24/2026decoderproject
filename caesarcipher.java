class Main {

   String msg;
   String encodedMsg;

  public static void main(String[] args) {
    (new Main()).init();
  }
  void print(Object o){ System.out.println(o);}
  void printt(Object o){ System.out.print(o);}

  void init(){

   
    msg = Input.readFile("Original.txt");
    encodedMsg = encode(msg);
    Input.writeFile("Decode.txt",encodedMsg);

    
  }

  
String encode(String txt){
    String bld="";
    int ascii;
    char ch='\0';
    for(int x=0; x<=txt.length()-1;x++){
      ch=txt.charAt(x);
      ascii=(int)ch;
        ascii+=2;
      
      bld+= (char)ascii;
    }
     
    return bld;
  }

 
    String decode(String txt){
    String bld="";
    int ascii;
    char ch='\0';
    for(int x=0; x<=txt.length()-1;x++){
      ch=txt.charAt(x);
      ascii=(int)ch;
        ascii-=2;
      
      bld+= (char)ascii;
    }
  
    return bld;
    }

      String decode(String txt){
    String bld = "";
    int ascii;
    char ch = '\0';

    for(int x = 0; x <= txt.length()-1; x++){
      ch = txt.charAt(x);
      ascii = (int)ch;
      ascii -= 2;
      bld += (char)ascii;
    }

    return bld;
  }

  int randInt(int lower, int upper){
    int range = upper - lower;
    return (int)(Math.random()*range+lower);
  }
}