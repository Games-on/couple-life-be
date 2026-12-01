-- ========================================================
-- COUPLE LIFE RPG — Real Isometric Assets & Active House (V3)
-- ========================================================

-- 1. Track exact active house style item on couples
ALTER TABLE couples ADD COLUMN IF NOT EXISTS active_house_item_id BIGINT;

-- 2. Update existing 17 catalog items to match real high-res PNG assets
UPDATE items SET
    name = 'Nhà Cấp 1: Tổ Ấm Gỗ Ấm Áp (Cozy)',
    asset_url = '/assets/houses/house_lv1_cottage_cozy.png',
    description = 'Ngôi nhà gỗ nhỏ với hiên đèn dây lấp lánh, cửa sổ mái vòm và bồn hoa rực rỡ'
WHERE id = 1;

UPDATE items SET
    name = 'Nhà Cấp 2: Nhà Phố Sân Vườn',
    asset_url = '/assets/houses/house_lv2_suburban_garden.png',
    description = 'Mở rộng hàng rào gỗ, sân vườn xanh mát cùng lối lát đá đỗ xe riêng biệt'
WHERE id = 2;

UPDATE items SET
    name = 'Nhà Cấp 3: Biệt Thự Sinh Thái Hiện Đại',
    asset_url = '/assets/houses/house_lv3_eco_villa_modern.png',
    description = 'Biệt thự kính gỗ 2 tầng có pin năng lượng mặt trời, ban công xanh và hồ nước thư giãn'
WHERE id = 3;

UPDATE items SET
    name = 'Nhà Cấp 4: Dinh Thự Cổ Điển Hồ Bơi & Gara Đôi',
    asset_url = '/assets/houses/house_lv4_mansion_classic.png',
    description = 'Dinh thự 3 tầng xa hoa với hồ bơi lớn, sân thượng đèn dây, đài phun nước và gara siêu xe'
WHERE id = 4;

UPDATE items SET
    name = 'Hatchback Đỏ Đô Thị (Lv.1)',
    asset_url = '/assets/vehicles/car_lv1_hatchback_red.png',
    description = 'Mẫu xe đô thị nhỏ gọn màu đỏ nổi bật, dạo phố nhẹ nhàng hằng ngày'
WHERE id = 5;

UPDATE items SET
    name = 'SUV Xanh Navy Gia Đình (Lv.2)',
    asset_url = '/assets/vehicles/car_lv2_suv_navy.png',
    description = 'Xe gầm cao rộng rãi mạnh mẽ cho những chuyến dã ngoại cuối tuần cùng nhau'
WHERE id = 6;

UPDATE items SET
    name = 'Sedan Trắng Hạng Sang (Lv.3)',
    asset_url = '/assets/vehicles/car_lv3_sedan_white.png',
    description = 'Thiết kế lịch lãm, nội thất êm ái nâng tầm phong cách sống của hai bạn'
WHERE id = 7;

UPDATE items SET
    name = 'Siêu Xe Thể Thao Vàng (Lv.4)',
    asset_url = '/assets/vehicles/car_lv4_sport_yellow.png',
    description = 'Siêu xe thể thao rực rỡ — biểu tượng bứt phá và kỷ luật tài chính đỉnh cao'
WHERE id = 8;

UPDATE items SET
    name = 'Đồ Ở Nhà Ấm Cúng (Home Casual)',
    asset_url = '/assets/outfits/outfit_01_home_casual.png',
    description = 'Áo nỉ và hoodie pastel thoải mái cho những buổi tối quây quần bên nhau'
WHERE id = 9;

UPDATE items SET
    name = 'Trang Phục Thể Thao (Sport Active)',
    asset_url = '/assets/outfits/outfit_02_sport_active.png',
    description = 'Set đồ thể thao năng động sẵn sàng cho chạy bộ 5km và tập luyện mỗi sáng'
WHERE id = 10;

UPDATE items SET
    name = 'Công Sở & Học Tập (Work Smart)',
    asset_url = '/assets/outfits/outfit_03_work_smart.png',
    description = 'Cardigan len thanh lịch, gọn gàng cho ngày học tập và làm việc năng suất'
WHERE id = 11;

UPDATE items SET
    name = 'Dạ Tiệc Hẹn Hò (Party Date)',
    asset_url = '/assets/outfits/outfit_04_party_date.png',
    description = 'Vest lịch lãm và đầm hồng pastel ngọt ngào cho buổi hẹn hò kỷ niệm'
WHERE id = 12;

UPDATE items SET
    name = 'Bàn Lập Trình 2 Màn Hình Pro',
    asset_url = '/assets/decor/desk_dual_monitor_dev.png',
    description = 'Góc làm việc & học tập chuyên nghiệp với PC 2 màn hình, bàn phím cơ và tách cà phê'
WHERE id = 13;

UPDATE items SET
    name = 'Kệ Sách Gỗ Tri Thức',
    asset_url = '/assets/decor/bookshelf_wall.png',
    description = 'Kệ sách âm tường lưu giữ kho tàng sách hay và kỷ niệm của cả hai'
WHERE id = 14;

UPDATE items SET
    name = 'Thảm Lông Kem Ấm Áp',
    asset_url = '/assets/decor/rug_fluffy_cream_01.png',
    description = 'Thảm trải sàn mềm mịn tôn lên vẻ ấm cúng cho phòng khách'
WHERE id = 15;

UPDATE items SET
    name = 'Tủ Lạnh Pastel Kem Vintage',
    asset_url = '/assets/decor/fridge_pastel_cream.png',
    description = 'Chiếc tủ lạnh phong cách retro lưu trữ nguyên liệu nấu ăn hằng ngày'
WHERE id = 16;

UPDATE items SET
    name = 'Sofa Nỉ Be Êm Ái',
    asset_url = '/assets/decor/sofa_beige_cozy.png',
    description = 'Ghế sofa cỡ lớn mềm mại để cùng xem phim và trò chuyện mỗi tối'
WHERE id = 17;

-- 3. Insert additional 22 real assets across Houses, Vehicles, Outfits, and Decor
INSERT INTO items (name, type, price, asset_url, description) VALUES
-- Additional Houses (3)
('Nhà Cấp 1: Nhà Tranh Cổ Điển (Classic)', 'HOUSE', 300, '/assets/houses/house_lv1_cottage_classic.png', 'Ngôi nhà mái ngói đỏ phong cách châu Âu cổ điển cùng dây leo xanh mát'),
('Nhà Cấp 3: Biệt Thự Cổ Điển Có Mái Đỗ Xe', 'HOUSE', 6500, '/assets/houses/house_lv3_villa_classic.png', 'Biệt thự 2 tầng ấm áp với ban công gỗ, bàn trà sân vườn và gara có mái che'),
('Nhà Cấp 4: Dinh Thự Hiện Đại Đài Phun Nước', 'HOUSE', 25000, '/assets/houses/house_lv4_mansion_modern.png', 'Dinh thự kiến trúc khối hiện đại với 2 chòi ngắm cảnh sân thượng và đài phun nước'),

-- Additional Vehicles (6)
('Xe Máy Số Đỏ Năng Động', 'CAR', 150, '/assets/vehicles/moto_lv1_underbone_red.png', 'Chiếc xe máy đầu tiên cùng hai bạn đi khắp mọi ngõ ngách thành phố'),
('Xe Tay Ga Kem Thanh Lịch', 'CAR', 350, '/assets/vehicles/moto_lv2_scooter_cream.png', 'Xe tay ga màu kem nhẹ nhàng, thanh lịch cho những buổi dạo phố cuối tuần'),
('VinFast VF Đỏ Tự Hào', 'CAR', 4500, '/assets/vehicles/car_vinfast_vf_red.png', 'Mẫu SUV điện hiện đại màu đỏ rực rỡ, thân thiện môi trường'),
('Mercedes Sedan Xám Lịch Lãm', 'CAR', 15000, '/assets/vehicles/car_mercedes_sedan_gray.png', 'Dòng sedan hạng sang tinh tế trong từng đường nét'),
('BMW Coupe Xanh Navy Thể Thao', 'CAR', 22000, '/assets/vehicles/car_bmw_coupe_navy.png', 'Xe coupe 2 cửa thể thao đầy uy lực và cá tính'),
('Aston Martin Bạc Siêu Sang', 'CAR', 65000, '/assets/vehicles/car_aston_martin_silver.png', 'Tuyệt tác siêu xe grand tourer màu bạc đỉnh cao'),

-- Additional Outfits (4)
('Áo Dài Lễ Hội Truyền Thống', 'OUTFIT', 500, '/assets/outfits/outfit_05_ao_dai_festival.png', 'Áo dài gấm xanh và áo dài đỏ thêu hoa duyên dáng đậm nét truyền thống'),
('Trang Phục Dã Ngoại Khám Phá', 'OUTFIT', 450, '/assets/outfits/outfit_06_outdoor_explorer.png', 'Set đồ leo núi cùng balo cho những chuyến phiêu lưu thiên nhiên'),
('Áo Dài Tết Đỏ May Mắn', 'OUTFIT', 800, '/assets/outfits/outfit_07_lunar_new_year.png', 'Áo dài gấm vàng và hồng đào du xuân rước lộc đầu năm'),
('Phong Cách Retro Vintage', 'OUTFIT', 700, '/assets/outfits/outfit_08_retro_vintage.png', 'Mũ nồi, áo khoác nhung tăm và len họa tiết cổ điển cực chất'),

-- Additional Decor (9)
('Giường Đôi Pastel Ngọt Ngào', 'DECOR', 400, '/assets/decor/bed_queen_pastel.png', 'Giường ngủ cỡ lớn êm ái với bộ chăn ga pastel dịu mắt'),
('Bếp Nấu & Quầy Bar Hiện Đại', 'DECOR', 550, '/assets/decor/kitchen_counter_stove.png', 'Góc bếp đầy đủ tiện nghi để cùng nhau trổ tài nấu những bữa tối ấm áp'),
('Đèn Sàn Gỗ Ánh Vàng', 'DECOR', 180, '/assets/decor/lamp_floor_wood.png', 'Đèn đứng chân gỗ tạo ánh sáng dịu nhẹ lãng mạn cho phòng khách'),
('Tranh Treo Tường Phong Cảnh', 'DECOR', 150, '/assets/decor/painting_landscape.png', 'Bức tranh nghệ thuật tô điểm thêm chiều sâu cho bức tường tổ ấm'),
('Cây Bàng Singapore Xanh Mát', 'DECOR', 120, '/assets/decor/plant_fiddle_leaf_fig.png', 'Chậu cây xanh lọc không khí mang thiên nhiên vào trong nhà'),
('Cây Trầu Bà Monstera Nghệ Thuật', 'DECOR', 140, '/assets/decor/plant_monstera.png', 'Chậu Monstera thời thượng cho góc sống ảo và thư giãn'),
('Thảm Lông Tròn Kem Mềm', 'DECOR', 220, '/assets/decor/rug_fluffy_cream_02.png', 'Thảm tròn lông xù đặt dưới bàn trà hoặc góc đọc sách'),
('Cầu Thang Xoắn Hiện Đại', 'DECOR', 900, '/assets/decor/stairs_spiral_modern.png', 'Cầu thang xoắn kiến trúc đương đại tiết kiệm không gian'),
('Cầu Thang Gỗ Kính Sang Trọng', 'DECOR', 1200, '/assets/decor/stairs_wood_glass.png', 'Cầu thang gỗ sồi kết hợp lan can kính cường lực tinh tế');

-- 4. Fix starter inventory & link active starter assets for room 'our-home'
UPDATE couples
SET active_house_item_id = 1
WHERE id = 1 AND active_house_item_id IS NULL;

-- Fix previously mis-seeded LIVING_ROOM_DESK row (pointed to item 9 instead of desk 13)
UPDATE couple_inventory
SET item_id = 13, grid_x = 2, grid_y = 6
WHERE couple_id = 1 AND slot_code = 'LIVING_ROOM_DESK';

-- Give starter couple owning Cozy Outfit (9) and Starter Red Underbone Moto + cozy starter furniture
INSERT INTO couple_inventory (couple_id, item_id, slot_code, grid_x, grid_y)
SELECT 1, 9, 'WARDROBE', NULL, NULL
WHERE NOT EXISTS (SELECT 1 FROM couple_inventory WHERE couple_id = 1 AND item_id = 9);

INSERT INTO couple_inventory (couple_id, item_id, slot_code, grid_x, grid_y)
SELECT 1, 17, 'LIVING_SOFA', 6, 3
WHERE NOT EXISTS (SELECT 1 FROM couple_inventory WHERE couple_id = 1 AND item_id = 17);

INSERT INTO couple_inventory (couple_id, item_id, slot_code, grid_x, grid_y)
SELECT 1, (SELECT id FROM items WHERE asset_url = '/assets/decor/bed_queen_pastel.png' LIMIT 1), 'MASTER_BED', 1, 1
WHERE NOT EXISTS (
    SELECT 1 FROM couple_inventory ci JOIN items i ON ci.item_id = i.id
    WHERE ci.couple_id = 1 AND i.asset_url = '/assets/decor/bed_queen_pastel.png'
);

INSERT INTO couple_inventory (couple_id, item_id, slot_code, grid_x, grid_y)
SELECT 1, (SELECT id FROM items WHERE asset_url = '/assets/decor/plant_monstera.png' LIMIT 1), 'PLANT_CORNER', 1, 7
WHERE NOT EXISTS (
    SELECT 1 FROM couple_inventory ci JOIN items i ON ci.item_id = i.id
    WHERE ci.couple_id = 1 AND i.asset_url = '/assets/decor/plant_monstera.png'
);

INSERT INTO couple_inventory (couple_id, item_id, slot_code, grid_x, grid_y)
SELECT 1, (SELECT id FROM items WHERE asset_url = '/assets/vehicles/moto_lv1_underbone_red.png' LIMIT 1), 'GARAGE', NULL, NULL
WHERE NOT EXISTS (
    SELECT 1 FROM couple_inventory ci JOIN items i ON ci.item_id = i.id
    WHERE ci.couple_id = 1 AND i.asset_url = '/assets/vehicles/moto_lv1_underbone_red.png'
);

-- Equip starter Cozy Outfit for Alex & Sam and starter Red Underbone Moto on driveway
UPDATE users SET equipped_outfit_id = 9 WHERE couple_id = 1 AND equipped_outfit_id IS NULL;
UPDATE couples
SET active_car_id = (SELECT id FROM items WHERE asset_url = '/assets/vehicles/moto_lv1_underbone_red.png' LIMIT 1)
WHERE id = 1 AND active_car_id IS NULL;
