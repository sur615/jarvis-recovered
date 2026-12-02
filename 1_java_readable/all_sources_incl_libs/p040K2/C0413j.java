package p040K2;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.AbstractC1547i;
import p011C2.EnumC0134u;
import p088Y1.AbstractC0931k;

/* renamed from: K2.j */
/* loaded from: classes.dex */
public final class C0413j extends C0417n {

    /* renamed from: c */
    public final Method f1477c;

    /* renamed from: d */
    public final Method f1478d;

    /* renamed from: e */
    public final Method f1479e;

    /* renamed from: f */
    public final Class f1480f;

    /* renamed from: g */
    public final Class f1481g;

    public C0413j(Method method, Method method2, Method method3, Class cls, Class cls2) {
        this.f1477c = method;
        this.f1478d = method2;
        this.f1479e = method3;
        this.f1480f = cls;
        this.f1481g = cls2;
    }

    @Override // p040K2.C0417n
    /* renamed from: a */
    public final void mo925a(SSLSocket sSLSocket) {
        try {
            this.f1479e.invoke(null, sSLSocket);
        } catch (IllegalAccessException e) {
            throw new AssertionError("failed to remove ALPN", e);
        } catch (InvocationTargetException e3) {
            throw new AssertionError("failed to remove ALPN", e3);
        }
    }

    @Override // p040K2.C0417n
    /* renamed from: d */
    public final void mo850d(SSLSocket sSLSocket, String str, List list) {
        AbstractC1547i.m3505e("protocols", list);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((EnumC0134u) obj) != EnumC0134u.f550c) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(AbstractC0931k.m1935k0(arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((EnumC0134u) it.next()).f557b);
        }
        try {
            this.f1477c.invoke(null, sSLSocket, Proxy.newProxyInstance(C0417n.class.getClassLoader(), new Class[]{this.f1480f, this.f1481g}, new C0412i(arrayList2)));
        } catch (IllegalAccessException e) {
            throw new AssertionError("failed to set ALPN", e);
        } catch (InvocationTargetException e3) {
            throw new AssertionError("failed to set ALPN", e3);
        }
    }

    @Override // p040K2.C0417n
    /* renamed from: f */
    public final String mo851f(SSLSocket sSLSocket) {
        try {
            InvocationHandler invocationHandler = Proxy.getInvocationHandler(this.f1478d.invoke(null, sSLSocket));
            AbstractC1547i.m3503c("null cannot be cast to non-null type okhttp3.internal.platform.Jdk8WithJettyBootPlatform.AlpnProvider", invocationHandler);
            C0412i c0412i = (C0412i) invocationHandler;
            boolean z2 = c0412i.f1475b;
            if (!z2 && c0412i.f1476c == null) {
                C0417n.m1008i("ALPN callback dropped: HTTP/2 is disabled. Is alpn-boot on the boot class path?", 4, null);
                return null;
            }
            if (z2) {
                return null;
            }
            return c0412i.f1476c;
        } catch (IllegalAccessException e) {
            throw new AssertionError("failed to get ALPN selected protocol", e);
        } catch (InvocationTargetException e3) {
            throw new AssertionError("failed to get ALPN selected protocol", e3);
        }
    }
}
