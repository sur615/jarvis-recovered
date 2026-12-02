package com.google.android.material.carousel;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.carousel.CarouselLayoutManager;
import com.jarvis.assistant.R;
import p010C1.AbstractC0087a;
import p012D.RunnableC0140a;
import p029H0.C0274b;
import p029H0.C0275c;
import p029H0.C0276d;
import p029H0.C0278f;
import p135l0.AbstractC1595V;
import p135l0.C1596W;
import p135l0.C1603b0;
import p135l0.C1615h0;
import p135l0.InterfaceC1613g0;
import p188z0.AbstractC2397a;

/* loaded from: classes.dex */
public class CarouselLayoutManager extends AbstractC1595V implements InterfaceC1613g0 {

    /* renamed from: p */
    public final C0278f f4153p;

    /* renamed from: q */
    public C0276d f4154q;

    /* renamed from: r */
    public final View.OnLayoutChangeListener f4155r;

    public CarouselLayoutManager() {
        C0278f c0278f = new C0278f();
        new C0275c();
        this.f4155r = new View.OnLayoutChangeListener() { // from class: H0.a
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                CarouselLayoutManager carouselLayoutManager = CarouselLayoutManager.this;
                carouselLayoutManager.getClass();
                if (i == i6 && i3 == i7 && i4 == i8 && i5 == i9) {
                    return;
                }
                view.post(new RunnableC0140a(1, carouselLayoutManager));
            }
        };
        this.f4153p = c0278f;
        m3589n0();
        m2589E0(0);
    }

    /* renamed from: C0 */
    public final boolean m2587C0() {
        return this.f4154q.f983a == 0;
    }

    /* renamed from: D0 */
    public final boolean m2588D0() {
        return m2587C0() && m3577C() == 1;
    }

    /* renamed from: E0 */
    public final void m2589E0(int i) {
        C0276d c0276d;
        if (i != 0 && i != 1) {
            throw new IllegalArgumentException(AbstractC0087a.m237j(i, "invalid orientation:"));
        }
        mo2315c(null);
        C0276d c0276d2 = this.f4154q;
        if (c0276d2 == null || i != c0276d2.f983a) {
            if (i == 0) {
                c0276d = new C0276d(this, 1);
            } else {
                if (i != 1) {
                    throw new IllegalArgumentException("invalid orientation");
                }
                c0276d = new C0276d(this, 0);
            }
            this.f4154q = c0276d;
            m3589n0();
        }
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: L */
    public final boolean mo2297L() {
        return true;
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: R */
    public final void mo2590R(RecyclerView recyclerView) {
        C0278f c0278f = this.f4153p;
        Context context = recyclerView.getContext();
        float f3 = c0278f.f986a;
        if (f3 <= 0.0f) {
            f3 = context.getResources().getDimension(R.dimen.m3_carousel_small_item_size_min);
        }
        c0278f.f986a = f3;
        float f4 = c0278f.f987b;
        if (f4 <= 0.0f) {
            f4 = context.getResources().getDimension(R.dimen.m3_carousel_small_item_size_max);
        }
        c0278f.f987b = f4;
        m3589n0();
        recyclerView.addOnLayoutChangeListener(this.f4155r);
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: S */
    public final void mo2304S(RecyclerView recyclerView) {
        recyclerView.removeOnLayoutChangeListener(this.f4155r);
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x003a, code lost:
    
        if (r7 == 1) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0043, code lost:
    
        if (m2588D0() != false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0046, code lost:
    
        if (r7 == 1) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x004f, code lost:
    
        if (m2588D0() != false) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0056 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0057  */
    @Override // p135l0.AbstractC1595V
    /* renamed from: T */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View mo2255T(View view, int i, C1603b0 c1603b0, C1615h0 c1615h0) {
        char c3;
        if (m3595v() == 0) {
            return null;
        }
        int i3 = this.f4154q.f983a;
        if (i != 1) {
            if (i != 2) {
                if (i == 17) {
                    if (i3 == 0) {
                    }
                    c3 = 0;
                } else if (i != 33) {
                    if (i != 66) {
                        if (i != 130) {
                            Log.d("CarouselLayoutManager", "Unknown focus request:" + i);
                        }
                        c3 = 0;
                    } else {
                        if (i3 == 0) {
                        }
                        c3 = 0;
                    }
                }
                if (c3 == 0) {
                    return null;
                }
                if (c3 == 65535) {
                    if (AbstractC1595V.m3568H(view) == 0) {
                        return null;
                    }
                    int m3568H = AbstractC1595V.m3568H(m3593u(0)) - 1;
                    if (m3568H < 0 || m3568H >= m3576B()) {
                        return m3593u(m2588D0() ? m3595v() - 1 : 0);
                    }
                    this.f4154q.m697a();
                    throw null;
                }
                if (AbstractC1595V.m3568H(view) == m3576B() - 1) {
                    return null;
                }
                int m3568H2 = AbstractC1595V.m3568H(m3593u(m3595v() - 1)) + 1;
                if (m3568H2 < 0 || m3568H2 >= m3576B()) {
                    return m3593u(m2588D0() ? 0 : m3595v() - 1);
                }
                this.f4154q.m697a();
                throw null;
            }
            c3 = 1;
            if (c3 == 0) {
            }
        }
        c3 = 65535;
        if (c3 == 0) {
        }
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: U */
    public final void mo2307U(AccessibilityEvent accessibilityEvent) {
        super.mo2307U(accessibilityEvent);
        if (m3595v() > 0) {
            accessibilityEvent.setFromIndex(AbstractC1595V.m3568H(m3593u(0)));
            accessibilityEvent.setToIndex(AbstractC1595V.m3568H(m3593u(m3595v() - 1)));
        }
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: Y */
    public final void mo2260Y(int i, int i3) {
        m3576B();
    }

    @Override // p135l0.InterfaceC1613g0
    /* renamed from: a */
    public final PointF mo2312a(int i) {
        return null;
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: b0 */
    public final void mo2263b0(int i, int i3) {
        m3576B();
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: d */
    public final boolean mo2316d() {
        return m2587C0();
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: d0 */
    public final void mo2266d0(C1603b0 c1603b0, C1615h0 c1615h0) {
        if (c1615h0.m3667b() > 0) {
            if ((m2587C0() ? this.f5691n : this.f5692o) > 0.0f) {
                m2588D0();
                View view = c1603b0.m3631k(0, Long.MAX_VALUE).f5799a;
                throw new IllegalStateException("All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup.");
            }
        }
        m3585i0(c1603b0);
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: e */
    public final boolean mo2318e() {
        return !m2587C0();
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: e0 */
    public final void mo2267e0(C1615h0 c1615h0) {
        if (m3595v() == 0) {
            return;
        }
        AbstractC1595V.m3568H(m3593u(0));
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: j */
    public final int mo2325j(C1615h0 c1615h0) {
        m3595v();
        return 0;
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: k */
    public final int mo2273k(C1615h0 c1615h0) {
        return 0;
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: l */
    public final int mo2275l(C1615h0 c1615h0) {
        return 0;
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: m */
    public final int mo2326m(C1615h0 c1615h0) {
        m3595v();
        return 0;
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: m0 */
    public final boolean mo2591m0(RecyclerView recyclerView, View view, Rect rect, boolean z2, boolean z3) {
        return false;
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: n */
    public final int mo2278n(C1615h0 c1615h0) {
        return 0;
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: o */
    public final int mo2280o(C1615h0 c1615h0) {
        return 0;
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: o0 */
    public final int mo2281o0(int i, C1603b0 c1603b0, C1615h0 c1615h0) {
        if (!m2587C0() || m3595v() == 0 || i == 0) {
            return 0;
        }
        View view = c1603b0.m3631k(0, Long.MAX_VALUE).f5799a;
        throw new IllegalStateException("All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup.");
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: p0 */
    public final void mo2327p0(int i) {
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: q0 */
    public final int mo2283q0(int i, C1603b0 c1603b0, C1615h0 c1615h0) {
        if (!mo2318e() || m3595v() == 0 || i == 0) {
            return 0;
        }
        View view = c1603b0.m3631k(0, Long.MAX_VALUE).f5799a;
        throw new IllegalStateException("All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup.");
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: r */
    public final C1596W mo2284r() {
        return new C1596W(-2, -2);
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: y */
    public final void mo2592y(View view, Rect rect) {
        super.mo2592y(view, rect);
        rect.centerY();
        if (m2587C0()) {
            rect.centerX();
        }
        throw null;
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: z0 */
    public final void mo2330z0(RecyclerView recyclerView, int i) {
        C0274b c0274b = new C0274b(this, recyclerView.getContext(), 0);
        c0274b.f5637a = i;
        m3575A0(c0274b);
    }

    @SuppressLint({"UnknownNullness"})
    public CarouselLayoutManager(Context context, AttributeSet attributeSet, int i, int i3) {
        new C0275c();
        this.f4155r = new View.OnLayoutChangeListener() { // from class: H0.a
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i4, int i32, int i42, int i5, int i6, int i7, int i8, int i9) {
                CarouselLayoutManager carouselLayoutManager = CarouselLayoutManager.this;
                carouselLayoutManager.getClass();
                if (i4 == i6 && i32 == i7 && i42 == i8 && i5 == i9) {
                    return;
                }
                view.post(new RunnableC0140a(1, carouselLayoutManager));
            }
        };
        this.f4153p = new C0278f();
        m3589n0();
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC2397a.f8072c);
            obtainStyledAttributes.getInt(0, 0);
            m3589n0();
            m2589E0(obtainStyledAttributes.getInt(0, 0));
            obtainStyledAttributes.recycle();
        }
    }
}
