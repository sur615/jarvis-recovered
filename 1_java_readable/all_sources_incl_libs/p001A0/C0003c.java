package p001A0;

import android.animation.TimeInterpolator;

/* renamed from: A0.c */
/* loaded from: classes.dex */
public final class C0003c {

    /* renamed from: a */
    public long f8a;

    /* renamed from: b */
    public long f9b;

    /* renamed from: c */
    public TimeInterpolator f10c;

    /* renamed from: d */
    public int f11d;

    /* renamed from: e */
    public int f12e;

    /* renamed from: a */
    public final TimeInterpolator m5a() {
        TimeInterpolator timeInterpolator = this.f10c;
        return timeInterpolator != null ? timeInterpolator : AbstractC0001a.f3b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0003c)) {
            return false;
        }
        C0003c c0003c = (C0003c) obj;
        if (this.f8a == c0003c.f8a && this.f9b == c0003c.f9b && this.f11d == c0003c.f11d && this.f12e == c0003c.f12e) {
            return m5a().getClass().equals(c0003c.m5a().getClass());
        }
        return false;
    }

    public final int hashCode() {
        long j = this.f8a;
        long j3 = this.f9b;
        return ((((m5a().getClass().hashCode() + (((((int) (j ^ (j >>> 32))) * 31) + ((int) ((j3 >>> 32) ^ j3))) * 31)) * 31) + this.f11d) * 31) + this.f12e;
    }

    public final String toString() {
        return "\n" + C0003c.class.getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " delay: " + this.f8a + " duration: " + this.f9b + " interpolator: " + m5a().getClass() + " repeatCount: " + this.f11d + " repeatMode: " + this.f12e + "}\n";
    }
}
