package p006B1;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AbstractC1547i;
import p088Y1.AbstractC0930j;

/* renamed from: B1.t */
/* loaded from: classes.dex */
public final class C0063t {

    /* renamed from: f */
    public static final List f276f = AbstractC0930j.m1931g0("all", "every", "each", "everyone", "sab", "sabhi", "saare", "saari", "sare", "sari", "until none remain", "all liked", "all posts", "all reels", "unlike all", "liked reels", "liked posts", "my liked reels", "my liked posts", "meri liked reels", "meri liked posts");

    /* renamed from: a */
    public final String f277a;

    /* renamed from: b */
    public final boolean f278b;

    /* renamed from: c */
    public final List f279c;

    /* renamed from: d */
    public final int f280d;

    /* renamed from: e */
    public final boolean f281e;

    public C0063t(String str, boolean z2, ArrayList arrayList, int i) {
        AbstractC1547i.m3505e("rawGoal", str);
        this.f277a = str;
        this.f278b = z2;
        this.f279c = arrayList;
        this.f280d = i;
        this.f281e = true;
    }

    /* renamed from: a */
    public final List m199a() {
        return this.f279c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0063t)) {
            return false;
        }
        C0063t c0063t = (C0063t) obj;
        return AbstractC1547i.m3501a(this.f277a, c0063t.f277a) && this.f278b == c0063t.f278b && AbstractC1547i.m3501a(this.f279c, c0063t.f279c) && this.f280d == c0063t.f280d && this.f281e == c0063t.f281e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f281e) + ((Integer.hashCode(this.f280d) + ((this.f279c.hashCode() + ((Boolean.hashCode(this.f278b) + (this.f277a.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "TaskGoal(rawGoal=" + this.f277a + ", isBulkAction=" + this.f278b + ", bulkKeywords=" + this.f279c + ", maxSteps=" + this.f280d + ", requiresVerification=" + this.f281e + ")";
    }
}
