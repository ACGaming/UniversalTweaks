package mod.acgaming.universaltweaks.tweaks.performance.entitydata.mixin;

import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.locks.ReadWriteLock;

import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.ReportedException;

import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// Courtesy of JellySquid (Lithium, entity.data_tracker)
// Lock-free reads are safe because the entry map only changes structurally during registration
@Mixin(EntityDataManager.class)
public abstract class UTEntityDataManagerMixin
{
    @Unique
    private static final EntityDataManager.DataEntry<?>[] UT$EMPTY = new EntityDataManager.DataEntry<?>[0];

    @Shadow
    @Final
    private Map<Integer, EntityDataManager.DataEntry<?>> entries;

    @Shadow
    @Final
    private ReadWriteLock lock;

    @Unique
    private EntityDataManager.DataEntry<?>[] ut$entriesArray = UT$EMPTY;

    @Inject(method = "setEntry", at = @At("TAIL"))
    private void utMirrorEntry(DataParameter<?> key, Object value, CallbackInfo ci)
    {
        int id = key.getId();
        this.lock.readLock().lock();
        EntityDataManager.DataEntry<?> entry;
        try
        {
            entry = this.entries.get(id);
        }
        finally
        {
            this.lock.readLock().unlock();
        }
        this.ut$store(id, entry);
    }

    /**
     * @author JellySquid, ACGaming
     * @reason Lock-free array lookup instead of a locked boxed map lookup
     */
    @Overwrite
    @SuppressWarnings("unchecked")
    private <T> EntityDataManager.DataEntry<T> getEntry(DataParameter<T> key)
    {
        int id = key.getId();
        EntityDataManager.DataEntry<?>[] array = this.ut$entriesArray;
        if (id >= 0 && id < array.length)
        {
            EntityDataManager.DataEntry<?> entry = array[id];
            if (entry != null) return (EntityDataManager.DataEntry<T>) entry;
        }
        return this.ut$getEntrySlow(key);
    }

    // Entries added to the map by reflection bypass setEntry
    @Unique
    @SuppressWarnings("unchecked")
    private <T> EntityDataManager.DataEntry<T> ut$getEntrySlow(DataParameter<T> key)
    {
        this.lock.readLock().lock();
        EntityDataManager.DataEntry<T> entry;
        try
        {
            entry = (EntityDataManager.DataEntry<T>) this.entries.get(key.getId());
        }
        catch (Throwable throwable)
        {
            CrashReport crashreport = CrashReport.makeCrashReport(throwable, "Getting synched entity data");
            CrashReportCategory crashreportcategory = crashreport.makeCategory("Synched entity data");
            crashreportcategory.addCrashSection("Data ID", key);
            throw new ReportedException(crashreport);
        }
        finally
        {
            this.lock.readLock().unlock();
        }
        if (entry != null) this.ut$store(key.getId(), entry);
        return entry;
    }

    @Unique
    private void ut$store(int id, EntityDataManager.DataEntry<?> entry)
    {
        if (id < 0 || id > 254) return;
        EntityDataManager.DataEntry<?>[] array = this.ut$entriesArray;
        if (id >= array.length)
        {
            array = Arrays.copyOf(array, Math.min(255, Math.max(id + 1, array.length * 2)));
        }
        array[id] = entry;
        this.ut$entriesArray = array;
    }
}
