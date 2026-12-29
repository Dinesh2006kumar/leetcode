class Solution {
    public String capitalizeTitle(String title) {
        String data[] = title.split(" ");
        for (int i = 0; i < data.length; i++) {
            data[i] = data[i].toLowerCase();
            if (data[i].length() > 2) {
                data[i] = Character.toUpperCase(data[i].charAt(0))
                        + data[i].substring(1);
            }
        }
        return String.join(" ", data);
    }
}