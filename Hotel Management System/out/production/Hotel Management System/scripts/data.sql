USE hotel_db;

INSERT INTO Guests (name, phone, email, address)
VALUES
('John Doe', '123-456-7890', 'johndoe@example.com', '123 Main St, Cityville'),
('Jane Smith', '987-654-3210', 'janesmith@example.com', '456 Oak Ave, Townsville'),
('Alice Johnson', '555-123-4567', 'alicej@example.com', '789 Pine Rd, Villagetown');


INSERT INTO Rooms (room_type, price_per_night, availability)
VALUES
('Single', 100.00, TRUE),
('Double', 150.00, TRUE),
('Suite', 300.00, TRUE);


INSERT INTO Bookings (guest_id, room_id, check_in_date, check_out_date, total_price)
VALUES
(1, 1, '2024-09-15', '2024-09-18', 300.00),  -- John Doe booking a Single room for 3 nights
(2, 2, '2024-09-20', '2024-09-22', 300.00),  -- Jane Smith booking a Double room for 2 nights
(3, 3, '2024-10-01', '2024-10-05', 1200.00); -- Alice Johnson booking a Suite for 4 nights


INSERT INTO Payments (booking_id, amount, payment_date, payment_method)
VALUES
(1, 300.00, '2024-09-14', 'Credit Card'),
(2, 300.00, '2024-09-19', 'Debit Card'),
(3, 1200.00, '2024-09-30', 'Cash');
