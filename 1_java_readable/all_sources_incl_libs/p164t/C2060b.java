package p164t;

import java.util.concurrent.CancellationException;

/* renamed from: t.b */
/* loaded from: classes.dex */
public final class C2060b {

    /* renamed from: b */
    public static final C2060b f6877b;

    /* renamed from: c */
    public static final C2060b f6878c;

    /* renamed from: a */
    public final CancellationException f6879a;

    static {
        if (AbstractFutureC2066h.f6890d) {
            f6878c = null;
            f6877b = null;
        } else {
            f6878c = new C2060b(false, null);
            f6877b = new C2060b(true, null);
        }
    }

    public C2060b(boolean z2, CancellationException cancellationException) {
        this.f6879a = cancellationException;
    }
}
