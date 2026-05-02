package until;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import modle.Task;

/**
 *
 * @author raghad haniya 220221528
 */
/* هاد الكلاس بده يقرأ الملف سطر سطر كل سطر عبارة عن          
   بعدين راح يحوله ل ليست بعدبن هنرجع العناصر ك لليست string 
 */
public class FileUtil {

    public static List<Task> loadTasks(String fileName) throws IOException {
        List<Task> tasks = new ArrayList<>();
        try {
            BufferedReader br = new BufferedReader(new FileReader(fileName));
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                int id = Integer.parseInt(data[0]);
                String title = data[1];
                String status = data[2];
                String user = data[3];
                LocalDate date = LocalDate.parse(data[4]);

                tasks.add(new Task(id, title, status, user, date));
            }
        } catch (FileNotFoundException e) {
            System.out.println(e);
        }
        return tasks;
    }

}
