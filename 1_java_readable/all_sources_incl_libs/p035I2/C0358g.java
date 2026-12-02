package p035I2;

import kotlin.jvm.internal.AbstractC1547i;
import p062Q2.C0686h;

/* renamed from: I2.g */
/* loaded from: classes.dex */
public final class C0358g extends AbstractC0353b {

    /* renamed from: e */
    public boolean f1241e;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f1226c) {
            return;
        }
        if (!this.f1241e) {
            m730a();
        }
        this.f1226c = true;
    }

    @Override // p035I2.AbstractC0353b, p062Q2.InterfaceC0702x
    /* renamed from: e */
    public final long mo623e(C0686h c0686h, long j) {
        AbstractC1547i.m3505e("sink", c0686h);
        if (this.f1226c) {
            throw new IllegalStateException("closed");
        }
        if (this.f1241e) {
            return -1L;
        }
        long mo623e = super.mo623e(c0686h, 8192L);
        if (mo623e != -1) {
            return mo623e;
        }
        this.f1241e = true;
        m730a();
        return -1L;
    }
}
