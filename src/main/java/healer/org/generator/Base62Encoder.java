package healer.org.generator;

public class Base62Encoder {

    private static final String BASE62 = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";

    public String getBase62(Long value) {
        if (value == null || value < 0) {
            throw new IllegalArgumentException("value is null or negative");
        }

        if (value == 0) {
            return String.valueOf(BASE62.charAt(0));
        }

        StringBuilder result = new StringBuilder();
        try {
            while (value > 0) {
                int index = (int) (value % 62);
                result.append(BASE62.charAt(index));
                value /= 62;
            }
            return result.reverse().toString();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}
