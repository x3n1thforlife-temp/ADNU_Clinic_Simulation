public class Checkup {
    private String checkupResult = "";

    public void result(String result) {
        if (result == null || result.trim().isEmpty()) {
            checkupResult = "No result recorded.";
        } else {
            checkupResult = result.trim();
        }
    }

    public String getResult() {
        return checkupResult;
    }
}
