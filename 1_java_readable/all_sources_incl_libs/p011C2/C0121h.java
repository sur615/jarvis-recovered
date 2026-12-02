package p011C2;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.jvm.internal.AbstractC1547i;

/* renamed from: C2.h */
/* loaded from: classes.dex */
public final class C0121h {

    /* renamed from: a */
    public boolean f441a = true;

    /* renamed from: b */
    public boolean f442b;

    /* renamed from: c */
    public Object f443c;

    /* renamed from: d */
    public Serializable f444d;

    /* renamed from: a */
    public C0122i m264a() {
        return new C0122i(this.f441a, this.f442b, (String[]) this.f443c, (String[]) this.f444d);
    }

    /* renamed from: b */
    public void m265b(C0120g... c0120gArr) {
        AbstractC1547i.m3505e("cipherSuites", c0120gArr);
        if (!this.f441a) {
            throw new IllegalArgumentException("no cipher suites for cleartext connections");
        }
        ArrayList arrayList = new ArrayList(c0120gArr.length);
        for (C0120g c0120g : c0120gArr) {
            arrayList.add(c0120g.f440a);
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        m266c((String[]) Arrays.copyOf(strArr, strArr.length));
    }

    /* renamed from: c */
    public void m266c(String... strArr) {
        AbstractC1547i.m3505e("cipherSuites", strArr);
        if (!this.f441a) {
            throw new IllegalArgumentException("no cipher suites for cleartext connections");
        }
        if (strArr.length == 0) {
            throw new IllegalArgumentException("At least one cipher suite is required");
        }
        this.f443c = (String[]) strArr.clone();
    }

    /* renamed from: d */
    public void m267d(EnumC0139z... enumC0139zArr) {
        if (!this.f441a) {
            throw new IllegalArgumentException("no TLS versions for cleartext connections");
        }
        ArrayList arrayList = new ArrayList(enumC0139zArr.length);
        for (EnumC0139z enumC0139z : enumC0139zArr) {
            arrayList.add(enumC0139z.f597b);
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        m268e((String[]) Arrays.copyOf(strArr, strArr.length));
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [java.io.Serializable, java.lang.String[]] */
    /* renamed from: e */
    public void m268e(String... strArr) {
        AbstractC1547i.m3505e("tlsVersions", strArr);
        if (!this.f441a) {
            throw new IllegalArgumentException("no TLS versions for cleartext connections");
        }
        if (strArr.length == 0) {
            throw new IllegalArgumentException("At least one TLS version is required");
        }
        this.f444d = (String[]) strArr.clone();
    }
}
