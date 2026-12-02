package p106d0;

import java.util.concurrent.atomic.AtomicReference;
import p004B.C0031a;
import p061Q1.C0654b;
import p061Q1.C0674v;

/* renamed from: d0.q */
/* loaded from: classes.dex */
public final class C1366q extends AbstractC1368s {

    /* renamed from: a */
    public final /* synthetic */ C0031a f4996a;

    /* renamed from: b */
    public final /* synthetic */ AtomicReference f4997b;

    /* renamed from: c */
    public final /* synthetic */ C1333E f4998c;

    /* renamed from: d */
    public final /* synthetic */ C0654b f4999d;

    /* renamed from: e */
    public final /* synthetic */ C0674v f5000e;

    public C1366q(C0674v c0674v, C0031a c0031a, AtomicReference atomicReference, C1333E c1333e, C0654b c0654b) {
        this.f5000e = c0674v;
        this.f4996a = c0031a;
        this.f4997b = atomicReference;
        this.f4998c = c1333e;
        this.f4999d = c0654b;
    }

    @Override // p106d0.AbstractC1368s
    /* renamed from: a */
    public final void mo3273a() {
        StringBuilder sb = new StringBuilder("fragment_");
        C0674v c0674v = this.f5000e;
        sb.append(c0674v.f5037f);
        sb.append("_rq#");
        sb.append(c0674v.f5030R.getAndIncrement());
        String sb2 = sb.toString();
        C0674v c0674v2 = (C0674v) this.f4996a.f95c;
        C1371v c1371v = c0674v2.f5051t;
        this.f4997b.set((c1371v != null ? c1371v.f5064k.f3878j : c0674v2.m3274J().f3878j).m2465d(sb2, c0674v, this.f4998c, this.f4999d));
    }
}
