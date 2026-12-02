package androidx.room;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AbstractC1547i;
import kotlin.jvm.internal.AbstractC1561w;
import p055P.C0526V;
import p088Y1.AbstractC0930j;
import p091Z1.C0972c;
import p092a.AbstractC0979a;
import p146o0.InterfaceC1906j;

/* loaded from: classes.dex */
public abstract class EntityInsertionAdapter<T> extends SharedSQLiteStatement {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EntityInsertionAdapter(RoomDatabase roomDatabase) {
        super(roomDatabase);
        AbstractC1547i.m3505e("database", roomDatabase);
    }

    public abstract void bind(InterfaceC1906j interfaceC1906j, T t3);

    public final void insert(T t3) {
        InterfaceC1906j acquire = acquire();
        try {
            bind(acquire, t3);
            acquire.executeInsert();
        } finally {
            release(acquire);
        }
    }

    public final long insertAndReturnId(T t3) {
        InterfaceC1906j acquire = acquire();
        try {
            bind(acquire, t3);
            return acquire.executeInsert();
        } finally {
            release(acquire);
        }
    }

    public final long[] insertAndReturnIdsArray(Collection<? extends T> collection) {
        AbstractC1547i.m3505e("entities", collection);
        InterfaceC1906j acquire = acquire();
        try {
            long[] jArr = new long[collection.size()];
            int i = 0;
            for (T t3 : collection) {
                int i3 = i + 1;
                if (i < 0) {
                    AbstractC0930j.m1934j0();
                    throw null;
                }
                bind(acquire, t3);
                jArr[i] = acquire.executeInsert();
                i = i3;
            }
            release(acquire);
            return jArr;
        } catch (Throwable th) {
            release(acquire);
            throw th;
        }
    }

    public final Long[] insertAndReturnIdsArrayBox(Collection<? extends T> collection) {
        AbstractC1547i.m3505e("entities", collection);
        InterfaceC1906j acquire = acquire();
        Iterator<? extends T> it = collection.iterator();
        try {
            int size = collection.size();
            Long[] lArr = new Long[size];
            for (int i = 0; i < size; i++) {
                bind(acquire, it.next());
                lArr[i] = Long.valueOf(acquire.executeInsert());
            }
            return lArr;
        } finally {
            release(acquire);
        }
    }

    public final List<Long> insertAndReturnIdsList(T[] tArr) {
        AbstractC1547i.m3505e("entities", tArr);
        InterfaceC1906j acquire = acquire();
        try {
            C0972c m2053p = AbstractC0979a.m2053p();
            for (T t3 : tArr) {
                bind(acquire, t3);
                m2053p.add(Long.valueOf(acquire.executeInsert()));
            }
            C0972c m2046i = AbstractC0979a.m2046i(m2053p);
            release(acquire);
            return m2046i;
        } catch (Throwable th) {
            release(acquire);
            throw th;
        }
    }

    public final void insert(T[] tArr) {
        AbstractC1547i.m3505e("entities", tArr);
        InterfaceC1906j acquire = acquire();
        try {
            for (T t3 : tArr) {
                bind(acquire, t3);
                acquire.executeInsert();
            }
        } finally {
            release(acquire);
        }
    }

    public final long[] insertAndReturnIdsArray(T[] tArr) {
        AbstractC1547i.m3505e("entities", tArr);
        InterfaceC1906j acquire = acquire();
        try {
            long[] jArr = new long[tArr.length];
            int length = tArr.length;
            int i = 0;
            int i3 = 0;
            while (i < length) {
                int i4 = i3 + 1;
                bind(acquire, tArr[i]);
                jArr[i3] = acquire.executeInsert();
                i++;
                i3 = i4;
            }
            return jArr;
        } finally {
            release(acquire);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Long[] insertAndReturnIdsArrayBox(T[] tArr) {
        AbstractC1547i.m3505e("entities", tArr);
        InterfaceC1906j acquire = acquire();
        C0526V m3515c = AbstractC1561w.m3515c(tArr);
        try {
            int length = tArr.length;
            Long[] lArr = new Long[length];
            for (int i = 0; i < length; i++) {
                bind(acquire, m3515c.next());
                lArr[i] = Long.valueOf(acquire.executeInsert());
            }
            return lArr;
        } finally {
            release(acquire);
        }
    }

    public final List<Long> insertAndReturnIdsList(Collection<? extends T> collection) {
        AbstractC1547i.m3505e("entities", collection);
        InterfaceC1906j acquire = acquire();
        try {
            C0972c m2053p = AbstractC0979a.m2053p();
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                bind(acquire, it.next());
                m2053p.add(Long.valueOf(acquire.executeInsert()));
            }
            C0972c m2046i = AbstractC0979a.m2046i(m2053p);
            release(acquire);
            return m2046i;
        } catch (Throwable th) {
            release(acquire);
            throw th;
        }
    }

    public final void insert(Iterable<? extends T> iterable) {
        AbstractC1547i.m3505e("entities", iterable);
        InterfaceC1906j acquire = acquire();
        try {
            Iterator<? extends T> it = iterable.iterator();
            while (it.hasNext()) {
                bind(acquire, it.next());
                acquire.executeInsert();
            }
        } finally {
            release(acquire);
        }
    }
}
