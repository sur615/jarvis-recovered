package p167t2;

import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.AbstractC1547i;
import p003A2.AbstractC0028l;
import p003A2.AbstractRunnableC0025i;
import p003A2.C0026j;
import p040K2.AbstractC0415l;
import p070S2.AbstractC0730a;
import p085X1.AbstractC0910f;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p099b2.InterfaceC1175i;
import p108d2.AbstractC1379c;
import p129j2.C1512a;
import p186y2.AbstractC2351a;
import p186y2.C2358h;

/* renamed from: t2.B */
/* loaded from: classes.dex */
public abstract class AbstractC2102B extends AbstractRunnableC0025i {

    /* renamed from: d */
    public int f6999d;

    public AbstractC2102B(int i) {
        super(0L, AbstractC0028l.f86g);
        this.f6999d = i;
    }

    /* renamed from: b */
    public abstract void mo4404b(Object obj, CancellationException cancellationException);

    /* renamed from: c */
    public abstract InterfaceC1170d mo4405c();

    /* renamed from: d */
    public Throwable mo4406d(Object obj) {
        C2150m c2150m = obj instanceof C2150m ? (C2150m) obj : null;
        if (c2150m != null) {
            return c2150m.f7066a;
        }
        return null;
    }

    /* renamed from: e */
    public Object mo4407e(Object obj) {
        return obj;
    }

    /* renamed from: f */
    public final void m4408f(Throwable th, Throwable th2) {
        if (th == null && th2 == null) {
            return;
        }
        if (th != null && th2 != null) {
            AbstractC0415l.m956a(th, th2);
        }
        if (th == null) {
            th = th2;
        }
        AbstractC1547i.m3502b(th);
        AbstractC2168v.m4510m(mo4405c().getContext(), new C1512a("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    /* renamed from: g */
    public abstract Object mo4409g();

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = C0914j.f3069a;
        C0026j c0026j = this.f77c;
        try {
            InterfaceC1170d mo4405c = mo4405c();
            AbstractC1547i.m3503c("null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>", mo4405c);
            C2358h c2358h = (C2358h) mo4405c;
            AbstractC1379c abstractC1379c = c2358h.f7793f;
            Object obj2 = c2358h.f7795h;
            InterfaceC1175i context = abstractC1379c.getContext();
            Object m4907m = AbstractC2351a.m4907m(context, obj2);
            C2165t0 m4521x = m4907m != AbstractC2351a.f7783f ? AbstractC2168v.m4521x(abstractC1379c, context, m4907m) : null;
            try {
                InterfaceC1175i context2 = abstractC1379c.getContext();
                Object mo4409g = mo4409g();
                Throwable mo4406d = mo4406d(mo4409g);
                InterfaceC2123X interfaceC2123X = (mo4406d == null && AbstractC2168v.m4513p(this.f6999d)) ? (InterfaceC2123X) context2.get(C2162s.f7083c) : null;
                if (interfaceC2123X != null && !interfaceC2123X.mo4432b()) {
                    CancellationException m4488w = ((C2139g0) interfaceC2123X).m4488w();
                    mo4404b(mo4409g, m4488w);
                    abstractC1379c.resumeWith(AbstractC0730a.m1591s(m4488w));
                } else if (mo4406d != null) {
                    abstractC1379c.resumeWith(AbstractC0730a.m1591s(mo4406d));
                } else {
                    abstractC1379c.resumeWith(mo4407e(mo4409g));
                }
                if (m4521x == null || m4521x.m4495U()) {
                    AbstractC2351a.m4901g(context, m4907m);
                }
                try {
                    c0026j.getClass();
                } catch (Throwable th) {
                    obj = AbstractC0730a.m1591s(th);
                }
                m4408f(null, AbstractC0910f.m1862a(obj));
            } catch (Throwable th2) {
                if (m4521x == null || m4521x.m4495U()) {
                    AbstractC2351a.m4901g(context, m4907m);
                }
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                c0026j.getClass();
            } catch (Throwable th4) {
                obj = AbstractC0730a.m1591s(th4);
            }
            m4408f(th3, AbstractC0910f.m1862a(obj));
        }
    }
}
