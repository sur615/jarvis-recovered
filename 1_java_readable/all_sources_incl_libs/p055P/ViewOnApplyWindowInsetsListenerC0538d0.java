package p055P;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.Objects;
import java.util.WeakHashMap;
import p019E2.C0197c;
import p024G.C0228c;
import p045M.RunnableC0465k;

/* renamed from: P.d0 */
/* loaded from: classes.dex */
public final class ViewOnApplyWindowInsetsListenerC0538d0 implements View.OnApplyWindowInsetsListener {

    /* renamed from: a */
    public final C0537d f1949a;

    /* renamed from: b */
    public C0574v0 f1950b;

    public ViewOnApplyWindowInsetsListenerC0538d0(View view, C0537d c0537d) {
        C0574v0 c0574v0;
        this.f1949a = c0537d;
        WeakHashMap weakHashMap = AbstractC0521P.f1916a;
        C0574v0 m1168a = AbstractC0511F.m1168a(view);
        if (m1168a != null) {
            int i = Build.VERSION.SDK_INT;
            c0574v0 = (i >= 30 ? new C0556m0(m1168a) : i >= 29 ? new C0554l0(m1168a) : new C0552k0(m1168a)).mo1285b();
        } else {
            c0574v0 = null;
        }
        this.f1950b = c0574v0;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        C0570t0 c0570t0;
        if (!view.isLaidOut()) {
            this.f1950b = C0574v0.m1338g(view, windowInsets);
            return C0540e0.m1257i(view, windowInsets);
        }
        C0574v0 m1338g = C0574v0.m1338g(view, windowInsets);
        if (this.f1950b == null) {
            WeakHashMap weakHashMap = AbstractC0521P.f1916a;
            this.f1950b = AbstractC0511F.m1168a(view);
        }
        if (this.f1950b == null) {
            this.f1950b = m1338g;
            return C0540e0.m1257i(view, windowInsets);
        }
        C0537d m1258j = C0540e0.m1258j(view);
        if (m1258j != null && Objects.equals((WindowInsets) m1258j.f1944c, windowInsets)) {
            return C0540e0.m1257i(view, windowInsets);
        }
        C0574v0 c0574v0 = this.f1950b;
        int i = 1;
        int i3 = 0;
        while (true) {
            c0570t0 = m1338g.f2018a;
            if (i > 256) {
                break;
            }
            if (!c0570t0.mo1313f(i).equals(c0574v0.f2018a.mo1313f(i))) {
                i3 |= i;
            }
            i <<= 1;
        }
        if (i3 == 0) {
            return C0540e0.m1257i(view, windowInsets);
        }
        C0574v0 c0574v02 = this.f1950b;
        C0548i0 c0548i0 = new C0548i0(i3, (i3 & 8) != 0 ? c0570t0.mo1313f(8).f824d > c0574v02.f2018a.mo1313f(8).f824d ? C0540e0.f1951e : C0540e0.f1952f : C0540e0.f1953g, 160L);
        c0548i0.f1973a.mo1263d(0.0f);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(c0548i0.f1973a.mo1260a());
        C0228c mo1313f = c0570t0.mo1313f(i3);
        C0228c mo1313f2 = c0574v02.f2018a.mo1313f(i3);
        int min = Math.min(mo1313f.f821a, mo1313f2.f821a);
        int i4 = mo1313f.f822b;
        int i5 = mo1313f2.f822b;
        int min2 = Math.min(i4, i5);
        int i6 = mo1313f.f823c;
        int i7 = mo1313f2.f823c;
        int min3 = Math.min(i6, i7);
        int i8 = mo1313f.f824d;
        int i9 = i3;
        int i10 = mo1313f2.f824d;
        C0197c c0197c = new C0197c(C0228c.m548b(min, min2, min3, Math.min(i8, i10)), 6, C0228c.m548b(Math.max(mo1313f.f821a, mo1313f2.f821a), Math.max(i4, i5), Math.max(i6, i7), Math.max(i8, i10)));
        C0540e0.m1254f(view, windowInsets, false);
        duration.addUpdateListener(new C0534b0(c0548i0, m1338g, c0574v02, i9, view));
        duration.addListener(new C0536c0(c0548i0, view));
        ViewTreeObserverOnPreDrawListenerC0567s.m1332a(view, new RunnableC0465k(view, c0548i0, c0197c, duration));
        this.f1950b = m1338g;
        return C0540e0.m1257i(view, windowInsets);
    }
}
