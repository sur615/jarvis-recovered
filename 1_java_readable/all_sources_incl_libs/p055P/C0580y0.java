package p055P;

import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import p075U0.C0752e;
import p092a.AbstractC0979a;

/* renamed from: P.y0 */
/* loaded from: classes.dex */
public final class C0580y0 extends AbstractC0979a {

    /* renamed from: g */
    public final WindowInsetsController f2026g;

    /* renamed from: h */
    public Window f2027h;

    public C0580y0(WindowInsetsController windowInsetsController, C0752e c0752e) {
        this.f2026g = windowInsetsController;
    }

    @Override // p092a.AbstractC0979a
    /* renamed from: S */
    public final void mo1344S(boolean z2) {
        Window window = this.f2027h;
        if (z2) {
            if (window != null) {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 16);
            }
            this.f2026g.setSystemBarsAppearance(16, 16);
            return;
        }
        if (window != null) {
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & (-17));
        }
        this.f2026g.setSystemBarsAppearance(0, 16);
    }

    @Override // p092a.AbstractC0979a
    /* renamed from: T */
    public final void mo1345T(boolean z2) {
        Window window = this.f2027h;
        if (z2) {
            if (window != null) {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 8192);
            }
            this.f2026g.setSystemBarsAppearance(8, 8);
            return;
        }
        if (window != null) {
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & (-8193));
        }
        this.f2026g.setSystemBarsAppearance(0, 8);
    }

    @Override // p092a.AbstractC0979a
    /* renamed from: z */
    public final boolean mo1347z() {
        int systemBarsAppearance;
        this.f2026g.setSystemBarsAppearance(0, 0);
        systemBarsAppearance = this.f2026g.getSystemBarsAppearance();
        return (systemBarsAppearance & 8) != 0;
    }
}
