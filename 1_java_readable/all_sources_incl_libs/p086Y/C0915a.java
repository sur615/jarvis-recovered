package p086Y;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.android.material.chip.Chip;
import java.util.WeakHashMap;
import p004B.C0031a;
import p037J0.C0369d;
import p055P.AbstractC0521P;
import p059Q.C0619i;

/* renamed from: Y.a */
/* loaded from: classes.dex */
public final class C0915a extends C0031a {

    /* renamed from: d */
    public final /* synthetic */ AbstractC0916b f3070d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0915a(AbstractC0916b abstractC0916b) {
        super(13);
        this.f3070d = abstractC0916b;
    }

    @Override // p004B.C0031a
    /* renamed from: n */
    public final C0619i mo99n(int i) {
        return new C0619i(AccessibilityNodeInfo.obtain(this.f3070d.m1866n(i).f2147a));
    }

    @Override // p004B.C0031a
    /* renamed from: o */
    public final C0619i mo100o(int i) {
        AbstractC0916b abstractC0916b = this.f3070d;
        int i3 = i == 2 ? abstractC0916b.f3081k : abstractC0916b.f3082l;
        if (i3 == Integer.MIN_VALUE) {
            return null;
        }
        return mo99n(i3);
    }

    @Override // p004B.C0031a
    /* renamed from: v */
    public final boolean mo107v(int i, int i3, Bundle bundle) {
        int i4;
        AbstractC0916b abstractC0916b = this.f3070d;
        Chip chip = abstractC0916b.f3079i;
        if (i == -1) {
            WeakHashMap weakHashMap = AbstractC0521P.f1916a;
            return chip.performAccessibilityAction(i3, bundle);
        }
        boolean z2 = true;
        if (i3 == 1) {
            return abstractC0916b.m1867p(i);
        }
        if (i3 == 2) {
            return abstractC0916b.m1863j(i);
        }
        boolean z3 = false;
        if (i3 == 64) {
            AccessibilityManager accessibilityManager = abstractC0916b.f3078h;
            if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled() && (i4 = abstractC0916b.f3081k) != i) {
                if (i4 != Integer.MIN_VALUE) {
                    abstractC0916b.f3081k = Integer.MIN_VALUE;
                    abstractC0916b.f3079i.invalidate();
                    abstractC0916b.m1868q(i4, 65536);
                }
                abstractC0916b.f3081k = i;
                chip.invalidate();
                abstractC0916b.m1868q(i, 32768);
            }
            z2 = false;
        } else {
            if (i3 != 128) {
                C0369d c0369d = (C0369d) abstractC0916b;
                if (i3 != 16) {
                    return false;
                }
                Chip chip2 = c0369d.f1251q;
                if (i == 0) {
                    return chip2.performClick();
                }
                if (i != 1) {
                    return false;
                }
                chip2.playSoundEffect(0);
                View.OnClickListener onClickListener = chip2.f4162i;
                if (onClickListener != null) {
                    onClickListener.onClick(chip2);
                    z3 = true;
                }
                if (!chip2.f4173t) {
                    return z3;
                }
                chip2.f4172s.m1868q(1, 1);
                return z3;
            }
            if (abstractC0916b.f3081k == i) {
                abstractC0916b.f3081k = Integer.MIN_VALUE;
                chip.invalidate();
                abstractC0916b.m1868q(i, 65536);
            }
            z2 = false;
        }
        return z2;
    }
}
