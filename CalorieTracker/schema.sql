-- 1. Krijo databazën
CREATE DATABASE IF NOT EXISTS calorie_tracker;
USE calorie_tracker;

-- 2. Tabela: users
CREATE TABLE users (
    user_id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    email VARCHAR(100),
    password_hash VARCHAR(100),
    age INT,
    weight DOUBLE,
    height DOUBLE,
    subscription_date DATE,
    daily_calorie_limit INT,
    role VARCHAR(20)
);

-- 3. Tabela: food_entries
CREATE TABLE food_entries (
    entry_id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT,
    date DATE,
    product_name VARCHAR(100),
    calories INT,
    price DOUBLE,
    FOREIGN KEY (user_id) REFERENCES users(user_id)
);

-- 4. Tabela: exercises
CREATE TABLE exercises (
    exercise_id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT,
    date DATE,
    type VARCHAR(50),
    duration_minutes INT,
    calories_burned INT,
    FOREIGN KEY (user_id) REFERENCES users(user_id)
);

-- 5. Tabela: health_monitoring
CREATE TABLE health_monitoring (
    monitor_id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT,
    date DATE,
    blood_pressure VARCHAR(20),
    heart_rate INT,
    notes TEXT,
    FOREIGN KEY (user_id) REFERENCES users(user_id)
);

-- 6. Tabela: tasks
CREATE TABLE tasks (
    task_id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT,
    trainer_id INT,
    start_date DATE,
    end_date DATE,
    description TEXT,
    FOREIGN KEY (user_id) REFERENCES users(user_id),
    FOREIGN KEY (trainer_id) REFERENCES users(user_id)
);
