package p075U0;

import android.graphics.RectF;
import java.util.Arrays;

/* renamed from: U0.b */
/* loaded from: classes.dex */
public final class C0749b implements InterfaceC0750c {

    /* renamed from: a */
    public final InterfaceC0750c f2460a;

    /* renamed from: b */
    public final float f2461b;

    public C0749b(float f3, InterfaceC0750c interfaceC0750c) {
        while (interfaceC0750c instanceof C0749b) {
            interfaceC0750c = ((C0749b) interfaceC0750c).f2460a;
            f3 += ((C0749b) interfaceC0750c).f2461b;
        }
        this.f2460a = interfaceC0750c;
        this.f2461b = f3;
    }

    @Override // p075U0.InterfaceC0750c
    /* renamed from: a */
    public final float mo1604a(RectF rectF) {
        return Math.max(0.0f, this.f2460a.mo1604a(rectF) + this.f2461b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0749b)) {
            return false;
        }
        C0749b c0749b = (C0749b) obj;
        return this.f2460a.equals(c0749b.f2460a) && this.f2461b == c0749b.f2461b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f2460a, Float.valueOf(this.f2461b)});
    }
}
