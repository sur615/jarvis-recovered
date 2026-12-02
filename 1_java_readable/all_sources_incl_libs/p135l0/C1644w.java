package p135l0;

import android.R;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p017E0.C0175b;
import p017E0.RunnableC0181h;
import p055P.AbstractC0521P;

/* renamed from: l0.w */
/* loaded from: classes.dex */
public final class C1644w extends AbstractC1592S {

    /* renamed from: C */
    public static final int[] f5910C = {R.attr.state_pressed};

    /* renamed from: D */
    public static final int[] f5911D = new int[0];

    /* renamed from: A */
    public int f5912A;

    /* renamed from: B */
    public final RunnableC0181h f5913B;

    /* renamed from: a */
    public final int f5914a;

    /* renamed from: b */
    public final int f5915b;

    /* renamed from: c */
    public final StateListDrawable f5916c;

    /* renamed from: d */
    public final Drawable f5917d;

    /* renamed from: e */
    public final int f5918e;

    /* renamed from: f */
    public final int f5919f;

    /* renamed from: g */
    public final StateListDrawable f5920g;

    /* renamed from: h */
    public final Drawable f5921h;

    /* renamed from: i */
    public final int f5922i;

    /* renamed from: j */
    public final int f5923j;

    /* renamed from: k */
    public int f5924k;

    /* renamed from: l */
    public int f5925l;

    /* renamed from: m */
    public float f5926m;

    /* renamed from: n */
    public int f5927n;

    /* renamed from: o */
    public int f5928o;

    /* renamed from: p */
    public float f5929p;

    /* renamed from: s */
    public final RecyclerView f5932s;

    /* renamed from: z */
    public final ValueAnimator f5939z;

    /* renamed from: q */
    public int f5930q = 0;

    /* renamed from: r */
    public int f5931r = 0;

    /* renamed from: t */
    public boolean f5933t = false;

    /* renamed from: u */
    public boolean f5934u = false;

    /* renamed from: v */
    public int f5935v = 0;

    /* renamed from: w */
    public int f5936w = 0;

    /* renamed from: x */
    public final int[] f5937x = new int[2];

    /* renamed from: y */
    public final int[] f5938y = new int[2];

    public C1644w(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i, int i3, int i4) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f5939z = ofFloat;
        this.f5912A = 0;
        RunnableC0181h runnableC0181h = new RunnableC0181h(8, this);
        this.f5913B = runnableC0181h;
        C1640u c1640u = new C1640u(this);
        this.f5916c = stateListDrawable;
        this.f5917d = drawable;
        this.f5920g = stateListDrawable2;
        this.f5921h = drawable2;
        this.f5918e = Math.max(i, stateListDrawable.getIntrinsicWidth());
        this.f5919f = Math.max(i, drawable.getIntrinsicWidth());
        this.f5922i = Math.max(i, stateListDrawable2.getIntrinsicWidth());
        this.f5923j = Math.max(i, drawable2.getIntrinsicWidth());
        this.f5914a = i3;
        this.f5915b = i4;
        stateListDrawable.setAlpha(255);
        drawable.setAlpha(255);
        ofFloat.addListener(new C1642v(this));
        ofFloat.addUpdateListener(new C0175b(2, this));
        RecyclerView recyclerView2 = this.f5932s;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            AbstractC1595V abstractC1595V = recyclerView2.f3767o;
            if (abstractC1595V != null) {
                abstractC1595V.mo2315c("Cannot remove item decoration during a scroll  or layout");
            }
            ArrayList arrayList = recyclerView2.f3771q;
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                recyclerView2.setWillNotDraw(recyclerView2.getOverScrollMode() == 2);
            }
            recyclerView2.m2355Q();
            recyclerView2.requestLayout();
            RecyclerView recyclerView3 = this.f5932s;
            recyclerView3.f3773r.remove(this);
            if (recyclerView3.f3775s == this) {
                recyclerView3.f3775s = null;
            }
            ArrayList arrayList2 = this.f5932s.f3758j0;
            if (arrayList2 != null) {
                arrayList2.remove(c1640u);
            }
            this.f5932s.removeCallbacks(runnableC0181h);
        }
        this.f5932s = recyclerView;
        if (recyclerView != null) {
            recyclerView.m2374i(this);
            this.f5932s.f3773r.add(this);
            this.f5932s.m2376j(c1640u);
        }
    }

    /* renamed from: e */
    public static int m3709e(float f3, float f4, int[] iArr, int i, int i3, int i4) {
        int i5 = iArr[1] - iArr[0];
        if (i5 == 0) {
            return 0;
        }
        int i6 = i - i4;
        int i7 = (int) (((f4 - f3) / i5) * i6);
        int i8 = i3 + i7;
        if (i8 >= i6 || i8 < 0) {
            return 0;
        }
        return i7;
    }

    @Override // p135l0.AbstractC1592S
    /* renamed from: b */
    public final void mo696b(Canvas canvas, RecyclerView recyclerView) {
        int i = this.f5930q;
        RecyclerView recyclerView2 = this.f5932s;
        if (i != recyclerView2.getWidth() || this.f5931r != recyclerView2.getHeight()) {
            this.f5930q = recyclerView2.getWidth();
            this.f5931r = recyclerView2.getHeight();
            m3712f(0);
            return;
        }
        if (this.f5912A != 0) {
            if (this.f5933t) {
                int i3 = this.f5930q;
                int i4 = this.f5918e;
                int i5 = i3 - i4;
                int i6 = this.f5925l;
                int i7 = this.f5924k;
                int i8 = i6 - (i7 / 2);
                StateListDrawable stateListDrawable = this.f5916c;
                stateListDrawable.setBounds(0, 0, i4, i7);
                int i9 = this.f5931r;
                int i10 = this.f5919f;
                Drawable drawable = this.f5917d;
                drawable.setBounds(0, 0, i10, i9);
                WeakHashMap weakHashMap = AbstractC0521P.f1916a;
                if (recyclerView2.getLayoutDirection() == 1) {
                    drawable.draw(canvas);
                    canvas.translate(i4, i8);
                    canvas.scale(-1.0f, 1.0f);
                    stateListDrawable.draw(canvas);
                    canvas.scale(-1.0f, 1.0f);
                    canvas.translate(-i4, -i8);
                } else {
                    canvas.translate(i5, 0.0f);
                    drawable.draw(canvas);
                    canvas.translate(0.0f, i8);
                    stateListDrawable.draw(canvas);
                    canvas.translate(-i5, -i8);
                }
            }
            if (this.f5934u) {
                int i11 = this.f5931r;
                int i12 = this.f5922i;
                int i13 = i11 - i12;
                int i14 = this.f5928o;
                int i15 = this.f5927n;
                int i16 = i14 - (i15 / 2);
                StateListDrawable stateListDrawable2 = this.f5920g;
                stateListDrawable2.setBounds(0, 0, i15, i12);
                int i17 = this.f5930q;
                int i18 = this.f5923j;
                Drawable drawable2 = this.f5921h;
                drawable2.setBounds(0, 0, i17, i18);
                canvas.translate(0.0f, i13);
                drawable2.draw(canvas);
                canvas.translate(i16, 0.0f);
                stateListDrawable2.draw(canvas);
                canvas.translate(-i16, -i13);
            }
        }
    }

    /* renamed from: c */
    public final boolean m3710c(float f3, float f4) {
        if (f4 >= this.f5931r - this.f5922i) {
            int i = this.f5928o;
            int i3 = this.f5927n;
            if (f3 >= i - (i3 / 2) && f3 <= (i3 / 2) + i) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: d */
    public final boolean m3711d(float f3, float f4) {
        RecyclerView recyclerView = this.f5932s;
        WeakHashMap weakHashMap = AbstractC0521P.f1916a;
        boolean z2 = recyclerView.getLayoutDirection() == 1;
        int i = this.f5918e;
        if (z2) {
            if (f3 > i) {
                return false;
            }
        } else if (f3 < this.f5930q - i) {
            return false;
        }
        int i3 = this.f5925l;
        int i4 = this.f5924k / 2;
        return f4 >= ((float) (i3 - i4)) && f4 <= ((float) (i4 + i3));
    }

    /* renamed from: f */
    public final void m3712f(int i) {
        RunnableC0181h runnableC0181h = this.f5913B;
        StateListDrawable stateListDrawable = this.f5916c;
        if (i == 2 && this.f5935v != 2) {
            stateListDrawable.setState(f5910C);
            this.f5932s.removeCallbacks(runnableC0181h);
        }
        if (i == 0) {
            this.f5932s.invalidate();
        } else {
            m3713g();
        }
        if (this.f5935v == 2 && i != 2) {
            stateListDrawable.setState(f5911D);
            this.f5932s.removeCallbacks(runnableC0181h);
            this.f5932s.postDelayed(runnableC0181h, 1200);
        } else if (i == 1) {
            this.f5932s.removeCallbacks(runnableC0181h);
            this.f5932s.postDelayed(runnableC0181h, 1500);
        }
        this.f5935v = i;
    }

    /* renamed from: g */
    public final void m3713g() {
        int i = this.f5912A;
        ValueAnimator valueAnimator = this.f5939z;
        if (i != 0) {
            if (i != 3) {
                return;
            } else {
                valueAnimator.cancel();
            }
        }
        this.f5912A = 1;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
        valueAnimator.setDuration(500L);
        valueAnimator.setStartDelay(0L);
        valueAnimator.start();
    }
}
