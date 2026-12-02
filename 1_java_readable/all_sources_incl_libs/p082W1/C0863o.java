package p082W1;

import android.view.accessibility.AccessibilityNodeInfo;
import com.jarvis.assistant.automation.accessibility.JarvisAccessibilityService;
import com.jarvis.assistant.data.model.GeminiConstants;
import java.util.ArrayList;
import java.util.List;
import p006B1.C0044a;
import p006B1.C0048e;
import p006B1.C0057n;
import p006B1.C0059p;
import p006B1.EnumC0050g;
import p010C1.AbstractC0087a;
import p040K2.AbstractC0407d;
import p070S2.AbstractC0730a;
import p075U0.C0752e;
import p085X1.C0908d;
import p085X1.C0914j;
import p088Y1.AbstractC0929i;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1532p;
import p163s2.AbstractC2049j;
import p167t2.InterfaceC2164t;

/* renamed from: W1.o */
/* loaded from: classes.dex */
public final class C0863o extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public JarvisAccessibilityService f2833b;

    /* renamed from: c */
    public C0059p f2834c;

    /* renamed from: d */
    public boolean f2835d;

    /* renamed from: e */
    public int f2836e;

    /* renamed from: f */
    public final /* synthetic */ C0848A f2837f;

    /* renamed from: g */
    public final /* synthetic */ String f2838g;

    /* renamed from: h */
    public final /* synthetic */ String f2839h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0863o(C0848A c0848a, String str, String str2, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f2837f = c0848a;
        this.f2838g = str;
        this.f2839h = str2;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        return new C0863o(this.f2837f, this.f2838g, this.f2839h, interfaceC1170d);
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0863o) create((InterfaceC2164t) obj, (InterfaceC1170d) obj2)).invokeSuspend(C0914j.f3069a);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0132 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x013c  */
    @Override // p108d2.AbstractC1377a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        JarvisAccessibilityService jarvisAccessibilityService;
        C0059p m881m;
        Object m1751n;
        C0059p c0059p;
        JarvisAccessibilityService jarvisAccessibilityService2;
        boolean z2;
        Object m1760w;
        C0059p c0059p2;
        JarvisAccessibilityService jarvisAccessibilityService3;
        CharSequence packageName;
        AccessibilityNodeInfo accessibilityNodeInfo;
        C0059p c0059p3;
        String m1923u0;
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        int i = this.f2836e;
        if (i == 0) {
            AbstractC0730a.m1569P(obj);
            C0057n c0057n = C0057n.f227a;
            c0057n.m192x(EnumC0050g.f187d);
            C0752e c0752e = JarvisAccessibilityService.f4595v;
            jarvisAccessibilityService = JarvisAccessibilityService.f4598y;
            if (jarvisAccessibilityService == null) {
                return new C0853e(false, "Accessibility Service not running.", null, false, null, 28);
            }
            C0848A c0848a = this.f2837f;
            int i3 = c0848a.f2737c + 1;
            c0848a.f2737c = i3;
            if (i3 > 15) {
                c0848a.f2737c = 0;
                c0848a.f2738d = GeminiConstants.RELEASE_API_KEY;
                c0848a.f2739e = 0;
                AccessibilityNodeInfo m3034D = jarvisAccessibilityService.m3034D();
                List m1628B = this.f2837f.f2735a.m1628B(m3034D);
                C0752e c0752e2 = this.f2837f.f2735a;
                C0908d m1617l = C0752e.m1617l(m3034D, m1628B);
                String m225C = AbstractC0087a.m225C("Scrolled 15 times in a row without finding target. You are currently in app '", (String) m1617l.f3059b, "' on screen '", (String) m1617l.f3060c, "'. If the item is not here, try navigating to another section or folder.");
                C0752e c0752e3 = this.f2837f.f2735a;
                return new C0853e(false, m225C, C0752e.m1620o(m3034D, m1628B), false, null, 24);
            }
            c0057n.m192x(EnumC0050g.f189f);
            m881m = AbstractC0407d.m881m(jarvisAccessibilityService.m3034D());
            C0848A c0848a2 = this.f2837f;
            String concat = "scroll:".concat(this.f2838g);
            C0857i c0857i = new C0857i(jarvisAccessibilityService, this.f2838g, this.f2839h, 1);
            this.f2833b = jarvisAccessibilityService;
            this.f2834c = m881m;
            this.f2836e = 1;
            m1751n = C0848A.m1751n(c0848a2, concat, c0857i, this);
            if (m1751n == enumC1187a) {
                return enumC1187a;
            }
        } else {
            if (i != 1) {
                if (i == 2) {
                    boolean z3 = this.f2835d;
                    C0059p c0059p4 = this.f2834c;
                    JarvisAccessibilityService jarvisAccessibilityService4 = this.f2833b;
                    AbstractC0730a.m1569P(obj);
                    z2 = z3;
                    c0059p = c0059p4;
                    jarvisAccessibilityService2 = jarvisAccessibilityService4;
                    C0848A c0848a3 = this.f2837f;
                    AccessibilityNodeInfo m3034D2 = jarvisAccessibilityService2.m3034D();
                    String obj2 = (m3034D2 != null || (packageName = m3034D2.getPackageName()) == null) ? null : packageName.toString();
                    this.f2833b = jarvisAccessibilityService2;
                    this.f2834c = c0059p;
                    this.f2835d = z2;
                    this.f2836e = 3;
                    JarvisAccessibilityService jarvisAccessibilityService5 = jarvisAccessibilityService2;
                    m1760w = c0848a3.m1760w(c0059p, obj2, 8000L, this);
                    if (m1760w != enumC1187a) {
                        return enumC1187a;
                    }
                    c0059p2 = c0059p;
                    jarvisAccessibilityService3 = jarvisAccessibilityService5;
                    C0855g c0855g = (C0855g) m1760w;
                    accessibilityNodeInfo = c0855g.f2787b;
                    if (accessibilityNodeInfo == null) {
                    }
                    c0059p3 = c0855g.f2789d;
                    if (c0059p3 == null) {
                    }
                    if (c0059p3.m196c(c0059p2)) {
                    }
                    this.f2837f.getClass();
                    C0848A.m1756u(jarvisAccessibilityService3, null);
                    C0057n c0057n2 = C0057n.f227a;
                    c0057n2.m185o("scroll:".concat(this.f2838g), !z2 ? "scroll dispatched" : "scroll not dispatched", (z2 || c0059p3.m196c(c0059p2)) ? false : true);
                    c0057n2.m192x(EnumC0050g.f191h);
                    List m1628B2 = this.f2837f.f2735a.m1628B(accessibilityNodeInfo);
                    ArrayList arrayList = new ArrayList();
                    while (r8.hasNext()) {
                    }
                    if (arrayList.isEmpty()) {
                    }
                    if (AbstractC2049j.m4286Q0(m1923u0)) {
                    }
                    this.f2837f.f2739e = 0;
                    C0848A c0848a4 = this.f2837f;
                    c0848a4.f2738d = m1923u0;
                    if (z2) {
                    }
                    String str = this.f2838g;
                    int i4 = c0848a4.f2737c;
                    String str2 = this.f2839h;
                    StringBuilder sb = new StringBuilder("Scrolled screen ");
                    sb.append(str);
                    sb.append(" (scroll #");
                    sb.append(i4);
                    sb.append(", distance: ");
                    String m243p = AbstractC0087a.m243p(sb, str2, ").");
                    C0752e c0752e4 = this.f2837f.f2735a;
                    return new C0853e(r16, m243p, C0752e.m1620o(accessibilityNodeInfo, m1628B2), false, Boolean.valueOf((z2 || !c0855g.f2786a || c0059p3.m196c(c0059p2)) ? false : true), 8);
                }
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                boolean z4 = this.f2835d;
                c0059p2 = this.f2834c;
                jarvisAccessibilityService3 = this.f2833b;
                AbstractC0730a.m1569P(obj);
                z2 = z4;
                m1760w = obj;
                C0855g c0855g2 = (C0855g) m1760w;
                accessibilityNodeInfo = c0855g2.f2787b;
                if (accessibilityNodeInfo == null) {
                    accessibilityNodeInfo = jarvisAccessibilityService3.m3034D();
                }
                c0059p3 = c0855g2.f2789d;
                if (c0059p3 == null) {
                    c0059p3 = AbstractC0407d.m881m(accessibilityNodeInfo);
                }
                if (c0059p3.m196c(c0059p2)) {
                    C0057n c0057n3 = C0057n.f227a;
                    C0048e c0048e = C0057n.f228b;
                    if (c0048e != null) {
                        c0048e.f146B = 0;
                    }
                } else {
                    C0057n c0057n4 = C0057n.f227a;
                    C0048e c0048e2 = C0057n.f228b;
                    if (c0048e2 != null) {
                        C0048e c0048e3 = C0057n.f228b;
                        c0048e2.f146B = (c0048e3 != null ? c0048e3.f146B : 0) + 1;
                    }
                }
                this.f2837f.getClass();
                C0848A.m1756u(jarvisAccessibilityService3, null);
                C0057n c0057n22 = C0057n.f227a;
                c0057n22.m185o("scroll:".concat(this.f2838g), !z2 ? "scroll dispatched" : "scroll not dispatched", (z2 || c0059p3.m196c(c0059p2)) ? false : true);
                c0057n22.m192x(EnumC0050g.f191h);
                List m1628B22 = this.f2837f.f2735a.m1628B(accessibilityNodeInfo);
                ArrayList arrayList2 = new ArrayList();
                for (Object obj3 : m1628B22) {
                    if (((C0854f) obj3).f2780f.top > 350) {
                        arrayList2.add(obj3);
                    }
                }
                m1923u0 = arrayList2.isEmpty() ? AbstractC0929i.m1923u0(AbstractC0929i.m1910B0(arrayList2, 6), "|", null, null, new C0044a(16), 30) : AbstractC0929i.m1923u0(AbstractC0929i.m1910B0(m1628B22, 6), "|", null, null, new C0044a(17), 30);
                if (AbstractC2049j.m4286Q0(m1923u0) && m1923u0.equals(this.f2837f.f2738d)) {
                    C0848A c0848a5 = this.f2837f;
                    int i5 = c0848a5.f2739e + 1;
                    c0848a5.f2739e = i5;
                    if (i5 >= 2) {
                        c0848a5.f2737c = 0;
                        c0848a5.f2738d = GeminiConstants.RELEASE_API_KEY;
                        c0848a5.f2739e = 0;
                        C0752e c0752e5 = c0848a5.f2735a;
                        C0908d m1617l2 = C0752e.m1617l(accessibilityNodeInfo, m1628B22);
                        String str3 = (String) m1617l2.f3059b;
                        String str4 = (String) m1617l2.f3060c;
                        String str5 = this.f2838g;
                        StringBuilder sb2 = new StringBuilder("Reached end of screen in direction '");
                        sb2.append(str5);
                        sb2.append("'. Cannot scroll further in this view. Current screen: '");
                        sb2.append(str4);
                        sb2.append("' in app '");
                        String m243p2 = AbstractC0087a.m243p(sb2, str3, "'. If looking for a photo/document, try opening another folder like 'WhatsApp Images', 'Screenshots', or 'Downloads'.");
                        C0752e c0752e6 = this.f2837f.f2735a;
                        return new C0853e(false, m243p2, C0752e.m1620o(accessibilityNodeInfo, m1628B22), false, null, 24);
                    }
                } else {
                    this.f2837f.f2739e = 0;
                }
                C0848A c0848a42 = this.f2837f;
                c0848a42.f2738d = m1923u0;
                boolean z5 = !z2 && c0855g2.f2786a;
                String str6 = this.f2838g;
                int i42 = c0848a42.f2737c;
                String str22 = this.f2839h;
                StringBuilder sb3 = new StringBuilder("Scrolled screen ");
                sb3.append(str6);
                sb3.append(" (scroll #");
                sb3.append(i42);
                sb3.append(", distance: ");
                String m243p3 = AbstractC0087a.m243p(sb3, str22, ").");
                C0752e c0752e42 = this.f2837f.f2735a;
                return new C0853e(z5, m243p3, C0752e.m1620o(accessibilityNodeInfo, m1628B22), false, Boolean.valueOf((z2 || !c0855g2.f2786a || c0059p3.m196c(c0059p2)) ? false : true), 8);
            }
            m881m = this.f2834c;
            jarvisAccessibilityService = this.f2833b;
            AbstractC0730a.m1569P(obj);
            m1751n = obj;
        }
        boolean booleanValue = ((Boolean) m1751n).booleanValue();
        C0057n c0057n5 = C0057n.f227a;
        C0048e c0048e4 = C0057n.f228b;
        if (c0048e4 != null) {
            C0048e c0048e5 = C0057n.f228b;
            c0048e4.f145A = (c0048e5 != null ? c0048e5.f145A : 0) + 1;
        }
        C0848A c0848a6 = this.f2837f;
        this.f2833b = jarvisAccessibilityService;
        this.f2834c = m881m;
        this.f2835d = booleanValue;
        this.f2836e = 2;
        if (C0848A.m1739b(c0848a6, this) == enumC1187a) {
            return enumC1187a;
        }
        c0059p = m881m;
        jarvisAccessibilityService2 = jarvisAccessibilityService;
        z2 = booleanValue;
        C0848A c0848a32 = this.f2837f;
        AccessibilityNodeInfo m3034D22 = jarvisAccessibilityService2.m3034D();
        if (m3034D22 != null) {
        }
        this.f2833b = jarvisAccessibilityService2;
        this.f2834c = c0059p;
        this.f2835d = z2;
        this.f2836e = 3;
        JarvisAccessibilityService jarvisAccessibilityService52 = jarvisAccessibilityService2;
        m1760w = c0848a32.m1760w(c0059p, obj2, 8000L, this);
        if (m1760w != enumC1187a) {
        }
    }
}
