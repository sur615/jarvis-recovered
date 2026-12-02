package androidx.room;

import android.database.sqlite.SQLiteConstraintException;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AbstractC1547i;
import p091Z1.C0972c;
import p092a.AbstractC0979a;
import p163s2.AbstractC2049j;

/* loaded from: classes.dex */
public final class EntityUpsertionAdapter<T> {
    private final EntityInsertionAdapter<T> insertionAdapter;
    private final EntityDeletionOrUpdateAdapter<T> updateAdapter;

    public EntityUpsertionAdapter(EntityInsertionAdapter<T> entityInsertionAdapter, EntityDeletionOrUpdateAdapter<T> entityDeletionOrUpdateAdapter) {
        AbstractC1547i.m3505e("insertionAdapter", entityInsertionAdapter);
        AbstractC1547i.m3505e("updateAdapter", entityDeletionOrUpdateAdapter);
        this.insertionAdapter = entityInsertionAdapter;
        this.updateAdapter = entityDeletionOrUpdateAdapter;
    }

    private final void checkUniquenessException(SQLiteConstraintException sQLiteConstraintException) {
        String message = sQLiteConstraintException.getMessage();
        if (message == null) {
            throw sQLiteConstraintException;
        }
        if (!AbstractC2049j.m4276G0(message, "unique", true) && !AbstractC2049j.m4276G0(message, "2067", false) && !AbstractC2049j.m4276G0(message, "1555", false)) {
            throw sQLiteConstraintException;
        }
    }

    public final void upsert(T t3) {
        try {
            this.insertionAdapter.insert((EntityInsertionAdapter<T>) t3);
        } catch (SQLiteConstraintException e) {
            checkUniquenessException(e);
            this.updateAdapter.handle(t3);
        }
    }

    public final long upsertAndReturnId(T t3) {
        try {
            return this.insertionAdapter.insertAndReturnId(t3);
        } catch (SQLiteConstraintException e) {
            checkUniquenessException(e);
            this.updateAdapter.handle(t3);
            return -1L;
        }
    }

    public final long[] upsertAndReturnIdsArray(T[] tArr) {
        long j;
        AbstractC1547i.m3505e("entities", tArr);
        int length = tArr.length;
        long[] jArr = new long[length];
        for (int i = 0; i < length; i++) {
            try {
                j = this.insertionAdapter.insertAndReturnId(tArr[i]);
            } catch (SQLiteConstraintException e) {
                checkUniquenessException(e);
                this.updateAdapter.handle(tArr[i]);
                j = -1;
            }
            jArr[i] = j;
        }
        return jArr;
    }

    public final Long[] upsertAndReturnIdsArrayBox(T[] tArr) {
        long j;
        AbstractC1547i.m3505e("entities", tArr);
        int length = tArr.length;
        Long[] lArr = new Long[length];
        for (int i = 0; i < length; i++) {
            try {
                j = this.insertionAdapter.insertAndReturnId(tArr[i]);
            } catch (SQLiteConstraintException e) {
                checkUniquenessException(e);
                this.updateAdapter.handle(tArr[i]);
                j = -1;
            }
            lArr[i] = Long.valueOf(j);
        }
        return lArr;
    }

    public final List<Long> upsertAndReturnIdsList(T[] tArr) {
        AbstractC1547i.m3505e("entities", tArr);
        C0972c m2053p = AbstractC0979a.m2053p();
        for (T t3 : tArr) {
            try {
                m2053p.add(Long.valueOf(this.insertionAdapter.insertAndReturnId(t3)));
            } catch (SQLiteConstraintException e) {
                checkUniquenessException(e);
                this.updateAdapter.handle(t3);
                m2053p.add(-1L);
            }
        }
        return AbstractC0979a.m2046i(m2053p);
    }

    public final void upsert(T[] tArr) {
        AbstractC1547i.m3505e("entities", tArr);
        for (T t3 : tArr) {
            try {
                this.insertionAdapter.insert((EntityInsertionAdapter<T>) t3);
            } catch (SQLiteConstraintException e) {
                checkUniquenessException(e);
                this.updateAdapter.handle(t3);
            }
        }
    }

    public final long[] upsertAndReturnIdsArray(Collection<? extends T> collection) {
        long j;
        AbstractC1547i.m3505e("entities", collection);
        Iterator<? extends T> it = collection.iterator();
        int size = collection.size();
        long[] jArr = new long[size];
        for (int i = 0; i < size; i++) {
            T next = it.next();
            try {
                j = this.insertionAdapter.insertAndReturnId(next);
            } catch (SQLiteConstraintException e) {
                checkUniquenessException(e);
                this.updateAdapter.handle(next);
                j = -1;
            }
            jArr[i] = j;
        }
        return jArr;
    }

    public final Long[] upsertAndReturnIdsArrayBox(Collection<? extends T> collection) {
        long j;
        AbstractC1547i.m3505e("entities", collection);
        Iterator<? extends T> it = collection.iterator();
        int size = collection.size();
        Long[] lArr = new Long[size];
        for (int i = 0; i < size; i++) {
            T next = it.next();
            try {
                j = this.insertionAdapter.insertAndReturnId(next);
            } catch (SQLiteConstraintException e) {
                checkUniquenessException(e);
                this.updateAdapter.handle(next);
                j = -1;
            }
            lArr[i] = Long.valueOf(j);
        }
        return lArr;
    }

    public final void upsert(Iterable<? extends T> iterable) {
        AbstractC1547i.m3505e("entities", iterable);
        for (T t3 : iterable) {
            try {
                this.insertionAdapter.insert((EntityInsertionAdapter<T>) t3);
            } catch (SQLiteConstraintException e) {
                checkUniquenessException(e);
                this.updateAdapter.handle(t3);
            }
        }
    }

    public final List<Long> upsertAndReturnIdsList(Collection<? extends T> collection) {
        AbstractC1547i.m3505e("entities", collection);
        C0972c m2053p = AbstractC0979a.m2053p();
        for (T t3 : collection) {
            try {
                m2053p.add(Long.valueOf(this.insertionAdapter.insertAndReturnId(t3)));
            } catch (SQLiteConstraintException e) {
                checkUniquenessException(e);
                this.updateAdapter.handle(t3);
                m2053p.add(-1L);
            }
        }
        return AbstractC0979a.m2046i(m2053p);
    }
}
