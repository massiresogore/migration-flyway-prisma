package db.migration;

import org.flywaydb.core.api.migration.BaseJavaMigration;
import org.flywaydb.core.api.migration.Context;

import java.sql.Statement;

public class V2__create_table_student_course extends BaseJavaMigration {
    @Override
    public void migrate(Context context) throws Exception {

        try(Statement statement = context.getConnection().createStatement()){
            statement.execute("""
            create table student_course(
                course_id bigint,
                student_id bigint,
                primary key (course_id, student_id),
                constraint course_id_fk foreign key (course_id) references course(course_id),
                constraint student_id_fk foreign key (student_id) references student(student_id)
            )
            """);
        }
    }
}
