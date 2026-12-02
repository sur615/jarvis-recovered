package p135l0;

import android.os.Trace;
import androidx.recyclerview.widget.RecyclerView;
import com.google.crypto.tink.shaded.protobuf.C1275m;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.TimeUnit;
import p004B.C0039i;
import p041L.AbstractC0427j;

/* renamed from: l0.y */
/* loaded from: classes.dex */
public final class RunnableC1646y implements Runnable {

    /* renamed from: f */
    public static final ThreadLocal f5945f = new ThreadLocal();

    /* renamed from: g */
    public static final C0039i f5946g = new C0039i(5);

    /* renamed from: b */
    public ArrayList f5947b;

    /* renamed from: c */
    public long f5948c;

    /* renamed from: d */
    public long f5949d;

    /* renamed from: e */
    public ArrayList f5950e;

    /* renamed from: c */
    public static AbstractC1623l0 m3714c(RecyclerView recyclerView, int i, long j) {
        int m3663h = recyclerView.f3751g.m3663h();
        for (int i3 = 0; i3 < m3663h; i3++) {
            AbstractC1623l0 m2332L = RecyclerView.m2332L(recyclerView.f3751g.m3662g(i3));
            if (m2332L.f5801c == i && !m2332L.m3677g()) {
                return null;
            }
        }
        C1603b0 c1603b0 = recyclerView.f3745d;
        try {
            recyclerView.m2357S();
            AbstractC1623l0 m3631k = c1603b0.m3631k(i, j);
            if (m3631k != null) {
                if (!m3631k.m3676f() || m3631k.m3677g()) {
                    c1603b0.m3621a(m3631k, false);
                } else {
                    c1603b0.m3628h(m3631k.f5799a);
                }
            }
            recyclerView.m2358T(false);
            return m3631k;
        } catch (Throwable th) {
            recyclerView.m2358T(false);
            throw th;
        }
    }

    /* renamed from: a */
    public final void m3715a(RecyclerView recyclerView, int i, int i3) {
        if (recyclerView.f3777t) {
            if (RecyclerView.f3707A0 && !this.f5947b.contains(recyclerView)) {
                throw new IllegalStateException("attempting to post unregistered view!");
            }
            if (this.f5948c == 0) {
                this.f5948c = recyclerView.getNanoTime();
                recyclerView.post(this);
            }
        }
        C1275m c1275m = recyclerView.f3752g0;
        c1275m.f4544a = i;
        c1275m.f4545b = i3;
    }

    /* renamed from: b */
    public final void m3716b(long j) {
        C1645x c1645x;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        C1645x c1645x2;
        ArrayList arrayList = this.f5947b;
        int size = arrayList.size();
        int i = 0;
        for (int i3 = 0; i3 < size; i3++) {
            RecyclerView recyclerView3 = (RecyclerView) arrayList.get(i3);
            if (recyclerView3.getWindowVisibility() == 0) {
                C1275m c1275m = recyclerView3.f3752g0;
                c1275m.m2875b(recyclerView3, false);
                i += c1275m.f4546c;
            }
        }
        ArrayList arrayList2 = this.f5950e;
        arrayList2.ensureCapacity(i);
        int i4 = 0;
        for (int i5 = 0; i5 < size; i5++) {
            RecyclerView recyclerView4 = (RecyclerView) arrayList.get(i5);
            if (recyclerView4.getWindowVisibility() == 0) {
                C1275m c1275m2 = recyclerView4.f3752g0;
                int abs = Math.abs(c1275m2.f4545b) + Math.abs(c1275m2.f4544a);
                for (int i6 = 0; i6 < c1275m2.f4546c * 2; i6 += 2) {
                    if (i4 >= arrayList2.size()) {
                        c1645x2 = new C1645x();
                        arrayList2.add(c1645x2);
                    } else {
                        c1645x2 = (C1645x) arrayList2.get(i4);
                    }
                    int[] iArr = (int[]) c1275m2.f4547d;
                    int i7 = iArr[i6 + 1];
                    c1645x2.f5940a = i7 <= abs;
                    c1645x2.f5941b = abs;
                    c1645x2.f5942c = i7;
                    c1645x2.f5943d = recyclerView4;
                    c1645x2.f5944e = iArr[i6];
                    i4++;
                }
            }
        }
        Collections.sort(arrayList2, f5946g);
        for (int i8 = 0; i8 < arrayList2.size() && (recyclerView = (c1645x = (C1645x) arrayList2.get(i8)).f5943d) != null; i8++) {
            AbstractC1623l0 m3714c = m3714c(recyclerView, c1645x.f5944e, c1645x.f5940a ? Long.MAX_VALUE : j);
            if (m3714c != null && m3714c.f5800b != null && m3714c.m3676f() && !m3714c.m3677g() && (recyclerView2 = (RecyclerView) m3714c.f5800b.get()) != null) {
                if (recyclerView2.f3720D && recyclerView2.f3751g.m3663h() != 0) {
                    AbstractC1591Q abstractC1591Q = recyclerView2.f3729M;
                    if (abstractC1591Q != null) {
                        abstractC1591Q.mo3561e();
                    }
                    AbstractC1595V abstractC1595V = recyclerView2.f3767o;
                    C1603b0 c1603b0 = recyclerView2.f3745d;
                    if (abstractC1595V != null) {
                        abstractC1595V.m3585i0(c1603b0);
                        recyclerView2.f3767o.m3586j0(c1603b0);
                    }
                    c1603b0.f5714a.clear();
                    c1603b0.m3626f();
                }
                C1275m c1275m3 = recyclerView2.f3752g0;
                c1275m3.m2875b(recyclerView2, true);
                if (c1275m3.f4546c != 0) {
                    try {
                        int i9 = AbstractC0427j.f1498a;
                        Trace.beginSection("RV Nested Prefetch");
                        C1615h0 c1615h0 = recyclerView2.f3754h0;
                        AbstractC1587M abstractC1587M = recyclerView2.f3765n;
                        c1615h0.f5761d = 1;
                        c1615h0.f5762e = abstractC1587M.mo2621a();
                        c1615h0.f5764g = false;
                        c1615h0.f5765h = false;
                        c1615h0.f5766i = false;
                        for (int i10 = 0; i10 < c1275m3.f4546c * 2; i10 += 2) {
                            m3714c(recyclerView2, ((int[]) c1275m3.f4547d)[i10], j);
                        }
                        Trace.endSection();
                        c1645x.f5940a = false;
                        c1645x.f5941b = 0;
                        c1645x.f5942c = 0;
                        c1645x.f5943d = null;
                        c1645x.f5944e = 0;
                    } catch (Throwable th) {
                        int i11 = AbstractC0427j.f1498a;
                        Trace.endSection();
                        throw th;
                    }
                }
            }
            c1645x.f5940a = false;
            c1645x.f5941b = 0;
            c1645x.f5942c = 0;
            c1645x.f5943d = null;
            c1645x.f5944e = 0;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            int i = AbstractC0427j.f1498a;
            Trace.beginSection("RV Prefetch");
            ArrayList arrayList = this.f5947b;
            if (arrayList.isEmpty()) {
                this.f5948c = 0L;
                Trace.endSection();
                return;
            }
            int size = arrayList.size();
            long j = 0;
            for (int i3 = 0; i3 < size; i3++) {
                RecyclerView recyclerView = (RecyclerView) arrayList.get(i3);
                if (recyclerView.getWindowVisibility() == 0) {
                    j = Math.max(recyclerView.getDrawingTime(), j);
                }
            }
            if (j == 0) {
                this.f5948c = 0L;
                Trace.endSection();
            } else {
                m3716b(TimeUnit.MILLISECONDS.toNanos(j) + this.f5949d);
                this.f5948c = 0L;
                Trace.endSection();
            }
        } catch (Throwable th) {
            this.f5948c = 0L;
            int i4 = AbstractC0427j.f1498a;
            Trace.endSection();
            throw th;
        }
    }
}
