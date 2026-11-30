-- ========================================================
-- COUPLE LIFE RPG — PostgreSQL Schema Migration (V1)
-- ========================================================

-- 1. Table: couples (Không gian tổ ấm chung)
CREATE TABLE IF NOT EXISTS couples (
    id BIGSERIAL PRIMARY KEY,
    room_name VARCHAR(100) NOT NULL UNIQUE,
    couple_gold BIGINT NOT NULL DEFAULT 0,
    house_level INT NOT NULL DEFAULT 1,
    active_car_id BIGINT,
    streak_days INT NOT NULL DEFAULT 0,
    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- 2. Table: users (Hồ sơ năng lực 2 nhân vật)
CREATE TABLE IF NOT EXISTS users (
    id BIGSERIAL PRIMARY KEY,
    couple_id BIGINT NOT NULL REFERENCES couples(id) ON DELETE CASCADE,
    username VARCHAR(100) NOT NULL UNIQUE,
    password_hash VARCHAR(255),
    role VARCHAR(50) NOT NULL DEFAULT 'ROLE_PLAYER',
    personal_gold BIGINT NOT NULL DEFAULT 0,
    level INT NOT NULL DEFAULT 1,
    str_exp BIGINT NOT NULL DEFAULT 0,
    int_exp BIGINT NOT NULL DEFAULT 0,
    wea_exp BIGINT NOT NULL DEFAULT 0,
    cha_exp BIGINT NOT NULL DEFAULT 0,
    equipped_outfit_id BIGINT,
    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- 3. Table: items (Danh mục vật phẩm toàn hệ thống)
CREATE TABLE IF NOT EXISTS items (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(150) NOT NULL,
    type VARCHAR(50) NOT NULL, -- HOUSE, CAR, DECOR, OUTFIT, PET
    price BIGINT NOT NULL DEFAULT 0,
    asset_url VARCHAR(255) NOT NULL,
    description TEXT,
    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- 4. Table: couple_inventory (Kho đồ sở hữu và tọa độ bài trí)
CREATE TABLE IF NOT EXISTS couple_inventory (
    id BIGSERIAL PRIMARY KEY,
    couple_id BIGINT NOT NULL REFERENCES couples(id) ON DELETE CASCADE,
    item_id BIGINT NOT NULL REFERENCES items(id) ON DELETE CASCADE,
    slot_code VARCHAR(100),
    grid_x INT,
    grid_y INT,
    acquired_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- 5. Table: quests (Hệ thống mục tiêu 3 tầng thời gian)
CREATE TABLE IF NOT EXISTS quests (
    id BIGSERIAL PRIMARY KEY,
    couple_id BIGINT NOT NULL REFERENCES couples(id) ON DELETE CASCADE,
    assignee_id BIGINT NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    title VARCHAR(255) NOT NULL,
    cycle_type VARCHAR(50) NOT NULL, -- DAILY, MONTHLY, YEARLY
    stat_type VARCHAR(50) NOT NULL,  -- STRENGTH, INTELLIGENCE, WEALTH, CHARISMA
    exp_reward BIGINT NOT NULL DEFAULT 0,
    gold_reward BIGINT NOT NULL DEFAULT 0,
    status VARCHAR(50) NOT NULL DEFAULT 'PENDING', -- PENDING, COMPLETED
    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    completed_at TIMESTAMPTZ
);

-- 6. Table: sticky_notes (Giấy nhắn để lại trên bàn làm việc)
CREATE TABLE IF NOT EXISTS sticky_notes (
    id BIGSERIAL PRIMARY KEY,
    couple_id BIGINT NOT NULL REFERENCES couples(id) ON DELETE CASCADE,
    author_id BIGINT NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    content TEXT NOT NULL,
    pos_x DOUBLE PRECISION NOT NULL DEFAULT 0.0,
    pos_y DOUBLE PRECISION NOT NULL DEFAULT 0.0,
    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- 7. Table: daily_learnings (Sổ nhật ký tri thức "Hôm nay học được gì")
CREATE TABLE IF NOT EXISTS daily_learnings (
    id BIGSERIAL PRIMARY KEY,
    couple_id BIGINT NOT NULL REFERENCES couples(id) ON DELETE CASCADE,
    user_id BIGINT NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    content TEXT NOT NULL,
    learned_date DATE NOT NULL DEFAULT CURRENT_DATE,
    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- 8. Table: pets (Thú cưng chung & tiến trình ấp trứng)
CREATE TABLE IF NOT EXISTS pets (
    id BIGSERIAL PRIMARY KEY,
    couple_id BIGINT NOT NULL REFERENCES couples(id) ON DELETE CASCADE,
    name VARCHAR(100) NOT NULL,
    stage VARCHAR(50) NOT NULL DEFAULT 'EGG', -- EGG, BABY, ADULT
    hunger INT NOT NULL DEFAULT 100,
    streak_progress INT NOT NULL DEFAULT 0,
    is_hatched BOOLEAN NOT NULL DEFAULT FALSE,
    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- Indexes for performance
CREATE INDEX IF NOT EXISTS idx_users_couple_id ON users(couple_id);
CREATE INDEX IF NOT EXISTS idx_quests_couple_id ON quests(couple_id);
CREATE INDEX IF NOT EXISTS idx_quests_status ON quests(status);
CREATE INDEX IF NOT EXISTS idx_quests_cycle_type ON quests(cycle_type);
CREATE INDEX IF NOT EXISTS idx_inventory_couple_id ON couple_inventory(couple_id);
CREATE INDEX IF NOT EXISTS idx_sticky_notes_couple_id ON sticky_notes(couple_id);
CREATE INDEX IF NOT EXISTS idx_daily_learnings_couple_id ON daily_learnings(couple_id);
CREATE INDEX IF NOT EXISTS idx_pets_couple_id ON pets(couple_id);
