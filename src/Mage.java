/** ตัวละครสายเวทมนตร์ */
public interface Mage extends Character {
    /** MP ที่ใช้ต่อการร่ายเวท 1 ครั้ง */
    int SPELL_COST = 10;

    int getMp();

    /**
     * ใช้ MP 10 ร่ายเวทโจมตีด้วยพลังโจมตี 2 เท่า (ยังถูกหักด้วยพลังป้องกันของเป้าหมาย)
     * @return ความเสียหายจริง (0 และไม่เสีย MP ถ้า MP ไม่พอหรือมีฝ่ายใดตายแล้ว)
     */
    int castSpell(Character target);
}
