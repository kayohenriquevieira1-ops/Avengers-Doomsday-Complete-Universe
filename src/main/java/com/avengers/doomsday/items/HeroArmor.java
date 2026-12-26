package com.avengers.doomsday.items;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.MobEffects;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.PotionEffect;
import net.minecraft.world.World;

public class HeroArmor extends ItemArmor {
 public enum Hero { IRON_MAN, THOR, CAPTAIN_AMERICA, DOCTOR_DOOM }
 private final Hero hero;
 public HeroArmor(ArmorMaterial material,int type,Hero hero){
  super(material,0,slot(type));
  this.hero=hero;
 }
 private static EntityEquipmentSlot slot(int t){
  switch(t){
   case 0:return EntityEquipmentSlot.HEAD;
   case 1:return EntityEquipmentSlot.CHEST;
   case 2:return EntityEquipmentSlot.LEGS;
   default:return EntityEquipmentSlot.FEET;
  }
 }
 @Override public String getArmorTexture(ItemStack s,Entity e,EntityEquipmentSlot slot,String type){
  return "avengersdoomsday:textures/models/armor/"+hero.name().toLowerCase()+"_layer_"+(slot==EntityEquipmentSlot.LEGS?"2":"1")+".png";
 }
 @Override public void onArmorTick(World w,EntityPlayer p,ItemStack s){
  if(w.isRemote||!full(p))return;
  switch(hero){
   case IRON_MAN:
    p.addPotionEffect(new PotionEffect(MobEffects.SPEED,60,1,true,false));
    p.addPotionEffect(new PotionEffect(MobEffects.FIRE_RESISTANCE,60,0,true,false));
    break;
   case THOR:
    p.addPotionEffect(new PotionEffect(MobEffects.STRENGTH,60,1,true,false));
    p.addPotionEffect(new PotionEffect(MobEffects.RESISTANCE,60,0,true,false));
    break;
   case CAPTAIN_AMERICA:
    p.addPotionEffect(new PotionEffect(MobEffects.SPEED,60,0,true,false));
    p.addPotionEffect(new PotionEffect(MobEffects.RESISTANCE,60,0,true,false));
    break;
   case DOCTOR_DOOM:
    p.addPotionEffect(new PotionEffect(MobEffects.RESISTANCE,60,1,true,false));
    p.addPotionEffect(new PotionEffect(MobEffects.NIGHT_VISION,220,0,true,false));
    break;
  }
 }
 private boolean full(EntityLivingBase p){
  return is(p.getItemStackFromSlot(EntityEquipmentSlot.HEAD))
   &&is(p.getItemStackFromSlot(EntityEquipmentSlot.CHEST))
   &&is(p.getItemStackFromSlot(EntityEquipmentSlot.LEGS))
   &&is(p.getItemStackFromSlot(EntityEquipmentSlot.FEET));
 }
 private boolean is(ItemStack s){
  return !s.isEmpty()&&s.getItem() instanceof HeroArmor&&((HeroArmor)s.getItem()).hero==hero;
 }
}
