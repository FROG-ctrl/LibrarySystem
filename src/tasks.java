import java.util.ArrayList;
import java.util.Scanner;
public class tasks {

    public static void main(String[] args) {
        ArrayList<String> tasks = new ArrayList<String>();
        Scanner input = new Scanner(System.in);
        int choice;
        while (true) {
            System.out.println("(1. إضافة، 2. عرض، 3. حذف، 0. خروج).");
            choice = input.nextInt();
            switch (choice) {
                case 1:
                    System.out.println("اكتب المهمة الجديدة: ");
                    input.nextLine();
                    String task = input.nextLine();
                    tasks.add(task);
                    System.out.println("--- تمت الإضافة بنجاح! ---");
                    break;
                case 2:
                    System.out.println("--- قائمة مهامك ---");
                    if (tasks.isEmpty()) {
                        System.out.println("القائمة فاضية حالياً!");
                    } else {
                        for (int i = 0; i < tasks.size(); i++) {
                            System.out.println((i + 1) + ". " + tasks.get(i));
                        }
                    }
                    break;
                case 3:
                    if (tasks.isEmpty()) {
                        System.out.println("القائمة فاضية، مفيش حاجة تمسحها!");
                    } else {
                        System.out.print("ادخل رقم المهمه اللي عايز تمسحها: ");
                        int taskNum = input.nextInt();

                        // التأكد إن الرقم موجود في نطاق القائمة
                        if (taskNum > 0 && taskNum <= tasks.size()) {
                            tasks.remove(taskNum - 1); // هنا السر: بنطرح 1
                            System.out.println("--- تم الحذف بنجاح! ---");
                        } else {
                            System.out.println("رقم غلط! مفيش مهمة بالرقم ده.");
                        }
                    }
                    break;

                case 0:
                    System.out.println("جاري الخروج.. استمتع بيومك!");
                    System.exit(0); // ده بيقفل البرنامج فوراً
                    break;

                default:
                    System.out.println("اختيار غير صحيح، جرب تاني.");


            }


        }
    }
}


