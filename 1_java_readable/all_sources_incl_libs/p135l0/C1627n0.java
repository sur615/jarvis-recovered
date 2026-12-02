package p135l0;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import p055P.C0533b;
import p059Q.C0619i;

/* renamed from: l0.n0 */
/* loaded from: classes.dex */
public final class C1627n0 extends C0533b {

    /* renamed from: d */
    public final RecyclerView f5831d;

    /* renamed from: e */
    public final C1625m0 f5832e;

    public C1627n0(RecyclerView recyclerView) {
        this.f5831d = recyclerView;
        C1625m0 c1625m0 = this.f5832e;
        if (c1625m0 != null) {
            this.f5832e = c1625m0;
        } else {
            this.f5832e = new C1625m0(this);
        }
    }

    @Override // p055P.C0533b
    /* renamed from: c */
    public final void mo428c(View view, AccessibilityEvent accessibilityEvent) {
        super.mo428c(view, accessibilityEvent);
        if (!(view instanceof RecyclerView) || this.f5831d.m2352N()) {
            return;
        }
        RecyclerView recyclerView = (RecyclerView) view;
        if (recyclerView.getLayoutManager() != null) {
            recyclerView.getLayoutManager().mo2307U(accessibilityEvent);
        }
    }

    @Override // p055P.C0533b
    /* renamed from: d */
    public final void mo429d(View view, C0619i c0619i) {
        this.f1933a.onInitializeAccessibilityNodeInfo(view, c0619i.f2147a);
        RecyclerView recyclerView = this.f5831d;
        if (recyclerView.m2352N() || recyclerView.getLayoutManager() == null) {
            return;
        }
        AbstractC1595V layoutManager = recyclerView.getLayoutManager();
        RecyclerView recyclerView2 = layoutManager.f5679b;
        layoutManager.mo2256V(recyclerView2.f3745d, recyclerView2.f3754h0, c0619i);
    }

    @Override // p055P.C0533b
    /* renamed from: g */
    public final boolean mo430g(View view, int i, Bundle bundle) {
        int m3581G;
        int m3579E;
        if (super.mo430g(view, i, bundle)) {
            return true;
        }
        RecyclerView recyclerView = this.f5831d;
        if (recyclerView.m2352N() || recyclerView.getLayoutManager() == null) {
            return false;
        }
        AbstractC1595V layoutManager = recyclerView.getLayoutManager();
        C1603b0 c1603b0 = layoutManager.f5679b.f3745d;
        int i3 = layoutManager.f5692o;
        int i4 = layoutManager.f5691n;
        Rect rect = new Rect();
        if (layoutManager.f5679b.getMatrix().isIdentity() && layoutManager.f5679b.getGlobalVisibleRect(rect)) {
            i3 = rect.height();
            i4 = rect.width();
        }
        if (i == 4096) {
            m3581G = layoutManager.f5679b.canScrollVertically(1) ? (i3 - layoutManager.m3581G()) - layoutManager.m3578D() : 0;
            if (layoutManager.f5679b.canScrollHorizontally(1)) {
                m3579E = (i4 - layoutManager.m3579E()) - layoutManager.m3580F();
            }
            m3579E = 0;
        } else if (i != 8192) {
            m3581G = 0;
            m3579E = 0;
        } else {
            m3581G = layoutManager.f5679b.canScrollVertically(-1) ? -((i3 - layoutManager.m3581G()) - layoutManager.m3578D()) : 0;
            if (layoutManager.f5679b.canScrollHorizontally(-1)) {
                m3579E = -((i4 - layoutManager.m3579E()) - layoutManager.m3580F());
            }
            m3579E = 0;
        }
        if (m3581G == 0 && m3579E == 0) {
            return false;
        }
        layoutManager.f5679b.m2371g0(m3579E, m3581G, true);
        return true;
    }
}
