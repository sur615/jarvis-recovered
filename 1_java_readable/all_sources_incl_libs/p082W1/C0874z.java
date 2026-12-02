package p082W1;

import android.view.accessibility.AccessibilityNodeInfo;
import com.jarvis.assistant.automation.accessibility.JarvisAccessibilityService;
import com.jarvis.assistant.data.model.GeminiConstants;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import p002A1.C0012i;
import p006B1.C0057n;
import p006B1.C0059p;
import p006B1.EnumC0050g;
import p010C1.AbstractC0087a;
import p040K2.AbstractC0407d;
import p070S2.AbstractC0730a;
import p075U0.C0752e;
import p085X1.C0914j;
import p088Y1.AbstractC0930j;
import p088Y1.C0938r;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1382f;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1532p;
import p163s2.AbstractC2049j;
import p167t2.AbstractC2168v;
import p167t2.InterfaceC2164t;
import p178w2.C2269v;
import p178w2.InterfaceC2261n;

/* renamed from: W1.z */
/* loaded from: classes.dex */
public final class C0874z extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public JarvisAccessibilityService f2911b;

    /* renamed from: c */
    public C0059p f2912c;

    /* renamed from: d */
    public AccessibilityNodeInfo f2913d;

    /* renamed from: e */
    public List f2914e;

    /* renamed from: f */
    public C0059p f2915f;

    /* renamed from: g */
    public long f2916g;

    /* renamed from: h */
    public int f2917h;

    /* renamed from: i */
    public int f2918i;

    /* renamed from: j */
    public final /* synthetic */ long f2919j;

    /* renamed from: k */
    public final /* synthetic */ C0848A f2920k;

    /* renamed from: l */
    public final /* synthetic */ String f2921l;

    /* renamed from: m */
    public final /* synthetic */ C0059p f2922m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0874z(long j, C0848A c0848a, String str, C0059p c0059p, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f2919j = j;
        this.f2920k = c0848a;
        this.f2921l = str;
        this.f2922m = c0059p;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        return new C0874z(this.f2919j, this.f2920k, this.f2921l, this.f2922m, interfaceC1170d);
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0874z) create((InterfaceC2164t) obj, (InterfaceC1170d) obj2)).invokeSuspend(C0914j.f3069a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x0081, code lost:
    
        if (r11 > 20000) goto L16;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0207  */
    /* JADX WARN: Type inference failed for: r10v11, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v9, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r12v7, types: [java.lang.Iterable, java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9, types: [boolean] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:57:0x01f4 -> B:6:0x01f7). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:59:0x0205 -> B:7:0x01f8). Please report as a decompilation issue!!! */
    @Override // p108d2.AbstractC1377a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        JarvisAccessibilityService jarvisAccessibilityService;
        long j;
        C0938r c0938r;
        C0059p c0059p;
        int i;
        AccessibilityNodeInfo accessibilityNodeInfo;
        C0059p c0059p2;
        C0059p c0059p3;
        EnumC1187a enumC1187a;
        boolean z2;
        Object obj2;
        int i3;
        C0938r c0938r2;
        long j3;
        Boolean bool;
        EnumC1187a enumC1187a2;
        long j4;
        boolean z3;
        int i4;
        int i5;
        CharSequence packageName;
        boolean z4 = true;
        EnumC1187a enumC1187a3 = EnumC1187a.f4024b;
        int i6 = this.f2918i;
        if (i6 == 0) {
            AbstractC0730a.m1569P(obj);
            C0752e c0752e = JarvisAccessibilityService.f4595v;
            jarvisAccessibilityService = JarvisAccessibilityService.f4598y;
            C0938r c0938r3 = C0938r.f3124b;
            if (jarvisAccessibilityService == null) {
                return new C0855g(false, null, c0938r3, null, false, "Accessibility Service is unavailable");
            }
            long currentTimeMillis = System.currentTimeMillis();
            long j5 = this.f2919j;
            long j6 = j5 >= 1000 ? 20000L : 1000L;
            j5 = j6;
            j = currentTimeMillis + j5;
            C0057n.f227a.m193z(EnumC0050g.f194k, "Waiting for the app UI to settle");
            c0938r = c0938r3;
            c0059p = null;
            i = 0;
            accessibilityNodeInfo = null;
            c0059p2 = null;
            if (System.currentTimeMillis() >= j) {
            }
        } else if (i6 == 1) {
            int i7 = this.f2917h;
            long j7 = this.f2916g;
            C0059p c0059p4 = this.f2915f;
            ?? r10 = this.f2914e;
            accessibilityNodeInfo = this.f2913d;
            c0059p3 = this.f2912c;
            JarvisAccessibilityService jarvisAccessibilityService2 = this.f2911b;
            AbstractC0730a.m1569P(obj);
            obj2 = obj;
            c0938r2 = r10;
            i3 = 0;
            i = i7;
            jarvisAccessibilityService = jarvisAccessibilityService2;
            c0059p2 = c0059p4;
            enumC1187a = enumC1187a3;
            z2 = true;
            j3 = j7;
            bool = (Boolean) obj2;
            if ((bool == null ? bool.booleanValue() : i3) != 0) {
            }
        } else {
            if (i6 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i8 = this.f2917h;
            long j8 = this.f2916g;
            C0059p c0059p5 = this.f2915f;
            ?? r102 = this.f2914e;
            accessibilityNodeInfo = this.f2913d;
            c0059p3 = this.f2912c;
            JarvisAccessibilityService jarvisAccessibilityService3 = this.f2911b;
            AbstractC0730a.m1569P(obj);
            char c3 = 2;
            c0938r2 = r102;
            i = i8;
            jarvisAccessibilityService = jarvisAccessibilityService3;
            c0059p2 = c0059p5;
            enumC1187a = enumC1187a3;
            z2 = true;
            j3 = j8;
            C0059p c0059p6 = c0059p3;
            c0938r = c0938r2;
            long j9 = j3;
            z4 = z2;
            j = j9;
            enumC1187a3 = enumC1187a;
            c0059p = c0059p6;
            if (System.currentTimeMillis() >= j) {
                C0057n c0057n = C0057n.f227a;
                if (C0057n.m170i()) {
                    return new C0855g(false, accessibilityNodeInfo, c0938r, c0059p2, false, "Task was cancelled while waiting for UI");
                }
                accessibilityNodeInfo = jarvisAccessibilityService.m3034D();
                ?? m1628B = this.f2920k.f2735a.m1628B(accessibilityNodeInfo);
                c0059p2 = AbstractC0407d.m881m(accessibilityNodeInfo);
                String obj3 = (accessibilityNodeInfo == null || (packageName = accessibilityNodeInfo.getPackageName()) == null) ? null : packageName.toString();
                if (obj3 == null) {
                    obj3 = GeminiConstants.RELEASE_API_KEY;
                }
                String str = this.f2921l;
                boolean z5 = (str == null || AbstractC2049j.m4286Q0(str) || AbstractC2049j.m4276G0(obj3, this.f2921l, z4)) ? z4 : false;
                if (!m1628B.isEmpty()) {
                    Iterator it = m1628B.iterator();
                    loop0: while (true) {
                        if (!it.hasNext()) {
                            enumC1187a2 = enumC1187a3;
                            j4 = j;
                            i3 = 0;
                            z3 = false;
                            break;
                        }
                        String m1775f = ((C0854f) it.next()).m1775f();
                        Locale locale = Locale.ROOT;
                        String m244q = AbstractC0087a.m244q(locale, "ROOT", m1775f, locale, "toLowerCase(...)");
                        enumC1187a2 = enumC1187a3;
                        j4 = j;
                        List m1931g0 = AbstractC0930j.m1931g0("loading", "buffering", "please wait", "working…", "working...");
                        if (!m1931g0.isEmpty()) {
                            Iterator it2 = m1931g0.iterator();
                            while (it2.hasNext()) {
                                i3 = 0;
                                if (AbstractC2049j.m4276G0(m244q, (CharSequence) it2.next(), false)) {
                                    z3 = true;
                                    break loop0;
                                }
                            }
                        }
                        enumC1187a3 = enumC1187a2;
                        j = j4;
                    }
                } else {
                    enumC1187a2 = enumC1187a3;
                    j4 = j;
                    z3 = false;
                    i3 = 0;
                }
                C0057n c0057n2 = C0057n.f227a;
                C0752e c0752e2 = this.f2920k.f2735a;
                c0057n2.m184k(c0059p2, obj3, C0752e.m1620o(accessibilityNodeInfo, m1628B));
                if (!z5 || z3 || accessibilityNodeInfo == null) {
                    i4 = i3;
                } else {
                    if (c0059p2.m196c(c0059p)) {
                        i5 = 1;
                        i4 = i + 1;
                        AbstractC1382f.m3302b(i);
                    } else {
                        i5 = 1;
                        i4 = i3;
                    }
                    if (i4 >= i5) {
                        c0057n2.m192x(EnumC0050g.f190g);
                        C0059p c0059p7 = this.f2922m;
                        return new C0855g(true, accessibilityNodeInfo, m1628B, c0059p2, (c0059p7 == null || c0059p2.m196c(c0059p7)) ? i3 : 1, "UI tree stable across fresh accessibility observations");
                    }
                }
                C0873y c0873y = new C0873y(((C0012i) ((C2269v) ((InterfaceC2261n) JarvisAccessibilityService.f4597x.f5726c)).m4750f()).f31a, null);
                this.f2911b = jarvisAccessibilityService;
                this.f2912c = c0059p2;
                this.f2913d = accessibilityNodeInfo;
                this.f2914e = m1628B;
                this.f2915f = c0059p2;
                j3 = j4;
                this.f2916g = j3;
                this.f2917h = i4;
                z2 = true;
                this.f2918i = 1;
                obj2 = AbstractC2168v.m4497A(220L, c0873y, this);
                enumC1187a = enumC1187a2;
                if (obj2 == enumC1187a) {
                    return enumC1187a;
                }
                i = i4;
                c0938r2 = m1628B;
                c0059p3 = c0059p2;
                bool = (Boolean) obj2;
                if ((bool == null ? bool.booleanValue() : i3) != 0) {
                    this.f2911b = jarvisAccessibilityService;
                    this.f2912c = c0059p3;
                    this.f2913d = accessibilityNodeInfo;
                    this.f2914e = c0938r2;
                    this.f2915f = c0059p2;
                    this.f2916g = j3;
                    this.f2917h = i;
                    c3 = 2;
                    this.f2918i = 2;
                    if (AbstractC2168v.m4504g(100L, this) == enumC1187a) {
                        return enumC1187a;
                    }
                    C0059p c0059p62 = c0059p3;
                    c0938r = c0938r2;
                    long j92 = j3;
                    z4 = z2;
                    j = j92;
                    enumC1187a3 = enumC1187a;
                    c0059p = c0059p62;
                    if (System.currentTimeMillis() >= j) {
                        boolean z6 = z4;
                        C0057n.f227a.m193z(EnumC0050g.f193j, "UI did not become stable before the wait deadline");
                        C0059p c0059p8 = this.f2922m;
                        return new C0855g(false, accessibilityNodeInfo, c0938r, c0059p2, (c0059p8 == null || c0059p2 == null || c0059p2.m196c(c0059p8)) ? false : z6, "Timed out waiting for a stable non-loading accessibility tree");
                    }
                } else {
                    C0059p c0059p622 = c0059p3;
                    c0938r = c0938r2;
                    long j922 = j3;
                    z4 = z2;
                    j = j922;
                    enumC1187a3 = enumC1187a;
                    c0059p = c0059p622;
                    if (System.currentTimeMillis() >= j) {
                    }
                }
            }
        }
    }
}
