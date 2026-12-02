package p086Y;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.util.Arrays;
import java.util.WeakHashMap;
import p017E0.RunnableC0181h;
import p040K2.AbstractC0407d;
import p055P.AbstractC0521P;

/* renamed from: Y.e */
/* loaded from: classes.dex */
public final class C0919e {

    /* renamed from: v */
    public static final InterpolatorC0918d f3089v = new InterpolatorC0918d(0);

    /* renamed from: a */
    public int f3090a;

    /* renamed from: b */
    public final int f3091b;

    /* renamed from: d */
    public float[] f3093d;

    /* renamed from: e */
    public float[] f3094e;

    /* renamed from: f */
    public float[] f3095f;

    /* renamed from: g */
    public float[] f3096g;

    /* renamed from: h */
    public int[] f3097h;

    /* renamed from: i */
    public int[] f3098i;

    /* renamed from: j */
    public int[] f3099j;

    /* renamed from: k */
    public int f3100k;

    /* renamed from: l */
    public VelocityTracker f3101l;

    /* renamed from: m */
    public final float f3102m;

    /* renamed from: n */
    public final float f3103n;

    /* renamed from: o */
    public final int f3104o;

    /* renamed from: p */
    public final OverScroller f3105p;

    /* renamed from: q */
    public final AbstractC0407d f3106q;

    /* renamed from: r */
    public View f3107r;

    /* renamed from: s */
    public boolean f3108s;

    /* renamed from: t */
    public final CoordinatorLayout f3109t;

    /* renamed from: c */
    public int f3092c = -1;

    /* renamed from: u */
    public final RunnableC0181h f3110u = new RunnableC0181h(4, this);

    public C0919e(Context context, CoordinatorLayout coordinatorLayout, AbstractC0407d abstractC0407d) {
        if (coordinatorLayout == null) {
            throw new IllegalArgumentException("Parent view may not be null");
        }
        if (abstractC0407d == null) {
            throw new IllegalArgumentException("Callback may not be null");
        }
        this.f3109t = coordinatorLayout;
        this.f3106q = abstractC0407d;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f3104o = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
        this.f3091b = viewConfiguration.getScaledTouchSlop();
        this.f3102m = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f3103n = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f3105p = new OverScroller(context, f3089v);
    }

    /* renamed from: a */
    public final void m1869a() {
        this.f3092c = -1;
        float[] fArr = this.f3093d;
        if (fArr != null) {
            Arrays.fill(fArr, 0.0f);
            Arrays.fill(this.f3094e, 0.0f);
            Arrays.fill(this.f3095f, 0.0f);
            Arrays.fill(this.f3096g, 0.0f);
            Arrays.fill(this.f3097h, 0);
            Arrays.fill(this.f3098i, 0);
            Arrays.fill(this.f3099j, 0);
            this.f3100k = 0;
        }
        VelocityTracker velocityTracker = this.f3101l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f3101l = null;
        }
    }

    /* renamed from: b */
    public final void m1870b(View view, int i) {
        ViewParent parent = view.getParent();
        CoordinatorLayout coordinatorLayout = this.f3109t;
        if (parent != coordinatorLayout) {
            throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + coordinatorLayout + ")");
        }
        this.f3107r = view;
        this.f3092c = i;
        this.f3106q.mo216b0(view, i);
        m1882n(1);
    }

    /* renamed from: c */
    public final boolean m1871c(View view, float f3, float f4) {
        if (view == null) {
            return false;
        }
        AbstractC0407d abstractC0407d = this.f3106q;
        boolean z2 = abstractC0407d.mo215Q(view) > 0;
        boolean z3 = abstractC0407d.mo420R() > 0;
        if (!z2 || !z3) {
            return z2 ? Math.abs(f3) > ((float) this.f3091b) : z3 && Math.abs(f4) > ((float) this.f3091b);
        }
        float f5 = (f4 * f4) + (f3 * f3);
        int i = this.f3091b;
        return f5 > ((float) (i * i));
    }

    /* renamed from: d */
    public final void m1872d(int i) {
        float[] fArr = this.f3093d;
        if (fArr != null) {
            int i3 = this.f3100k;
            int i4 = 1 << i;
            if ((i3 & i4) != 0) {
                fArr[i] = 0.0f;
                this.f3094e[i] = 0.0f;
                this.f3095f[i] = 0.0f;
                this.f3096g[i] = 0.0f;
                this.f3097h[i] = 0;
                this.f3098i[i] = 0;
                this.f3099j[i] = 0;
                this.f3100k = (~i4) & i3;
            }
        }
    }

    /* renamed from: e */
    public final int m1873e(int i, int i3, int i4) {
        if (i == 0) {
            return 0;
        }
        float width = this.f3109t.getWidth() / 2;
        float sin = (((float) Math.sin((Math.min(1.0f, Math.abs(i) / r0) - 0.5f) * 0.47123894f)) * width) + width;
        int abs = Math.abs(i3);
        return Math.min(abs > 0 ? Math.round(Math.abs(sin / abs) * 1000.0f) * 4 : (int) (((Math.abs(i) / i4) + 1.0f) * 256.0f), 600);
    }

    /* renamed from: f */
    public final boolean m1874f() {
        if (this.f3090a == 2) {
            OverScroller overScroller = this.f3105p;
            boolean computeScrollOffset = overScroller.computeScrollOffset();
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            int left = currX - this.f3107r.getLeft();
            int top = currY - this.f3107r.getTop();
            if (left != 0) {
                View view = this.f3107r;
                WeakHashMap weakHashMap = AbstractC0521P.f1916a;
                view.offsetLeftAndRight(left);
            }
            if (top != 0) {
                View view2 = this.f3107r;
                WeakHashMap weakHashMap2 = AbstractC0521P.f1916a;
                view2.offsetTopAndBottom(top);
            }
            if (left != 0 || top != 0) {
                this.f3106q.mo218d0(this.f3107r, currX, currY);
            }
            if (computeScrollOffset && currX == overScroller.getFinalX() && currY == overScroller.getFinalY()) {
                overScroller.abortAnimation();
                computeScrollOffset = false;
            }
            if (!computeScrollOffset) {
                this.f3109t.post(this.f3110u);
            }
        }
        return this.f3090a == 2;
    }

    /* renamed from: g */
    public final View m1875g(int i, int i3) {
        CoordinatorLayout coordinatorLayout = this.f3109t;
        for (int childCount = coordinatorLayout.getChildCount() - 1; childCount >= 0; childCount--) {
            this.f3106q.getClass();
            View childAt = coordinatorLayout.getChildAt(childCount);
            if (i >= childAt.getLeft() && i < childAt.getRight() && i3 >= childAt.getTop() && i3 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005f  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m1876h(int i, int i3, int i4, int i5) {
        float f3;
        float f4;
        float f5;
        float f6;
        int left = this.f3107r.getLeft();
        int top = this.f3107r.getTop();
        int i6 = i - left;
        int i7 = i3 - top;
        OverScroller overScroller = this.f3105p;
        int i8 = 0;
        if (i6 == 0 && i7 == 0) {
            overScroller.abortAnimation();
            m1882n(0);
            return false;
        }
        View view = this.f3107r;
        int i9 = (int) this.f3103n;
        int i10 = (int) this.f3102m;
        int abs = Math.abs(i4);
        if (abs < i9) {
            i4 = 0;
        } else if (abs > i10) {
            i4 = i4 > 0 ? i10 : -i10;
        }
        int abs2 = Math.abs(i5);
        if (abs2 >= i9) {
            if (abs2 > i10) {
                if (i5 > 0) {
                    i5 = i10;
                } else {
                    i8 = -i10;
                }
            }
            int abs3 = Math.abs(i6);
            int abs4 = Math.abs(i7);
            int abs5 = Math.abs(i4);
            int abs6 = Math.abs(i5);
            int i11 = abs5 + abs6;
            int i12 = abs3 + abs4;
            if (i4 == 0) {
                f3 = abs5;
                f4 = i11;
            } else {
                f3 = abs3;
                f4 = i12;
            }
            float f7 = f3 / f4;
            if (i5 == 0) {
                f5 = abs6;
                f6 = i11;
            } else {
                f5 = abs4;
                f6 = i12;
            }
            float f8 = f5 / f6;
            AbstractC0407d abstractC0407d = this.f3106q;
            overScroller.startScroll(left, top, i6, i7, (int) ((m1873e(i7, i5, abstractC0407d.mo420R()) * f8) + (m1873e(i6, i4, abstractC0407d.mo215Q(view)) * f7)));
            m1882n(2);
            return true;
        }
        i5 = i8;
        int abs32 = Math.abs(i6);
        int abs42 = Math.abs(i7);
        int abs52 = Math.abs(i4);
        int abs62 = Math.abs(i5);
        int i112 = abs52 + abs62;
        int i122 = abs32 + abs42;
        if (i4 == 0) {
        }
        float f72 = f3 / f4;
        if (i5 == 0) {
        }
        float f82 = f5 / f6;
        AbstractC0407d abstractC0407d2 = this.f3106q;
        overScroller.startScroll(left, top, i6, i7, (int) ((m1873e(i7, i5, abstractC0407d2.mo420R()) * f82) + (m1873e(i6, i4, abstractC0407d2.mo215Q(view)) * f72)));
        m1882n(2);
        return true;
    }

    /* renamed from: i */
    public final boolean m1877i(int i) {
        if ((this.f3100k & (1 << i)) != 0) {
            return true;
        }
        Log.e("ViewDragHelper", "Ignoring pointerId=" + i + " because ACTION_DOWN was not received for this pointer before ACTION_MOVE. It likely happened because  ViewDragHelper did not receive all the events in the event stream.");
        return false;
    }

    /* renamed from: j */
    public final void m1878j(MotionEvent motionEvent) {
        int i;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            m1869a();
        }
        if (this.f3101l == null) {
            this.f3101l = VelocityTracker.obtain();
        }
        this.f3101l.addMovement(motionEvent);
        int i3 = 0;
        if (actionMasked == 0) {
            float x3 = motionEvent.getX();
            float y3 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            View m1875g = m1875g((int) x3, (int) y3);
            m1880l(x3, y3, pointerId);
            m1885q(m1875g, pointerId);
            int i4 = this.f3097h[pointerId];
            return;
        }
        if (actionMasked == 1) {
            if (this.f3090a == 1) {
                m1879k();
            }
            m1869a();
            return;
        }
        AbstractC0407d abstractC0407d = this.f3106q;
        if (actionMasked != 2) {
            if (actionMasked == 3) {
                if (this.f3090a == 1) {
                    this.f3108s = true;
                    abstractC0407d.mo219e0(this.f3107r, 0.0f, 0.0f);
                    this.f3108s = false;
                    if (this.f3090a == 1) {
                        m1882n(0);
                    }
                }
                m1869a();
                return;
            }
            if (actionMasked == 5) {
                int pointerId2 = motionEvent.getPointerId(actionIndex);
                float x4 = motionEvent.getX(actionIndex);
                float y4 = motionEvent.getY(actionIndex);
                m1880l(x4, y4, pointerId2);
                if (this.f3090a == 0) {
                    m1885q(m1875g((int) x4, (int) y4), pointerId2);
                    int i5 = this.f3097h[pointerId2];
                    return;
                }
                int i6 = (int) x4;
                int i7 = (int) y4;
                View view = this.f3107r;
                if (view != null) {
                    i3 = (i6 < view.getLeft() || i6 >= view.getRight() || i7 < view.getTop() || i7 >= view.getBottom()) ? 0 : 1;
                }
                if (i3 != 0) {
                    m1885q(this.f3107r, pointerId2);
                    return;
                }
                return;
            }
            if (actionMasked != 6) {
                return;
            }
            int pointerId3 = motionEvent.getPointerId(actionIndex);
            if (this.f3090a == 1 && pointerId3 == this.f3092c) {
                int pointerCount = motionEvent.getPointerCount();
                while (true) {
                    if (i3 >= pointerCount) {
                        i = -1;
                        break;
                    }
                    int pointerId4 = motionEvent.getPointerId(i3);
                    if (pointerId4 != this.f3092c) {
                        View m1875g2 = m1875g((int) motionEvent.getX(i3), (int) motionEvent.getY(i3));
                        View view2 = this.f3107r;
                        if (m1875g2 == view2 && m1885q(view2, pointerId4)) {
                            i = this.f3092c;
                            break;
                        }
                    }
                    i3++;
                }
                if (i == -1) {
                    m1879k();
                }
            }
            m1872d(pointerId3);
            return;
        }
        if (this.f3090a == 1) {
            if (m1877i(this.f3092c)) {
                int findPointerIndex = motionEvent.findPointerIndex(this.f3092c);
                float x5 = motionEvent.getX(findPointerIndex);
                float y5 = motionEvent.getY(findPointerIndex);
                float[] fArr = this.f3095f;
                int i8 = this.f3092c;
                int i9 = (int) (x5 - fArr[i8]);
                int i10 = (int) (y5 - this.f3096g[i8]);
                int left = this.f3107r.getLeft() + i9;
                int top = this.f3107r.getTop() + i10;
                int left2 = this.f3107r.getLeft();
                int top2 = this.f3107r.getTop();
                if (i9 != 0) {
                    left = abstractC0407d.mo220i(this.f3107r, left);
                    WeakHashMap weakHashMap = AbstractC0521P.f1916a;
                    this.f3107r.offsetLeftAndRight(left - left2);
                }
                if (i10 != 0) {
                    top = abstractC0407d.mo221j(this.f3107r, top);
                    WeakHashMap weakHashMap2 = AbstractC0521P.f1916a;
                    this.f3107r.offsetTopAndBottom(top - top2);
                }
                if (i9 != 0 || i10 != 0) {
                    abstractC0407d.mo218d0(this.f3107r, left, top);
                }
                m1881m(motionEvent);
                return;
            }
            return;
        }
        int pointerCount2 = motionEvent.getPointerCount();
        while (i3 < pointerCount2) {
            int pointerId5 = motionEvent.getPointerId(i3);
            if (m1877i(pointerId5)) {
                float x6 = motionEvent.getX(i3);
                float y6 = motionEvent.getY(i3);
                float f3 = x6 - this.f3093d[pointerId5];
                float f4 = y6 - this.f3094e[pointerId5];
                Math.abs(f3);
                Math.abs(f4);
                int i11 = this.f3097h[pointerId5];
                Math.abs(f4);
                Math.abs(f3);
                int i12 = this.f3097h[pointerId5];
                Math.abs(f3);
                Math.abs(f4);
                int i13 = this.f3097h[pointerId5];
                Math.abs(f4);
                Math.abs(f3);
                int i14 = this.f3097h[pointerId5];
                if (this.f3090a != 1) {
                    View m1875g3 = m1875g((int) x6, (int) y6);
                    if (m1871c(m1875g3, f3, f4) && m1885q(m1875g3, pointerId5)) {
                        break;
                    }
                } else {
                    break;
                }
            }
            i3++;
        }
        m1881m(motionEvent);
    }

    /* renamed from: k */
    public final void m1879k() {
        VelocityTracker velocityTracker = this.f3101l;
        float f3 = this.f3102m;
        velocityTracker.computeCurrentVelocity(1000, f3);
        float xVelocity = this.f3101l.getXVelocity(this.f3092c);
        float f4 = this.f3103n;
        float abs = Math.abs(xVelocity);
        float f5 = 0.0f;
        if (abs < f4) {
            xVelocity = 0.0f;
        } else if (abs > f3) {
            xVelocity = xVelocity > 0.0f ? f3 : -f3;
        }
        float yVelocity = this.f3101l.getYVelocity(this.f3092c);
        float abs2 = Math.abs(yVelocity);
        if (abs2 >= f4) {
            if (abs2 > f3) {
                if (yVelocity <= 0.0f) {
                    f3 = -f3;
                }
                f5 = f3;
            } else {
                f5 = yVelocity;
            }
        }
        this.f3108s = true;
        this.f3106q.mo219e0(this.f3107r, xVelocity, f5);
        this.f3108s = false;
        if (this.f3090a == 1) {
            m1882n(0);
        }
    }

    /* renamed from: l */
    public final void m1880l(float f3, float f4, int i) {
        float[] fArr = this.f3093d;
        if (fArr == null || fArr.length <= i) {
            int i3 = i + 1;
            float[] fArr2 = new float[i3];
            float[] fArr3 = new float[i3];
            float[] fArr4 = new float[i3];
            float[] fArr5 = new float[i3];
            int[] iArr = new int[i3];
            int[] iArr2 = new int[i3];
            int[] iArr3 = new int[i3];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.f3094e;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f3095f;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.f3096g;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.f3097h;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f3098i;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f3099j;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f3093d = fArr2;
            this.f3094e = fArr3;
            this.f3095f = fArr4;
            this.f3096g = fArr5;
            this.f3097h = iArr;
            this.f3098i = iArr2;
            this.f3099j = iArr3;
        }
        float[] fArr9 = this.f3093d;
        this.f3095f[i] = f3;
        fArr9[i] = f3;
        float[] fArr10 = this.f3094e;
        this.f3096g[i] = f4;
        fArr10[i] = f4;
        int[] iArr7 = this.f3097h;
        int i4 = (int) f3;
        int i5 = (int) f4;
        CoordinatorLayout coordinatorLayout = this.f3109t;
        int left = coordinatorLayout.getLeft();
        int i6 = this.f3104o;
        int i7 = i4 < left + i6 ? 1 : 0;
        if (i5 < coordinatorLayout.getTop() + i6) {
            i7 |= 4;
        }
        if (i4 > coordinatorLayout.getRight() - i6) {
            i7 |= 2;
        }
        if (i5 > coordinatorLayout.getBottom() - i6) {
            i7 |= 8;
        }
        iArr7[i] = i7;
        this.f3100k |= 1 << i;
    }

    /* renamed from: m */
    public final void m1881m(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i = 0; i < pointerCount; i++) {
            int pointerId = motionEvent.getPointerId(i);
            if (m1877i(pointerId)) {
                float x3 = motionEvent.getX(i);
                float y3 = motionEvent.getY(i);
                this.f3095f[pointerId] = x3;
                this.f3096g[pointerId] = y3;
            }
        }
    }

    /* renamed from: n */
    public final void m1882n(int i) {
        this.f3109t.removeCallbacks(this.f3110u);
        if (this.f3090a != i) {
            this.f3090a = i;
            this.f3106q.mo217c0(i);
            if (this.f3090a == 0) {
                this.f3107r = null;
            }
        }
    }

    /* renamed from: o */
    public final boolean m1883o(int i, int i3) {
        if (this.f3108s) {
            return m1876h(i, i3, (int) this.f3101l.getXVelocity(this.f3092c), (int) this.f3101l.getYVelocity(this.f3092c));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x00cd, code lost:
    
        if (r12 != r11) goto L52;
     */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m1884p(MotionEvent motionEvent) {
        View m1875g;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            m1869a();
        }
        if (this.f3101l == null) {
            this.f3101l = VelocityTracker.obtain();
        }
        this.f3101l.addMovement(motionEvent);
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        if (actionMasked == 5) {
                            int pointerId = motionEvent.getPointerId(actionIndex);
                            float x3 = motionEvent.getX(actionIndex);
                            float y3 = motionEvent.getY(actionIndex);
                            m1880l(x3, y3, pointerId);
                            int i = this.f3090a;
                            if (i == 0) {
                                int i3 = this.f3097h[pointerId];
                            } else if (i == 2 && (m1875g = m1875g((int) x3, (int) y3)) == this.f3107r) {
                                m1885q(m1875g, pointerId);
                            }
                        } else if (actionMasked == 6) {
                            m1872d(motionEvent.getPointerId(actionIndex));
                        }
                    }
                } else if (this.f3093d != null && this.f3094e != null) {
                    int pointerCount = motionEvent.getPointerCount();
                    for (int i4 = 0; i4 < pointerCount; i4++) {
                        int pointerId2 = motionEvent.getPointerId(i4);
                        if (m1877i(pointerId2)) {
                            float x4 = motionEvent.getX(i4);
                            float y4 = motionEvent.getY(i4);
                            float f3 = x4 - this.f3093d[pointerId2];
                            float f4 = y4 - this.f3094e[pointerId2];
                            View m1875g2 = m1875g((int) x4, (int) y4);
                            boolean z2 = m1875g2 != null && m1871c(m1875g2, f3, f4);
                            if (z2) {
                                int left = m1875g2.getLeft();
                                AbstractC0407d abstractC0407d = this.f3106q;
                                int mo220i = abstractC0407d.mo220i(m1875g2, ((int) f3) + left);
                                int top = m1875g2.getTop();
                                int mo221j = abstractC0407d.mo221j(m1875g2, ((int) f4) + top);
                                int mo215Q = abstractC0407d.mo215Q(m1875g2);
                                int mo420R = abstractC0407d.mo420R();
                                if (mo215Q != 0) {
                                    if (mo215Q > 0) {
                                    }
                                }
                                if (mo420R == 0) {
                                    break;
                                }
                                if (mo420R > 0 && mo221j == top) {
                                    break;
                                }
                            }
                            Math.abs(f3);
                            Math.abs(f4);
                            int i5 = this.f3097h[pointerId2];
                            Math.abs(f4);
                            Math.abs(f3);
                            int i6 = this.f3097h[pointerId2];
                            Math.abs(f3);
                            Math.abs(f4);
                            int i7 = this.f3097h[pointerId2];
                            Math.abs(f4);
                            Math.abs(f3);
                            int i8 = this.f3097h[pointerId2];
                            if (this.f3090a == 1) {
                                break;
                            }
                            if (z2 && m1885q(m1875g2, pointerId2)) {
                                break;
                            }
                        }
                    }
                    m1881m(motionEvent);
                }
            }
            m1869a();
        } else {
            float x5 = motionEvent.getX();
            float y5 = motionEvent.getY();
            int pointerId3 = motionEvent.getPointerId(0);
            m1880l(x5, y5, pointerId3);
            View m1875g3 = m1875g((int) x5, (int) y5);
            if (m1875g3 == this.f3107r && this.f3090a == 2) {
                m1885q(m1875g3, pointerId3);
            }
            int i9 = this.f3097h[pointerId3];
        }
        return this.f3090a == 1;
    }

    /* renamed from: q */
    public final boolean m1885q(View view, int i) {
        if (view == this.f3107r && this.f3092c == i) {
            return true;
        }
        if (view == null || !this.f3106q.mo222q0(view, i)) {
            return false;
        }
        this.f3092c = i;
        m1870b(view, i);
        return true;
    }
}
