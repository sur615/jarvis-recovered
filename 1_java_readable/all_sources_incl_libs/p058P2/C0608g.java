package p058P2;

import kotlin.jvm.internal.AbstractC1547i;

/* renamed from: P2.g */
/* loaded from: classes.dex */
public final class C0608g {

    /* renamed from: a */
    public final boolean f2100a;

    /* renamed from: b */
    public final Integer f2101b;

    /* renamed from: c */
    public final boolean f2102c;

    /* renamed from: d */
    public final Integer f2103d;

    /* renamed from: e */
    public final boolean f2104e;

    /* renamed from: f */
    public final boolean f2105f;

    public C0608g(boolean z2, Integer num, boolean z3, Integer num2, boolean z4, boolean z5) {
        this.f2100a = z2;
        this.f2101b = num;
        this.f2102c = z3;
        this.f2103d = num2;
        this.f2104e = z4;
        this.f2105f = z5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0608g)) {
            return false;
        }
        C0608g c0608g = (C0608g) obj;
        return this.f2100a == c0608g.f2100a && AbstractC1547i.m3501a(this.f2101b, c0608g.f2101b) && this.f2102c == c0608g.f2102c && AbstractC1547i.m3501a(this.f2103d, c0608g.f2103d) && this.f2104e == c0608g.f2104e && this.f2105f == c0608g.f2105f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        boolean z2 = this.f2100a;
        int i = z2;
        if (z2 != 0) {
            i = 1;
        }
        int i3 = i * 31;
        Integer num = this.f2101b;
        int hashCode = (i3 + (num == null ? 0 : num.hashCode())) * 31;
        boolean z3 = this.f2102c;
        int i4 = z3;
        if (z3 != 0) {
            i4 = 1;
        }
        int i5 = (hashCode + i4) * 31;
        Integer num2 = this.f2103d;
        int hashCode2 = (i5 + (num2 != null ? num2.hashCode() : 0)) * 31;
        boolean z4 = this.f2104e;
        int i6 = z4;
        if (z4 != 0) {
            i6 = 1;
        }
        int i7 = (hashCode2 + i6) * 31;
        boolean z5 = this.f2105f;
        return i7 + (z5 ? 1 : z5 ? 1 : 0);
    }

    public final String toString() {
        return "WebSocketExtensions(perMessageDeflate=" + this.f2100a + ", clientMaxWindowBits=" + this.f2101b + ", clientNoContextTakeover=" + this.f2102c + ", serverMaxWindowBits=" + this.f2103d + ", serverNoContextTakeover=" + this.f2104e + ", unknownValues=" + this.f2105f + ')';
    }
}
