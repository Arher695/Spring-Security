DROP TABLE IF EXISTS persons;

CREATE TABLE persons (
    name VARCHAR(25) NOT NULL,
    surname VARCHAR(30) NOT NULL,
    age INT NOT NULL,
    phone_number VARCHAR(12),
    city_of_living VARCHAR(25),
    PRIMARY KEY (name, surname, age)
);