package p162s1;

import java.util.Iterator;
import java.util.LinkedHashMap;
import p151p1.AbstractC1947p;
import p151p1.C1938g;
import p170u1.AbstractC2197a;
import p170u1.AbstractC2200d;
import p181x1.C2293a;
import p181x1.C2294b;

/* renamed from: s1.j */
/* loaded from: classes.dex */
public abstract class AbstractC2032j extends AbstractC1947p {

    /* renamed from: a */
    public final LinkedHashMap f6806a;

    public AbstractC2032j(LinkedHashMap linkedHashMap) {
        this.f6806a = linkedHashMap;
    }

    @Override // p151p1.AbstractC1947p
    /* renamed from: a */
    public final Object mo4183a(C2293a c2293a) {
        if (c2293a.m4796B() == 9) {
            c2293a.m4821x();
            return null;
        }
        Object mo4267c = mo4267c();
        try {
            c2293a.m4805b();
            while (c2293a.m4812o()) {
                C2031i c2031i = (C2031i) this.f6806a.get(c2293a.m4819v());
                if (c2031i != null && c2031i.f6797e) {
                    mo4269e(mo4267c, c2293a, c2031i);
                }
                c2293a.m4802H();
            }
            c2293a.m4809l();
            return mo4268d(mo4267c);
        } catch (IllegalAccessException e) {
            AbstractC2197a abstractC2197a = AbstractC2200d.f7243a;
            throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.10.1). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e);
        } catch (IllegalStateException e3) {
            throw new C1938g(e3);
        }
    }

    @Override // p151p1.AbstractC1947p
    /* renamed from: b */
    public final void mo4184b(C2294b c2294b, Object obj) {
        if (obj == null) {
            c2294b.m4832o();
            return;
        }
        c2294b.m4826f();
        try {
            Iterator it = this.f6806a.values().iterator();
            while (it.hasNext()) {
                ((C2031i) it.next()).m4266a(c2294b, obj);
            }
            c2294b.m4829l();
        } catch (IllegalAccessException e) {
            AbstractC2197a abstractC2197a = AbstractC2200d.f7243a;
            throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.10.1). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e);
        }
    }

    /* renamed from: c */
    public abstract Object mo4267c();

    /* renamed from: d */
    public abstract Object mo4268d(Object obj);

    /* renamed from: e */
    public abstract void mo4269e(Object obj, C2293a c2293a, C2031i c2031i);
}
