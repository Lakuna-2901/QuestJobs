package com.khazovgames.questjobs.quests.rewards;
import java.lang.reflect.Method;
import java.util.Collection;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import com.khazovgames.questjobs.utils.SerializeField;
/** Slimefun lookup via reflection so the plugin compiles/runs without Slimefun installed. */
public class SlimeFunItemQuestReward extends QuestReward {
    private static final long serialVersionUID = -6446425245006592577L;
    @SerializeField(name="Slime Fun Item Name")
    private String itemName;
    public SlimeFunItemQuestReward(int amount, String itemName) { super(amount); this.itemName = itemName; }
    @Override public boolean GiveReward(Player player) {
        ItemStack item = GetSlimeItem();
        if (item != null) {
            item = item.clone(); item.setAmount((int) amount);
            player.getInventory().addItem(item);
            return true;
        }
        return false;
    }
    public ItemStack GetSlimeItem() {
        try {
            Class<?> slimefun = Class.forName("me.mrCookieSlime.Slimefun.api.Slimefun");
            Method listIDs = slimefun.getMethod("listIDs");
            Collection<?> ids = (Collection<?>) listIDs.invoke(null);
            if (!ids.contains(itemName.toUpperCase())) return null;
            Class<?> slimeItemClass = Class.forName("me.mrCookieSlime.Slimefun.Objects.SlimefunItem.SlimefunItem");
            Object slimeItem = slimeItemClass.getMethod("getByName", String.class).invoke(null, itemName.toUpperCase());
            return slimeItem == null ? null : (ItemStack) slimeItemClass.getMethod("getItem").invoke(slimeItem);
        } catch (Throwable e) { return null; }
    }
    @Override public String toString() {
        ItemStack item = GetSlimeItem();
        return amount + " x " + (item == null ? "Unknown Item" : itemName);
    }
}
