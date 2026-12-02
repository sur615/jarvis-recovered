package p075U0;

import android.graphics.RectF;
import java.util.Arrays;

/* renamed from: U0.a */
/* loaded from: classes.dex */
public final class C0748a implements InterfaceC0750c {

    /* renamed from: a */
    public final float f2459a;

    public C0748a(float f3) {
        this.f2459a = f3;
    }

    @Override // p075U0.InterfaceC0750c
    /* renamed from: a */
    public final float mo1604a(RectF rectF) {
        return this.f2459a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0748a) && this.f2459a == ((C0748a) obj).f2459a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f2459a)});
    }
}
