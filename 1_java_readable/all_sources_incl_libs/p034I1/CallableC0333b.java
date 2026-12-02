package p034I1;

import android.database.Cursor;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import com.jarvis.assistant.data.memory.MemoryDatabase_Impl;
import java.util.ArrayList;
import java.util.concurrent.Callable;

/* renamed from: I1.b */
/* loaded from: classes.dex */
public final class CallableC0333b implements Callable {

    /* renamed from: a */
    public final /* synthetic */ int f1162a;

    /* renamed from: b */
    public final /* synthetic */ RoomSQLiteQuery f1163b;

    /* renamed from: c */
    public final /* synthetic */ C0338g f1164c;

    public /* synthetic */ CallableC0333b(C0338g c0338g, RoomSQLiteQuery roomSQLiteQuery, int i) {
        this.f1162a = i;
        this.f1164c = c0338g;
        this.f1163b = roomSQLiteQuery;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Cursor query;
        switch (this.f1162a) {
            case 0:
                Cursor query2 = DBUtil.query((MemoryDatabase_Impl) this.f1164c.f1171c, this.f1163b, false, null);
                try {
                    int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(query2, "id");
                    int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(query2, "category");
                    int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(query2, "key");
                    int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(query2, "value");
                    int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(query2, "rawText");
                    int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(query2, "timestamp");
                    ArrayList arrayList = new ArrayList(query2.getCount());
                    while (query2.moveToNext()) {
                        arrayList.add(new C0341j(query2.getLong(columnIndexOrThrow), query2.isNull(columnIndexOrThrow2) ? null : query2.getString(columnIndexOrThrow2), query2.isNull(columnIndexOrThrow3) ? null : query2.getString(columnIndexOrThrow3), query2.isNull(columnIndexOrThrow4) ? null : query2.getString(columnIndexOrThrow4), query2.isNull(columnIndexOrThrow5) ? null : query2.getString(columnIndexOrThrow5), query2.getLong(columnIndexOrThrow6)));
                    }
                    return arrayList;
                } finally {
                    query2.close();
                }
            case 1:
                query = DBUtil.query((MemoryDatabase_Impl) this.f1164c.f1171c, this.f1163b, false, null);
                try {
                    int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(query, "id");
                    int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(query, "category");
                    int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(query, "key");
                    int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(query, "value");
                    int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(query, "rawText");
                    int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(query, "timestamp");
                    ArrayList arrayList2 = new ArrayList(query.getCount());
                    while (query.moveToNext()) {
                        arrayList2.add(new C0341j(query.getLong(columnIndexOrThrow7), query.isNull(columnIndexOrThrow8) ? null : query.getString(columnIndexOrThrow8), query.isNull(columnIndexOrThrow9) ? null : query.getString(columnIndexOrThrow9), query.isNull(columnIndexOrThrow10) ? null : query.getString(columnIndexOrThrow10), query.isNull(columnIndexOrThrow11) ? null : query.getString(columnIndexOrThrow11), query.getLong(columnIndexOrThrow12)));
                    }
                    return arrayList2;
                } finally {
                }
            default:
                query = DBUtil.query((MemoryDatabase_Impl) this.f1164c.f1171c, this.f1163b, false, null);
                try {
                    int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(query, "id");
                    int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(query, "category");
                    int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(query, "key");
                    int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(query, "value");
                    int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(query, "rawText");
                    int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(query, "timestamp");
                    ArrayList arrayList3 = new ArrayList(query.getCount());
                    while (query.moveToNext()) {
                        arrayList3.add(new C0341j(query.getLong(columnIndexOrThrow13), query.isNull(columnIndexOrThrow14) ? null : query.getString(columnIndexOrThrow14), query.isNull(columnIndexOrThrow15) ? null : query.getString(columnIndexOrThrow15), query.isNull(columnIndexOrThrow16) ? null : query.getString(columnIndexOrThrow16), query.isNull(columnIndexOrThrow17) ? null : query.getString(columnIndexOrThrow17), query.getLong(columnIndexOrThrow18)));
                    }
                    return arrayList3;
                } finally {
                }
        }
    }

    public void finalize() {
        switch (this.f1162a) {
            case 0:
                this.f1163b.release();
                break;
            default:
                super.finalize();
                break;
        }
    }
}
