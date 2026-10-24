-- Dane startowe aplikacji. Tabele tworzy Hibernate z encji, a ten plik Spring Boot uruchamia zaraz potem.
-- LAB 01: dopiszcie tu konta wszystkich osób z zespołu (reguła R1.03).
-- LAB 02: dopiszcie dane do swoich tabel (kolejność: najpierw tabele, na które wskazują klucze obce).
insert into user_account (email, display_name, role, created_at) values
    ('s736503@student.wroclaw.merito.pl',   'Mikołaj',   'USER',    current_timestamp),
    ('s025131@student.wroclaw.merito.pl',  'Dariusz',  'USER',    current_timestamp),
    ('s065576@student.wroclaw.merito.pl',       'Dominik ', 'USER', current_timestamp);

-- LAB 01: Wasze konta (zmieńcie na swoje dane, rola USER)
-- insert into user_account (email, display_name, role, created_at) values
--     ('imie.nazwisko@student.merito.pl', 'Imię', 'USER', current_timestamp);

-- ===== LAB 02 · customer =====
insert into customer (tax_number, company_name, contact_email, contact_phone) values
    ('1234563218', 'Biuro Alfa', 'kontakt@alfa.example', '600100200'),
    ('9876543210', 'Magazyn Beta', 'biuro@beta.example', '600300400'),
    ('5260250995', 'Studio Gamma', 'kontakt@gamma.example', '600500600');

-- ===== LAB 02 · product =====
insert into product (name, available_quantity, validity_days, price) values
    ('Antywirus', 2, 365, 200.00),
    ('Magazynex', 50, 365, 500.00),
    ('Pakiet Biurowy', 10, 365, 1000.00);

-- ===== LAB 02 · sale =====
insert into sale (purchased_on, license_key, expires_on, total_price, status) values
    ('2026-10-01', 'DEMO-ANTYWIRUS-2026-001', '2027-10-01', 200.00, 'PAID'),
    ('2026-10-12', 'DEMO-MAGAZYNEX-2026-002', '2027-10-12', 500.00, 'PAID'),
    ('2026-10-20', 'DEMO-BIUROWY-2026-003', '2027-10-20', 1000.00, 'PAID');
