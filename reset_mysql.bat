@echo off
cd "C:\Program Files\MySQL\MySQL Server 8.0\bin"
mysql -u root -e "ALTER USER 'root'@'localhost' IDENTIFIED WITH mysql_native_password BY 'root';"
mysql -u root -proot -e "FLUSH PRIVILEGES;"
echo MySQL root password reset to 'root'
pause