drop database carsshop;

create database carsshop;

use carsshop;


create table marks
(
    id   int not null auto_increment primary key,
    mark varchar(20) unique
);

create table cars
(
    id      INT         NOT NULL auto_increment primary key,
    mark_id INT         NOT NULL,
    model   varchar(20) NOT NULL,
    price   INT         NOT NULL,
    foreign key (mark_id) references marks (id)
);

CREATE TABLE clients
(

    id    INT AUTO_INCREMENT NOT NULL,
    name  VARCHAR(30),
    age   TINYINT,
    phone VARCHAR(15),
    PRIMARY KEY (id)
);

create table orders
(
    id        int not null primary key auto_increment,
    car_id    int not null,
    client_id int not null,
    foreign key (car_id) references cars (id),
    foreign key (client_id) references clients (id)
);

INSERT into marks(mark)
values ('Audi');
INSERT into marks(mark)
values ('Porsche');

insert into cars(mark_id, model, price)
values (1, 'A5', 50000);
insert into cars(mark_id, model, price)
values (2, 'panamera', 100000);
insert into cars(mark_id, model, price)
values (2, 'caymen S', 88000);

insert into clients(name, age)
values ('petro', 20),
       ('vasya', 25),
       ('vitaly', 75);

insert into orders(car_id, client_id)
values (1, 1),
       (2, 2),
       (1, 3);

create table translateInfo
(
    id int not null primary key auto_increment,
    nameEnglish varchar(100),
    nameUkrainian varchar(100)
);

drop table translateinfo;

insert into translateinfo (nameEnglish, nameUkrainian) values ('World', 'Світ');
insert into translateinfo (nameEnglish, nameUkrainian) values ('Spring', 'Весна');
insert into translateinfo (nameEnglish, nameUkrainian) values ('Buds', 'Бруньки');
insert into translateinfo (nameEnglish, nameUkrainian) values ('Stream', 'Струмок');
insert into translateinfo (nameEnglish, nameUkrainian) values ('Snowdrop', 'Підсніжник');
insert into translateinfo (nameEnglish, nameUkrainian) values ('April', 'Квітень');
insert into translateinfo (nameEnglish, nameUkrainian) values ('Warmth', 'Тепло');
insert into translateinfo (nameEnglish, nameUkrainian) values ('Bloom', 'Цвітіння');
insert into translateinfo (nameEnglish, nameUkrainian) values ('Thaw', 'Відлига');
insert into translateinfo (nameEnglish, nameUkrainian) values ('Birds', 'Птахи');
insert into translateinfo (nameEnglish, nameUkrainian) values ('Sun', 'Сонце');
insert into translateinfo (nameEnglish, nameUkrainian) values ('May', 'Травень');
insert into translateinfo (nameEnglish, nameUkrainian) values ('Vacation', 'Відпустка');
insert into translateinfo (nameEnglish, nameUkrainian) values ('Sea', 'Море');
insert into translateinfo (nameEnglish, nameUkrainian) values ('Beach', 'Пляж');
insert into translateinfo (nameEnglish, nameUkrainian) values ('River', 'Річка');
insert into translateinfo (nameEnglish, nameUkrainian) values ('Swimming', 'Купання');
insert into translateinfo (nameEnglish, nameUkrainian) values ('Sunbathing', 'Засмага');
insert into translateinfo (nameEnglish, nameUkrainian) values ('Berries', 'Ягоди');
insert into translateinfo (nameEnglish, nameUkrainian) values ('Fruits', 'Фрукти');