package p035I2;

import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.AbstractC1547i;
import p015D2.AbstractC0170c;
import p027G2.C0261m;
import p027G2.C0264p;
import p062Q2.C0686h;

/* renamed from: I2.e */
/* loaded from: classes.dex */
public final class C0356e extends AbstractC0353b {

    /* renamed from: e */
    public long f1235e;

    /* renamed from: f */
    public final /* synthetic */ C0264p f1236f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0356e(C0264p c0264p, long j) {
        super(c0264p);
        this.f1236f = c0264p;
        this.f1235e = j;
        if (j == 0) {
            m730a();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f1226c) {
            return;
        }
        if (this.f1235e != 0 && !AbstractC0170c.m371h(this, TimeUnit.MILLISECONDS)) {
            ((C0261m) this.f1236f.f973c).m653k();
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
        long j3 = this.f1235e;
        if (j3 == 0) {
            return -1L;
        }
        long mo623e = super.mo623e(c0686h, Math.min(j3, 8192L));
        if (mo623e == -1) {
            ((C0261m) this.f1236f.f973c).m653k();
            ProtocolException protocolException = new ProtocolException("unexpected end of stream");
            m730a();
            throw protocolException;
        }
        long j4 = this.f1235e - mo623e;
        this.f1235e = j4;
        if (j4 == 0) {
            m730a();
        }
        return mo623e;
    }
}
