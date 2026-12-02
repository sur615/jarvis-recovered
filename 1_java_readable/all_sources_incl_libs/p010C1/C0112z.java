package p010C1;

import p070S2.AbstractC0730a;

/* renamed from: C1.z */
/* loaded from: classes.dex */
public final class C0112z extends AbstractC0730a {

    /* renamed from: a */
    public final int f384a;

    /* renamed from: b */
    public final boolean f385b;

    /* renamed from: c */
    public final int f386c;

    public C0112z(int i, int i3, boolean z2) {
        this.f384a = i;
        this.f385b = z2;
        this.f386c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0112z)) {
            return false;
        }
        C0112z c0112z = (C0112z) obj;
        return this.f384a == c0112z.f384a && this.f385b == c0112z.f385b && this.f386c == c0112z.f386c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f386c) + ((Boolean.hashCode(this.f385b) + (Integer.hashCode(this.f384a) * 31)) * 31);
    }

    public final String toString() {
        return "Volume(level=" + this.f384a + ", isRelative=" + this.f385b + ", delta=" + this.f386c + ")";
    }

    public /* synthetic */ C0112z(int i) {
        this(i, 0, false);
    }
}
