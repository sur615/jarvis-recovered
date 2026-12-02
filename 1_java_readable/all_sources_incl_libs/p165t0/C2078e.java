package p165t0;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.HashMap;
import p092a.AbstractC0979a;
import p127j0.C1501d;
import p141n.C1794Q0;

/* renamed from: t0.e */
/* loaded from: classes.dex */
public final class C2078e extends AbstractC2085l {

    /* renamed from: B */
    public static final String[] f6932B = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};

    /* renamed from: C */
    public static final C1794Q0 f6933C = new C1794Q0(PointF.class, "topLeft", 1);

    /* renamed from: D */
    public static final C1794Q0 f6934D = new C1794Q0(PointF.class, "bottomRight", 2);

    /* renamed from: E */
    public static final C1794Q0 f6935E = new C1794Q0(PointF.class, "bottomRight", 3);

    /* renamed from: F */
    public static final C1794Q0 f6936F = new C1794Q0(PointF.class, "topLeft", 4);

    /* renamed from: G */
    public static final C1794Q0 f6937G = new C1794Q0(PointF.class, "position", 5);

    /* renamed from: I */
    public static void m4361I(C2093t c2093t) {
        View view = c2093t.f6990b;
        if (!view.isLaidOut() && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        HashMap hashMap = c2093t.f6989a;
        hashMap.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        hashMap.put("android:changeBounds:parent", c2093t.f6990b.getParent());
    }

    @Override // p165t0.AbstractC2085l
    /* renamed from: d */
    public final void mo4352d(C2093t c2093t) {
        m4361I(c2093t);
    }

    @Override // p165t0.AbstractC2085l
    /* renamed from: g */
    public final void mo4354g(C2093t c2093t) {
        m4361I(c2093t);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p165t0.AbstractC2085l
    /* renamed from: k */
    public final Animator mo4362k(FrameLayout frameLayout, C2093t c2093t, C2093t c2093t2) {
        int i;
        ObjectAnimator m4370a;
        if (c2093t == null || c2093t2 == null) {
            return null;
        }
        HashMap hashMap = c2093t.f6989a;
        HashMap hashMap2 = c2093t2.f6989a;
        ViewGroup viewGroup = (ViewGroup) hashMap.get("android:changeBounds:parent");
        ViewGroup viewGroup2 = (ViewGroup) hashMap2.get("android:changeBounds:parent");
        if (viewGroup == null || viewGroup2 == null) {
            return null;
        }
        Rect rect = (Rect) hashMap.get("android:changeBounds:bounds");
        Rect rect2 = (Rect) hashMap2.get("android:changeBounds:bounds");
        int i3 = rect.left;
        int i4 = rect2.left;
        int i5 = rect.top;
        int i6 = rect2.top;
        int i7 = rect.right;
        int i8 = rect2.right;
        int i9 = rect.bottom;
        int i10 = rect2.bottom;
        int i11 = i7 - i3;
        int i12 = i9 - i5;
        int i13 = i8 - i4;
        int i14 = i10 - i6;
        Rect rect3 = (Rect) hashMap.get("android:changeBounds:clip");
        Rect rect4 = (Rect) hashMap2.get("android:changeBounds:clip");
        if ((i11 == 0 || i12 == 0) && (i13 == 0 || i14 == 0)) {
            i = 0;
        } else {
            i = (i3 == i4 && i5 == i6) ? 0 : 1;
            if (i7 != i8 || i9 != i10) {
                i++;
            }
        }
        if ((rect3 != null && !rect3.equals(rect4)) || (rect3 == null && rect4 != null)) {
            i++;
        }
        if (i <= 0) {
            return null;
        }
        View view = c2093t2.f6990b;
        AbstractC2095v.m4390a(view, i3, i5, i7, i9);
        if (i == 2) {
            if (i11 == i13 && i12 == i14) {
                this.f6978w.getClass();
                m4370a = AbstractC2081h.m4370a(view, f6937G, C1501d.m3468d(i3, i5, i4, i6));
            } else {
                C2077d c2077d = new C2077d(view);
                this.f6978w.getClass();
                ObjectAnimator m4370a2 = AbstractC2081h.m4370a(c2077d, f6933C, C1501d.m3468d(i3, i5, i4, i6));
                this.f6978w.getClass();
                ObjectAnimator m4370a3 = AbstractC2081h.m4370a(c2077d, f6934D, C1501d.m3468d(i7, i9, i8, i10));
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(m4370a2, m4370a3);
                animatorSet.addListener(new C2075b(c2077d));
                m4370a = animatorSet;
            }
        } else if (i3 == i4 && i5 == i6) {
            this.f6978w.getClass();
            m4370a = AbstractC2081h.m4370a(view, f6935E, C1501d.m3468d(i7, i9, i8, i10));
        } else {
            this.f6978w.getClass();
            m4370a = AbstractC2081h.m4370a(view, f6936F, C1501d.m3468d(i3, i5, i4, i6));
        }
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup3 = (ViewGroup) view.getParent();
            AbstractC0979a.m2037Z(viewGroup3, true);
            m4381o().m4375a(new C2076c(viewGroup3));
        }
        return m4370a;
    }

    @Override // p165t0.AbstractC2085l
    /* renamed from: q */
    public final String[] mo4363q() {
        return f6932B;
    }
}
