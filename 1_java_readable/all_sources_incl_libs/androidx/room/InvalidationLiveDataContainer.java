package androidx.room;

import androidx.lifecycle.AbstractC1003D;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.AbstractC1547i;

/* loaded from: classes.dex */
public final class InvalidationLiveDataContainer {
    private final RoomDatabase database;
    private final Set<AbstractC1003D> liveDataSet;

    public InvalidationLiveDataContainer(RoomDatabase roomDatabase) {
        AbstractC1547i.m3505e("database", roomDatabase);
        this.database = roomDatabase;
        Set<AbstractC1003D> newSetFromMap = Collections.newSetFromMap(new IdentityHashMap());
        AbstractC1547i.m3504d("newSetFromMap(IdentityHashMap())", newSetFromMap);
        this.liveDataSet = newSetFromMap;
    }

    public final <T> AbstractC1003D create(String[] strArr, boolean z2, Callable<T> callable) {
        AbstractC1547i.m3505e("tableNames", strArr);
        AbstractC1547i.m3505e("computeFunction", callable);
        return new RoomTrackingLiveData(this.database, this, z2, callable, strArr);
    }

    public final Set<AbstractC1003D> getLiveDataSet$room_runtime_release() {
        return this.liveDataSet;
    }

    public final void onActive(AbstractC1003D abstractC1003D) {
        AbstractC1547i.m3505e("liveData", abstractC1003D);
        this.liveDataSet.add(abstractC1003D);
    }

    public final void onInactive(AbstractC1003D abstractC1003D) {
        AbstractC1547i.m3505e("liveData", abstractC1003D);
        this.liveDataSet.remove(abstractC1003D);
    }
}
