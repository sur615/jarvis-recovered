package p027G2;

import java.io.IOException;
import java.net.ProtocolException;
import kotlin.jvm.internal.AbstractC1547i;
import p062Q2.C0686h;
import p062Q2.C0704z;
import p062Q2.InterfaceC0702x;

/* renamed from: G2.d */
/* loaded from: classes.dex */
public final class C0252d implements InterfaceC0702x {

    /* renamed from: b */
    public final InterfaceC0702x f902b;

    /* renamed from: c */
    public final long f903c;

    /* renamed from: d */
    public long f904d;

    /* renamed from: e */
    public boolean f905e;

    /* renamed from: f */
    public boolean f906f;

    /* renamed from: g */
    public boolean f907g;

    /* renamed from: h */
    public final /* synthetic */ C0253e f908h;

    public C0252d(C0253e c0253e, InterfaceC0702x interfaceC0702x, long j) {
        AbstractC1547i.m3505e("delegate", interfaceC0702x);
        this.f908h = c0253e;
        this.f902b = interfaceC0702x;
        this.f903c = j;
        this.f905e = true;
        if (j == 0) {
            m621b(null);
        }
    }

    /* renamed from: a */
    public final void m620a() {
        this.f902b.close();
    }

    /* renamed from: b */
    public final IOException m621b(IOException iOException) {
        if (this.f906f) {
            return iOException;
        }
        this.f906f = true;
        C0253e c0253e = this.f908h;
        if (iOException == null && this.f905e) {
            this.f905e = false;
            c0253e.getClass();
            AbstractC1547i.m3505e("call", c0253e.f909a);
        }
        return c0253e.m624a(true, false, iOException);
    }

    @Override // p062Q2.InterfaceC0702x
    /* renamed from: c */
    public final C0704z mo622c() {
        return this.f902b.mo622c();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f907g) {
            return;
        }
        this.f907g = true;
        try {
            m620a();
            m621b(null);
        } catch (IOException e) {
            throw m621b(e);
        }
    }

    @Override // p062Q2.InterfaceC0702x
    /* renamed from: e */
    public final long mo623e(C0686h c0686h, long j) {
        AbstractC1547i.m3505e("sink", c0686h);
        if (this.f907g) {
            throw new IllegalStateException("closed");
        }
        try {
            long mo623e = this.f902b.mo623e(c0686h, 8192L);
            if (this.f905e) {
                this.f905e = false;
                C0253e c0253e = this.f908h;
                c0253e.getClass();
                AbstractC1547i.m3505e("call", c0253e.f909a);
            }
            if (mo623e == -1) {
                m621b(null);
                return -1L;
            }
            long j3 = this.f904d + mo623e;
            long j4 = this.f903c;
            if (j4 == -1 || j3 <= j4) {
                this.f904d = j3;
                if (j3 == j4) {
                    m621b(null);
                }
                return mo623e;
            }
            throw new ProtocolException("expected " + j4 + " bytes but received " + j3);
        } catch (IOException e) {
            throw m621b(e);
        }
    }

    public final String toString() {
        return C0252d.class.getSimpleName() + '(' + this.f902b + ')';
    }
}
