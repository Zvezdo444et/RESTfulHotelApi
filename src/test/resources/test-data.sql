INSERT INTO hotel (id, name, description, brand, phone, email, check_in, check_out,
                    house_number, street, city, country, post_code)
VALUES
(10, 'DoubleTree by Hilton Minsk', 'Luxurious hotel', 'Hilton', '+375173098000',
 'info@hilton.com', '14:00', '12:00', 9, 'Pobediteley Avenue', 'Minsk', 'Belarus', '220004'),

(11, 'Test Hotel Frankfurt', 'Test hotel in Germany', 'TestBrand', '+4969123456',
 'test@hotel.de', '15:00', '11:00', 10, 'Main Street', 'Frankfurt', 'Germany', '60311');

INSERT INTO hotel_amenities (hotel_id, amenity) VALUES (10, 'WiFi'), (10, 'Parking'), (11, 'WiFi');