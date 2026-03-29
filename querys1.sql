-- Active: 1721402610559@@127.0.0.1@3306@lab1


### Step 1: Create Tables


-- Create Books table
CREATE TABLE Books (
    book_id INT PRIMARY KEY,+
    title VARCHAR(100),
    author VARCHAR(100),
    price DECIMAL(10, 2),
    status VARCHAR(10) CHECK (status IN ('Available', 'Issued')),
    total_copies INT
);

-- Create Users table
CREATE TABLE Users (
    user_id INT PRIMARY KEY,
    name VARCHAR(100),
    email VARCHAR(100), 
    phone VARCHAR(15)
);

-- Create IssuedBooks table
CREATE TABLE IssuedBooks (
    issue_id INT PRIMARY KEY,
    book_id INT,
    user_id INT,
    issue_date DATE,
    return_date DATE,
    FOREIGN KEY (book_id) REFERENCES Books(book_id),
    FOREIGN KEY (user_id) REFERENCES Users(user_id)
);


sql -- Insert sample books
INSERT INTO Books (book_id, title, author, price, status, total_copies)
VALUES
(1, 'Book Title 1', 'Author 1', 15.99, 'Available', 10),
(2, 'Book Title 2', 'Author 2', 12.50, 'Available', 5);

-- Insert sample users
INSERT INTO Users (user_id, name, email, phone) VALUES
(1, 'User 1', 'user1@example.com', '1234567890'),
(2, 'User 2', 'user2@example.com', '0987654321');


### Step 3: Create Procedures

Write PL/SQL procedures to manage the library system.

#### Procedure to Issue a Book

sql
CREATE OR REPLACE PROCEDURE issue_book(p_book_id INT, p_user_id INT) IS
BEGIN
    UPDATE Books
    SET status = 'Issued'
    WHERE book_id = p_book_id;

    INSERT INTO IssuedBooks (issue_id, book_id, user_id, issue_date, return_date)
    VALUES (IssuedBooks_seq.NEXTVAL, p_book_id, p_user_id, SYSDATE, NULL);
    
    DBMS_OUTPUT.PUT_LINE('Book issued successfully.');
EXCEPTION
    WHEN OTHERS THEN
        DBMS_OUTPUT.PUT_LINE('Error: ' || SQLERRM);
END;
/


#### Procedure to Return a Book

sql
CREATE OR REPLACE PROCEDURE return_book(p_book_id INT) IS
BEGIN
    UPDATE Books
    SET status = 'Available'
    WHERE book_id = p_book_id;

    UPDATE IssuedBooks
    SET return_date = SYSDATE
    WHERE book_id = p_book_id AND return_date IS NULL;
    
    DBMS_OUTPUT.PUT_LINE('Book returned successfully.');
EXCEPTION
    WHEN OTHERS THEN
        DBMS_OUTPUT.PUT_LINE('Error: ' || SQLERRM);
END;
/


### Step 4: Usage Examples

To issue a book to a user:

sql
EXEC issue_book(1, 1);


To return a book:

sql
EXEC return_book(1);


