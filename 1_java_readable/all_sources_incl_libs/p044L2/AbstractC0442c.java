package p044L2;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import p011C2.C0133t;
import p023F2.C0225d;
import p039J2.AbstractC0383f;
import p088Y1.AbstractC0942v;
import p088Y1.C0939s;

/* renamed from: L2.c */
/* loaded from: classes.dex */
public abstract class AbstractC0442c {

    /* renamed from: a */
    public static final CopyOnWriteArraySet f1685a = new CopyOnWriteArraySet();

    /* renamed from: b */
    public static final Map f1686b;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Package r22 = C0133t.class.getPackage();
        String name = r22 != null ? r22.getName() : null;
        if (name != null) {
            linkedHashMap.put(name, "OkHttp");
        }
        linkedHashMap.put(C0133t.class.getName(), "okhttp.OkHttpClient");
        linkedHashMap.put(AbstractC0383f.class.getName(), "okhttp.Http2");
        linkedHashMap.put(C0225d.class.getName(), "okhttp.TaskRunner");
        linkedHashMap.put("okhttp3.mockwebserver.MockWebServer", "okhttp.MockWebServer");
        int size = linkedHashMap.size();
        f1686b = size != 0 ? size != 1 ? new LinkedHashMap(linkedHashMap) : AbstractC0942v.m1941x0(linkedHashMap) : C0939s.f3125b;
    }
}
