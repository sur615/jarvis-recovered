package p135l0;

import android.view.View;
import java.util.concurrent.ExecutorService;
import p004B.C0039i;
import p089Z.AbstractC0949g;

/* renamed from: l0.c */
/* loaded from: classes.dex */
public abstract class AbstractC1604c {

    /* renamed from: b */
    public static ExecutorService f5723b;

    /* renamed from: a */
    public static final Object f5722a = new Object();

    /* renamed from: c */
    public static final C0039i f5724c = new C0039i(4);

    /* renamed from: c */
    public static int m3634c(C1615h0 c1615h0, AbstractC0949g abstractC0949g, View view, View view2, AbstractC1595V abstractC1595V, boolean z2) {
        if (abstractC1595V.m3595v() == 0 || c1615h0.m3667b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z2) {
            return Math.abs(AbstractC1595V.m3568H(view) - AbstractC1595V.m3568H(view2)) + 1;
        }
        return Math.min(abstractC0949g.mo1958n(), abstractC0949g.mo1947c(view2) - abstractC0949g.mo1950f(view));
    }

    /* renamed from: d */
    public static int m3635d(C1615h0 c1615h0, AbstractC0949g abstractC0949g, View view, View view2, AbstractC1595V abstractC1595V, boolean z2, boolean z3) {
        if (abstractC1595V.m3595v() == 0 || c1615h0.m3667b() == 0 || view == null || view2 == null) {
            return 0;
        }
        int max = z3 ? Math.max(0, (c1615h0.m3667b() - Math.max(AbstractC1595V.m3568H(view), AbstractC1595V.m3568H(view2))) - 1) : Math.max(0, Math.min(AbstractC1595V.m3568H(view), AbstractC1595V.m3568H(view2)));
        if (z2) {
            return Math.round((max * (Math.abs(abstractC0949g.mo1947c(view2) - abstractC0949g.mo1950f(view)) / (Math.abs(AbstractC1595V.m3568H(view) - AbstractC1595V.m3568H(view2)) + 1))) + (abstractC0949g.mo1957m() - abstractC0949g.mo1950f(view)));
        }
        return max;
    }

    /* renamed from: e */
    public static int m3636e(C1615h0 c1615h0, AbstractC0949g abstractC0949g, View view, View view2, AbstractC1595V abstractC1595V, boolean z2) {
        if (abstractC1595V.m3595v() == 0 || c1615h0.m3667b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z2) {
            return c1615h0.m3667b();
        }
        return (int) (((abstractC0949g.mo1947c(view2) - abstractC0949g.mo1950f(view)) / (Math.abs(AbstractC1595V.m3568H(view) - AbstractC1595V.m3568H(view2)) + 1)) * c1615h0.m3667b());
    }

    /* renamed from: a */
    public abstract boolean mo1380a(Object obj, Object obj2);

    /* renamed from: b */
    public abstract boolean mo1381b(Object obj, Object obj2);
}
