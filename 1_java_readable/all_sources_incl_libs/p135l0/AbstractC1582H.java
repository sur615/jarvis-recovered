package p135l0;

import java.util.concurrent.Executors;
import p004B.C0031a;
import p019E2.C0197c;

/* renamed from: l0.H */
/* loaded from: classes.dex */
public abstract class AbstractC1582H extends AbstractC1587M {

    /* renamed from: d */
    public final C1610f f5654d;

    public AbstractC1582H(AbstractC1604c abstractC1604c) {
        C1581G c1581g = new C1581G(this);
        C0031a c0031a = new C0031a(29, this);
        synchronized (AbstractC1604c.f5722a) {
            try {
                if (AbstractC1604c.f5723b == null) {
                    AbstractC1604c.f5723b = Executors.newFixedThreadPool(2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        C1610f c1610f = new C1610f(c0031a, new C0197c(AbstractC1604c.f5723b, 15, abstractC1604c));
        this.f5654d = c1610f;
        c1610f.f5738d.add(c1581g);
    }

    @Override // p135l0.AbstractC1587M
    /* renamed from: a */
    public final int mo2621a() {
        return this.f5654d.f5740f.size();
    }
}
