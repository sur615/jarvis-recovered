package p062Q2;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import kotlin.jvm.internal.AbstractC1547i;

/* renamed from: Q2.n */
/* loaded from: classes.dex */
public final class C0692n implements InterfaceC0702x {

    /* renamed from: b */
    public final C0696r f2317b;

    /* renamed from: c */
    public final Inflater f2318c;

    /* renamed from: d */
    public int f2319d;

    /* renamed from: e */
    public boolean f2320e;

    public C0692n(C0696r c0696r, Inflater inflater) {
        this.f2317b = c0696r;
        this.f2318c = inflater;
    }

    /* renamed from: a */
    public final long m1508a(C0686h c0686h, long j) {
        Inflater inflater = this.f2318c;
        AbstractC1547i.m3505e("sink", c0686h);
        if (j < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
        }
        if (this.f2320e) {
            throw new IllegalStateException("closed");
        }
        if (j == 0) {
            return 0L;
        }
        try {
            C0697s m1481u = c0686h.m1481u(1);
            int min = (int) Math.min(j, 8192 - m1481u.f2332c);
            boolean needsInput = inflater.needsInput();
            C0696r c0696r = this.f2317b;
            if (needsInput && !c0696r.m1513a()) {
                C0697s c0697s = c0696r.f2328c.f2305b;
                AbstractC1547i.m3502b(c0697s);
                int i = c0697s.f2332c;
                int i3 = c0697s.f2331b;
                int i4 = i - i3;
                this.f2319d = i4;
                inflater.setInput(c0697s.f2330a, i3, i4);
            }
            int inflate = inflater.inflate(m1481u.f2330a, m1481u.f2332c, min);
            int i5 = this.f2319d;
            if (i5 != 0) {
                int remaining = i5 - inflater.getRemaining();
                this.f2319d -= remaining;
                c0696r.m1525s(remaining);
            }
            if (inflate > 0) {
                m1481u.f2332c += inflate;
                long j3 = inflate;
                c0686h.f2306c += j3;
                return j3;
            }
            if (m1481u.f2331b == m1481u.f2332c) {
                c0686h.f2305b = m1481u.m1526a();
                AbstractC0698t.m1530a(m1481u);
            }
            return 0L;
        } catch (DataFormatException e) {
            throw new IOException(e);
        }
    }

    @Override // p062Q2.InterfaceC0702x
    /* renamed from: c */
    public final C0704z mo622c() {
        return this.f2317b.f2327b.mo622c();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f2320e) {
            return;
        }
        this.f2318c.end();
        this.f2320e = true;
        this.f2317b.close();
    }

    @Override // p062Q2.InterfaceC0702x
    /* renamed from: e */
    public final long mo623e(C0686h c0686h, long j) {
        AbstractC1547i.m3505e("sink", c0686h);
        do {
            long m1508a = m1508a(c0686h, 8192L);
            if (m1508a > 0) {
                return m1508a;
            }
            Inflater inflater = this.f2318c;
            if (inflater.finished() || inflater.needsDictionary()) {
                return -1L;
            }
        } while (!this.f2317b.m1513a());
        throw new EOFException("source exhausted prematurely");
    }
}
