package p050N0;

import android.content.Context;
import com.jarvis.assistant.R;
import p070S2.AbstractC0730a;
import p092a.AbstractC0979a;

/* renamed from: N0.a */
/* loaded from: classes.dex */
public final class C0480a {

    /* renamed from: f */
    public static final int f1769f = (int) Math.round(5.1000000000000005d);

    /* renamed from: a */
    public final boolean f1770a;

    /* renamed from: b */
    public final int f1771b;

    /* renamed from: c */
    public final int f1772c;

    /* renamed from: d */
    public final int f1773d;

    /* renamed from: e */
    public final float f1774e;

    public C0480a(Context context) {
        boolean m2026M = AbstractC0979a.m2026M(context, R.attr.elevationOverlayEnabled, false);
        int m1595w = AbstractC0730a.m1595w(context, R.attr.elevationOverlayColor, 0);
        int m1595w2 = AbstractC0730a.m1595w(context, R.attr.elevationOverlayAccentColor, 0);
        int m1595w3 = AbstractC0730a.m1595w(context, R.attr.colorSurface, 0);
        float f3 = context.getResources().getDisplayMetrics().density;
        this.f1770a = m2026M;
        this.f1771b = m1595w;
        this.f1772c = m1595w2;
        this.f1773d = m1595w3;
        this.f1774e = f3;
    }
}
