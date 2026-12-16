class Main {
  public static void main(String[] args) {
    (new Main()).init();
  }
  void print(Object o){ System.out.println(o);}
  void printt(Object o){ System.out.print(o);}

  void init(){

    char[] sub = new char[94];
    // number row 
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

    // top letter row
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
    sub[23] = '[';
    sub[24] = ']';
    sub[25] = '\\'; // it shows something weird when i use single \

    // middle row
    sub[26] = 'a';
    sub[27] = 's';
    sub[28] = 'd';
    sub[29] = 'f';
    sub[30] = 'g';
    sub[31] = 'h';
    sub[32] = 'j';
    sub[33] = 'k';
    sub[34] = 'l';
    sub[35] = ';';
    sub[36] = '\'';

    // bottom row
    sub[37] = 'z';
    sub[38] = 'x';
    sub[39] = 'c';
    sub[40] = 'v';
    sub[41] = 'b';
    sub[42] = 'n';
    sub[43] = 'm';
    sub[44] = ',';
    sub[45] = '.';
    sub[46] = '/';

    // Shift Characters
    // number row
    sub[47] = '~';
    sub[48] = '!';
    sub[49] = '@';
    sub[50] = '#';
    sub[51] = '$';
    sub[52] = '%';
    sub[53] = '^';
    sub[54] = '&';
    sub[55] = '*';
    sub[56] = '(';
    sub[57] = ')';
    sub[58] = '_';
    sub[59] = '+';

    // first row
    sub[60] = 'Q';
    sub[61] = 'W';
    sub[62] = 'E';
    sub[63] = 'R';
    sub[64] = 'T';
    sub[65] = 'Y';
    sub[66] = 'U';
    sub[67] = 'I';
    sub[68] = 'O';
    sub[69] = 'P';
    sub[70] = '{';
    sub[71] = '}';
    sub[72] = '|';

    // second row
    sub[73] = 'A';
    sub[74] = 'S';
    sub[75] = 'D';
    sub[76] = 'F';
    sub[77] = 'G';
    sub[78] = 'H';
    sub[79] = 'J';
    sub[80] = 'K';
    sub[81] = 'L';
    sub[82] = ':';
    sub[83] = '\'';

    // third row
    sub[84] = 'Z';
    sub[85] = 'X';
    sub[86] = 'C';
    sub[87] = 'V';
    sub[88] = 'B';
    sub[89] = 'N';
    sub[90] = 'M';
    sub[91] = '<';
    sub[92] = '>';
    sub[93] = '?';

    // shift by 2 in keyboard layout
    char[] sub2 = new char[94];
    // number row 
    sub2[0] = '2';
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

    // top row
    sub2[13] = 'e';
    sub2[14] = 'r';
    sub2[15] = 't';
    sub2[16] = 'y';
    sub2[17] = 'u';
    sub2[18] = 'i';
    sub2[19] = 'o';
    sub2[20] = 'p';
    sub2[21] = '[';
    sub2[22] = ']';
    sub2[23] = '\\';
    sub2[24] = 'q';
    sub2[25] = 'w';

    // middle row
    sub2[26] = 'd';
    sub2[27] = 'f';
    sub2[28] = 'g';
    sub2[29] = 'h';
    sub2[30] = 'j';
    sub2[31] = 'k';
    sub2[32] = 'l';
    sub2[33] = ';';
    sub2[34] = '\'';
    sub2[35] = 'a';
    sub2[36] = 's';

    // bottom
    sub2[37] = 'c';
    sub2[38] = 'v';
    sub2[39] = 'b';
    sub2[40] = 'n';
    sub2[41] = 'm';
    sub2[42] = ',';
    sub2[43] = '.';
    sub2[44] = '/';
    sub2[45] = 'z';
    sub2[46] = 'x';

    //Shift Characters
    // number row
    sub2[47] = '@';
    sub2[48] = '#';
    sub2[49] = '$';
    sub2[50] = '%';
    sub2[51] = '^';
    sub2[52] = '&';
    sub2[53] = '*';
    sub2[54] = '(';
    sub2[55] = ')';
    sub2[56] = '_';
    sub2[57] = '+';
    sub2[58] = '~';
    sub2[59] = '!';

    // first row
    sub2[60] = 'E';
    sub2[61] = 'R';
    sub2[62] = 'T';
    sub2[63] = 'Y';
    sub2[64] = 'U';
    sub2[65] = 'I';
    sub2[66] = 'O';
    sub2[67] = 'P';
    sub2[68] = '{';
    sub2[69] = '}';
    sub2[70] = '|';
    sub2[71] = 'Q';
    sub2[72] = 'W';

    // second row
    sub2[73] = 'D';
    sub2[74] = 'F';
    sub2[75] = 'G';
    sub2[76] = 'H';
    sub2[77] = 'J';
    sub2[78] = 'K';
    sub2[79] = 'L';
    sub2[80] = ':';
    sub2[81] = '"';
    sub2[82] = 'A';
    sub2[83] = 'S';

    // third row
    sub2[84] = 'C';
    sub2[85] = 'V';
    sub2[86] = 'B';
    sub2[87] = 'N';
    sub2[88] = 'M';
    sub2[89] = '<';
    sub2[90] = '>';
    sub2[91] = '?';
    sub2[92] = 'Z';
    sub2[93] = 'X';

    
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