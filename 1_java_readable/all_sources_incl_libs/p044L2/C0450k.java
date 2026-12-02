package p044L2;

import java.util.List;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.AbstractC1547i;
import org.conscrypt.Conscrypt;
import p040K2.C0411h;
import p040K2.C0417n;
import p075U0.C0752e;

/* renamed from: L2.k */
/* loaded from: classes.dex */
public final class C0450k implements InterfaceC0453n {

    /* renamed from: a */
    public static final C0449j f1698a = new C0449j();

    @Override // p044L2.InterfaceC0453n
    /* renamed from: a */
    public final boolean mo1031a(SSLSocket sSLSocket) {
        return Conscrypt.isConscrypt(sSLSocket);
    }

    @Override // p044L2.InterfaceC0453n
    /* renamed from: b */
    public final String mo1032b(SSLSocket sSLSocket) {
        if (mo1031a(sSLSocket)) {
            return Conscrypt.getApplicationProtocol(sSLSocket);
        }
        return null;
    }

    @Override // p044L2.InterfaceC0453n
    /* renamed from: c */
    public final boolean mo1033c() {
        boolean z2 = C0411h.f1472d;
        return C0411h.f1472d;
    }

    @Override // p044L2.InterfaceC0453n
    /* renamed from: d */
    public final void mo1034d(SSLSocket sSLSocket, String str, List list) {
        AbstractC1547i.m3505e("protocols", list);
        if (mo1031a(sSLSocket)) {
            Conscrypt.setUseSessionTickets(sSLSocket, true);
            C0417n c0417n = C0417n.f1487a;
            Conscrypt.setApplicationProtocols(sSLSocket, (String[]) C0752e.m1611b(list).toArray(new String[0]));
        }
    }
}
