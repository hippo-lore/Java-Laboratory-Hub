INSERT INTO vehicles (brand, model, production_year, max_speed)
SELECT * FROM (VALUES
('Toyota','Corolla',2022,180),
('Tesla','Model 3',2023,225),
('BMW','X5',2021,250),
('Volkswagen','Golf',2020,220),
('Ford','Focus',2019,210),
('Mercedes-Benz','C-Class',2024,250),
('Audi','A4',2022,240),
('Volvo','XC60',2023,230),
('Skoda','Octavia',2021,215),
('Honda','Civic',2020,200)
) AS seed(brand,model,production_year,max_speed)
WHERE NOT EXISTS (SELECT 1 FROM vehicles);
