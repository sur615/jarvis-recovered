package p120h;

import android.view.ViewGroup;
import p055P.AbstractC0521P;
import p055P.C0529Y;

/* renamed from: h.q */
/* loaded from: classes.dex */
public final class RunnableC1438q implements Runnable {

    /* renamed from: b */
    public final /* synthetic */ int f5347b;

    /* renamed from: c */
    public final /* synthetic */ LayoutInflaterFactory2C1409B f5348c;

    public /* synthetic */ RunnableC1438q(LayoutInflaterFactory2C1409B layoutInflaterFactory2C1409B, int i) {
        this.f5347b = i;
        this.f5348c = layoutInflaterFactory2C1409B;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup;
        switch (this.f5347b) {
            case 0:
                LayoutInflaterFactory2C1409B layoutInflaterFactory2C1409B = this.f5348c;
                if ((layoutInflaterFactory2C1409B.f5189a0 & 1) != 0) {
                    layoutInflaterFactory2C1409B.m3345u(0);
                }
                if ((layoutInflaterFactory2C1409B.f5189a0 & 4096) != 0) {
                    layoutInflaterFactory2C1409B.m3345u(108);
                }
                layoutInflaterFactory2C1409B.f5188Z = false;
                layoutInflaterFactory2C1409B.f5189a0 = 0;
                break;
            default:
                LayoutInflaterFactory2C1409B layoutInflaterFactory2C1409B2 = this.f5348c;
                layoutInflaterFactory2C1409B2.f5210x.showAtLocation(layoutInflaterFactory2C1409B2.f5209w, 55, 0, 0);
                C0529Y c0529y = layoutInflaterFactory2C1409B2.f5212z;
                if (c0529y != null) {
                    c0529y.m1240b();
                }
                if (!(layoutInflaterFactory2C1409B2.f5163A && (viewGroup = layoutInflaterFactory2C1409B2.f5164B) != null && viewGroup.isLaidOut())) {
                    layoutInflaterFactory2C1409B2.f5209w.setAlpha(1.0f);
                    layoutInflaterFactory2C1409B2.f5209w.setVisibility(0);
                    break;
                } else {
                    layoutInflaterFactory2C1409B2.f5209w.setAlpha(0.0f);
                    C0529Y m1213a = AbstractC0521P.m1213a(layoutInflaterFactory2C1409B2.f5209w);
                    m1213a.m1239a(1.0f);
                    layoutInflaterFactory2C1409B2.f5212z = m1213a;
                    m1213a.m1242d(new C1440s(0, this));
                    break;
                }
        }
    }
}
