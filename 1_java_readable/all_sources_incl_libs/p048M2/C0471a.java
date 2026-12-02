package p048M2;

import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.util.List;
import p092a.AbstractC0979a;

/* renamed from: M2.a */
/* loaded from: classes.dex */
public final class C0471a extends ProxySelector {

    /* renamed from: a */
    public static final C0471a f1749a = new C0471a();

    @Override // java.net.ProxySelector
    public final void connectFailed(URI uri, SocketAddress socketAddress, IOException iOException) {
    }

    @Override // java.net.ProxySelector
    public final List select(URI uri) {
        if (uri != null) {
            return AbstractC0979a.m2020C(Proxy.NO_PROXY);
        }
        throw new IllegalArgumentException("uri must not be null");
    }
}
