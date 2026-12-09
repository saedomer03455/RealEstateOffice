package database;
/**
 * كلاس تجربة للتأكد أن AppUserDAO يخدم صح مع قاعدة البيانات.
 * @author Saed
 */

import model.AppUser;

public class TestAppUserDAO {

    public static void main(String[] args) {
        AppUserDAO dao = new AppUserDAO();

        java.util.List<AppUser> all = dao.getAllAppUsers();
        System.out.println("count before = " + all.size());

        dao.save(new AppUser(0, "temp", "0000", "موظف"));

        for (AppUser u : dao.getAllAppUsers()) {
            if (u.getUsername().equals("temp")) {
                boolean deleted = dao.delete(u.getId());
                System.out.println("deleted = " + deleted);
            }
        }

        System.out.println("count after = " + dao.getAllAppUsers().size());
    }
}