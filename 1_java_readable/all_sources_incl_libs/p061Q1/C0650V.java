package p061Q1;

import android.app.Application;
import androidx.lifecycle.AbstractC1023Y;
import androidx.lifecycle.AbstractC1025a;
import com.jarvis.assistant.JarvisApp;
import com.jarvis.assistant.background.JarvisConversationService;
import com.jarvis.assistant.data.model.GeminiConstants;
import kotlin.jvm.internal.AbstractC1547i;
import p038J1.C0373b;
import p135l0.C1606d;
import p167t2.AbstractC2103C;
import p167t2.AbstractC2168v;
import p167t2.C2151m0;
import p178w2.AbstractC2265r;
import p178w2.C2264q;
import p178w2.C2269v;

/* renamed from: Q1.V */
/* loaded from: classes.dex */
public final class C0650V extends AbstractC1025a {

    /* renamed from: c */
    public final C0373b f2200c;

    /* renamed from: d */
    public final C1606d f2201d;

    /* renamed from: e */
    public final C1606d f2202e;

    /* renamed from: f */
    public final C1606d f2203f;

    /* renamed from: g */
    public final C1606d f2204g;

    /* renamed from: h */
    public final C1606d f2205h;

    /* renamed from: i */
    public final C2269v f2206i;

    /* renamed from: j */
    public final C1606d f2207j;

    /* renamed from: k */
    public final C2269v f2208k;

    /* renamed from: l */
    public final C1606d f2209l;

    /* renamed from: m */
    public final C2269v f2210m;

    /* renamed from: n */
    public final C2269v f2211n;

    /* renamed from: o */
    public final C2264q f2212o;

    /* renamed from: p */
    public final C1606d f2213p;

    /* renamed from: q */
    public final C2151m0 f2214q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0650V(Application application) {
        super(application);
        AbstractC1547i.m3505e("application", application);
        JarvisApp jarvisApp = (JarvisApp) application;
        C0373b m3010d = jarvisApp.m3010d();
        this.f2200c = m3010d;
        this.f2201d = JarvisConversationService.f4622E0;
        this.f2202e = JarvisConversationService.f4628K0;
        this.f2203f = JarvisConversationService.f4633P0;
        this.f2204g = JarvisConversationService.f4626I0;
        this.f2205h = (C1606d) jarvisApp.m3007a().f887d;
        C2269v m4744b = AbstractC2265r.m4744b(Boolean.valueOf(m3010d.f1314a.getBoolean("key_mic_muted", false)));
        this.f2206i = m4744b;
        this.f2207j = new C1606d(11, m4744b);
        C2269v m4744b2 = AbstractC2265r.m4744b("READY");
        this.f2208k = m4744b2;
        this.f2209l = new C1606d(11, m4744b2);
        this.f2210m = AbstractC2265r.m4744b(GeminiConstants.RELEASE_API_KEY);
        this.f2211n = AbstractC2265r.m4744b(m3010d.m786i());
        C2264q m4743a = AbstractC2265r.m4743a(0, 7);
        this.f2212o = m4743a;
        this.f2213p = new C1606d(10, m4743a);
        this.f2214q = AbstractC2168v.m4514q(AbstractC1023Y.m2217g(this), AbstractC2103C.f7000a, null, new C0645P(this, null), 2);
        AbstractC2168v.m4514q(AbstractC1023Y.m2217g(this), null, null, new C0644O(this, null), 3);
        AbstractC2168v.m4514q(AbstractC1023Y.m2217g(this), null, null, new C0641L(this, null), 3);
        AbstractC2168v.m4514q(AbstractC1023Y.m2217g(this), null, null, new C0642M(this, null), 3);
    }

    @Override // androidx.lifecycle.AbstractC1032d0
    /* renamed from: d */
    public final void mo1434d() {
        C2151m0 c2151m0 = this.f2214q;
        if (c2151m0 != null) {
            c2151m0.mo4431a(null);
        }
    }
}
