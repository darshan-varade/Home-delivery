-- phpMyAdmin SQL Dump
-- version 5.1.0
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Apr 13, 2022 at 01:19 PM
-- Server version: 10.4.19-MariaDB
-- PHP Version: 8.0.6

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `smart_home_delivery`
--

-- --------------------------------------------------------

--
-- Table structure for table `driving_licencce`
--

CREATE TABLE `driving_licencce` (
  `id` int(11) NOT NULL,
  `name` varchar(256) NOT NULL,
  `driving_licence` varchar(256) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- --------------------------------------------------------

--
-- Table structure for table `fast_food_restaurant`
--

CREATE TABLE `fast_food_restaurant` (
  `id` int(11) NOT NULL,
  `category_type` varchar(256) NOT NULL,
  `fast_food_restaurant_image` varchar(256) NOT NULL,
  `fast_food_restaurant_name` varchar(256) NOT NULL,
  `fast_food_restaurant_thali_name` varchar(256) NOT NULL,
  `food_weight` varchar(256) NOT NULL,
  `fast_food_restaurant_desc` varchar(256) NOT NULL,
  `fast_food_restaurant_price` varchar(256) NOT NULL,
  `fast_food_restaurant_time_delivery` varchar(256) NOT NULL,
  `fast_food_restaurant_rating` varchar(256) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Dumping data for table `fast_food_restaurant`
--

INSERT INTO `fast_food_restaurant` (`id`, `category_type`, `fast_food_restaurant_image`, `fast_food_restaurant_name`, `fast_food_restaurant_thali_name`, `food_weight`, `fast_food_restaurant_desc`, `fast_food_restaurant_price`, `fast_food_restaurant_time_delivery`, `fast_food_restaurant_rating`) VALUES
(1, 'FAST FOOD', 'dominos_pizza.jpg', 'Dominos Pizza', 'Panner Chilli Pizza', '1', 'Veg Pizza, Non Veg Pizza,Coke, Drinks, Snacks', '299', '30', '4');

-- --------------------------------------------------------

--
-- Table structure for table `homepage_cardview_vertical`
--

CREATE TABLE `homepage_cardview_vertical` (
  `id` int(11) NOT NULL,
  `category_type` varchar(256) NOT NULL,
  `restaurant_image` varchar(256) NOT NULL,
  `restaurant_name` varchar(256) NOT NULL,
  `restaurant_desc` varchar(256) NOT NULL,
  `restaurant_rating` varchar(256) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Dumping data for table `homepage_cardview_vertical`
--

INSERT INTO `homepage_cardview_vertical` (`id`, `category_type`, `restaurant_image`, `restaurant_name`, `restaurant_desc`, `restaurant_rating`) VALUES
(1, 'PURE VEGETARIAN', '', 'Tadka Restaurant', 'Fine Dining - South Indian, North Indian', '4'),
(2, 'NON VEGETARIAN', '', 'AI Baseer Restaurant', 'North Indian', '3'),
(3, 'SOUTH INDIAN', '', 'Dosa Plaza', 'South Indian, Dosa, Indali, Pav Bhaji', '4'),
(4, 'FAST FOOD', '', 'Dominos Pizza', 'Veg Pizza, Non-Pizza, Coke, Drink, Snacks,Chines', '3');

-- --------------------------------------------------------

--
-- Table structure for table `my_order`
--

CREATE TABLE `my_order` (
  `id` int(11) NOT NULL,
  `username` varchar(256) NOT NULL,
  `category_type` varchar(256) NOT NULL,
  `order_food_image` varchar(256) NOT NULL,
  `restaurant_name` varchar(256) NOT NULL,
  `restaurant_dish_name` varchar(256) NOT NULL,
  `food_weight` varchar(256) NOT NULL,
  `restaurant_dish_desc` varchar(256) NOT NULL,
  `restaurant_dish_price` varchar(256) NOT NULL,
  `restaurant_dish_time_delivery` varchar(256) NOT NULL,
  `restaurant_dish_rating` varchar(256) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Dumping data for table `my_order`
--

INSERT INTO `my_order` (`id`, `username`, `category_type`, `order_food_image`, `restaurant_name`, `restaurant_dish_name`, `food_weight`, `restaurant_dish_desc`, `restaurant_dish_price`, `restaurant_dish_time_delivery`, `restaurant_dish_rating`) VALUES
(44, 'nshende', 'PURE VEGETARIAN', 'user.png', 'Food On Call', 'Shudh Shakahari Thali', '', 'Pure Veg Dishes provided by Jayka Restaurant.Used well refined Oil and well Higgins.', '150', '30', '4.0'),
(45, 'nshende', 'SOUTH INDIAN', '', 'Dosa Plaza', 'Masala Dosa', '', 'South Indian, Dosa, Idali, Pav Bhaji', '80 Rs', '30 Min', '4.0'),
(46, '', '', '', '', '', '', '', '', '', ''),
(47, 'nshende', 'PURE VEGETARIAN', '', 'Food On Call', 'Asdfghjjk', '1', 'good', '12', '30', '5.0'),
(48, 'nshende', 'PURE VEGETARIAN', '', 'Food On Call', 'Asdfghjjk', '1', 'good', '12', '30', '5.0'),
(49, 'nshende', 'PURE VEGETARIAN', '', 'Food On Call', 'Shudh Shakahari Thali', '', 'Pure Veg Dishes provided by Jayka Restaurant.Used well refined Oil and well Higgins.', 'Price: 150', 'Time In Min: 30', '4.0'),
(53, 'nupuryeotkar@123', 'PURE VEGETARIAN', '', 'Annapurna Veg Plaza Restaurant', 'Dahi vada', '1', 'Dahi vada is a type of chaat originally from the indian subcontinenta and popular throughtout the south asia ', 'Price: 120', 'Time In Min: 30', '4.0'),
(55, 'nupuryeotkar@123', 'PURE VEGETARIAN', '', 'Annapurna Veg Plaza Restaurant', 'Dahi vada', '1', 'Dahi vada is a type of chaat originally from the indian subcontinenta and popular throughtout the south asia ', 'Price: ?120', 'Time In Min: 30', '4.0'),
(56, 'nshende', 'PURE VEGETARIAN', '', 'Food On Call', 'Shudh Shakahari Thali', '', 'Pure Veg Dishes provided by Jayka Restaurant.Used well refined Oil and well Higgins.', 'Price: ?150', 'Time In Min: 30', '4.0'),
(57, 'nshende', 'SOUTH INDIAN', '', 'Dosa Plaza', 'Masala Dosa', '', 'South Indian, Dosa, Idali, Pav Bhaji', 'Price: ?80', 'Time In Min: 30', '4.0');

-- --------------------------------------------------------

--
-- Table structure for table `non_veg_restaurant`
--

CREATE TABLE `non_veg_restaurant` (
  `id` int(11) NOT NULL,
  `category_type` varchar(256) NOT NULL,
  `non_veg_restaurant_image` varchar(256) NOT NULL,
  `non_veg_restaurant_name` varchar(256) NOT NULL,
  `non_veg_restaurant_thali_name` varchar(256) NOT NULL,
  `food_weight` varchar(256) NOT NULL,
  `non_veg_restaurant_desc` varchar(256) NOT NULL,
  `non_veg_restaurant_price` varchar(256) NOT NULL,
  `non_veg_restaurant_time_delivery` varchar(256) NOT NULL,
  `non_veg_restaurant_rating` varchar(256) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Dumping data for table `non_veg_restaurant`
--

INSERT INTO `non_veg_restaurant` (`id`, `category_type`, `non_veg_restaurant_image`, `non_veg_restaurant_name`, `non_veg_restaurant_thali_name`, `food_weight`, `non_veg_restaurant_desc`, `non_veg_restaurant_price`, `non_veg_restaurant_time_delivery`, `non_veg_restaurant_rating`) VALUES
(2, 'NON VEGETARIAN', 'dum_biryani.jpg', 'AI Baseer Restaurant', 'Dum Biryani', '1', 'Fast Food,North Indian,Chinese', '220 Rs', '45', '4.5');

-- --------------------------------------------------------

--
-- Table structure for table `pure_veg_restaurant`
--

CREATE TABLE `pure_veg_restaurant` (
  `id` int(11) NOT NULL,
  `category_type` varchar(256) NOT NULL,
  `pure_veg_restaurant_image` varchar(256) NOT NULL,
  `pure_veg_restaurant_name` varchar(256) NOT NULL,
  `pure_veg_restaurant_thali_name` varchar(256) NOT NULL,
  `food_weight` varchar(256) NOT NULL,
  `pure_veg_restaurant_desc` varchar(256) NOT NULL,
  `pure_veg_restaurant_price` varchar(256) NOT NULL,
  `pure_veg_restaurant_time_delivery` varchar(256) NOT NULL,
  `pure_veg_restaurant_rating` varchar(256) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Dumping data for table `pure_veg_restaurant`
--

INSERT INTO `pure_veg_restaurant` (`id`, `category_type`, `pure_veg_restaurant_image`, `pure_veg_restaurant_name`, `pure_veg_restaurant_thali_name`, `food_weight`, `pure_veg_restaurant_desc`, `pure_veg_restaurant_price`, `pure_veg_restaurant_time_delivery`, `pure_veg_restaurant_rating`) VALUES
(17, 'PURE VEGETARIAN', 'delux_thali.jpg', 'Food On Call', 'Shudh Shakahari Thali', '1', 'Pure Veg Dishes provided by Jayka Restaurant.Used well refined Oil and well Higgins.', '150', '30', '4'),
(42, 'PURE VEGETARIAN', '1588844396027.png', 'Annapurna Veg Plaza Restaurant', 'Dahi vada', '1', 'Dahi vada is a type of chaat originally from the indian subcontinenta and popular throughtout the south asia ', '120', '30', '4'),
(43, 'PURE VEGETARIAN', '1588865226799.png', 'Manali Gujrathi', 'Wada Pav', '1', 'A flatbread rice,pickel,salad and dessert are also included as is bread (chapati)', '150', '30', '4'),
(44, 'PURE VEGETARIAN', '1588867456359.png', 'Annapurna Veg Plaza Restaurant', 'Veg Thali', '1', 'A flatbread rice,pickel,salad and dessert are also included as is bread (chapati)', '150', '30', '4'),
(45, 'PURE VEGETARIAN', '1588867772934.png', 'Annapurna Veg Plaza Restaurant', 'Pure Veg Thali', '1', 'A flatbread rice,pickel,salad and dessert are also included as is bread (chapati)', '150', '30', '4');

-- --------------------------------------------------------

--
-- Table structure for table `rating_review`
--

CREATE TABLE `rating_review` (
  `id` int(11) NOT NULL,
  `username` varchar(256) NOT NULL,
  `user_rating` varchar(256) NOT NULL,
  `user_review` varchar(256) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Dumping data for table `rating_review`
--

INSERT INTO `rating_review` (`id`, `username`, `user_rating`, `user_review`) VALUES
(5, 'nshende', '4.0', 'very nice'),
(6, 'nshende', '4.0', 'good'),
(7, 'anumahalle', '3.0', 'good'),
(8, 'nupuryeotkar@123', '4.0', 'This app is very good'),
(9, 'nupuryeotkar@123', '4.0', 'This app is very good'),
(10, 'nupuryeotkar@123', '4.0', 'this app is very helpful'),
(11, 'nupuryeotkar@123', '4.0', 'This app is Very Good');

-- --------------------------------------------------------

--
-- Table structure for table `rc_book`
--

CREATE TABLE `rc_book` (
  `id` int(11) NOT NULL,
  `name` varchar(256) NOT NULL,
  `rc_book` varchar(256) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- --------------------------------------------------------

--
-- Table structure for table `register_restaurant`
--

CREATE TABLE `register_restaurant` (
  `id` int(11) NOT NULL,
  `category_type` varchar(256) NOT NULL,
  `restaurant_name` varchar(256) NOT NULL,
  `restaurant_image` varchar(256) NOT NULL,
  `mobile_no` varchar(256) NOT NULL,
  `email` varchar(256) NOT NULL,
  `address` varchar(256) NOT NULL,
  `latitude` varchar(256) NOT NULL,
  `longitude` varchar(256) NOT NULL,
  `username` varchar(256) NOT NULL,
  `password` varchar(256) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Dumping data for table `register_restaurant`
--

INSERT INTO `register_restaurant` (`id`, `category_type`, `restaurant_name`, `restaurant_image`, `mobile_no`, `email`, `address`, `latitude`, `longitude`, `username`, `password`) VALUES
(4, 'PURE VEGETARIAN', 'Food On Call', 'delux_thali.jpg', '8208187488', 'nshende12@gmail.com', 'Unnamed Road, Shyam Nagar, Amravati, Maharashtra 444606, India', '20.9227256566968', '77.77467235922813', 'nshende', '1234567'),
(22, 'PURE VEGETARIAN', 'Annapurna Veg Plaza Restaurant', '1588864907651.png', '7038139666', 'manaligujrathi@gmail.com', 'Unnamed Road, LIC Colony, Vivekanand Colony, Amravati, Maharashtra 444606, India', '20.919979452636266', '77.76533626019955', 'manali@123', 'manali@veg');

-- --------------------------------------------------------

--
-- Table structure for table `register_users`
--

CREATE TABLE `register_users` (
  `id` int(11) NOT NULL,
  `image` varchar(256) NOT NULL,
  `name` varchar(256) NOT NULL,
  `mobile_no` varchar(256) NOT NULL,
  `email` varchar(256) NOT NULL,
  `username` varchar(256) NOT NULL,
  `password` varchar(256) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Dumping data for table `register_users`
--

INSERT INTO `register_users` (`id`, `image`, `name`, `mobile_no`, `email`, `username`, `password`) VALUES
(13, '', 'Nitin Thakare', '9876543210', 'nitin@gmail.com', 'nitin12', 'nitin12@'),
(14, '', 'Vivek Raut ', '9011613686', 'rautvivek@gmail.com', 'vivek12@', 'vivek12@');

-- --------------------------------------------------------

--
-- Table structure for table `south_indian_restaurant`
--

CREATE TABLE `south_indian_restaurant` (
  `id` int(11) NOT NULL,
  `category_type` varchar(256) NOT NULL,
  `south_Indian_restaurant_image` varchar(256) NOT NULL,
  `south_Indian_restaurant_name` varchar(256) NOT NULL,
  `south_Indian_restaurant_thali_name` varchar(256) NOT NULL,
  `food_weight` varchar(256) NOT NULL,
  `south_Indian_restaurant_desc` varchar(256) NOT NULL,
  `south_Indian_restaurant_price` varchar(256) NOT NULL,
  `south_Indian_restaurant_time_delivery` varchar(256) NOT NULL,
  `south_Indian_restaurant_rating` varchar(256) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Dumping data for table `south_indian_restaurant`
--

INSERT INTO `south_indian_restaurant` (`id`, `category_type`, `south_Indian_restaurant_image`, `south_Indian_restaurant_name`, `south_Indian_restaurant_thali_name`, `food_weight`, `south_Indian_restaurant_desc`, `south_Indian_restaurant_price`, `south_Indian_restaurant_time_delivery`, `south_Indian_restaurant_rating`) VALUES
(1, 'SOUTH INDIAN', 'masala_dosa.jpg', 'Dosa Plaza', 'Masala Dosa', '1', 'South Indian, Dosa, Idali, Pav Bhaji', '80', '30', '4');

-- --------------------------------------------------------

--
-- Table structure for table `users_address`
--

CREATE TABLE `users_address` (
  `id` int(11) NOT NULL,
  `username` varchar(256) NOT NULL,
  `order_restaurant_name` varchar(256) NOT NULL,
  `address` varchar(256) NOT NULL,
  `latitude` varchar(256) DEFAULT NULL,
  `longitude` varchar(256) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Dumping data for table `users_address`
--

INSERT INTO `users_address` (`id`, `username`, `order_restaurant_name`, `address`, `latitude`, `longitude`) VALUES
(13, 'nshende', 'Food On Call', 'Unnamed Road, Shyam Nagar, Amravati, Maharashtra 444606, India', '20.9227256566968', '77.77467235922813'),
(18, 'nupuryeotkar@123', 'Annapurna Veg Plaza Restaurant', 'Sutgirni Rd, Gopal Nagar, Amravati, Maharashtra 444607, India', '20.898913840488675', '77.75203317403793');

-- --------------------------------------------------------

--
-- Table structure for table `user_payment`
--

CREATE TABLE `user_payment` (
  `id` int(11) NOT NULL,
  `username` varchar(256) NOT NULL,
  `card_holder_name` varchar(256) NOT NULL,
  `card_no` varchar(256) NOT NULL,
  `card_expiry_date` varchar(256) NOT NULL,
  `cvv_no` varchar(256) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Dumping data for table `user_payment`
--

INSERT INTO `user_payment` (`id`, `username`, `card_holder_name`, `card_no`, `card_expiry_date`, `cvv_no`) VALUES
(12, 'nshende', 'Jzjzjz', '64644', '46748', '766'),
(13, 'nshende', 'Nssjjs', '6568449649494646', '94499', '199'),
(14, 'nshende', 'Uauusus', '436464', '46646', '497'),
(15, 'nshende', 'Nikhil Shende', '8956466644646476', '49464', '646'),
(16, 'nshende', 'Sjjsjsks', '4449494949446446', '6464', '616'),
(17, 'nshende', 'Sjjsjsks', '4449494949446446', '6464', '616'),
(18, 'nshende', 'Nikhil Shende', '1646465656556656', '12/23', '162'),
(19, 'nupuryeotkar@123', 'Nupur Yeotkar', '5646867646460976', '12/23', '465'),
(20, 'nupuryeotkar@123', 'Nmaks', '4644644664644646', '46/64', '644'),
(21, 'nupuryeotkar@123', 'Nupur Yeotkar', '4688667666089988', '12/23', '465'),
(22, 'nupuryeotkar@123', 'Nupur Yeotkar', '4656464689468977', '12/23', '149'),
(23, 'nupuryeotkar@123', 'Nupur Yeotkar', '4656467979799889', '12/23', '149'),
(24, 'nupuryeotkar@123', 'Nupur Yeotkar', '4656489494989899', '23/23', '149'),
(25, 'nshende', 'D', '95', '95/', '84'),
(26, 'nshende', 'Ddmddemerm', '5552292229922922', '14/41', '112');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `driving_licencce`
--
ALTER TABLE `driving_licencce`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `fast_food_restaurant`
--
ALTER TABLE `fast_food_restaurant`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `homepage_cardview_vertical`
--
ALTER TABLE `homepage_cardview_vertical`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `my_order`
--
ALTER TABLE `my_order`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `non_veg_restaurant`
--
ALTER TABLE `non_veg_restaurant`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `pure_veg_restaurant`
--
ALTER TABLE `pure_veg_restaurant`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `rating_review`
--
ALTER TABLE `rating_review`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `rc_book`
--
ALTER TABLE `rc_book`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `register_restaurant`
--
ALTER TABLE `register_restaurant`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `register_users`
--
ALTER TABLE `register_users`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `south_indian_restaurant`
--
ALTER TABLE `south_indian_restaurant`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `users_address`
--
ALTER TABLE `users_address`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `user_payment`
--
ALTER TABLE `user_payment`
  ADD PRIMARY KEY (`id`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `driving_licencce`
--
ALTER TABLE `driving_licencce`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT for table `fast_food_restaurant`
--
ALTER TABLE `fast_food_restaurant`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=7;

--
-- AUTO_INCREMENT for table `homepage_cardview_vertical`
--
ALTER TABLE `homepage_cardview_vertical`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- AUTO_INCREMENT for table `my_order`
--
ALTER TABLE `my_order`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=58;

--
-- AUTO_INCREMENT for table `non_veg_restaurant`
--
ALTER TABLE `non_veg_restaurant`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=7;

--
-- AUTO_INCREMENT for table `pure_veg_restaurant`
--
ALTER TABLE `pure_veg_restaurant`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=46;

--
-- AUTO_INCREMENT for table `rating_review`
--
ALTER TABLE `rating_review`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=12;

--
-- AUTO_INCREMENT for table `rc_book`
--
ALTER TABLE `rc_book`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT for table `register_restaurant`
--
ALTER TABLE `register_restaurant`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=24;

--
-- AUTO_INCREMENT for table `register_users`
--
ALTER TABLE `register_users`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=15;

--
-- AUTO_INCREMENT for table `south_indian_restaurant`
--
ALTER TABLE `south_indian_restaurant`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=10;

--
-- AUTO_INCREMENT for table `users_address`
--
ALTER TABLE `users_address`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=19;

--
-- AUTO_INCREMENT for table `user_payment`
--
ALTER TABLE `user_payment`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=27;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
