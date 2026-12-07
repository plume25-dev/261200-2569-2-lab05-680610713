# Lab 05

---

## 1. How and Where to Store Data

* interface Character, Fighter, Mage, Accessory, AttackAccessory, DefenseAccessory: ไม่เก็บข้อมูล มีแค่ operation ที่ตกลงกันไว้ตาม Lab04
* abstract class BaseCharacter: เก็บข้อมูลที่ตัวละครทุกอาชีพมีเหมือนกัน คือ name, hp, baseAttack, baseDefense และรายการ accessory ที่สวมอยู่ (สูงสุด 2 ชิ้น)
* class Knight และ BlackMage: ไม่เก็บข้อมูลซ้ำกับ BaseCharacter ส่งค่าเริ่มต้นขึ้นไปทาง super(...) BlackMage เก็บ mp เพิ่มเพราะมีแค่สายเวทที่ใช้
* abstract class BaseAccessory: เก็บ name ที่ accessory ทุกชิ้นมีเหมือนกัน
* ไม่เก็บ attack / defense รวมโบนัสเป็น field เพราะคำนวณจากค่าพื้นฐานกับ accessory ที่สวมอยู่ได้เสมอ ถอดชิ้นไหนออกค่าก็กลับเป็นเดิมเอง
* field ทุกตัวเป็น private แก้ค่าได้ผ่าน method เท่านั้น

---

## 2. What Operations are Needed

* BaseCharacter (ใช้ร่วมกันทุกอาชีพ จึงไม่ต้องเขียนซ้ำในแต่ละคลาส):
  * getName(), getHp(), getAttack(), getDefense(), isAlive()
  * takeDamage(amount): รับความเสียหายหักด้วยพลังป้องกัน
  * equip(accessory): สวม accessory
  * hit(target, power) และ canTarget(target): protected ให้ท่าโจมตีของทุกอาชีพเรียกใช้
* Knight (implements Fighter): attack(target)
* BlackMage (implements Mage): getMp(), castSpell(target)
* PowerGauntlet (AttackAccessory): getAttackBonus()
* IronRing (DefenseAccessory): getDefenseBonus()
* Lab05: คลาส main สำหรับสาธิตการสวมใส่ การต่อสู้ และการใช้งานผ่าน type ของ interface

---

## 3. How and Where to Compute Information

* ใน BaseCharacter:
  * getAttack(): ค่าพื้นฐาน + getAttackBonus() ของทุกชิ้นที่เป็น AttackAccessory (เช็กด้วย instanceof)
  * getDefense(): ค่าพื้นฐาน + getDefenseBonus() ของทุกชิ้นที่เป็น DefenseAccessory
  * takeDamage(): ความเสียหาย = max(1, amount − getDefense()) แต่ไม่เกิน HP ที่เหลือ ถ้าตายแล้วคืน 0
  * equip(): ปฏิเสธถ้าเป็น null, สวมครบ 2 ชิ้นแล้ว หรือสวมชิ้นเดิมอยู่แล้ว
  * hit(): ถ้าฝ่ายใดตายแล้วคืน 0 ไม่เช่นนั้นเรียก target.takeDamage(power)
* ใน Knight: attack() เรียก hit(target, getAttack())
* ใน BlackMage: castSpell() ถ้า MP ไม่พอหรือมีฝ่ายใดตายแล้วคืน 0 โดยไม่เสีย MP ไม่เช่นนั้นหัก MP 10 แล้วเรียก hit(target, getAttack() × 2)
* ใน BaseAccessory: getName() และ toString() ใช้ร่วมกัน
