package p002A1;

import android.graphics.Bitmap;
import p085X1.C0914j;
import p133k2.InterfaceC1528l;
import p167t2.C2138g;
import p167t2.InterfaceC2147k0;

/* renamed from: A1.f */
/* loaded from: classes.dex */
public final class C0009f implements InterfaceC1528l {

    /* renamed from: b */
    public final /* synthetic */ C2138g f24b;

    public C0009f(C2138g c2138g) {
        this.f24b = c2138g;
    }

    @Override // p133k2.InterfaceC1528l
    public final Object invoke(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        C2138g c2138g = this.f24b;
        c2138g.getClass();
        if (C2138g.f7049h.get(c2138g) instanceof InterfaceC2147k0) {
            c2138g.mo205j(bitmap, null);
        }
        return C0914j.f3069a;
    }
}
