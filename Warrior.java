// สายอาชีพโจมตี
class Warrior extends BaseCharacter implements Attacker {
    public Warrior(String name) {
        super(name, 150, 25, 10, 5.0); // ส่งค่าเริ่มต้นไปให้ BaseCharacter
    }

    /**
     *
     * Preconditions: name
     *
     * Postconditions: คืนค่าอ็อบเจกต์ Warrior ที่สร้างขึ้นใหม่
     *
     * Side Effects: กำหนดค่าเริ่มต้นให้ฟิลด์ของตัวละคร (hp = 150, attack = 25, defense = 10, speed = 5.0)
     */

    @Override
    public void attack(Character target) {
        System.out.println(name + " ฟันดาบใส่ " + target.getName());
        target.takeDamage(attack);
    }

    /**
     * Preconditions: target
     *
     * Postconditions: ไม่มี (เป็นเมธอด void)
     *
     * Side Effects: เรียกใช้ target.takeDamage(attack) เพื่อลดพลังชีวิตของเป้าหมาย และแสดงผลข้อความทางหน้าจอ
     */

    @Override
    public void guard() {
        isGuarding = true;
        System.out.println(name + " ยกโล่ตั้งการ์ด!");
    }
    /**
     * Preconditions: ไม่มี
     *
     * Postconditions: ไม่มี (เป็นเมธอด void)
     *
     * Side Effects: เปลี่ยนค่าฟิลด์ isGuarding = true และแสดงผลข้อความทางหน้าจอ
     */
}
