// NOTE: Source code is given afte this explaination 


/*
Problem: 
Call a real API
Get Bitcoin price
Extract INR value
Convert number --> words (Indian format)

*/ 


// I avoided external JSON libraries to keep the program simple
// and manually extracted INR value since response format is small


/*
im breaking it into three core based on given problem 

1. HTTP Request 
2. JSON Parsing (understand response)
3. Number -> Words (logic + formatting)

*/ 

/*
step 1 : calling
   https://api.coingecko.com/api/v3/simple/price?ids=bitcoin&vs_currencies=usd,inr,eur


   i will get something like :
  {
  "bitcoin": {
    "usd": 60000,
    "inr": 5000000,
    "eur": 55000
  }
}
 
Step 2 : i only care about:

"inr": 5000000

Step 3: Convert Number to word.
using : 
last 3 --> hundreds
next 2 --> thousand
next 2 --> lakh
next 2 --> crore
*/ 

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class Q2_BitcoinAPI {

    // Function to call API and get response
    public static String getBitcoinData() {
        String apiUrl = "https://api.coingecko.com/api/v3/simple/price?ids=bitcoin&vs_currencies=usd,inr,eur";

        try {
            URL url = new URL(apiUrl);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(conn.getInputStream())
            );

            String line;
            StringBuilder response = new StringBuilder();

            while ((line = reader.readLine()) != null) {
                response.append(line);
            }

            reader.close();

            return response.toString();

        } catch (Exception e) {
            System.out.println("Error fetching API: " + e.getMessage());
        }

        return null;
    }

    // Function to extract INR value manually
    public static int extractINR(String jsonResponse) {
        int inrValue = 0;

        try {
            String key = "\"inr\":";
            int index = jsonResponse.indexOf(key);

            if (index != -1) {
                int start = index + key.length();
                int end = start;

                while (end < jsonResponse.length() && Character.isDigit(jsonResponse.charAt(end))) {
                    end++;
                }

                String number = jsonResponse.substring(start, end);
                inrValue = Integer.parseInt(number);
            }

        } catch (Exception e) {
            System.out.println("Error extracting INR: " + e.getMessage());
        }

        return inrValue;
    }

    // Arrays for number to words
    static String[] units = {
            "", "One", "Two", "Three", "Four", "Five", "Six",
            "Seven", "Eight", "Nine", "Ten", "Eleven", "Twelve",
            "Thirteen", "Fourteen", "Fifteen", "Sixteen",
            "Seventeen", "Eighteen", "Nineteen"
    };

    static String[] tens = {
            "", "", "Twenty", "Thirty", "Forty", "Fifty",
            "Sixty", "Seventy", "Eighty", "Ninety"
    };

    // Convert number below 1000
    public static String convertBelowThousand(int num) {
        if (num == 0) return "";

        if (num < 20) return units[num];

        if (num < 100)
            return tens[num / 10] + " " + units[num % 10];

        return units[num / 100] + " Hundred " + convertBelowThousand(num % 100);
    }

    // Convert full number (Indian system)
    public static String convertToWords(int num) {
        if (num == 0) return "Zero";

        String result = "";

        if (num >= 10000000) {
            result += convertToWords(num / 10000000) + " Crore ";
            num %= 10000000;
        }

        if (num >= 100000) {
            result += convertToWords(num / 100000) + " Lakh ";
            num %= 100000;
        }

        if (num >= 1000) {
            result += convertToWords(num / 1000) + " Thousand ";
            num %= 1000;
        }

        if (num > 0) {
            result += convertBelowThousand(num);
        }

        return result.trim();
    }

    public static void main(String[] args) {

        String response = getBitcoinData();

        if (response == null) {
            System.out.println("Failed to fetch data.");
            return;
        }

        int inr = extractINR(response);

        System.out.println("Bitcoin price in INR: " + inr);

        String words = convertToWords(inr);

        System.out.println("In words: " + words);
    }
}

// challenge i faced in this :
/*
The import org.json cannot be resolved

i REMOVED org.json COMPLETELY

and do it manually, no library 
*/ 
