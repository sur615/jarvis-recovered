package com.jarvis.assistant.data.memory;

import androidx.room.Database;
import androidx.room.RoomDatabase;
import p034I1.C0338g;
import p034I1.C0339h;
import p034I1.C0341j;

@Database(entities = {C0341j.class}, exportSchema = false, version = 1)
/* loaded from: classes.dex */
public abstract class MemoryDatabase extends RoomDatabase {

    /* renamed from: a */
    public static final C0339h f4719a = new C0339h();

    /* renamed from: b */
    public static volatile MemoryDatabase f4720b;

    /* renamed from: a */
    public abstract C0338g mo3123a();
}
