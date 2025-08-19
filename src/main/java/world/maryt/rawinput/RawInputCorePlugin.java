package world.maryt.rawinput;

import java.util.Map;

import net.minecraftforge.fml.relauncher.IFMLLoadingPlugin;

/**
 * Coremod plugin that transforms jinput classes with ASM
 * This ensures our safety check is applied before problematic input devices can crash the game
 */
@IFMLLoadingPlugin.MCVersion("1.12.2")
@IFMLLoadingPlugin.Name("RawInput Coremod")
public class RawInputCorePlugin implements IFMLLoadingPlugin {
  @Override
  public String[] getASMTransformerClass() {
      return new String[]{"world.maryt.rawinput.RawInputCoreTransformer"};
  }
  
  @Override
  public String getModContainerClass() {
      return null;
  }
  
  @Override
  public String getSetupClass() {
      return null;
  }
  
  @Override
  public void injectData(Map<String, Object> data) {
      // No additional data needed
  }
  
  @Override
  public String getAccessTransformerClass() {
      return null;
  }
}
