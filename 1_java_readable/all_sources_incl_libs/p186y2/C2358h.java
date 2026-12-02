package p186y2;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p085X1.AbstractC0910f;
import p099b2.InterfaceC1170d;
import p099b2.InterfaceC1175i;
import p108d2.AbstractC1379c;
import p108d2.InterfaceC1380d;
import p167t2.AbstractC2102B;
import p167t2.AbstractC2113M;
import p167t2.AbstractC2155o0;
import p167t2.AbstractC2160r;
import p167t2.AbstractC2168v;
import p167t2.C2150m;
import p167t2.C2152n;

/* renamed from: y2.h */
/* loaded from: classes.dex */
public final class C2358h extends AbstractC2102B implements InterfaceC1380d, InterfaceC1170d {

    /* renamed from: i */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f7791i = AtomicReferenceFieldUpdater.newUpdater(C2358h.class, Object.class, "_reusableCancellableContinuation$volatile");
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;

    /* renamed from: e */
    public final AbstractC2160r f7792e;

    /* renamed from: f */
    public final AbstractC1379c f7793f;

    /* renamed from: g */
    public Object f7794g;

    /* renamed from: h */
    public final Object f7795h;

    public C2358h(AbstractC2160r abstractC2160r, AbstractC1379c abstractC1379c) {
        super(-1);
        this.f7792e = abstractC2160r;
        this.f7793f = abstractC1379c;
        this.f7794g = AbstractC2351a.f7780c;
        this.f7795h = AbstractC2351a.m4906l(abstractC1379c.getContext());
    }

    @Override // p167t2.AbstractC2102B
    /* renamed from: b */
    public final void mo4404b(Object obj, CancellationException cancellationException) {
        if (obj instanceof C2152n) {
            ((C2152n) obj).f7068b.invoke(cancellationException);
        }
    }

    @Override // p167t2.AbstractC2102B
    /* renamed from: c */
    public final InterfaceC1170d mo4405c() {
        return this;
    }

    @Override // p167t2.AbstractC2102B
    /* renamed from: g */
    public final Object mo4409g() {
        Object obj = this.f7794g;
        this.f7794g = AbstractC2351a.f7780c;
        return obj;
    }

    @Override // p108d2.InterfaceC1380d
    public final InterfaceC1380d getCallerFrame() {
        AbstractC1379c abstractC1379c = this.f7793f;
        if (abstractC1379c != null) {
            return abstractC1379c;
        }
        return null;
    }

    @Override // p099b2.InterfaceC1170d
    public final InterfaceC1175i getContext() {
        return this.f7793f.getContext();
    }

    @Override // p099b2.InterfaceC1170d
    public final void resumeWith(Object obj) {
        AbstractC1379c abstractC1379c = this.f7793f;
        InterfaceC1175i context = abstractC1379c.getContext();
        Throwable m1862a = AbstractC0910f.m1862a(obj);
        Object c2150m = m1862a == null ? obj : new C2150m(m1862a, false);
        AbstractC2160r abstractC2160r = this.f7792e;
        if (abstractC2160r.mo4494m()) {
            this.f7794g = c2150m;
            this.f6999d = 0;
            abstractC2160r.mo81k(context, this);
            return;
        }
        AbstractC2113M m4493a = AbstractC2155o0.m4493a();
        if (m4493a.m4428r()) {
            this.f7794g = c2150m;
            this.f6999d = 0;
            m4493a.m4425o(this);
            return;
        }
        m4493a.m4427q(true);
        try {
            InterfaceC1175i context2 = abstractC1379c.getContext();
            Object m4907m = AbstractC2351a.m4907m(context2, this.f7795h);
            try {
                abstractC1379c.resumeWith(obj);
                while (m4493a.m4429t()) {
                }
            } finally {
                AbstractC2351a.m4901g(context2, m4907m);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.f7792e + ", " + AbstractC2168v.m4519v(this.f7793f) + ']';
    }
}
