-- V6: Classify V3-upgraded starter decor items into slot categories & upgrade tiers

UPDATE items SET slot_category = 'DESK', tier = 3, room_zone = 'STUDY' WHERE asset_url = '/assets/decor/desk_dual_monitor_dev.png';
UPDATE items SET slot_category = 'BOOKSHELF', tier = 2, room_zone = 'STUDY' WHERE asset_url = '/assets/decor/bookshelf_wall.png';
UPDATE items SET slot_category = 'RUG', tier = 2, room_zone = 'DECOR' WHERE asset_url = '/assets/decor/rug_fluffy_cream_01.png';
UPDATE items SET slot_category = 'FRIDGE', tier = 2, room_zone = 'KITCHEN' WHERE asset_url = '/assets/decor/fridge_pastel_cream.png';
UPDATE items SET slot_category = 'SOFA', tier = 1, room_zone = 'LIVING_ROOM' WHERE asset_url = '/assets/decor/sofa_beige_cozy.png';
