-- V5: Multi-floor support, room zones, and slot-based furniture upgrade tiers

ALTER TABLE items
    ADD COLUMN IF NOT EXISTS slot_category VARCHAR(50),
    ADD COLUMN IF NOT EXISTS tier INT NOT NULL DEFAULT 1,
    ADD COLUMN IF NOT EXISTS room_zone VARCHAR(50);

ALTER TABLE couple_inventory
    ADD COLUMN IF NOT EXISTS floor_number INT NOT NULL DEFAULT 1;

-- Classify existing V2 & V3 decor items into slot categories, tiers, and room zones
UPDATE items SET slot_category = 'DESK', tier = 1, room_zone = 'STUDY' WHERE asset_url = '/assets/decor_desk.png';
UPDATE items SET slot_category = 'BOOKSHELF', tier = 2, room_zone = 'STUDY' WHERE asset_url = '/assets/decor_bookshelf.png';
UPDATE items SET slot_category = 'GYM', tier = 1, room_zone = 'LIVING_ROOM' WHERE asset_url = '/assets/decor_gym.png';
UPDATE items SET slot_category = 'SOFA', tier = 1, room_zone = 'LIVING_ROOM' WHERE asset_url = '/assets/decor_sofa.png';
UPDATE items SET slot_category = 'SMALL_DECOR', tier = 2, room_zone = 'DECOR' WHERE asset_url = '/assets/decor_balcony.png';
UPDATE items SET slot_category = 'TV_STAND', tier = 2, room_zone = 'LIVING_ROOM' WHERE asset_url = '/assets/decor_tv.png';

UPDATE items SET slot_category = 'BED', tier = 2, room_zone = 'BEDROOM' WHERE asset_url = '/assets/decor/bed_queen_pastel.png';
UPDATE items SET slot_category = 'KITCHEN_CABINET', tier = 2, room_zone = 'KITCHEN' WHERE asset_url = '/assets/decor/kitchen_counter_stove.png';
UPDATE items SET slot_category = 'LAMP', tier = 2, room_zone = 'DECOR' WHERE asset_url = '/assets/decor/lamp_floor_wood.png';
UPDATE items SET slot_category = 'SMALL_DECOR', tier = 2, room_zone = 'DECOR' WHERE asset_url = '/assets/decor/painting_landscape.png';
UPDATE items SET slot_category = 'PLANT', tier = 2, room_zone = 'DECOR' WHERE asset_url = '/assets/decor/plant_fiddle_leaf_fig.png';
UPDATE items SET slot_category = 'PLANT', tier = 2, room_zone = 'DECOR' WHERE asset_url = '/assets/decor/plant_monstera.png';
UPDATE items SET slot_category = 'RUG', tier = 2, room_zone = 'DECOR' WHERE asset_url = '/assets/decor/rug_fluffy_cream_02.png';
UPDATE items SET slot_category = 'STAIRS', tier = 1, room_zone = 'LIVING_ROOM' WHERE asset_url = '/assets/decor/stairs_spiral_modern.png';
UPDATE items SET slot_category = 'STAIRS', tier = 2, room_zone = 'LIVING_ROOM' WHERE asset_url = '/assets/decor/stairs_wood_glass.png';

-- Insert 20 newly extracted isometric furniture items organized by room & slot category
INSERT INTO items (name, type, price, asset_url, description, slot_category, tier, room_zone) VALUES
('Giường Đôi Gỗ Ấm Áp', 'DECOR', 250, '/assets/decor/bedroom/double_bed.png', 'Giường đôi khung gỗ tự nhiên êm ái cho phòng ngủ', 'BED', 1, 'BEDROOM'),
('Tủ Quần Áo Gỗ Sồi', 'DECOR', 220, '/assets/decor/bedroom/wardrobe.png', 'Tủ quần áo 2 cánh gỗ sồi gọn gàng tinh tế', 'WARDROBE', 1, 'BEDROOM'),
('Bàn Trang Điểm Gương Tròn', 'DECOR', 200, '/assets/decor/bedroom/vanity_table.png', 'Bàn trang điểm kèm ghế đôn và gương soi ấm áp', 'VANITY', 1, 'BEDROOM'),
('Sofa Góc Chữ L Hiện Đại', 'DECOR', 550, '/assets/decor/living_room/l_shaped_sofa.png', 'Sofa góc chữ L rộng rãi êm ái cho phòng khách sang trọng', 'SOFA', 2, 'LIVING_ROOM'),
('Ghế Sofa Đơn Thư Giãn', 'DECOR', 180, '/assets/decor/living_room/armchair.png', 'Ghế bành đọc sách êm ái bên cửa sổ', 'ARMCHAIR', 1, 'LIVING_ROOM'),
('Bộ Bàn Trà Đôi', 'DECOR', 190, '/assets/decor/living_room/coffee_table.png', 'Bàn trà tròn và bàn phụ tiếp khách tinh tế', 'COFFEE_TABLE', 1, 'LIVING_ROOM'),
('Kệ TV & Tủ Kính Phòng Khách', 'DECOR', 320, '/assets/decor/living_room/tv_stand.png', 'Kệ TV gỗ kết hợp tủ trưng bày phòng khách', 'TV_STAND', 1, 'LIVING_ROOM'),
('Hệ Tủ Bếp Chữ L Đầy Đủ', 'DECOR', 850, '/assets/decor/kitchen/kitchen_cabinet.png', 'Hệ tủ bếp chữ L cao cấp với bồn rửa, bếp từ và máy pha cà phê', 'KITCHEN_CABINET', 3, 'KITCHEN'),
('Tủ Lạnh Hai Cánh Bạc', 'DECOR', 350, '/assets/decor/kitchen/refrigerator.png', 'Tủ lạnh dung tích lớn giữ trọn thực phẩm tươi ngon', 'FRIDGE', 1, 'KITCHEN'),
('Bộ Bàn Ăn 4 Ghế Gỗ', 'DECOR', 280, '/assets/decor/kitchen/dining_table.png', 'Bàn ăn gia đình 4 ghế ấm cúng cho bữa tối lãng mạn', 'DINING_TABLE', 1, 'KITCHEN'),
('Bàn Làm Việc & Ghế Xoay', 'DECOR', 380, '/assets/decor/study/study_desk.png', 'Bàn làm việc rộng rãi với màn hình và ghế xoay công thái học', 'DESK', 2, 'STUDY'),
('Kệ Sách Cao Cổ Điển', 'DECOR', 240, '/assets/decor/study/bookshelf.png', 'Kệ sách gỗ nhiều tầng lưu trữ tri thức của hai bạn', 'BOOKSHELF', 1, 'STUDY'),
('Vách Tắm Kính Đứng', 'DECOR', 420, '/assets/decor/bathroom/shower_box.png', 'Buồng tắm kính cường lực kèm vòi sen hiện đại', 'SHOWER', 1, 'BATHROOM'),
('Bồn Rửa Mặt Gương LED', 'DECOR', 340, '/assets/decor/bathroom/bathroom_vanity.png', 'Tủ lavabo gỗ kèm gương đèn LED hắt sáng sang trọng', 'BATH_VANITY', 1, 'BATHROOM'),
('Bồn Cầu Sứ Hiện Đại', 'DECOR', 210, '/assets/decor/bathroom/toilet.png', 'Thiết bị vệ sinh sứ trắng tối giản sạch sẽ', 'TOILET', 1, 'BATHROOM'),
('Bộ Chậu Cây Cảnh Nhiệt Đới', 'DECOR', 110, '/assets/decor/decor/potted_plant.png', 'Nhóm cây xanh trang trí giúp không gian tràn đầy sức sống', 'PLANT', 1, 'DECOR'),
('Thảm Dệt Thổ Cẩm Ấm Áp', 'DECOR', 140, '/assets/decor/decor/rugs.png', 'Thảm dệt thủ công tạo điểm nhấn ấm cúng cho sàn nhà', 'RUG', 1, 'DECOR'),
('Kệ Treo Tường Trang Trí', 'DECOR', 130, '/assets/decor/decor/decor_shelves.png', 'Kệ gỗ treo tường bày cây nhỏ và sách yêu thích', 'DECOR_SHELF', 1, 'DECOR'),
('Bộ Đèn Cây Ánh Vàng', 'DECOR', 150, '/assets/decor/decor/floor_lamps.png', 'Đèn đứng ánh sáng ấm dịu cho góc thư giãn buổi tối', 'LAMP', 1, 'DECOR'),
('Tranh & Đồ Trang Trí Nghệ Thuật', 'DECOR', 160, '/assets/decor/decor/small_decor.png', 'Bộ tranh treo tường, bình hoa khô và sách trang trí', 'SMALL_DECOR', 1, 'DECOR');
