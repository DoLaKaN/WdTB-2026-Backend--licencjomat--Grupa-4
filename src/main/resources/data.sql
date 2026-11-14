-- Dane startowe aplikacji. Tabele tworzy Hibernate z encji, a ten plik Spring Boot uruchamia zaraz potem.
-- Kolejność sekcji uwzględnia klucze obce: najpierw tabele nadrzędne, potem podrzędne.
insert into user_account (email, display_name, role, created_at) values
    ('s736503@student.wroclaw.merito.pl', 'Mikołaj', 'USER', current_timestamp),
    ('s025131@student.wroclaw.merito.pl', 'Dariusz', 'USER', current_timestamp),
    ('s065576@student.wroclaw.merito.pl', 'Dominik', 'USER', current_timestamp);

-- ===== LAB 02 · customer =====
-- LAB 03: w danych demonstracyjnych konta zespołu reprezentują klientów (po jednym koncie na firmę).
insert into customer (tax_number, company_name, contact_email, contact_phone, user_account_id) values
    ('1234563218', 'Biuro Alfa', 'kontakt@alfa.example', '600100200', 1),
    ('9876543210', 'Magazyn Beta', 'biuro@beta.example', '600300400', 2),
    ('5260250995', 'Studio Gamma', 'kontakt@gamma.example', '600500600', 3);

-- ===== LAB 02 · product =====
insert into product (name, available_quantity, validity_days, price) values
    ('Antywirus', 2, 365, 200.00),
    ('Magazynex', 50, 365, 500.00),
    ('Pakiet Biurowy', 10, 365, 1000.00);

-- ===== LAB 02 · sale =====
-- LAB 03: sale jest encją łączącą customer i product, z danymi konkretnego zakupu licencji.
-- Biuro Alfa ma dwa produkty; Antywirus i Magazynex mają po dwóch klientów.
insert into sale (customer_id, product_id, purchased_on, license_key, expires_on, total_price, status) values
    (1, 1, '2026-10-01', 'DEMO-ANTYWIRUS-2026-001', '2027-10-01', 200.00, 'PAID'),
    (2, 2, '2026-10-12', 'DEMO-MAGAZYNEX-2026-002', '2027-10-12', 500.00, 'PAID'),
    (3, 3, '2026-10-20', 'DEMO-BIUROWY-2026-003', '2027-10-20', 1000.00, 'PAID'),
    (1, 2, '2026-10-12', 'DEMO-MAGAZYNEX-2026-004', '2027-10-12', 500.00, 'PAID'),
    (2, 1, '2026-10-15', 'DEMO-ANTYWIRUS-2026-005', '2027-10-15', 200.00, 'PAID');

-- ===== LAB 03 · pricing_rule =====
-- Rabaty dotyczą przyszłego odnowienia produktu, a nie historycznej ceny w sale.
insert into pricing_rule (product_id, name, discount_percent, valid_from, valid_until) values
    (1, 'Jesienne odnowienie Antywirusa', 15.00, '2027-09-01', '2027-10-31'),
    (2, 'Jesienne odnowienie Magazynex', 10.00, '2027-09-01', '2027-10-31'),
    (3, 'Jesienne odnowienie Pakietu Biurowego', 5.00, '2027-09-01', '2027-10-31');

-- ===== LAB 03 · notification =====
-- sale_id wskazuje zakup; odbiorcą jest klient powiązany z tym zakupem.
insert into notification (sale_id, type, scheduled_at, sent_at, message) values
    (1, 'EXPIRATION_REMINDER', '2027-09-01 09:00:00', null,
     'Licencja Antywirus dla Biura Alfa wygasa 2027-10-01.'),
    (4, 'RENEWAL_OFFER', '2027-09-12 09:00:00', null,
     'Odnowienie Magazynex dla Biura Alfa: 450.00 PLN po rabacie 10%, oferta do 2027-10-31.'),
    (3, 'EXPIRATION_REMINDER', '2027-09-20 09:00:00', null,
     'Licencja Pakiet Biurowy dla Studia Gamma wygasa 2027-10-20.');
