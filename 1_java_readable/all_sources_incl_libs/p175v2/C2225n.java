package p175v2;

import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.jvm.internal.AbstractC1547i;
import p085X1.C0906b;
import p089Z.C0958p;
import p099b2.InterfaceC1175i;
import p133k2.InterfaceC1528l;
import p167t2.AbstractC2168v;
import p167t2.InterfaceC2169v0;
import p186y2.AbstractC2351a;
import p186y2.AbstractC2371u;

/* renamed from: v2.n */
/* loaded from: classes.dex */
public final class C2225n extends AbstractC2371u {

    /* renamed from: e */
    public final C2216e f7321e;

    /* renamed from: f */
    public final /* synthetic */ AtomicReferenceArray f7322f;

    public C2225n(long j, C2225n c2225n, C2216e c2216e, int i) {
        super(j, c2225n, i);
        this.f7321e = c2216e;
        this.f7322f = new AtomicReferenceArray(AbstractC2218g.f7297b * 2);
    }

    @Override // p186y2.AbstractC2371u
    /* renamed from: f */
    public final int mo213f() {
        return AbstractC2218g.f7297b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x005b, code lost:
    
        m4642m(r7, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x005e, code lost:
    
        if (r1 == false) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0060, code lost:
    
        kotlin.jvm.internal.AbstractC1547i.m3502b(r4);
        r7 = r4.f7294c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0065, code lost:
    
        if (r7 == null) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0067, code lost:
    
        r7 = p186y2.AbstractC2351a.m4895a(r7, r0, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x006b, code lost:
    
        if (r7 == null) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x006d, code lost:
    
        p167t2.AbstractC2168v.m4510m(r8, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0070, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:?, code lost:
    
        return;
     */
    @Override // p186y2.AbstractC2371u
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo214g(int i, InterfaceC1175i interfaceC1175i) {
        C0906b m4895a;
        int i3 = AbstractC2218g.f7297b;
        boolean z2 = i >= i3;
        if (z2) {
            i -= i3;
        }
        Object obj = this.f7322f.get(i * 2);
        while (true) {
            Object m4640k = m4640k(i);
            boolean z3 = m4640k instanceof InterfaceC2169v0;
            C2216e c2216e = this.f7321e;
            if (z3 || (m4640k instanceof C2236y)) {
                if (m4639j(m4640k, i, z2 ? AbstractC2218g.f7305j : AbstractC2218g.f7306k)) {
                    m4642m(i, null);
                    m4641l(i, !z2);
                    if (z2) {
                        AbstractC1547i.m3502b(c2216e);
                        InterfaceC1528l interfaceC1528l = c2216e.f7294c;
                        if (interfaceC1528l == null || (m4895a = AbstractC2351a.m4895a(interfaceC1528l, obj, null)) == null) {
                            return;
                        }
                        AbstractC2168v.m4510m(interfaceC1175i, m4895a);
                        return;
                    }
                    return;
                }
            } else {
                if (m4640k == AbstractC2218g.f7305j || m4640k == AbstractC2218g.f7306k) {
                    break;
                }
                if (m4640k != AbstractC2218g.f7302g && m4640k != AbstractC2218g.f7301f) {
                    if (m4640k == AbstractC2218g.f7304i || m4640k == AbstractC2218g.f7299d || m4640k == AbstractC2218g.f7307l) {
                        return;
                    }
                    throw new IllegalStateException(("unexpected state: " + m4640k).toString());
                }
            }
        }
    }

    /* renamed from: j */
    public final boolean m4639j(Object obj, int i, Object obj2) {
        AtomicReferenceArray atomicReferenceArray = this.f7322f;
        int i3 = (i * 2) + 1;
        while (!atomicReferenceArray.compareAndSet(i3, obj, obj2)) {
            if (atomicReferenceArray.get(i3) != obj) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: k */
    public final Object m4640k(int i) {
        return this.f7322f.get((i * 2) + 1);
    }

    /* renamed from: l */
    public final void m4641l(int i, boolean z2) {
        if (z2) {
            C2216e c2216e = this.f7321e;
            AbstractC1547i.m3502b(c2216e);
            c2216e.m4613F((this.f7821c * AbstractC2218g.f7297b) + i);
        }
        m4931h();
    }

    /* renamed from: m */
    public final void m4642m(int i, Object obj) {
        this.f7322f.set(i * 2, obj);
    }

    /* renamed from: n */
    public final void m4643n(int i, C0958p c0958p) {
        this.f7322f.set((i * 2) + 1, c0958p);
    }
}
