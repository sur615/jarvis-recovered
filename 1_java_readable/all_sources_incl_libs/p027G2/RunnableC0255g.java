package p027G2;

import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;
import p004B.C0040j;
import p011C2.C0129p;
import p019E2.C0197c;
import p040K2.AbstractC0415l;
import p040K2.C0417n;
import p058P2.C0607f;

/* renamed from: G2.g */
/* loaded from: classes.dex */
public final class RunnableC0255g implements Runnable {

    /* renamed from: b */
    public final C0197c f923b;

    /* renamed from: c */
    public volatile AtomicInteger f924c = new AtomicInteger(0);

    /* renamed from: d */
    public final /* synthetic */ C0258j f925d;

    public RunnableC0255g(C0258j c0258j, C0197c c0197c) {
        this.f925d = c0258j;
        this.f923b = c0197c;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0040j c0040j;
        String concat = "OkHttp ".concat(((C0129p) this.f925d.f929c.f1171c).m289f());
        C0258j c0258j = this.f925d;
        Thread currentThread = Thread.currentThread();
        String name = currentThread.getName();
        currentThread.setName(concat);
        try {
            c0258j.f932f.m1454i();
            boolean z2 = false;
            try {
                try {
                } catch (Throwable th) {
                    c0258j.f928b.f525b.m148m(this);
                    throw th;
                }
            } catch (IOException e) {
                e = e;
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                this.f923b.m462G(c0258j, c0258j.m639g());
                c0040j = c0258j.f928b.f525b;
            } catch (IOException e3) {
                e = e3;
                z2 = true;
                if (z2) {
                    C0417n c0417n = C0417n.f1487a;
                    C0417n c0417n2 = C0417n.f1487a;
                    String str = "Callback failure for " + C0258j.m633a(c0258j);
                    c0417n2.getClass();
                    C0417n.m1008i(str, 4, e);
                } else {
                    ((C0607f) this.f923b.f710d).m1386c(e, null);
                }
                c0040j = c0258j.f928b.f525b;
                c0040j.m148m(this);
            } catch (Throwable th3) {
                th = th3;
                z2 = true;
                c0258j.m636d();
                if (!z2) {
                    IOException iOException = new IOException("canceled due to " + th);
                    AbstractC0415l.m956a(iOException, th);
                    ((C0607f) this.f923b.f710d).m1386c(iOException, null);
                }
                throw th;
            }
            c0040j.m148m(this);
        } finally {
            currentThread.setName(name);
        }
    }
}
