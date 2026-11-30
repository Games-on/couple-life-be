-- ========================================================
-- COUPLE LIFE RPG — Seed Initial Catalog & Starter Data (V2)
-- ========================================================

-- 1. Insert 4 House Upgrades (Tiến trình kiến trúc)
INSERT INTO items (name, type, price, asset_url, description) VALUES
('Nhà Cấp 1: Tổ ấm gỗ khởi đầu', 'HOUSE', 0, '/assets/house_lv1.png', 'Tổ ấm gỗ mộc mạc với hiên đèn ấm cúng cho hai người'),
('Nhà Cấp 2: Mở rộng sân vườn & Lối đỗ xe', 'HOUSE', 1000, '/assets/house_lv2.png', 'Mở rộng khuôn viên sân cỏ xanh và lối đỗ xe hơi đầu tiên'),
('Nhà Cấp 3: Biệt thự 2 tầng hiện đại', 'HOUSE', 5000, '/assets/house_lv3.png', 'Biệt thự 2 tầng tách biệt không gian làm việc và gara có mái che'),
('Nhà Cấp 4: Dinh thự 3 tầng hồ bơi & Gara đôi', 'HOUSE', 20000, '/assets/house_lv4.png', 'Dinh thự sang trọng với sân thượng ngắm sao và hồ bơi vô cực');

-- 2. Insert 4 Vehicle Tiers (Tiến trình phương tiện)
INSERT INTO items (name, type, price, asset_url, description) VALUES
('Hatchback Đỏ đô thị', 'CAR', 500, '/assets/car_hatchback.png', 'Xe nhỏ gọn năng động tiết kiệm nhiên liệu dạo phố hằng ngày'),
('SUV Xanh gia đình', 'CAR', 2500, '/assets/car_suv.png', 'Dòng xe gầm cao bền bỉ cho các chuyến dã ngoại đôi cuối tuần'),
('Sedan Trắng hạng sang', 'CAR', 10000, '/assets/car_sedan.png', 'Sang trọng, êm ái nâng tầm chất lượng cuộc sống'),
('Siêu xe Vàng thể thao', 'CAR', 50000, '/assets/car_supercar.png', 'Biểu tượng đỉnh cao của sự bứt phá và kiên trì tài chính');

-- 3. Insert 4 Outfit Sets (Tiến trình trang phục đôi)
INSERT INTO items (name, type, price, asset_url, description) VALUES
('Đồ ở nhà ấm cúng (Cozy Homewear)', 'OUTFIT', 100, '/assets/outfit_cozy.png', 'Bộ nỉ đôi thoải mái cho những buổi tối xem phim và trò chuyện'),
('Trang phục thể thao năng động (Athletic)', 'OUTFIT', 300, '/assets/outfit_sport.png', 'Set đồ thể thao thoáng khí phục vụ chạy bộ 5km và tập gym'),
('Công sở & Học tập thanh lịch (Academic)', 'OUTFIT', 600, '/assets/outfit_work.png', 'Phong cách chuyên nghiệp cho ngày học tập và làm việc năng suất'),
('Dạ tiệc sang trọng (Gala Evening)', 'OUTFIT', 1500, '/assets/outfit_party.png', 'Vest đen quý phái và đầm dạ hội lộng lẫy cho ngày kỷ niệm');

-- 4. Insert Decor Items
INSERT INTO items (name, type, price, asset_url, description) VALUES
('Bàn làm việc gỗ sồi', 'DECOR', 200, '/assets/decor_desk.png', 'Nơi cùng nhau học tập, đọc sách và dán giấy nhắn yêu thương'),
('Tủ sách tri thức lớn', 'DECOR', 450, '/assets/decor_bookshelf.png', 'Lưu trữ sách chuyên môn và chứng chỉ rèn luyện của cả hai'),
('Thảm tập & Giá tạ tại nhà', 'DECOR', 350, '/assets/decor_gym.png', 'Khu vực rèn luyện thể chất dẻo dai hằng ngày'),
('Két sắt vàng tài chính', 'DECOR', 800, '/assets/decor_safe.png', 'Biểu tượng tích lũy quỹ tiết kiệm và dự phòng tương lai'),
('Góc ban công đèn dây lãng mạn', 'DECOR', 500, '/assets/decor_balcony.png', 'Không gian hẹn hò ấm áp ngắm thành phố về đêm');

-- 5. Insert Starter Couple ("our-home")
INSERT INTO couples (room_name, couple_gold, house_level, streak_days) VALUES
('our-home', 250, 1, 3);

-- 6. Insert 2 Starter Users ("alex" & "sam")
INSERT INTO users (couple_id, username, role, personal_gold, level, str_exp, int_exp, wea_exp, cha_exp) VALUES
(1, 'alex', 'ROLE_PLAYER', 150, 1, 60, 80, 40, 30),
(1, 'sam', 'ROLE_PLAYER', 120, 1, 40, 90, 70, 50);

-- 7. Insert Initial Couple Inventory (Nhà Cấp 1 & Bàn làm việc)
INSERT INTO couple_inventory (couple_id, item_id, slot_code, grid_x, grid_y) VALUES
(1, 1, 'HOUSE_SLOT', 0, 0),
(1, 9, 'LIVING_ROOM_DESK', 2, 2);

-- 8. Insert Starter Quests
INSERT INTO quests (couple_id, assignee_id, title, cycle_type, stat_type, exp_reward, gold_reward, status) VALUES
(1, 1, 'Chạy bộ 5km buổi sáng & uống đủ 2L nước', 'DAILY', 'STRENGTH', 40, 50, 'PENDING'),
(1, 1, 'Đọc 20 trang sách chuyên ngành & ghi chép', 'DAILY', 'INTELLIGENCE', 50, 60, 'PENDING'),
(1, 2, 'Tập Yoga hoặc dãn cơ 20 phút', 'DAILY', 'STRENGTH', 40, 50, 'PENDING'),
(1, 2, 'Ghi chép chi tiêu đầy đủ vào hũ tiết kiệm', 'DAILY', 'WEALTH', 35, 45, 'PENDING'),
(1, 1, 'Hoàn thành 1 chứng chỉ công nghệ trong tháng', 'MONTHLY', 'INTELLIGENCE', 200, 300, 'PENDING'),
(1, 2, 'Không chi tiêu vượt hạn mức ngân sách tháng', 'MONTHLY', 'WEALTH', 250, 350, 'PENDING');

-- 9. Insert Starter Sticky Note on desk
INSERT INTO sticky_notes (couple_id, author_id, content, pos_x, pos_y) VALUES
(1, 2, 'Chào buổi sáng anh yêu! Đừng quên uống nhiều nước và chạy bộ nhé <3', 2.0, 2.0);

-- 10. Insert Starter Pet Egg
INSERT INTO pets (couple_id, name, stage, hunger, streak_progress, is_hatched) VALUES
(1, 'Bé Rồng Lửa', 'EGG', 100, 3, FALSE);
