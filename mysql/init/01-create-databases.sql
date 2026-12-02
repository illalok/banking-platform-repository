CREATE DATABASE IF NOT EXISTS user_db;
CREATE DATABASE IF NOT EXISTS account_db;
CREATE DATABASE IF NOT EXISTS transaction_db;

GRANT ALL PRIVILEGES ON user_db.* TO 'banking'@'%';
GRANT ALL PRIVILEGES ON account_db.* TO 'banking'@'%';
GRANT ALL PRIVILEGES ON transaction_db.* TO 'banking'@'%';
FLUSH PRIVILEGES;
