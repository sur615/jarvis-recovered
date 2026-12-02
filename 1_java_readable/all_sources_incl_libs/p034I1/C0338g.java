package p034I1;

import android.util.Base64;
import androidx.lifecycle.AbstractC1032d0;
import androidx.lifecycle.C1009J;
import androidx.lifecycle.C1040h0;
import androidx.lifecycle.InterfaceC1036f0;
import com.jarvis.assistant.data.memory.MemoryDatabase_Impl;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.AbstractC1547i;
import kotlin.jvm.internal.C1542d;
import p004B.C0040j;
import p011C2.C0127n;
import p011C2.C0129p;
import p040K2.AbstractC0415l;
import p061Q1.C0639J;
import p085X1.C0908d;
import p085X1.InterfaceC0907c;
import p088Y1.AbstractC0930j;
import p117g0.C1402c;

/* renamed from: I1.g */
/* loaded from: classes.dex */
public final class C0338g implements InterfaceC0907c {

    /* renamed from: b */
    public final /* synthetic */ int f1170b = 1;

    /* renamed from: c */
    public final Object f1171c;

    /* renamed from: d */
    public final Object f1172d;

    /* renamed from: e */
    public final Object f1173e;

    /* renamed from: f */
    public final Object f1174f;

    /* renamed from: g */
    public Object f1175g;

    public C0338g(C0129p c0129p, String str, C0127n c0127n, AbstractC0415l abstractC0415l, Map map) {
        AbstractC1547i.m3505e("url", c0129p);
        AbstractC1547i.m3505e("method", str);
        this.f1171c = c0129p;
        this.f1172d = str;
        this.f1173e = c0127n;
        this.f1174f = map;
    }

    /* renamed from: a */
    public C0040j m717a() {
        C0040j c0040j = new C0040j();
        c0040j.f120e = new LinkedHashMap();
        c0040j.f117b = (C0129p) this.f1171c;
        c0040j.f118c = (String) this.f1172d;
        Map map = (Map) this.f1174f;
        c0040j.f120e = map.isEmpty() ? new LinkedHashMap() : new LinkedHashMap(map);
        c0040j.f119d = ((C0127n) this.f1173e).m279h();
        return c0040j;
    }

    @Override // p085X1.InterfaceC0907c
    public Object getValue() {
        AbstractC1032d0 abstractC1032d0 = (AbstractC1032d0) this.f1175g;
        if (abstractC1032d0 != null) {
            return abstractC1032d0;
        }
        C1040h0 mo2234d = ((C0639J) this.f1172d).f2176c.mo2234d();
        InterfaceC1036f0 interfaceC1036f0 = (InterfaceC1036f0) ((C0639J) this.f1173e).invoke();
        C1402c mo2235a = ((C0639J) this.f1174f).f2176c.mo2235a();
        AbstractC1547i.m3505e("factory", interfaceC1036f0);
        AbstractC1032d0 m2201a = new C1009J(mo2234d, interfaceC1036f0, mo2235a).m2201a((C1542d) this.f1171c);
        this.f1175g = m2201a;
        return m2201a;
    }

    public String toString() {
        switch (this.f1170b) {
            case 1:
                StringBuilder sb = new StringBuilder("Request{method=");
                sb.append((String) this.f1172d);
                sb.append(", url=");
                sb.append((C0129p) this.f1171c);
                C0127n c0127n = (C0127n) this.f1173e;
                if (c0127n.size() != 0) {
                    sb.append(", headers=[");
                    int i = 0;
                    for (Object obj : c0127n) {
                        int i3 = i + 1;
                        if (i < 0) {
                            AbstractC0930j.m1934j0();
                            throw null;
                        }
                        C0908d c0908d = (C0908d) obj;
                        String str = (String) c0908d.f3059b;
                        String str2 = (String) c0908d.f3060c;
                        if (i > 0) {
                            sb.append(", ");
                        }
                        sb.append(str);
                        sb.append(':');
                        sb.append(str2);
                        i = i3;
                    }
                    sb.append(']');
                }
                Map map = (Map) this.f1174f;
                if (!map.isEmpty()) {
                    sb.append(", tags=");
                    sb.append(map);
                }
                sb.append('}');
                String sb2 = sb.toString();
                AbstractC1547i.m3504d("StringBuilder().apply(builderAction).toString()", sb2);
                return sb2;
            case 2:
                StringBuilder sb3 = new StringBuilder();
                sb3.append("FontRequest {mProviderAuthority: " + ((String) this.f1171c) + ", mProviderPackage: " + ((String) this.f1172d) + ", mQuery: " + ((String) this.f1173e) + ", mCertificates:");
                int i4 = 0;
                while (true) {
                    List list = (List) this.f1174f;
                    if (i4 >= list.size()) {
                        sb3.append("}mCertificatesArray: 0");
                        return sb3.toString();
                    }
                    sb3.append(" [");
                    List list2 = (List) list.get(i4);
                    for (int i5 = 0; i5 < list2.size(); i5++) {
                        sb3.append(" \"");
                        sb3.append(Base64.encodeToString((byte[]) list2.get(i5), 0));
                        sb3.append("\"");
                    }
                    sb3.append(" ]");
                    i4++;
                }
            default:
                return super.toString();
        }
    }

    public C0338g(C1542d c1542d, C0639J c0639j, C0639J c0639j2, C0639J c0639j3) {
        this.f1171c = c1542d;
        this.f1172d = c0639j;
        this.f1173e = c0639j2;
        this.f1174f = c0639j3;
    }

    public C0338g(MemoryDatabase_Impl memoryDatabase_Impl) {
        this.f1171c = memoryDatabase_Impl;
        this.f1172d = new C0334c(memoryDatabase_Impl);
        new C0335d(memoryDatabase_Impl, 0);
        this.f1173e = new C0335d(memoryDatabase_Impl, 1);
        this.f1174f = new C0336e(memoryDatabase_Impl, 0);
        this.f1175g = new C0336e(memoryDatabase_Impl, 1);
        new C0336e(memoryDatabase_Impl, 2);
    }

    public C0338g(String str, String str2, String str3, List list) {
        str.getClass();
        this.f1171c = str;
        str2.getClass();
        this.f1172d = str2;
        this.f1173e = str3;
        list.getClass();
        this.f1174f = list;
        this.f1175g = str + "-" + str2 + "-" + str3;
    }
}
