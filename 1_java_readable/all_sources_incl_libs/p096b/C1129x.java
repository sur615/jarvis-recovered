package p096b;

import kotlin.jvm.internal.AbstractC1547i;
import p061Q1.C0637H;
import p088Y1.C0927g;

/* renamed from: b.x */
/* loaded from: classes.dex */
public final class C1129x implements InterfaceC1108c {

    /* renamed from: b */
    public final C0637H f3909b;

    /* renamed from: c */
    public final /* synthetic */ C1131z f3910c;

    public C1129x(C1131z c1131z, C0637H c0637h) {
        AbstractC1547i.m3505e("onBackPressedCallback", c0637h);
        this.f3910c = c1131z;
        this.f3909b = c0637h;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [k2.a, kotlin.jvm.internal.h] */
    @Override // p096b.InterfaceC1108c
    public final void cancel() {
        C1131z c1131z = this.f3910c;
        C0927g c0927g = c1131z.f3913b;
        C0637H c0637h = this.f3909b;
        c0927g.remove(c0637h);
        if (AbstractC1547i.m3501a(c1131z.f3914c, c0637h)) {
            c0637h.getClass();
            c1131z.f3914c = null;
        }
        c0637h.f2169b.remove(this);
        ?? r02 = c0637h.f2170c;
        if (r02 != 0) {
            r02.invoke();
        }
        c0637h.f2170c = null;
    }
}
