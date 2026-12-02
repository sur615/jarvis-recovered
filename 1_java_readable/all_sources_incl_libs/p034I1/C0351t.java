package p034I1;

import androidx.room.CoroutinesRoom;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.DBUtil;
import com.jarvis.assistant.data.memory.MemoryDatabase_Impl;
import kotlin.jvm.internal.AbstractC1547i;
import p108d2.AbstractC1379c;
import p163s2.AbstractC2049j;

/* renamed from: I1.t */
/* loaded from: classes.dex */
public final class C0351t {

    /* renamed from: a */
    public final C0338g f1221a;

    public C0351t(C0338g c0338g) {
        AbstractC1547i.m3505e("memoryDao", c0338g);
        this.f1221a = c0338g;
    }

    /* renamed from: a */
    public final Object m718a(String str, AbstractC1379c abstractC1379c) {
        C0338g c0338g = this.f1221a;
        c0338g.getClass();
        return CoroutinesRoom.execute((MemoryDatabase_Impl) c0338g.f1171c, true, new CallableC0337f(c0338g, str, 2), abstractC1379c);
    }

    /* renamed from: b */
    public final Object m719b(AbstractC1379c abstractC1379c) {
        C0338g c0338g = this.f1221a;
        c0338g.getClass();
        RoomSQLiteQuery acquire = RoomSQLiteQuery.acquire("SELECT * FROM memories ORDER BY timestamp DESC", 0);
        return CoroutinesRoom.execute((MemoryDatabase_Impl) c0338g.f1171c, false, DBUtil.createCancellationSignal(), new CallableC0333b(c0338g, acquire, 1), abstractC1379c);
    }

    /* renamed from: c */
    public final Object m720c(String str, String str2, String str3, String str4, AbstractC1379c abstractC1379c) {
        if (AbstractC2049j.m4286Q0(str3)) {
            str3 = AbstractC2049j.m4303h1(AbstractC2049j.m4302g1(30, str)).toString();
        }
        C0341j c0341j = new C0341j(0L, str2, str3, AbstractC2049j.m4286Q0(str4) ? str : str4, str, System.currentTimeMillis());
        C0338g c0338g = this.f1221a;
        c0338g.getClass();
        return CoroutinesRoom.execute((MemoryDatabase_Impl) c0338g.f1171c, true, new CallableC0337f(c0338g, c0341j, 0), abstractC1379c);
    }
}
