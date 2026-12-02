package p143n1;

import java.security.GeneralSecurityException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import p030H1.C0306m;

/* renamed from: n1.k */
/* loaded from: classes.dex */
public final class C1885k extends ThreadLocal {

    /* renamed from: a */
    public final /* synthetic */ C0306m f6514a;

    public C1885k(C0306m c0306m) {
        this.f6514a = c0306m;
    }

    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        C0306m c0306m = this.f6514a;
        try {
            C1883i c1883i = C1883i.f6512c;
            Mac mac = (Mac) c1883i.f6513a.m4143a((String) c0306m.f1076c);
            mac.init((SecretKeySpec) c0306m.f1077d);
            return mac;
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException(e);
        }
    }
}
