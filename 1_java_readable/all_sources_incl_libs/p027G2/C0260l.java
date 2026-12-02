package p027G2;

import java.io.Closeable;
import kotlin.jvm.internal.AbstractC1547i;
import p062Q2.C0695q;
import p062Q2.C0696r;

/* renamed from: G2.l */
/* loaded from: classes.dex */
public final class C0260l implements Closeable {

    /* renamed from: b */
    public final C0696r f946b;

    /* renamed from: c */
    public final C0695q f947c;

    /* renamed from: d */
    public final /* synthetic */ C0253e f948d;

    public C0260l(C0696r c0696r, C0695q c0695q, C0253e c0253e) {
        this.f948d = c0253e;
        AbstractC1547i.m3505e("source", c0696r);
        AbstractC1547i.m3505e("sink", c0695q);
        this.f946b = c0696r;
        this.f947c = c0695q;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f948d.m624a(true, true, null);
    }
}
