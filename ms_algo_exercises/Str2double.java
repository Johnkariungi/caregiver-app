class Str2double {

    static double str2double(String str) {
        
        double num = 0;
        double num2 = 0;
        int idForDot = str.indexOf('.');
        boolean isNeg = false;
        String st;
        int start = 0;
        int end = str.length() - 1;

        if (idForDot != -1) {
            st = str.substring(start, idForDot);
            for (int i = end; i >= idForDot + 1; i--) {
                num2 = (num2 + str.charAt(i) - '0') / 10;
            }
        } else {
            st = str;
        }
        if (st.charAt(0) == '-') {
            isNeg = true;
            start++;
        } else if (st.charAt(0) == '+') {
            start++;
        }
        for (int i = start; i < st.length(); i++) {
            if (st.charAt(i) == ',') {
                continue;
            }
            num *= 10;
            num += st.charAt(i) - '0';
        }
        num = num + num2;
        if (isNeg) {
            num = -1 * num;
        }
        return num;
    }

    public static void main(String[] args) {
        String str = "12.893";
        System.out.println(str2double(str));
    }
}

class Str2Num<T> {
    T obj;

    Str2Num(T o) { this.obj = o; } // constructor

    public Str2Num<Integer> ofInt(Integer x) {
        return new Str2Num<>(x);
    }

    public Str2Num<Double> ofDouble(Double y) {
        return new Str2Num<>(y);
    }
}