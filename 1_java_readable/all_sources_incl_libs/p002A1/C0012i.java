package p002A1;

import kotlin.jvm.internal.AbstractC1547i;
import p010C1.AbstractC0087a;

/* renamed from: A1.i */
/* loaded from: classes.dex */
public final class C0012i {

    /* renamed from: a */
    public final long f31a;

    /* renamed from: b */
    public final String f32b;

    /* renamed from: c */
    public final int f33c;

    /* renamed from: d */
    public final long f34d;

    public C0012i(long j, String str, int i, long j3) {
        this.f31a = j;
        this.f32b = str;
        this.f33c = i;
        this.f34d = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0012i)) {
            return false;
        }
        C0012i c0012i = (C0012i) obj;
        return this.f31a == c0012i.f31a && AbstractC1547i.m3501a(this.f32b, c0012i.f32b) && this.f33c == c0012i.f33c && this.f34d == c0012i.f34d;
    }

    public final int hashCode() {
        return Long.hashCode(this.f34d) + ((Integer.hashCode(this.f33c) + AbstractC0087a.m234g(this.f32b, Long.hashCode(this.f31a) * 31, 31)) * 31);
    }

    public final String toString() {
        return "UiChange(revision=" + this.f31a + ", packageName=" + this.f32b + ", eventType=" + this.f33c + ", timestamp=" + this.f34d + ")";
    }
}
