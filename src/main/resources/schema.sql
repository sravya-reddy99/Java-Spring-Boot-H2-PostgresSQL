DROP TABLE IF EXISTS run;

-- CREATE TABLE IF NOT EXISTS Run (
--     id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
--     title VARCHAR(255) NOT NULL,
--     started_on TIMESTAMP NOT NULL,
--     ended_on TIMESTAMP NOT NULL,
--     miles INT NOT NULL,
--     location VARCHAR(255) NOT NULL
-- );

CREATE TABLE IF NOT EXISTS run (
    id SERIAL PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    started_on TIMESTAMP NOT NULL,
    ended_on TIMESTAMP NOT NULL,
    miles INT NOT NULL,
    location VARCHAR(255) NOT NULL
    -- version INT
);
