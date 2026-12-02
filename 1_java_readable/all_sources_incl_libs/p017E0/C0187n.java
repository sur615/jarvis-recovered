package p017E0;

import android.content.res.ColorStateList;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.WeakHashMap;
import p040K2.AbstractC0407d;
import p055P.AbstractC0510E;
import p055P.AbstractC0521P;
import p055P.C0574v0;
import p055P.C0576w0;
import p055P.C0580y0;
import p070S2.AbstractC0730a;
import p075U0.C0752e;
import p075U0.C0754g;

/* renamed from: E0.n */
/* loaded from: classes.dex */
public final class C0187n extends AbstractC0179f {

    /* renamed from: a */
    public final Boolean f673a;

    /* renamed from: b */
    public final C0574v0 f674b;

    /* renamed from: c */
    public Window f675c;

    /* renamed from: d */
    public boolean f676d;

    public C0187n(View view, C0574v0 c0574v0) {
        ColorStateList m1148g;
        this.f674b = c0574v0;
        C0754g c0754g = BottomSheetBehavior.m2556A(view).f4101i;
        if (c0754g != null) {
            m1148g = c0754g.f2480b.f2465c;
        } else {
            WeakHashMap weakHashMap = AbstractC0521P.f1916a;
            m1148g = AbstractC0510E.m1148g(view);
        }
        if (m1148g != null) {
            this.f673a = Boolean.valueOf(AbstractC0730a.m1557D(m1148g.getDefaultColor()));
            return;
        }
        ColorStateList m860C = AbstractC0407d.m860C(view.getBackground());
        Integer valueOf = m860C != null ? Integer.valueOf(m860C.getDefaultColor()) : null;
        if (valueOf != null) {
            this.f673a = Boolean.valueOf(AbstractC0730a.m1557D(valueOf.intValue()));
        } else {
            this.f673a = null;
        }
    }

    @Override // p017E0.AbstractC0179f
    /* renamed from: a */
    public final void mo424a(View view) {
        m431d(view);
    }

    @Override // p017E0.AbstractC0179f
    /* renamed from: b */
    public final void mo425b(View view) {
        m431d(view);
    }

    @Override // p017E0.AbstractC0179f
    /* renamed from: c */
    public final void mo426c(View view, int i) {
        m431d(view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public final void m431d(View view) {
        C0576w0 c0576w0;
        WindowInsetsController insetsController;
        C0576w0 c0576w02;
        WindowInsetsController insetsController2;
        int top = view.getTop();
        C0574v0 c0574v0 = this.f674b;
        if (top < c0574v0.m1342d()) {
            Window window = this.f675c;
            if (window != null) {
                Boolean bool = this.f673a;
                boolean booleanValue = bool == null ? this.f676d : bool.booleanValue();
                C0752e c0752e = new C0752e(window.getDecorView(), 7);
                if (Build.VERSION.SDK_INT >= 30) {
                    insetsController2 = window.getInsetsController();
                    C0580y0 c0580y0 = new C0580y0(insetsController2, c0752e);
                    c0580y0.f2027h = window;
                    c0576w02 = c0580y0;
                } else {
                    c0576w02 = new C0576w0(window, c0752e);
                }
                c0576w02.mo1345T(booleanValue);
            }
            view.setPadding(view.getPaddingLeft(), c0574v0.m1342d() - view.getTop(), view.getPaddingRight(), view.getPaddingBottom());
            return;
        }
        if (view.getTop() != 0) {
            Window window2 = this.f675c;
            if (window2 != null) {
                boolean z2 = this.f676d;
                C0752e c0752e2 = new C0752e(window2.getDecorView(), 7);
                if (Build.VERSION.SDK_INT >= 30) {
                    insetsController = window2.getInsetsController();
                    C0580y0 c0580y02 = new C0580y0(insetsController, c0752e2);
                    c0580y02.f2027h = window2;
                    c0576w0 = c0580y02;
                } else {
                    c0576w0 = new C0576w0(window2, c0752e2);
                }
                c0576w0.mo1345T(z2);
            }
            view.setPadding(view.getPaddingLeft(), 0, view.getPaddingRight(), view.getPaddingBottom());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    public final void m432e(Window window) {
        C0576w0 c0576w0;
        WindowInsetsController insetsController;
        if (this.f675c == window) {
            return;
        }
        this.f675c = window;
        if (window != null) {
            C0752e c0752e = new C0752e(window.getDecorView(), 7);
            if (Build.VERSION.SDK_INT >= 30) {
                insetsController = window.getInsetsController();
                C0580y0 c0580y0 = new C0580y0(insetsController, c0752e);
                c0580y0.f2027h = window;
                c0576w0 = c0580y0;
            } else {
                c0576w0 = new C0576w0(window, c0752e);
            }
            this.f676d = c0576w0.mo1347z();
        }
    }
}
