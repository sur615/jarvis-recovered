package p135l0;

import androidx.recyclerview.widget.RecyclerView;

/* renamed from: l0.u */
/* loaded from: classes.dex */
public final class C1640u extends AbstractC1598Y {

    /* renamed from: a */
    public final /* synthetic */ C1644w f5898a;

    public C1640u(C1644w c1644w) {
        this.f5898a = c1644w;
    }

    @Override // p135l0.AbstractC1598Y
    /* renamed from: b */
    public final void mo2604b(RecyclerView recyclerView, int i, int i3) {
        int computeHorizontalScrollOffset = recyclerView.computeHorizontalScrollOffset();
        int computeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
        C1644w c1644w = this.f5898a;
        int computeVerticalScrollRange = c1644w.f5932s.computeVerticalScrollRange();
        int i4 = c1644w.f5931r;
        int i5 = computeVerticalScrollRange - i4;
        int i6 = c1644w.f5914a;
        c1644w.f5933t = i5 > 0 && i4 >= i6;
        int computeHorizontalScrollRange = c1644w.f5932s.computeHorizontalScrollRange();
        int i7 = c1644w.f5930q;
        boolean z2 = computeHorizontalScrollRange - i7 > 0 && i7 >= i6;
        c1644w.f5934u = z2;
        boolean z3 = c1644w.f5933t;
        if (!z3 && !z2) {
            if (c1644w.f5935v != 0) {
                c1644w.m3712f(0);
                return;
            }
            return;
        }
        if (z3) {
            float f3 = i4;
            c1644w.f5925l = (int) ((((f3 / 2.0f) + computeVerticalScrollOffset) * f3) / computeVerticalScrollRange);
            c1644w.f5924k = Math.min(i4, (i4 * i4) / computeVerticalScrollRange);
        }
        if (c1644w.f5934u) {
            float f4 = computeHorizontalScrollOffset;
            float f5 = i7;
            c1644w.f5928o = (int) ((((f5 / 2.0f) + f4) * f5) / computeHorizontalScrollRange);
            c1644w.f5927n = Math.min(i7, (i7 * i7) / computeHorizontalScrollRange);
        }
        int i8 = c1644w.f5935v;
        if (i8 == 0 || i8 == 1) {
            c1644w.m3712f(1);
        }
    }
}
