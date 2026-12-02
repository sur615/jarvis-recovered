package p044L2;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.AbstractC1547i;
import p040K2.C0406c;
import p040K2.C0417n;
import p075U0.C0752e;
import p163s2.AbstractC2040a;

/* renamed from: L2.f */
/* loaded from: classes.dex */
public class C0445f implements InterfaceC0453n {

    /* renamed from: f */
    public static final C0444e f1688f = new C0444e();

    /* renamed from: a */
    public final Class f1689a;

    /* renamed from: b */
    public final Method f1690b;

    /* renamed from: c */
    public final Method f1691c;

    /* renamed from: d */
    public final Method f1692d;

    /* renamed from: e */
    public final Method f1693e;

    public C0445f(Class cls) {
        this.f1689a = cls;
        Method declaredMethod = cls.getDeclaredMethod("setUseSessionTickets", Boolean.TYPE);
        AbstractC1547i.m3504d("sslSocketClass.getDeclar…:class.javaPrimitiveType)", declaredMethod);
        this.f1690b = declaredMethod;
        this.f1691c = cls.getMethod("setHostname", String.class);
        this.f1692d = cls.getMethod("getAlpnSelectedProtocol", null);
        this.f1693e = cls.getMethod("setAlpnProtocols", byte[].class);
    }

    @Override // p044L2.InterfaceC0453n
    /* renamed from: a */
    public final boolean mo1031a(SSLSocket sSLSocket) {
        return this.f1689a.isInstance(sSLSocket);
    }

    @Override // p044L2.InterfaceC0453n
    /* renamed from: b */
    public final String mo1032b(SSLSocket sSLSocket) {
        if (!this.f1689a.isInstance(sSLSocket)) {
            return null;
        }
        try {
            byte[] bArr = (byte[]) this.f1692d.invoke(sSLSocket, null);
            if (bArr != null) {
                return new String(bArr, AbstractC2040a.f6851a);
            }
            return null;
        } catch (IllegalAccessException e) {
            throw new AssertionError(e);
        } catch (InvocationTargetException e3) {
            Throwable cause = e3.getCause();
            if ((cause instanceof NullPointerException) && AbstractC1547i.m3501a(((NullPointerException) cause).getMessage(), "ssl == null")) {
                return null;
            }
            throw new AssertionError(e3);
        }
    }

    @Override // p044L2.InterfaceC0453n
    /* renamed from: c */
    public final boolean mo1033c() {
        boolean z2 = C0406c.f1461e;
        return C0406c.f1461e;
    }

    @Override // p044L2.InterfaceC0453n
    /* renamed from: d */
    public final void mo1034d(SSLSocket sSLSocket, String str, List list) {
        AbstractC1547i.m3505e("protocols", list);
        if (this.f1689a.isInstance(sSLSocket)) {
            try {
                this.f1690b.invoke(sSLSocket, Boolean.TRUE);
                if (str != null) {
                    this.f1691c.invoke(sSLSocket, str);
                }
                Method method = this.f1693e;
                C0417n c0417n = C0417n.f1487a;
                method.invoke(sSLSocket, C0752e.m1613g(list));
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            } catch (InvocationTargetException e3) {
                throw new AssertionError(e3);
            }
        }
    }
}
