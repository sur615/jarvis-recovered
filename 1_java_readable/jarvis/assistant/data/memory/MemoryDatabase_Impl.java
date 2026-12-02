package com.jarvis.assistant.data.memory;

import android.content.Context;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomOpenHelper;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.AbstractC1547i;
import p034I1.C0338g;
import p034I1.C0340i;
import p146o0.C1901e;
import p146o0.InterfaceC1898b;
import p146o0.InterfaceC1903g;

/* loaded from: classes.dex */
public final class MemoryDatabase_Impl extends MemoryDatabase {

    /* renamed from: c */
    public volatile C0338g f4721c;

    @Override // com.jarvis.assistant.data.memory.MemoryDatabase
    /* renamed from: a */
    public final C0338g mo3123a() {
        C0338g c0338g;
        if (this.f4721c != null) {
            return this.f4721c;
        }
        synchronized (this) {
            try {
                if (this.f4721c == null) {
                    this.f4721c = new C0338g(this);
                }
                c0338g = this.f4721c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c0338g;
    }

    @Override // androidx.room.RoomDatabase
    public final void clearAllTables() {
        super.assertNotMainThread();
        InterfaceC1898b writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            writableDatabase.execSQL("DELETE FROM `memories`");
            super.setTransactionSuccessful();
        } finally {
            super.endTransaction();
            writableDatabase.query("PRAGMA wal_checkpoint(FULL)").close();
            if (!writableDatabase.inTransaction()) {
                writableDatabase.execSQL("VACUUM");
            }
        }
    }

    @Override // androidx.room.RoomDatabase
    public final InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "memories");
    }

    @Override // androidx.room.RoomDatabase
    public final InterfaceC1903g createOpenHelper(DatabaseConfiguration databaseConfiguration) {
        RoomOpenHelper roomOpenHelper = new RoomOpenHelper(databaseConfiguration, new C0340i(this), "989fb6d60d7d019eeded91a03b01d34c", "36097b4c0062dc93366bccb67d69b822");
        Context context = databaseConfiguration.context;
        AbstractC1547i.m3505e("context", context);
        return databaseConfiguration.sqliteOpenHelperFactory.create(new C1901e(context, databaseConfiguration.name, roomOpenHelper));
    }

    @Override // androidx.room.RoomDatabase
    public final List getAutoMigrations(Map map) {
        return new ArrayList();
    }

    @Override // androidx.room.RoomDatabase
    public final Set getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    @Override // androidx.room.RoomDatabase
    public final Map getRequiredTypeConverters() {
        HashMap hashMap = new HashMap();
        hashMap.put(C0338g.class, Collections.emptyList());
        return hashMap;
    }
}
