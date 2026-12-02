package p135l0;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import java.util.WeakHashMap;
import p004B.C0031a;
import p055P.C0533b;
import p059Q.C0619i;

/* renamed from: l0.m0 */
/* loaded from: classes.dex */
public final class C1625m0 extends C0533b {

    /* renamed from: d */
    public final C1627n0 f5824d;

    /* renamed from: e */
    public final WeakHashMap f5825e = new WeakHashMap();

    public C1625m0(C1627n0 c1627n0) {
        this.f5824d = c1627n0;
    }

    @Override // p055P.C0533b
    /* renamed from: a */
    public final boolean mo1246a(View view, AccessibilityEvent accessibilityEvent) {
        C0533b c0533b = (C0533b) this.f5825e.get(view);
        return c0533b != null ? c0533b.mo1246a(view, accessibilityEvent) : this.f1933a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    @Override // p055P.C0533b
    /* renamed from: b */
    public final C0031a mo1247b(View view) {
        C0533b c0533b = (C0533b) this.f5825e.get(view);
        return c0533b != null ? c0533b.mo1247b(view) : super.mo1247b(view);
    }

    @Override // p055P.C0533b
    /* renamed from: c */
    public final void mo428c(View view, AccessibilityEvent accessibilityEvent) {
        C0533b c0533b = (C0533b) this.f5825e.get(view);
        if (c0533b != null) {
            c0533b.mo428c(view, accessibilityEvent);
        } else {
            super.mo428c(view, accessibilityEvent);
        }
    }

    @Override // p055P.C0533b
    /* renamed from: d */
    public final void mo429d(View view, C0619i c0619i) {
        C1627n0 c1627n0 = this.f5824d;
        boolean m2352N = c1627n0.f5831d.m2352N();
        View.AccessibilityDelegate accessibilityDelegate = this.f1933a;
        AccessibilityNodeInfo accessibilityNodeInfo = c0619i.f2147a;
        if (!m2352N) {
            RecyclerView recyclerView = c1627n0.f5831d;
            if (recyclerView.getLayoutManager() != null) {
                recyclerView.getLayoutManager().m3583W(view, c0619i);
                C0533b c0533b = (C0533b) this.f5825e.get(view);
                if (c0533b != null) {
                    c0533b.mo429d(view, c0619i);
                    return;
                } else {
                    accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                    return;
                }
            }
        }
        accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
    }

    @Override // p055P.C0533b
    /* renamed from: e */
    public final void mo1248e(View view, AccessibilityEvent accessibilityEvent) {
        C0533b c0533b = (C0533b) this.f5825e.get(view);
        if (c0533b != null) {
            c0533b.mo1248e(view, accessibilityEvent);
        } else {
            super.mo1248e(view, accessibilityEvent);
        }
    }

    @Override // p055P.C0533b
    /* renamed from: f */
    public final boolean mo1249f(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        C0533b c0533b = (C0533b) this.f5825e.get(viewGroup);
        return c0533b != null ? c0533b.mo1249f(viewGroup, view, accessibilityEvent) : this.f1933a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    @Override // p055P.C0533b
    /* renamed from: g */
    public final boolean mo430g(View view, int i, Bundle bundle) {
        C1627n0 c1627n0 = this.f5824d;
        if (!c1627n0.f5831d.m2352N()) {
            RecyclerView recyclerView = c1627n0.f5831d;
            if (recyclerView.getLayoutManager() != null) {
                C0533b c0533b = (C0533b) this.f5825e.get(view);
                if (c0533b != null) {
                    if (c0533b.mo430g(view, i, bundle)) {
                        return true;
                    }
                } else if (super.mo430g(view, i, bundle)) {
                    return true;
                }
                C1603b0 c1603b0 = recyclerView.getLayoutManager().f5679b.f3745d;
                return false;
            }
        }
        return super.mo430g(view, i, bundle);
    }

    @Override // p055P.C0533b
    /* renamed from: h */
    public final void mo1250h(View view, int i) {
        C0533b c0533b = (C0533b) this.f5825e.get(view);
        if (c0533b != null) {
            c0533b.mo1250h(view, i);
        } else {
            super.mo1250h(view, i);
        }
    }

    @Override // p055P.C0533b
    /* renamed from: i */
    public final void mo1251i(View view, AccessibilityEvent accessibilityEvent) {
        C0533b c0533b = (C0533b) this.f5825e.get(view);
        if (c0533b != null) {
            c0533b.mo1251i(view, accessibilityEvent);
        } else {
            super.mo1251i(view, accessibilityEvent);
        }
    }
}
