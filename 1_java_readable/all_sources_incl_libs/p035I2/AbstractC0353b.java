package p035I2;

import java.io.IOException;
import kotlin.jvm.internal.AbstractC1547i;
import p027G2.C0261m;
import p027G2.C0264p;
import p062Q2.C0686h;
import p062Q2.C0690l;
import p062Q2.C0696r;
import p062Q2.C0704z;
import p062Q2.InterfaceC0702x;

/* renamed from: I2.b */
/* loaded from: classes.dex */
public abstract class AbstractC0353b implements InterfaceC0702x {

    /* renamed from: b */
    public final C0690l f1225b;

    /* renamed from: c */
    public boolean f1226c;

    /* renamed from: d */
    public final /* synthetic */ C0264p f1227d;

    public AbstractC0353b(C0264p c0264p) {
        this.f1227d = c0264p;
        this.f1225b = new C0690l(((C0696r) c0264p.f974d).f2327b.mo622c());
    }

    /* renamed from: a */
    public final void m730a() {
        C0264p c0264p = this.f1227d;
        int i = c0264p.f971a;
        if (i == 6) {
            return;
        }
        if (i != 5) {
            throw new IllegalStateException("state: " + c0264p.f971a);
        }
        C0690l c0690l = this.f1225b;
        C0704z c0704z = c0690l.f2311e;
        c0690l.f2311e = C0704z.f2343d;
        c0704z.mo1498a();
        c0704z.mo1499b();
        c0264p.f971a = 6;
    }

    @Override // p062Q2.InterfaceC0702x
    /* renamed from: c */
    public final C0704z mo622c() {
        return this.f1225b;
    }

    @Override // p062Q2.InterfaceC0702x
    /* renamed from: e */
    public long mo623e(C0686h c0686h, long j) {
        C0264p c0264p = this.f1227d;
        AbstractC1547i.m3505e("sink", c0686h);
        try {
            return ((C0696r) c0264p.f974d).mo623e(c0686h, j);
        } catch (IOException e) {
            ((C0261m) c0264p.f973c).m653k();
            m730a();
            throw e;
        }
    }
}
