import java.io.*;
import java.math.BigInteger;

public class PolynomialConstant {
    public static void main(String[] args) throws Exception {
        // File name is fixed: test.json in same folder
        String fileName = "test.json";

        // Step 1: Read JSON file
        BufferedReader br = new BufferedReader(new FileReader(fileName));
        StringBuilder sb = new StringBuilder();
        String line;
        while ((line = br.readLine()) != null) {
            sb.append(line.trim());
        }
        br.close();
        String json = sb.toString();

        // Step 2: Extract k
        int kIndex = json.indexOf("\"k\"");
        int colon = json.indexOf(":", kIndex);
        int comma = json.indexOf("}", colon);
        int k = Integer.parseInt(json.substring(colon + 1, comma).trim());
        int degree = k - 1; // polynomial degree

        BigInteger product = BigInteger.ONE;

        // Step 3: Extract first 'degree' roots
        for (int i = 1; i <= degree; i++) {
            String key = "\"" + i + "\"";
            int rootIndex = json.indexOf(key);

            // extract base
            int baseIndex = json.indexOf("\"base\"", rootIndex);
            int baseColon = json.indexOf(":", baseIndex);
            int baseComma = json.indexOf(",", baseColon);
            String baseStr = json.substring(baseColon + 1, baseComma).replaceAll("[^0-9]", "");
            int base = Integer.parseInt(baseStr);

            // extract value
            int valueIndex = json.indexOf("\"value\"", rootIndex);
            int valueColon = json.indexOf(":", valueIndex);
            int valueEnd = json.indexOf("}", valueColon);
            String value = json.substring(valueColon + 1, valueEnd).replaceAll("[^0-9a-fA-F]", "");

            BigInteger r = new BigInteger(value, base);
            product = product.multiply(r);
        }

        // Step 4: Apply sign factor (-1)^m
        if (degree % 2 == 1) {
            product = product.negate();
        }

        // Step 5: Print result
        // System.out.println("Polynomial degree = " + degree);
        System.out.println("Constant c = " + product.toString());
    }
}
