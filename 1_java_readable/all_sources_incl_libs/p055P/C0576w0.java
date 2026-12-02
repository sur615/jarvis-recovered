package p055P;

import android.view.View;
import android.view.Window;
import p075U0.C0752e;
import p092a.AbstractC0979a;

/* renamed from: P.w0 */
/* loaded from: classes.dex */
public final class C0576w0 extends AbstractC0979a {

    /* renamed from: g */
    public final Window f2020g;

    public C0576w0(Window window, C0752e c0752e) {
        this.f2020g = window;
    }

    @Override // p092a.AbstractC0979a
    /* renamed from: S */
    public final void mo1344S(boolean z2) {
        if (!z2) {
            m1346e0(16);
            return;
        }
        Window window = this.f2020g;
        window.clearFlags(134217728);
        window.addFlags(Integer.MIN_VALUE);
        View decorView = window.getDecorView();
        decorView.setSystemUiVisibility(16 | decorView.getSystemUiVisibility());
    }

    @Override // p092a.AbstractC0979a
    /* renamed from: T */
    public final void mo1345T(boolean z2) {
        if (!z2) {
            m1346e0(8192);
            return;
        }
        Window window = this.f2020g;
        window.clearFlags(67108864);
        window.addFlags(Integer.MIN_VALUE);
        View decorView = window.getDecorView();
        decorView.setSystemUiVisibility(8192 | decorView.getSystemUiVisibility());
    }

    /* renamed from: e0 */
    public final void m1346e0(int i) {
        View decorView = this.f2020g.getDecorView();
        decorView.setSystemUiVisibility((~i) & decorView.getSystemUiVisibility());
    }

    @Override // p092a.AbstractC0979a
    /* renamed from: z */
    public final boolean mo1347z() {
        return (this.f2020g.getDecorView().getSystemUiVisibility() & 8192) != 0;
    }
}
