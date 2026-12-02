package p006B1;

import kotlin.jvm.internal.AbstractC1547i;
import p010C1.AbstractC0087a;

/* renamed from: B1.w */
/* loaded from: classes.dex */
public final class C0066w {

    /* renamed from: a */
    public final boolean f304a;

    /* renamed from: b */
    public final String f305b;

    /* renamed from: c */
    public final boolean f306c;

    /* renamed from: d */
    public final String f307d;

    /* renamed from: e */
    public final boolean f308e;

    public C0066w(boolean z2, String str, boolean z3, boolean z4, int i) {
        z3 = (i & 4) != 0 ? false : z3;
        z4 = (i & 16) != 0 ? false : z4;
        this.f304a = z2;
        this.f305b = str;
        this.f306c = z3;
        this.f307d = null;
        this.f308e = z4;
    }

    /* renamed from: a */
    public final boolean m201a() {
        return this.f304a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0066w)) {
            return false;
        }
        C0066w c0066w = (C0066w) obj;
        return this.f304a == c0066w.f304a && this.f305b.equals(c0066w.f305b) && this.f306c == c0066w.f306c && AbstractC1547i.m3501a(this.f307d, c0066w.f307d) && this.f308e == c0066w.f308e;
    }

    public final int hashCode() {
        int hashCode = (Boolean.hashCode(this.f306c) + AbstractC0087a.m234g(this.f305b, Boolean.hashCode(this.f304a) * 31, 31)) * 31;
        String str = this.f307d;
        return Boolean.hashCode(this.f308e) + ((hashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        return "VerificationResult(isVerified=" + this.f304a + ", reason=" + this.f305b + ", stateChanged=" + this.f306c + ", actualValue=" + this.f307d + ", isRetryable=" + this.f308e + ")";
    }
}
