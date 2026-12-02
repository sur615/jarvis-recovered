package p121h0;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;

/* renamed from: h0.b */
/* loaded from: classes.dex */
public final class C1449b {

    /* renamed from: a */
    public final C1450c f5365a = new C1450c();

    /* renamed from: b */
    public final LinkedHashMap f5366b = new LinkedHashMap();

    /* renamed from: c */
    public final LinkedHashSet f5367c = new LinkedHashSet();

    /* renamed from: d */
    public volatile boolean f5368d;

    /* renamed from: a */
    public static void m3411a(AutoCloseable autoCloseable) {
        if (autoCloseable != null) {
            try {
                autoCloseable.close();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }
}
