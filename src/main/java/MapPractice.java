import java.util.HashMap;
import java.util.Map;

public class MapPractice {
    public static void main(String[] args) {
        Map<String, String> map = new HashMap<>();

        map.put("이름", "유영상");
        System.out.println(map.get("이름"));
    }
}
