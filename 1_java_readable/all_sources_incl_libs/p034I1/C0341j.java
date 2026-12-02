package p034I1;

import java.util.List;
import kotlin.jvm.internal.AbstractC1547i;
import p010C1.AbstractC0087a;
import p088Y1.AbstractC0930j;

/* renamed from: I1.j */
/* loaded from: classes.dex */
public final class C0341j {

    /* renamed from: g */
    public static final List f1177g = AbstractC0930j.m1931g0("Personal", "Preferences", "Contacts", "Routines", "Notes");

    /* renamed from: a */
    public final long f1178a;

    /* renamed from: b */
    public final String f1179b;

    /* renamed from: c */
    public final String f1180c;

    /* renamed from: d */
    public final String f1181d;

    /* renamed from: e */
    public final String f1182e;

    /* renamed from: f */
    public final long f1183f;

    public C0341j(long j, String str, String str2, String str3, String str4, long j3) {
        AbstractC1547i.m3505e("category", str);
        AbstractC1547i.m3505e("key", str2);
        AbstractC1547i.m3505e("value", str3);
        AbstractC1547i.m3505e("rawText", str4);
        this.f1178a = j;
        this.f1179b = str;
        this.f1180c = str2;
        this.f1181d = str3;
        this.f1182e = str4;
        this.f1183f = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0341j)) {
            return false;
        }
        C0341j c0341j = (C0341j) obj;
        return this.f1178a == c0341j.f1178a && AbstractC1547i.m3501a(this.f1179b, c0341j.f1179b) && AbstractC1547i.m3501a(this.f1180c, c0341j.f1180c) && AbstractC1547i.m3501a(this.f1181d, c0341j.f1181d) && AbstractC1547i.m3501a(this.f1182e, c0341j.f1182e) && this.f1183f == c0341j.f1183f;
    }

    public final int hashCode() {
        return Long.hashCode(this.f1183f) + AbstractC0087a.m234g(this.f1182e, AbstractC0087a.m234g(this.f1181d, AbstractC0087a.m234g(this.f1180c, AbstractC0087a.m234g(this.f1179b, Long.hashCode(this.f1178a) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        return "MemoryEntity(id=" + this.f1178a + ", category=" + this.f1179b + ", key=" + this.f1180c + ", value=" + this.f1181d + ", rawText=" + this.f1182e + ", timestamp=" + this.f1183f + ")";
    }
}
