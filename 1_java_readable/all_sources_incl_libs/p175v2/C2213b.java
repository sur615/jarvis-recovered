package p175v2;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.AbstractC1547i;
import p040K2.AbstractC0407d;
import p070S2.AbstractC0730a;
import p089Z.C0958p;
import p099b2.InterfaceC1175i;
import p103c2.EnumC1187a;
import p108d2.AbstractC1379c;
import p133k2.InterfaceC1528l;
import p167t2.AbstractC2168v;
import p167t2.C2138g;
import p167t2.InterfaceC2169v0;
import p186y2.AbstractC2371u;
import p186y2.AbstractC2372v;
import p186y2.C2366p;

/* renamed from: v2.b */
/* loaded from: classes.dex */
public final class C2213b implements InterfaceC2169v0 {

    /* renamed from: b */
    public Object f7275b = AbstractC2218g.f7311p;

    /* renamed from: c */
    public C2138g f7276c;

    /* renamed from: d */
    public final /* synthetic */ C2216e f7277d;

    public C2213b(C2216e c2216e) {
        this.f7277d = c2216e;
    }

    @Override // p167t2.InterfaceC2169v0
    /* renamed from: a */
    public final void mo202a(AbstractC2371u abstractC2371u, int i) {
        C2138g c2138g = this.f7276c;
        if (c2138g != null) {
            c2138g.mo202a(abstractC2371u, i);
        }
    }

    /* renamed from: b */
    public final Object m4601b(AbstractC1379c abstractC1379c) {
        C2138g c2138g;
        Boolean bool;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C2216e.f7289i;
        C2216e c2216e = this.f7277d;
        C2225n c2225n = (C2225n) atomicReferenceFieldUpdater.get(c2216e);
        while (true) {
            c2216e.getClass();
            if (c2216e.m4628s(C2216e.f7284d.get(c2216e), true)) {
                this.f7275b = AbstractC2218g.f7307l;
                Throwable m4625o = c2216e.m4625o();
                if (m4625o == null) {
                    return Boolean.FALSE;
                }
                int i = AbstractC2372v.f7822a;
                throw m4625o;
            }
            long andIncrement = C2216e.f7285e.getAndIncrement(c2216e);
            long j = AbstractC2218g.f7297b;
            long j3 = andIncrement / j;
            int i3 = (int) (andIncrement % j);
            if (c2225n.f7821c != j3) {
                C2225n m4624n = c2216e.m4624n(j3, c2225n);
                if (m4624n == null) {
                    continue;
                } else {
                    c2225n = m4624n;
                }
            }
            Object m4611D = c2216e.m4611D(c2225n, i3, andIncrement, null);
            C0958p c0958p = AbstractC2218g.f7308m;
            if (m4611D == c0958p) {
                throw new IllegalStateException("unreachable");
            }
            C0958p c0958p2 = AbstractC2218g.f7310o;
            if (m4611D == c0958p2) {
                if (andIncrement < c2216e.m4627q()) {
                    c2225n.m4909a();
                }
            } else {
                if (m4611D != AbstractC2218g.f7309n) {
                    c2225n.m4909a();
                    this.f7275b = m4611D;
                    return Boolean.TRUE;
                }
                C2216e c2216e2 = this.f7277d;
                C2138g m4509l = AbstractC2168v.m4509l(AbstractC0407d.m864S(abstractC1379c));
                try {
                    this.f7276c = m4509l;
                    c2138g = m4509l;
                    try {
                        Object m4611D2 = c2216e2.m4611D(c2225n, i3, andIncrement, this);
                        if (m4611D2 == c0958p) {
                            mo202a(c2225n, i3);
                        } else {
                            C2366p c2366p = null;
                            InterfaceC1175i interfaceC1175i = c2138g.f7052f;
                            InterfaceC1528l interfaceC1528l = c2216e2.f7294c;
                            if (m4611D2 == c0958p2) {
                                if (andIncrement < c2216e2.m4627q()) {
                                    c2225n.m4909a();
                                }
                                C2225n c2225n2 = (C2225n) C2216e.f7289i.get(c2216e2);
                                while (true) {
                                    if (c2216e2.m4628s(C2216e.f7284d.get(c2216e2), true)) {
                                        C2138g c2138g2 = this.f7276c;
                                        AbstractC1547i.m3502b(c2138g2);
                                        this.f7276c = null;
                                        this.f7275b = AbstractC2218g.f7307l;
                                        Throwable m4625o2 = c2216e.m4625o();
                                        if (m4625o2 == null) {
                                            c2138g2.resumeWith(Boolean.FALSE);
                                        } else {
                                            c2138g2.resumeWith(AbstractC0730a.m1591s(m4625o2));
                                        }
                                    } else {
                                        long andIncrement2 = C2216e.f7285e.getAndIncrement(c2216e2);
                                        long j4 = AbstractC2218g.f7297b;
                                        long j5 = andIncrement2 / j4;
                                        int i4 = (int) (andIncrement2 % j4);
                                        if (c2225n2.f7821c != j5) {
                                            C2225n m4624n2 = c2216e2.m4624n(j5, c2225n2);
                                            if (m4624n2 != null) {
                                                c2225n2 = m4624n2;
                                            }
                                        }
                                        InterfaceC1528l interfaceC1528l2 = interfaceC1528l;
                                        Object m4611D3 = c2216e2.m4611D(c2225n2, i4, andIncrement2, this);
                                        if (m4611D3 == AbstractC2218g.f7308m) {
                                            mo202a(c2225n2, i4);
                                            break;
                                        }
                                        if (m4611D3 == AbstractC2218g.f7310o) {
                                            if (andIncrement2 < c2216e2.m4627q()) {
                                                c2225n2.m4909a();
                                            }
                                            interfaceC1528l = interfaceC1528l2;
                                        } else {
                                            if (m4611D3 == AbstractC2218g.f7309n) {
                                                throw new IllegalStateException("unexpected");
                                            }
                                            c2225n2.m4909a();
                                            this.f7275b = m4611D3;
                                            this.f7276c = null;
                                            bool = Boolean.TRUE;
                                            if (interfaceC1528l2 != null) {
                                                c2366p = new C2366p(interfaceC1528l2, m4611D3, interfaceC1175i);
                                            }
                                        }
                                    }
                                }
                            } else {
                                c2225n.m4909a();
                                this.f7275b = m4611D2;
                                this.f7276c = null;
                                bool = Boolean.TRUE;
                                if (interfaceC1528l != null) {
                                    c2366p = new C2366p(interfaceC1528l, m4611D2, interfaceC1175i);
                                }
                            }
                            c2138g.mo205j(bool, c2366p);
                        }
                        Object m4456q = c2138g.m4456q();
                        EnumC1187a enumC1187a = EnumC1187a.f4024b;
                        return m4456q;
                    } catch (Throwable th) {
                        th = th;
                        c2138g.m4462x();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    c2138g = m4509l;
                }
            }
        }
    }

    /* renamed from: c */
    public final Object m4602c() {
        Object obj = this.f7275b;
        C0958p c0958p = AbstractC2218g.f7311p;
        if (obj == c0958p) {
            throw new IllegalStateException("`hasNext()` has not been invoked");
        }
        this.f7275b = c0958p;
        if (obj != AbstractC2218g.f7307l) {
            return obj;
        }
        Throwable m4625o = this.f7277d.m4625o();
        if (m4625o == null) {
            m4625o = new C2226o("Channel was closed");
        }
        int i = AbstractC2372v.f7822a;
        throw m4625o;
    }
}
