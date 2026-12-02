package p056P0;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import p096b.C1107b;

/* renamed from: P0.f */
/* loaded from: classes.dex */
public final class C0587f implements OnBackAnimationCallback {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC0583b f2038a;

    /* renamed from: b */
    public final /* synthetic */ C0588g f2039b;

    public C0587f(C0588g c0588g, InterfaceC0583b interfaceC0583b) {
        this.f2039b = c0588g;
        this.f2038a = interfaceC0583b;
    }

    public final void onBackCancelled() {
        if (this.f2039b.f2037a != null) {
            this.f2038a.mo1359d();
        }
    }

    public final void onBackInvoked() {
        this.f2038a.mo1357b();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        if (this.f2039b.f2037a != null) {
            this.f2038a.mo1356a(new C1107b(backEvent));
        }
    }

    public final void onBackStarted(BackEvent backEvent) {
        if (this.f2039b.f2037a != null) {
            this.f2038a.mo1358c(new C1107b(backEvent));
        }
    }
}
