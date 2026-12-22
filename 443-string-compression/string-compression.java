class Solution {
    public int compress(char[] chars) {
        int i = 0;// To read charecter 
        int j = 0;// to write charecter 

        while (i < chars.length) {
            char currentChar = chars[i];
            int count = 0;

            // count frequency of each charecter (i.e.) how many times a number appear 
            while (i < chars.length && chars[i] == currentChar) {
                i++;
                count++;
            }

            //Write charecter into array 
            chars[j++] = currentChar;

            // Whatever bhi the ount convert into string then charecter store 
            if (count > 1) {
                // String.valueOf(count) // convert int -- > String 
                for (char digit : String.valueOf(count).toCharArray()) { // when freq is 2 digit then  break and digit store [1,2 => "12"--> '1' , '2']
                    chars[j++] = digit;
                }
            }
        }

        return j; // j will be the length of string 
    }
}
