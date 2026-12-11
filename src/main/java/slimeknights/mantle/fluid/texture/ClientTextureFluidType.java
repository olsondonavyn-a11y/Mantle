//package slimeknights.mantle.fluid.texture; TODO: PORT
//
//import lombok.RequiredArgsConstructor;
//import net.minecraft.client.Minecraft;
//import net.minecraft.resources.Identifier;
//
//import javax.annotation.Nullable;
//
///** Implementation of {@link IClientFluidTypeExtensions} using {@link FluidTexture} */
//@SuppressWarnings("ClassCanBeRecord") // Want to allow extending to override other properties
//@RequiredArgsConstructor
//public class ClientTextureFluidType implements IClientFluidTypeExtensions {
//  protected final FluidType type;
//
//  @Override
//  public int getTintColor() {
//    return FluidTextureManager.getColor(type);
//  }
//
//  @Override
//  public Identifier getStillTexture() {
//    return FluidTextureManager.getStillTexture(type);
//  }
//
//  @Override
//  public Identifier getFlowingTexture() {
//    return FluidTextureManager.getFlowingTexture(type);
//  }
//
//  @Nullable
//  @Override
//  public Identifier getOverlayTexture() {
//    return FluidTextureManager.getOverlayTexture(type);
//  }
//
//  @Nullable
//  @Override
//  public Identifier getRenderOverlayTexture(Minecraft mc) {
//    return FluidTextureManager.getCameraTexture(type);
//  }
//}
