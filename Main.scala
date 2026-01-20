import java.sql.{Connection, DriverManager}
import java.io.{File, PrintWriter} // 引入檔案寫入工具

object Main extends App {
  val url = "jdbc:postgresql://localhost:5432/my_pratice"
  val username = "postgres"
  val password = "837246" // <--- ⚠️ 記得改這裡！！！

  try {
    Class.forName("org.postgresql.Driver")
    val connection = DriverManager.getConnection(url, username, password)

    println("📊 正在撈取資料並製作報表...")
    
    // 1. 執行 SQL (找出最活躍的前 10 名)
    val sql = """
      SELECT S.sname, S.rating, COUNT(*) as total_count
      FROM Sailors S
      JOIN Reserves R ON S.sid = R.sid
      GROUP BY S.sname, S.rating
      ORDER BY total_count DESC
      LIMIT 10
    """
    val rs = connection.createStatement().executeQuery(sql)
    
    // 2. 準備寫入檔案 (檔名叫做 top_sailors.csv)
    val file = new File("top_sailors.csv")
    val writer = new PrintWriter(file)
    
    // 3. 寫入 Excel 的標題列 (Header)
    writer.println("排名,姓名,等級,預約次數") // 用逗號隔開

    var rank = 1
    while (rs.next()) {
      val name = rs.getString("sname")
      val rating = rs.getInt("rating")
      val count = rs.getInt("total_count")
      
      // 4. 寫入每一行資料
      // 格式範例: 1,Popeye,8,12
      writer.println(s"$rank,$name,$rating,$count")
      
      rank += 1
    }

    // 5. 記得關閉筆 (不然檔案會是空的)
    writer.close()
    connection.close()
    
    println(s"✅ 報表已生成！檔案位置: ${file.getAbsolutePath}")

  } catch {
    case e: Exception => e.printStackTrace()
  }
}
