package com.couplelife.rpg.seed;

import com.couplelife.rpg.model.entity.Couple;
import com.couplelife.rpg.model.entity.CoupleInventory;
import com.couplelife.rpg.model.entity.Item;
import com.couplelife.rpg.model.entity.Quest;
import com.couplelife.rpg.model.entity.StickyNote;
import com.couplelife.rpg.model.entity.User;
import com.couplelife.rpg.model.enums.CycleType;
import com.couplelife.rpg.model.enums.ItemType;
import com.couplelife.rpg.model.enums.QuestStatus;
import com.couplelife.rpg.model.enums.StatType;
import com.couplelife.rpg.repository.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataSeedRunner implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DataSeedRunner.class);

    private final ItemRepository itemRepository;
    private final CoupleRepository coupleRepository;
    private final UserRepository userRepository;
    private final QuestRepository questRepository;
    private final CoupleInventoryRepository inventoryRepository;
    private final StickyNoteRepository stickyNoteRepository;

    public DataSeedRunner(
            ItemRepository itemRepository,
            CoupleRepository coupleRepository,
            UserRepository userRepository,
            QuestRepository questRepository,
            CoupleInventoryRepository inventoryRepository,
            StickyNoteRepository stickyNoteRepository
    ) {
        this.itemRepository = itemRepository;
        this.coupleRepository = coupleRepository;
        this.userRepository = userRepository;
        this.questRepository = questRepository;
        this.inventoryRepository = inventoryRepository;
        this.stickyNoteRepository = stickyNoteRepository;
    }

    @Override
    public void run(String... args) {
        if (itemRepository.count() > 0) {
            log.info("Database already seeded. Skipping initial data load.");
            return;
        }

        log.info("Seeding initial Couple Life RPG catalog and starter data...");

        // 1. Seed 4 House Upgrades
        Item house1 = createItem("Nhà Cấp 1: Tổ ấm gỗ khởi đầu", ItemType.HOUSE, 0L, "/assets/house_lv1.png", "Tổ ấm gỗ mộc mạc với hiên đèn ấm cúng");
        Item house2 = createItem("Nhà Cấp 2: Sân vườn & Lối đỗ xe", ItemType.HOUSE, 1000L, "/assets/house_lv2.png", "Mở rộng khuôn viên sân cỏ xanh và lối đỗ xe hơi đầu tiên");
        Item house3 = createItem("Nhà Cấp 3: Biệt thự 2 tầng hiện đại", ItemType.HOUSE, 5000L, "/assets/house_lv3.png", "Không gian 2 tầng riêng biệt kèm gara có mái che");
        Item house4 = createItem("Nhà Cấp 4: Dinh thự 3 tầng hồ bơi", ItemType.HOUSE, 20000L, "/assets/house_lv4.png", "Dinh thự sang trọng với sân thượng ngắm sao và hồ bơi vô cực");
        itemRepository.saveAll(List.of(house1, house2, house3, house4));

        // 2. Seed 4 Vehicle tiers
        Item car1 = createItem("Hatchback Đỏ đô thị", ItemType.CAR, 500L, "/assets/car_hatchback.png", "Xe nhỏ gọn tiết kiệm nhiên liệu dạo phố hằng ngày");
        Item car2 = createItem("SUV Xanh gia đình", ItemType.CAR, 2500L, "/assets/car_suv.png", "Dòng xe gầm cao bền bỉ cho các chuyến dã ngoại cuối tuần");
        Item car3 = createItem("Sedan Trắng hạng sang", ItemType.CAR, 10000L, "/assets/car_sedan.png", "Sang trọng, lịch lãm nâng tầm cuộc sống");
        Item car4 = createItem("Siêu xe Vàng thể thao", ItemType.CAR, 50000L, "/assets/car_supercar.png", "Biểu tượng đỉnh cao của sự bứt phá và kiên trì tài chính");
        itemRepository.saveAll(List.of(car1, car2, car3, car4));

        // 3. Seed 4 Outfits
        Item outfit1 = createItem("Đồ ở nhà ấm cúng", ItemType.OUTFIT, 100L, "/assets/outfit_cozy.png", "Bộ nỉ đôi thoải mái cho những buổi tối xem phim");
        Item outfit2 = createItem("Trang phục thể thao năng động", ItemType.OUTFIT, 300L, "/assets/outfit_sport.png", "Set đồ thể thao thoáng khí phục vụ chạy bộ và tập gym");
        Item outfit3 = createItem("Công sở & Học tập thanh lịch", ItemType.OUTFIT, 600L, "/assets/outfit_work.png", "Phong cách chuyên nghiệp cho ngày làm việc năng suất");
        Item outfit4 = createItem("Dạ tiệc sang trọng", ItemType.OUTFIT, 1500L, "/assets/outfit_party.png", "Vest đen quý phái và đầm dạ hội lộng lẫy");
        itemRepository.saveAll(List.of(outfit1, outfit2, outfit3, outfit4));

        // 4. Seed Decor Items
        Item desk = createItem("Bàn làm việc gỗ sồi", ItemType.DECOR, 200L, "/assets/decor_desk.png", "Nơi cùng nhau học tập và ghi chép mục tiêu");
        Item bookshelf = createItem("Tủ sách tri thức lớn", ItemType.DECOR, 450L, "/assets/decor_bookshelf.png", "Lưu trữ sách hay và chứng chỉ rèn luyện");
        Item gymMat = createItem("Thảm tập & Giá tạ", ItemType.DECOR, 350L, "/assets/decor_gym.png", "Góc rèn luyện thể chất dẻo dai");
        itemRepository.saveAll(List.of(desk, bookshelf, gymMat));

        // 5. Seed Starter Couple: "our-home"
        Couple couple = new Couple();
        couple.setRoomName("our-home");
        couple.setCoupleGold(200L);
        couple.setHouseLevel(1);
        couple.setStreakDays(3);
        couple = coupleRepository.save(couple);

        // 6. Seed 2 Users: "alex" and "sam"
        User alex = new User();
        alex.setCouple(couple);
        alex.setUsername("alex");
        alex.setPersonalGold(150L);
        alex.setLevel(1);
        alex.setStrExp(50L);
        alex.setIntExp(80L);
        alex.setWeaExp(40L);
        alex.setChaExp(30L);
        alex = userRepository.save(alex);

        User sam = new User();
        sam.setCouple(couple);
        sam.setUsername("sam");
        sam.setPersonalGold(120L);
        sam.setLevel(1);
        sam.setStrExp(40L);
        sam.setIntExp(90L);
        sam.setWeaExp(60L);
        sam.setChaExp(50L);
        sam = userRepository.save(sam);

        // 7. Seed Starter Inventory
        CoupleInventory invHouse = new CoupleInventory();
        invHouse.setCoupleId(couple.getId());
        invHouse.setItem(house1);
        invHouse.setSlotCode("HOUSE_SLOT");
        inventoryRepository.save(invHouse);

        CoupleInventory invDesk = new CoupleInventory();
        invDesk.setCoupleId(couple.getId());
        invDesk.setItem(desk);
        invDesk.setSlotCode("LIVING_ROOM_DESK");
        invDesk.setGridX(4);
        invDesk.setGridY(6);
        inventoryRepository.save(invDesk);

        // 8. Seed Sample Quests for both users
        Quest q1 = createQuest(couple.getId(), alex.getId(), "Chạy bộ 30 phút buổi sáng", CycleType.DAILY, StatType.STRENGTH, 40L, 50L);
        Quest q2 = createQuest(couple.getId(), alex.getId(), "Đọc 20 trang sách chuyên ngành", CycleType.DAILY, StatType.INTELLIGENCE, 50L, 60L);
        Quest q3 = createQuest(couple.getId(), sam.getId(), "Tập Yoga và thiền 20 phút", CycleType.DAILY, StatType.STRENGTH, 40L, 50L);
        Quest q4 = createQuest(couple.getId(), sam.getId(), "Ghi chép chi tiêu đầy đủ trong ngày", CycleType.DAILY, StatType.WEALTH, 30L, 40L);
        questRepository.saveAll(List.of(q1, q2, q3, q4));

        // 9. Seed a Sticky Note on the desk
        StickyNote note = new StickyNote();
        note.setCoupleId(couple.getId());
        note.setAuthorId(sam.getId());
        note.setContent("Chào buổi sáng anh yêu! Đừng quên uống nhiều nước và chạy bộ nhé <3");
        note.setPosX(4.0);
        note.setPosY(6.0);
        stickyNoteRepository.save(note);

        log.info("Database seeding completed successfully! Room: 'our-home' with users: 'alex' & 'sam'.");
    }

    private Item createItem(String name, ItemType type, Long price, String assetUrl, String description) {
        Item item = new Item();
        item.setName(name);
        item.setType(type);
        item.setPrice(price);
        item.setAssetUrl(assetUrl);
        item.setDescription(description);
        return item;
    }

    private Quest createQuest(Long coupleId, Long assigneeId, String title, CycleType cycleType, StatType statType, Long expReward, Long goldReward) {
        Quest q = new Quest();
        q.setCoupleId(coupleId);
        q.setAssigneeId(assigneeId);
        q.setTitle(title);
        q.setCycleType(cycleType);
        q.setStatType(statType);
        q.setExpReward(expReward);
        q.setGoldReward(goldReward);
        q.setStatus(QuestStatus.PENDING);
        return q;
    }
}
