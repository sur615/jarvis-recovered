package p039J2;

import com.jarvis.assistant.data.model.GeminiConstants;
import java.io.IOException;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AbstractC1547i;
import p062Q2.C0689k;

/* renamed from: J2.e */
/* loaded from: classes.dex */
public abstract class AbstractC0382e {

    /* renamed from: a */
    public static final C0379b[] f1349a;

    /* renamed from: b */
    public static final Map f1350b;

    static {
        C0379b c0379b = new C0379b(C0379b.f1329i, GeminiConstants.RELEASE_API_KEY);
        C0689k c0689k = C0379b.f1326f;
        C0379b c0379b2 = new C0379b(c0689k, "GET");
        C0379b c0379b3 = new C0379b(c0689k, "POST");
        C0689k c0689k2 = C0379b.f1327g;
        C0379b c0379b4 = new C0379b(c0689k2, "/");
        C0379b c0379b5 = new C0379b(c0689k2, "/index.html");
        C0689k c0689k3 = C0379b.f1328h;
        C0379b c0379b6 = new C0379b(c0689k3, "http");
        C0379b c0379b7 = new C0379b(c0689k3, "https");
        C0689k c0689k4 = C0379b.f1325e;
        C0379b[] c0379bArr = {c0379b, c0379b2, c0379b3, c0379b4, c0379b5, c0379b6, c0379b7, new C0379b(c0689k4, "200"), new C0379b(c0689k4, "204"), new C0379b(c0689k4, "206"), new C0379b(c0689k4, "304"), new C0379b(c0689k4, "400"), new C0379b(c0689k4, "404"), new C0379b(c0689k4, "500"), new C0379b("accept-charset", GeminiConstants.RELEASE_API_KEY), new C0379b("accept-encoding", "gzip, deflate"), new C0379b("accept-language", GeminiConstants.RELEASE_API_KEY), new C0379b("accept-ranges", GeminiConstants.RELEASE_API_KEY), new C0379b("accept", GeminiConstants.RELEASE_API_KEY), new C0379b("access-control-allow-origin", GeminiConstants.RELEASE_API_KEY), new C0379b("age", GeminiConstants.RELEASE_API_KEY), new C0379b("allow", GeminiConstants.RELEASE_API_KEY), new C0379b("authorization", GeminiConstants.RELEASE_API_KEY), new C0379b("cache-control", GeminiConstants.RELEASE_API_KEY), new C0379b("content-disposition", GeminiConstants.RELEASE_API_KEY), new C0379b("content-encoding", GeminiConstants.RELEASE_API_KEY), new C0379b("content-language", GeminiConstants.RELEASE_API_KEY), new C0379b("content-length", GeminiConstants.RELEASE_API_KEY), new C0379b("content-location", GeminiConstants.RELEASE_API_KEY), new C0379b("content-range", GeminiConstants.RELEASE_API_KEY), new C0379b("content-type", GeminiConstants.RELEASE_API_KEY), new C0379b("cookie", GeminiConstants.RELEASE_API_KEY), new C0379b("date", GeminiConstants.RELEASE_API_KEY), new C0379b("etag", GeminiConstants.RELEASE_API_KEY), new C0379b("expect", GeminiConstants.RELEASE_API_KEY), new C0379b("expires", GeminiConstants.RELEASE_API_KEY), new C0379b("from", GeminiConstants.RELEASE_API_KEY), new C0379b("host", GeminiConstants.RELEASE_API_KEY), new C0379b("if-match", GeminiConstants.RELEASE_API_KEY), new C0379b("if-modified-since", GeminiConstants.RELEASE_API_KEY), new C0379b("if-none-match", GeminiConstants.RELEASE_API_KEY), new C0379b("if-range", GeminiConstants.RELEASE_API_KEY), new C0379b("if-unmodified-since", GeminiConstants.RELEASE_API_KEY), new C0379b("last-modified", GeminiConstants.RELEASE_API_KEY), new C0379b("link", GeminiConstants.RELEASE_API_KEY), new C0379b("location", GeminiConstants.RELEASE_API_KEY), new C0379b("max-forwards", GeminiConstants.RELEASE_API_KEY), new C0379b("proxy-authenticate", GeminiConstants.RELEASE_API_KEY), new C0379b("proxy-authorization", GeminiConstants.RELEASE_API_KEY), new C0379b("range", GeminiConstants.RELEASE_API_KEY), new C0379b("referer", GeminiConstants.RELEASE_API_KEY), new C0379b("refresh", GeminiConstants.RELEASE_API_KEY), new C0379b("retry-after", GeminiConstants.RELEASE_API_KEY), new C0379b("server", GeminiConstants.RELEASE_API_KEY), new C0379b("set-cookie", GeminiConstants.RELEASE_API_KEY), new C0379b("strict-transport-security", GeminiConstants.RELEASE_API_KEY), new C0379b("transfer-encoding", GeminiConstants.RELEASE_API_KEY), new C0379b("user-agent", GeminiConstants.RELEASE_API_KEY), new C0379b("vary", GeminiConstants.RELEASE_API_KEY), new C0379b("via", GeminiConstants.RELEASE_API_KEY), new C0379b("www-authenticate", GeminiConstants.RELEASE_API_KEY)};
        f1349a = c0379bArr;
        LinkedHashMap linkedHashMap = new LinkedHashMap(61);
        for (int i = 0; i < 61; i++) {
            if (!linkedHashMap.containsKey(c0379bArr[i].f1330a)) {
                linkedHashMap.put(c0379bArr[i].f1330a, Integer.valueOf(i));
            }
        }
        Map unmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        AbstractC1547i.m3504d("unmodifiableMap(result)", unmodifiableMap);
        f1350b = unmodifiableMap;
    }

    /* renamed from: a */
    public static void m812a(C0689k c0689k) {
        AbstractC1547i.m3505e("name", c0689k);
        int mo1489c = c0689k.mo1489c();
        for (int i = 0; i < mo1489c; i++) {
            byte mo1492f = c0689k.mo1492f(i);
            if (65 <= mo1492f && mo1492f < 91) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: ".concat(c0689k.m1496j()));
            }
        }
    }
}
