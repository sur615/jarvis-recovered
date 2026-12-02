package p077V;

import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.widget.ListView;
import java.util.WeakHashMap;
import p017E0.RunnableC0181h;
import p055P.AbstractC0521P;
import p141n.C1855r0;

/* renamed from: V.g */
/* loaded from: classes.dex */
public final class ViewOnTouchListenerC0782g implements View.OnTouchListener {

    /* renamed from: s */
    public static final int f2579s = ViewConfiguration.getTapTimeout();

    /* renamed from: b */
    public final C0776a f2580b;

    /* renamed from: c */
    public final AccelerateInterpolator f2581c;

    /* renamed from: d */
    public final ListView f2582d;

    /* renamed from: e */
    public RunnableC0181h f2583e;

    /* renamed from: f */
    public final float[] f2584f;

    /* renamed from: g */
    public final float[] f2585g;

    /* renamed from: h */
    public final int f2586h;

    /* renamed from: i */
    public final int f2587i;

    /* renamed from: j */
    public final float[] f2588j;

    /* renamed from: k */
    public final float[] f2589k;

    /* renamed from: l */
    public final float[] f2590l;

    /* renamed from: m */
    public boolean f2591m;

    /* renamed from: n */
    public boolean f2592n;

    /* renamed from: o */
    public boolean f2593o;

    /* renamed from: p */
    public boolean f2594p;

    /* renamed from: q */
    public boolean f2595q;

    /* renamed from: r */
    public final C1855r0 f2596r;

    public ViewOnTouchListenerC0782g(C1855r0 c1855r0) {
        C0776a c0776a = new C0776a();
        c0776a.f2574e = Long.MIN_VALUE;
        c0776a.f2576g = -1L;
        c0776a.f2575f = 0L;
        this.f2580b = c0776a;
        this.f2581c = new AccelerateInterpolator();
        float[] fArr = {0.0f, 0.0f};
        this.f2584f = fArr;
        float[] fArr2 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f2585g = fArr2;
        float[] fArr3 = {0.0f, 0.0f};
        this.f2588j = fArr3;
        float[] fArr4 = {0.0f, 0.0f};
        this.f2589k = fArr4;
        float[] fArr5 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f2590l = fArr5;
        this.f2582d = c1855r0;
        float f3 = Resources.getSystem().getDisplayMetrics().density;
        float f4 = ((int) ((1575.0f * f3) + 0.5f)) / 1000.0f;
        fArr5[0] = f4;
        fArr5[1] = f4;
        float f5 = ((int) ((f3 * 315.0f) + 0.5f)) / 1000.0f;
        fArr4[0] = f5;
        fArr4[1] = f5;
        this.f2586h = 1;
        fArr2[0] = Float.MAX_VALUE;
        fArr2[1] = Float.MAX_VALUE;
        fArr[0] = 0.2f;
        fArr[1] = 0.2f;
        fArr3[0] = 0.001f;
        fArr3[1] = 0.001f;
        this.f2587i = f2579s;
        c0776a.f2570a = 500;
        c0776a.f2571b = 500;
        this.f2596r = c1855r0;
    }

    /* renamed from: b */
    public static float m1680b(float f3, float f4, float f5) {
        return f3 > f5 ? f5 : f3 < f4 ? f4 : f3;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x003b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003c  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final float m1681a(int i, float f3, float f4, float f5) {
        float f6;
        float interpolation;
        float m1680b = m1680b(this.f2584f[i] * f4, 0.0f, this.f2585g[i]);
        float m1682c = m1682c(f4 - f3, m1680b) - m1682c(f3, m1680b);
        AccelerateInterpolator accelerateInterpolator = this.f2581c;
        if (m1682c < 0.0f) {
            interpolation = -accelerateInterpolator.getInterpolation(-m1682c);
        } else {
            if (m1682c <= 0.0f) {
                f6 = 0.0f;
                if (f6 != 0.0f) {
                    return 0.0f;
                }
                float f7 = this.f2588j[i];
                float f8 = this.f2589k[i];
                float f9 = this.f2590l[i];
                float f10 = f7 * f5;
                return f6 > 0.0f ? m1680b(f6 * f10, f8, f9) : -m1680b((-f6) * f10, f8, f9);
            }
            interpolation = accelerateInterpolator.getInterpolation(m1682c);
        }
        f6 = m1680b(interpolation, -1.0f, 1.0f);
        if (f6 != 0.0f) {
        }
    }

    /* renamed from: c */
    public final float m1682c(float f3, float f4) {
        if (f4 == 0.0f) {
            return 0.0f;
        }
        int i = this.f2586h;
        if (i == 0 || i == 1) {
            if (f3 < f4) {
                if (f3 >= 0.0f) {
                    return 1.0f - (f3 / f4);
                }
                if (this.f2594p && i == 1) {
                    return 1.0f;
                }
            }
        } else if (i == 2 && f3 < 0.0f) {
            return f3 / (-f4);
        }
        return 0.0f;
    }

    /* renamed from: d */
    public final void m1683d() {
        int i = 0;
        if (this.f2592n) {
            this.f2594p = false;
            return;
        }
        C0776a c0776a = this.f2580b;
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        int i3 = (int) (currentAnimationTimeMillis - c0776a.f2574e);
        int i4 = c0776a.f2571b;
        if (i3 > i4) {
            i = i4;
        } else if (i3 >= 0) {
            i = i3;
        }
        c0776a.f2578i = i;
        c0776a.f2577h = c0776a.m1666a(currentAnimationTimeMillis);
        c0776a.f2576g = currentAnimationTimeMillis;
    }

    /* renamed from: e */
    public final boolean m1684e() {
        C1855r0 c1855r0;
        int count;
        C0776a c0776a = this.f2580b;
        float f3 = c0776a.f2573d;
        int abs = (int) (f3 / Math.abs(f3));
        Math.abs(c0776a.f2572c);
        if (abs == 0 || (count = (c1855r0 = this.f2596r).getCount()) == 0) {
            return false;
        }
        int childCount = c1855r0.getChildCount();
        int firstVisiblePosition = c1855r0.getFirstVisiblePosition();
        int i = firstVisiblePosition + childCount;
        if (abs > 0) {
            if (i >= count && c1855r0.getChildAt(childCount - 1).getBottom() <= c1855r0.getHeight()) {
                return false;
            }
        } else {
            if (abs >= 0) {
                return false;
            }
            if (firstVisiblePosition <= 0 && c1855r0.getChildAt(0).getTop() >= 0) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0013, code lost:
    
        if (r1 != 3) goto L28;
     */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int i;
        int i3 = 2;
        if (!this.f2595q) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                }
            }
            m1683d();
            return false;
        }
        this.f2593o = true;
        this.f2591m = false;
        float x3 = motionEvent.getX();
        float width = view.getWidth();
        ListView listView = this.f2582d;
        float m1681a = m1681a(0, x3, width, listView.getWidth());
        float m1681a2 = m1681a(1, motionEvent.getY(), view.getHeight(), listView.getHeight());
        C0776a c0776a = this.f2580b;
        c0776a.f2572c = m1681a;
        c0776a.f2573d = m1681a2;
        if (!this.f2594p && m1684e()) {
            if (this.f2583e == null) {
                this.f2583e = new RunnableC0181h(i3, this);
            }
            this.f2594p = true;
            this.f2592n = true;
            if (this.f2591m || (i = this.f2587i) <= 0) {
                this.f2583e.run();
            } else {
                RunnableC0181h runnableC0181h = this.f2583e;
                long j = i;
                WeakHashMap weakHashMap = AbstractC0521P.f1916a;
                listView.postOnAnimationDelayed(runnableC0181h, j);
            }
            this.f2591m = true;
        }
        return false;
    }
}
