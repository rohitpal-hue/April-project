public 

public class FileCompressor {
protected String inputData;
protected String compressedData;
protected double compressionRatio;

public FileCompressor(String input) {
this.inputData = input;
}

public void compress() {
this.compressedData = inputData;
}

public void displayResult() {
System.out.println("Original : " + inputData);
System.out.println("Compressed: " + compressedData);
compressionRatio = (double) compressedData.length() / inputData.length() * 100;
System.out.printf("Ratio : %.1f%% of original size%n", compressionRatio);
}
public String getCompressed() { return compressedData; }
}

public class RLECompressor extends FileCompressor {

public RLECompressor(String input) { super(input); }

@Override
public void compress() {
StringBuilder sb = new StringBuilder();
int i = 0;
while (i < inputData.length()) {
char ch = inputData.charAt(i);
int count = 1;
while (i + count < inputData.length()
&& inputData.charAt(i + count) == ch) {
count++;
}
sb.append(count == 1 ? "" + ch : count + "" + ch);
i += count;
 

}
this.compressedData = sb.toString();
}
}

public class Main {
public static void main(String[] args) {
String input1 = "AAABBBCCDDDDEEEE";
RLECompressor rle1 = new RLECompressor(input1);
rle1.compress();
rle1.displayResult();

System.out.println("---");

String input2 = "aabcccddddaabb";
RLECompressor rle2 = new RLECompressor(input2);
rle2.compress();
rle2.displayResult();
}
}

 {
  
}
