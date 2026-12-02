package p141n;

import androidx.appcompat.widget.Toolbar;
import p138m.C1670o;

/* renamed from: n.U0 */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC1801U0 implements Runnable {

    /* renamed from: b */
    public final /* synthetic */ int f6274b;

    /* renamed from: c */
    public final /* synthetic */ Toolbar f6275c;

    public /* synthetic */ RunnableC1801U0(Toolbar toolbar, int i) {
        this.f6274b = i;
        this.f6275c = toolbar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6274b) {
            case 0:
                C1807X0 c1807x0 = this.f6275c.f3438M;
                C1670o c1670o = c1807x0 == null ? null : c1807x0.f6292c;
                if (c1670o != null) {
                    c1670o.collapseActionView();
                    break;
                }
                break;
            default:
                this.f6275c.m2138n();
                break;
        }
    }
}
