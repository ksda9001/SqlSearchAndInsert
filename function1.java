import java.util.*;

public class MergeSqlBuilder {
    public static void main(String[] args) {
        // 模拟数据：List<HashMap>
        List<HashMap<String,Object>> dataList = new ArrayList<>();

        HashMap<String,Object> row1 = new HashMap<>();
        row1.put("matnr", "1001");
        row1.put("name", "苹果");
        row1.put("price", 10.5);

        HashMap<String,Object> row2 = new HashMap<>();
        row2.put("matnr", "1002");
        row2.put("name", "香蕉");
        row2.put("price", 20.0);

        dataList.add(row1);
        dataList.add(row2);

        // 拼接 source SQL
        StringBuilder sourceSql = new StringBuilder();
        for (int i = 0; i < dataList.size(); i++) {
            Map<String,Object> row = dataList.get(i);
            sourceSql.append("SELECT '")
                     .append(row.get("matnr")).append("' AS matnr, '")
                     .append(row.get("name")).append("' AS name, ")
                     .append(row.get("price")).append(" AS price FROM dual");
            if (i < dataList.size() - 1) {
                sourceSql.append(" UNION ALL ");
            }
        }

        // 拼接 MERGE SQL
        String mergeSql = "MERGE INTO products t " +
                "USING (" + sourceSql + ") s " +
                "ON (t.matnr = s.matnr) " +
                "WHEN MATCHED THEN " +
                "  UPDATE SET t.name = s.name, t.price = s.price " +
                "WHEN NOT MATCHED THEN " +
                "  INSERT (id, matnr, name, price) VALUES ((select nvl(max(id), 0) + 1 from products), s.matnr, s.name, s.price)";

        System.out.println("生成的SQL：\n" + mergeSql);
    }
}
