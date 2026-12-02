package androidx.lifecycle;

import java.util.Iterator;
import p121h0.C1449b;

/* renamed from: androidx.lifecycle.d0 */
/* loaded from: classes.dex */
public abstract class AbstractC1032d0 {

    /* renamed from: a */
    public final C1449b f3645a = new C1449b();

    /* renamed from: a */
    public final void m2228a(String str, AutoCloseable autoCloseable) {
        AutoCloseable autoCloseable2;
        C1449b c1449b = this.f3645a;
        if (c1449b != null) {
            if (c1449b.f5368d) {
                C1449b.m3411a(autoCloseable);
                return;
            }
            synchronized (c1449b.f5365a) {
                autoCloseable2 = (AutoCloseable) c1449b.f5366b.put(str, autoCloseable);
            }
            C1449b.m3411a(autoCloseable2);
        }
    }

    /* renamed from: b */
    public final void m2229b() {
        C1449b c1449b = this.f3645a;
        if (c1449b != null && !c1449b.f5368d) {
            c1449b.f5368d = true;
            synchronized (c1449b.f5365a) {
                try {
                    Iterator it = c1449b.f5366b.values().iterator();
                    while (it.hasNext()) {
                        C1449b.m3411a((AutoCloseable) it.next());
                    }
                    Iterator it2 = c1449b.f5367c.iterator();
                    while (it2.hasNext()) {
                        C1449b.m3411a((AutoCloseable) it2.next());
                    }
                    c1449b.f5367c.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        mo1434d();
    }

    /* renamed from: c */
    public final AutoCloseable m2230c(String str) {
        AutoCloseable autoCloseable;
        C1449b c1449b = this.f3645a;
        if (c1449b == null) {
            return null;
        }
        synchronized (c1449b.f5365a) {
            autoCloseable = (AutoCloseable) c1449b.f5366b.get(str);
        }
        return autoCloseable;
    }

    /* renamed from: d */
    public void mo1434d() {
    }
}
