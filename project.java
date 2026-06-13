import java.util.Scanner;

class FileCompressor {
    protected String inputData;
    protected String compressedData;
    protected double compressionRatio;

    public FileCompressor(String input) {
        this.inputData = input;
        this.compressedData = "";
    }

    public void compress() {
        compressedData = inputData;
    }

    public void displayResult() {
        System.out.println("Original: " + inputData);
        System.out.println("Compressed: " + compressedData);

        if (inputData.length() == 0) {
            compressionRatio = 0;
        } else {
            compressionRatio =
                ((double) compressedData.length() / inputData.length()) * 100;
        }

        System.out.printf("Ratio: %.1f%% of original size%n", compressionRatio);
    }
}

class RLECompressor extends FileCompressor {

    public RLECompressor(String input) {
        super(input);
    }

    @Override
    public void compress() {
        if (inputData.length() == 0) {
            compressedData = "";
            return;
        }

        StringBuilder sb = new StringBuilder();
        int count = 1;

        for (int i = 1; i < inputData.length(); i++) {
            if (inputData.charAt(i) == inputData.charAt(i - 1)) {
                count++;
            } else {
                sb.append(count).append(inputData.charAt(i - 1));
                count = 1;
            }
        }

        sb.append(count).append(inputData.charAt(inputData.length() - 1));
        compressedData = sb.toString();
    }
}

public class sol {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();

        RLECompressor rle = new RLECompressor(input);
        rle.compress();
        rle.displayResult();

        sc.close();
    }
}
