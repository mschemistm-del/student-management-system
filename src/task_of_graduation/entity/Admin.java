package task_of_graduation.entity;

import task_of_graduation.enums.Role;

public class Admin extends User {

        public Admin(long id, String firstName, String lastName, String email, String password, Role role) {
            super(id, firstName, lastName, email, password, role);
        }

}
