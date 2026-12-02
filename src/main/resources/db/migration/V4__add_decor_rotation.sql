-- ========================================================
-- COUPLE LIFE RPG — Furniture Rotation Support (V4)
-- ========================================================

ALTER TABLE couple_inventory
    ADD COLUMN IF NOT EXISTS rotation INT NOT NULL DEFAULT 0;
