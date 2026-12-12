create database managemotel
character set utf8mb4
collate utf8mb4_unicode_ci;
use managemotel;

create table Rooms (
id int primary key auto_increment not null,
statusRoom varchar(30) not null
);

create table RentedRooms (
id int primary key auto_increment not null,
idRoom int not null unique,
nameRenter varchar(255) not null, 
phone varchar(255) not null,
dateStart date not null,
paymentMethod varchar(255) not null,
note varchar(200) null,
nameApprover varchar(255) not null,
foreign key (idRoom) references Rooms(id)
);


create table Admins(
id int(11) primary key auto_increment,
account varchar(255) not null unique,
password varchar(255) not null,
firstName varchar(255) not null,
lastName varchar(255) not null,
email varchar(255) not null unique,
phone varchar(255) not null unique, 
address varchar(255) not null
);

-- 1. Thêm 3 Admin mẫu
INSERT INTO Admins (account, password, firstName, lastName, email, phone, address) VALUES
('admin01', '123456', N'Minh', N'Trần Văn', 'admin01@motel.local', '0912345678', N'Số 12, Cầu Giấy, Hà Nội'),
('admin02', '123456', N'Lan', N'Nguyễn Thị', 'admin02@motel.local', '0923456789', N'Số 45, Nam Từ Liêm, Hà Nội'),
('admin03', '123456', N'Hùng', N'Lê Quang', 'admin03@motel.local', '0934567890', N'Số 88, Đống Đa, Hà Nội');

-- 2. Thêm 20 phòng trọ, trạng thái mặc định đều là 'Trống'
INSERT INTO Rooms (statusRoom) VALUES
('Trống'), ('Trống'), ('Trống'), ('Trống'), ('Trống'),
('Trống'), ('Trống'), ('Trống'), ('Trống'), ('Trống'),
('Trống'), ('Trống'), ('Trống'), ('Trống'), ('Trống'),
('Trống'), ('Trống'), ('Trống'), ('Trống'), ('Trống');
