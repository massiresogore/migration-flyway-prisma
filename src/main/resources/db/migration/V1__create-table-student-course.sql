create table student
(
    student_id bigint auto_increment primary key,
    name       varchar(100) not  null
);
create table course
(
    course_id bigint auto_increment primary key,
    title     varchar(100) not null
);