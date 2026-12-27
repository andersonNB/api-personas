CREATE TABLE IF NOT EXISTS persons (
                                       identification_number VARCHAR(15)  NOT NULL,
    name                  VARCHAR(255) NOT NULL,
    email                 VARCHAR(255) NOT NULL,
    PRIMARY KEY (identification_number)
    );