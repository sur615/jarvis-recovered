package p075U0;

import android.graphics.RectF;
import java.util.Arrays;

/* renamed from: U0.h */
/* loaded from: classes.dex */
public final class C0755h implements InterfaceC0750c {

    /* renamed from: a */
    public final float f2502a;

    public C0755h(float f3) {
        this.f2502a = f3;
    }

    @Override // p075U0.InterfaceC0750c
    /* renamed from: a */
    public final float mo1604a(RectF rectF) {
        return Math.min(rectF.width(), rectF.height()) * this.f2502a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0755h) && this.f2502a == ((C0755h) obj).f2502a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f2502a)});
    }
}
