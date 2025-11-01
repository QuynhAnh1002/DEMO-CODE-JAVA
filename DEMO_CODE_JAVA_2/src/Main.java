public class Main {
    public static void main(String[] args) {
        String day = "Z";
        //day = "M"; // trả về kết quả là MWF
        String result = switch (day) {
            case "M", "W", "F" -> "MWF";
            case "T", "TH", "S" -> "TTS";
            default -> {
                if (day.isEmpty()) {
                    yield "Please insert a valid day.";
                } else {
                    yield "Looks like a Sunday.";
                }
            }
        };

        System.out.println(result);
    }
}