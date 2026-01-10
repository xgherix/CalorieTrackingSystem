-- =====================================================
-- 1. KRIJIMI I DATABASE
-- =====================================================
CREATE DATABASE IF NOT EXISTS calorie_tracker
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE calorie_tracker;

-- =====================================================
-- 2. TABELA USERS (ENTITETI QENDROR)
-- =====================================================
CREATE TABLE users (
    user_id INT AUTO_INCREMENT PRIMARY KEY,

    username VARCHAR(50) NOT NULL UNIQUE,
    email VARCHAR(100) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,

    role ENUM('USER', 'ADMIN', 'TRAINER', 'DOCTOR')
        NOT NULL DEFAULT 'USER',

    age INT NULL,
    weight DOUBLE NULL,
    height DOUBLE NULL,

    subscription_date DATE NOT NULL,
    daily_calorie_limit INT NOT NULL DEFAULT 2500,

    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- =====================================================
-- 3. TABELA FOOD_ENTRIES
-- =====================================================
CREATE TABLE food_entries (
    entry_id INT AUTO_INCREMENT PRIMARY KEY,

    user_id INT NOT NULL,
    date DATE NOT NULL,

    product_name VARCHAR(100) NOT NULL,
    calories INT NOT NULL CHECK (calories > 0),
    price DOUBLE NOT NULL DEFAULT 0,

    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_food_user
        FOREIGN KEY (user_id)
        REFERENCES users(user_id)
        ON DELETE CASCADE
);

CREATE INDEX idx_food_user_date
    ON food_entries(user_id, date);

-- =====================================================
-- 4. TABELA EXERCISES
-- =====================================================
CREATE TABLE exercises (
    exercise_id INT AUTO_INCREMENT PRIMARY KEY,

    user_id INT NOT NULL,
    date DATE NOT NULL,

    type ENUM(
        'RUNNING',
        'WALKING',
        'CYCLING',
        'SWIMMING',
        'GYM',
        'OTHER'
    ) NOT NULL,

    duration_minutes INT NOT NULL CHECK (duration_minutes > 0),
    calories_burned INT NOT NULL CHECK (calories_burned > 0),

    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_exercise_user
        FOREIGN KEY (user_id)
        REFERENCES users(user_id)
        ON DELETE CASCADE
);

CREATE INDEX idx_exercise_user_date
    ON exercises(user_id, date);

-- =====================================================
-- 5. TABELA HEALTH_MONITORING
-- =====================================================
CREATE TABLE health_monitoring (
    monitor_id INT AUTO_INCREMENT PRIMARY KEY,

    user_id INT NOT NULL,
    date DATE NOT NULL,

    blood_pressure VARCHAR(20) NOT NULL,
    heart_rate INT NULL CHECK (heart_rate > 0),
    notes VARCHAR(255),

    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_health_user
        FOREIGN KEY (user_id)
        REFERENCES users(user_id)
        ON DELETE CASCADE
);

CREATE INDEX idx_health_user_date
    ON health_monitoring(user_id, date);

-- =====================================================
-- 6. TABELA TASKS (TRAINER → USER)
-- =====================================================
CREATE TABLE tasks (
    task_id INT AUTO_INCREMENT PRIMARY KEY,

    user_id INT NOT NULL,
    trainer_id INT NOT NULL,

    start_date DATE NOT NULL,
    end_date DATE NOT NULL,
    description VARCHAR(255) NOT NULL,

    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_task_user
        FOREIGN KEY (user_id)
        REFERENCES users(user_id)
        ON DELETE CASCADE,

    CONSTRAINT fk_task_trainer
        FOREIGN KEY (trainer_id)
        REFERENCES users(user_id)
        ON DELETE CASCADE
);

CREATE INDEX idx_task_user
    ON tasks(user_id);

CREATE INDEX idx_task_trainer
    ON tasks(trainer_id);