package com.avengers.doomsday.init;
import com.avengers.doomsday.AvengersDoomsday;
import com.avengers.doomsday.items.HeroArmor;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.item.ItemArmor;
import net.minecraftforge.common.util.EnumHelper;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.ArrayList;
import java.util.List;
public final class ModItems {
 public static final List<Item> ITEMS=new ArrayList<Item>();
 public static final CreativeTabs TAB=new CreativeTabs("avengers_doomsday"){
  @Override @SideOnly(Side.CLIENT) public Item getTabIconItem(){return ITEMS.isEmpty()?net.minecraft.init.Items.IRON_HELMET:ITEMS.get(0);}
 };
 private static ItemArmor.ArmorMaterial mat(String n,int d,int[] r,int e){return EnumHelper.addArmorMaterial(n,AvengersDoomsday.MODID+":"+n,d,r,e,net.minecraft.init.SoundEvents.ITEM_ARMOR_EQUIP_IRON,2.0F);}
 private static void set(String p,ItemArmor.ArmorMaterial m,HeroArmor.Hero h){
  String[] s={"helmet","chestplate","leggings","boots"};
  for(int i=0;i<4;i++){Item x=new HeroArmor(m,i,h);x.setRegistryName(AvengersDoomsday.MODID,p+"_"+s[i]);x.setTranslationKey(AvengersDoomsday.MODID+"."+p+"_"+s[i]);x.setCreativeTab(TAB);ITEMS.add(x);}
 }
 static {
  set("iron_man",mat("iron_man",40,new int[]{4,9,7,4},20),HeroArmor.Hero.IRON_MAN);
  set("thor",mat("thor",38,new int[]{4,8,7,4},18),HeroArmor.Hero.THOR);
  set("captain_america",mat("captain_america",34,new int[]{3,7,6,3},16),HeroArmor.Hero.CAPTAIN_AMERICA);
  set("doctor_doom",mat("doctor_doom",42,new int[]{4,9,8,4},20),HeroArmor.Hero.DOCTOR_DOOM);
 }
 @Mod.EventBusSubscriber(modid=AvengersDoomsday.MODID)
 public static class Registration {
  @SubscribeEvent public static void registerItems(RegistryEvent.Register<Item> e){e.getRegistry().registerAll(ITEMS.toArray(new Item[0]));}
 }
}