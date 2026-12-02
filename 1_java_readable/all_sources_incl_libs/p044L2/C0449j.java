package p044L2;

import javax.net.ssl.SSLSocket;
import org.conscrypt.Conscrypt;
import p040K2.AbstractC0409f;
import p040K2.C0411h;

/* renamed from: L2.j */
/* loaded from: classes.dex */
public final class C0449j implements InterfaceC0451l {
    @Override // p044L2.InterfaceC0451l
    /* renamed from: a */
    public final boolean mo1036a(SSLSocket sSLSocket) {
        boolean z2 = C0411h.f1472d;
        return AbstractC0409f.m923b() && Conscrypt.isConscrypt(sSLSocket);
    }

    @Override // p044L2.InterfaceC0451l
    /* renamed from: b */
    public final InterfaceC0453n mo1037b(SSLSocket sSLSocket) {
        return new C0450k();
    }
}
