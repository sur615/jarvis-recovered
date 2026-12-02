package p002A1;

import kotlin.jvm.internal.AbstractC1547i;

/* renamed from: A1.d */
/* loaded from: classes.dex */
public final class C0007d {

    /* renamed from: a */
    public final String f18a;

    /* renamed from: b */
    public final long f19b;

    /* renamed from: c */
    public final String f20c;

    public C0007d(long j, String str, String str2) {
        this.f18a = str;
        this.f19b = j;
        this.f20c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0007d)) {
            return false;
        }
        C0007d c0007d = (C0007d) obj;
        return AbstractC1547i.m3501a(this.f18a, c0007d.f18a) && this.f19b == c0007d.f19b && AbstractC1547i.m3501a(this.f20c, c0007d.f20c);
    }

    public final int hashCode() {
        return this.f20c.hashCode() + ((Long.hashCode(this.f19b) + (this.f18a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "ExtractedOtp(code=" + this.f18a + ", timestamp=" + this.f19b + ", senderPkg=" + this.f20c + ")";
    }
}
