public void executeMerge(List<HashMap<String,Object>> dataList, Connection conn) {
    String updateSql = "UPDATE products t SET t.name = ?, t.price = ? WHERE t.matnr = ?";
    String insertSql = "INSERT INTO products (id, matnr, name, price) " +
                       "VALUES ((SELECT NVL(MAX(id), 0) + 1 FROM products), ?, ?, ?)";

    try (PreparedStatement updateStmt = conn.prepareStatement(updateSql);
         PreparedStatement insertStmt = conn.prepareStatement(insertSql)) {

        for (Map<String, Object> row : dataList) {
            // 1. 尝试 UPDATE
            updateStmt.setString(1, (String) row.get("name"));
            updateStmt.setObject(2, row.get("price")); // 使用 setObject 适应不同数值类型
            updateStmt.setString(3, (String) row.get("matnr"));
            
            int updatedRows = updateStmt.executeUpdate();

            // 2. 如果 UPDATE 失败 (updatedRows == 0)，则执行 INSERT
            if (updatedRows == 0) {
                // 在这个单独的 INSERT 事务中，MAX(ID)+1 逻辑是安全的
                insertStmt.setString(1, (String) row.get("matnr"));
                insertStmt.setString(2, (String) row.get("name"));
                insertStmt.setObject(3, row.get("price"));
                insertStmt.executeUpdate();
            }
        }
        conn.commit(); // 提交所有操作
    } catch (SQLException e) {
        // 处理异常
    }
}