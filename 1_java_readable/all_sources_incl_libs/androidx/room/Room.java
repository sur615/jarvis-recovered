package androidx.room;

import android.content.Context;
import androidx.room.RoomDatabase;
import kotlin.jvm.internal.AbstractC1547i;
import p010C1.AbstractC0087a;
import p163s2.AbstractC2049j;
import p163s2.AbstractC2057r;

/* loaded from: classes.dex */
public final class Room {
    private static final String CURSOR_CONV_SUFFIX = "_CursorConverter";
    public static final Room INSTANCE = new Room();
    public static final String LOG_TAG = "ROOM";
    public static final String MASTER_TABLE_NAME = "room_master_table";

    private Room() {
    }

    public static final <T extends RoomDatabase> RoomDatabase.Builder<T> databaseBuilder(Context context, Class<T> cls, String str) {
        AbstractC1547i.m3505e("context", context);
        AbstractC1547i.m3505e("klass", cls);
        if (str == null || AbstractC2049j.m4286Q0(str)) {
            throw new IllegalArgumentException("Cannot build a database with null or empty name. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder");
        }
        return new RoomDatabase.Builder<>(context, cls, str);
    }

    public static final <T, C> T getGeneratedImplementation(Class<C> cls, String str) {
        String str2;
        AbstractC1547i.m3505e("klass", cls);
        AbstractC1547i.m3505e("suffix", str);
        Package r02 = cls.getPackage();
        AbstractC1547i.m3502b(r02);
        String name = r02.getName();
        String canonicalName = cls.getCanonicalName();
        AbstractC1547i.m3502b(canonicalName);
        AbstractC1547i.m3504d("fullPackage", name);
        if (name.length() != 0) {
            canonicalName = canonicalName.substring(name.length() + 1);
            AbstractC1547i.m3504d("this as java.lang.String).substring(startIndex)", canonicalName);
        }
        String concat = AbstractC2057r.m4310B0(canonicalName, '.', '_').concat(str);
        try {
            if (name.length() == 0) {
                str2 = concat;
            } else {
                str2 = name + '.' + concat;
            }
            Class<?> cls2 = Class.forName(str2, true, cls.getClassLoader());
            AbstractC1547i.m3503c("null cannot be cast to non-null type java.lang.Class<T of androidx.room.Room.getGeneratedImplementation>", cls2);
            return (T) cls2.getDeclaredConstructor(null).newInstance(null);
        } catch (ClassNotFoundException unused) {
            throw new RuntimeException("Cannot find implementation for " + cls.getCanonicalName() + ". " + concat + " does not exist");
        } catch (IllegalAccessException unused2) {
            throw new RuntimeException(AbstractC0087a.m240m(cls, new StringBuilder("Cannot access the constructor ")));
        } catch (InstantiationException unused3) {
            throw new RuntimeException(AbstractC0087a.m240m(cls, new StringBuilder("Failed to create an instance of ")));
        }
    }

    public static final <T extends RoomDatabase> RoomDatabase.Builder<T> inMemoryDatabaseBuilder(Context context, Class<T> cls) {
        AbstractC1547i.m3505e("context", context);
        AbstractC1547i.m3505e("klass", cls);
        return new RoomDatabase.Builder<>(context, cls, null);
    }
}
