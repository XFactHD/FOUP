package io.github.xfacthd.foup.common.datagen.provider;

import io.github.xfacthd.foup.common.FoupContent;
import io.github.xfacthd.foup.common.recipe.AddFoupToCartRecipe;
import io.github.xfacthd.foup.common.util.Utils;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.common.Tags;

public final class FoupRecipeProvider extends RecipeProvider {
    public FoupRecipeProvider(BootstrapContext<Recipe<?>> recipeOutput, BootstrapContext<Advancement> advancementOutput) {
        super(recipeOutput, advancementOutput);
    }

    @Override
    protected void buildRecipes() {
        shaped(FoupContent.BLOCK_RAIL, 3)
                .pattern("III")
                .pattern("RRR")
                .pattern("III")
                .define('I', Tags.Items.INGOTS_IRON)
                .define('R', Items.RAIL)
                .unlockedBy("hasRail", has(Items.RAIL))
                .save(output);

        shaped(FoupContent.BLOCK_RAIL_CURVE, 3)
                .pattern("RR")
                .pattern(" R")
                .define('R', FoupContent.BLOCK_RAIL.value())
                .unlockedBy("hasOverheadRail", has(FoupContent.BLOCK_RAIL.value()))
                .save(output);

        shaped(FoupContent.BLOCK_RAIL_SWITCH, 4)
                .pattern("RRR")
                .pattern(" R ")
                .define('R', FoupContent.BLOCK_RAIL.value())
                .unlockedBy("hasOverheadRail", has(FoupContent.BLOCK_RAIL.value()))
                .save(output);

        shaped(FoupContent.BLOCK_RAIL_STATION, 1)
                .pattern("DGD")
                .pattern("RRR")
                .define('D', Tags.Items.DUSTS_REDSTONE)
                .define('G', Tags.Items.INGOTS_GOLD)
                .define('R', FoupContent.BLOCK_RAIL.value())
                .unlockedBy("hasOverheadRail", has(FoupContent.BLOCK_RAIL.value()))
                .save(output);

        shaped(FoupContent.BLOCK_FOUP_LOADER, 1)
                .pattern("IFI")
                .pattern("IHI")
                .pattern("ICI")
                .define('I', Tags.Items.INGOTS_IRON)
                .define('F', FoupContent.ITEM_FOUP)
                .define('H', Items.HOPPER)
                .define('C', Tags.BlockItems.CHESTS_WOODEN.item())
                .unlockedBy("hasHopper", has(Items.HOPPER))
                .save(output);

        shaped(FoupContent.BLOCK_FOUP_STORAGE_INTERFACE, 1)
                .pattern("IDI")
                .pattern("IHI")
                .define('I', Tags.Items.INGOTS_IRON)
                .define('D', Items.IRON_TRAPDOOR)
                .define('H', Items.HOPPER)
                .unlockedBy("hasHopper", has(Items.HOPPER))
                .save(output);

        shaped(FoupContent.BLOCK_FOUP_STORAGE_LOCKER, 1)
                .pattern("IFI")
                .pattern("FCF")
                .pattern("IFI")
                .define('I', Tags.Items.INGOTS_IRON)
                .define('F', FoupContent.ITEM_FOUP)
                .define('C', Tags.BlockItems.CHESTS_WOODEN.item())
                .unlockedBy("hasChest", has(Tags.BlockItems.CHESTS_WOODEN.item()))
                .save(output);

        shaped(FoupContent.ITEM_CART, 1)
                .pattern("NRN")
                .pattern("III")
                .pattern("ICI")
                .define('N', Tags.Items.NUGGETS_IRON)
                .define('R', Tags.BlockItems.STORAGE_BLOCKS_REDSTONE.item())
                .define('I', Tags.Items.INGOTS_IRON)
                .define('C', Tags.BlockItems.CHESTS_WOODEN.item())
                .unlockedBy("hasOverheadRail", has(FoupContent.BLOCK_RAIL.value()))
                .save(output);

        shaped(FoupContent.ITEM_FOUP, 1)
                .pattern("III")
                .pattern("GCG")
                .pattern("III")
                .define('I', Tags.Items.INGOTS_IRON)
                .define('G', Tags.BlockItems.GLASS_BLOCKS_CHEAP.item())
                .define('C', Tags.BlockItems.CHESTS_WOODEN.item())
                .unlockedBy("hasChest", has(Tags.BlockItems.CHESTS_WOODEN.item()))
                .save(output);

        shaped(FoupContent.ITEM_RAIL_INSPECTOR, 1)
                .pattern(" NG")
                .pattern(" IN")
                .pattern("I  ")
                .define('I', Tags.Items.INGOTS_IRON)
                .define('N', Tags.Items.NUGGETS_IRON)
                .define('G', Tags.BlockItems.GLASS_PANES.item())
                .unlockedBy("hasGlassPane", has(Tags.BlockItems.GLASS_PANES.item()))
                .save(output);

        output.accept(key("add_foup_to_cart"), new AddFoupToCartRecipe(), null);
    }

    private ShapedRecipeBuilder shaped(Holder<? extends ItemLike> result, int count) {
        return ShapedRecipeBuilder.shaped(items, RecipeCategory.TRANSPORTATION, result.value(), count);
    }

    private static ResourceKey<Recipe<?>> key(String path) {
        return ResourceKey.create(Registries.RECIPE, Utils.rl(path));
    }
}
