package p040K2;

import org.conscrypt.Conscrypt;

/* renamed from: K2.f */
/* loaded from: classes.dex */
public abstract class AbstractC0409f {
    /* renamed from: a */
    public static boolean m922a() {
        Conscrypt.Version version = Conscrypt.version();
        return version.major() != 2 ? version.major() > 2 : version.minor() != 1 ? version.minor() > 1 : version.patch() >= 0;
    }

    /* renamed from: b */
    public static boolean m923b() {
        return C0411h.f1472d;
    }
}
