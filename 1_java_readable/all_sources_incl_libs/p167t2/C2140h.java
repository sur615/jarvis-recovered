package p167t2;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* renamed from: t2.h */
/* loaded from: classes.dex */
public final class C2140h extends C2150m {

    /* renamed from: c */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f7055c = AtomicIntegerFieldUpdater.newUpdater(C2140h.class, "_resumed$volatile");
    private volatile /* synthetic */ int _resumed$volatile;

    public C2140h(C2138g c2138g, Throwable th, boolean z2) {
        super(th, z2);
        this._resumed$volatile = 0;
    }
}
