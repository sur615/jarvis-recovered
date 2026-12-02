package p011C2;

import com.jarvis.assistant.data.model.GeminiConstants;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.AbstractC1547i;

/* renamed from: C2.c */
/* loaded from: classes.dex */
public final class C0116c {

    /* renamed from: n */
    public static final /* synthetic */ int f400n = 0;

    /* renamed from: a */
    public final boolean f401a;

    /* renamed from: b */
    public final boolean f402b;

    /* renamed from: c */
    public final int f403c;

    /* renamed from: d */
    public final int f404d;

    /* renamed from: e */
    public final boolean f405e;

    /* renamed from: f */
    public final boolean f406f;

    /* renamed from: g */
    public final boolean f407g;

    /* renamed from: h */
    public final int f408h;

    /* renamed from: i */
    public final int f409i;

    /* renamed from: j */
    public final boolean f410j;

    /* renamed from: k */
    public final boolean f411k;

    /* renamed from: l */
    public final boolean f412l;

    /* renamed from: m */
    public String f413m;

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        AbstractC1547i.m3505e("timeUnit", timeUnit);
        timeUnit.toSeconds(Integer.MAX_VALUE);
    }

    public C0116c(boolean z2, boolean z3, int i, int i3, boolean z4, boolean z5, boolean z6, int i4, int i5, boolean z7, boolean z8, boolean z9, String str) {
        this.f401a = z2;
        this.f402b = z3;
        this.f403c = i;
        this.f404d = i3;
        this.f405e = z4;
        this.f406f = z5;
        this.f407g = z6;
        this.f408h = i4;
        this.f409i = i5;
        this.f410j = z7;
        this.f411k = z8;
        this.f412l = z9;
        this.f413m = str;
    }

    public final String toString() {
        String str = this.f413m;
        if (str != null) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        if (this.f401a) {
            sb.append("no-cache, ");
        }
        if (this.f402b) {
            sb.append("no-store, ");
        }
        int i = this.f403c;
        if (i != -1) {
            sb.append("max-age=");
            sb.append(i);
            sb.append(", ");
        }
        int i3 = this.f404d;
        if (i3 != -1) {
            sb.append("s-maxage=");
            sb.append(i3);
            sb.append(", ");
        }
        if (this.f405e) {
            sb.append("private, ");
        }
        if (this.f406f) {
            sb.append("public, ");
        }
        if (this.f407g) {
            sb.append("must-revalidate, ");
        }
        int i4 = this.f408h;
        if (i4 != -1) {
            sb.append("max-stale=");
            sb.append(i4);
            sb.append(", ");
        }
        int i5 = this.f409i;
        if (i5 != -1) {
            sb.append("min-fresh=");
            sb.append(i5);
            sb.append(", ");
        }
        if (this.f410j) {
            sb.append("only-if-cached, ");
        }
        if (this.f411k) {
            sb.append("no-transform, ");
        }
        if (this.f412l) {
            sb.append("immutable, ");
        }
        if (sb.length() == 0) {
            return GeminiConstants.RELEASE_API_KEY;
        }
        sb.delete(sb.length() - 2, sb.length());
        String sb2 = sb.toString();
        AbstractC1547i.m3504d("StringBuilder().apply(builderAction).toString()", sb2);
        this.f413m = sb2;
        return sb2;
    }
}
