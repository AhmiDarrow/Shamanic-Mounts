package tk.darrow.shamanicmounts.entity;

import java.util.UUID;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.nbt.Tag;
import org.junit.jupiter.api.Test;
import tk.darrow.shamanicmounts.genome.Founders;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MountHerdDataTest {
	@Test
	void anUnloadedRenameSurvivesRestartAndReleaseClearsIt() {
		MountHerdData herd = new MountHerdData();
		UUID owner = UUID.randomUUID();
		UUID mount = UUID.randomUUID();
		herd.adopt(mount, owner, "Before", false, Founders.eightfold(), null, null, 0);

		assertTrue(herd.rename(owner, mount, "After"));
		MountHerdData reloaded = MountHerdData.load(herd.save(new CompoundTag(), null), null);
		assertEquals("After", reloaded.book().get(mount).name());
		assertEquals(mount, NbtUtils.loadUUID(reloaded.save(new CompoundTag(), null)
				.getList("PendingRenames", Tag.TAG_INT_ARRAY).getFirst()));

		assertTrue(reloaded.release(owner, mount));
		assertTrue(reloaded.save(new CompoundTag(), null).getList("PendingRenames", Tag.TAG_INT_ARRAY).isEmpty());
	}
}
