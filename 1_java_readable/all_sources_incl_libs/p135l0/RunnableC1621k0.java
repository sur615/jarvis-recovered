package p135l0;

import android.view.animation.BaseInterpolator;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.google.crypto.tink.shaded.protobuf.C1275m;
import java.util.Arrays;
import java.util.WeakHashMap;
import p055P.AbstractC0521P;
import p086Y.InterpolatorC0918d;

/* renamed from: l0.k0 */
/* loaded from: classes.dex */
public final class RunnableC1621k0 implements Runnable {

    /* renamed from: b */
    public int f5786b;

    /* renamed from: c */
    public int f5787c;

    /* renamed from: d */
    public OverScroller f5788d;

    /* renamed from: e */
    public Interpolator f5789e;

    /* renamed from: f */
    public boolean f5790f;

    /* renamed from: g */
    public boolean f5791g;

    /* renamed from: h */
    public final /* synthetic */ RecyclerView f5792h;

    public RunnableC1621k0(RecyclerView recyclerView) {
        this.f5792h = recyclerView;
        InterpolatorC0918d interpolatorC0918d = RecyclerView.f3715I0;
        this.f5789e = interpolatorC0918d;
        this.f5790f = false;
        this.f5791g = false;
        this.f5788d = new OverScroller(recyclerView.getContext(), interpolatorC0918d);
    }

    /* renamed from: a */
    public final void m3668a(int i, int i3) {
        RecyclerView recyclerView = this.f5792h;
        recyclerView.setScrollState(2);
        this.f5787c = 0;
        this.f5786b = 0;
        Interpolator interpolator = this.f5789e;
        InterpolatorC0918d interpolatorC0918d = RecyclerView.f3715I0;
        if (interpolator != interpolatorC0918d) {
            this.f5789e = interpolatorC0918d;
            this.f5788d = new OverScroller(recyclerView.getContext(), interpolatorC0918d);
        }
        this.f5788d.fling(0, 0, i, i3, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
        m3669b();
    }

    /* renamed from: b */
    public final void m3669b() {
        if (this.f5790f) {
            this.f5791g = true;
            return;
        }
        RecyclerView recyclerView = this.f5792h;
        recyclerView.removeCallbacks(this);
        WeakHashMap weakHashMap = AbstractC0521P.f1916a;
        recyclerView.postOnAnimation(this);
    }

    /* renamed from: c */
    public final void m3670c(int i, int i3, int i4, BaseInterpolator baseInterpolator) {
        RecyclerView recyclerView = this.f5792h;
        if (i4 == Integer.MIN_VALUE) {
            int abs = Math.abs(i);
            int abs2 = Math.abs(i3);
            boolean z2 = abs > abs2;
            int width = z2 ? recyclerView.getWidth() : recyclerView.getHeight();
            if (!z2) {
                abs = abs2;
            }
            i4 = Math.min((int) (((abs / width) + 1.0f) * 300.0f), 2000);
        }
        int i5 = i4;
        Interpolator interpolator = baseInterpolator;
        if (baseInterpolator == null) {
            interpolator = RecyclerView.f3715I0;
        }
        if (this.f5789e != interpolator) {
            this.f5789e = interpolator;
            this.f5788d = new OverScroller(recyclerView.getContext(), interpolator);
        }
        this.f5787c = 0;
        this.f5786b = 0;
        recyclerView.setScrollState(2);
        this.f5788d.startScroll(0, 0, i, i3, i5);
        m3669b();
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i3;
        int i4;
        int i5;
        boolean awakenScrollBars;
        RecyclerView recyclerView = this.f5792h;
        if (recyclerView.f3767o == null) {
            recyclerView.removeCallbacks(this);
            this.f5788d.abortAnimation();
            return;
        }
        this.f5791g = false;
        this.f5790f = true;
        recyclerView.m2381p();
        OverScroller overScroller = this.f5788d;
        if (overScroller.computeScrollOffset()) {
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            int i6 = currX - this.f5786b;
            int i7 = currY - this.f5787c;
            this.f5786b = currX;
            this.f5787c = currY;
            int m2340o = RecyclerView.m2340o(i6, recyclerView.f3725I, recyclerView.f3727K, recyclerView.getWidth());
            int m2340o2 = RecyclerView.m2340o(i7, recyclerView.f3726J, recyclerView.f3728L, recyclerView.getHeight());
            int[] iArr = recyclerView.f3778t0;
            iArr[0] = 0;
            iArr[1] = 0;
            boolean m2386u = recyclerView.m2386u(m2340o, m2340o2, iArr, null, 1);
            int[] iArr2 = recyclerView.f3778t0;
            if (m2386u) {
                m2340o -= iArr2[0];
                m2340o2 -= iArr2[1];
            }
            if (recyclerView.getOverScrollMode() != 2) {
                recyclerView.m2380n(m2340o, m2340o2);
            }
            if (recyclerView.f3765n != null) {
                iArr2[0] = 0;
                iArr2[1] = 0;
                recyclerView.m2368d0(m2340o, m2340o2, iArr2);
                int i8 = iArr2[0];
                int i9 = iArr2[1];
                int i10 = m2340o - i8;
                int i11 = m2340o2 - i9;
                C1580F c1580f = recyclerView.f3767o.f5682e;
                if (c1580f != null && !c1580f.f5640d && c1580f.f5641e) {
                    int m3667b = recyclerView.f3754h0.m3667b();
                    if (m3667b == 0) {
                        c1580f.m3537i();
                    } else if (c1580f.f5637a >= m3667b) {
                        c1580f.f5637a = m3667b - 1;
                        c1580f.m3536g(i8, i9);
                    } else {
                        c1580f.m3536g(i8, i9);
                    }
                }
                i5 = i8;
                i = i10;
                i3 = i11;
                i4 = i9;
            } else {
                i = m2340o;
                i3 = m2340o2;
                i4 = 0;
                i5 = 0;
            }
            if (!recyclerView.f3771q.isEmpty()) {
                recyclerView.invalidate();
            }
            int[] iArr3 = recyclerView.f3778t0;
            iArr3[0] = 0;
            iArr3[1] = 0;
            int i12 = i4;
            recyclerView.m2387v(i5, i4, i, i3, null, 1, iArr3);
            int i13 = i - iArr2[0];
            int i14 = i3 - iArr2[1];
            if (i5 != 0 || i12 != 0) {
                recyclerView.m2388w(i5, i12);
            }
            awakenScrollBars = recyclerView.awakenScrollBars();
            if (!awakenScrollBars) {
                recyclerView.invalidate();
            }
            boolean z2 = overScroller.isFinished() || (((overScroller.getCurrX() == overScroller.getFinalX()) || i13 != 0) && ((overScroller.getCurrY() == overScroller.getFinalY()) || i14 != 0));
            C1580F c1580f2 = recyclerView.f3767o.f5682e;
            if ((c1580f2 == null || !c1580f2.f5640d) && z2) {
                if (recyclerView.getOverScrollMode() != 2) {
                    int currVelocity = (int) overScroller.getCurrVelocity();
                    int i15 = i13 < 0 ? -currVelocity : i13 > 0 ? currVelocity : 0;
                    if (i14 < 0) {
                        currVelocity = -currVelocity;
                    } else if (i14 <= 0) {
                        currVelocity = 0;
                    }
                    if (i15 < 0) {
                        recyclerView.m2390y();
                        if (recyclerView.f3725I.isFinished()) {
                            recyclerView.f3725I.onAbsorb(-i15);
                        }
                    } else if (i15 > 0) {
                        recyclerView.m2391z();
                        if (recyclerView.f3727K.isFinished()) {
                            recyclerView.f3727K.onAbsorb(i15);
                        }
                    }
                    if (currVelocity < 0) {
                        recyclerView.m2341A();
                        if (recyclerView.f3726J.isFinished()) {
                            recyclerView.f3726J.onAbsorb(-currVelocity);
                        }
                    } else if (currVelocity > 0) {
                        recyclerView.m2389x();
                        if (recyclerView.f3728L.isFinished()) {
                            recyclerView.f3728L.onAbsorb(currVelocity);
                        }
                    }
                    if (i15 != 0 || currVelocity != 0) {
                        WeakHashMap weakHashMap = AbstractC0521P.f1916a;
                        recyclerView.postInvalidateOnAnimation();
                    }
                }
                if (RecyclerView.f3713G0) {
                    C1275m c1275m = recyclerView.f3752g0;
                    int[] iArr4 = (int[]) c1275m.f4547d;
                    if (iArr4 != null) {
                        Arrays.fill(iArr4, -1);
                    }
                    c1275m.f4546c = 0;
                }
            } else {
                m3669b();
                RunnableC1646y runnableC1646y = recyclerView.f3750f0;
                if (runnableC1646y != null) {
                    runnableC1646y.m3715a(recyclerView, i5, i12);
                }
            }
        }
        C1580F c1580f3 = recyclerView.f3767o.f5682e;
        if (c1580f3 != null && c1580f3.f5640d) {
            c1580f3.m3536g(0, 0);
        }
        this.f5790f = false;
        if (!this.f5791g) {
            recyclerView.setScrollState(0);
            recyclerView.m2377j0(1);
        } else {
            recyclerView.removeCallbacks(this);
            WeakHashMap weakHashMap2 = AbstractC0521P.f1916a;
            recyclerView.postOnAnimation(this);
        }
    }
}
