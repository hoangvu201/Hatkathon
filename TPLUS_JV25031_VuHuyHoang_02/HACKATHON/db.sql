create database quanLyNhanSu;

use quanLyNhanSu;

create table department(
    department_id int primary key auto_increment,
    department_name varchar(255) not null unique ,
    description text  ,
    status bit default 1
);

create table employee(
    employee_id int primary key auto_increment,
    full_name varchar(255) not null ,
    email varchar(100) not null unique ,
    phone_number varchar(20) not null  unique,
    avatar_url varchar(255) ,
    status bit default 1,
    create_at datetime default current_timestamp,
    department_id int not null,
    foreign key (department_id) references department(department_id)
);

insert into department( department_name, description) values
                    ('Phòng tài chính','Phòng tài chính của công ty'),
                    ('Phòng nhân sự','Tuyển dụng nhân sự của công ty'),
                    ('Phòng kế toán','Bộ phận kế toán của công ty'),
                    ('Phòng điều hành','Phòng vận hành công ty'),
                    ('Phòng giám đốc','Phòng riêng của giám đốc công ty');

insert into employee(full_name, email, phone_number, avatar_url, department_id) values
                    ('Nguyễn Văn A','nva@gmail.com','0123456789','',1),
                    ('Nguyễn Văn B','nvb@gmail.com','0123456788','',2),
                    ('Nguyễn Văn C','nvc@gmail.com','0123456787','',3),
                    ('Nguyễn Văn D','nvd@gmail.com','0123456786','',4),
                    ('Nguyễn Văn E','nve@gmail.com','0123456785','',5),
                    ('Nguyễn Văn F','nvf@gmail.com','0123456784','',2),
                    ('Nguyễn Văn G','nvg@gmail.com','0123456783','',1),
                    ('Nguyễn Văn H','nvh@gmail.com','0123456782','',4),
                    ('Nguyễn Văn I','nvi@gmail.com','0123456781','',3);