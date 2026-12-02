package p171u2;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.AbstractC1547i;
import p003A2.C0021e;
import p007B2.C0068b;
import p012D.RunnableC0142c;
import p099b2.InterfaceC1175i;
import p164t.AbstractC2059a;
import p167t2.AbstractC2103C;
import p167t2.AbstractC2160r;
import p167t2.AbstractC2168v;
import p167t2.C2138g;
import p167t2.C2145j0;
import p167t2.InterfaceC2105E;
import p167t2.InterfaceC2173y;
import p167t2.RunnableC2159q0;
import p186y2.AbstractC2365o;

/* renamed from: u2.d */
/* loaded from: classes.dex */
public final class C2204d extends AbstractC2160r implements InterfaceC2173y {

    /* renamed from: d */
    public final Handler f7246d;

    /* renamed from: e */
    public final String f7247e;

    /* renamed from: f */
    public final boolean f7248f;

    /* renamed from: g */
    public final C2204d f7249g;

    public C2204d(Handler handler, String str, boolean z2) {
        this.f7246d = handler;
        this.f7247e = str;
        this.f7248f = z2;
        this.f7249g = z2 ? this : new C2204d(handler, str, true);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C2204d) {
            C2204d c2204d = (C2204d) obj;
            if (c2204d.f7246d == this.f7246d && c2204d.f7248f == this.f7248f) {
                return true;
            }
        }
        return false;
    }

    @Override // p167t2.InterfaceC2173y
    /* renamed from: f */
    public final InterfaceC2105E mo4416f(long j, final RunnableC2159q0 runnableC2159q0, InterfaceC1175i interfaceC1175i) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.f7246d.postDelayed(runnableC2159q0, j)) {
            return new InterfaceC2105E() { // from class: u2.c
                @Override // p167t2.InterfaceC2105E
                /* renamed from: a */
                public final void mo4410a() {
                    C2204d.this.f7246d.removeCallbacks(runnableC2159q0);
                }
            };
        }
        m4590n(interfaceC1175i, runnableC2159q0);
        return C2145j0.f7058b;
    }

    @Override // p167t2.InterfaceC2173y
    /* renamed from: g */
    public final void mo4417g(long j, C2138g c2138g) {
        RunnableC0142c runnableC0142c = new RunnableC0142c(c2138g, 7, this);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.f7246d.postDelayed(runnableC0142c, j)) {
            c2138g.m4459t(new C0068b(this, 2, runnableC0142c));
        } else {
            m4590n(c2138g.f7052f, runnableC0142c);
        }
    }

    public final int hashCode() {
        return System.identityHashCode(this.f7246d) ^ (this.f7248f ? 1231 : 1237);
    }

    @Override // p167t2.AbstractC2160r
    /* renamed from: k */
    public final void mo81k(InterfaceC1175i interfaceC1175i, Runnable runnable) {
        if (this.f7246d.post(runnable)) {
            return;
        }
        m4590n(interfaceC1175i, runnable);
    }

    @Override // p167t2.AbstractC2160r
    /* renamed from: m */
    public final boolean mo4494m() {
        return (this.f7248f && AbstractC1547i.m3501a(Looper.myLooper(), this.f7246d.getLooper())) ? false : true;
    }

    /* renamed from: n */
    public final void m4590n(InterfaceC1175i interfaceC1175i, Runnable runnable) {
        AbstractC2168v.m4501d(interfaceC1175i, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        AbstractC2103C.f7001b.mo81k(interfaceC1175i, runnable);
    }

    @Override // p167t2.AbstractC2160r
    public final String toString() {
        C2204d c2204d;
        String str;
        C0021e c0021e = AbstractC2103C.f7000a;
        C2204d c2204d2 = AbstractC2365o.f7814a;
        if (this == c2204d2) {
            str = "Dispatchers.Main";
        } else {
            try {
                c2204d = c2204d2.f7249g;
            } catch (UnsupportedOperationException unused) {
                c2204d = null;
            }
            str = this == c2204d ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String str2 = this.f7247e;
        if (str2 == null) {
            str2 = this.f7246d.toString();
        }
        return this.f7248f ? AbstractC2059a.m4317a(str2, ".immediate") : str2;
    }

    public C2204d(Handler handler) {
        this(handler, null, false);
    }
}
