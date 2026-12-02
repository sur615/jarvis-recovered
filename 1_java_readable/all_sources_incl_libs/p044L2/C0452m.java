package p044L2;

import java.util.List;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.AbstractC1547i;

/* renamed from: L2.m */
/* loaded from: classes.dex */
public final class C0452m implements InterfaceC0453n {

    /* renamed from: a */
    public final InterfaceC0451l f1699a;

    /* renamed from: b */
    public InterfaceC0453n f1700b;

    public C0452m(InterfaceC0451l interfaceC0451l) {
        this.f1699a = interfaceC0451l;
    }

    @Override // p044L2.InterfaceC0453n
    /* renamed from: a */
    public final boolean mo1031a(SSLSocket sSLSocket) {
        return this.f1699a.mo1036a(sSLSocket);
    }

    @Override // p044L2.InterfaceC0453n
    /* renamed from: b */
    public final String mo1032b(SSLSocket sSLSocket) {
        InterfaceC0453n m1038e = m1038e(sSLSocket);
        if (m1038e != null) {
            return m1038e.mo1032b(sSLSocket);
        }
        return null;
    }

    @Override // p044L2.InterfaceC0453n
    /* renamed from: c */
    public final boolean mo1033c() {
        return true;
    }

    @Override // p044L2.InterfaceC0453n
    /* renamed from: d */
    public final void mo1034d(SSLSocket sSLSocket, String str, List list) {
        AbstractC1547i.m3505e("protocols", list);
        InterfaceC0453n m1038e = m1038e(sSLSocket);
        if (m1038e != null) {
            m1038e.mo1034d(sSLSocket, str, list);
        }
    }

    /* renamed from: e */
    public final synchronized InterfaceC0453n m1038e(SSLSocket sSLSocket) {
        try {
            if (this.f1700b == null && this.f1699a.mo1036a(sSLSocket)) {
                this.f1700b = this.f1699a.mo1037b(sSLSocket);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f1700b;
    }
}
