package p081W0;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.animation.ValueAnimator;
import android.os.Handler;
import android.os.Message;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import com.google.android.material.snackbar.BaseTransientBottomBar$Behavior;
import java.util.List;
import java.util.WeakHashMap;
import p004B.AbstractC0032b;
import p004B.C0031a;
import p004B.C0035e;
import p055P.AbstractC0521P;

/* renamed from: W0.c */
/* loaded from: classes.dex */
public final class C0838c implements Handler.Callback {
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList;
        int i = 0;
        int i3 = message.what;
        if (i3 != 0) {
            if (i3 != 1) {
                return false;
            }
            AbstractC0844i abstractC0844i = (AbstractC0844i) message.obj;
            int i4 = message.arg1;
            AccessibilityManager accessibilityManager = abstractC0844i.f2725u;
            if (accessibilityManager == null || ((enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(1)) != null && enabledAccessibilityServiceList.isEmpty())) {
                AbstractC0843h abstractC0843h = abstractC0844i.f2713i;
                if (abstractC0843h.getVisibility() == 0) {
                    if (abstractC0843h.getAnimationMode() == 1) {
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                        ofFloat.setInterpolator(abstractC0844i.f2708d);
                        ofFloat.addUpdateListener(new C0837b(abstractC0844i, 0, (byte) 0));
                        ofFloat.setDuration(abstractC0844i.f2706b);
                        ofFloat.addListener(new C0836a(abstractC0844i, i4, 0));
                        ofFloat.start();
                    } else {
                        ValueAnimator valueAnimator = new ValueAnimator();
                        int height = abstractC0843h.getHeight();
                        ViewGroup.LayoutParams layoutParams = abstractC0843h.getLayoutParams();
                        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                            height += ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                        }
                        valueAnimator.setIntValues(0, height);
                        valueAnimator.setInterpolator(abstractC0844i.f2709e);
                        valueAnimator.setDuration(abstractC0844i.f2707c);
                        valueAnimator.addListener(new C0836a(abstractC0844i, i4, 2));
                        valueAnimator.addUpdateListener(new C0837b(abstractC0844i, 3, (byte) 0));
                        valueAnimator.start();
                    }
                    return true;
                }
            }
            abstractC0844i.m1732c();
            return true;
        }
        AbstractC0844i abstractC0844i2 = (AbstractC0844i) message.obj;
        AbstractC0843h abstractC0843h2 = abstractC0844i2.f2713i;
        if (abstractC0843h2.getParent() == null) {
            ViewGroup.LayoutParams layoutParams2 = abstractC0843h2.getLayoutParams();
            if (layoutParams2 instanceof C0035e) {
                C0035e c0035e = (C0035e) layoutParams2;
                BaseTransientBottomBar$Behavior baseTransientBottomBar$Behavior = new BaseTransientBottomBar$Behavior();
                C0031a c0031a = baseTransientBottomBar$Behavior.f4317i;
                c0031a.getClass();
                c0031a.f95c = abstractC0844i2.f2726v;
                baseTransientBottomBar$Behavior.f4055b = new C0840e(abstractC0844i2);
                AbstractC0032b abstractC0032b = c0035e.f97a;
                if (abstractC0032b != baseTransientBottomBar$Behavior) {
                    if (abstractC0032b != null) {
                        abstractC0032b.mo112i();
                    }
                    c0035e.f97a = baseTransientBottomBar$Behavior;
                    c0035e.f98b = true;
                }
                if (abstractC0844i2.m1731b() == null) {
                    c0035e.f103g = 80;
                }
            }
            abstractC0843h2.f2698l = true;
            ViewGroup viewGroup = abstractC0844i2.f2711g;
            viewGroup.addView(abstractC0843h2);
            abstractC0843h2.f2698l = false;
            if (abstractC0844i2.m1731b() != null) {
                int[] iArr = new int[2];
                abstractC0844i2.m1731b().getLocationOnScreen(iArr);
                int i5 = iArr[1];
                int[] iArr2 = new int[2];
                viewGroup.getLocationOnScreen(iArr2);
                i = (viewGroup.getHeight() + iArr2[1]) - i5;
            }
            abstractC0844i2.f2721q = i;
            abstractC0844i2.m1735f();
            abstractC0843h2.setVisibility(4);
        }
        WeakHashMap weakHashMap = AbstractC0521P.f1916a;
        if (abstractC0843h2.isLaidOut()) {
            abstractC0844i2.m1734e();
        } else {
            abstractC0844i2.f2724t = true;
        }
        return true;
    }
}
