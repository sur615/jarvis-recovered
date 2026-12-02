package p141n;

import android.os.Handler;
import android.widget.AbsListView;

/* renamed from: n.C0 */
/* loaded from: classes.dex */
public final class C1766C0 implements AbsListView.OnScrollListener {

    /* renamed from: a */
    public final /* synthetic */ C1770E0 f6177a;

    public C1766C0(C1770E0 c1770e0) {
        this.f6177a = c1770e0;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i, int i3, int i4) {
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        if (i == 1) {
            C1770E0 c1770e0 = this.f6177a;
            if (c1770e0.f6182A.getInputMethodMode() == 2 || c1770e0.f6182A.getContentView() == null) {
                return;
            }
            Handler handler = c1770e0.f6204w;
            RunnableC1762A0 runnableC1762A0 = c1770e0.f6200s;
            handler.removeCallbacks(runnableC1762A0);
            runnableC1762A0.run();
        }
    }
}
