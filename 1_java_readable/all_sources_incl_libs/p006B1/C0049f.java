package p006B1;

import kotlin.jvm.internal.AbstractC1547i;
import p010C1.AbstractC0087a;

/* renamed from: B1.f */
/* loaded from: classes.dex */
public final class C0049f {

    /* renamed from: a */
    public final int f181a;

    /* renamed from: b */
    public final boolean f182b;

    /* renamed from: c */
    public final boolean f183c;

    /* renamed from: d */
    public final String f184d;

    public /* synthetic */ C0049f(int i, boolean z2) {
        this(i, false, z2, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0049f)) {
            return false;
        }
        C0049f c0049f = (C0049f) obj;
        return this.f181a == c0049f.f181a && this.f182b == c0049f.f182b && this.f183c == c0049f.f183c && AbstractC1547i.m3501a(this.f184d, c0049f.f184d);
    }

    public final int hashCode() {
        int hashCode = (Boolean.hashCode(this.f183c) + ((Boolean.hashCode(this.f182b) + (Integer.hashCode(this.f181a) * 31)) * 31)) * 31;
        String str = this.f184d;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LoopOutcome(iterations=");
        sb.append(this.f181a);
        sb.append(", reachedLimit=");
        sb.append(this.f182b);
        sb.append(", cancelled=");
        sb.append(this.f183c);
        sb.append(", error=");
        return AbstractC0087a.m243p(sb, this.f184d, ")");
    }

    public C0049f(int i, boolean z2, boolean z3, String str) {
        this.f181a = i;
        this.f182b = z2;
        this.f183c = z3;
        this.f184d = str;
    }
}
