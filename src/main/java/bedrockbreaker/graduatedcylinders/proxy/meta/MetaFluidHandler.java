package bedrockbreaker.graduatedcylinders.proxy.meta;

import bedrockbreaker.graduatedcylinders.api.MetaHandler;
import bedrockbreaker.graduatedcylinders.proxy.handler.FluidHandlerItem;
import bedrockbreaker.graduatedcylinders.proxy.mode.IngotMode;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidContainerRegistry;
import net.minecraftforge.fluids.IFluidContainerItem;

public class MetaFluidHandler extends MetaHandler {

	public MetaFluidHandler() {
		super();
		this.modes.add(IngotMode.INSTANCE);
	}

	@Override
	public boolean hasHandler(ItemStack itemStack) {
		return isSingleItem(itemStack) && (getFluidContainerItem(itemStack) != null || FluidContainerRegistry.isContainer(itemStack));
	}

	@Override
	public FluidHandlerItem getHandler(ItemStack itemStack) {
		if (!isSingleItem(itemStack)) return null;
		IFluidContainerItem container = getFluidContainerItem(itemStack);
		if (container != null) return new FluidHandlerItem(container, itemStack);
		return FluidContainerRegistry.isContainer(itemStack) ? new FluidHandlerItem(itemStack) : null;
	}

	private static boolean isSingleItem(ItemStack itemStack) {
		return itemStack != null && itemStack.getItem() != null && itemStack.stackSize == 1;
	}

	private static IFluidContainerItem getFluidContainerItem(ItemStack itemStack) {
		Item item = itemStack.getItem();
		if (!(item instanceof IFluidContainerItem)) return null;
		IFluidContainerItem container = (IFluidContainerItem) item;
		// Meta-items can share this interface across subtypes that have no fluid storage.
		return container.getCapacity(itemStack) > 0 ? container : null;
	}
}
