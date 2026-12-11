package slimeknights.mantle.data.fabric;

import net.fabricmc.fabric.api.resource.IdentifiableResourceReloadListener;
import net.minecraft.resources.Identifier;
import slimeknights.mantle.data.ISafeManagerReloadListener;

public abstract class IdentifiableISafeManagerReloadListener implements ISafeManagerReloadListener, IdentifiableResourceReloadListener {
  
  private final Identifier id;
  
  protected IdentifiableISafeManagerReloadListener(Identifier id) {
    this.id = id;
  }
  
  @Override
  public Identifier getFabricId() {
    return id;
  }
}
