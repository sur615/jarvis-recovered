package p141n;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import p138m.InterfaceC1653C;

/* renamed from: n.u0 */
/* loaded from: classes.dex */
public abstract class AbstractViewOnTouchListenerC1861u0 implements View.OnTouchListener, View.OnAttachStateChangeListener {

    /* renamed from: b */
    public final float f6439b;

    /* renamed from: c */
    public final int f6440c;

    /* renamed from: d */
    public final int f6441d;

    /* renamed from: e */
    public final View f6442e;

    /* renamed from: f */
    public RunnableC1859t0 f6443f;

    /* renamed from: g */
    public RunnableC1859t0 f6444g;

    /* renamed from: h */
    public boolean f6445h;

    /* renamed from: i */
    public int f6446i;

    /* renamed from: j */
    public final int[] f6447j = new int[2];

    public AbstractViewOnTouchListenerC1861u0(View view) {
        this.f6442e = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.f6439b = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.f6440c = tapTimeout;
        this.f6441d = (ViewConfiguration.getLongPressTimeout() + tapTimeout) / 2;
    }

    /* renamed from: a */
    public final void m4118a() {
        RunnableC1859t0 runnableC1859t0 = this.f6444g;
        View view = this.f6442e;
        if (runnableC1859t0 != null) {
            view.removeCallbacks(runnableC1859t0);
        }
        RunnableC1859t0 runnableC1859t02 = this.f6443f;
        if (runnableC1859t02 != null) {
            view.removeCallbacks(runnableC1859t02);
        }
    }

    /* renamed from: b */
    public abstract InterfaceC1653C mo3742b();

    /* renamed from: c */
    public abstract boolean mo3743c();

    /* renamed from: d */
    public boolean mo3744d() {
        InterfaceC1653C mo3742b = mo3742b();
        if (mo3742b == null || !mo3742b.mo3717b()) {
            return true;
        }
        mo3742b.dismiss();
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0059, code lost:
    
        if (r14 != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x007b, code lost:
    
        if (r4 != 3) goto L58;
     */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0100  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z2;
        C1855r0 mo3719j;
        boolean z3 = this.f6445h;
        View view2 = this.f6442e;
        if (z3) {
            InterfaceC1653C mo3742b = mo3742b();
            if (mo3742b != null && mo3742b.mo3717b() && (mo3719j = mo3742b.mo3719j()) != null && mo3719j.isShown()) {
                MotionEvent obtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
                int[] iArr = this.f6447j;
                view2.getLocationOnScreen(iArr);
                obtainNoHistory.offsetLocation(iArr[0], iArr[1]);
                mo3719j.getLocationOnScreen(iArr);
                obtainNoHistory.offsetLocation(-iArr[0], -iArr[1]);
                boolean m4112b = mo3719j.m4112b(obtainNoHistory, this.f6446i);
                obtainNoHistory.recycle();
                int actionMasked = motionEvent.getActionMasked();
                boolean z4 = (actionMasked == 1 || actionMasked == 3) ? false : true;
                if (m4112b) {
                }
            }
            if (mo3744d()) {
                z2 = false;
            }
            z2 = true;
        } else {
            if (view2.isEnabled()) {
                int actionMasked2 = motionEvent.getActionMasked();
                if (actionMasked2 != 0) {
                    if (actionMasked2 != 1) {
                        if (actionMasked2 == 2) {
                            int findPointerIndex = motionEvent.findPointerIndex(this.f6446i);
                            if (findPointerIndex >= 0) {
                                float x3 = motionEvent.getX(findPointerIndex);
                                float y3 = motionEvent.getY(findPointerIndex);
                                float f3 = this.f6439b;
                                float f4 = -f3;
                                if (x3 < f4 || y3 < f4 || x3 >= (view2.getRight() - view2.getLeft()) + f3 || y3 >= (view2.getBottom() - view2.getTop()) + f3) {
                                    m4118a();
                                    view2.getParent().requestDisallowInterceptTouchEvent(true);
                                    if (mo3743c()) {
                                        z2 = true;
                                        if (z2) {
                                            long uptimeMillis = SystemClock.uptimeMillis();
                                            MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                                            view2.onTouchEvent(obtain);
                                            obtain.recycle();
                                        }
                                    }
                                }
                            }
                        }
                    }
                    m4118a();
                } else {
                    this.f6446i = motionEvent.getPointerId(0);
                    if (this.f6443f == null) {
                        this.f6443f = new RunnableC1859t0(this, 0);
                    }
                    view2.postDelayed(this.f6443f, this.f6440c);
                    if (this.f6444g == null) {
                        this.f6444g = new RunnableC1859t0(this, 1);
                    }
                    view2.postDelayed(this.f6444g, this.f6441d);
                }
            }
            z2 = false;
            if (z2) {
            }
        }
        this.f6445h = z2;
        return z2 || z3;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.f6445h = false;
        this.f6446i = -1;
        RunnableC1859t0 runnableC1859t0 = this.f6443f;
        if (runnableC1859t0 != null) {
            this.f6442e.removeCallbacks(runnableC1859t0);
        }
    }
}
