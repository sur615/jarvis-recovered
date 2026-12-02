package p010C1;

import p070S2.AbstractC0730a;

/* renamed from: C1.d */
/* loaded from: classes.dex */
public final class C0090d extends AbstractC0730a {

    /* renamed from: a */
    public final int f360a;

    /* renamed from: b */
    public final boolean f361b;

    /* renamed from: c */
    public final int f362c;

    public C0090d(int i, int i3, boolean z2) {
        this.f360a = i;
        this.f361b = z2;
        this.f362c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0090d)) {
            return false;
        }
        C0090d c0090d = (C0090d) obj;
        return this.f360a == c0090d.f360a && this.f361b == c0090d.f361b && this.f362c == c0090d.f362c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f362c) + ((Boolean.hashCode(this.f361b) + (Integer.hashCode(this.f360a) * 31)) * 31);
    }

    public final String toString() {
        return "Brightness(level=" + this.f360a + ", isRelative=" + this.f361b + ", delta=" + this.f362c + ")";
    }

    public /* synthetic */ C0090d(int i) {
        this(i, 0, false);
    }
}
