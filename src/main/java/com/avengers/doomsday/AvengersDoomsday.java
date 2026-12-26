package com.avengers.doomsday;
import com.avengers.doomsday.proxy.CommonProxy;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.SidedProxy;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
@Mod(modid=AvengersDoomsday.MODID,name=AvengersDoomsday.NAME,version=AvengersDoomsday.VERSION)
public class AvengersDoomsday {
 public static final String MODID="avengersdoomsday", NAME="Avengers: Doomsday", VERSION="0.1.0";
 @SidedProxy(clientSide="com.avengers.doomsday.proxy.ClientProxy",serverSide="com.avengers.doomsday.proxy.CommonProxy")
 public static CommonProxy proxy;
 @Mod.EventHandler public void preInit(FMLPreInitializationEvent e){proxy.preInit();}
 @Mod.EventHandler public void init(FMLInitializationEvent e){proxy.init();}
}