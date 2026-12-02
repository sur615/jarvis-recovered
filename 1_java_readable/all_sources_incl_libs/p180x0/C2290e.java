package p180x0;

/* renamed from: x0.e */
/* loaded from: classes.dex */
public final class C2290e {

    /* renamed from: a */
    public final String f7647a;

    /* renamed from: b */
    public final String f7648b;

    /* renamed from: c */
    public final C2289d f7649c;

    public C2290e(String str, C2289d c2289d) {
        if (str.isEmpty() || str.charAt(0) != '/') {
            throw new IllegalArgumentException("Path should start with a slash '/'.");
        }
        if (!str.endsWith("/")) {
            throw new IllegalArgumentException("Path should end with a slash '/'");
        }
        this.f7647a = "appassets.androidplatform.net";
        this.f7648b = str;
        this.f7649c = c2289d;
    }
}
