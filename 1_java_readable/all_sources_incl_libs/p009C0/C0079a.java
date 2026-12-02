package p009C0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.res.ColorStateList;
import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.sun.jna.Platform;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import p028H.AbstractC0265a;
import p033I0.C0328a;
import p033I0.C0331d;
import p055P.InterfaceC0530Z;
import p056P0.C0589h;
import p084X0.C0887i;
import p165t0.AbstractC2085l;
import p169u0.C2186f;

/* renamed from: C0.a */
/* loaded from: classes.dex */
public final class C0079a extends AnimatorListenerAdapter {

    /* renamed from: a */
    public final /* synthetic */ int f338a;

    /* renamed from: b */
    public final /* synthetic */ Object f339b;

    public /* synthetic */ C0079a(int i, Object obj) {
        this.f338a = i;
        this.f339b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.f338a) {
            case 2:
                ((InterfaceC0530Z) this.f339b).mo911b();
                break;
            case 6:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.f339b;
                actionBarOverlayLayout.f3352x = null;
                actionBarOverlayLayout.f3339k = false;
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f338a) {
            case 0:
                ((HideBottomViewOnScrollBehavior) this.f339b).f4053h = null;
                break;
            case 1:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.f339b;
                bottomSheetBehavior.m2565I(5);
                WeakReference weakReference = bottomSheetBehavior.f4082U;
                if (weakReference != null && weakReference.get() != null) {
                    ((View) bottomSheetBehavior.f4082U.get()).requestLayout();
                    break;
                }
                break;
            case 2:
                ((InterfaceC0530Z) this.f339b).mo1244a();
                break;
            case 3:
                C0589h c0589h = (C0589h) this.f339b;
                c0589h.f2030b.setTranslationY(0.0f);
                c0589h.m1373b(0.0f);
                break;
            case 4:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f339b;
                sideSheetBehavior.m2631w(5);
                WeakReference weakReference2 = sideSheetBehavior.f4309p;
                if (weakReference2 != null && weakReference2.get() != null) {
                    ((View) sideSheetBehavior.f4309p.get()).requestLayout();
                    break;
                }
                break;
            case 5:
                C0887i c0887i = (C0887i) this.f339b;
                c0887i.m1825q();
                c0887i.f2960r.start();
                break;
            case 6:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.f339b;
                actionBarOverlayLayout.f3352x = null;
                actionBarOverlayLayout.f3339k = false;
                break;
            case Platform.AIX /* 7 */:
                ((AbstractC2085l) this.f339b).m4379m();
                animator.removeListener(this);
                break;
            default:
                C2186f c2186f = (C2186f) this.f339b;
                ArrayList arrayList = new ArrayList(c2186f.f7173f);
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ColorStateList colorStateList = ((C0328a) arrayList.get(i)).f1133b.f1150p;
                    if (colorStateList != null) {
                        AbstractC0265a.m675h(c2186f, colorStateList);
                    }
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f338a) {
            case 2:
                ((InterfaceC0530Z) this.f339b).mo912c();
                break;
            case Platform.ANDROID /* 8 */:
                C2186f c2186f = (C2186f) this.f339b;
                ArrayList arrayList = new ArrayList(c2186f.f7173f);
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    C0331d c0331d = ((C0328a) arrayList.get(i)).f1133b;
                    ColorStateList colorStateList = c0331d.f1150p;
                    if (colorStateList != null) {
                        AbstractC0265a.m674g(c2186f, colorStateList.getColorForState(c0331d.f1154t, colorStateList.getDefaultColor()));
                    }
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public C0079a(InterfaceC0530Z interfaceC0530Z, View view) {
        this.f338a = 2;
        this.f339b = interfaceC0530Z;
    }
}
