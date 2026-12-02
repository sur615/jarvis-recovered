package p082W1;

import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.accessibility.AccessibilityNodeInfo;
import com.jarvis.assistant.automation.accessibility.JarvisAccessibilityService;
import com.jarvis.assistant.data.model.GeminiConstants;
import com.sun.jna.Platform;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.AbstractC1547i;
import kotlin.jvm.internal.C1558t;
import p006B1.C0044a;
import p006B1.C0046c;
import p006B1.C0048e;
import p006B1.C0057n;
import p006B1.C0062s;
import p006B1.C0066w;
import p006B1.EnumC0050g;
import p007B2.C0070d;
import p010C1.AbstractC0087a;
import p070S2.AbstractC0730a;
import p075U0.C0752e;
import p085X1.C0914j;
import p088Y1.AbstractC0929i;
import p088Y1.AbstractC0930j;
import p088Y1.C0938r;
import p092a.AbstractC0979a;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1382f;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1532p;
import p152p2.C1951c;
import p163s2.AbstractC2049j;
import p163s2.AbstractC2057r;
import p164t.AbstractC2059a;
import p167t2.AbstractC2168v;
import p167t2.InterfaceC2164t;

/* renamed from: W1.q */
/* loaded from: classes.dex */
public final class C0865q extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public JarvisAccessibilityService f2846b;

    /* renamed from: c */
    public Object f2847c;

    /* renamed from: d */
    public Object f2848d;

    /* renamed from: e */
    public List f2849e;

    /* renamed from: f */
    public Rect f2850f;

    /* renamed from: g */
    public boolean f2851g;

    /* renamed from: h */
    public int f2852h;

    /* renamed from: i */
    public int f2853i;

    /* renamed from: j */
    public int f2854j;

    /* renamed from: k */
    public int f2855k;

    /* renamed from: l */
    public final /* synthetic */ C0848A f2856l;

    /* renamed from: m */
    public final /* synthetic */ String f2857m;

    /* renamed from: n */
    public final /* synthetic */ Integer f2858n;

    /* renamed from: o */
    public final /* synthetic */ Integer f2859o;

    /* renamed from: p */
    public final /* synthetic */ boolean f2860p;

    /* renamed from: q */
    public final /* synthetic */ String f2861q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0865q(C0848A c0848a, String str, Integer num, Integer num2, boolean z2, String str2, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f2856l = c0848a;
        this.f2857m = str;
        this.f2858n = num;
        this.f2859o = num2;
        this.f2860p = z2;
        this.f2861q = str2;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        return new C0865q(this.f2856l, this.f2857m, this.f2858n, this.f2859o, this.f2860p, this.f2861q, interfaceC1170d);
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0865q) create((InterfaceC2164t) obj, (InterfaceC1170d) obj2)).invokeSuspend(C0914j.f3069a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:153:0x0923, code lost:
    
        if (p082W1.C0852d.m1761b(r0) != false) goto L376;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x09be, code lost:
    
        if (p163s2.AbstractC2049j.m4276G0(r4.m1771b(), r3, true) != false) goto L396;
     */
    /* JADX WARN: Code restructure failed: missing block: B:328:0x0d01, code lost:
    
        if (p163s2.AbstractC2049j.m4276G0(r9.m1771b(), r3, true) != false) goto L537;
     */
    /* JADX WARN: Code restructure failed: missing block: B:339:0x0d54, code lost:
    
        if (p163s2.AbstractC2049j.m4276G0(r12.m1771b(), r3, true) != false) goto L554;
     */
    /* JADX WARN: Code restructure failed: missing block: B:603:0x04eb, code lost:
    
        if (r4 != false) goto L201;
     */
    /* JADX WARN: Code restructure failed: missing block: B:706:0x064e, code lost:
    
        r40 = "omnibox";
        r39 = "EditText";
        r41 = "url_bar";
        r42 = "toLowerCase(...)";
        r11 = r27;
        r27 = r12;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x08be  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0dc6 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0dce  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0e0d  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0e1d  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0e2c  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0e67 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0e68  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0e35  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0e22  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0f5f  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x08f5  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0f67  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x09db A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:174:0x09a2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0f71  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0ac0  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0f7b  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0c2e  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0c33  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0c36 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0f7f  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x0d23 A[LOOP:10: B:315:0x0cb7->B:331:0x0d23, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:332:0x0d2b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:342:0x0d73  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x0d76 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0f74  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0f6a  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x0d1d  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x02a0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:415:0x0296 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0f03  */
    /* JADX WARN: Removed duplicated region for block: B:448:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0f09  */
    /* JADX WARN: Removed duplicated region for block: B:453:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:463:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:466:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0f16  */
    /* JADX WARN: Removed duplicated region for block: B:471:0x06c8  */
    /* JADX WARN: Removed duplicated region for block: B:485:0x0813  */
    /* JADX WARN: Removed duplicated region for block: B:487:0x0817 A[Catch: Exception -> 0x081c, TRY_LEAVE, TryCatch #8 {Exception -> 0x081c, blocks: (B:474:0x07e7, B:476:0x07ed, B:479:0x07fa, B:481:0x0804, B:487:0x0817, B:774:0x0769, B:782:0x07e3), top: B:773:0x0769 }] */
    /* JADX WARN: Removed duplicated region for block: B:489:0x081f  */
    /* JADX WARN: Removed duplicated region for block: B:497:0x0814  */
    /* JADX WARN: Removed duplicated region for block: B:501:0x02f6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0f24  */
    /* JADX WARN: Removed duplicated region for block: B:522:0x0358 A[Catch: Exception -> 0x0323, TRY_LEAVE, TryCatch #16 {Exception -> 0x0323, blocks: (B:513:0x031c, B:516:0x033f, B:518:0x0349, B:522:0x0358), top: B:512:0x031c }] */
    /* JADX WARN: Removed duplicated region for block: B:525:0x035b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0f12  */
    /* JADX WARN: Removed duplicated region for block: B:594:0x0512 A[Catch: Exception -> 0x04da, TryCatch #12 {Exception -> 0x04da, blocks: (B:588:0x04b4, B:600:0x04ba, B:594:0x0512, B:604:0x04c2, B:605:0x04c6, B:607:0x04cc, B:590:0x04ed, B:623:0x048b, B:626:0x04a4, B:645:0x055d, B:647:0x0570, B:649:0x0587, B:652:0x059f, B:654:0x05a5, B:655:0x05ac, B:657:0x05b8, B:658:0x05c1, B:660:0x05c7, B:665:0x05ec, B:671:0x05f0, B:674:0x0647, B:675:0x05fc, B:678:0x0608, B:679:0x0620, B:682:0x0640), top: B:599:0x04ba }] */
    /* JADX WARN: Removed duplicated region for block: B:597:0x0515 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0efc A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0ee9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0ebb  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0ed4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:779:0x07b5 A[LOOP:21: B:735:0x06e7->B:779:0x07b5, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:780:0x07b3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0e8b  */
    /* JADX WARN: Removed duplicated region for block: B:826:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0ea3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0eb8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0e9f  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0859  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0f48 A[ADDED_TO_REGION] */
    /* JADX WARN: Type inference failed for: r0v29, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v70, types: [B1.n] */
    /* JADX WARN: Type inference failed for: r12v91 */
    /* JADX WARN: Type inference failed for: r12v92, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v93 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v142 */
    /* JADX WARN: Type inference failed for: r3v145 */
    /* JADX WARN: Type inference failed for: r3v45, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v46 */
    /* JADX WARN: Type inference failed for: r3v47 */
    /* JADX WARN: Type inference failed for: r3v48 */
    /* JADX WARN: Type inference failed for: r3v74 */
    /* JADX WARN: Type inference failed for: r3v75 */
    /* JADX WARN: Type inference failed for: r3v76, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v85, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v86 */
    /* JADX WARN: Type inference failed for: r3v87 */
    /* JADX WARN: Type inference failed for: r3v88 */
    /* JADX WARN: Type inference failed for: r3v89 */
    /* JADX WARN: Type inference failed for: r48v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v121, types: [boolean] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:103:0x0886 -> B:95:0x0888). Please report as a decompilation issue!!! */
    @Override // p108d2.AbstractC1377a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        String str;
        String str2;
        List list;
        AccessibilityNodeInfo accessibilityNodeInfo;
        String str3;
        C0752e c0752e;
        boolean z2;
        int i;
        boolean m4276G0;
        int i3;
        CharSequence charSequence;
        String str4;
        boolean z3;
        EnumC1187a enumC1187a;
        JarvisAccessibilityService jarvisAccessibilityService;
        String str5;
        String str6;
        String str7;
        String str8;
        int i4;
        String str9;
        String str10;
        int i5;
        CharSequence charSequence2;
        CharSequence charSequence3;
        CharSequence charSequence4;
        String str11;
        String str12;
        String str13;
        String str14;
        C0854f c0854f;
        C0854f c0854f2;
        Iterator it;
        boolean z4;
        boolean m4276G02;
        boolean m4276G03;
        boolean m4276G04;
        boolean m4276G05;
        boolean m4276G06;
        boolean m4276G07;
        Rect rect;
        String str15;
        String str16;
        String str17;
        EnumC1187a enumC1187a2;
        List list2;
        AccessibilityNodeInfo accessibilityNodeInfo2;
        JarvisAccessibilityService jarvisAccessibilityService2;
        int i6;
        int i7;
        C1558t c1558t;
        C0852d c0852d;
        C0852d c0852d2;
        C1558t c1558t2;
        boolean z5;
        int i8;
        int i9;
        Rect rect2;
        JarvisAccessibilityService jarvisAccessibilityService3;
        boolean z6;
        boolean z7;
        boolean z8;
        String str18;
        List list3;
        C0752e c0752e2;
        C0854f c0854f3;
        List list4;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        int i10;
        int i11;
        boolean m4276G08;
        boolean m4276G09;
        boolean m4276G010;
        boolean m4276G011;
        boolean m4276G012;
        boolean m4276G013;
        CharSequence packageName;
        C0752e c0752e3;
        Object m1758t;
        C0852d c0852d3;
        String concat;
        C0752e c0752e4;
        C0852d c0852d4;
        C0865q c0865q;
        JarvisAccessibilityService jarvisAccessibilityService4;
        int i12;
        String str19;
        String str20;
        Object obj2;
        C0854f c0854f4;
        Iterator it2;
        boolean z13;
        boolean z14;
        boolean m4276G014;
        Iterator it3;
        CharSequence charSequence5;
        boolean z15;
        boolean z16;
        boolean m4276G015;
        boolean m4276G016;
        boolean m4276G017;
        List list5;
        String str21;
        int i13;
        Object obj3;
        C0752e c0752e5;
        String str22;
        String str23;
        List list6;
        boolean z17;
        boolean z18;
        boolean m4276G018;
        boolean z19;
        C0752e c0752e6;
        C0854f c0854f5;
        C0752e c0752e7;
        C0854f c0854f6;
        C0752e c0752e8;
        boolean z20;
        boolean z21;
        C0852d c0852d5;
        int i14;
        boolean z22;
        String str24;
        Object m198b;
        EnumC1187a enumC1187a3;
        JarvisAccessibilityService jarvisAccessibilityService5;
        boolean z23;
        boolean m4276G019;
        boolean z24;
        C0852d c0852d6;
        C1558t c1558t3;
        int i15;
        boolean m3501a;
        int i16;
        int i17;
        CharSequence packageName2;
        String obj4;
        AccessibilityNodeInfo m3034D;
        List list7;
        Object m164a;
        AccessibilityNodeInfo accessibilityNodeInfo3;
        int i18;
        C0752e c0752e9;
        C0752e c0752e10;
        C0752e c0752e11;
        EnumC1187a enumC1187a4 = EnumC1187a.f4024b;
        int i19 = this.f2855k;
        C0938r c0938r = C0938r.f3124b;
        String str25 = this.f2857m;
        C0848A c0848a = this.f2856l;
        String str26 = "browser";
        String str27 = "omnibox";
        String str28 = "EditText";
        CharSequence charSequence6 = "prompt";
        String str29 = "url_bar";
        CharSequence charSequence7 = "ask gemini";
        String str30 = "toLowerCase(...)";
        CharSequence charSequence8 = "what do you want to create";
        String str31 = " ";
        switch (i19) {
            case 0:
                AbstractC0730a.m1569P(obj);
                c0848a.f2737c = 0;
                c0848a.f2738d = GeminiConstants.RELEASE_API_KEY;
                c0848a.f2739e = 0;
                C0752e c0752e12 = JarvisAccessibilityService.f4595v;
                JarvisAccessibilityService m1621r = C0752e.m1621r();
                if (m1621r == null) {
                    return new C0853e(false, "Accessibility Service is not running.", null, false, null, 28);
                }
                C1558t c1558t4 = new C1558t();
                AccessibilityNodeInfo m3034D2 = m1621r.m3034D();
                if (m3034D2 == null) {
                    m3034D2 = m1621r.m3034D();
                }
                str = GeminiConstants.RELEASE_API_KEY;
                AccessibilityNodeInfo accessibilityNodeInfo4 = m3034D2;
                if (accessibilityNodeInfo4 != null) {
                    c0752e3 = c0848a.f2735a;
                    list = c0752e3.m1628B(accessibilityNodeInfo4);
                    str2 = "input";
                } else {
                    str2 = "input";
                    list = c0938r;
                }
                String m1923u0 = AbstractC0929i.m1923u0(list, " ", null, null, new C0044a(18), 30);
                Locale locale = Locale.ROOT;
                String m244q = AbstractC0087a.m244q(locale, "ROOT", m1923u0, locale, "toLowerCase(...)");
                if (accessibilityNodeInfo4 == null || (packageName = accessibilityNodeInfo4.getPackageName()) == null || (str3 = packageName.toString()) == null) {
                    accessibilityNodeInfo = accessibilityNodeInfo4;
                    str3 = str;
                } else {
                    accessibilityNodeInfo = accessibilityNodeInfo4;
                }
                boolean z25 = AbstractC2049j.m4276G0(str3, "chrome", true) || AbstractC2049j.m4276G0(str3, "browser", true);
                c0752e = c0848a.f2735a;
                c0752e.getClass();
                if (!C0752e.m1626x(list)) {
                    m4276G012 = AbstractC2049j.m4276G0(m244q, "flow.google", false);
                    if (!m4276G012) {
                        m4276G013 = AbstractC2049j.m4276G0(m244q, "labs.google/fx/tools/flow", false);
                        if (!m4276G013) {
                            z2 = z25;
                            i = 0;
                            m4276G0 = AbstractC2049j.m4276G0(m244q, "aistudio.google", false);
                            if (!m4276G0) {
                                m4276G011 = AbstractC2049j.m4276G0(m244q, "google ai studio", false);
                                if (!m4276G011) {
                                    i3 = 0;
                                    List m1931g0 = AbstractC0930j.m1931g0("720p", "360p", "ingredients", "frames", "omni 1.1", "4s", "8s", "10s");
                                    if (i != 0) {
                                        if (m1931g0.isEmpty()) {
                                            charSequence = "chrome";
                                            str4 = "browser";
                                            i11 = 5;
                                            i10 = 0;
                                        } else {
                                            Iterator it4 = m1931g0.iterator();
                                            int i20 = 0;
                                            while (it4.hasNext()) {
                                                String str32 = str26;
                                                m4276G08 = AbstractC2049j.m4276G0(m244q, (String) it4.next(), false);
                                                if (m4276G08 && (i20 = i20 + 1) < 0) {
                                                    AbstractC0930j.m1933i0();
                                                    throw null;
                                                }
                                                str26 = str32;
                                            }
                                            str4 = str26;
                                            charSequence = "chrome";
                                            i10 = i20;
                                            i11 = 5;
                                        }
                                        if (i10 >= i11) {
                                            m4276G09 = AbstractC2049j.m4276G0(m244q, "frames", false);
                                            if (m4276G09) {
                                                m4276G010 = AbstractC2049j.m4276G0(m244q, "ingredients", false);
                                                if (m4276G010) {
                                                    z3 = true;
                                                    if (!z3) {
                                                        m1621r.performGlobalAction(1);
                                                        this.f2855k = 1;
                                                        if (AbstractC2168v.m4504g(450L, this) == enumC1187a4) {
                                                            return enumC1187a4;
                                                        }
                                                        this.f2855k = 2;
                                                        if (C0848A.m1739b(c0848a, this) == enumC1187a4) {
                                                            return enumC1187a4;
                                                        }
                                                        this.f2855k = 3;
                                                        m1758t = c0848a.m1758t(this);
                                                        if (m1758t == enumC1187a4) {
                                                            return enumC1187a4;
                                                        }
                                                        return new C0853e(false, "Google Flow's settings panel was open, so no text was typed. I closed the panel; inspect the refreshed screen and target the prompt field before retrying.", (String) m1758t, false, AbstractC1382f.m3301a(false), 8);
                                                    }
                                                    if (i == 0 && i3 == 0) {
                                                        if (str25 != null) {
                                                            try {
                                                                if (!AbstractC2049j.m4286Q0(str25)) {
                                                                    z8 = false;
                                                                    if (z8) {
                                                                        try {
                                                                            ArrayList arrayList = new ArrayList();
                                                                            for (Object obj5 : list) {
                                                                                try {
                                                                                    C0854f c0854f7 = (C0854f) obj5;
                                                                                    if (c0854f7.m1779j()) {
                                                                                        jarvisAccessibilityService = m1621r;
                                                                                        i4 = i3;
                                                                                        z11 = true;
                                                                                    } else {
                                                                                        jarvisAccessibilityService = m1621r;
                                                                                        try {
                                                                                            i4 = i3;
                                                                                            z11 = true;
                                                                                        } catch (Exception unused) {
                                                                                            i4 = i3;
                                                                                            enumC1187a = enumC1187a4;
                                                                                            str12 = "omnibox";
                                                                                            str11 = "EditText";
                                                                                            str13 = "url_bar";
                                                                                            str14 = "toLowerCase(...)";
                                                                                            charSequence3 = charSequence7;
                                                                                            charSequence4 = charSequence8;
                                                                                            str9 = str31;
                                                                                            str10 = "compile(...)";
                                                                                            i5 = i;
                                                                                            charSequence2 = charSequence6;
                                                                                            rect = null;
                                                                                            if (i5 != 0) {
                                                                                            }
                                                                                            str15 = str9;
                                                                                            str16 = str14;
                                                                                            charSequence8 = charSequence4;
                                                                                            str17 = "ROOT";
                                                                                            charSequence7 = charSequence3;
                                                                                            charSequence6 = charSequence2;
                                                                                            enumC1187a2 = enumC1187a;
                                                                                            list2 = list;
                                                                                            accessibilityNodeInfo2 = accessibilityNodeInfo;
                                                                                            jarvisAccessibilityService2 = jarvisAccessibilityService;
                                                                                            i6 = i5;
                                                                                            i7 = i4;
                                                                                            c1558t = c1558t4;
                                                                                            Integer num = this.f2859o;
                                                                                            Integer num2 = this.f2858n;
                                                                                            EnumC1187a enumC1187a5 = enumC1187a2;
                                                                                            if (rect != null) {
                                                                                            }
                                                                                            jarvisAccessibilityService4 = jarvisAccessibilityService2;
                                                                                            i12 = i6;
                                                                                            str19 = str17;
                                                                                            str20 = str16;
                                                                                            if (z2) {
                                                                                            }
                                                                                            if (str25 != null) {
                                                                                            }
                                                                                            z22 = false;
                                                                                            C0057n.f227a.m192x(EnumC0050g.f189f);
                                                                                            C0070d c0070d = C0062s.f273a;
                                                                                            str24 = "type:";
                                                                                            String concat2 = str24.concat(str25 == null ? "focused-field" : str25);
                                                                                            C0048e c0048e = C0057n.f228b;
                                                                                            if (c0048e != null) {
                                                                                            }
                                                                                            C0864p c0864p = new C0864p(jarvisAccessibilityService4, c0865q.f2861q, c1558t, c0865q.f2860p, i14, z22, null);
                                                                                            JarvisAccessibilityService jarvisAccessibilityService6 = jarvisAccessibilityService4;
                                                                                            c0865q.f2846b = jarvisAccessibilityService6;
                                                                                            c0865q.f2847c = c1558t;
                                                                                            c0865q.f2848d = null;
                                                                                            c0865q.f2849e = null;
                                                                                            c0865q.f2850f = null;
                                                                                            c0865q.f2852h = i14;
                                                                                            c0865q.f2855k = 5;
                                                                                            m198b = C0062s.m198b(concat2, r4, c0864p, c0865q);
                                                                                            enumC1187a3 = enumC1187a5;
                                                                                            if (m198b == enumC1187a3) {
                                                                                            }
                                                                                        }
                                                                                        try {
                                                                                            if (AbstractC2049j.m4276G0(c0854f7.m1771b(), "EditText", true)) {
                                                                                            }
                                                                                            z12 = false;
                                                                                            if (z12) {
                                                                                                arrayList.add(obj5);
                                                                                            }
                                                                                            m1621r = jarvisAccessibilityService;
                                                                                            i3 = i4;
                                                                                        } catch (Exception unused2) {
                                                                                            enumC1187a = enumC1187a4;
                                                                                            str12 = "omnibox";
                                                                                            str11 = "EditText";
                                                                                            str13 = "url_bar";
                                                                                            str14 = "toLowerCase(...)";
                                                                                            charSequence3 = charSequence7;
                                                                                            charSequence4 = charSequence8;
                                                                                            str9 = str31;
                                                                                            str10 = "compile(...)";
                                                                                            i5 = i;
                                                                                            charSequence2 = charSequence6;
                                                                                            rect = null;
                                                                                            if (i5 != 0) {
                                                                                            }
                                                                                            str15 = str9;
                                                                                            str16 = str14;
                                                                                            charSequence8 = charSequence4;
                                                                                            str17 = "ROOT";
                                                                                            charSequence7 = charSequence3;
                                                                                            charSequence6 = charSequence2;
                                                                                            enumC1187a2 = enumC1187a;
                                                                                            list2 = list;
                                                                                            accessibilityNodeInfo2 = accessibilityNodeInfo;
                                                                                            jarvisAccessibilityService2 = jarvisAccessibilityService;
                                                                                            i6 = i5;
                                                                                            i7 = i4;
                                                                                            c1558t = c1558t4;
                                                                                            Integer num3 = this.f2859o;
                                                                                            Integer num22 = this.f2858n;
                                                                                            EnumC1187a enumC1187a52 = enumC1187a2;
                                                                                            if (rect != null) {
                                                                                            }
                                                                                            jarvisAccessibilityService4 = jarvisAccessibilityService2;
                                                                                            i12 = i6;
                                                                                            str19 = str17;
                                                                                            str20 = str16;
                                                                                            if (z2) {
                                                                                            }
                                                                                            if (str25 != null) {
                                                                                            }
                                                                                            z22 = false;
                                                                                            C0057n.f227a.m192x(EnumC0050g.f189f);
                                                                                            C0070d c0070d2 = C0062s.f273a;
                                                                                            str24 = "type:";
                                                                                            String concat22 = str24.concat(str25 == null ? "focused-field" : str25);
                                                                                            C0048e c0048e2 = C0057n.f228b;
                                                                                            if (c0048e2 != null) {
                                                                                            }
                                                                                            C0864p c0864p2 = new C0864p(jarvisAccessibilityService4, c0865q.f2861q, c1558t, c0865q.f2860p, i14, z22, null);
                                                                                            JarvisAccessibilityService jarvisAccessibilityService62 = jarvisAccessibilityService4;
                                                                                            c0865q.f2846b = jarvisAccessibilityService62;
                                                                                            c0865q.f2847c = c1558t;
                                                                                            c0865q.f2848d = null;
                                                                                            c0865q.f2849e = null;
                                                                                            c0865q.f2850f = null;
                                                                                            c0865q.f2852h = i14;
                                                                                            c0865q.f2855k = 5;
                                                                                            m198b = C0062s.m198b(concat22, r4, c0864p2, c0865q);
                                                                                            enumC1187a3 = enumC1187a52;
                                                                                            if (m198b == enumC1187a3) {
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    if (!AbstractC2049j.m4276G0(c0854f7.m1777h(), "url_bar", z11) && !AbstractC2049j.m4276G0(c0854f7.m1777h(), "omnibox", z11)) {
                                                                                        z12 = true;
                                                                                        if (z12) {
                                                                                        }
                                                                                        m1621r = jarvisAccessibilityService;
                                                                                        i3 = i4;
                                                                                    }
                                                                                    z12 = false;
                                                                                    if (z12) {
                                                                                    }
                                                                                    m1621r = jarvisAccessibilityService;
                                                                                    i3 = i4;
                                                                                } catch (Exception unused3) {
                                                                                    jarvisAccessibilityService = m1621r;
                                                                                }
                                                                            }
                                                                            jarvisAccessibilityService = m1621r;
                                                                            i4 = i3;
                                                                            try {
                                                                                Locale locale2 = Locale.ROOT;
                                                                                AbstractC1547i.m3504d("ROOT", locale2);
                                                                                String lowerCase = str25.toLowerCase(locale2);
                                                                                AbstractC1547i.m3504d("toLowerCase(...)", lowerCase);
                                                                                String obj6 = AbstractC2049j.m4303h1(lowerCase).toString();
                                                                                try {
                                                                                    Pattern compile = Pattern.compile("[^\\p{L}\\p{N}]+");
                                                                                    String str33 = "compile(...)";
                                                                                    try {
                                                                                        AbstractC1547i.m3504d(str33, compile);
                                                                                        String str34 = str2;
                                                                                        try {
                                                                                            AbstractC1547i.m3505e(str34, obj6);
                                                                                            AbstractC2049j.m4294Y0(0);
                                                                                            Matcher matcher = compile.matcher(obj6);
                                                                                            if (matcher.find()) {
                                                                                                str2 = str34;
                                                                                                try {
                                                                                                    enumC1187a = enumC1187a4;
                                                                                                    try {
                                                                                                        ArrayList arrayList2 = new ArrayList(10);
                                                                                                        i5 = i;
                                                                                                        int i21 = 0;
                                                                                                        do {
                                                                                                            try {
                                                                                                                arrayList2.add(obj6.subSequence(i21, matcher.start()).toString());
                                                                                                                i21 = matcher.end();
                                                                                                            } catch (Exception unused4) {
                                                                                                                str5 = "omnibox";
                                                                                                                str6 = "EditText";
                                                                                                                str7 = "url_bar";
                                                                                                                str8 = "toLowerCase(...)";
                                                                                                                str9 = str31;
                                                                                                                str10 = str33;
                                                                                                                charSequence2 = charSequence6;
                                                                                                                charSequence3 = charSequence7;
                                                                                                                charSequence4 = charSequence8;
                                                                                                                str11 = str6;
                                                                                                                str12 = str5;
                                                                                                                str13 = str7;
                                                                                                                str14 = str8;
                                                                                                                rect = null;
                                                                                                                if (i5 != 0) {
                                                                                                                }
                                                                                                                str15 = str9;
                                                                                                                str16 = str14;
                                                                                                                charSequence8 = charSequence4;
                                                                                                                str17 = "ROOT";
                                                                                                                charSequence7 = charSequence3;
                                                                                                                charSequence6 = charSequence2;
                                                                                                                enumC1187a2 = enumC1187a;
                                                                                                                list2 = list;
                                                                                                                accessibilityNodeInfo2 = accessibilityNodeInfo;
                                                                                                                jarvisAccessibilityService2 = jarvisAccessibilityService;
                                                                                                                i6 = i5;
                                                                                                                i7 = i4;
                                                                                                                c1558t = c1558t4;
                                                                                                                Integer num32 = this.f2859o;
                                                                                                                Integer num222 = this.f2858n;
                                                                                                                EnumC1187a enumC1187a522 = enumC1187a2;
                                                                                                                if (rect != null) {
                                                                                                                }
                                                                                                                jarvisAccessibilityService4 = jarvisAccessibilityService2;
                                                                                                                i12 = i6;
                                                                                                                str19 = str17;
                                                                                                                str20 = str16;
                                                                                                                if (z2) {
                                                                                                                }
                                                                                                                if (str25 != null) {
                                                                                                                }
                                                                                                                z22 = false;
                                                                                                                C0057n.f227a.m192x(EnumC0050g.f189f);
                                                                                                                C0070d c0070d22 = C0062s.f273a;
                                                                                                                str24 = "type:";
                                                                                                                String concat222 = str24.concat(str25 == null ? "focused-field" : str25);
                                                                                                                C0048e c0048e22 = C0057n.f228b;
                                                                                                                if (c0048e22 != null) {
                                                                                                                }
                                                                                                                C0864p c0864p22 = new C0864p(jarvisAccessibilityService4, c0865q.f2861q, c1558t, c0865q.f2860p, i14, z22, null);
                                                                                                                JarvisAccessibilityService jarvisAccessibilityService622 = jarvisAccessibilityService4;
                                                                                                                c0865q.f2846b = jarvisAccessibilityService622;
                                                                                                                c0865q.f2847c = c1558t;
                                                                                                                c0865q.f2848d = null;
                                                                                                                c0865q.f2849e = null;
                                                                                                                c0865q.f2850f = null;
                                                                                                                c0865q.f2852h = i14;
                                                                                                                c0865q.f2855k = 5;
                                                                                                                m198b = C0062s.m198b(concat222, r4, c0864p22, c0865q);
                                                                                                                enumC1187a3 = enumC1187a522;
                                                                                                                if (m198b == enumC1187a3) {
                                                                                                                }
                                                                                                            }
                                                                                                        } while (matcher.find());
                                                                                                        arrayList2.add(obj6.subSequence(i21, obj6.length()).toString());
                                                                                                        list3 = arrayList2;
                                                                                                    } catch (Exception unused5) {
                                                                                                        str5 = "omnibox";
                                                                                                        str6 = "EditText";
                                                                                                        str7 = "url_bar";
                                                                                                        str8 = "toLowerCase(...)";
                                                                                                        i5 = i;
                                                                                                        str9 = str31;
                                                                                                        str10 = str33;
                                                                                                        charSequence2 = charSequence6;
                                                                                                        charSequence3 = charSequence7;
                                                                                                        charSequence4 = charSequence8;
                                                                                                        str11 = str6;
                                                                                                        str12 = str5;
                                                                                                        str13 = str7;
                                                                                                        str14 = str8;
                                                                                                        rect = null;
                                                                                                        if (i5 != 0) {
                                                                                                        }
                                                                                                        str15 = str9;
                                                                                                        str16 = str14;
                                                                                                        charSequence8 = charSequence4;
                                                                                                        str17 = "ROOT";
                                                                                                        charSequence7 = charSequence3;
                                                                                                        charSequence6 = charSequence2;
                                                                                                        enumC1187a2 = enumC1187a;
                                                                                                        list2 = list;
                                                                                                        accessibilityNodeInfo2 = accessibilityNodeInfo;
                                                                                                        jarvisAccessibilityService2 = jarvisAccessibilityService;
                                                                                                        i6 = i5;
                                                                                                        i7 = i4;
                                                                                                        c1558t = c1558t4;
                                                                                                        Integer num322 = this.f2859o;
                                                                                                        Integer num2222 = this.f2858n;
                                                                                                        EnumC1187a enumC1187a5222 = enumC1187a2;
                                                                                                        if (rect != null) {
                                                                                                        }
                                                                                                        jarvisAccessibilityService4 = jarvisAccessibilityService2;
                                                                                                        i12 = i6;
                                                                                                        str19 = str17;
                                                                                                        str20 = str16;
                                                                                                        if (z2) {
                                                                                                        }
                                                                                                        if (str25 != null) {
                                                                                                        }
                                                                                                        z22 = false;
                                                                                                        C0057n.f227a.m192x(EnumC0050g.f189f);
                                                                                                        C0070d c0070d222 = C0062s.f273a;
                                                                                                        str24 = "type:";
                                                                                                        String concat2222 = str24.concat(str25 == null ? "focused-field" : str25);
                                                                                                        C0048e c0048e222 = C0057n.f228b;
                                                                                                        if (c0048e222 != null) {
                                                                                                        }
                                                                                                        C0864p c0864p222 = new C0864p(jarvisAccessibilityService4, c0865q.f2861q, c1558t, c0865q.f2860p, i14, z22, null);
                                                                                                        JarvisAccessibilityService jarvisAccessibilityService6222 = jarvisAccessibilityService4;
                                                                                                        c0865q.f2846b = jarvisAccessibilityService6222;
                                                                                                        c0865q.f2847c = c1558t;
                                                                                                        c0865q.f2848d = null;
                                                                                                        c0865q.f2849e = null;
                                                                                                        c0865q.f2850f = null;
                                                                                                        c0865q.f2852h = i14;
                                                                                                        c0865q.f2855k = 5;
                                                                                                        m198b = C0062s.m198b(concat2222, r4, c0864p222, c0865q);
                                                                                                        enumC1187a3 = enumC1187a5222;
                                                                                                        if (m198b == enumC1187a3) {
                                                                                                        }
                                                                                                    }
                                                                                                } catch (Exception unused6) {
                                                                                                    enumC1187a = enumC1187a4;
                                                                                                }
                                                                                            } else {
                                                                                                list3 = AbstractC0979a.m2020C(obj6.toString());
                                                                                                enumC1187a = enumC1187a4;
                                                                                                str2 = str34;
                                                                                                i5 = i;
                                                                                            }
                                                                                            try {
                                                                                                ArrayList arrayList3 = new ArrayList();
                                                                                                for (Object obj7 : list3) {
                                                                                                    try {
                                                                                                        if (((String) obj7).length() >= 2) {
                                                                                                            arrayList3.add(obj7);
                                                                                                        }
                                                                                                    } catch (Exception unused7) {
                                                                                                        str12 = "omnibox";
                                                                                                        str11 = "EditText";
                                                                                                        str13 = "url_bar";
                                                                                                        str14 = "toLowerCase(...)";
                                                                                                        charSequence2 = charSequence6;
                                                                                                        charSequence4 = charSequence8;
                                                                                                        str9 = str31;
                                                                                                        str10 = str33;
                                                                                                        charSequence3 = charSequence7;
                                                                                                    }
                                                                                                }
                                                                                                ArrayList arrayList4 = new ArrayList();
                                                                                                Iterator it5 = arrayList.iterator();
                                                                                                while (it5.hasNext()) {
                                                                                                    Object next = it5.next();
                                                                                                    C0854f c0854f8 = (C0854f) next;
                                                                                                    Iterator it6 = it5;
                                                                                                    String m1775f = c0854f8.m1775f();
                                                                                                    str6 = str28;
                                                                                                    try {
                                                                                                        String m1777h = c0854f8.m1777h();
                                                                                                        str5 = str27;
                                                                                                        try {
                                                                                                            StringBuilder sb = new StringBuilder();
                                                                                                            sb.append(m1775f);
                                                                                                            str18 = str31;
                                                                                                            try {
                                                                                                                sb.append(str18);
                                                                                                                sb.append(m1777h);
                                                                                                                String sb2 = sb.toString();
                                                                                                                Locale locale3 = Locale.ROOT;
                                                                                                                AbstractC1547i.m3504d("ROOT", locale3);
                                                                                                                String lowerCase2 = sb2.toLowerCase(locale3);
                                                                                                                AbstractC1547i.m3504d(str30, lowerCase2);
                                                                                                                try {
                                                                                                                    Pattern compile2 = Pattern.compile("[^\\p{L}\\p{N}]+");
                                                                                                                    AbstractC1547i.m3504d(str33, compile2);
                                                                                                                    AbstractC2049j.m4294Y0(0);
                                                                                                                    Matcher matcher2 = compile2.matcher(lowerCase2);
                                                                                                                    if (matcher2.find()) {
                                                                                                                        str10 = str33;
                                                                                                                        try {
                                                                                                                            str7 = str29;
                                                                                                                        } catch (Exception unused8) {
                                                                                                                            str7 = str29;
                                                                                                                        }
                                                                                                                        try {
                                                                                                                            ArrayList arrayList5 = new ArrayList(10);
                                                                                                                            str8 = str30;
                                                                                                                            int i22 = 0;
                                                                                                                            do {
                                                                                                                                arrayList5.add(lowerCase2.subSequence(i22, matcher2.start()).toString());
                                                                                                                                i22 = matcher2.end();
                                                                                                                            } while (matcher2.find());
                                                                                                                            arrayList5.add(lowerCase2.subSequence(i22, lowerCase2.length()).toString());
                                                                                                                            list4 = arrayList5;
                                                                                                                        } catch (Exception unused9) {
                                                                                                                            str8 = str30;
                                                                                                                            str9 = str18;
                                                                                                                            charSequence2 = charSequence6;
                                                                                                                            charSequence3 = charSequence7;
                                                                                                                            charSequence4 = charSequence8;
                                                                                                                            str11 = str6;
                                                                                                                            str12 = str5;
                                                                                                                            str13 = str7;
                                                                                                                            str14 = str8;
                                                                                                                            rect = null;
                                                                                                                            if (i5 != 0) {
                                                                                                                            }
                                                                                                                            str15 = str9;
                                                                                                                            str16 = str14;
                                                                                                                            charSequence8 = charSequence4;
                                                                                                                            str17 = "ROOT";
                                                                                                                            charSequence7 = charSequence3;
                                                                                                                            charSequence6 = charSequence2;
                                                                                                                            enumC1187a2 = enumC1187a;
                                                                                                                            list2 = list;
                                                                                                                            accessibilityNodeInfo2 = accessibilityNodeInfo;
                                                                                                                            jarvisAccessibilityService2 = jarvisAccessibilityService;
                                                                                                                            i6 = i5;
                                                                                                                            i7 = i4;
                                                                                                                            c1558t = c1558t4;
                                                                                                                            Integer num3222 = this.f2859o;
                                                                                                                            Integer num22222 = this.f2858n;
                                                                                                                            EnumC1187a enumC1187a52222 = enumC1187a2;
                                                                                                                            if (rect != null) {
                                                                                                                            }
                                                                                                                            jarvisAccessibilityService4 = jarvisAccessibilityService2;
                                                                                                                            i12 = i6;
                                                                                                                            str19 = str17;
                                                                                                                            str20 = str16;
                                                                                                                            if (z2) {
                                                                                                                            }
                                                                                                                            if (str25 != null) {
                                                                                                                            }
                                                                                                                            z22 = false;
                                                                                                                            C0057n.f227a.m192x(EnumC0050g.f189f);
                                                                                                                            C0070d c0070d2222 = C0062s.f273a;
                                                                                                                            str24 = "type:";
                                                                                                                            String concat22222 = str24.concat(str25 == null ? "focused-field" : str25);
                                                                                                                            C0048e c0048e2222 = C0057n.f228b;
                                                                                                                            if (c0048e2222 != null) {
                                                                                                                            }
                                                                                                                            C0864p c0864p2222 = new C0864p(jarvisAccessibilityService4, c0865q.f2861q, c1558t, c0865q.f2860p, i14, z22, null);
                                                                                                                            JarvisAccessibilityService jarvisAccessibilityService62222 = jarvisAccessibilityService4;
                                                                                                                            c0865q.f2846b = jarvisAccessibilityService62222;
                                                                                                                            c0865q.f2847c = c1558t;
                                                                                                                            c0865q.f2848d = null;
                                                                                                                            c0865q.f2849e = null;
                                                                                                                            c0865q.f2850f = null;
                                                                                                                            c0865q.f2852h = i14;
                                                                                                                            c0865q.f2855k = 5;
                                                                                                                            m198b = C0062s.m198b(concat22222, r4, c0864p2222, c0865q);
                                                                                                                            enumC1187a3 = enumC1187a52222;
                                                                                                                            if (m198b == enumC1187a3) {
                                                                                                                            }
                                                                                                                        }
                                                                                                                    } else {
                                                                                                                        list4 = AbstractC0979a.m2020C(lowerCase2.toString());
                                                                                                                        str7 = str29;
                                                                                                                        str8 = str30;
                                                                                                                        str10 = str33;
                                                                                                                    }
                                                                                                                    if (!arrayList3.isEmpty()) {
                                                                                                                        try {
                                                                                                                            if (!arrayList3.isEmpty()) {
                                                                                                                                Iterator it7 = arrayList3.iterator();
                                                                                                                                while (it7.hasNext()) {
                                                                                                                                    if (!list4.contains((String) it7.next())) {
                                                                                                                                        z9 = false;
                                                                                                                                        break;
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                            z9 = true;
                                                                                                                            break;
                                                                                                                        } catch (Exception unused10) {
                                                                                                                            str9 = str18;
                                                                                                                            charSequence2 = charSequence6;
                                                                                                                            charSequence3 = charSequence7;
                                                                                                                            charSequence4 = charSequence8;
                                                                                                                            str11 = str6;
                                                                                                                            str12 = str5;
                                                                                                                            str13 = str7;
                                                                                                                            str14 = str8;
                                                                                                                            rect = null;
                                                                                                                            if (i5 != 0) {
                                                                                                                            }
                                                                                                                            str15 = str9;
                                                                                                                            str16 = str14;
                                                                                                                            charSequence8 = charSequence4;
                                                                                                                            str17 = "ROOT";
                                                                                                                            charSequence7 = charSequence3;
                                                                                                                            charSequence6 = charSequence2;
                                                                                                                            enumC1187a2 = enumC1187a;
                                                                                                                            list2 = list;
                                                                                                                            accessibilityNodeInfo2 = accessibilityNodeInfo;
                                                                                                                            jarvisAccessibilityService2 = jarvisAccessibilityService;
                                                                                                                            i6 = i5;
                                                                                                                            i7 = i4;
                                                                                                                            c1558t = c1558t4;
                                                                                                                            Integer num32222 = this.f2859o;
                                                                                                                            Integer num222222 = this.f2858n;
                                                                                                                            EnumC1187a enumC1187a522222 = enumC1187a2;
                                                                                                                            if (rect != null) {
                                                                                                                            }
                                                                                                                            jarvisAccessibilityService4 = jarvisAccessibilityService2;
                                                                                                                            i12 = i6;
                                                                                                                            str19 = str17;
                                                                                                                            str20 = str16;
                                                                                                                            if (z2) {
                                                                                                                            }
                                                                                                                            if (str25 != null) {
                                                                                                                            }
                                                                                                                            z22 = false;
                                                                                                                            C0057n.f227a.m192x(EnumC0050g.f189f);
                                                                                                                            C0070d c0070d22222 = C0062s.f273a;
                                                                                                                            str24 = "type:";
                                                                                                                            String concat222222 = str24.concat(str25 == null ? "focused-field" : str25);
                                                                                                                            C0048e c0048e22222 = C0057n.f228b;
                                                                                                                            if (c0048e22222 != null) {
                                                                                                                            }
                                                                                                                            C0864p c0864p22222 = new C0864p(jarvisAccessibilityService4, c0865q.f2861q, c1558t, c0865q.f2860p, i14, z22, null);
                                                                                                                            JarvisAccessibilityService jarvisAccessibilityService622222 = jarvisAccessibilityService4;
                                                                                                                            c0865q.f2846b = jarvisAccessibilityService622222;
                                                                                                                            c0865q.f2847c = c1558t;
                                                                                                                            c0865q.f2848d = null;
                                                                                                                            c0865q.f2849e = null;
                                                                                                                            c0865q.f2850f = null;
                                                                                                                            c0865q.f2852h = i14;
                                                                                                                            c0865q.f2855k = 5;
                                                                                                                            m198b = C0062s.m198b(concat222222, r4, c0864p22222, c0865q);
                                                                                                                            enumC1187a3 = enumC1187a522222;
                                                                                                                            if (m198b == enumC1187a3) {
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                    if (!AbstractC2057r.m4316z0(c0854f8.m1775f() + str18 + c0854f8.m1777h(), str25)) {
                                                                                                                        z10 = false;
                                                                                                                        if (!z10) {
                                                                                                                            arrayList4.add(next);
                                                                                                                        }
                                                                                                                        str33 = str10;
                                                                                                                        str28 = str6;
                                                                                                                        str27 = str5;
                                                                                                                        str29 = str7;
                                                                                                                        str30 = str8;
                                                                                                                        str31 = str18;
                                                                                                                        it5 = it6;
                                                                                                                    }
                                                                                                                    z10 = true;
                                                                                                                    if (!z10) {
                                                                                                                    }
                                                                                                                    str33 = str10;
                                                                                                                    str28 = str6;
                                                                                                                    str27 = str5;
                                                                                                                    str29 = str7;
                                                                                                                    str30 = str8;
                                                                                                                    str31 = str18;
                                                                                                                    it5 = it6;
                                                                                                                } catch (Exception unused11) {
                                                                                                                    str7 = str29;
                                                                                                                    str8 = str30;
                                                                                                                    str10 = str33;
                                                                                                                }
                                                                                                            } catch (Exception unused12) {
                                                                                                                str10 = str33;
                                                                                                                str9 = str18;
                                                                                                                charSequence2 = charSequence6;
                                                                                                                charSequence3 = charSequence7;
                                                                                                                str11 = str6;
                                                                                                                str12 = str5;
                                                                                                                str13 = str29;
                                                                                                                str14 = str30;
                                                                                                                charSequence4 = charSequence8;
                                                                                                                rect = null;
                                                                                                                if (i5 != 0) {
                                                                                                                }
                                                                                                                str15 = str9;
                                                                                                                str16 = str14;
                                                                                                                charSequence8 = charSequence4;
                                                                                                                str17 = "ROOT";
                                                                                                                charSequence7 = charSequence3;
                                                                                                                charSequence6 = charSequence2;
                                                                                                                enumC1187a2 = enumC1187a;
                                                                                                                list2 = list;
                                                                                                                accessibilityNodeInfo2 = accessibilityNodeInfo;
                                                                                                                jarvisAccessibilityService2 = jarvisAccessibilityService;
                                                                                                                i6 = i5;
                                                                                                                i7 = i4;
                                                                                                                c1558t = c1558t4;
                                                                                                                Integer num322222 = this.f2859o;
                                                                                                                Integer num2222222 = this.f2858n;
                                                                                                                EnumC1187a enumC1187a5222222 = enumC1187a2;
                                                                                                                if (rect != null) {
                                                                                                                }
                                                                                                                jarvisAccessibilityService4 = jarvisAccessibilityService2;
                                                                                                                i12 = i6;
                                                                                                                str19 = str17;
                                                                                                                str20 = str16;
                                                                                                                if (z2) {
                                                                                                                }
                                                                                                                if (str25 != null) {
                                                                                                                }
                                                                                                                z22 = false;
                                                                                                                C0057n.f227a.m192x(EnumC0050g.f189f);
                                                                                                                C0070d c0070d222222 = C0062s.f273a;
                                                                                                                str24 = "type:";
                                                                                                                String concat2222222 = str24.concat(str25 == null ? "focused-field" : str25);
                                                                                                                C0048e c0048e222222 = C0057n.f228b;
                                                                                                                if (c0048e222222 != null) {
                                                                                                                }
                                                                                                                C0864p c0864p222222 = new C0864p(jarvisAccessibilityService4, c0865q.f2861q, c1558t, c0865q.f2860p, i14, z22, null);
                                                                                                                JarvisAccessibilityService jarvisAccessibilityService6222222 = jarvisAccessibilityService4;
                                                                                                                c0865q.f2846b = jarvisAccessibilityService6222222;
                                                                                                                c0865q.f2847c = c1558t;
                                                                                                                c0865q.f2848d = null;
                                                                                                                c0865q.f2849e = null;
                                                                                                                c0865q.f2850f = null;
                                                                                                                c0865q.f2852h = i14;
                                                                                                                c0865q.f2855k = 5;
                                                                                                                m198b = C0062s.m198b(concat2222222, r4, c0864p222222, c0865q);
                                                                                                                enumC1187a3 = enumC1187a5222222;
                                                                                                                if (m198b == enumC1187a3) {
                                                                                                                }
                                                                                                            }
                                                                                                        } catch (Exception unused13) {
                                                                                                            str18 = str31;
                                                                                                        }
                                                                                                    } catch (Exception unused14) {
                                                                                                        String str35 = str31;
                                                                                                        str10 = str33;
                                                                                                        str12 = str27;
                                                                                                        str9 = str35;
                                                                                                        charSequence2 = charSequence6;
                                                                                                        charSequence3 = charSequence7;
                                                                                                        str11 = str6;
                                                                                                    }
                                                                                                }
                                                                                                String str36 = str27;
                                                                                                String str37 = str28;
                                                                                                String str38 = str29;
                                                                                                String str39 = str30;
                                                                                                String str40 = str31;
                                                                                                str10 = str33;
                                                                                                if (arrayList4.size() == 1) {
                                                                                                    c0854f2 = (C0854f) AbstractC0929i.m1926x0(arrayList4);
                                                                                                } else if (arrayList4.size() > 1) {
                                                                                                    str9 = str40;
                                                                                                    charSequence2 = charSequence6;
                                                                                                    charSequence3 = charSequence7;
                                                                                                    charSequence4 = charSequence8;
                                                                                                    str11 = str37;
                                                                                                    str12 = str36;
                                                                                                    str13 = str38;
                                                                                                    str14 = str39;
                                                                                                } else if (arrayList.size() == 1) {
                                                                                                    c0854f2 = (C0854f) AbstractC0929i.m1926x0(arrayList);
                                                                                                } else {
                                                                                                    c0752e2 = c0848a.f2735a;
                                                                                                    C0854f m1619n = C0752e.m1619n(c0752e2, list, this.f2857m);
                                                                                                    if (m1619n != null) {
                                                                                                        ArrayList arrayList6 = new ArrayList();
                                                                                                        Iterator it8 = arrayList.iterator();
                                                                                                        while (it8.hasNext()) {
                                                                                                            Object next2 = it8.next();
                                                                                                            if (Math.abs(((C0854f) next2).m1770a().centerY() - m1619n.m1770a().centerY()) <= 180) {
                                                                                                                arrayList6.add(next2);
                                                                                                            }
                                                                                                        }
                                                                                                        Iterator it9 = arrayList6.iterator();
                                                                                                        if (it9.hasNext()) {
                                                                                                            ?? next3 = it9.next();
                                                                                                            C0854f c0854f9 = next3;
                                                                                                            if (it9.hasNext()) {
                                                                                                                int abs = Math.abs(((C0854f) next3).m1770a().centerY() - m1619n.m1770a().centerY());
                                                                                                                do {
                                                                                                                    Object next4 = it9.next();
                                                                                                                    int abs2 = Math.abs(((C0854f) next4).m1770a().centerY() - m1619n.m1770a().centerY());
                                                                                                                    next3 = next3;
                                                                                                                    if (abs > abs2) {
                                                                                                                        next3 = next4;
                                                                                                                        abs = abs2;
                                                                                                                    }
                                                                                                                } while (it9.hasNext());
                                                                                                                c0854f9 = next3;
                                                                                                            }
                                                                                                            c0854f3 = c0854f9;
                                                                                                        } else {
                                                                                                            c0854f3 = null;
                                                                                                        }
                                                                                                        c0854f2 = c0854f3;
                                                                                                    } else {
                                                                                                        c0854f2 = null;
                                                                                                    }
                                                                                                }
                                                                                                str9 = str40;
                                                                                                charSequence2 = charSequence6;
                                                                                                charSequence3 = charSequence7;
                                                                                                charSequence4 = charSequence8;
                                                                                                str11 = str37;
                                                                                                str12 = str36;
                                                                                                str13 = str38;
                                                                                                str14 = str39;
                                                                                            } catch (Exception unused15) {
                                                                                                String str41 = str31;
                                                                                                str10 = str33;
                                                                                                str12 = str27;
                                                                                                str11 = str28;
                                                                                                str9 = str41;
                                                                                                charSequence2 = charSequence6;
                                                                                                charSequence3 = charSequence7;
                                                                                            }
                                                                                        } catch (Exception unused16) {
                                                                                            enumC1187a = enumC1187a4;
                                                                                            str5 = "omnibox";
                                                                                            str6 = "EditText";
                                                                                            str7 = "url_bar";
                                                                                            str8 = "toLowerCase(...)";
                                                                                            str2 = str34;
                                                                                        }
                                                                                    } catch (Exception unused17) {
                                                                                        enumC1187a = enumC1187a4;
                                                                                        str5 = "omnibox";
                                                                                        str6 = "EditText";
                                                                                        str7 = "url_bar";
                                                                                        str8 = "toLowerCase(...)";
                                                                                        i5 = i;
                                                                                    }
                                                                                } catch (Exception unused18) {
                                                                                    enumC1187a = enumC1187a4;
                                                                                    str5 = "omnibox";
                                                                                    str6 = "EditText";
                                                                                    str7 = "url_bar";
                                                                                    str8 = "toLowerCase(...)";
                                                                                    str9 = str31;
                                                                                    str10 = "compile(...)";
                                                                                    i5 = i;
                                                                                }
                                                                            } catch (Exception unused19) {
                                                                                enumC1187a = enumC1187a4;
                                                                                str5 = "omnibox";
                                                                                str9 = str31;
                                                                                str10 = "compile(...)";
                                                                                i5 = i;
                                                                                str11 = "EditText";
                                                                                str13 = "url_bar";
                                                                                str14 = "toLowerCase(...)";
                                                                                charSequence2 = charSequence6;
                                                                                charSequence3 = charSequence7;
                                                                                charSequence4 = charSequence8;
                                                                                str12 = str5;
                                                                                rect = null;
                                                                                if (i5 != 0) {
                                                                                }
                                                                                str15 = str9;
                                                                                str16 = str14;
                                                                                charSequence8 = charSequence4;
                                                                                str17 = "ROOT";
                                                                                charSequence7 = charSequence3;
                                                                                charSequence6 = charSequence2;
                                                                                enumC1187a2 = enumC1187a;
                                                                                list2 = list;
                                                                                accessibilityNodeInfo2 = accessibilityNodeInfo;
                                                                                jarvisAccessibilityService2 = jarvisAccessibilityService;
                                                                                i6 = i5;
                                                                                i7 = i4;
                                                                                c1558t = c1558t4;
                                                                                Integer num3222222 = this.f2859o;
                                                                                Integer num22222222 = this.f2858n;
                                                                                EnumC1187a enumC1187a52222222 = enumC1187a2;
                                                                                if (rect != null) {
                                                                                }
                                                                                jarvisAccessibilityService4 = jarvisAccessibilityService2;
                                                                                i12 = i6;
                                                                                str19 = str17;
                                                                                str20 = str16;
                                                                                if (z2) {
                                                                                }
                                                                                if (str25 != null) {
                                                                                }
                                                                                z22 = false;
                                                                                C0057n.f227a.m192x(EnumC0050g.f189f);
                                                                                C0070d c0070d2222222 = C0062s.f273a;
                                                                                str24 = "type:";
                                                                                String concat22222222 = str24.concat(str25 == null ? "focused-field" : str25);
                                                                                C0048e c0048e2222222 = C0057n.f228b;
                                                                                if (c0048e2222222 != null) {
                                                                                }
                                                                                C0864p c0864p2222222 = new C0864p(jarvisAccessibilityService4, c0865q.f2861q, c1558t, c0865q.f2860p, i14, z22, null);
                                                                                JarvisAccessibilityService jarvisAccessibilityService62222222 = jarvisAccessibilityService4;
                                                                                c0865q.f2846b = jarvisAccessibilityService62222222;
                                                                                c0865q.f2847c = c1558t;
                                                                                c0865q.f2848d = null;
                                                                                c0865q.f2849e = null;
                                                                                c0865q.f2850f = null;
                                                                                c0865q.f2852h = i14;
                                                                                c0865q.f2855k = 5;
                                                                                m198b = C0062s.m198b(concat22222222, r4, c0864p2222222, c0865q);
                                                                                enumC1187a3 = enumC1187a52222222;
                                                                                if (m198b == enumC1187a3) {
                                                                                }
                                                                            }
                                                                        } catch (Exception unused20) {
                                                                            enumC1187a = enumC1187a4;
                                                                            jarvisAccessibilityService = m1621r;
                                                                            str5 = "omnibox";
                                                                            i4 = i3;
                                                                        }
                                                                    } else {
                                                                        enumC1187a = enumC1187a4;
                                                                        jarvisAccessibilityService = m1621r;
                                                                        i4 = i3;
                                                                        str9 = str31;
                                                                        str10 = "compile(...)";
                                                                        i5 = i;
                                                                        str11 = "EditText";
                                                                        str13 = "url_bar";
                                                                        str14 = "toLowerCase(...)";
                                                                        charSequence2 = charSequence6;
                                                                        charSequence3 = charSequence7;
                                                                        charSequence4 = charSequence8;
                                                                        str12 = "omnibox";
                                                                    }
                                                                    c0854f2 = null;
                                                                }
                                                            } catch (Exception unused21) {
                                                                enumC1187a = enumC1187a4;
                                                                jarvisAccessibilityService = m1621r;
                                                                str12 = "omnibox";
                                                                str11 = "EditText";
                                                                i4 = i3;
                                                                charSequence3 = charSequence7;
                                                                str9 = str31;
                                                                str10 = "compile(...)";
                                                                str13 = "url_bar";
                                                                str14 = "toLowerCase(...)";
                                                                i5 = i;
                                                                charSequence2 = charSequence6;
                                                                charSequence4 = charSequence8;
                                                                rect = null;
                                                                if (i5 != 0) {
                                                                }
                                                                str15 = str9;
                                                                str16 = str14;
                                                                charSequence8 = charSequence4;
                                                                str17 = "ROOT";
                                                                charSequence7 = charSequence3;
                                                                charSequence6 = charSequence2;
                                                                enumC1187a2 = enumC1187a;
                                                                list2 = list;
                                                                accessibilityNodeInfo2 = accessibilityNodeInfo;
                                                                jarvisAccessibilityService2 = jarvisAccessibilityService;
                                                                i6 = i5;
                                                                i7 = i4;
                                                                c1558t = c1558t4;
                                                                Integer num32222222 = this.f2859o;
                                                                Integer num222222222 = this.f2858n;
                                                                EnumC1187a enumC1187a522222222 = enumC1187a2;
                                                                if (rect != null) {
                                                                }
                                                                jarvisAccessibilityService4 = jarvisAccessibilityService2;
                                                                i12 = i6;
                                                                str19 = str17;
                                                                str20 = str16;
                                                                if (z2) {
                                                                }
                                                                if (str25 != null) {
                                                                }
                                                                z22 = false;
                                                                C0057n.f227a.m192x(EnumC0050g.f189f);
                                                                C0070d c0070d22222222 = C0062s.f273a;
                                                                str24 = "type:";
                                                                String concat222222222 = str24.concat(str25 == null ? "focused-field" : str25);
                                                                C0048e c0048e22222222 = C0057n.f228b;
                                                                if (c0048e22222222 != null) {
                                                                }
                                                                C0864p c0864p22222222 = new C0864p(jarvisAccessibilityService4, c0865q.f2861q, c1558t, c0865q.f2860p, i14, z22, null);
                                                                JarvisAccessibilityService jarvisAccessibilityService622222222 = jarvisAccessibilityService4;
                                                                c0865q.f2846b = jarvisAccessibilityService622222222;
                                                                c0865q.f2847c = c1558t;
                                                                c0865q.f2848d = null;
                                                                c0865q.f2849e = null;
                                                                c0865q.f2850f = null;
                                                                c0865q.f2852h = i14;
                                                                c0865q.f2855k = 5;
                                                                m198b = C0062s.m198b(concat222222222, r4, c0864p22222222, c0865q);
                                                                enumC1187a3 = enumC1187a522222222;
                                                                if (m198b == enumC1187a3) {
                                                                }
                                                            }
                                                        }
                                                        z8 = true;
                                                        if (z8) {
                                                        }
                                                        c0854f2 = null;
                                                    } else {
                                                        enumC1187a = enumC1187a4;
                                                        jarvisAccessibilityService = m1621r;
                                                        str5 = "omnibox";
                                                        str6 = "EditText";
                                                        str7 = "url_bar";
                                                        str8 = "toLowerCase(...)";
                                                        i4 = i3;
                                                        str9 = str31;
                                                        str10 = "compile(...)";
                                                        i5 = i;
                                                        try {
                                                            Iterator it10 = list.iterator();
                                                            while (true) {
                                                                if (it10.hasNext()) {
                                                                    ?? next5 = it10.next();
                                                                    C0854f c0854f10 = (C0854f) next5;
                                                                    String m1775f2 = c0854f10.m1775f();
                                                                    Locale locale4 = Locale.ROOT;
                                                                    AbstractC1547i.m3504d("ROOT", locale4);
                                                                    String lowerCase3 = m1775f2.toLowerCase(locale4);
                                                                    str14 = str8;
                                                                    try {
                                                                        AbstractC1547i.m3504d(str14, lowerCase3);
                                                                        str13 = str7;
                                                                        try {
                                                                            if (AbstractC2049j.m4276G0(c0854f10.m1777h(), str13, true)) {
                                                                                charSequence2 = charSequence6;
                                                                                charSequence3 = charSequence7;
                                                                                charSequence4 = charSequence8;
                                                                                str11 = str6;
                                                                                str12 = str5;
                                                                            } else {
                                                                                str12 = str5;
                                                                                try {
                                                                                    if (AbstractC2049j.m4276G0(c0854f10.m1777h(), str12, true)) {
                                                                                        charSequence2 = charSequence6;
                                                                                        charSequence3 = charSequence7;
                                                                                        charSequence4 = charSequence8;
                                                                                        str11 = str6;
                                                                                    } else {
                                                                                        charSequence4 = charSequence8;
                                                                                        try {
                                                                                            m4276G02 = AbstractC2049j.m4276G0(lowerCase3, charSequence4, false);
                                                                                            if (m4276G02) {
                                                                                                charSequence2 = charSequence6;
                                                                                                charSequence3 = charSequence7;
                                                                                            } else {
                                                                                                charSequence3 = charSequence7;
                                                                                                try {
                                                                                                    m4276G03 = AbstractC2049j.m4276G0(lowerCase3, charSequence3, false);
                                                                                                    if (!m4276G03) {
                                                                                                        m4276G04 = AbstractC2049j.m4276G0(lowerCase3, "enter a prompt", false);
                                                                                                        if (!m4276G04) {
                                                                                                            m4276G05 = AbstractC2049j.m4276G0(lowerCase3, "write a prompt", false);
                                                                                                            if (!m4276G05) {
                                                                                                                charSequence2 = charSequence6;
                                                                                                                try {
                                                                                                                    m4276G06 = AbstractC2049j.m4276G0(lowerCase3, charSequence2, false);
                                                                                                                    if (m4276G06) {
                                                                                                                        it = it10;
                                                                                                                    } else {
                                                                                                                        it = it10;
                                                                                                                        m4276G07 = AbstractC2049j.m4276G0(lowerCase3, "describe", false);
                                                                                                                        if (!m4276G07) {
                                                                                                                            str11 = str6;
                                                                                                                            z4 = false;
                                                                                                                            if (z4) {
                                                                                                                                c0854f = next5;
                                                                                                                            } else {
                                                                                                                                str6 = str11;
                                                                                                                                str8 = str14;
                                                                                                                                charSequence8 = charSequence4;
                                                                                                                                str7 = str13;
                                                                                                                                charSequence7 = charSequence3;
                                                                                                                                str5 = str12;
                                                                                                                                it10 = it;
                                                                                                                                charSequence6 = charSequence2;
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                    if (c0854f10.m1779j()) {
                                                                                                                        str11 = str6;
                                                                                                                    } else {
                                                                                                                        String m1771b = c0854f10.m1771b();
                                                                                                                        str11 = str6;
                                                                                                                        try {
                                                                                                                            if (AbstractC2049j.m4276G0(m1771b, str11, true)) {
                                                                                                                            }
                                                                                                                            z4 = false;
                                                                                                                            if (z4) {
                                                                                                                            }
                                                                                                                        } catch (Exception unused22) {
                                                                                                                        }
                                                                                                                    }
                                                                                                                    z4 = true;
                                                                                                                    if (z4) {
                                                                                                                    }
                                                                                                                } catch (Exception unused23) {
                                                                                                                    str11 = str6;
                                                                                                                    rect = null;
                                                                                                                    if (i5 != 0) {
                                                                                                                    }
                                                                                                                    str15 = str9;
                                                                                                                    str16 = str14;
                                                                                                                    charSequence8 = charSequence4;
                                                                                                                    str17 = "ROOT";
                                                                                                                    charSequence7 = charSequence3;
                                                                                                                    charSequence6 = charSequence2;
                                                                                                                    enumC1187a2 = enumC1187a;
                                                                                                                    list2 = list;
                                                                                                                    accessibilityNodeInfo2 = accessibilityNodeInfo;
                                                                                                                    jarvisAccessibilityService2 = jarvisAccessibilityService;
                                                                                                                    i6 = i5;
                                                                                                                    i7 = i4;
                                                                                                                    c1558t = c1558t4;
                                                                                                                    Integer num322222222 = this.f2859o;
                                                                                                                    Integer num2222222222 = this.f2858n;
                                                                                                                    EnumC1187a enumC1187a5222222222 = enumC1187a2;
                                                                                                                    if (rect != null) {
                                                                                                                    }
                                                                                                                    jarvisAccessibilityService4 = jarvisAccessibilityService2;
                                                                                                                    i12 = i6;
                                                                                                                    str19 = str17;
                                                                                                                    str20 = str16;
                                                                                                                    if (z2) {
                                                                                                                    }
                                                                                                                    if (str25 != null) {
                                                                                                                    }
                                                                                                                    z22 = false;
                                                                                                                    C0057n.f227a.m192x(EnumC0050g.f189f);
                                                                                                                    C0070d c0070d222222222 = C0062s.f273a;
                                                                                                                    str24 = "type:";
                                                                                                                    String concat2222222222 = str24.concat(str25 == null ? "focused-field" : str25);
                                                                                                                    C0048e c0048e222222222 = C0057n.f228b;
                                                                                                                    if (c0048e222222222 != null) {
                                                                                                                    }
                                                                                                                    C0864p c0864p222222222 = new C0864p(jarvisAccessibilityService4, c0865q.f2861q, c1558t, c0865q.f2860p, i14, z22, null);
                                                                                                                    JarvisAccessibilityService jarvisAccessibilityService6222222222 = jarvisAccessibilityService4;
                                                                                                                    c0865q.f2846b = jarvisAccessibilityService6222222222;
                                                                                                                    c0865q.f2847c = c1558t;
                                                                                                                    c0865q.f2848d = null;
                                                                                                                    c0865q.f2849e = null;
                                                                                                                    c0865q.f2850f = null;
                                                                                                                    c0865q.f2852h = i14;
                                                                                                                    c0865q.f2855k = 5;
                                                                                                                    m198b = C0062s.m198b(concat2222222222, r4, c0864p222222222, c0865q);
                                                                                                                    enumC1187a3 = enumC1187a5222222222;
                                                                                                                    if (m198b == enumC1187a3) {
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                    charSequence2 = charSequence6;
                                                                                                } catch (Exception unused24) {
                                                                                                    charSequence2 = charSequence6;
                                                                                                }
                                                                                            }
                                                                                            str11 = str6;
                                                                                            it = it10;
                                                                                            z4 = true;
                                                                                            if (z4) {
                                                                                            }
                                                                                        } catch (Exception unused25) {
                                                                                            charSequence2 = charSequence6;
                                                                                            charSequence3 = charSequence7;
                                                                                        }
                                                                                    }
                                                                                } catch (Exception unused26) {
                                                                                    charSequence2 = charSequence6;
                                                                                    charSequence3 = charSequence7;
                                                                                    charSequence4 = charSequence8;
                                                                                }
                                                                            }
                                                                            it = it10;
                                                                            z4 = false;
                                                                            if (z4) {
                                                                            }
                                                                        } catch (Exception unused27) {
                                                                            charSequence2 = charSequence6;
                                                                            charSequence3 = charSequence7;
                                                                            charSequence4 = charSequence8;
                                                                            str11 = str6;
                                                                            str12 = str5;
                                                                            rect = null;
                                                                            if (i5 != 0) {
                                                                            }
                                                                            str15 = str9;
                                                                            str16 = str14;
                                                                            charSequence8 = charSequence4;
                                                                            str17 = "ROOT";
                                                                            charSequence7 = charSequence3;
                                                                            charSequence6 = charSequence2;
                                                                            enumC1187a2 = enumC1187a;
                                                                            list2 = list;
                                                                            accessibilityNodeInfo2 = accessibilityNodeInfo;
                                                                            jarvisAccessibilityService2 = jarvisAccessibilityService;
                                                                            i6 = i5;
                                                                            i7 = i4;
                                                                            c1558t = c1558t4;
                                                                            Integer num3222222222 = this.f2859o;
                                                                            Integer num22222222222 = this.f2858n;
                                                                            EnumC1187a enumC1187a52222222222 = enumC1187a2;
                                                                            if (rect != null) {
                                                                            }
                                                                            jarvisAccessibilityService4 = jarvisAccessibilityService2;
                                                                            i12 = i6;
                                                                            str19 = str17;
                                                                            str20 = str16;
                                                                            if (z2) {
                                                                            }
                                                                            if (str25 != null) {
                                                                            }
                                                                            z22 = false;
                                                                            C0057n.f227a.m192x(EnumC0050g.f189f);
                                                                            C0070d c0070d2222222222 = C0062s.f273a;
                                                                            str24 = "type:";
                                                                            String concat22222222222 = str24.concat(str25 == null ? "focused-field" : str25);
                                                                            C0048e c0048e2222222222 = C0057n.f228b;
                                                                            if (c0048e2222222222 != null) {
                                                                            }
                                                                            C0864p c0864p2222222222 = new C0864p(jarvisAccessibilityService4, c0865q.f2861q, c1558t, c0865q.f2860p, i14, z22, null);
                                                                            JarvisAccessibilityService jarvisAccessibilityService62222222222 = jarvisAccessibilityService4;
                                                                            c0865q.f2846b = jarvisAccessibilityService62222222222;
                                                                            c0865q.f2847c = c1558t;
                                                                            c0865q.f2848d = null;
                                                                            c0865q.f2849e = null;
                                                                            c0865q.f2850f = null;
                                                                            c0865q.f2852h = i14;
                                                                            c0865q.f2855k = 5;
                                                                            m198b = C0062s.m198b(concat22222222222, r4, c0864p2222222222, c0865q);
                                                                            enumC1187a3 = enumC1187a52222222222;
                                                                            if (m198b == enumC1187a3) {
                                                                            }
                                                                        }
                                                                    } catch (Exception unused28) {
                                                                        charSequence2 = charSequence6;
                                                                        charSequence3 = charSequence7;
                                                                        charSequence4 = charSequence8;
                                                                        str11 = str6;
                                                                        str12 = str5;
                                                                        str13 = str7;
                                                                    }
                                                                } else {
                                                                    charSequence2 = charSequence6;
                                                                    charSequence3 = charSequence7;
                                                                    charSequence4 = charSequence8;
                                                                    str11 = str6;
                                                                    str12 = str5;
                                                                    str13 = str7;
                                                                    str14 = str8;
                                                                    c0854f = null;
                                                                }
                                                            }
                                                            c0854f2 = c0854f;
                                                        } catch (Exception unused29) {
                                                            charSequence2 = charSequence6;
                                                            charSequence3 = charSequence7;
                                                            charSequence4 = charSequence8;
                                                            str11 = str6;
                                                            str12 = str5;
                                                            str13 = str7;
                                                            str14 = str8;
                                                            rect = null;
                                                            if (i5 != 0) {
                                                            }
                                                            str15 = str9;
                                                            str16 = str14;
                                                            charSequence8 = charSequence4;
                                                            str17 = "ROOT";
                                                            charSequence7 = charSequence3;
                                                            charSequence6 = charSequence2;
                                                            enumC1187a2 = enumC1187a;
                                                            list2 = list;
                                                            accessibilityNodeInfo2 = accessibilityNodeInfo;
                                                            jarvisAccessibilityService2 = jarvisAccessibilityService;
                                                            i6 = i5;
                                                            i7 = i4;
                                                            c1558t = c1558t4;
                                                            Integer num32222222222 = this.f2859o;
                                                            Integer num222222222222 = this.f2858n;
                                                            EnumC1187a enumC1187a522222222222 = enumC1187a2;
                                                            if (rect != null) {
                                                            }
                                                            jarvisAccessibilityService4 = jarvisAccessibilityService2;
                                                            i12 = i6;
                                                            str19 = str17;
                                                            str20 = str16;
                                                            if (z2) {
                                                            }
                                                            if (str25 != null) {
                                                            }
                                                            z22 = false;
                                                            C0057n.f227a.m192x(EnumC0050g.f189f);
                                                            C0070d c0070d22222222222 = C0062s.f273a;
                                                            str24 = "type:";
                                                            String concat222222222222 = str24.concat(str25 == null ? "focused-field" : str25);
                                                            C0048e c0048e22222222222 = C0057n.f228b;
                                                            if (c0048e22222222222 != null) {
                                                            }
                                                            C0864p c0864p22222222222 = new C0864p(jarvisAccessibilityService4, c0865q.f2861q, c1558t, c0865q.f2860p, i14, z22, null);
                                                            JarvisAccessibilityService jarvisAccessibilityService622222222222 = jarvisAccessibilityService4;
                                                            c0865q.f2846b = jarvisAccessibilityService622222222222;
                                                            c0865q.f2847c = c1558t;
                                                            c0865q.f2848d = null;
                                                            c0865q.f2849e = null;
                                                            c0865q.f2850f = null;
                                                            c0865q.f2852h = i14;
                                                            c0865q.f2855k = 5;
                                                            m198b = C0062s.m198b(concat222222222222, r4, c0864p22222222222, c0865q);
                                                            enumC1187a3 = enumC1187a522222222222;
                                                            if (m198b == enumC1187a3) {
                                                            }
                                                        }
                                                    }
                                                    if (c0854f2 != null) {
                                                        if (c0854f2.m1779j()) {
                                                            z6 = true;
                                                        } else {
                                                            z6 = true;
                                                            if (AbstractC2049j.m4276G0(c0854f2.m1771b(), str11, true)) {
                                                            }
                                                            z7 = false;
                                                            if (!z7) {
                                                                c0854f2 = null;
                                                            }
                                                            if (c0854f2 != null) {
                                                                rect = c0854f2.m1770a();
                                                                if (i5 != 0) {
                                                                    c0852d = c0848a.f2736b;
                                                                    if (((Boolean) c0852d.f2757g.m4750f()).booleanValue()) {
                                                                        c0852d2 = c0848a.f2736b;
                                                                        if (!C0852d.m1761b(c0852d2)) {
                                                                            c1558t2 = c1558t4;
                                                                            str15 = str9;
                                                                            str16 = str14;
                                                                            charSequence8 = charSequence4;
                                                                            str17 = "ROOT";
                                                                            charSequence7 = charSequence3;
                                                                            charSequence6 = charSequence2;
                                                                            accessibilityNodeInfo2 = accessibilityNodeInfo;
                                                                            z5 = z2;
                                                                            i8 = i5;
                                                                            i7 = i4;
                                                                            i9 = 0;
                                                                            rect2 = rect;
                                                                            jarvisAccessibilityService3 = jarvisAccessibilityService;
                                                                            if (i9 < 20) {
                                                                                c0852d6 = c0848a.f2736b;
                                                                                if (!C0852d.m1761b(c0852d6)) {
                                                                                    this.f2846b = jarvisAccessibilityService3;
                                                                                    this.f2847c = c1558t2;
                                                                                    this.f2848d = accessibilityNodeInfo2;
                                                                                    this.f2849e = list;
                                                                                    this.f2850f = rect2;
                                                                                    this.f2851g = z5;
                                                                                    this.f2852h = i8;
                                                                                    this.f2853i = i7;
                                                                                    this.f2854j = i9;
                                                                                    this.f2855k = 4;
                                                                                    JarvisAccessibilityService jarvisAccessibilityService7 = jarvisAccessibilityService3;
                                                                                    c1558t3 = c1558t2;
                                                                                    enumC1187a4 = enumC1187a;
                                                                                    if (AbstractC2168v.m4504g(100L, this) == enumC1187a4) {
                                                                                        return enumC1187a4;
                                                                                    }
                                                                                    jarvisAccessibilityService3 = jarvisAccessibilityService7;
                                                                                    i15 = 1;
                                                                                    i9 += i15;
                                                                                    enumC1187a = enumC1187a4;
                                                                                    c1558t2 = c1558t3;
                                                                                    if (i9 < 20) {
                                                                                    }
                                                                                }
                                                                            }
                                                                            jarvisAccessibilityService2 = jarvisAccessibilityService3;
                                                                            C1558t c1558t5 = c1558t2;
                                                                            enumC1187a2 = enumC1187a;
                                                                            z2 = z5;
                                                                            list2 = list;
                                                                            rect = rect2;
                                                                            c1558t = c1558t5;
                                                                            i6 = i8;
                                                                            Integer num322222222222 = this.f2859o;
                                                                            Integer num2222222222222 = this.f2858n;
                                                                            EnumC1187a enumC1187a5222222222222 = enumC1187a2;
                                                                            if (rect != null) {
                                                                                c1558t.f5536b = rect;
                                                                                AbstractC1382f.m3302b(Log.i("VisualTaskOrchestrator", "Using real input bounds " + rect + " (ignoring model coordinates x=" + num2222222222222 + " y=" + num322222222222 + ")"));
                                                                                c0865q = this;
                                                                            } else {
                                                                                if (num2222222222222 != null && num322222222222 != null && new C1951c().m4195f(num2222222222222.intValue()) && new C1951c().m4195f(num322222222222.intValue())) {
                                                                                    if (i6 != 0 || i7 != 0) {
                                                                                        c0852d5 = c0848a.f2736b;
                                                                                        break;
                                                                                    }
                                                                                    DisplayMetrics displayMetrics = jarvisAccessibilityService2.getResources().getDisplayMetrics();
                                                                                    float intValue = (num2222222222222.intValue() / 1000.0f) * displayMetrics.widthPixels;
                                                                                    float intValue2 = (num322222222222.intValue() / 1000.0f) * displayMetrics.heightPixels;
                                                                                    float f3 = 40;
                                                                                    float f4 = 30;
                                                                                    Rect rect3 = new Rect((int) (intValue - f3), (int) (intValue2 - f4), (int) (intValue + f3), (int) (intValue2 + f4));
                                                                                    c1558t.f5536b = rect3;
                                                                                    AbstractC1382f.m3302b(Log.i("VisualTaskOrchestrator", "Direct visual focus at normalized (" + num2222222222222 + ", " + num322222222222 + ") -> targetRect " + rect3));
                                                                                    c0865q = this;
                                                                                }
                                                                                if (i6 != 0 || i7 != 0) {
                                                                                    String str42 = i7 != 0 ? "Google AI Studio" : "Google Flow";
                                                                                    c0852d3 = c0848a.f2736b;
                                                                                    if (C0852d.m1761b(c0852d3)) {
                                                                                        concat = str42.concat("'s prompt field could not be identified from the current frame. Keep the editor/composer visible and inspect the screen before retrying.");
                                                                                    } else {
                                                                                        c0852d4 = c0848a.f2736b;
                                                                                        concat = ((Boolean) c0852d4.f2757g.m4750f()).booleanValue() ? str42.concat("'s prompt field is not exposed to accessibility. Screen Share is enabled, but Android has not delivered a fresh frame yet; wait for the preview to update and retry once.") : str42.concat("'s prompt field is not exposed to accessibility and no visual frame is available. Enable Screen Share once, then JARVIS can target the visible prompt field.");
                                                                                    }
                                                                                    String str43 = concat;
                                                                                    c0752e4 = c0848a.f2735a;
                                                                                    c0752e4.getClass();
                                                                                    return new C0853e(false, str43, C0752e.m1620o(accessibilityNodeInfo2, list2), false, AbstractC1382f.m3301a(false), 8);
                                                                                }
                                                                                if (str25 == null || AbstractC2049j.m4286Q0(str25)) {
                                                                                    c0865q = this;
                                                                                    jarvisAccessibilityService4 = jarvisAccessibilityService2;
                                                                                    i12 = i6;
                                                                                    str19 = str17;
                                                                                    str20 = str16;
                                                                                    Iterator it11 = list2.iterator();
                                                                                    while (true) {
                                                                                        if (it11.hasNext()) {
                                                                                            obj2 = it11.next();
                                                                                            C0854f c0854f11 = (C0854f) obj2;
                                                                                            String m1775f3 = c0854f11.m1775f();
                                                                                            Locale locale5 = Locale.ROOT;
                                                                                            String m244q2 = AbstractC0087a.m244q(locale5, str19, m1775f3, locale5, str20);
                                                                                            CharSequence charSequence9 = charSequence8;
                                                                                            m4276G014 = AbstractC2049j.m4276G0(m244q2, charSequence9, false);
                                                                                            if (!m4276G014) {
                                                                                                m4276G015 = AbstractC2049j.m4276G0(m244q2, "describe your", false);
                                                                                                if (!m4276G015) {
                                                                                                    charSequence5 = charSequence7;
                                                                                                    m4276G016 = AbstractC2049j.m4276G0(m244q2, charSequence5, false);
                                                                                                    if (m4276G016) {
                                                                                                        it3 = it11;
                                                                                                    } else {
                                                                                                        it3 = it11;
                                                                                                        CharSequence charSequence10 = charSequence6;
                                                                                                        m4276G017 = AbstractC2049j.m4276G0(m244q2, charSequence10, false);
                                                                                                        if (!m4276G017) {
                                                                                                            charSequence6 = charSequence10;
                                                                                                        } else if (!c0854f11.m1779j()) {
                                                                                                            charSequence6 = charSequence10;
                                                                                                            z15 = true;
                                                                                                            break;
                                                                                                        } else {
                                                                                                            charSequence6 = charSequence10;
                                                                                                        }
                                                                                                        z16 = false;
                                                                                                        if (z16) {
                                                                                                            charSequence8 = charSequence9;
                                                                                                            charSequence7 = charSequence5;
                                                                                                            it11 = it3;
                                                                                                        }
                                                                                                    }
                                                                                                    z15 = true;
                                                                                                    if (!AbstractC2049j.m4276G0(c0854f11.m1777h(), str13, z15)) {
                                                                                                        z16 = true;
                                                                                                        if (z16) {
                                                                                                        }
                                                                                                    }
                                                                                                    z16 = false;
                                                                                                    if (z16) {
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                            it3 = it11;
                                                                                            charSequence5 = charSequence7;
                                                                                            z15 = true;
                                                                                            if (!AbstractC2049j.m4276G0(c0854f11.m1777h(), str13, z15)) {
                                                                                            }
                                                                                            z16 = false;
                                                                                            if (z16) {
                                                                                            }
                                                                                        } else {
                                                                                            obj2 = null;
                                                                                        }
                                                                                    }
                                                                                    C0854f c0854f12 = (C0854f) obj2;
                                                                                    ArrayList arrayList7 = new ArrayList();
                                                                                    for (Iterator it12 = list2.iterator(); it12.hasNext(); it12 = it2) {
                                                                                        Object next6 = it12.next();
                                                                                        C0854f c0854f13 = (C0854f) next6;
                                                                                        if (!c0854f13.m1779j()) {
                                                                                            it2 = it12;
                                                                                            z13 = true;
                                                                                            break;
                                                                                        } else {
                                                                                            it2 = it12;
                                                                                            z13 = true;
                                                                                        }
                                                                                        if (!AbstractC2049j.m4276G0(c0854f13.m1777h(), str13, z13) && !AbstractC2049j.m4276G0(c0854f13.m1777h(), str12, z13)) {
                                                                                            z14 = true;
                                                                                            if (!z14) {
                                                                                                arrayList7.add(next6);
                                                                                            }
                                                                                        }
                                                                                        z14 = false;
                                                                                        if (!z14) {
                                                                                        }
                                                                                    }
                                                                                    if (c0854f12 == null && (c0854f12 = (C0854f) AbstractC0929i.m1919q0(arrayList7)) == null) {
                                                                                        Iterator it13 = list2.iterator();
                                                                                        while (true) {
                                                                                            if (it13.hasNext()) {
                                                                                                c0854f4 = it13.next();
                                                                                                C0854f c0854f14 = (C0854f) c0854f4;
                                                                                                if ((!c0854f14.m1779j() || AbstractC2049j.m4276G0(c0854f14.m1777h(), str13, true) || AbstractC2049j.m4276G0(c0854f14.m1777h(), str12, true)) ? false : true) {
                                                                                                }
                                                                                            } else {
                                                                                                c0854f4 = 0;
                                                                                            }
                                                                                        }
                                                                                        c0854f12 = c0854f4;
                                                                                    }
                                                                                    c1558t.f5536b = c0854f12 != null ? c0854f12.m1770a() : null;
                                                                                } else {
                                                                                    ArrayList arrayList8 = new ArrayList();
                                                                                    for (Object obj8 : list2) {
                                                                                        C0854f c0854f15 = (C0854f) obj8;
                                                                                        if (!c0854f15.m1779j()) {
                                                                                            z20 = true;
                                                                                            break;
                                                                                        } else {
                                                                                            z20 = true;
                                                                                        }
                                                                                        if (!AbstractC2049j.m4276G0(c0854f15.m1777h(), str13, z20) && !AbstractC2049j.m4276G0(c0854f15.m1777h(), str12, z20)) {
                                                                                            z21 = true;
                                                                                            if (!z21) {
                                                                                                arrayList8.add(obj8);
                                                                                            }
                                                                                        }
                                                                                        z21 = false;
                                                                                        if (!z21) {
                                                                                        }
                                                                                    }
                                                                                    Locale locale6 = Locale.ROOT;
                                                                                    str19 = str17;
                                                                                    str20 = str16;
                                                                                    String m244q3 = AbstractC0087a.m244q(locale6, str19, str25, locale6, str20);
                                                                                    Pattern compile3 = Pattern.compile("[^\\p{L}\\p{N}]+");
                                                                                    String str44 = str10;
                                                                                    AbstractC1547i.m3504d(str44, compile3);
                                                                                    AbstractC2049j.m4294Y0(0);
                                                                                    Matcher matcher3 = compile3.matcher(m244q3);
                                                                                    if (matcher3.find()) {
                                                                                        ArrayList arrayList9 = new ArrayList(10);
                                                                                        int i23 = 0;
                                                                                        while (true) {
                                                                                            i23 = AbstractC0087a.m235h(matcher3, m244q3, i23, arrayList9);
                                                                                            if (matcher3.find()) {
                                                                                                m244q3 = m244q3;
                                                                                                str44 = str44;
                                                                                            } else {
                                                                                                AbstractC0087a.m223A(m244q3, i23, arrayList9);
                                                                                                list5 = arrayList9;
                                                                                            }
                                                                                        }
                                                                                    } else {
                                                                                        list5 = AbstractC0979a.m2020C(m244q3.toString());
                                                                                    }
                                                                                    ArrayList arrayList10 = new ArrayList();
                                                                                    for (Object obj9 : list5) {
                                                                                        if (((String) obj9).length() >= 2) {
                                                                                            arrayList10.add(obj9);
                                                                                        }
                                                                                    }
                                                                                    if (arrayList8.isEmpty()) {
                                                                                        String m241n = AbstractC0087a.m241n("The named input '", str25, "' is not exposed as an editable field. No text was entered.");
                                                                                        c0752e8 = c0848a.f2735a;
                                                                                        c0752e8.getClass();
                                                                                        return new C0853e(false, m241n, C0752e.m1620o(accessibilityNodeInfo2, list2), false, AbstractC1382f.m3301a(false), 8);
                                                                                    }
                                                                                    if (arrayList8.size() > 1) {
                                                                                        if (!arrayList8.isEmpty()) {
                                                                                            Iterator it14 = arrayList8.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                C0854f c0854f16 = (C0854f) it14.next();
                                                                                                Iterator it15 = it14;
                                                                                                str21 = str15;
                                                                                                String m4318b = AbstractC2059a.m4318b(c0854f16.m1775f(), str21, c0854f16.m1777h());
                                                                                                Locale locale7 = Locale.ROOT;
                                                                                                String m244q4 = AbstractC0087a.m244q(locale7, str19, m4318b, locale7, str20);
                                                                                                String lowerCase4 = str25.toLowerCase(locale7);
                                                                                                AbstractC1547i.m3504d(str20, lowerCase4);
                                                                                                m4276G018 = AbstractC2049j.m4276G0(m244q4, lowerCase4, false);
                                                                                                if (m4276G018) {
                                                                                                    z19 = false;
                                                                                                    if (z19) {
                                                                                                        c0752e6 = c0848a.f2735a;
                                                                                                        C0854f m1619n2 = C0752e.m1619n(c0752e6, list2, this.f2857m);
                                                                                                        if (m1619n2 != null) {
                                                                                                            ArrayList arrayList11 = new ArrayList();
                                                                                                            Iterator it16 = arrayList8.iterator();
                                                                                                            while (it16.hasNext()) {
                                                                                                                Object next7 = it16.next();
                                                                                                                if (Math.abs(((C0854f) next7).m1770a().centerY() - m1619n2.m1770a().centerY()) <= 180) {
                                                                                                                    arrayList11.add(next7);
                                                                                                                }
                                                                                                            }
                                                                                                            Iterator it17 = arrayList11.iterator();
                                                                                                            if (it17.hasNext()) {
                                                                                                                ?? next8 = it17.next();
                                                                                                                if (it17.hasNext()) {
                                                                                                                    int abs3 = Math.abs(((C0854f) next8).m1770a().centerY() - m1619n2.m1770a().centerY());
                                                                                                                    do {
                                                                                                                        Object next9 = it17.next();
                                                                                                                        int abs4 = Math.abs(((C0854f) next9).m1770a().centerY() - m1619n2.m1770a().centerY());
                                                                                                                        next8 = next8;
                                                                                                                        if (abs3 > abs4) {
                                                                                                                            next8 = next9;
                                                                                                                            abs3 = abs4;
                                                                                                                        }
                                                                                                                    } while (it17.hasNext());
                                                                                                                }
                                                                                                                c0854f6 = next8;
                                                                                                            } else {
                                                                                                                c0854f6 = null;
                                                                                                            }
                                                                                                            c0854f5 = c0854f6;
                                                                                                        } else {
                                                                                                            c0854f5 = null;
                                                                                                        }
                                                                                                        if (c0854f5 == null) {
                                                                                                            String m241n2 = AbstractC0087a.m241n("Could not uniquely identify the '", str25, "' input. No text was entered; inspect the current screen and name the exact field.");
                                                                                                            c0752e7 = c0848a.f2735a;
                                                                                                            c0752e7.getClass();
                                                                                                            return new C0853e(false, m241n2, C0752e.m1620o(accessibilityNodeInfo2, list2), false, AbstractC1382f.m3301a(false), 8);
                                                                                                        }
                                                                                                        c1558t.f5536b = c0854f5.m1770a();
                                                                                                        c0865q = this;
                                                                                                        jarvisAccessibilityService4 = jarvisAccessibilityService2;
                                                                                                        i12 = i6;
                                                                                                    }
                                                                                                } else {
                                                                                                    str15 = str21;
                                                                                                    it14 = it15;
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        str21 = str15;
                                                                                        z19 = true;
                                                                                        if (z19) {
                                                                                        }
                                                                                    } else {
                                                                                        str21 = str15;
                                                                                    }
                                                                                    ArrayList arrayList12 = new ArrayList();
                                                                                    Iterator it18 = arrayList8.iterator();
                                                                                    while (it18.hasNext()) {
                                                                                        JarvisAccessibilityService jarvisAccessibilityService8 = jarvisAccessibilityService2;
                                                                                        Object next10 = it18.next();
                                                                                        C0854f c0854f17 = (C0854f) next10;
                                                                                        Iterator it19 = it18;
                                                                                        int i24 = i6;
                                                                                        String m4318b2 = AbstractC2059a.m4318b(c0854f17.m1775f(), str21, c0854f17.m1777h());
                                                                                        Locale locale8 = Locale.ROOT;
                                                                                        String m244q5 = AbstractC0087a.m244q(locale8, str19, m4318b2, locale8, str20);
                                                                                        Pattern compile4 = Pattern.compile("[^\\p{L}\\p{N}]+");
                                                                                        AbstractC1547i.m3504d(str44, compile4);
                                                                                        AbstractC2049j.m4294Y0(0);
                                                                                        Matcher matcher4 = compile4.matcher(m244q5);
                                                                                        if (matcher4.find()) {
                                                                                            str22 = str21;
                                                                                            str23 = str44;
                                                                                            ArrayList arrayList13 = new ArrayList(10);
                                                                                            int i25 = 0;
                                                                                            do {
                                                                                                i25 = AbstractC0087a.m235h(matcher4, m244q5, i25, arrayList13);
                                                                                            } while (matcher4.find());
                                                                                            AbstractC0087a.m223A(m244q5, i25, arrayList13);
                                                                                            list6 = arrayList13;
                                                                                        } else {
                                                                                            list6 = AbstractC0979a.m2020C(m244q5.toString());
                                                                                            str22 = str21;
                                                                                            str23 = str44;
                                                                                        }
                                                                                        if (!arrayList10.isEmpty()) {
                                                                                            if (!arrayList10.isEmpty()) {
                                                                                                Iterator it20 = arrayList10.iterator();
                                                                                                while (it20.hasNext()) {
                                                                                                    if (!list6.contains((String) it20.next())) {
                                                                                                        z18 = false;
                                                                                                        if (z18) {
                                                                                                            z17 = true;
                                                                                                            if (!z17) {
                                                                                                                arrayList12.add(next10);
                                                                                                            }
                                                                                                            jarvisAccessibilityService2 = jarvisAccessibilityService8;
                                                                                                            it18 = it19;
                                                                                                            i6 = i24;
                                                                                                            str44 = str23;
                                                                                                            str21 = str22;
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                            z18 = true;
                                                                                            if (z18) {
                                                                                            }
                                                                                        }
                                                                                        z17 = false;
                                                                                        if (!z17) {
                                                                                        }
                                                                                        jarvisAccessibilityService2 = jarvisAccessibilityService8;
                                                                                        it18 = it19;
                                                                                        i6 = i24;
                                                                                        str44 = str23;
                                                                                        str21 = str22;
                                                                                    }
                                                                                    jarvisAccessibilityService4 = jarvisAccessibilityService2;
                                                                                    i12 = i6;
                                                                                    if (arrayList12.size() == 1) {
                                                                                        i13 = 0;
                                                                                        obj3 = arrayList12.get(0);
                                                                                    } else {
                                                                                        i13 = 0;
                                                                                        obj3 = null;
                                                                                    }
                                                                                    C0854f c0854f18 = (C0854f) obj3;
                                                                                    if (c0854f18 == null) {
                                                                                        c0854f18 = arrayList8.size() == 1 ? arrayList8.get(i13) : null;
                                                                                    }
                                                                                    Rect m1770a = c0854f18 != null ? c0854f18.m1770a() : null;
                                                                                    c1558t.f5536b = m1770a;
                                                                                    if (m1770a == null) {
                                                                                        String m241n3 = AbstractC0087a.m241n("Could not uniquely identify the '", str25, "' input. No text was entered.");
                                                                                        c0752e5 = c0848a.f2735a;
                                                                                        c0752e5.getClass();
                                                                                        return new C0853e(false, m241n3, C0752e.m1620o(accessibilityNodeInfo2, list2), false, AbstractC1382f.m3301a(false), 8);
                                                                                    }
                                                                                    c0865q = this;
                                                                                }
                                                                                i14 = (z2 && i12 == 0) ? 0 : 1;
                                                                                if (str25 != null) {
                                                                                    Locale locale9 = Locale.ROOT;
                                                                                    String m244q6 = AbstractC0087a.m244q(locale9, str19, str25, locale9, str20);
                                                                                    List m1931g02 = AbstractC0930j.m1931g0("recipient", "email", "message", "compose", "subject", "body", "to");
                                                                                    if (!m1931g02.isEmpty()) {
                                                                                        Iterator it21 = m1931g02.iterator();
                                                                                        while (it21.hasNext()) {
                                                                                            m4276G019 = AbstractC2049j.m4276G0(m244q6, (CharSequence) it21.next(), false);
                                                                                            if (m4276G019) {
                                                                                                z24 = true;
                                                                                                if (z24) {
                                                                                                    z22 = true;
                                                                                                    C0057n.f227a.m192x(EnumC0050g.f189f);
                                                                                                    C0070d c0070d222222222222 = C0062s.f273a;
                                                                                                    str24 = "type:";
                                                                                                    String concat2222222222222 = str24.concat(str25 == null ? "focused-field" : str25);
                                                                                                    C0048e c0048e222222222222 = C0057n.f228b;
                                                                                                    Long m3303c = c0048e222222222222 != null ? AbstractC1382f.m3303c(c0048e222222222222.m165a()) : null;
                                                                                                    C0864p c0864p222222222222 = new C0864p(jarvisAccessibilityService4, c0865q.f2861q, c1558t, c0865q.f2860p, i14, z22, null);
                                                                                                    JarvisAccessibilityService jarvisAccessibilityService6222222222222 = jarvisAccessibilityService4;
                                                                                                    c0865q.f2846b = jarvisAccessibilityService6222222222222;
                                                                                                    c0865q.f2847c = c1558t;
                                                                                                    c0865q.f2848d = null;
                                                                                                    c0865q.f2849e = null;
                                                                                                    c0865q.f2850f = null;
                                                                                                    c0865q.f2852h = i14;
                                                                                                    c0865q.f2855k = 5;
                                                                                                    m198b = C0062s.m198b(concat2222222222222, m3303c, c0864p222222222222, c0865q);
                                                                                                    enumC1187a3 = enumC1187a5222222222222;
                                                                                                    if (m198b == enumC1187a3) {
                                                                                                        return enumC1187a3;
                                                                                                    }
                                                                                                    jarvisAccessibilityService5 = jarvisAccessibilityService6222222222222;
                                                                                                    z23 = true;
                                                                                                    m3501a = AbstractC1547i.m3501a(m198b, AbstractC1382f.m3301a(z23));
                                                                                                    AccessibilityNodeInfo m3034D3 = jarvisAccessibilityService5.m3034D();
                                                                                                    String str45 = (m3034D3 != null || (packageName2 = m3034D3.getPackageName()) == null || (obj4 = packageName2.toString()) == null) ? str : obj4;
                                                                                                    if (i14 != 0) {
                                                                                                        i16 = 1;
                                                                                                        if (!AbstractC2049j.m4276G0(str45, charSequence, true) && !AbstractC2049j.m4276G0(str45, str4, true)) {
                                                                                                            i17 = 0;
                                                                                                            if (m3501a && i17 != 0) {
                                                                                                                c0865q.f2846b = jarvisAccessibilityService5;
                                                                                                                c0865q.f2847c = c1558t;
                                                                                                                c0865q.f2851g = m3501a;
                                                                                                                c0865q.f2852h = i17;
                                                                                                                c0865q.f2855k = 6;
                                                                                                                if (AbstractC2168v.m4504g(300L, c0865q) == enumC1187a3) {
                                                                                                                    return enumC1187a3;
                                                                                                                }
                                                                                                            }
                                                                                                            if (m3501a && c0865q.f2860p && i17 == 0) {
                                                                                                                c0865q.f2846b = jarvisAccessibilityService5;
                                                                                                                c0865q.f2847c = c1558t;
                                                                                                                c0865q.f2851g = m3501a;
                                                                                                                c0865q.f2852h = i17;
                                                                                                                c0865q.f2855k = 7;
                                                                                                                if (AbstractC2168v.m4504g(120L, c0865q) == enumC1187a3) {
                                                                                                                    return enumC1187a3;
                                                                                                                }
                                                                                                            }
                                                                                                            c0865q.f2846b = jarvisAccessibilityService5;
                                                                                                            c0865q.f2847c = c1558t;
                                                                                                            c0865q.f2851g = m3501a;
                                                                                                            c0865q.f2852h = i17;
                                                                                                            c0865q.f2855k = 8;
                                                                                                            if (AbstractC2168v.m4504g(400L, c0865q) == enumC1187a3) {
                                                                                                                return enumC1187a3;
                                                                                                            }
                                                                                                            c0865q.f2846b = jarvisAccessibilityService5;
                                                                                                            c0865q.f2847c = c1558t;
                                                                                                            c0865q.f2851g = m3501a;
                                                                                                            c0865q.f2852h = i17;
                                                                                                            c0865q.f2855k = 9;
                                                                                                            if (C0848A.m1739b(c0848a, c0865q) == enumC1187a3) {
                                                                                                                return enumC1187a3;
                                                                                                            }
                                                                                                            m3034D = jarvisAccessibilityService5.m3034D();
                                                                                                            if (m3034D == null) {
                                                                                                                m3034D = jarvisAccessibilityService5.m3034D();
                                                                                                            }
                                                                                                            if (m3034D != null) {
                                                                                                                c0752e9 = c0848a.f2735a;
                                                                                                                list7 = c0752e9.m1628B(m3034D);
                                                                                                            } else {
                                                                                                                list7 = c0938r;
                                                                                                            }
                                                                                                            if (i17 != 0) {
                                                                                                                if (m3501a && jarvisAccessibilityService5.m3035E()) {
                                                                                                                    accessibilityNodeInfo3 = m3034D;
                                                                                                                    i18 = i16;
                                                                                                                } else {
                                                                                                                    accessibilityNodeInfo3 = m3034D;
                                                                                                                    i18 = 0;
                                                                                                                }
                                                                                                                ?? r12 = (m3501a || i18 == 0) ? 0 : i16;
                                                                                                                c0752e10 = c0848a.f2735a;
                                                                                                                c0752e10.getClass();
                                                                                                                C0848A.m1756u(jarvisAccessibilityService5, C0752e.m1620o(accessibilityNodeInfo3, list7));
                                                                                                                ?? r02 = C0057n.f227a;
                                                                                                                if (str25 == null) {
                                                                                                                    str25 = str2;
                                                                                                                }
                                                                                                                r02.m185o(str24.concat(str25), r12 != 0 ? "field readback verified" : "field readback failed", r12);
                                                                                                                r02.m192x(r12 != 0 ? EnumC0050g.f191h : EnumC0050g.f193j);
                                                                                                                String str46 = r12 != 0 ? "Text entered and verified in the named input. Inspect the fresh screen; submit only by clicking the visible intended control when the user explicitly requested submission." : (m3501a && i18 == 0 && i17 != 0) ? "NOT CONFIRMED: the text was sent but is NOT visible in the page input. Do NOT say it was typed and do NOT tap Generate. LOOK at the latest screen frame: if the prompt box still shows its placeholder, tap inside the prompt box ONCE, then call type_text again. If it fails twice, tell the user honestly." : (m3501a && i18 == 0) ? "FAILED: Text input was attempted, but could NOT be verified in the input field. NEXT ACTION: Tap the input box directly to focus it, then retry." : i17 != 0 ? "FAILED: No page input box was found (the address bar is never used). If this is the Flow homepage there is NO prompt box yet: tap '+ New project' first, wait for the editor, then call type_text." : "FAILED: Could not type into input field. Tap the text field first, then call type_text.";
                                                                                                                c0752e11 = c0848a.f2735a;
                                                                                                                c0752e11.getClass();
                                                                                                                return new C0853e(r12, str46, C0752e.m1620o(accessibilityNodeInfo3, list7), false, AbstractC1382f.m3301a(r12), 8);
                                                                                                            }
                                                                                                            Rect rect4 = (Rect) c1558t.f5536b;
                                                                                                            c0865q.f2846b = jarvisAccessibilityService5;
                                                                                                            c0865q.f2847c = m3034D;
                                                                                                            c0865q.f2848d = list7;
                                                                                                            c0865q.f2851g = m3501a;
                                                                                                            c0865q.f2852h = i17;
                                                                                                            c0865q.f2855k = 10;
                                                                                                            m164a = C0046c.f136a.m164a(jarvisAccessibilityService5, rect4, c0865q.f2861q, 2, c0865q);
                                                                                                            if (m164a == enumC1187a3) {
                                                                                                                return enumC1187a3;
                                                                                                            }
                                                                                                            accessibilityNodeInfo3 = m3034D;
                                                                                                            i18 = ((C0066w) m164a).m201a();
                                                                                                            if (m3501a) {
                                                                                                            }
                                                                                                            c0752e10 = c0848a.f2735a;
                                                                                                            c0752e10.getClass();
                                                                                                            C0848A.m1756u(jarvisAccessibilityService5, C0752e.m1620o(accessibilityNodeInfo3, list7));
                                                                                                            ?? r022 = C0057n.f227a;
                                                                                                            if (str25 == null) {
                                                                                                            }
                                                                                                            r022.m185o(str24.concat(str25), r12 != 0 ? "field readback verified" : "field readback failed", r12);
                                                                                                            r022.m192x(r12 != 0 ? EnumC0050g.f191h : EnumC0050g.f193j);
                                                                                                            String str462 = r12 != 0 ? "Text entered and verified in the named input. Inspect the fresh screen; submit only by clicking the visible intended control when the user explicitly requested submission." : (m3501a && i18 == 0 && i17 != 0) ? "NOT CONFIRMED: the text was sent but is NOT visible in the page input. Do NOT say it was typed and do NOT tap Generate. LOOK at the latest screen frame: if the prompt box still shows its placeholder, tap inside the prompt box ONCE, then call type_text again. If it fails twice, tell the user honestly." : (m3501a && i18 == 0) ? "FAILED: Text input was attempted, but could NOT be verified in the input field. NEXT ACTION: Tap the input box directly to focus it, then retry." : i17 != 0 ? "FAILED: No page input box was found (the address bar is never used). If this is the Flow homepage there is NO prompt box yet: tap '+ New project' first, wait for the editor, then call type_text." : "FAILED: Could not type into input field. Tap the text field first, then call type_text.";
                                                                                                            c0752e11 = c0848a.f2735a;
                                                                                                            c0752e11.getClass();
                                                                                                            return new C0853e(r12, str462, C0752e.m1620o(accessibilityNodeInfo3, list7), false, AbstractC1382f.m3301a(r12), 8);
                                                                                                        }
                                                                                                    } else {
                                                                                                        i16 = 1;
                                                                                                    }
                                                                                                    i17 = i16;
                                                                                                    if (m3501a) {
                                                                                                        c0865q.f2846b = jarvisAccessibilityService5;
                                                                                                        c0865q.f2847c = c1558t;
                                                                                                        c0865q.f2851g = m3501a;
                                                                                                        c0865q.f2852h = i17;
                                                                                                        c0865q.f2855k = 6;
                                                                                                        if (AbstractC2168v.m4504g(300L, c0865q) == enumC1187a3) {
                                                                                                        }
                                                                                                    }
                                                                                                    if (m3501a) {
                                                                                                        c0865q.f2846b = jarvisAccessibilityService5;
                                                                                                        c0865q.f2847c = c1558t;
                                                                                                        c0865q.f2851g = m3501a;
                                                                                                        c0865q.f2852h = i17;
                                                                                                        c0865q.f2855k = 7;
                                                                                                        if (AbstractC2168v.m4504g(120L, c0865q) == enumC1187a3) {
                                                                                                        }
                                                                                                    }
                                                                                                    c0865q.f2846b = jarvisAccessibilityService5;
                                                                                                    c0865q.f2847c = c1558t;
                                                                                                    c0865q.f2851g = m3501a;
                                                                                                    c0865q.f2852h = i17;
                                                                                                    c0865q.f2855k = 8;
                                                                                                    if (AbstractC2168v.m4504g(400L, c0865q) == enumC1187a3) {
                                                                                                    }
                                                                                                    c0865q.f2846b = jarvisAccessibilityService5;
                                                                                                    c0865q.f2847c = c1558t;
                                                                                                    c0865q.f2851g = m3501a;
                                                                                                    c0865q.f2852h = i17;
                                                                                                    c0865q.f2855k = 9;
                                                                                                    if (C0848A.m1739b(c0848a, c0865q) == enumC1187a3) {
                                                                                                    }
                                                                                                    m3034D = jarvisAccessibilityService5.m3034D();
                                                                                                    if (m3034D == null) {
                                                                                                    }
                                                                                                    if (m3034D != null) {
                                                                                                    }
                                                                                                    if (i17 != 0) {
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    z24 = false;
                                                                                    if (z24) {
                                                                                    }
                                                                                }
                                                                                z22 = false;
                                                                                C0057n.f227a.m192x(EnumC0050g.f189f);
                                                                                C0070d c0070d2222222222222 = C0062s.f273a;
                                                                                str24 = "type:";
                                                                                String concat22222222222222 = str24.concat(str25 == null ? "focused-field" : str25);
                                                                                C0048e c0048e2222222222222 = C0057n.f228b;
                                                                                if (c0048e2222222222222 != null) {
                                                                                }
                                                                                C0864p c0864p2222222222222 = new C0864p(jarvisAccessibilityService4, c0865q.f2861q, c1558t, c0865q.f2860p, i14, z22, null);
                                                                                JarvisAccessibilityService jarvisAccessibilityService62222222222222 = jarvisAccessibilityService4;
                                                                                c0865q.f2846b = jarvisAccessibilityService62222222222222;
                                                                                c0865q.f2847c = c1558t;
                                                                                c0865q.f2848d = null;
                                                                                c0865q.f2849e = null;
                                                                                c0865q.f2850f = null;
                                                                                c0865q.f2852h = i14;
                                                                                c0865q.f2855k = 5;
                                                                                m198b = C0062s.m198b(concat22222222222222, m3303c, c0864p2222222222222, c0865q);
                                                                                enumC1187a3 = enumC1187a5222222222222;
                                                                                if (m198b == enumC1187a3) {
                                                                                }
                                                                            }
                                                                            jarvisAccessibilityService4 = jarvisAccessibilityService2;
                                                                            i12 = i6;
                                                                            str19 = str17;
                                                                            str20 = str16;
                                                                            if (z2) {
                                                                            }
                                                                            if (str25 != null) {
                                                                            }
                                                                            z22 = false;
                                                                            C0057n.f227a.m192x(EnumC0050g.f189f);
                                                                            C0070d c0070d22222222222222 = C0062s.f273a;
                                                                            str24 = "type:";
                                                                            String concat222222222222222 = str24.concat(str25 == null ? "focused-field" : str25);
                                                                            C0048e c0048e22222222222222 = C0057n.f228b;
                                                                            if (c0048e22222222222222 != null) {
                                                                            }
                                                                            C0864p c0864p22222222222222 = new C0864p(jarvisAccessibilityService4, c0865q.f2861q, c1558t, c0865q.f2860p, i14, z22, null);
                                                                            JarvisAccessibilityService jarvisAccessibilityService622222222222222 = jarvisAccessibilityService4;
                                                                            c0865q.f2846b = jarvisAccessibilityService622222222222222;
                                                                            c0865q.f2847c = c1558t;
                                                                            c0865q.f2848d = null;
                                                                            c0865q.f2849e = null;
                                                                            c0865q.f2850f = null;
                                                                            c0865q.f2852h = i14;
                                                                            c0865q.f2855k = 5;
                                                                            m198b = C0062s.m198b(concat222222222222222, m3303c, c0864p22222222222222, c0865q);
                                                                            enumC1187a3 = enumC1187a5222222222222;
                                                                            if (m198b == enumC1187a3) {
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                str15 = str9;
                                                                str16 = str14;
                                                                charSequence8 = charSequence4;
                                                                str17 = "ROOT";
                                                                charSequence7 = charSequence3;
                                                                charSequence6 = charSequence2;
                                                                enumC1187a2 = enumC1187a;
                                                                list2 = list;
                                                                accessibilityNodeInfo2 = accessibilityNodeInfo;
                                                                jarvisAccessibilityService2 = jarvisAccessibilityService;
                                                                i6 = i5;
                                                                i7 = i4;
                                                                c1558t = c1558t4;
                                                                Integer num3222222222222 = this.f2859o;
                                                                Integer num22222222222222 = this.f2858n;
                                                                EnumC1187a enumC1187a52222222222222 = enumC1187a2;
                                                                if (rect != null) {
                                                                }
                                                                jarvisAccessibilityService4 = jarvisAccessibilityService2;
                                                                i12 = i6;
                                                                str19 = str17;
                                                                str20 = str16;
                                                                if (z2) {
                                                                }
                                                                if (str25 != null) {
                                                                }
                                                                z22 = false;
                                                                C0057n.f227a.m192x(EnumC0050g.f189f);
                                                                C0070d c0070d222222222222222 = C0062s.f273a;
                                                                str24 = "type:";
                                                                String concat2222222222222222 = str24.concat(str25 == null ? "focused-field" : str25);
                                                                C0048e c0048e222222222222222 = C0057n.f228b;
                                                                if (c0048e222222222222222 != null) {
                                                                }
                                                                C0864p c0864p222222222222222 = new C0864p(jarvisAccessibilityService4, c0865q.f2861q, c1558t, c0865q.f2860p, i14, z22, null);
                                                                JarvisAccessibilityService jarvisAccessibilityService6222222222222222 = jarvisAccessibilityService4;
                                                                c0865q.f2846b = jarvisAccessibilityService6222222222222222;
                                                                c0865q.f2847c = c1558t;
                                                                c0865q.f2848d = null;
                                                                c0865q.f2849e = null;
                                                                c0865q.f2850f = null;
                                                                c0865q.f2852h = i14;
                                                                c0865q.f2855k = 5;
                                                                m198b = C0062s.m198b(concat2222222222222222, m3303c, c0864p222222222222222, c0865q);
                                                                enumC1187a3 = enumC1187a52222222222222;
                                                                if (m198b == enumC1187a3) {
                                                                }
                                                            }
                                                        }
                                                        if (!AbstractC2049j.m4276G0(c0854f2.m1777h(), str13, z6) && !AbstractC2049j.m4276G0(c0854f2.m1777h(), str12, z6)) {
                                                            z7 = true;
                                                            if (!z7) {
                                                            }
                                                            if (c0854f2 != null) {
                                                            }
                                                        }
                                                        z7 = false;
                                                        if (!z7) {
                                                        }
                                                        if (c0854f2 != null) {
                                                        }
                                                    }
                                                    rect = null;
                                                    if (i5 != 0) {
                                                    }
                                                    str15 = str9;
                                                    str16 = str14;
                                                    charSequence8 = charSequence4;
                                                    str17 = "ROOT";
                                                    charSequence7 = charSequence3;
                                                    charSequence6 = charSequence2;
                                                    enumC1187a2 = enumC1187a;
                                                    list2 = list;
                                                    accessibilityNodeInfo2 = accessibilityNodeInfo;
                                                    jarvisAccessibilityService2 = jarvisAccessibilityService;
                                                    i6 = i5;
                                                    i7 = i4;
                                                    c1558t = c1558t4;
                                                    Integer num32222222222222 = this.f2859o;
                                                    Integer num222222222222222 = this.f2858n;
                                                    EnumC1187a enumC1187a522222222222222 = enumC1187a2;
                                                    if (rect != null) {
                                                    }
                                                    jarvisAccessibilityService4 = jarvisAccessibilityService2;
                                                    i12 = i6;
                                                    str19 = str17;
                                                    str20 = str16;
                                                    if (z2) {
                                                    }
                                                    if (str25 != null) {
                                                    }
                                                    z22 = false;
                                                    C0057n.f227a.m192x(EnumC0050g.f189f);
                                                    C0070d c0070d2222222222222222 = C0062s.f273a;
                                                    str24 = "type:";
                                                    String concat22222222222222222 = str24.concat(str25 == null ? "focused-field" : str25);
                                                    C0048e c0048e2222222222222222 = C0057n.f228b;
                                                    if (c0048e2222222222222222 != null) {
                                                    }
                                                    C0864p c0864p2222222222222222 = new C0864p(jarvisAccessibilityService4, c0865q.f2861q, c1558t, c0865q.f2860p, i14, z22, null);
                                                    JarvisAccessibilityService jarvisAccessibilityService62222222222222222 = jarvisAccessibilityService4;
                                                    c0865q.f2846b = jarvisAccessibilityService62222222222222222;
                                                    c0865q.f2847c = c1558t;
                                                    c0865q.f2848d = null;
                                                    c0865q.f2849e = null;
                                                    c0865q.f2850f = null;
                                                    c0865q.f2852h = i14;
                                                    c0865q.f2855k = 5;
                                                    m198b = C0062s.m198b(concat22222222222222222, m3303c, c0864p2222222222222222, c0865q);
                                                    enumC1187a3 = enumC1187a522222222222222;
                                                    if (m198b == enumC1187a3) {
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        charSequence = "chrome";
                                        str4 = "browser";
                                    }
                                    z3 = false;
                                    if (!z3) {
                                    }
                                }
                            }
                            i3 = 1;
                            List m1931g03 = AbstractC0930j.m1931g0("720p", "360p", "ingredients", "frames", "omni 1.1", "4s", "8s", "10s");
                            if (i != 0) {
                            }
                            z3 = false;
                            if (!z3) {
                            }
                        }
                    }
                }
                z2 = z25;
                i = 1;
                m4276G0 = AbstractC2049j.m4276G0(m244q, "aistudio.google", false);
                if (!m4276G0) {
                }
                i3 = 1;
                List m1931g032 = AbstractC0930j.m1931g0("720p", "360p", "ingredients", "frames", "omni 1.1", "4s", "8s", "10s");
                if (i != 0) {
                }
                z3 = false;
                if (!z3) {
                }
                break;
            case 1:
                AbstractC0730a.m1569P(obj);
                this.f2855k = 2;
                if (C0848A.m1739b(c0848a, this) == enumC1187a4) {
                }
                this.f2855k = 3;
                m1758t = c0848a.m1758t(this);
                if (m1758t == enumC1187a4) {
                }
                return new C0853e(false, "Google Flow's settings panel was open, so no text was typed. I closed the panel; inspect the refreshed screen and target the prompt field before retrying.", (String) m1758t, false, AbstractC1382f.m3301a(false), 8);
            case 2:
                AbstractC0730a.m1569P(obj);
                this.f2855k = 3;
                m1758t = c0848a.m1758t(this);
                if (m1758t == enumC1187a4) {
                }
                return new C0853e(false, "Google Flow's settings panel was open, so no text was typed. I closed the panel; inspect the refreshed screen and target the prompt field before retrying.", (String) m1758t, false, AbstractC1382f.m3301a(false), 8);
            case 3:
                AbstractC0730a.m1569P(obj);
                m1758t = obj;
                return new C0853e(false, "Google Flow's settings panel was open, so no text was typed. I closed the panel; inspect the refreshed screen and target the prompt field before retrying.", (String) m1758t, false, AbstractC1382f.m3301a(false), 8);
            case 4:
                int i26 = this.f2854j;
                int i27 = this.f2853i;
                int i28 = this.f2852h;
                boolean z26 = this.f2851g;
                Rect rect5 = this.f2850f;
                List list8 = this.f2849e;
                AccessibilityNodeInfo accessibilityNodeInfo5 = (AccessibilityNodeInfo) this.f2848d;
                C1558t c1558t6 = (C1558t) this.f2847c;
                JarvisAccessibilityService jarvisAccessibilityService9 = this.f2846b;
                AbstractC0730a.m1569P(obj);
                str16 = "toLowerCase(...)";
                str17 = "ROOT";
                str4 = "browser";
                str15 = str31;
                i8 = i28;
                i15 = 1;
                str12 = "omnibox";
                str = GeminiConstants.RELEASE_API_KEY;
                str10 = "compile(...)";
                i7 = i27;
                z5 = z26;
                list = list8;
                c1558t3 = c1558t6;
                charSequence = "chrome";
                jarvisAccessibilityService3 = jarvisAccessibilityService9;
                str11 = "EditText";
                str13 = "url_bar";
                i9 = i26;
                accessibilityNodeInfo2 = accessibilityNodeInfo5;
                str2 = "input";
                rect2 = rect5;
                i9 += i15;
                enumC1187a = enumC1187a4;
                c1558t2 = c1558t3;
                if (i9 < 20) {
                }
                jarvisAccessibilityService2 = jarvisAccessibilityService3;
                C1558t c1558t52 = c1558t2;
                enumC1187a2 = enumC1187a;
                z2 = z5;
                list2 = list;
                rect = rect2;
                c1558t = c1558t52;
                i6 = i8;
                Integer num322222222222222 = this.f2859o;
                Integer num2222222222222222 = this.f2858n;
                EnumC1187a enumC1187a5222222222222222 = enumC1187a2;
                if (rect != null) {
                }
                jarvisAccessibilityService4 = jarvisAccessibilityService2;
                i12 = i6;
                str19 = str17;
                str20 = str16;
                if (z2) {
                }
                if (str25 != null) {
                }
                z22 = false;
                C0057n.f227a.m192x(EnumC0050g.f189f);
                C0070d c0070d22222222222222222 = C0062s.f273a;
                str24 = "type:";
                String concat222222222222222222 = str24.concat(str25 == null ? "focused-field" : str25);
                C0048e c0048e22222222222222222 = C0057n.f228b;
                if (c0048e22222222222222222 != null) {
                }
                C0864p c0864p22222222222222222 = new C0864p(jarvisAccessibilityService4, c0865q.f2861q, c1558t, c0865q.f2860p, i14, z22, null);
                JarvisAccessibilityService jarvisAccessibilityService622222222222222222 = jarvisAccessibilityService4;
                c0865q.f2846b = jarvisAccessibilityService622222222222222222;
                c0865q.f2847c = c1558t;
                c0865q.f2848d = null;
                c0865q.f2849e = null;
                c0865q.f2850f = null;
                c0865q.f2852h = i14;
                c0865q.f2855k = 5;
                m198b = C0062s.m198b(concat222222222222222222, m3303c, c0864p22222222222222222, c0865q);
                enumC1187a3 = enumC1187a5222222222222222;
                if (m198b == enumC1187a3) {
                }
                break;
            case 5:
                int i29 = this.f2852h;
                C1558t c1558t7 = (C1558t) this.f2847c;
                jarvisAccessibilityService5 = this.f2846b;
                AbstractC0730a.m1569P(obj);
                charSequence = "chrome";
                c1558t = c1558t7;
                str = GeminiConstants.RELEASE_API_KEY;
                str4 = "browser";
                str2 = "input";
                z23 = true;
                c0865q = this;
                enumC1187a3 = enumC1187a4;
                i14 = i29;
                str24 = "type:";
                m198b = obj;
                m3501a = AbstractC1547i.m3501a(m198b, AbstractC1382f.m3301a(z23));
                AccessibilityNodeInfo m3034D32 = jarvisAccessibilityService5.m3034D();
                if (m3034D32 != null) {
                    break;
                }
                if (i14 != 0) {
                }
                i17 = i16;
                if (m3501a) {
                }
                if (m3501a) {
                }
                c0865q.f2846b = jarvisAccessibilityService5;
                c0865q.f2847c = c1558t;
                c0865q.f2851g = m3501a;
                c0865q.f2852h = i17;
                c0865q.f2855k = 8;
                if (AbstractC2168v.m4504g(400L, c0865q) == enumC1187a3) {
                }
                c0865q.f2846b = jarvisAccessibilityService5;
                c0865q.f2847c = c1558t;
                c0865q.f2851g = m3501a;
                c0865q.f2852h = i17;
                c0865q.f2855k = 9;
                if (C0848A.m1739b(c0848a, c0865q) == enumC1187a3) {
                }
                m3034D = jarvisAccessibilityService5.m3034D();
                if (m3034D == null) {
                }
                if (m3034D != null) {
                }
                if (i17 != 0) {
                }
                break;
            case 6:
                int i30 = this.f2852h;
                boolean z27 = this.f2851g;
                C1558t c1558t8 = (C1558t) this.f2847c;
                jarvisAccessibilityService5 = this.f2846b;
                AbstractC0730a.m1569P(obj);
                i17 = i30;
                c1558t = c1558t8;
                str2 = "input";
                c0865q = this;
                enumC1187a3 = enumC1187a4;
                m3501a = z27;
                str24 = "type:";
                i16 = 1;
                if (m3501a) {
                }
                c0865q.f2846b = jarvisAccessibilityService5;
                c0865q.f2847c = c1558t;
                c0865q.f2851g = m3501a;
                c0865q.f2852h = i17;
                c0865q.f2855k = 8;
                if (AbstractC2168v.m4504g(400L, c0865q) == enumC1187a3) {
                }
                c0865q.f2846b = jarvisAccessibilityService5;
                c0865q.f2847c = c1558t;
                c0865q.f2851g = m3501a;
                c0865q.f2852h = i17;
                c0865q.f2855k = 9;
                if (C0848A.m1739b(c0848a, c0865q) == enumC1187a3) {
                }
                m3034D = jarvisAccessibilityService5.m3034D();
                if (m3034D == null) {
                }
                if (m3034D != null) {
                }
                if (i17 != 0) {
                }
                break;
            case Platform.AIX /* 7 */:
                int i31 = this.f2852h;
                boolean z28 = this.f2851g;
                C1558t c1558t9 = (C1558t) this.f2847c;
                jarvisAccessibilityService5 = this.f2846b;
                AbstractC0730a.m1569P(obj);
                i17 = i31;
                c1558t = c1558t9;
                str2 = "input";
                c0865q = this;
                enumC1187a3 = enumC1187a4;
                m3501a = z28;
                str24 = "type:";
                i16 = 1;
                c0865q.f2846b = jarvisAccessibilityService5;
                c0865q.f2847c = c1558t;
                c0865q.f2851g = m3501a;
                c0865q.f2852h = i17;
                c0865q.f2855k = 8;
                if (AbstractC2168v.m4504g(400L, c0865q) == enumC1187a3) {
                }
                c0865q.f2846b = jarvisAccessibilityService5;
                c0865q.f2847c = c1558t;
                c0865q.f2851g = m3501a;
                c0865q.f2852h = i17;
                c0865q.f2855k = 9;
                if (C0848A.m1739b(c0848a, c0865q) == enumC1187a3) {
                }
                m3034D = jarvisAccessibilityService5.m3034D();
                if (m3034D == null) {
                }
                if (m3034D != null) {
                }
                if (i17 != 0) {
                }
                break;
            case Platform.ANDROID /* 8 */:
                int i32 = this.f2852h;
                boolean z29 = this.f2851g;
                C1558t c1558t10 = (C1558t) this.f2847c;
                jarvisAccessibilityService5 = this.f2846b;
                AbstractC0730a.m1569P(obj);
                i17 = i32;
                c1558t = c1558t10;
                str2 = "input";
                c0865q = this;
                enumC1187a3 = enumC1187a4;
                m3501a = z29;
                str24 = "type:";
                i16 = 1;
                c0865q.f2846b = jarvisAccessibilityService5;
                c0865q.f2847c = c1558t;
                c0865q.f2851g = m3501a;
                c0865q.f2852h = i17;
                c0865q.f2855k = 9;
                if (C0848A.m1739b(c0848a, c0865q) == enumC1187a3) {
                }
                m3034D = jarvisAccessibilityService5.m3034D();
                if (m3034D == null) {
                }
                if (m3034D != null) {
                }
                if (i17 != 0) {
                }
                break;
            case Platform.GNU /* 9 */:
                int i33 = this.f2852h;
                boolean z30 = this.f2851g;
                C1558t c1558t11 = (C1558t) this.f2847c;
                jarvisAccessibilityService5 = this.f2846b;
                AbstractC0730a.m1569P(obj);
                i17 = i33;
                c1558t = c1558t11;
                str2 = "input";
                c0865q = this;
                enumC1187a3 = enumC1187a4;
                m3501a = z30;
                str24 = "type:";
                i16 = 1;
                m3034D = jarvisAccessibilityService5.m3034D();
                if (m3034D == null) {
                }
                if (m3034D != null) {
                }
                if (i17 != 0) {
                }
                break;
            case 10:
                int i34 = this.f2852h;
                m3501a = this.f2851g;
                List list9 = (List) this.f2848d;
                accessibilityNodeInfo3 = (AccessibilityNodeInfo) this.f2847c;
                jarvisAccessibilityService5 = this.f2846b;
                AbstractC0730a.m1569P(obj);
                m164a = obj;
                i17 = i34;
                list7 = list9;
                str2 = "input";
                str24 = "type:";
                i16 = 1;
                i18 = ((C0066w) m164a).m201a();
                if (m3501a) {
                }
                c0752e10 = c0848a.f2735a;
                c0752e10.getClass();
                C0848A.m1756u(jarvisAccessibilityService5, C0752e.m1620o(accessibilityNodeInfo3, list7));
                ?? r0222 = C0057n.f227a;
                if (str25 == null) {
                }
                r0222.m185o(str24.concat(str25), r12 != 0 ? "field readback verified" : "field readback failed", r12);
                r0222.m192x(r12 != 0 ? EnumC0050g.f191h : EnumC0050g.f193j);
                String str4622 = r12 != 0 ? "Text entered and verified in the named input. Inspect the fresh screen; submit only by clicking the visible intended control when the user explicitly requested submission." : (m3501a && i18 == 0 && i17 != 0) ? "NOT CONFIRMED: the text was sent but is NOT visible in the page input. Do NOT say it was typed and do NOT tap Generate. LOOK at the latest screen frame: if the prompt box still shows its placeholder, tap inside the prompt box ONCE, then call type_text again. If it fails twice, tell the user honestly." : (m3501a && i18 == 0) ? "FAILED: Text input was attempted, but could NOT be verified in the input field. NEXT ACTION: Tap the input box directly to focus it, then retry." : i17 != 0 ? "FAILED: No page input box was found (the address bar is never used). If this is the Flow homepage there is NO prompt box yet: tap '+ New project' first, wait for the editor, then call type_text." : "FAILED: Could not type into input field. Tap the text field first, then call type_text.";
                c0752e11 = c0848a.f2735a;
                c0752e11.getClass();
                return new C0853e(r12, str4622, C0752e.m1620o(accessibilityNodeInfo3, list7), false, AbstractC1382f.m3301a(r12), 8);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
