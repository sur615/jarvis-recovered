package p184y0;

import android.content.pm.PackageInfo;
import android.os.Build;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p180x0.AbstractC2292g;

/* renamed from: y0.p */
/* loaded from: classes.dex */
public final class C2342p extends AbstractC2329c {

    /* renamed from: d */
    public final Pattern f7763d;

    public C2342p() {
        super("ALGORITHMIC_DARKENING", "ALGORITHMIC_DARKENING");
        this.f7763d = Pattern.compile("\\A\\d+");
    }

    @Override // p184y0.AbstractC2329c
    /* renamed from: a */
    public final boolean mo4847a() {
        return Build.VERSION.SDK_INT >= 33;
    }

    @Override // p184y0.AbstractC2329c
    /* renamed from: b */
    public final boolean mo4848b() {
        boolean mo4848b = super.mo4848b();
        if (!mo4848b || Build.VERSION.SDK_INT >= 29) {
            return mo4848b;
        }
        int i = AbstractC2292g.f7650a;
        PackageInfo m4864a = AbstractC2334h.m4864a();
        if (m4864a == null) {
            return false;
        }
        Matcher matcher = this.f7763d.matcher(m4864a.versionName);
        return matcher.find() && Integer.parseInt(m4864a.versionName.substring(matcher.start(), matcher.end())) >= 105;
    }
}
