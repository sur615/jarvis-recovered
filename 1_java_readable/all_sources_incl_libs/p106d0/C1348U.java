package p106d0;

import android.util.Log;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import p004B.C0031a;
import p010C1.AbstractC0087a;
import p041L.C0421d;
import p041L.InterfaceC0420c;
import p168u.AbstractC2179e;

/* renamed from: d0.U */
/* loaded from: classes.dex */
public final class C1348U {

    /* renamed from: a */
    public int f4913a;

    /* renamed from: b */
    public int f4914b;

    /* renamed from: c */
    public final AbstractComponentCallbacksC1369t f4915c;

    /* renamed from: d */
    public final ArrayList f4916d;

    /* renamed from: e */
    public final HashSet f4917e;

    /* renamed from: f */
    public boolean f4918f;

    /* renamed from: g */
    public boolean f4919g;

    /* renamed from: h */
    public final C1343O f4920h;

    public C1348U(int i, int i3, C1343O c1343o, C0421d c0421d) {
        AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t = c1343o.f4892c;
        this.f4916d = new ArrayList();
        this.f4917e = new HashSet();
        this.f4918f = false;
        this.f4919g = false;
        this.f4913a = i;
        this.f4914b = i3;
        this.f4915c = abstractComponentCallbacksC1369t;
        c0421d.m1016a(new C0031a(25, this));
        this.f4920h = c1343o;
    }

    /* renamed from: a */
    public final void m3244a() {
        if (this.f4918f) {
            return;
        }
        this.f4918f = true;
        if (this.f4917e.isEmpty()) {
            m3245b();
            return;
        }
        Iterator it = new ArrayList(this.f4917e).iterator();
        while (it.hasNext()) {
            C0421d c0421d = (C0421d) it.next();
            synchronized (c0421d) {
                try {
                    if (!c0421d.f1489a) {
                        c0421d.f1489a = true;
                        c0421d.f1491c = true;
                        InterfaceC0420c interfaceC0420c = c0421d.f1490b;
                        if (interfaceC0420c != null) {
                            try {
                                interfaceC0420c.mo97l();
                            } catch (Throwable th) {
                                synchronized (c0421d) {
                                    c0421d.f1491c = false;
                                    c0421d.notifyAll();
                                    throw th;
                                }
                            }
                        }
                        synchronized (c0421d) {
                            c0421d.f1491c = false;
                            c0421d.notifyAll();
                        }
                    }
                } finally {
                }
            }
        }
    }

    /* renamed from: b */
    public final void m3245b() {
        if (!this.f4919g) {
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "SpecialEffectsController: " + this + " has called complete.");
            }
            this.f4919g = true;
            Iterator it = this.f4916d.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
        }
        this.f4920h.m3234k();
    }

    /* renamed from: c */
    public final void m3246c(int i, int i3) {
        int m4564a = AbstractC2179e.m4564a(i3);
        AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t = this.f4915c;
        if (m4564a == 0) {
            if (this.f4913a != 1) {
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + abstractComponentCallbacksC1369t + " mFinalState = " + AbstractC0087a.m227E(this.f4913a) + " -> " + AbstractC0087a.m227E(i) + ". ");
                }
                this.f4913a = i;
                return;
            }
            return;
        }
        if (m4564a == 1) {
            if (this.f4913a == 1) {
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + abstractComponentCallbacksC1369t + " mFinalState = REMOVED -> VISIBLE. mLifecycleImpact = " + AbstractC0087a.m226D(this.f4914b) + " to ADDING.");
                }
                this.f4913a = 2;
                this.f4914b = 2;
                return;
            }
            return;
        }
        if (m4564a != 2) {
            return;
        }
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "SpecialEffectsController: For fragment " + abstractComponentCallbacksC1369t + " mFinalState = " + AbstractC0087a.m227E(this.f4913a) + " -> REMOVED. mLifecycleImpact  = " + AbstractC0087a.m226D(this.f4914b) + " to REMOVING.");
        }
        this.f4913a = 1;
        this.f4914b = 3;
    }

    /* renamed from: d */
    public final void m3247d() {
        int i = this.f4914b;
        C1343O c1343o = this.f4920h;
        if (i != 2) {
            if (i == 3) {
                AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t = c1343o.f4892c;
                View m3276L = abstractComponentCallbacksC1369t.m3276L();
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "Clearing focus " + m3276L.findFocus() + " on view " + m3276L + " for Fragment " + abstractComponentCallbacksC1369t);
                }
                m3276L.clearFocus();
                return;
            }
            return;
        }
        AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t2 = c1343o.f4892c;
        View findFocus = abstractComponentCallbacksC1369t2.f5018F.findFocus();
        if (findFocus != null) {
            abstractComponentCallbacksC1369t2.m3281f().f5011k = findFocus;
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "requestFocus: Saved focused view " + findFocus + " for Fragment " + abstractComponentCallbacksC1369t2);
            }
        }
        View m3276L2 = this.f4915c.m3276L();
        if (m3276L2.getParent() == null) {
            c1343o.m3225b();
            m3276L2.setAlpha(0.0f);
        }
        if (m3276L2.getAlpha() == 0.0f && m3276L2.getVisibility() == 0) {
            m3276L2.setVisibility(4);
        }
        C1367r c1367r = abstractComponentCallbacksC1369t2.f5021I;
        m3276L2.setAlpha(c1367r == null ? 1.0f : c1367r.f5010j);
    }

    public final String toString() {
        return "Operation {" + Integer.toHexString(System.identityHashCode(this)) + "} {mFinalState = " + AbstractC0087a.m227E(this.f4913a) + "} {mLifecycleImpact = " + AbstractC0087a.m226D(this.f4914b) + "} {mFragment = " + this.f4915c + "}";
    }
}
