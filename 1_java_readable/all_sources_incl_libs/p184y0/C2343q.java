package p184y0;

import p175v2.AbstractC2221j;
import p180x0.AbstractC2292g;

/* renamed from: y0.q */
/* loaded from: classes.dex */
public final class C2343q extends C2328b {
    @Override // p184y0.AbstractC2329c
    /* renamed from: b */
    public final boolean mo4848b() {
        if (!super.mo4848b() || !AbstractC2221j.m4637b("MULTI_PROCESS")) {
            return false;
        }
        int i = AbstractC2292g.f7650a;
        if (AbstractC2344r.f7767d.mo4848b()) {
            return AbstractC2346t.f7769a.getStatics().isMultiProcessEnabled();
        }
        throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
    }
}
