package gay.beeisyou.client.mixin;

import gay.beeisyou.client.gui.DietWidget;
import gay.beeisyou.mixinterface.DietDataHolder;
import net.minecraft.client.gui.screens.inventory.AbstractRecipeBookScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.gui.screens.recipebook.RecipeBookComponent;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.InventoryMenu;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InventoryScreen.class)
public abstract class InventoryScreenMixin extends AbstractRecipeBookScreen<InventoryMenu> {
    public InventoryScreenMixin(final InventoryMenu menu, final RecipeBookComponent<?> recipeBookComponent, final Inventory inventory, final Component title) {
        super(menu, recipeBookComponent, inventory, title);
    }

    @Inject(method = "<init>", at = @At("TAIL"))
    private void diet$addWidget(final Player player, final CallbackInfo ci) {
        this.addRenderableWidget(
                new DietWidget(80, 80,
                        ((DietDataHolder)player).diet$get(),
                        this,
                        ((AbstractRecipeBookScreenMixin)this).getRecipeBookComponent()::isActive
                )
        );
    }
}
