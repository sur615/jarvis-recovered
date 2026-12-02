package p017E0;

import android.animation.ValueAnimator;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.animation.AnimationUtils;
import android.view.inputmethod.InputMethodManager;
import android.widget.ListView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.SearchView$SearchAutoComplete;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import com.sun.jna.Platform;
import java.util.WeakHashMap;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.logging.Level;
import kotlin.jvm.internal.AbstractC1547i;
import p004B.C0031a;
import p023F2.AbstractC0222a;
import p023F2.C0224c;
import p023F2.C0225d;
import p055P.AbstractC0521P;
import p077V.C0776a;
import p077V.ViewOnTouchListenerC0782g;
import p086Y.C0919e;
import p092a.AbstractC0979a;
import p106d0.AnimationAnimationListenerC1354e;
import p106d0.C1337I;
import p106d0.DialogInterfaceOnCancelListenerC1362m;
import p135l0.C1644w;
import p141n.C1840k;
import p141n.C1855r0;

/* renamed from: E0.h */
/* loaded from: classes.dex */
public final class RunnableC0181h implements Runnable {

    /* renamed from: b */
    public final /* synthetic */ int f660b;

    /* renamed from: c */
    public final /* synthetic */ Object f661c;

    public /* synthetic */ RunnableC0181h(int i, Object obj) {
        this.f660b = i;
        this.f661c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC0222a m538c;
        long j;
        C1840k c1840k;
        switch (this.f660b) {
            case 0:
                C0182i c0182i = (C0182i) this.f661c;
                c0182i.f664c = false;
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) c0182i.f666e;
                C0919e c0919e = bottomSheetBehavior.f4074M;
                if (c0919e != null && c0919e.m1874f()) {
                    c0182i.m427a(c0182i.f663b);
                    return;
                } else {
                    if (bottomSheetBehavior.f4073L == 2) {
                        bottomSheetBehavior.m2565I(c0182i.f663b);
                        return;
                    }
                    return;
                }
            case 1:
                break;
            case 2:
                ViewOnTouchListenerC0782g viewOnTouchListenerC0782g = (ViewOnTouchListenerC0782g) this.f661c;
                if (viewOnTouchListenerC0782g.f2594p) {
                    boolean z2 = viewOnTouchListenerC0782g.f2592n;
                    C0776a c0776a = viewOnTouchListenerC0782g.f2580b;
                    if (z2) {
                        viewOnTouchListenerC0782g.f2592n = false;
                        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                        c0776a.f2574e = currentAnimationTimeMillis;
                        c0776a.f2576g = -1L;
                        c0776a.f2575f = currentAnimationTimeMillis;
                        c0776a.f2577h = 0.5f;
                    }
                    if ((c0776a.f2576g > 0 && AnimationUtils.currentAnimationTimeMillis() > c0776a.f2576g + c0776a.f2578i) || !viewOnTouchListenerC0782g.m1684e()) {
                        viewOnTouchListenerC0782g.f2594p = false;
                        return;
                    }
                    boolean z3 = viewOnTouchListenerC0782g.f2593o;
                    ListView listView = viewOnTouchListenerC0782g.f2582d;
                    if (z3) {
                        viewOnTouchListenerC0782g.f2593o = false;
                        long uptimeMillis = SystemClock.uptimeMillis();
                        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                        listView.onTouchEvent(obtain);
                        obtain.recycle();
                    }
                    if (c0776a.f2575f == 0) {
                        throw new RuntimeException("Cannot compute scroll delta before calling start()");
                    }
                    long currentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                    float m1666a = c0776a.m1666a(currentAnimationTimeMillis2);
                    long j3 = currentAnimationTimeMillis2 - c0776a.f2575f;
                    c0776a.f2575f = currentAnimationTimeMillis2;
                    viewOnTouchListenerC0782g.f2596r.scrollListBy((int) (j3 * ((m1666a * 4.0f) + ((-4.0f) * m1666a * m1666a)) * c0776a.f2573d));
                    WeakHashMap weakHashMap = AbstractC0521P.f1916a;
                    listView.postOnAnimation(this);
                    return;
                }
                return;
            case 3:
                CheckableImageButton checkableImageButton = ((TextInputLayout) this.f661c).f4356d.f2975h;
                checkableImageButton.performClick();
                checkableImageButton.jumpDrawablesToCurrentState();
                return;
            case 4:
                ((C0919e) this.f661c).m1882n(0);
                return;
            case 5:
                AnimationAnimationListenerC1354e animationAnimationListenerC1354e = (AnimationAnimationListenerC1354e) this.f661c;
                animationAnimationListenerC1354e.f4961b.endViewTransition(animationAnimationListenerC1354e.f4962c);
                animationAnimationListenerC1354e.f4963d.m2545d();
                return;
            case 6:
                DialogInterfaceOnCancelListenerC1362m dialogInterfaceOnCancelListenerC1362m = (DialogInterfaceOnCancelListenerC1362m) this.f661c;
                dialogInterfaceOnCancelListenerC1362m.f4980Y.onDismiss(dialogInterfaceOnCancelListenerC1362m.f4988g0);
                return;
            case Platform.AIX /* 7 */:
                ((C1337I) this.f661c).m3219y(true);
                return;
            case Platform.ANDROID /* 8 */:
                C1644w c1644w = (C1644w) this.f661c;
                int i = c1644w.f5912A;
                ValueAnimator valueAnimator = c1644w.f5939z;
                if (i == 1) {
                    valueAnimator.cancel();
                } else if (i != 2) {
                    return;
                }
                c1644w.f5912A = 3;
                valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
                valueAnimator.setDuration(500);
                valueAnimator.start();
                return;
            case Platform.GNU /* 9 */:
                ((StaggeredGridLayoutManager) this.f661c).m2394D0();
                return;
            case 10:
                C1855r0 c1855r0 = (C1855r0) this.f661c;
                c1855r0.f6426m = null;
                c1855r0.drawableStateChanged();
                return;
            case Platform.NETBSD /* 11 */:
                SearchView$SearchAutoComplete searchView$SearchAutoComplete = (SearchView$SearchAutoComplete) this.f661c;
                if (searchView$SearchAutoComplete.f3379g) {
                    ((InputMethodManager) searchView$SearchAutoComplete.getContext().getSystemService("input_method")).showSoftInput(searchView$SearchAutoComplete, 0);
                    searchView$SearchAutoComplete.f3379g = false;
                    return;
                }
                return;
            default:
                ActionMenuView actionMenuView = ((Toolbar) this.f661c).f3444b;
                if (actionMenuView == null || (c1840k = actionMenuView.f3360u) == null) {
                    return;
                }
                c1840k.m4099l();
                return;
        }
        while (true) {
            C0225d c0225d = (C0225d) this.f661c;
            synchronized (c0225d) {
                m538c = c0225d.m538c();
            }
            if (m538c == null) {
                return;
            }
            C0224c c0224c = m538c.f799c;
            AbstractC1547i.m3502b(c0224c);
            C0225d c0225d2 = (C0225d) this.f661c;
            boolean isLoggable = C0225d.f811j.isLoggable(Level.FINE);
            if (isLoggable) {
                C0031a c0031a = c0224c.f803a.f812a;
                j = System.nanoTime();
                AbstractC0979a.m2043f(m538c, c0224c, "starting");
            } else {
                j = -1;
            }
            try {
                C0225d.m536a(c0225d2, m538c);
                if (isLoggable) {
                    C0031a c0031a2 = c0224c.f803a.f812a;
                    AbstractC0979a.m2043f(m538c, c0224c, "finished run in ".concat(AbstractC0979a.m2059v(System.nanoTime() - j)));
                }
            } catch (Throwable th) {
                try {
                    ((ThreadPoolExecutor) c0225d2.f812a.f95c).execute(this);
                    throw th;
                } catch (Throwable th2) {
                    if (isLoggable) {
                        C0031a c0031a3 = c0224c.f803a.f812a;
                        AbstractC0979a.m2043f(m538c, c0224c, "failed a run in ".concat(AbstractC0979a.m2059v(System.nanoTime() - j)));
                    }
                    throw th2;
                }
            }
        }
    }
}
