package p126i2;

import java.io.File;
import p092a.AbstractC0979a;

/* renamed from: i2.i */
/* loaded from: classes.dex */
public abstract class AbstractC1497i extends AbstractC0979a {
    /* renamed from: e0 */
    public static void m3465e0(File file) {
        EnumC1496h enumC1496h = EnumC1496h.f5475b;
        C1493e c1493e = new C1493e(new C1495g(file));
        while (true) {
            boolean z2 = true;
            while (c1493e.hasNext()) {
                File file2 = (File) c1493e.next();
                if (file2.delete() || !file2.exists()) {
                    if (z2) {
                        break;
                    }
                }
                z2 = false;
            }
            return;
        }
    }
}
