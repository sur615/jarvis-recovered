package p027G2;

import java.io.IOException;
import java.net.ProtocolException;
import kotlin.jvm.internal.AbstractC1547i;
import p062Q2.C0686h;
import p062Q2.C0704z;
import p062Q2.InterfaceC0700v;

/* renamed from: G2.c */
/* loaded from: classes.dex */
public final class C0251c implements InterfaceC0700v {

    /* renamed from: b */
    public final InterfaceC0700v f896b;

    /* renamed from: c */
    public final long f897c;

    /* renamed from: d */
    public boolean f898d;

    /* renamed from: e */
    public long f899e;

    /* renamed from: f */
    public boolean f900f;

    /* renamed from: g */
    public final /* synthetic */ C0253e f901g;

    public C0251c(C0253e c0253e, InterfaceC0700v interfaceC0700v, long j) {
        AbstractC1547i.m3505e("delegate", interfaceC0700v);
        this.f901g = c0253e;
        this.f896b = interfaceC0700v;
        this.f897c = j;
    }

    /* renamed from: a */
    public final void m615a() {
        this.f896b.close();
    }

    /* renamed from: b */
    public final IOException m616b(IOException iOException) {
        if (this.f898d) {
            return iOException;
        }
        this.f898d = true;
        return this.f901g.m624a(false, true, iOException);
    }

    @Override // p062Q2.InterfaceC0700v
    /* renamed from: c */
    public final C0704z mo617c() {
        return this.f896b.mo617c();
    }

    @Override // p062Q2.InterfaceC0700v, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f900f) {
            return;
        }
        this.f900f = true;
        long j = this.f897c;
        if (j != -1 && this.f899e != j) {
            throw new ProtocolException("unexpected end of stream");
        }
        try {
            m615a();
            m616b(null);
        } catch (IOException e) {
            throw m616b(e);
        }
    }

    @Override // p062Q2.InterfaceC0700v
    /* renamed from: d */
    public final void mo618d(C0686h c0686h, long j) {
        if (this.f900f) {
            throw new IllegalStateException("closed");
        }
        long j3 = this.f897c;
        if (j3 == -1 || this.f899e + j <= j3) {
            try {
                this.f896b.mo618d(c0686h, j);
                this.f899e += j;
                return;
            } catch (IOException e) {
                throw m616b(e);
            }
        }
        throw new ProtocolException("expected " + j3 + " bytes but received " + (this.f899e + j));
    }

    /* renamed from: f */
    public final void m619f() {
        this.f896b.flush();
    }

    @Override // p062Q2.InterfaceC0700v, java.io.Flushable
    public final void flush() {
        try {
            m619f();
        } catch (IOException e) {
            throw m616b(e);
        }
    }

    public final String toString() {
        return C0251c.class.getSimpleName() + '(' + this.f896b + ')';
    }
}
