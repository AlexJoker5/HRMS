//Department Info
INSERT INTO department (department_name, head_of_department, total_employees, assigned_projects) VALUES ("Finances","Nigel Maynard",6,18);
INSERT INTO department (department_name, head_of_department, total_employees, assigned_projects) VALUES ("Quality Assurance","Piper Burch",5,10);
INSERT INTO department (department_name, head_of_department, total_employees, assigned_projects) VALUES ("Sales and Marketing","Claudia Kirby",5,15);
INSERT INTO department (department_name, head_of_department, total_employees, assigned_projects) VALUES ("IT","Jane Hoffman",5,7);
INSERT INTO department (department_name, head_of_department, total_employees, assigned_projects) VALUES ("Human Resources","Walter Hull",5,14);

//Employee Account
insert into ACCOUNT (first_name, last_name, email, role, department_id) values ("Salai", "CT", "employee@gmail.com", 0, 4);
INSERT INTO ACCOUNT (first_name, last_name, email, role, department_id) VALUES ("Lunea","Mclean","parturient@gmail.com", 0, 1);
INSERT INTO ACCOUNT (first_name, last_name, email, role, department_id) VALUES ("Colin","Wright","ornare.placerat@gmail.com", 0, 2);
INSERT INTO ACCOUNT (first_name, last_name, email, role, department_id) VALUES ("Eve","Sanchez","integer.id@gmail.com", 0, 3);
INSERT INTO ACCOUNT (first_name, last_name, email, role, department_id) VALUES ("Merritt","Boyle","diam.vel.arcu@gmail.com", 0, 1);
INSERT INTO ACCOUNT (first_name, last_name, email, role, department_id) VALUES ("Logan","Houston","etiam.ligula.tortor@gmail.com", 0, 2);
INSERT INTO ACCOUNT (first_name, last_name, email, role, department_id) VALUES ("Juliet","Webb","magna@gmail.com", 0, 4);
INSERT INTO ACCOUNT (first_name, last_name, email, role, department_id) VALUES ("Aline","Alexander","adipiscing.ligula@gmail.com", 0, 3);
INSERT INTO ACCOUNT (first_name, last_name, email, role, department_id) VALUES ("Inez","Lopez","fusce.mollis@gmail.com", 0, 3);
INSERT INTO ACCOUNT (first_name, last_name, email, role, department_id) VALUES ("Martina","Woodward","sollicitudin.adipiscing.ligula@gmail.com", 0, 1);
INSERT INTO ACCOUNT (first_name, last_name, email, role, department_id) VALUES ("Tatiana","Williamson","aliquet.lobortis@gmail.com", 0, 4);

//HR Account
INSERT INTO ACCOUNT (first_name, last_name, email, role, department_id) VALUES ("Salai","Christopher","christikai2001@gmail.com", 1, 5);
INSERT INTO ACCOUNT (first_name, last_name, email, role, department_id) VALUES ("Jana","Farmer","placerat.augue@gmail.com", 1, 5);
INSERT INTO ACCOUNT (first_name, last_name, email, role, department_id) VALUES ("Kameko","Ruiz","dictum.magna@gmail.com", 1, 5);
INSERT INTO ACCOUNT (first_name, last_name, email, role, department_id) VALUES ("Selma","Ramsey","vulputate.eu.odio@gmail.com", 1, 5);
INSERT INTO ACCOUNT (first_name, last_name, email, role, department_id) VALUES ("Rosalyn","Cook","massa.vestibulum@gmail.com", 1, 5);

//Admin Account
insert into ACCOUNT (first_name, last_name, email, role, department_id) values ("Christopher", "LT", "admin@gmail.com", 2, 4);


//Employee Private Info

INSERT INTO private_info (address,phone_no,national_id,nationality,gender,date_of_birth,age,place_of_birth,marital_status,number_of_children,emergency_contact_name,emergency_contact_phone_no,certificate_level,field_of_study,school_name,account_id) VALUES ("Ap #749-5567 Nulla Rd.","09438297862","12/KaMaYa(N)054123","Myanmar","Male","16-05-1991",32,"Yangon","Single",0,"Brandon Riggs","09768691580","Bachelor","Computer Science","Myanmar Institute of Theology",1);
INSERT INTO private_info (address,phone_no,national_id,nationality,gender,date_of_birth,age,place_of_birth,marital_status,number_of_children,emergency_contact_name,emergency_contact_phone_no,certificate_level,field_of_study,school_name,account_id) VALUES ("Ap #550-3190 Lacinia Ave","09322418561","12/KaMaYa(N)054123","Myanmar","Male","09-04-1991",31,"Yangon","Single",0,"Rose Greer","09056670055","Bachelor","Computer Science","Myanmar Institute of Theology",2);
INSERT INTO private_info (address,phone_no,national_id,nationality,gender,date_of_birth,age,place_of_birth,marital_status,number_of_children,emergency_contact_name,emergency_contact_phone_no,certificate_level,field_of_study,school_name,account_id) VALUES ("215-9555 Ipsum St.","09563355240","12/KaMaYa(N)054123","Myanmar","Male","26-07-1990",32,"Yangon","Single",0,"Ebony Benjamin","09686636858","Bachelor","Computer Science","Myanmar Institute of Theology",3);
INSERT INTO private_info (address,phone_no,national_id,nationality,gender,date_of_birth,age,place_of_birth,marital_status,number_of_children,emergency_contact_name,emergency_contact_phone_no,certificate_level,field_of_study,school_name,account_id) VALUES ("8398 Sem Ave","09491771626","12/KaMaYa(N)054123","Myanmar","Male","22-05-2005",18,"Yangon","Single",0,"Thane Wall","09912813521","Bachelor","Computer Science","Myanmar Institute of Theology",4);
INSERT INTO private_info (address,phone_no,national_id,nationality,gender,date_of_birth,age,place_of_birth,marital_status,number_of_children,emergency_contact_name,emergency_contact_phone_no,certificate_level,field_of_study,school_name,account_id) VALUES ("1925 Lacus. Street","09313338661","12/KaMaYa(N)054123","Myanmar","Male","30-08-1995",27,"Yangon","Single",0,"Lacey Stokes","09616945565","Bachelor","Computer Science","Myanmar Institute of Theology",5);
INSERT INTO private_info (address,phone_no,national_id,nationality,gender,date_of_birth,age,place_of_birth,marital_status,number_of_children,emergency_contact_name,emergency_contact_phone_no,certificate_level,field_of_study,school_name,account_id) VALUES ("225-3596 Nascetur Street","09378833665","12/KaMaYa(N)054123","Myanmar","Male","22-02-1999",16,"Yangon","Single",0,"Sean Santiago","09182856567","Bachelor","Computer Science","Myanmar Institute of Theology",6);
INSERT INTO private_info (address,phone_no,national_id,nationality,gender,date_of_birth,age,place_of_birth,marital_status,number_of_children,emergency_contact_name,emergency_contact_phone_no,certificate_level,field_of_study,school_name,account_id) VALUES ("9643 Ridiculus St.","09567241234","12/KaMaYa(N)054123","Myanmar","Male","13-12-1990",18,"Yangon","Single",0,"Oren Lowe","09073660277","Bachelor","Computer Science","Myanmar Institute of Theology",7);
INSERT INTO private_info (address,phone_no,national_id,nationality,gender,date_of_birth,age,place_of_birth,marital_status,number_of_children,emergency_contact_name,emergency_contact_phone_no,certificate_level,field_of_study,school_name,account_id) VALUES ("P.O. Box 432, 5229 Feugiat Rd.","09181890671","12/KaMaYa(N)054123","Myanmar","Male","12-07-2003",22,"Yangon","Single",0,"Upton Bryant","09882411233","Bachelor","Computer Science","Myanmar Institute of Theology",8);
INSERT INTO private_info (address,phone_no,national_id,nationality,gender,date_of_birth,age,place_of_birth,marital_status,number_of_children,emergency_contact_name,emergency_contact_phone_no,certificate_level,field_of_study,school_name,account_id) VALUES ("107-5915 Quis Rd.","09538584834","12/KaMaYa(N)054123","Myanmar","Male","06-07-1999",22,"Yangon","Single",0,"Robert Henderson","09476330645","Bachelor","Computer Science","Myanmar Institute of Theology",9);
INSERT INTO private_info (address,phone_no,national_id,nationality,gender,date_of_birth,age,place_of_birth,marital_status,number_of_children,emergency_contact_name,emergency_contact_phone_no,certificate_level,field_of_study,school_name,account_id) VALUES ("441-5022 Maecenas Street","09722203661","12/KaMaYa(N)054123","Myanmar","Male","10-01-1994",18,"Yangon","Single",0,"Asher Strong","09346761687","Bachelor","Computer Science","Myanmar Institute of Theology",10);
INSERT INTO private_info (address,phone_no,national_id,nationality,gender,date_of_birth,age,place_of_birth,marital_status,number_of_children,emergency_contact_name,emergency_contact_phone_no,certificate_level,field_of_study,school_name,account_id) VALUES ("8396 Varius Ave","09109426748","12/KaMaYa(N)054123","Myanmar","Male","30-06-1997",23,"Yangon","Single",0,"Jaquelyn Schroeder","09749458737","Bachelor","Computer Science","Myanmar Institute of Theology",11);

//HR Private Info
INSERT INTO private_info (address,phone_no,national_id,nationality,gender,date_of_birth,age,place_of_birth,marital_status,number_of_children,emergency_contact_name,emergency_contact_phone_no,certificate_level,field_of_study,school_name,account_id) VALUES ("8396 Varius Ave","09109426748","12/KaMaYa(N)065234","Myanmar","Male","30-06-1997",23,"Yangon","Single",0,"Jaquelyn Schroeder","09749458737","Bachelor","Computer Science","Myanmar Institute of Theology",12);
INSERT INTO private_info (address,phone_no,national_id,nationality,gender,date_of_birth,age,place_of_birth,marital_status,number_of_children,emergency_contact_name,emergency_contact_phone_no,certificate_level,field_of_study,school_name,account_id) VALUES ("603-5426 Ipsum. Rd.","09198552318","12/KaMaYa(N)065234","Myanmar","Male","23-10-2005",36,"Yangon","Single",0,"Hiram Berger","09838668331","Bachelor","Computer Science","Myanmar Institute of Theology",13);
INSERT INTO private_info (address,phone_no,national_id,nationality,gender,date_of_birth,age,place_of_birth,marital_status,number_of_children,emergency_contact_name,emergency_contact_phone_no,certificate_level,field_of_study,school_name,account_id) VALUES ("8998 Sed St.","09738381267","12/KaMaYa(N)065234","Myanmar","Male","13-10-1994",38,"Yangon","Single",0,"Vance Moody","09813958099","Bachelor","Computer Science","Myanmar Institute of Theology",14);
INSERT INTO private_info (address,phone_no,national_id,nationality,gender,date_of_birth,age,place_of_birth,marital_status,number_of_children,emergency_contact_name,emergency_contact_phone_no,certificate_level,field_of_study,school_name,account_id) VALUES ("2636 Enim. Av.","09665088023","12/KaMaYa(N)065234","Myanmar","Male","27-07-1998",20,"Yangon","Single",0,"Ray Berg","09004688117","Bachelor","Computer Science","Myanmar Institute of Theology",15);
INSERT INTO private_info (address,phone_no,national_id,nationality,gender,date_of_birth,age,place_of_birth,marital_status,number_of_children,emergency_contact_name,emergency_contact_phone_no,certificate_level,field_of_study,school_name,account_id) VALUES ("Ap #576-1304 Nascetur Rd.","09212147713","12/KaMaYa(N)065234","Myanmar","Male","24-06-2003",38,"Yangon","Single",0,"Vera Lewis","09031314356","Bachelor","Computer Science","Myanmar Institute of Theology",16);

//Admin Private Info
INSERT INTO private_info (address,phone_no,national_id,nationality,gender,date_of_birth,age,place_of_birth,marital_status,number_of_children,emergency_contact_name,emergency_contact_phone_no,certificate_level,field_of_study,school_name,account_id) VALUES ("Kamaryut Ts, Yangon","09971058319","12/KaMaYa(N)067949","Myanmar","Male","05-12-2001",21,"Phar Khant","Single",0,"Aye Yee","0995566373","Bachelor","Computer Science","Myanmar Institute of Theology",17);

//Employee Job Profile Info 
INSERT INTO job_profile_info (job_title,salary ,work_email,work_phone_no,account_id) VALUES ("Tech Lead",800000 ,"enim@gmail.org","09637807257",1);
INSERT INTO job_profile_info (job_title,salary ,work_email,work_phone_no,account_id) VALUES ("Software Engineer",1100000 ,"ac.mattis@gmail.org","09616149064",2);
INSERT INTO job_profile_info (job_title,salary ,work_email,work_phone_no,account_id) VALUES ("Software Engineer",400000 ,"nullam.velit.dui@gmail.org","09782769847",3);
INSERT INTO job_profile_info (job_title,salary ,work_email,work_phone_no,account_id) VALUES ("Software Engineer",1800000 ,"quam.elementum@gmail.org","09688473767",4);
INSERT INTO job_profile_info (job_title,salary ,work_email,work_phone_no,account_id) VALUES ("Software Engineer",1300000 ,"ut.erat@gmail.org","09589985241",5);
INSERT INTO job_profile_info (job_title,salary ,work_email,work_phone_no,account_id) VALUES ("Software Engineer",1300000 ,"duis.cursus@gmail.org","09225850352",6);
INSERT INTO job_profile_info (job_title,salary ,work_email,work_phone_no,account_id) VALUES ("Software Engineer",1400000 ,"enim.nec@gmail.com","09832264316",7);
INSERT INTO job_profile_info (job_title,salary ,work_email,work_phone_no,account_id) VALUES ("Software Engineer",700000 ,"nunc@gmail.org","09632349643",8);
INSERT INTO job_profile_info (job_title,salary ,work_email,work_phone_no,account_id) VALUES ("Software Engineer",1800000 ,"hendrerit.donec@gmail.com","09221279701",9);
INSERT INTO job_profile_info (job_title,salary ,work_email,work_phone_no,account_id) VALUES ("Software Engineer",1300000 ,"sed.hendrerit@gmail.org","09527372686",10);
INSERT INTO job_profile_info (job_title,salary ,work_email,work_phone_no,account_id) VALUES ("Software Engineer",600000 ,"sed.pede@gmail.org","09122365543",11);

//HR Job Profile Info
INSERT INTO job_profile_info (job_title,salary ,work_email,work_phone_no,account_id) VALUES ("Software Engineer",650000 ,"sed.pede@gmail.org","09122365543",12);
INSERT INTO job_profile_info (job_title,salary ,work_email,work_phone_no,account_id) VALUES ("Software Engineer",1750000 ,"sed.eget@gmail.com","09627678721",13);
INSERT INTO job_profile_info (job_title,salary ,work_email,work_phone_no,account_id) VALUES ("Software Engineer",900000 ,"arcu.sed@gmail.org","09475004346",14);
INSERT INTO job_profile_info (job_title,salary ,work_email,work_phone_no,account_id) VALUES ("Software Engineer",1850000 ,"convallis.est@gmail.org","09290265842",15);
INSERT INTO job_profile_info (job_title,salary ,work_email,work_phone_no,account_id) VALUES ("Software Engineer",650000 ,"mauris.elit@gmail.org","09464381620",16); 

//Admin Job Profile Info
INSERT INTO job_profile_info (job_title,salary ,work_email,work_phone_no,account_id) VALUES ("Web Developer",350000 ,"christopherlonetoe.openfor@gmail.com","09971058319",17);

//Employee Leave Request
//Insert into leave_request (leave_title, leave_type, reason_for_leave, start_data, end_date, total_days, partial_day_hours) values 
//("Fever","Compensatory Leave","Stomach Pain","10-04-2023","13-04-2023",4,0),
//("Fever","Unpaid Leave","Back Pain","03-05-2023","04-05-2023",2,0),
//("Vacation","Paid Leave","Vacation","29-05-2023","30-05-2023",3,0),
//("Fever","Sick Leave","Back Pain","29-07-2022","02-04-2023",0,0),
//("Urgent Help","Unpaid Leave","Vacation","05-10-2022","17-03-2023",10,0);