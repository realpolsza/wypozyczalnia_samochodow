-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Feb 01, 2026 at 11:03 PM
-- Wersja serwera: 10.4.32-MariaDB
-- Wersja PHP: 8.0.30

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `carservice`
--

-- --------------------------------------------------------

--
-- Struktura tabeli dla tabeli `cars`
--

CREATE TABLE `cars` (
  `id` int(11) NOT NULL,
  `brand` varchar(25) NOT NULL,
  `model` varchar(25) NOT NULL,
  `year` int(11) NOT NULL,
  `engine` varchar(20) NOT NULL,
  `fuel` varchar(20) NOT NULL,
  `image_path` text NOT NULL,
  `price` int(11) NOT NULL,
  `description` text NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `cars`
--

INSERT INTO `cars` (`id`, `brand`, `model`, `year`, `engine`, `fuel`, `image_path`, `price`, `description`) VALUES
(1, 'Porsche', '911 Carrera', 2018, '3.0L Twin Turbo', 'Benzyna', 'photo1.jpg', 900, 'Ikona sportowych samochodów, znana z charakterystycznego designu i osiągów, napędzana sześciocylindrowym silnikiem bokser z podwójnym turbodoładowaniem, oferująca moc od 385 KM'),
(2, 'Mercedes', 'C-Class Coupé (C204)', 2015, '6.3L V8', 'Benzyna', 'photo2.jpg', 600, 'Mercedes Klasy C to pojazd z segmentu D (klasa średnia, grupa premium), który łączy sportowy charakter z elegancją.'),
(3, 'Audi', 'RS7', 2017, '4.0L BiTurbo', 'Benzyna', 'photo3.jpg', 400, 'Luksusowy model o nadwoziu pięciodrzwiowego coupe, klasyfikowany pomiędzy segmentem E (wyższa klasa średnia) i segmentem G (auta sportowe)'),
(8, 'Seat', 'Alhambra', 2004, '1.9 TDI', 'Diesel', 'car_64949ca9-7ff2-49dc-9604-79a7eb9ff988.jpg', 50, 'Klasyczne auto rodzinne'),
(12, 'Toyota', 'Yaris', 2023, '1.5 Hybrid', 'Hybryda', 'car_027fa365-0e67-4cb7-941b-c3bcd7e3d481.jpg', 120, 'Niezawodne i oszczędne auto miejskie. Idealne na dojazdy do pracy i krótkie wycieczki. Automatyczna skrzynia biegów'),
(13, 'Volkswagen', 'Golf VIII', 2022, '1.5 TSI', 'Benzyna', 'car_5bb13282-afd5-4167-a315-a6b3fc7015fc.jpg', 190, 'Klasyka gatunku. Nowoczesne wnętrze, świetne prowadzenie i bogate wyposażenie. Doskonały wybór na każdą okazję.'),
(14, 'Kia', 'Sportage', 2023, '1.6 T-GDI', 'Benzyna', 'car_4363318a-3eff-42a3-8c0c-16cc90946cbc.jpg', 260, 'Nowoczesny SUV z dynamiczną sylwetką. Duży bagażnik i przestronna tylna kanapa sprawiają, że to idealne auto rodzinne.'),
(15, 'BMW', 'Seria 3', 2021, '2.0 Diesel', 'Diesel', 'car_d8fa7ee6-b718-4f62-882c-3b441dad41d7.jpg', 350, 'Połączenie sportowego charakteru z elegancją. Skórzana tapicerka i dynamiczny silnik diesla zapewniający niskie spalanie w trasie.'),
(16, 'Ford', 'Mustang GT', 2020, '5.0 V8', 'Benzyna', 'car_806b60b1-7274-4012-89c2-d57ba60c116f.jpg', 650, 'Legenda amerykańskiej motoryzacji. Potężny silnik V8, niesamowite brzmienie i niezapomniane wrażenia z jazdy.'),
(17, 'Tesla', 'Model 3', 2023, 'Electric', 'Elektryczny', 'car_40c2ad8d-447b-4264-ad7e-2957181c48c3.jpg', 450, 'Przyszłość motoryzacji. Błyskawiczne przyspieszenie, minimalistyczne wnętrze i duży zasięg na jednym ładowaniu.'),
(18, 'Fiat', '500', 2021, '1.0 Hybrid', 'Hybryda', 'car_2985de74-c202-45c1-96a4-b0e7ec7d0f75.jpg', 90, 'Ikona stylu. Idealny do manewrowania w ciasnych uliczkach i łatwego parkowania. Wersja z miękką hybrydą.'),
(19, 'Audi', 'Q7 S-Line', 2022, '3.0 TDI Quattro', 'Diesel', 'car_0be2f1f4-dd3c-4b04-a298-e5d3051a2332.jpg', 550, 'Potężny, 7-osobowy SUV klasy premium. Napęd na cztery koła, pneumatyczne zawieszenie i najwyższy komfort podróży.'),
(20, 'Volkswagen', 'Multivan T6.1', 2020, '2.0 TDI', 'Diesel', 'car_802e6233-5d99-464b-9613-4a5709ec9007.jpg', 400, 'Idealne rozwiązanie na wyjazdy wakacyjne lub podróże służbowe w większym gronie. Przestronne wnętrze i stolik w środku.'),
(21, 'Mazda', 'MX-5', 2023, '2.0 SkyActiv-G', 'Benzyna', 'car_e9892513-8ed1-4902-89e1-13331ef82fd4.jpg', 300, 'Legendarny roadster. Poczuj wiatr we włosach i czerp radość z każdego zakrętu. Tylny napęd i lekka konstrukcja.'),
(22, 'Hyundai', 'i30 N', 2022, '2.0 T-GDI', 'Benzyna', 'car_795d5d69-4ff9-4ff5-8b83-967a13f75e4b.jpg', 320, 'Samochód stworzony z myślą o emocjach. Tryb N, strzelający wydech i sportowe fotele kubełkowe.'),
(23, 'Volvo', 'XC60', 2021, 'B4 Mild Hybrid', 'Diesel', 'car_1dd42dc5-d3c7-4729-b865-f29d9df15a07.jpg', 380, 'Synonim bezpieczeństwa i skandynawskiego designu. Bardzo wygodne fotele i systemy wspomagające kierowcę.');

-- --------------------------------------------------------

--
-- Struktura tabeli dla tabeli `faq`
--

CREATE TABLE `faq` (
  `id` int(11) NOT NULL,
  `questions` text DEFAULT NULL,
  `answers` text DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `faq`
--

INSERT INTO `faq` (`id`, `questions`, `answers`) VALUES
(1, 'Jak mogę zarezerwować samochód?', 'Rezerwacja samochodu jest prosta. Zaloguj się na swoje konto, wybierz interesujący Cię pojazd z naszej floty, określ daty wynajmu i potwierdź rezerwację. Po dokonaniu rezerwacji otrzymasz potwierdzenie rezerwacji na ekranie.'),
(2, 'Czy potrzebuję prawa jazdy, aby wynająć samochód?', 'Tak, wymagamy ważnego prawa jazdy kategorii B. Minimalny wiek kierowcy wynosi 21 lat, a niektóre pojazdy mogą wymagać wyższego wieku lub dodatkowego doświadczenia..'),
(3, 'Co zrobić w przypadku wypadku lub uszkodzenia samochodu?', 'W przypadku wypadku lub uszkodzenia samochodu natychmiast skontaktuj się z naszą obsługą klienta. Wypożyczony samochód powinien być zwrócony z kompletnym raportem uszkodzeń i, jeśli to możliwe, dokumentacją zdarzenia.'),
(10, 'Czy obowiązuje limit kilometrów?', 'W większości naszych ofert nie stosujemy limitu kilometrów. Możesz podróżować swobodnie, chyba że w szczegółach konkretnej promocji zaznaczono inaczej.'),
(11, 'Z jaką ilością paliwa otrzymuję samochód?', 'Stosujemy zasadę \"pełny za pełny\". Otrzymujesz auto z pełnym bakiem i prosimy o zwrot z taką samą ilością paliwa.'),
(12, 'Czy mogę wyjechać wynajętym autem za granicę?', 'Tak, wyjazd do krajów Unii Europejskiej jest możliwy, ale wymaga wcześniejszego zgłoszenia tego faktu pracownikowi wypożyczalni podczas odbioru auta.'),
(13, 'Czy istnieje możliwość podstawienia samochodu pod wskazany adres?', 'Tak, oferujemy usługę \"Door-to-door\" za dodatkową opłatą. Możemy podstawić auto pod dom, biuro lub na lotnisko.');

-- --------------------------------------------------------

--
-- Struktura tabeli dla tabeli `rentals`
--

CREATE TABLE `rentals` (
  `id` int(11) NOT NULL,
  `user_id` int(11) NOT NULL,
  `car_id` int(11) NOT NULL,
  `date_start` date NOT NULL,
  `date_end` date NOT NULL,
  `total_price` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `rentals`
--

INSERT INTO `rentals` (`id`, `user_id`, `car_id`, `date_start`, `date_end`, `total_price`) VALUES
(28, 52, 1, '2026-02-19', '2026-02-28', 8100),
(29, 52, 1, '2026-02-01', '2026-02-02', 900),
(31, 53, 2, '2026-02-19', '2026-03-08', 10200),
(32, 53, 3, '2026-02-01', '2026-02-02', 400),
(33, 52, 3, '2026-02-03', '2026-02-04', 400),
(34, 52, 8, '2026-02-01', '2026-02-02', 50);

-- --------------------------------------------------------

--
-- Struktura tabeli dla tabeli `users`
--

CREATE TABLE `users` (
  `id` int(11) NOT NULL,
  `name` varchar(25) NOT NULL,
  `surname` varchar(50) NOT NULL,
  `email` varchar(100) NOT NULL,
  `password` varchar(255) NOT NULL,
  `is_admin` tinyint(1) NOT NULL DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `users`
--

INSERT INTO `users` (`id`, `name`, `surname`, `email`, `password`, `is_admin`) VALUES
(11, 'Adam', 'Mada', 'mada@wp.pl', 'Haslo123', 0),
(15, 'Piotr', 'Kowalczyk', 'piotr@onet.pl', 'Haslo123', 0),
(27, 'Marek', 'Nowak', 'nowak@onet.pl', 'haslo123', 0),
(40, 'testowy', 'test', 'tescik@tescik.pl', 'Test123', 0),
(41, 'Adam', 'Tomaszewski', 'a.tomaszewski@gmail.com', 'Haslo123', 0),
(42, 'Jan', 'Kowalski', 'admin@wypozyczalnia.pl', 'admin123', 1),
(43, 'Anna', 'Nowak', 'anna.nowak@gmail.com', 'haslo123', 0),
(44, 'Piotr', 'Wiśniewski', 'p.wiśniewski@firma.pl', 'Haslo123', 0),
(45, 'Katarzyna', 'Wójcik', 'kasia.w@wp.pl', 'kasia2024', 0),
(46, 'Michał', 'Zieliński', 'michal.zielinski@onet.pl', 'pass1234', 0),
(47, 'Tomasz', 'Kamiński', 'tomasz.kaminski@interia.pl', 'tomek123', 0),
(48, 'Magdalena', 'Lewandowska', 'magda.lewandowska@yahoo.com', 'magda2000', 0),
(49, 'Robert', 'Dąbrowski', 'robert.d@poczta.fm', 'rower1', 0),
(50, 'Ewa', 'Szymańska', 'ewa.szymanska@gmail.com', 'EwaSzymanska!', 0),
(51, 'Krzysztof', 'Jankowski', 'krzysiek.j@wp.pl', 'polskaGola', 0),
(52, 'Adam', 'Niezgódka', 'root@wypozyczalnia.pl', 'root', 1),
(53, 'Bartłomiej', 'Szymański', 'barteksz@onet.pl', 'Bartek123', 0);

--
-- Indeksy dla zrzutów tabel
--

--
-- Indeksy dla tabeli `cars`
--
ALTER TABLE `cars`
  ADD PRIMARY KEY (`id`);

--
-- Indeksy dla tabeli `faq`
--
ALTER TABLE `faq`
  ADD PRIMARY KEY (`id`);

--
-- Indeksy dla tabeli `rentals`
--
ALTER TABLE `rentals`
  ADD PRIMARY KEY (`id`),
  ADD KEY `idx_user_id` (`user_id`),
  ADD KEY `idx_car_id` (`car_id`);

--
-- Indeksy dla tabeli `users`
--
ALTER TABLE `users`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `email` (`email`) USING BTREE;

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `cars`
--
ALTER TABLE `cars`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=25;

--
-- AUTO_INCREMENT for table `faq`
--
ALTER TABLE `faq`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=14;

--
-- AUTO_INCREMENT for table `rentals`
--
ALTER TABLE `rentals`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=35;

--
-- AUTO_INCREMENT for table `users`
--
ALTER TABLE `users`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=55;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `rentals`
--
ALTER TABLE `rentals`
  ADD CONSTRAINT `fk_rentals_car` FOREIGN KEY (`car_id`) REFERENCES `cars` (`id`) ON DELETE CASCADE,
  ADD CONSTRAINT `fk_rentals_user` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`) ON DELETE CASCADE;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
