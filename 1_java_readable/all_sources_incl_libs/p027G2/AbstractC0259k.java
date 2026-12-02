package p027G2;

import java.net.Proxy;

/* renamed from: G2.k */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC0259k {

    /* renamed from: a */
    public static final /* synthetic */ int[] f945a;

    static {
        int[] iArr = new int[Proxy.Type.values().length];
        try {
            iArr[Proxy.Type.DIRECT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[Proxy.Type.HTTP.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f945a = iArr;
    }
}
