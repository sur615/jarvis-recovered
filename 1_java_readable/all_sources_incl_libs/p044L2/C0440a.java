package p044L2;

import android.net.ssl.SSLSockets;
import android.os.Build;
import com.jarvis.assistant.data.model.GeminiConstants;
import java.io.IOException;
import java.util.List;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.AbstractC1547i;
import p040K2.C0417n;
import p075U0.C0752e;

/* renamed from: L2.a */
/* loaded from: classes.dex */
public final class C0440a implements InterfaceC0453n {
    @Override // p044L2.InterfaceC0453n
    /* renamed from: a */
    public final boolean mo1031a(SSLSocket sSLSocket) {
        boolean isSupportedSocket;
        isSupportedSocket = SSLSockets.isSupportedSocket(sSLSocket);
        return isSupportedSocket;
    }

    @Override // p044L2.InterfaceC0453n
    /* renamed from: b */
    public final String mo1032b(SSLSocket sSLSocket) {
        String applicationProtocol;
        applicationProtocol = sSLSocket.getApplicationProtocol();
        if (applicationProtocol == null ? true : applicationProtocol.equals(GeminiConstants.RELEASE_API_KEY)) {
            return null;
        }
        return applicationProtocol;
    }

    @Override // p044L2.InterfaceC0453n
    /* renamed from: c */
    public final boolean mo1033c() {
        C0417n c0417n = C0417n.f1487a;
        return C0752e.m1625w() && Build.VERSION.SDK_INT >= 29;
    }

    @Override // p044L2.InterfaceC0453n
    /* renamed from: d */
    public final void mo1034d(SSLSocket sSLSocket, String str, List list) {
        AbstractC1547i.m3505e("protocols", list);
        try {
            SSLSockets.setUseSessionTickets(sSLSocket, true);
            SSLParameters sSLParameters = sSLSocket.getSSLParameters();
            C0417n c0417n = C0417n.f1487a;
            sSLParameters.setApplicationProtocols((String[]) C0752e.m1611b(list).toArray(new String[0]));
            sSLSocket.setSSLParameters(sSLParameters);
        } catch (IllegalArgumentException e) {
            throw new IOException("Android internal error", e);
        }
    }
}
