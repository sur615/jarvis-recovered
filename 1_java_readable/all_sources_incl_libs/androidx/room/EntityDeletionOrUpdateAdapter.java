package androidx.room;

import java.util.Iterator;
import kotlin.jvm.internal.AbstractC1547i;
import p146o0.InterfaceC1906j;

/* loaded from: classes.dex */
public abstract class EntityDeletionOrUpdateAdapter<T> extends SharedSQLiteStatement {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EntityDeletionOrUpdateAdapter(RoomDatabase roomDatabase) {
        super(roomDatabase);
        AbstractC1547i.m3505e("database", roomDatabase);
    }

    public abstract void bind(InterfaceC1906j interfaceC1906j, T t3);

    @Override // androidx.room.SharedSQLiteStatement
    public abstract String createQuery();

    public final int handle(T t3) {
        InterfaceC1906j acquire = acquire();
        try {
            bind(acquire, t3);
            return acquire.executeUpdateDelete();
        } finally {
            release(acquire);
        }
    }

    public final int handleMultiple(Iterable<? extends T> iterable) {
        AbstractC1547i.m3505e("entities", iterable);
        InterfaceC1906j acquire = acquire();
        try {
            Iterator<? extends T> it = iterable.iterator();
            int i = 0;
            while (it.hasNext()) {
                bind(acquire, it.next());
                i += acquire.executeUpdateDelete();
            }
            return i;
        } finally {
            release(acquire);
        }
    }

    public final int handleMultiple(T[] tArr) {
        AbstractC1547i.m3505e("entities", tArr);
        InterfaceC1906j acquire = acquire();
        try {
            int i = 0;
            for (T t3 : tArr) {
                bind(acquire, t3);
                i += acquire.executeUpdateDelete();
            }
            return i;
        } finally {
            release(acquire);
        }
    }
}
