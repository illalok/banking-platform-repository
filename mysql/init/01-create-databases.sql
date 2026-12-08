
-- Create the three application databases.

CREATE DATABASE IF NOT EXISTS user_db
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_0900_ai_ci;

CREATE DATABASE IF NOT EXISTS account_db
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_0900_ai_ci;

CREATE DATABASE IF NOT EXISTS transaction_db
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_0900_ai_ci;

-- Grant the banking application user access to all three databases.

GRANT ALL PRIVILEGES ON user_db.* TO 'banking'@'%';

GRANT ALL PRIVILEGES ON account_db.* TO 'banking'@'%';

GRANT ALL PRIVILEGES ON transaction_db.* TO 'banking'@'%';
