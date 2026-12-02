package p082W1;

import android.view.accessibility.AccessibilityNodeInfo;
import com.jarvis.assistant.automation.accessibility.JarvisAccessibilityService;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.C1557s;
import kotlin.jvm.internal.C1558t;
import p006B1.C0048e;
import p006B1.C0049f;
import p006B1.C0057n;
import p006B1.EnumC0050g;
import p006B1.EnumC0051h;
import p010C1.AbstractC0087a;
import p070S2.AbstractC0730a;
import p075U0.C0752e;
import p085X1.C0914j;
import p088Y1.AbstractC0930j;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1532p;
import p163s2.AbstractC2049j;
import p163s2.AbstractC2057r;
import p167t2.InterfaceC2164t;

/* renamed from: W1.u */
/* loaded from: classes.dex */
public final class C0869u extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public JarvisAccessibilityService f2881b;

    /* renamed from: c */
    public C1557s f2882c;

    /* renamed from: d */
    public C1558t f2883d;

    /* renamed from: e */
    public int f2884e;

    /* renamed from: f */
    public final /* synthetic */ String f2885f;

    /* renamed from: g */
    public final /* synthetic */ C0848A f2886g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0869u(C0848A c0848a, InterfaceC1170d interfaceC1170d, String str) {
        super(2, interfaceC1170d);
        this.f2885f = str;
        this.f2886g = c0848a;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        return new C0869u(this.f2886g, interfaceC1170d, this.f2885f);
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0869u) create((InterfaceC2164t) obj, (InterfaceC1170d) obj2)).invokeSuspend(C0914j.f3069a);
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        String str;
        AccessibilityNodeInfo m3034D;
        CharSequence packageName;
        String obj2;
        Object m191w;
        JarvisAccessibilityService jarvisAccessibilityService;
        C1557s c1557s;
        C1558t c1558t;
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        int i = this.f2884e;
        if (i == 0) {
            AbstractC0730a.m1569P(obj);
            C0752e c0752e = JarvisAccessibilityService.f4595v;
            JarvisAccessibilityService jarvisAccessibilityService2 = JarvisAccessibilityService.f4598y;
            if (jarvisAccessibilityService2 == null) {
                return new C0853e(false, "Accessibility Service is not running.", null, false, Boolean.FALSE, 12);
            }
            C0048e m179b = C0057n.f227a.m179b(this.f2885f, "instagram-bulk-unlike");
            if (m179b.f158d != EnumC0051h.f201c || !AbstractC2049j.m4276G0(this.f2885f, "instagram", true) || !AbstractC2049j.m4276G0(this.f2885f, "unlike", true)) {
                return new C0853e(false, "This is not an Instagram bulk unlike task.", null, false, Boolean.FALSE, 12);
            }
            String str2 = "reel";
            if (!AbstractC2049j.m4276G0(this.f2885f, "reel", true)) {
                str2 = "post";
                if (!AbstractC2049j.m4276G0(this.f2885f, "post", true)) {
                    str = null;
                    m3034D = jarvisAccessibilityService2.m3034D();
                    if (m3034D != null || (packageName = m3034D.getPackageName()) == null || (obj2 = packageName.toString()) == null || !AbstractC2049j.m4276G0(obj2, "instagram", true)) {
                        return new C0853e(false, "Instagram is not the foreground app.", null, false, Boolean.FALSE, 12);
                    }
                    List<C0854f> m1628B = this.f2886g.f2735a.m1628B(m3034D);
                    if (!m1628B.isEmpty()) {
                        Iterator it = m1628B.iterator();
                        while (it.hasNext()) {
                            String m1775f = ((C0854f) it.next()).m1775f();
                            Locale locale = Locale.ROOT;
                            String m244q = AbstractC0087a.m244q(locale, "ROOT", m1775f, locale, "toLowerCase(...)");
                            if (AbstractC2049j.m4276G0(m244q, "posts you've liked", false) || AbstractC2049j.m4276G0(m244q, "posts you liked", false) || AbstractC2049j.m4276G0(m244q, "liked posts", false) || AbstractC2049j.m4276G0(m244q, "liked reels", false) || m244q.equals("likes")) {
                                C0057n c0057n = C0057n.f227a;
                                c0057n.m180d("Open Instagram", "Instagram is confirmed in the foreground", true);
                                c0057n.m180d("Navigate to liked content", "An identifiable liked-items list is visible", true);
                                if (!m1628B.isEmpty()) {
                                    for (C0854f c0854f : m1628B) {
                                        if (c0854f.f2781g && AbstractC2057r.m4312D0(AbstractC2049j.m4303h1(c0854f.m1775f()).toString(), "Unlike", true)) {
                                            C1557s c1557s2 = new C1557s();
                                            C1557s c1557s3 = new C1557s();
                                            C1558t c1558t2 = new C1558t();
                                            C0057n c0057n2 = C0057n.f227a;
                                            c0057n2.m192x(EnumC0050g.f186c);
                                            c0057n2.m188r(AbstractC0930j.m1931g0("Understand goal", "Open Instagram", "Navigate to liked content", "Observe and process matching items", "Scroll and wait for more items", "Verify list end and results"));
                                            C0868t c0868t = new C0868t(c1558t2, c1557s3, jarvisAccessibilityService2, this.f2886g, str, m179b, c1557s2, null);
                                            this.f2881b = jarvisAccessibilityService2;
                                            this.f2882c = c1557s3;
                                            this.f2883d = c1558t2;
                                            this.f2884e = 1;
                                            m191w = c0057n2.m191w(400, c0868t, this);
                                            if (m191w == enumC1187a) {
                                                return enumC1187a;
                                            }
                                            jarvisAccessibilityService = jarvisAccessibilityService2;
                                            c1557s = c1557s3;
                                            c1558t = c1558t2;
                                        }
                                    }
                                }
                                C0752e c0752e2 = this.f2886g.f2735a;
                                return new C0853e(false, "No explicit accessible Unlike controls are visible yet; continue to the Instagram liked-items list and inspect again.", C0752e.m1620o(m3034D, m1628B), false, Boolean.FALSE, 8);
                            }
                        }
                    }
                    C0752e c0752e3 = this.f2886g.f2735a;
                    return new C0853e(false, "Stopped safely: the current Instagram screen is not identifiable as the liked-items list.", C0752e.m1620o(m3034D, m1628B), false, Boolean.FALSE, 8);
                }
            }
            str = str2;
            m3034D = jarvisAccessibilityService2.m3034D();
            if (m3034D != null) {
            }
            return new C0853e(false, "Instagram is not the foreground app.", null, false, Boolean.FALSE, 12);
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        c1558t = this.f2883d;
        c1557s = this.f2882c;
        JarvisAccessibilityService jarvisAccessibilityService3 = this.f2881b;
        AbstractC0730a.m1569P(obj);
        jarvisAccessibilityService = jarvisAccessibilityService3;
        m191w = obj;
        C0049f c0049f = (C0049f) m191w;
        C0853e c0853e = (C0853e) c1558t.f5536b;
        if (c0853e != null) {
            return c0853e;
        }
        if (c0049f.f183c) {
            return new C0853e(false, AbstractC0087a.m238k(c1557s.f5535b, "Instagram bulk unlike was cancelled after verifying ", " item(s)."), null, false, Boolean.FALSE, 12);
        }
        if (c0049f.f182b) {
            return new C0853e(false, AbstractC0087a.m238k(c1557s.f5535b, "Stopped at the Instagram processing safety limit after verifying ", " item(s); the list may contain more."), C0752e.m1620o(jarvisAccessibilityService.m3034D(), this.f2886g.f2735a.m1628B(jarvisAccessibilityService.m3034D())), false, Boolean.FALSE, 8);
        }
        String str3 = c0049f.f184d;
        if (str3 == null) {
            str3 = "Instagram processing stopped without verified completion.";
        }
        return new C0853e(false, str3, C0752e.m1620o(jarvisAccessibilityService.m3034D(), this.f2886g.f2735a.m1628B(jarvisAccessibilityService.m3034D())), false, Boolean.FALSE, 8);
    }
}
