class Main {
  public static void main(String[] args) {
    (new Main()).init();
  }
  void print(Object o){ System.out.println(o);}
  void printt(Object o){ System.out.print(o);}

  void init(){

    // This example we are substituting vowels
    // with unicode characters
    char[] sub = new char[5];
    sub[0] = '`';
    sub[1] = '1';
    sub[2] = '2';
    sub[3] = '3';
    sub[4] = '4';
    sub[5] = '5';
    sub[6] = '6';
    sub[7] = '7';
    sub[8] = '8';
    sub[9] = '9';
    sub[10] = '0';
    sub[11] = '-';
    sub[12] = '=';
    sub[13] = 'q';
    sub[14] = 'w';
    sub[15] = 'e';
    sub[16] = 'r';
    sub[17] = 't';
    sub[18] = 'y';
    sub[19] = 'u';
    sub[20] = 'i';
    sub[21] = 'o';
    sub[22] = 'p';

    char[] sub2 = new char[5];
    sub2[0] = '';
    sub2[1] = '3';
    sub2[2] = '4';
    sub2[3] = '5';
    sub2[4] = '6';
    sub2[5] = '7';
    sub2[6] = '8';
    sub2[7] = '9';
    sub2[8] = '0';
    sub2[9] = '-';
    sub2[10] = '=';
    sub2[11] = '`';
    sub2[12] = '1';
    sub2[13] = 'e';
    sub2[14] = 'r';
    sub2[15] = 't';
    sub2[16] = 'y';
    sub2[17] = 'u';
    sub2[18] = 'i';
    sub2[19] = 'o';
    sub2[20] = 'p';
    sub2[21] = 'q';
    sub2[22] = 'w';

    print(indexOf('e',sub));
    print(indexOf('\u2836',sub2));
    
    String file = Input.readFile("Original.txt");
    String encodedMsg = subEncryption(file,sub,sub2);
    Input.writeFile("Encode.txt",encodedMsg);

    String decodedMsg = subEncryption(encodedMsg, sub2, sub);
    Input.writeFile("Decode.txt", decodedMsg);
    
    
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