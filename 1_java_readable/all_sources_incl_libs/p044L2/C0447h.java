package p044L2;

import com.jarvis.assistant.data.model.GeminiConstants;
import java.util.List;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.AbstractC1547i;
import org.bouncycastle.jsse.BCSSLParameters;
import org.bouncycastle.jsse.BCSSLSocket;
import p040K2.C0408e;
import p040K2.C0417n;
import p075U0.C0752e;

/* renamed from: L2.h */
/* loaded from: classes.dex */
public final class C0447h implements InterfaceC0453n {

    /* renamed from: a */
    public static final C0446g f1694a = new C0446g();

    @Override // p044L2.InterfaceC0453n
    /* renamed from: a */
    public final boolean mo1031a(SSLSocket sSLSocket) {
        return false;
    }

    @Override // p044L2.InterfaceC0453n
    /* renamed from: b */
    public final String mo1032b(SSLSocket sSLSocket) {
        String applicationProtocol = ((BCSSLSocket) sSLSocket).getApplicationProtocol();
        if (applicationProtocol == null ? true : AbstractC1547i.m3501a(applicationProtocol, GeminiConstants.RELEASE_API_KEY)) {
            return null;
        }
        return applicationProtocol;
    }

    @Override // p044L2.InterfaceC0453n
    /* renamed from: c */
    public final boolean mo1033c() {
        boolean z2 = C0408e.f1469d;
        return C0408e.f1469d;
    }

    @Override // p044L2.InterfaceC0453n
    /* renamed from: d */
    public final void mo1034d(SSLSocket sSLSocket, String str, List list) {
        AbstractC1547i.m3505e("protocols", list);
        if (mo1031a(sSLSocket)) {
            BCSSLSocket bCSSLSocket = (BCSSLSocket) sSLSocket;
            BCSSLParameters parameters = bCSSLSocket.getParameters();
            C0417n c0417n = C0417n.f1487a;
            parameters.setApplicationProtocols((String[]) C0752e.m1611b(list).toArray(new String[0]));
            bCSSLSocket.setParameters(parameters);
        }
    }
}
