package p035I2;

import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.AbstractC1547i;
import p011C2.C0127n;
import p011C2.C0129p;
import p011C2.C0133t;
import p015D2.AbstractC0170c;
import p027G2.C0261m;
import p027G2.C0264p;
import p031H2.AbstractC0325f;
import p062Q2.C0686h;
import p062Q2.C0696r;
import p163s2.AbstractC2049j;
import p163s2.AbstractC2057r;

/* renamed from: I2.d */
/* loaded from: classes.dex */
public final class C0355d extends AbstractC0353b {

    /* renamed from: e */
    public final C0129p f1231e;

    /* renamed from: f */
    public long f1232f;

    /* renamed from: g */
    public boolean f1233g;

    /* renamed from: h */
    public final /* synthetic */ C0264p f1234h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0355d(C0264p c0264p, C0129p c0129p) {
        super(c0264p);
        AbstractC1547i.m3505e("url", c0129p);
        this.f1234h = c0264p;
        this.f1231e = c0129p;
        this.f1232f = -1L;
        this.f1233g = true;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f1226c) {
            return;
        }
        if (this.f1233g && !AbstractC0170c.m371h(this, TimeUnit.MILLISECONDS)) {
            ((C0261m) this.f1234h.f973c).m653k();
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
        if (!this.f1233g) {
            return -1L;
        }
        long j3 = this.f1232f;
        C0264p c0264p = this.f1234h;
        if (j3 == 0 || j3 == -1) {
            if (j3 != -1) {
                ((C0696r) c0264p.f974d).m1522p(Long.MAX_VALUE);
            }
            try {
                this.f1232f = ((C0696r) c0264p.f974d).m1518l();
                String obj = AbstractC2049j.m4303h1(((C0696r) c0264p.f974d).m1522p(Long.MAX_VALUE)).toString();
                if (this.f1232f < 0 || (obj.length() > 0 && !AbstractC2057r.m4312D0(obj, ";", false))) {
                    throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.f1232f + obj + '\"');
                }
                if (this.f1232f == 0) {
                    this.f1233g = false;
                    c0264p.f977g = ((C0352a) c0264p.f976f).m726f();
                    C0133t c0133t = (C0133t) c0264p.f972b;
                    AbstractC1547i.m3502b(c0133t);
                    C0127n c0127n = (C0127n) c0264p.f977g;
                    AbstractC1547i.m3502b(c0127n);
                    AbstractC0325f.m711b(c0133t.f534k, this.f1231e, c0127n);
                    m730a();
                }
                if (!this.f1233g) {
                    return -1L;
                }
            } catch (NumberFormatException e) {
                throw new ProtocolException(e.getMessage());
            }
        }
        long mo623e = super.mo623e(c0686h, Math.min(8192L, this.f1232f));
        if (mo623e != -1) {
            this.f1232f -= mo623e;
            return mo623e;
        }
        ((C0261m) c0264p.f973c).m653k();
        ProtocolException protocolException = new ProtocolException("unexpected end of stream");
        m730a();
        throw protocolException;
    }
}
