package p135l0;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: l0.F */
/* loaded from: classes.dex */
public class C1580F {

    /* renamed from: a */
    public int f5637a = -1;

    /* renamed from: b */
    public RecyclerView f5638b;

    /* renamed from: c */
    public AbstractC1595V f5639c;

    /* renamed from: d */
    public boolean f5640d;

    /* renamed from: e */
    public boolean f5641e;

    /* renamed from: f */
    public View f5642f;

    /* renamed from: g */
    public final C1611f0 f5643g;

    /* renamed from: h */
    public boolean f5644h;

    /* renamed from: i */
    public final LinearInterpolator f5645i;

    /* renamed from: j */
    public final DecelerateInterpolator f5646j;

    /* renamed from: k */
    public PointF f5647k;

    /* renamed from: l */
    public final DisplayMetrics f5648l;

    /* renamed from: m */
    public boolean f5649m;

    /* renamed from: n */
    public float f5650n;

    /* renamed from: o */
    public int f5651o;

    /* renamed from: p */
    public int f5652p;

    public C1580F(Context context) {
        C1611f0 c1611f0 = new C1611f0();
        c1611f0.f5745d = -1;
        c1611f0.f5747f = false;
        c1611f0.f5748g = 0;
        c1611f0.f5742a = 0;
        c1611f0.f5743b = 0;
        c1611f0.f5744c = Integer.MIN_VALUE;
        c1611f0.f5746e = null;
        this.f5643g = c1611f0;
        this.f5645i = new LinearInterpolator();
        this.f5646j = new DecelerateInterpolator();
        this.f5649m = false;
        this.f5651o = 0;
        this.f5652p = 0;
        this.f5648l = context.getResources().getDisplayMetrics();
    }

    /* renamed from: a */
    public static int m3535a(int i, int i3, int i4, int i5, int i6) {
        if (i6 == -1) {
            return i4 - i;
        }
        if (i6 != 0) {
            if (i6 == 1) {
                return i5 - i3;
            }
            throw new IllegalArgumentException("snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_");
        }
        int i7 = i4 - i;
        if (i7 > 0) {
            return i7;
        }
        int i8 = i5 - i3;
        if (i8 < 0) {
            return i8;
        }
        return 0;
    }

    /* renamed from: b */
    public int mo690b(View view, int i) {
        AbstractC1595V abstractC1595V = this.f5639c;
        if (abstractC1595V == null || !abstractC1595V.mo2316d()) {
            return 0;
        }
        C1596W c1596w = (C1596W) view.getLayoutParams();
        return m3535a((view.getLeft() - ((C1596W) view.getLayoutParams()).f5694b.left) - ((ViewGroup.MarginLayoutParams) c1596w).leftMargin, view.getRight() + ((C1596W) view.getLayoutParams()).f5694b.right + ((ViewGroup.MarginLayoutParams) c1596w).rightMargin, abstractC1595V.m3579E(), abstractC1595V.f5691n - abstractC1595V.m3580F(), i);
    }

    /* renamed from: c */
    public int mo691c(View view, int i) {
        AbstractC1595V abstractC1595V = this.f5639c;
        if (abstractC1595V == null || !abstractC1595V.mo2318e()) {
            return 0;
        }
        C1596W c1596w = (C1596W) view.getLayoutParams();
        return m3535a((view.getTop() - ((C1596W) view.getLayoutParams()).f5694b.top) - ((ViewGroup.MarginLayoutParams) c1596w).topMargin, view.getBottom() + ((C1596W) view.getLayoutParams()).f5694b.bottom + ((ViewGroup.MarginLayoutParams) c1596w).bottomMargin, abstractC1595V.m3581G(), abstractC1595V.f5692o - abstractC1595V.m3578D(), i);
    }

    /* renamed from: d */
    public float mo692d(DisplayMetrics displayMetrics) {
        return 25.0f / displayMetrics.densityDpi;
    }

    /* renamed from: e */
    public int mo693e(int i) {
        float abs = Math.abs(i);
        if (!this.f5649m) {
            this.f5650n = mo692d(this.f5648l);
            this.f5649m = true;
        }
        return (int) Math.ceil(abs * this.f5650n);
    }

    /* renamed from: f */
    public PointF mo694f(int i) {
        Object obj = this.f5639c;
        if (obj instanceof InterfaceC1613g0) {
            return ((InterfaceC1613g0) obj).mo2312a(i);
        }
        Log.w("RecyclerView", "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + InterfaceC1613g0.class.getCanonicalName());
        return null;
    }

    /* renamed from: g */
    public final void m3536g(int i, int i3) {
        PointF mo694f;
        RecyclerView recyclerView = this.f5638b;
        if (this.f5637a == -1 || recyclerView == null) {
            m3537i();
        }
        if (this.f5640d && this.f5642f == null && this.f5639c != null && (mo694f = mo694f(this.f5637a)) != null) {
            float f3 = mo694f.x;
            if (f3 != 0.0f || mo694f.y != 0.0f) {
                recyclerView.m2368d0((int) Math.signum(f3), (int) Math.signum(mo694f.y), null);
            }
        }
        this.f5640d = false;
        View view = this.f5642f;
        C1611f0 c1611f0 = this.f5643g;
        if (view != null) {
            this.f5638b.getClass();
            AbstractC1623l0 m2332L = RecyclerView.m2332L(view);
            if ((m2332L != null ? m2332L.m3672b() : -1) == this.f5637a) {
                View view2 = this.f5642f;
                C1615h0 c1615h0 = recyclerView.f3754h0;
                mo695h(view2, c1611f0);
                c1611f0.m3652a(recyclerView);
                m3537i();
            } else {
                Log.e("RecyclerView", "Passed over target position while smooth scrolling.");
                this.f5642f = null;
            }
        }
        if (this.f5641e) {
            C1615h0 c1615h02 = recyclerView.f3754h0;
            if (this.f5638b.f3767o.m3595v() == 0) {
                m3537i();
            } else {
                int i4 = this.f5651o;
                int i5 = i4 - i;
                if (i4 * i5 <= 0) {
                    i5 = 0;
                }
                this.f5651o = i5;
                int i6 = this.f5652p;
                int i7 = i6 - i3;
                if (i6 * i7 <= 0) {
                    i7 = 0;
                }
                this.f5652p = i7;
                if (i5 == 0 && i7 == 0) {
                    PointF mo694f2 = mo694f(this.f5637a);
                    if (mo694f2 != null) {
                        if (mo694f2.x != 0.0f || mo694f2.y != 0.0f) {
                            float f4 = mo694f2.y;
                            float sqrt = (float) Math.sqrt((f4 * f4) + (r10 * r10));
                            float f5 = mo694f2.x / sqrt;
                            mo694f2.x = f5;
                            float f6 = mo694f2.y / sqrt;
                            mo694f2.y = f6;
                            this.f5647k = mo694f2;
                            this.f5651o = (int) (f5 * 10000.0f);
                            this.f5652p = (int) (f6 * 10000.0f);
                            int mo693e = mo693e(10000);
                            LinearInterpolator linearInterpolator = this.f5645i;
                            c1611f0.f5742a = (int) (this.f5651o * 1.2f);
                            c1611f0.f5743b = (int) (this.f5652p * 1.2f);
                            c1611f0.f5744c = (int) (mo693e * 1.2f);
                            c1611f0.f5746e = linearInterpolator;
                            c1611f0.f5747f = true;
                        }
                    }
                    c1611f0.f5745d = this.f5637a;
                    m3537i();
                }
            }
            boolean z2 = c1611f0.f5745d >= 0;
            c1611f0.m3652a(recyclerView);
            if (z2 && this.f5641e) {
                this.f5640d = true;
                recyclerView.f3748e0.m3669b();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001e  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo695h(View view, C1611f0 c1611f0) {
        int i;
        PointF pointF;
        int ceil;
        PointF pointF2 = this.f5647k;
        int i3 = 0;
        if (pointF2 != null) {
            float f3 = pointF2.x;
            if (f3 != 0.0f) {
                i = f3 > 0.0f ? 1 : -1;
                int mo690b = mo690b(view, i);
                pointF = this.f5647k;
                if (pointF != null) {
                    float f4 = pointF.y;
                    if (f4 != 0.0f) {
                        i3 = f4 > 0.0f ? 1 : -1;
                    }
                }
                int mo691c = mo691c(view, i3);
                ceil = (int) Math.ceil(mo693e((int) Math.sqrt((mo691c * mo691c) + (mo690b * mo690b))) / 0.3356d);
                if (ceil <= 0) {
                    DecelerateInterpolator decelerateInterpolator = this.f5646j;
                    c1611f0.f5742a = -mo690b;
                    c1611f0.f5743b = -mo691c;
                    c1611f0.f5744c = ceil;
                    c1611f0.f5746e = decelerateInterpolator;
                    c1611f0.f5747f = true;
                    return;
                }
                return;
            }
        }
        i = 0;
        int mo690b2 = mo690b(view, i);
        pointF = this.f5647k;
        if (pointF != null) {
        }
        int mo691c2 = mo691c(view, i3);
        ceil = (int) Math.ceil(mo693e((int) Math.sqrt((mo691c2 * mo691c2) + (mo690b2 * mo690b2))) / 0.3356d);
        if (ceil <= 0) {
        }
    }

    /* renamed from: i */
    public final void m3537i() {
        if (this.f5641e) {
            this.f5641e = false;
            this.f5652p = 0;
            this.f5651o = 0;
            this.f5647k = null;
            this.f5638b.f3754h0.f5758a = -1;
            this.f5642f = null;
            this.f5637a = -1;
            this.f5640d = false;
            AbstractC1595V abstractC1595V = this.f5639c;
            if (abstractC1595V.f5682e == this) {
                abstractC1595V.f5682e = null;
            }
            this.f5639c = null;
            this.f5638b = null;
        }
    }
}
