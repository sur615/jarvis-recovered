package p011C2;

import java.net.ProxySelector;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.AbstractC1547i;
import p004B.C0031a;
import p004B.C0040j;
import p015D2.AbstractC0170c;
import p015D2.C0168a;
import p054O2.C0504c;
import p070S2.AbstractC0730a;

/* renamed from: C2.s */
/* loaded from: classes.dex */
public final class C0132s {

    /* renamed from: A */
    public C0031a f494A;

    /* renamed from: a */
    public C0040j f495a = new C0040j(2);

    /* renamed from: b */
    public C0031a f496b = new C0031a(2);

    /* renamed from: c */
    public final ArrayList f497c = new ArrayList();

    /* renamed from: d */
    public final ArrayList f498d = new ArrayList();

    /* renamed from: e */
    public C0168a f499e = new C0168a(0);

    /* renamed from: f */
    public boolean f500f = true;

    /* renamed from: g */
    public C0115b f501g;

    /* renamed from: h */
    public boolean f502h;

    /* renamed from: i */
    public boolean f503i;

    /* renamed from: j */
    public C0115b f504j;

    /* renamed from: k */
    public C0115b f505k;

    /* renamed from: l */
    public ProxySelector f506l;

    /* renamed from: m */
    public C0115b f507m;

    /* renamed from: n */
    public SocketFactory f508n;

    /* renamed from: o */
    public SSLSocketFactory f509o;

    /* renamed from: p */
    public X509TrustManager f510p;

    /* renamed from: q */
    public List f511q;

    /* renamed from: r */
    public List f512r;

    /* renamed from: s */
    public C0504c f513s;

    /* renamed from: t */
    public C0118e f514t;

    /* renamed from: u */
    public AbstractC0730a f515u;

    /* renamed from: v */
    public int f516v;

    /* renamed from: w */
    public int f517w;

    /* renamed from: x */
    public int f518x;

    /* renamed from: y */
    public int f519y;

    /* renamed from: z */
    public long f520z;

    public C0132s() {
        C0115b c0115b = C0115b.f397a;
        this.f501g = c0115b;
        this.f502h = true;
        this.f503i = true;
        this.f504j = C0115b.f398b;
        this.f505k = C0115b.f399c;
        this.f507m = c0115b;
        SocketFactory socketFactory = SocketFactory.getDefault();
        AbstractC1547i.m3504d("getDefault()", socketFactory);
        this.f508n = socketFactory;
        this.f511q = C0133t.f522D;
        this.f512r = C0133t.f521C;
        this.f513s = C0504c.f1902a;
        this.f514t = C0118e.f418c;
        this.f516v = 10000;
        this.f517w = 10000;
        this.f518x = 10000;
        this.f520z = 1024L;
    }

    /* renamed from: a */
    public final void m292a(long j, TimeUnit timeUnit) {
        AbstractC1547i.m3505e("unit", timeUnit);
        this.f516v = AbstractC0170c.m365b("timeout", j, timeUnit);
    }

    /* renamed from: b */
    public final void m293b(long j, TimeUnit timeUnit) {
        AbstractC1547i.m3505e("unit", timeUnit);
        this.f517w = AbstractC0170c.m365b("timeout", j, timeUnit);
    }
}
