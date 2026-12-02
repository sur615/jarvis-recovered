package p027G2;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.AbstractC1547i;
import p004B.C0031a;
import p011C2.C0114a;
import p011C2.C0129p;
import p011C2.C0138y;
import p015D2.AbstractC0170c;
import p017E0.C0178e;
import p039J2.C0377D;
import p039J2.C0378a;
import p088Y1.AbstractC0928h;
import p088Y1.AbstractC0935o;
import p092a.AbstractC0979a;
import p163s2.C2047h;

/* renamed from: G2.f */
/* loaded from: classes.dex */
public final class C0254f {

    /* renamed from: a */
    public final C0262n f914a;

    /* renamed from: b */
    public final C0114a f915b;

    /* renamed from: c */
    public final C0258j f916c;

    /* renamed from: d */
    public C0178e f917d;

    /* renamed from: e */
    public C0264p f918e;

    /* renamed from: f */
    public int f919f;

    /* renamed from: g */
    public int f920g;

    /* renamed from: h */
    public int f921h;

    /* renamed from: i */
    public C0138y f922i;

    public C0254f(C0262n c0262n, C0114a c0114a, C0258j c0258j) {
        AbstractC1547i.m3505e("connectionPool", c0262n);
        AbstractC1547i.m3505e("call", c0258j);
        this.f914a = c0262n;
        this.f915b = c0114a;
        this.f916c = c0258j;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0352 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02f8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r7v14, types: [java.lang.Object, java.util.List] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C0261m m629a(int i, int i3, int i4, int i5, boolean z2, boolean z3) {
        ArrayList arrayList;
        String str;
        int i6;
        List list;
        boolean contains;
        C0031a c0031a;
        Socket m642j;
        while (!this.f916c.f942p) {
            C0261m c0261m = this.f916c.f936j;
            if (c0261m != null) {
                synchronized (c0261m) {
                    try {
                        if (!c0261m.f957j && m630b(c0261m.f949b.f588a.f394h)) {
                            m642j = null;
                        }
                        m642j = this.f916c.m642j();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (this.f916c.f936j != null) {
                    if (m642j != null) {
                        throw new IllegalStateException("Check failed.");
                    }
                    if (!c0261m.m651i(z3)) {
                        return c0261m;
                    }
                    c0261m.m653k();
                    if (this.f922i == null) {
                        C0178e c0178e = this.f917d;
                        if (c0178e != null ? c0178e.m422b() : true) {
                            continue;
                        } else {
                            C0264p c0264p = this.f918e;
                            if (!(c0264p != null ? c0264p.m665i() : true)) {
                                throw new IOException("exhausted all routes");
                            }
                        }
                    }
                } else {
                    if (m642j != null) {
                        AbstractC0170c.m367d(m642j);
                    }
                    AbstractC1547i.m3505e("call", this.f916c);
                }
            }
            this.f919f = 0;
            this.f920g = 0;
            this.f921h = 0;
            if (this.f914a.m655a(this.f915b, this.f916c, null, false)) {
                c0261m = this.f916c.f936j;
                AbstractC1547i.m3502b(c0261m);
                AbstractC1547i.m3505e("call", this.f916c);
            } else {
                C0138y c0138y = this.f922i;
                try {
                    if (c0138y != null) {
                        this.f922i = null;
                    } else {
                        C0178e c0178e2 = this.f917d;
                        if (c0178e2 == null || !c0178e2.m422b()) {
                            C0264p c0264p2 = this.f918e;
                            if (c0264p2 == null) {
                                C0114a c0114a = this.f915b;
                                C0258j c0258j = this.f916c;
                                c0264p2 = new C0264p(c0114a, c0258j.f928b.f524B, c0258j);
                                this.f918e = c0264p2;
                            }
                            if (!c0264p2.m665i()) {
                                throw new NoSuchElementException();
                            }
                            arrayList = new ArrayList();
                            while (c0264p2.f971a < ((List) c0264p2.f975e).size()) {
                                boolean z4 = c0264p2.f971a < ((List) c0264p2.f975e).size();
                                C0114a c0114a2 = (C0114a) c0264p2.f972b;
                                if (!z4) {
                                    throw new SocketException("No route to " + c0114a2.f394h.f484d + "; exhausted proxy configurations: " + ((List) c0264p2.f975e));
                                }
                                List list2 = (List) c0264p2.f975e;
                                int i7 = c0264p2.f971a;
                                c0264p2.f971a = i7 + 1;
                                Proxy proxy = (Proxy) list2.get(i7);
                                ArrayList arrayList2 = new ArrayList();
                                c0264p2.f976f = arrayList2;
                                if (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
                                    C0129p c0129p = c0114a2.f394h;
                                    str = c0129p.f484d;
                                    i6 = c0129p.f485e;
                                } else {
                                    SocketAddress address = proxy.address();
                                    if (!(address instanceof InetSocketAddress)) {
                                        throw new IllegalArgumentException(("Proxy.address() is not an InetSocketAddress: " + address.getClass()).toString());
                                    }
                                    AbstractC1547i.m3504d("proxyAddress", address);
                                    InetSocketAddress inetSocketAddress = (InetSocketAddress) address;
                                    AbstractC1547i.m3505e("<this>", inetSocketAddress);
                                    InetAddress address2 = inetSocketAddress.getAddress();
                                    if (address2 == null) {
                                        str = inetSocketAddress.getHostName();
                                        AbstractC1547i.m3504d("hostName", str);
                                    } else {
                                        str = address2.getHostAddress();
                                        AbstractC1547i.m3504d("address.hostAddress", str);
                                    }
                                    i6 = inetSocketAddress.getPort();
                                }
                                if (1 > i6 || i6 >= 65536) {
                                    throw new SocketException("No route to " + str + ':' + i6 + "; port is out of range");
                                }
                                if (proxy.type() == Proxy.Type.SOCKS) {
                                    arrayList2.add(InetSocketAddress.createUnresolved(str, i6));
                                } else {
                                    byte[] bArr = AbstractC0170c.f640a;
                                    AbstractC1547i.m3505e("<this>", str);
                                    C2047h c2047h = AbstractC0170c.f645f;
                                    c2047h.getClass();
                                    if (c2047h.f6872b.matcher(str).matches()) {
                                        list = AbstractC0979a.m2020C(InetAddress.getByName(str));
                                    } else {
                                        AbstractC1547i.m3505e("call", (C0258j) c0264p2.f974d);
                                        c0114a2.f387a.getClass();
                                        try {
                                            InetAddress[] allByName = InetAddress.getAllByName(str);
                                            AbstractC1547i.m3504d("getAllByName(hostname)", allByName);
                                            List m1907c0 = AbstractC0928h.m1907c0(allByName);
                                            if (m1907c0.isEmpty()) {
                                                throw new UnknownHostException(c0114a2.f387a + " returned no addresses for " + str);
                                            }
                                            list = m1907c0;
                                        } catch (NullPointerException e) {
                                            UnknownHostException unknownHostException = new UnknownHostException("Broken system behaviour for dns lookup of ".concat(str));
                                            unknownHostException.initCause(e);
                                            throw unknownHostException;
                                        }
                                    }
                                    Iterator it = list.iterator();
                                    while (it.hasNext()) {
                                        arrayList2.add(new InetSocketAddress((InetAddress) it.next(), i6));
                                    }
                                }
                                Iterator it2 = c0264p2.f976f.iterator();
                                while (it2.hasNext()) {
                                    C0138y c0138y2 = new C0138y((C0114a) c0264p2.f972b, proxy, (InetSocketAddress) it2.next());
                                    C0031a c0031a2 = (C0031a) c0264p2.f973c;
                                    synchronized (c0031a2) {
                                        contains = ((LinkedHashSet) c0031a2.f95c).contains(c0138y2);
                                    }
                                    if (contains) {
                                        ((ArrayList) c0264p2.f977g).add(c0138y2);
                                    } else {
                                        arrayList.add(c0138y2);
                                    }
                                }
                                if (!arrayList.isEmpty()) {
                                    break;
                                }
                            }
                            if (arrayList.isEmpty()) {
                                AbstractC0935o.m1936l0(arrayList, (ArrayList) c0264p2.f977g);
                                ((ArrayList) c0264p2.f977g).clear();
                            }
                            C0178e c0178e3 = new C0178e(arrayList);
                            this.f917d = c0178e3;
                            if (this.f916c.f942p) {
                                throw new IOException("Canceled");
                            }
                            if (this.f914a.m655a(this.f915b, this.f916c, arrayList, false)) {
                                c0261m = this.f916c.f936j;
                                AbstractC1547i.m3502b(c0261m);
                                AbstractC1547i.m3505e("call", this.f916c);
                            } else {
                                if (!c0178e3.m422b()) {
                                    throw new NoSuchElementException();
                                }
                                int i8 = c0178e3.f653b;
                                c0178e3.f653b = i8 + 1;
                                c0138y = (C0138y) arrayList.get(i8);
                                c0261m = new C0261m(this.f914a, c0138y);
                                this.f916c.f944r = c0261m;
                                c0261m.m646c(i, i3, i4, i5, z2, this.f916c);
                                this.f916c.f944r = null;
                                c0031a = this.f916c.f928b.f524B;
                                synchronized (c0031a) {
                                    ((LinkedHashSet) c0031a.f95c).remove(c0138y);
                                }
                                if (this.f914a.m655a(this.f915b, this.f916c, arrayList, true)) {
                                    C0261m c0261m2 = this.f916c.f936j;
                                    AbstractC1547i.m3502b(c0261m2);
                                    this.f922i = c0138y;
                                    Socket socket = c0261m.f951d;
                                    AbstractC1547i.m3502b(socket);
                                    AbstractC0170c.m367d(socket);
                                    AbstractC1547i.m3505e("call", this.f916c);
                                    c0261m = c0261m2;
                                } else {
                                    synchronized (c0261m) {
                                        C0262n c0262n = this.f914a;
                                        c0262n.getClass();
                                        byte[] bArr2 = AbstractC0170c.f640a;
                                        c0262n.f968d.add(c0261m);
                                        c0262n.f966b.m533c(c0262n.f967c, 0L);
                                        this.f916c.m634b(c0261m);
                                    }
                                    AbstractC1547i.m3505e("call", this.f916c);
                                }
                            }
                        } else {
                            C0178e c0178e4 = this.f917d;
                            AbstractC1547i.m3502b(c0178e4);
                            if (!c0178e4.m422b()) {
                                throw new NoSuchElementException();
                            }
                            int i9 = c0178e4.f653b;
                            c0178e4.f653b = i9 + 1;
                            c0138y = (C0138y) ((ArrayList) c0178e4.f654c).get(i9);
                        }
                    }
                    c0261m.m646c(i, i3, i4, i5, z2, this.f916c);
                    this.f916c.f944r = null;
                    c0031a = this.f916c.f928b.f524B;
                    synchronized (c0031a) {
                    }
                } catch (Throwable th2) {
                    this.f916c.f944r = null;
                    throw th2;
                }
                arrayList = null;
                c0261m = new C0261m(this.f914a, c0138y);
                this.f916c.f944r = c0261m;
            }
            if (!c0261m.m651i(z3)) {
            }
        }
        throw new IOException("Canceled");
    }

    /* renamed from: b */
    public final boolean m630b(C0129p c0129p) {
        AbstractC1547i.m3505e("url", c0129p);
        C0129p c0129p2 = this.f915b.f394h;
        return c0129p.f485e == c0129p2.f485e && AbstractC1547i.m3501a(c0129p.f484d, c0129p2.f484d);
    }

    /* renamed from: c */
    public final void m631c(IOException iOException) {
        AbstractC1547i.m3505e("e", iOException);
        this.f922i = null;
        if ((iOException instanceof C0377D) && ((C0377D) iOException).f1323b == 8) {
            this.f919f++;
        } else if (iOException instanceof C0378a) {
            this.f920g++;
        } else {
            this.f921h++;
        }
    }
}
