package androidx.room.util;

import android.database.AbstractWindowedCursor;
import android.database.Cursor;
import android.database.sqlite.SQLiteConstraintException;
import android.os.CancellationSignal;
import androidx.room.RoomDatabase;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.LinkedHashMap;
import java.util.ListIterator;
import java.util.Map;
import kotlin.jvm.internal.AbstractC1547i;
import p070S2.AbstractC0730a;
import p091Z1.C0970a;
import p091Z1.C0972c;
import p092a.AbstractC0979a;
import p146o0.InterfaceC1898b;
import p146o0.InterfaceC1905i;
import p163s2.AbstractC2057r;

/* loaded from: classes.dex */
public final class DBUtil {
    public static final CancellationSignal createCancellationSignal() {
        return new CancellationSignal();
    }

    public static final void dropFtsSyncTriggers(InterfaceC1898b interfaceC1898b) {
        AbstractC1547i.m3505e("db", interfaceC1898b);
        C0972c m2053p = AbstractC0979a.m2053p();
        Cursor query = interfaceC1898b.query("SELECT name FROM sqlite_master WHERE type = 'trigger'");
        while (query.moveToNext()) {
            try {
                m2053p.add(query.getString(0));
            } finally {
            }
        }
        AbstractC0730a.m1584l(query, null);
        ListIterator listIterator = AbstractC0979a.m2046i(m2053p).listIterator(0);
        while (true) {
            C0970a c0970a = (C0970a) listIterator;
            if (!c0970a.hasNext()) {
                return;
            }
            String str = (String) c0970a.next();
            AbstractC1547i.m3504d("triggerName", str);
            if (AbstractC2057r.m4312D0(str, "room_fts_content_sync_", false)) {
                interfaceC1898b.execSQL("DROP TRIGGER IF EXISTS ".concat(str));
            }
        }
    }

    public static final void foreignKeyCheck(InterfaceC1898b interfaceC1898b, String str) {
        AbstractC1547i.m3505e("db", interfaceC1898b);
        AbstractC1547i.m3505e("tableName", str);
        Cursor query = interfaceC1898b.query("PRAGMA foreign_key_check(`" + str + "`)");
        try {
            if (query.getCount() > 0) {
                throw new SQLiteConstraintException(processForeignKeyCheckFailure(query));
            }
            AbstractC0730a.m1584l(query, null);
        } finally {
        }
    }

    private static final String processForeignKeyCheckFailure(Cursor cursor) {
        StringBuilder sb = new StringBuilder();
        int count = cursor.getCount();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        while (cursor.moveToNext()) {
            if (cursor.isFirst()) {
                sb.append("Foreign key violation(s) detected in '");
                sb.append(cursor.getString(0));
                sb.append("'.\n");
            }
            String string = cursor.getString(3);
            if (!linkedHashMap.containsKey(string)) {
                AbstractC1547i.m3504d("constraintIndex", string);
                String string2 = cursor.getString(2);
                AbstractC1547i.m3504d("cursor.getString(2)", string2);
                linkedHashMap.put(string, string2);
            }
        }
        sb.append("Number of different violations discovered: ");
        sb.append(linkedHashMap.keySet().size());
        sb.append("\nNumber of rows in violation: ");
        sb.append(count);
        sb.append("\nViolation(s) detected in the following constraint(s):\n");
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            sb.append("\tParent Table = ");
            sb.append(str2);
            sb.append(", Foreign Key Constraint Index = ");
            sb.append(str);
            sb.append("\n");
        }
        String sb2 = sb.toString();
        AbstractC1547i.m3504d("StringBuilder().apply(builderAction).toString()", sb2);
        return sb2;
    }

    public static final Cursor query(RoomDatabase roomDatabase, InterfaceC1905i interfaceC1905i, boolean z2) {
        AbstractC1547i.m3505e("db", roomDatabase);
        AbstractC1547i.m3505e("sqLiteQuery", interfaceC1905i);
        return query(roomDatabase, interfaceC1905i, z2, null);
    }

    public static final int readVersion(File file) {
        AbstractC1547i.m3505e("databaseFile", file);
        FileChannel channel = new FileInputStream(file).getChannel();
        try {
            ByteBuffer allocate = ByteBuffer.allocate(4);
            channel.tryLock(60L, 4L, true);
            channel.position(60L);
            if (channel.read(allocate) != 4) {
                throw new IOException("Bad database header, unable to read 4 bytes at offset 60");
            }
            allocate.rewind();
            int i = allocate.getInt();
            AbstractC0730a.m1584l(channel, null);
            return i;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC0730a.m1584l(channel, th);
                throw th2;
            }
        }
    }

    public static final Cursor query(RoomDatabase roomDatabase, InterfaceC1905i interfaceC1905i, boolean z2, CancellationSignal cancellationSignal) {
        AbstractC1547i.m3505e("db", roomDatabase);
        AbstractC1547i.m3505e("sqLiteQuery", interfaceC1905i);
        Cursor query = roomDatabase.query(interfaceC1905i, cancellationSignal);
        if (!z2 || !(query instanceof AbstractWindowedCursor)) {
            return query;
        }
        AbstractWindowedCursor abstractWindowedCursor = (AbstractWindowedCursor) query;
        int count = abstractWindowedCursor.getCount();
        return (abstractWindowedCursor.hasWindow() ? abstractWindowedCursor.getWindow().getNumRows() : count) < count ? CursorUtil.copyAndClose(query) : query;
    }
}
