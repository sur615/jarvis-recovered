package p011C2;

import java.io.Closeable;
import java.nio.charset.Charset;
import java.util.regex.Pattern;
import p015D2.AbstractC0170c;
import p062Q2.C0686h;
import p062Q2.C0696r;
import p062Q2.InterfaceC0688j;
import p070S2.AbstractC0730a;
import p092a.AbstractC0979a;
import p163s2.AbstractC2040a;
import p163s2.AbstractC2057r;

/* renamed from: C2.x */
/* loaded from: classes.dex */
public final class C0137x implements Closeable {

    /* renamed from: b */
    public final /* synthetic */ int f584b;

    /* renamed from: c */
    public final long f585c;

    /* renamed from: d */
    public final Object f586d;

    /* renamed from: e */
    public final InterfaceC0688j f587e;

    public /* synthetic */ C0137x(Object obj, long j, InterfaceC0688j interfaceC0688j, int i) {
        this.f584b = i;
        this.f586d = obj;
        this.f585c = j;
        this.f587e = interfaceC0688j;
    }

    /* renamed from: a */
    public final long m300a() {
        switch (this.f584b) {
        }
        return this.f585c;
    }

    /* renamed from: b */
    public final InterfaceC0688j m301b() {
        switch (this.f584b) {
            case 0:
                return (C0686h) this.f587e;
            default:
                return (C0696r) this.f587e;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        AbstractC0170c.m366c(m301b());
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0047, code lost:
    
        if (r4 == null) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0043 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String m302f() {
        C0131r c0131r;
        Charset charset;
        String str;
        Object obj = this.f586d;
        InterfaceC0688j m301b = m301b();
        try {
            switch (this.f584b) {
                case 0:
                    c0131r = (C0131r) obj;
                    break;
                default:
                    String str2 = (String) obj;
                    if (str2 != null) {
                        Pattern pattern = C0131r.f490c;
                        try {
                            c0131r = AbstractC0979a.m2060w(str2);
                            break;
                        } catch (IllegalArgumentException unused) {
                        }
                    }
                    c0131r = null;
                    break;
            }
            if (c0131r != null) {
                charset = AbstractC2040a.f6851a;
                String[] strArr = c0131r.f493b;
                int i = 0;
                int m1598z = AbstractC0730a.m1598z(0, strArr.length - 1, 2);
                if (m1598z >= 0) {
                    while (!AbstractC2057r.m4316z0(strArr[i], "charset")) {
                        if (i != m1598z) {
                            i += 2;
                        }
                    }
                    str = strArr[i + 1];
                    if (str != null) {
                        try {
                            charset = Charset.forName(str);
                        } catch (IllegalArgumentException unused2) {
                        }
                    }
                }
                str = null;
                if (str != null) {
                }
            }
            charset = AbstractC2040a.f6851a;
            String mo1470j = m301b.mo1470j(AbstractC0170c.m382s(m301b, charset));
            AbstractC0730a.m1584l(m301b, null);
            return mo1470j;
        } finally {
        }
    }
}
