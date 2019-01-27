CREATE TABLE movies (
    id INT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
    local_title VARCHAR(255) NOT NULL,
    original_title VARCHAR(255) NULL,
    duration INT UNSIGNED NULL,
    year INT UNSIGNED NULL,
    medium VARCHAR(255) NULL,
    original_version BOOLEAN DEFAULT 'false',
    translated BOOLEAN DEFAULT 'false',
    subtitled BOOLEAN DEFAULT 'false',
    viewed BOOLEAN DEFAULT 'false',
    cover_url VARCHAR(1023) NULL,
    cover_color CHAR(7) NULL,
    backdrop_url VARCHAR(1023) NULL,
    backdrop_color CHAR(7) NULL,
    loaned_to VARCHAR(255) NULL,
    loan_date DATE NULL,
    tmdb_id INT UNSIGNED NULL
);
