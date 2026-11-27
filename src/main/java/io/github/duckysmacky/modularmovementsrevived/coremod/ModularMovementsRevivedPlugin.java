package io.github.duckysmacky.modularmovementsrevived.coremod;

import java.util.Map;

import net.minecraftforge.fml.relauncher.IFMLLoadingPlugin;

@IFMLLoadingPlugin.SortingIndex(1001)
@IFMLLoadingPlugin.Name("Modular Movements Revived")
public class ModularMovementsRevivedPlugin implements IFMLLoadingPlugin {

    @Override
    public String[] getASMTransformerClass() {
        return new String[] {
            "io.github.duckysmacky.modularmovementsrevived.coremod.minecraft.EntityPlayerSP",
            "io.github.duckysmacky.modularmovementsrevived.coremod.minecraft.Entity",
            "io.github.duckysmacky.modularmovementsrevived.coremod.weaponlib.WeaponlibTransformer"
        };
    }

    @Override
    public String getModContainerClass() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public String getSetupClass() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public void injectData(Map<String, Object> data) {
        // TODO Auto-generated method stub

    }

    @Override
    public String getAccessTransformerClass() {
        // TODO Auto-generated method stub
        return null;
    }

}
