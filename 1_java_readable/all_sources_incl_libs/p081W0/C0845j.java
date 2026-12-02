package p081W0;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.snackbar.SnackbarContentLayout;
import com.jarvis.assistant.R;
import p004B.C0040j;

/* renamed from: W0.j */
/* loaded from: classes.dex */
public final class C0845j extends AbstractC0844i {

    /* renamed from: D */
    public static final int[] f2727D = {R.attr.snackbarButtonStyle, R.attr.snackbarTextViewStyle};

    /* renamed from: C */
    public final AccessibilityManager f2728C;

    public C0845j(Context context, ViewGroup viewGroup, SnackbarContentLayout snackbarContentLayout, SnackbarContentLayout snackbarContentLayout2) {
        super(context, viewGroup, snackbarContentLayout, snackbarContentLayout2);
        this.f2728C = (AccessibilityManager) viewGroup.getContext().getSystemService("accessibility");
    }

    /* renamed from: g */
    public static C0845j m1736g(View view, String str, int i) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2 = null;
        while (true) {
            if (view instanceof CoordinatorLayout) {
                viewGroup = (ViewGroup) view;
                break;
            }
            if (view instanceof FrameLayout) {
                if (view.getId() == 16908290) {
                    viewGroup = (ViewGroup) view;
                    break;
                }
                viewGroup2 = (ViewGroup) view;
            }
            if (view != null) {
                Object parent = view.getParent();
                view = parent instanceof View ? (View) parent : null;
            }
            if (view == null) {
                viewGroup = viewGroup2;
                break;
            }
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("No suitable parent found from the given view. Please provide a valid view.");
        }
        Context context = viewGroup.getContext();
        LayoutInflater from = LayoutInflater.from(context);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(f2727D);
        int resourceId = obtainStyledAttributes.getResourceId(0, -1);
        int resourceId2 = obtainStyledAttributes.getResourceId(1, -1);
        obtainStyledAttributes.recycle();
        SnackbarContentLayout snackbarContentLayout = (SnackbarContentLayout) from.inflate((resourceId == -1 || resourceId2 == -1) ? R.layout.design_layout_snackbar_include : R.layout.mtrl_layout_snackbar_include, viewGroup, false);
        C0845j c0845j = new C0845j(context, viewGroup, snackbarContentLayout, snackbarContentLayout);
        ((SnackbarContentLayout) c0845j.f2713i.getChildAt(0)).getMessageView().setText(str);
        c0845j.f2715k = i;
        return c0845j;
    }

    /* renamed from: h */
    public final void m1737h() {
        C0040j m126r = C0040j.m126r();
        int i = this.f2715k;
        if (i == -2) {
            i = -2;
        } else if (Build.VERSION.SDK_INT >= 29) {
            i = this.f2728C.getRecommendedTimeoutMillis(i, 3);
        }
        C0841f c0841f = this.f2726v;
        synchronized (m126r.f117b) {
            try {
                if (m126r.m155u(c0841f)) {
                    C0847l c0847l = (C0847l) m126r.f119d;
                    c0847l.f2731b = i;
                    ((Handler) m126r.f118c).removeCallbacksAndMessages(c0847l);
                    m126r.m134H((C0847l) m126r.f119d);
                    return;
                }
                C0847l c0847l2 = (C0847l) m126r.f120e;
                if (c0847l2 != null && c0847l2.f2730a.get() == c0841f) {
                    ((C0847l) m126r.f120e).f2731b = i;
                } else {
                    m126r.f120e = new C0847l(i, c0841f);
                }
                C0847l c0847l3 = (C0847l) m126r.f119d;
                if (c0847l3 == null || !m126r.m141e(c0847l3, 4)) {
                    m126r.f119d = null;
                    m126r.m135I();
                }
            } finally {
            }
        }
    }
}
