package p081W0;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.Display;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.view.WindowMetrics;
import p052O0.AbstractC0496k;

/* renamed from: W0.d */
/* loaded from: classes.dex */
public final class RunnableC0839d implements Runnable {

    /* renamed from: b */
    public final /* synthetic */ int f2681b;

    /* renamed from: c */
    public final /* synthetic */ AbstractC0844i f2682c;

    public /* synthetic */ RunnableC0839d(AbstractC0844i abstractC0844i, int i) {
        this.f2681b = i;
        this.f2682c = abstractC0844i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Rect rect;
        WindowMetrics currentWindowMetrics;
        AbstractC0844i abstractC0844i = this.f2682c;
        switch (this.f2681b) {
            case 0:
                if (abstractC0844i.f2713i != null) {
                    Context context = abstractC0844i.f2712h;
                    int i = AbstractC0496k.f1869d;
                    WindowManager windowManager = (WindowManager) context.getSystemService("window");
                    if (Build.VERSION.SDK_INT >= 30) {
                        currentWindowMetrics = windowManager.getCurrentWindowMetrics();
                        rect = currentWindowMetrics.getBounds();
                    } else {
                        Display defaultDisplay = windowManager.getDefaultDisplay();
                        Point point = new Point();
                        defaultDisplay.getRealSize(point);
                        rect = new Rect();
                        rect.right = point.x;
                        rect.bottom = point.y;
                    }
                    int height = rect.height();
                    int[] iArr = new int[2];
                    AbstractC0843h abstractC0843h = abstractC0844i.f2713i;
                    abstractC0843h.getLocationInWindow(iArr);
                    int height2 = (height - (abstractC0843h.getHeight() + iArr[1])) + ((int) abstractC0843h.getTranslationY());
                    int i3 = abstractC0844i.f2722r;
                    if (height2 < i3) {
                        ViewGroup.LayoutParams layoutParams = abstractC0843h.getLayoutParams();
                        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                            Log.w(AbstractC0844i.f2700B, "Unable to apply gesture inset because layout params are not MarginLayoutParams");
                            break;
                        } else {
                            int i4 = abstractC0844i.f2722r;
                            abstractC0844i.f2723s = i4;
                            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                            marginLayoutParams.bottomMargin = (i4 - height2) + marginLayoutParams.bottomMargin;
                            abstractC0843h.requestLayout();
                            break;
                        }
                    } else {
                        abstractC0844i.f2723s = i3;
                        break;
                    }
                }
                break;
            case 1:
                abstractC0844i.m1732c();
                break;
            default:
                AbstractC0843h abstractC0843h2 = abstractC0844i.f2713i;
                if (abstractC0843h2 != null) {
                    ViewParent parent = abstractC0843h2.getParent();
                    AbstractC0843h abstractC0843h3 = abstractC0844i.f2713i;
                    if (parent != null) {
                        abstractC0843h3.setVisibility(0);
                    }
                    if (abstractC0843h3.getAnimationMode() != 1) {
                        int height3 = abstractC0843h3.getHeight();
                        ViewGroup.LayoutParams layoutParams2 = abstractC0843h3.getLayoutParams();
                        if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                            height3 += ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
                        }
                        abstractC0843h3.setTranslationY(height3);
                        ValueAnimator valueAnimator = new ValueAnimator();
                        valueAnimator.setIntValues(height3, 0);
                        valueAnimator.setInterpolator(abstractC0844i.f2709e);
                        valueAnimator.setDuration(abstractC0844i.f2707c);
                        valueAnimator.addListener(new C0836a(abstractC0844i, 1));
                        valueAnimator.addUpdateListener(new C0837b(abstractC0844i, height3));
                        valueAnimator.start();
                        break;
                    } else {
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ofFloat.setInterpolator(abstractC0844i.f2708d);
                        ofFloat.addUpdateListener(new C0837b(abstractC0844i, 0, (byte) 0));
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.8f, 1.0f);
                        ofFloat2.setInterpolator(abstractC0844i.f2710f);
                        ofFloat2.addUpdateListener(new C0837b(abstractC0844i, 1, (byte) 0));
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(ofFloat, ofFloat2);
                        animatorSet.setDuration(abstractC0844i.f2705a);
                        animatorSet.addListener(new C0836a(abstractC0844i, 3));
                        animatorSet.start();
                        break;
                    }
                }
                break;
        }
    }
}
