package p006B1;

import com.sun.jna.Function;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.AbstractC1547i;
import p010C1.AbstractC0087a;

/* renamed from: B1.u */
/* loaded from: classes.dex */
public final class C0064u {

    /* renamed from: a */
    public final String f282a;

    /* renamed from: b */
    public final String f283b;

    /* renamed from: c */
    public final String f284c;

    /* renamed from: d */
    public final EnumC0065v f285d;

    /* renamed from: e */
    public final List f286e;

    /* renamed from: f */
    public final String f287f;

    /* renamed from: g */
    public final String f288g;

    /* renamed from: h */
    public final int f289h;

    /* renamed from: i */
    public final Long f290i;

    /* renamed from: j */
    public final Long f291j;

    /* renamed from: k */
    public final String f292k;

    public C0064u(String str, String str2, String str3, EnumC0065v enumC0065v, List list, String str4, String str5, int i, Long l3, Long l4, String str6) {
        AbstractC1547i.m3505e("stepId", str);
        AbstractC1547i.m3505e("description", str3);
        AbstractC1547i.m3505e("status", enumC0065v);
        AbstractC1547i.m3505e("dependencies", list);
        AbstractC1547i.m3505e("expectedResult", str4);
        this.f282a = str;
        this.f283b = str2;
        this.f284c = str3;
        this.f285d = enumC0065v;
        this.f286e = list;
        this.f287f = str4;
        this.f288g = str5;
        this.f289h = i;
        this.f290i = l3;
        this.f291j = l4;
        this.f292k = str6;
    }

    /* renamed from: a */
    public static C0064u m200a(C0064u c0064u, EnumC0065v enumC0065v, String str, int i, Long l3, Long l4, String str2, int i3) {
        String str3 = (i3 & 64) != 0 ? c0064u.f288g : str;
        int i4 = (i3 & 128) != 0 ? c0064u.f289h : i;
        Long l5 = (i3 & Function.MAX_NARGS) != 0 ? c0064u.f290i : l3;
        Long l6 = (i3 & 512) != 0 ? c0064u.f291j : l4;
        String str4 = (i3 & 1024) != 0 ? c0064u.f292k : str2;
        String str5 = c0064u.f282a;
        AbstractC1547i.m3505e("stepId", str5);
        String str6 = c0064u.f283b;
        AbstractC1547i.m3505e("title", str6);
        String str7 = c0064u.f284c;
        AbstractC1547i.m3505e("description", str7);
        AbstractC1547i.m3505e("status", enumC0065v);
        List list = c0064u.f286e;
        AbstractC1547i.m3505e("dependencies", list);
        String str8 = c0064u.f287f;
        AbstractC1547i.m3505e("expectedResult", str8);
        return new C0064u(str5, str6, str7, enumC0065v, list, str8, str3, i4, l5, l6, str4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0064u)) {
            return false;
        }
        C0064u c0064u = (C0064u) obj;
        return AbstractC1547i.m3501a(this.f282a, c0064u.f282a) && AbstractC1547i.m3501a(this.f283b, c0064u.f283b) && AbstractC1547i.m3501a(this.f284c, c0064u.f284c) && this.f285d == c0064u.f285d && AbstractC1547i.m3501a(this.f286e, c0064u.f286e) && AbstractC1547i.m3501a(this.f287f, c0064u.f287f) && AbstractC1547i.m3501a(this.f288g, c0064u.f288g) && this.f289h == c0064u.f289h && AbstractC1547i.m3501a(this.f290i, c0064u.f290i) && AbstractC1547i.m3501a(this.f291j, c0064u.f291j) && AbstractC1547i.m3501a(this.f292k, c0064u.f292k);
    }

    public final int hashCode() {
        int m234g = AbstractC0087a.m234g(this.f287f, (this.f286e.hashCode() + ((this.f285d.hashCode() + AbstractC0087a.m234g(this.f284c, AbstractC0087a.m234g(this.f283b, this.f282a.hashCode() * 31, 31), 31)) * 31)) * 31, 31);
        String str = this.f288g;
        int hashCode = (Integer.hashCode(this.f289h) + ((m234g + (str == null ? 0 : str.hashCode())) * 31)) * 31;
        Long l3 = this.f290i;
        int hashCode2 = (hashCode + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.f291j;
        int hashCode3 = (hashCode2 + (l4 == null ? 0 : l4.hashCode())) * 31;
        String str2 = this.f292k;
        return hashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TaskPlanStep(stepId=");
        sb.append(this.f282a);
        sb.append(", title=");
        sb.append(this.f283b);
        sb.append(", description=");
        sb.append(this.f284c);
        sb.append(", status=");
        sb.append(this.f285d);
        sb.append(", dependencies=");
        sb.append(this.f286e);
        sb.append(", expectedResult=");
        sb.append(this.f287f);
        sb.append(", actualResult=");
        sb.append(this.f288g);
        sb.append(", retryCount=");
        sb.append(this.f289h);
        sb.append(", startedAt=");
        sb.append(this.f290i);
        sb.append(", completedAt=");
        sb.append(this.f291j);
        sb.append(", failureReason=");
        return AbstractC0087a.m243p(sb, this.f292k, ")");
    }

    public /* synthetic */ C0064u(String str, String str2, EnumC0065v enumC0065v, List list, String str3, String str4, Long l3, Long l4, int i) {
        this(UUID.randomUUID().toString(), str, str2, (i & 8) != 0 ? EnumC0065v.f293b : enumC0065v, list, str3, (i & 64) != 0 ? null : str4, 0, (i & Function.MAX_NARGS) != 0 ? null : l3, (i & 512) != 0 ? null : l4, null);
    }
}
