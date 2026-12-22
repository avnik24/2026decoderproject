class Main {
  public static void main(String[] args) {
    (new Main()).init();
  }
  void print(Object o){ System.out.println(o);}
  void printt(Object o){ System.out.print(o);}

  void init(){

    // This example we are substituting vowels
    // with unicode characters
    char[] sub = new char[26];
    sub[0] = 'a';
    sub[1] = 'b';
    sub[2] = 'c';
    sub[3] = 'd';
    sub[4] = 'e';
    sub[5] = 'f';
    sub[6] = 'g';
    sub[7] = 'h';
    sub[8] = 'i';
    sub[9] = 'j';
    sub[10] = 'k';
    sub[11] = 'l';
    sub[12] = 'm';
    sub[13] = 'n';
    sub[14] = 'o';
    sub[15] = 'p';
    sub[16] = 'q';
    sub[17] = 'r';
    sub[18] = 's';
    sub[19] = 't';
    sub[20] = 'u';
    sub[21] = 'v';
    sub[22] = 'w';
    sub[23] = 'x';
    sub[24] = 'y';
    sub[25] = 'z';
    

    char[] sub2 = new char[26];
    sub2[0] = '\u25A0';   
    sub2[1] = '\u25A1';   
    sub2[2] = '\u25A2';   
    sub2[3] = '\u25A3'; 
    sub2[4] = '\u25A4';  
    sub2[5] = '\u25A5';
    sub2[6] = '\u25A6';
    sub2[7] = '\u25A7';
    sub2[8] = '\u25A8';
    sub2[9] = '\u25A9';
    sub2[10] = '\u25AA';
    sub2[11] = '\u25AB';
    sub2[12] = '\u25AC';
    sub2[13] = '\u25AD';
    sub2[14] = '\u25AE';
    sub2[15] = '\u25AF';
    sub2[16] = '\u25B0';
    sub2[17] = '\u25B1';
    sub2[18] = '\u25B2';
    sub2[19] = '\u25B3';
    sub2[20] = '\u25B5';
    sub2[21] = '\u25B6';
    sub2[22] = '\u25B7';
    sub2[23] = '\u25B8';
    sub2[24] = '\u25B9';
    sub2[25] = '\u25BA';
    
    String file = Input.readFile("Original.txt");
    String encodedMsg = subEncryption(file,sub,sub2);
    Input.writeFile("Encode.txt",encodedMsg);

    String decodedMsg = subEncryption(encodedMsg, sub2, sub);
    Input.writeFile("Decode.txt", decodedMsg);
    
    
  }

String value(String msg){
for(int x=0; x<=msg.length()-1; x++){
      ch = msg.charAt(x);
      print( ch+ " ascii value: "+ (int)ch );
    }
    
}



  String subEncryption(String s, char[] sub, char[] sub2){
    String bld="";
    char ch ='\0';
    int index=0;
    for(int x=0; x<=s.length()-1; x++){
      ch=s.charAt(x);
      index=indexOf(ch,sub);
      if(index!=-1){
        bld+=sub2[index];
      }
      else{
        bld+=ch;
      }
    }
    return bld;
  }
  
  int indexOf(char ch, char[] arry){
    for(int x=0; x<=arry.length-1; x++){
      if(arry[x]==ch){
        return x;
      }
    }
    return -1;
  }
  int randInt(int lower, int upper){
    int range = upper - lower;
    return (int)(Math.random()*range+lower);
  }

}