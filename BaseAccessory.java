abstract class BaseCharacter implements Character {
    protected String name; //ต้องเผื่อแผ่ให้คลาสลูก
    protected int hp;
    protected int attack;
    protected int defense;
    protected double speed;
    protected boolean isGuarding = false;

    /**
     * Preconditions: name != null , hp >0  , attack >=0  , defense >= 0, speed>= 0
     *
     * Postconditions: คืนค่าอ็อบเจกต์ BaseCharacter ที่สร้างขึ้นใหม่
     *
     * Side Effects: กำหนดค่าเริ่มต้นให้ฟิลด์ name, hp, attack, defense, speed และตั้งค่า isGuarding = false
     */

    public BaseCharacter(String name, int hp, int attack, int defense, double speed) {
        this.name = name;
        this.hp = hp;
        this.attack = attack;
        this.defense = defense;
        this.speed = speed;
    }

    /**
     *
     * Preconditions: ไม่มี
     *
     * Postconditions: คืนค่า String ซึ่งเป็นชื่อของตัวละคร (name)
     *
     * Side Effects: ไม่มี
     */
    @Override
    public String getName() { return name; }



    /**
     *
     * Preconditions: ไม่มี
     *
     * Postconditions: คืนค่า int ซึ่งเป็นพลังชีวิตปัจจุบันของตัวละคร (hp)
     *
     * Side Effects: ไม่มี
     */
    @Override
    public int getHP() { return hp; }

    /**
     * Preconditions: amount >= 0
     *
     * Postconditions: ไม่มี (เป็นเมธอด void)
     *
     * Side Effects: ลดค่า hp ของตัวละครลง (โดยให้ hp >= 0 เสมอ), รีเซ็ตค่า isGuarding = false และแสดงผลข้อความทางหน้าจอ
     *
     */
    @Override
    public void takeDamage(int amount) {
        int damage = amount - defense;
        if (damage < 1) damage = 1; // โดนอย่างน้อย 1 เสมอ

        if (isGuarding) {
            damage = damage / 2; // ตั้งการ์ดลดดาเมจครึ่งนึง
            isGuarding = false;
            System.out.println(name + " ตั้งการ์ด! ลดความเสียหายลงครึ่งหนึ่ง");
        }

        hp = hp - damage;
        if (hp < 0) hp = 0;
        System.out.println(name + " โดนดาเมจ " + damage + " (HP เหลือ: " + hp + ")");
    }

    /**
     *
     * Preconditions: item != null
     *
     * Postconditions: ไม่มี (เป็นเมธอด void)
     *
     * Side Effects: เรียกใช้ item.applyEffect(this) เพื่อเพิ่มค่าสถานะของตัวละคร และแสดงผลข้อความทางหน้าจอ
     */
    @Override
    public void equip(Accessory item) {
        System.out.println(name + " สวมใส่ " + item.getItemName());
        item.applyEffect(this);
    }

    /**
     * Preconditions: item != null
     *
     * Postconditions: ไม่มี (เป็นเมธอด void)
     *
     * Side Effects: เรียกใช้ item.removeEffect(this) เพื่อลดค่าสถานะของตัวละคร และแสดงผลข้อความทางหน้าจอ
     */
    @Override
    public void unequip(Accessory item) {
        System.out.println(name + " ถอด " + item.getItemName());
        item.removeEffect(this);
    }
}
