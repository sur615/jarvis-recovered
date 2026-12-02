package p167t2;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* renamed from: t2.m */
/* loaded from: classes.dex */
public class C2150m {

    /* renamed from: b */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f7065b = AtomicIntegerFieldUpdater.newUpdater(C2150m.class, "_handled$volatile");
    private volatile /* synthetic */ int _handled$volatile;

    /* renamed from: a */
    public final Throwable f7066a;

    public C2150m(Throwable th, boolean z2) {
        this.f7066a = th;
        this._handled$volatile = z2 ? 1 : 0;
    }

    public final String toString() {
        return getClass().getSimpleName() + '[' + this.f7066a + ']';
    }
}
