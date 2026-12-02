package p039J2;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.internal.AbstractC1547i;
import p015D2.AbstractC0170c;
import p062Q2.C0686h;
import p062Q2.C0689k;
import p062Q2.C0696r;
import p062Q2.C0704z;
import p062Q2.InterfaceC0702x;

/* renamed from: J2.s */
/* loaded from: classes.dex */
public final class C0396s implements InterfaceC0702x {

    /* renamed from: b */
    public final C0696r f1413b;

    /* renamed from: c */
    public int f1414c;

    /* renamed from: d */
    public int f1415d;

    /* renamed from: e */
    public int f1416e;

    /* renamed from: f */
    public int f1417f;

    /* renamed from: g */
    public int f1418g;

    public C0396s(C0696r c0696r) {
        AbstractC1547i.m3505e("source", c0696r);
        this.f1413b = c0696r;
    }

    @Override // p062Q2.InterfaceC0702x
    /* renamed from: c */
    public final C0704z mo622c() {
        return this.f1413b.f2327b.mo622c();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // p062Q2.InterfaceC0702x
    /* renamed from: e */
    public final long mo623e(C0686h c0686h, long j) {
        int i;
        int m1519m;
        AbstractC1547i.m3505e("sink", c0686h);
        do {
            int i3 = this.f1417f;
            C0696r c0696r = this.f1413b;
            if (i3 != 0) {
                long mo623e = c0696r.mo623e(c0686h, Math.min(8192L, i3));
                if (mo623e == -1) {
                    return -1L;
                }
                this.f1417f -= (int) mo623e;
                return mo623e;
            }
            c0696r.m1525s(this.f1418g);
            this.f1418g = 0;
            if ((this.f1415d & 4) != 0) {
                return -1L;
            }
            i = this.f1416e;
            int m383t = AbstractC0170c.m383t(c0696r);
            this.f1417f = m383t;
            this.f1414c = m383t;
            int m1515f = c0696r.m1515f() & 255;
            this.f1415d = c0696r.m1515f() & 255;
            Logger logger = C0397t.f1419e;
            if (logger.isLoggable(Level.FINE)) {
                C0689k c0689k = AbstractC0383f.f1351a;
                logger.fine(AbstractC0383f.m813a(true, this.f1416e, this.f1414c, m1515f, this.f1415d));
            }
            m1519m = c0696r.m1519m() & Integer.MAX_VALUE;
            this.f1416e = m1519m;
            if (m1515f != 9) {
                throw new IOException(m1515f + " != TYPE_CONTINUATION");
            }
        } while (m1519m == i);
        throw new IOException("TYPE_CONTINUATION streamId changed");
    }
}
