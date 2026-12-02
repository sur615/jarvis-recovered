package p011C2;

import java.net.InetSocketAddress;
import java.net.Proxy;
import kotlin.jvm.internal.AbstractC1547i;

/* renamed from: C2.y */
/* loaded from: classes.dex */
public final class C0138y {

    /* renamed from: a */
    public final C0114a f588a;

    /* renamed from: b */
    public final Proxy f589b;

    /* renamed from: c */
    public final InetSocketAddress f590c;

    public C0138y(C0114a c0114a, Proxy proxy, InetSocketAddress inetSocketAddress) {
        AbstractC1547i.m3505e("socketAddress", inetSocketAddress);
        this.f588a = c0114a;
        this.f589b = proxy;
        this.f590c = inetSocketAddress;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0138y) {
            C0138y c0138y = (C0138y) obj;
            if (AbstractC1547i.m3501a(c0138y.f588a, this.f588a) && AbstractC1547i.m3501a(c0138y.f589b, this.f589b) && AbstractC1547i.m3501a(c0138y.f590c, this.f590c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f590c.hashCode() + ((this.f589b.hashCode() + ((this.f588a.hashCode() + 527) * 31)) * 31);
    }

    public final String toString() {
        return "Route{" + this.f590c + '}';
    }
}
