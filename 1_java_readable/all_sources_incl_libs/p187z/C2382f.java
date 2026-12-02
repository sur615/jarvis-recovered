package p187z;

import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.sun.jna.Function;
import p168u.AbstractC2179e;
import p176w.AbstractC2246j;
import p176w.C2239c;
import p176w.C2240d;
import p176w.C2241e;
import p176w.C2243g;
import p179x.C2272b;

/* renamed from: z.f */
/* loaded from: classes.dex */
public final class C2382f {

    /* renamed from: a */
    public final ConstraintLayout f7918a;

    /* renamed from: b */
    public int f7919b;

    /* renamed from: c */
    public int f7920c;

    /* renamed from: d */
    public int f7921d;

    /* renamed from: e */
    public int f7922e;

    /* renamed from: f */
    public int f7923f;

    /* renamed from: g */
    public int f7924g;

    /* renamed from: h */
    public final /* synthetic */ ConstraintLayout f7925h;

    public C2382f(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2) {
        this.f7925h = constraintLayout;
        this.f7918a = constraintLayout2;
    }

    /* renamed from: a */
    public static boolean m4946a(int i, int i3, int i4) {
        if (i == i3) {
            return true;
        }
        int mode = View.MeasureSpec.getMode(i);
        View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size = View.MeasureSpec.getSize(i3);
        if (mode2 == 1073741824) {
            return (mode == Integer.MIN_VALUE || mode == 0) && i4 == size;
        }
        return false;
    }

    /* renamed from: b */
    public final void m4947b(C2240d c2240d, C2272b c2272b) {
        int makeMeasureSpec;
        int makeMeasureSpec2;
        int max;
        int i;
        int i3;
        boolean z2;
        int measuredWidth;
        int baseline;
        int i4;
        if (c2240d == null) {
            return;
        }
        if (c2240d.f7399g0 == 8) {
            c2272b.f7593e = 0;
            c2272b.f7594f = 0;
            c2272b.f7595g = 0;
            return;
        }
        if (c2240d.f7379T == null) {
            return;
        }
        int i5 = c2272b.f7589a;
        int i6 = c2272b.f7590b;
        int i7 = c2272b.f7591c;
        int i8 = c2272b.f7592d;
        int i9 = this.f7919b + this.f7920c;
        int i10 = this.f7921d;
        View view = c2240d.f7397f0;
        int m4564a = AbstractC2179e.m4564a(i5);
        C2239c c2239c = c2240d.f7370K;
        C2239c c2239c2 = c2240d.f7368I;
        if (m4564a == 0) {
            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i7, 1073741824);
        } else if (m4564a == 1) {
            makeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f7923f, i10, -2);
        } else if (m4564a == 2) {
            makeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f7923f, i10, -2);
            boolean z3 = c2240d.f7419r == 1;
            int i11 = c2272b.f7598j;
            if (i11 == 1 || i11 == 2) {
                boolean z4 = view.getMeasuredHeight() == c2240d.m4692k();
                if (c2272b.f7598j == 2 || !z3 || ((z3 && z4) || c2240d.mo4649A())) {
                    makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(c2240d.m4696q(), 1073741824);
                }
            }
        } else if (m4564a != 3) {
            makeMeasureSpec = 0;
        } else {
            int i12 = this.f7923f;
            int i13 = c2239c2 != null ? c2239c2.f7357g : 0;
            if (c2239c != null) {
                i13 += c2239c.f7357g;
            }
            makeMeasureSpec = ViewGroup.getChildMeasureSpec(i12, i10 + i13, -1);
        }
        int m4564a2 = AbstractC2179e.m4564a(i6);
        if (m4564a2 == 0) {
            makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i8, 1073741824);
        } else if (m4564a2 == 1) {
            makeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f7924g, i9, -2);
        } else if (m4564a2 == 2) {
            makeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f7924g, i9, -2);
            boolean z5 = c2240d.f7420s == 1;
            int i14 = c2272b.f7598j;
            if (i14 == 1 || i14 == 2) {
                boolean z6 = view.getMeasuredWidth() == c2240d.m4696q();
                if (c2272b.f7598j == 2 || !z5 || ((z5 && z6) || c2240d.mo4650B())) {
                    makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(c2240d.m4692k(), 1073741824);
                }
            }
        } else if (m4564a2 != 3) {
            makeMeasureSpec2 = 0;
        } else {
            int i15 = this.f7924g;
            int i16 = c2239c2 != null ? c2240d.f7369J.f7357g : 0;
            if (c2239c != null) {
                i16 += c2240d.f7371L.f7357g;
            }
            makeMeasureSpec2 = ViewGroup.getChildMeasureSpec(i15, i9 + i16, -1);
        }
        C2241e c2241e = (C2241e) c2240d.f7379T;
        ConstraintLayout constraintLayout = this.f7925h;
        if (c2241e != null && AbstractC2246j.m4727c(constraintLayout.f3483j, Function.MAX_NARGS) && view.getMeasuredWidth() == c2240d.m4696q() && view.getMeasuredWidth() < c2241e.m4696q() && view.getMeasuredHeight() == c2240d.m4692k() && view.getMeasuredHeight() < c2241e.m4692k() && view.getBaseline() == c2240d.f7387a0 && !c2240d.m4705z() && m4946a(c2240d.f7366G, makeMeasureSpec, c2240d.m4696q()) && m4946a(c2240d.f7367H, makeMeasureSpec2, c2240d.m4692k())) {
            c2272b.f7593e = c2240d.m4696q();
            c2272b.f7594f = c2240d.m4692k();
            c2272b.f7595g = c2240d.f7387a0;
            return;
        }
        boolean z7 = i5 == 3;
        boolean z8 = i6 == 3;
        boolean z9 = i6 == 4 || i6 == 1;
        boolean z10 = i5 == 4 || i5 == 1;
        boolean z11 = z7 && c2240d.f7382W > 0.0f;
        boolean z12 = z8 && c2240d.f7382W > 0.0f;
        if (view == null) {
            return;
        }
        C2381e c2381e = (C2381e) view.getLayoutParams();
        int i17 = c2272b.f7598j;
        if (i17 != 1 && i17 != 2 && z7 && c2240d.f7419r == 0 && z8 && c2240d.f7420s == 0) {
            z2 = false;
            measuredWidth = 0;
            i4 = -1;
            baseline = 0;
            max = 0;
        } else {
            if ((view instanceof AbstractC2396t) && (c2240d instanceof C2243g)) {
                ((AbstractC2396t) view).mo2148j((C2243g) c2240d, makeMeasureSpec, makeMeasureSpec2);
            } else {
                view.measure(makeMeasureSpec, makeMeasureSpec2);
            }
            c2240d.f7366G = makeMeasureSpec;
            c2240d.f7367H = makeMeasureSpec2;
            c2240d.f7398g = false;
            int measuredWidth2 = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int baseline2 = view.getBaseline();
            int i18 = c2240d.f7422u;
            int max2 = i18 > 0 ? Math.max(i18, measuredWidth2) : measuredWidth2;
            int i19 = c2240d.f7423v;
            if (i19 > 0) {
                max2 = Math.min(i19, max2);
            }
            int i20 = c2240d.f7425x;
            max = i20 > 0 ? Math.max(i20, measuredHeight) : measuredHeight;
            int i21 = makeMeasureSpec;
            int i22 = c2240d.f7426y;
            if (i22 > 0) {
                max = Math.min(i22, max);
            }
            if (!AbstractC2246j.m4727c(constraintLayout.f3483j, 1)) {
                if (z11 && z9) {
                    max2 = (int) ((max * c2240d.f7382W) + 0.5f);
                } else if (z12 && z10) {
                    max = (int) ((max2 / c2240d.f7382W) + 0.5f);
                }
            }
            if (measuredWidth2 == max2 && measuredHeight == max) {
                baseline = baseline2;
                measuredWidth = max2;
                z2 = false;
            } else {
                if (measuredWidth2 != max2) {
                    i = 1073741824;
                    i3 = View.MeasureSpec.makeMeasureSpec(max2, 1073741824);
                } else {
                    i = 1073741824;
                    i3 = i21;
                }
                if (measuredHeight != max) {
                    makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(max, i);
                }
                view.measure(i3, makeMeasureSpec2);
                c2240d.f7366G = i3;
                c2240d.f7367H = makeMeasureSpec2;
                z2 = false;
                c2240d.f7398g = false;
                measuredWidth = view.getMeasuredWidth();
                int measuredHeight2 = view.getMeasuredHeight();
                baseline = view.getBaseline();
                max = measuredHeight2;
            }
            i4 = -1;
        }
        boolean z13 = baseline != i4 ? true : z2;
        if (measuredWidth != c2272b.f7591c || max != c2272b.f7592d) {
            z2 = true;
        }
        c2272b.f7597i = z2;
        boolean z14 = c2381e.f7881c0 ? true : z13;
        if (z14 && baseline != -1 && c2240d.f7387a0 != baseline) {
            c2272b.f7597i = true;
        }
        c2272b.f7593e = measuredWidth;
        c2272b.f7594f = max;
        c2272b.f7596h = z14;
        c2272b.f7595g = baseline;
    }
}
