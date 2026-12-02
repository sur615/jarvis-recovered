package p082W1;

import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Display;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.room.RoomSQLiteQuery;
import com.jarvis.assistant.automation.accessibility.JarvisAccessibilityService;
import com.jarvis.assistant.data.model.GeminiConstants;
import com.sun.jna.Platform;
import com.sun.jna.win32.DLLCallback;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.AbstractC1547i;
import kotlin.jvm.internal.C1556r;
import kotlin.jvm.internal.C1558t;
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
import p088Y1.AbstractC0928h;
import p088Y1.AbstractC0929i;
import p088Y1.AbstractC0930j;
import p088Y1.AbstractC0931k;
import p092a.AbstractC0979a;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1382f;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1532p;
import p152p2.C1951c;
import p163s2.AbstractC2049j;
import p163s2.AbstractC2057r;
import p163s2.EnumC2048i;
import p167t2.AbstractC2168v;
import p167t2.InterfaceC2164t;

/* renamed from: W1.m */
/* loaded from: classes.dex */
public final class C0861m extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public Object f2808b;

    /* renamed from: c */
    public Object f2809c;

    /* renamed from: d */
    public Object f2810d;

    /* renamed from: e */
    public Object f2811e;

    /* renamed from: f */
    public long f2812f;

    /* renamed from: g */
    public int f2813g;

    /* renamed from: h */
    public int f2814h;

    /* renamed from: i */
    public boolean f2815i;

    /* renamed from: j */
    public int f2816j;

    /* renamed from: k */
    public /* synthetic */ Object f2817k;

    /* renamed from: l */
    public final /* synthetic */ String f2818l;

    /* renamed from: m */
    public final /* synthetic */ C0848A f2819m;

    /* renamed from: n */
    public final /* synthetic */ String f2820n;

    /* renamed from: o */
    public final /* synthetic */ String f2821o;

    /* renamed from: p */
    public final /* synthetic */ Integer f2822p;

    /* renamed from: q */
    public final /* synthetic */ Integer f2823q;

    /* renamed from: r */
    public final /* synthetic */ boolean f2824r;

    /* renamed from: s */
    public final /* synthetic */ boolean f2825s;

    /* renamed from: t */
    public final /* synthetic */ Integer f2826t;

    /* renamed from: u */
    public final /* synthetic */ boolean f2827u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0861m(String str, C0848A c0848a, String str2, String str3, Integer num, Integer num2, boolean z2, boolean z3, Integer num3, boolean z4, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f2818l = str;
        this.f2819m = c0848a;
        this.f2820n = str2;
        this.f2821o = str3;
        this.f2822p = num;
        this.f2823q = num2;
        this.f2824r = z2;
        this.f2825s = z3;
        this.f2826t = num3;
        this.f2827u = z4;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        C0861m c0861m = new C0861m(this.f2818l, this.f2819m, this.f2820n, this.f2821o, this.f2822p, this.f2823q, this.f2824r, this.f2825s, this.f2826t, this.f2827u, interfaceC1170d);
        c0861m.f2817k = obj;
        return c0861m;
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0861m) create((InterfaceC2164t) obj, (InterfaceC1170d) obj2)).invokeSuspend(C0914j.f3069a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:495:0x07b6, code lost:
    
        if (r9.intValue() >= 880) goto L253;
     */
    /* JADX WARN: Code restructure failed: missing block: B:528:0x06e5, code lost:
    
        if (r14 != false) goto L221;
     */
    /* JADX WARN: Code restructure failed: missing block: B:580:0x0b32, code lost:
    
        r10 = r3.f2744j;
     */
    /* JADX WARN: Code restructure failed: missing block: B:623:0x0c46, code lost:
    
        if (r10.m1779j() == true) goto L413;
     */
    /* JADX WARN: Code restructure failed: missing block: B:628:0x0c56, code lost:
    
        if (p163s2.AbstractC2049j.m4276G0(r11, r0, r13) == r13) goto L413;
     */
    /* JADX WARN: Code restructure failed: missing block: B:633:0x0c67, code lost:
    
        if (p163s2.AbstractC2049j.m4276G0(r11, r34, r13) == r13) goto L413;
     */
    /* JADX WARN: Code restructure failed: missing block: B:635:0x0c6b, code lost:
    
        if (r6.f2826t != null) goto L469;
     */
    /* JADX WARN: Code restructure failed: missing block: B:636:0x0c6d, code lost:
    
        r11 = new java.util.ArrayList();
        r13 = r5.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:638:0x0c7a, code lost:
    
        if (r13.hasNext() == false) goto L875;
     */
    /* JADX WARN: Code restructure failed: missing block: B:639:0x0c7c, code lost:
    
        r14 = r13.next();
        r27 = (p082W1.C0854f) r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:640:0x0c88, code lost:
    
        if (r27.m1779j() != false) goto L432;
     */
    /* JADX WARN: Code restructure failed: missing block: B:641:0x0c8a, code lost:
    
        r34 = r10;
        r35 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:642:0x0c96, code lost:
    
        if (r27.m1770a().top <= 250) goto L877;
     */
    /* JADX WARN: Code restructure failed: missing block: B:644:0x0c9c, code lost:
    
        if (r27.m1778i() != false) goto L426;
     */
    /* JADX WARN: Code restructure failed: missing block: B:646:0x0ca6, code lost:
    
        if (r27.m1770a().top <= 280) goto L878;
     */
    /* JADX WARN: Code restructure failed: missing block: B:648:0x0cbf, code lost:
    
        r10 = r34;
        r13 = r35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:650:0x0cb0, code lost:
    
        if (p163s2.AbstractC2049j.m4286Q0(r27.m1776g()) == false) goto L430;
     */
    /* JADX WARN: Code restructure failed: missing block: B:652:0x0cba, code lost:
    
        if (p163s2.AbstractC2049j.m4286Q0(r27.m1772c()) != false) goto L879;
     */
    /* JADX WARN: Code restructure failed: missing block: B:654:0x0cbc, code lost:
    
        r11.add(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:657:0x0cc4, code lost:
    
        r34 = r10;
        r35 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:660:0x0cc9, code lost:
    
        r34 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:661:0x0ccf, code lost:
    
        if (r11.isEmpty() != false) goto L467;
     */
    /* JADX WARN: Code restructure failed: missing block: B:662:0x0cd1, code lost:
    
        r10 = java.util.Locale.ROOT;
        r10 = p010C1.AbstractC0087a.m244q(r10, "ROOT", r2, r10, "toLowerCase(...)");
        r13 = java.util.regex.Pattern.compile("\\s+");
        kotlin.jvm.internal.AbstractC1547i.m3504d(r9, r13);
        p163s2.AbstractC2049j.m4294Y0(0);
        r13 = r13.matcher(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:663:0x0cec, code lost:
    
        if (r13.find() != false) goto L438;
     */
    /* JADX WARN: Code restructure failed: missing block: B:664:0x0cee, code lost:
    
        r10 = p092a.AbstractC0979a.m2020C(r10.toString());
        r18 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:665:0x0d11, code lost:
    
        r9 = new java.util.ArrayList();
        r10 = r10.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:667:0x0d1e, code lost:
    
        if (r10.hasNext() == false) goto L881;
     */
    /* JADX WARN: Code restructure failed: missing block: B:668:0x0d20, code lost:
    
        r13 = r10.next();
        r27 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:669:0x0d2e, code lost:
    
        if (((java.lang.String) r13).length() <= 2) goto L883;
     */
    /* JADX WARN: Code restructure failed: missing block: B:670:0x0d30, code lost:
    
        r9.add(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:672:0x0d33, code lost:
    
        r10 = r27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:675:0x0d36, code lost:
    
        r10 = new java.util.ArrayList();
        r13 = r11.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:677:0x0d43, code lost:
    
        if (r13.hasNext() == false) goto L884;
     */
    /* JADX WARN: Code restructure failed: missing block: B:678:0x0d45, code lost:
    
        r14 = r13.next();
        r27 = (p082W1.C0854f) r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:679:0x0d51, code lost:
    
        if (r9.isEmpty() == false) goto L455;
     */
    /* JADX WARN: Code restructure failed: missing block: B:680:0x0d53, code lost:
    
        r40 = r0;
        r39 = r9;
        r35 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:682:0x0d85, code lost:
    
        r13 = r35;
        r9 = r39;
        r0 = r40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:683:0x0d5a, code lost:
    
        r34 = r9.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:685:0x0d62, code lost:
    
        if (r34.hasNext() == false) goto L888;
     */
    /* JADX WARN: Code restructure failed: missing block: B:686:0x0d64, code lost:
    
        r39 = r9;
        r9 = (java.lang.String) r34.next();
        r35 = r13;
        r13 = r27.m1775f();
        r40 = r0;
        r0 = java.util.Locale.ROOT;
        r0 = p163s2.AbstractC2049j.m4276G0(p010C1.AbstractC0087a.m244q(r0, "ROOT", r13, r0, "toLowerCase(...)"), r9, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:687:0x0d80, code lost:
    
        if (r0 == false) goto L462;
     */
    /* JADX WARN: Code restructure failed: missing block: B:688:0x0d8c, code lost:
    
        r13 = r35;
        r9 = r39;
        r0 = r40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:690:0x0d82, code lost:
    
        r10.add(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:694:0x0d93, code lost:
    
        r40 = r0;
        r0 = (p082W1.C0854f) p088Y1.AbstractC0929i.m1919q0(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:695:0x0d9b, code lost:
    
        if (r0 != null) goto L466;
     */
    /* JADX WARN: Code restructure failed: missing block: B:696:0x0d9d, code lost:
    
        r0 = (p082W1.C0854f) p088Y1.AbstractC0929i.m1918p0(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:697:0x0da3, code lost:
    
        android.util.Log.i(r32, "Prevented search bar re-tap: re-routing target from search bar to search result '" + r0.m1775f() + "' (id=" + r0.m1774e() + r44);
        r9 = r0;
        r0 = r32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:764:0x0cf9, code lost:
    
        r18 = r9;
        r14 = new java.util.ArrayList(10);
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:765:0x0d03, code lost:
    
        r9 = p010C1.AbstractC0087a.m235h(r13, r10, r9, r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:766:0x0d0b, code lost:
    
        if (r13.find() != false) goto L890;
     */
    /* JADX WARN: Code restructure failed: missing block: B:768:0x0d0d, code lost:
    
        p010C1.AbstractC0087a.m223A(r10, r9, r14);
        r10 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:770:0x0dce, code lost:
    
        r40 = r0;
        r18 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:841:0x02f5, code lost:
    
        if (r10 != false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:843:0x0326, code lost:
    
        return new p082W1.C0853e(false, "Blocked Gmail Send: the active user request did not explicitly ask to send an email. No message was sent.", p082W1.C0848A.m1738a(r3, r8), false, p108d2.AbstractC1382f.m3301a(false), 8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:849:0x030b, code lost:
    
        if (r1 != false) goto L69;
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x15d3  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x161d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x1625 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x133b  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x16ad  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x16b9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x16b0  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x162e  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x1639  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x1512  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x1349  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x14d9  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x13da  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x131d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:182:0x131e  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x1259  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x1279  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x135f  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x112e  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x1139  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x1129 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:223:0x1115 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:224:0x1116  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x1064  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x10ce  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x1154  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x10a0  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x10c3  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0fe1  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x1027  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x1059 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0f3d  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0f5f  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0f63  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0ecb  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0eeb  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x0e7d  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0e9d  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x0e4e  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x0e51  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x0ac4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:338:0x0aae A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:339:0x0aaf  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x08e2  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x08ec  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x08c7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:354:0x08c8  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x08a3  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x08b7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:362:0x08a6  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x1423  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x143d  */
    /* JADX WARN: Removed duplicated region for block: B:474:0x0736  */
    /* JADX WARN: Removed duplicated region for block: B:482:0x0787  */
    /* JADX WARN: Removed duplicated region for block: B:499:0x089a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:502:0x07c3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:505:0x07d1  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x1481  */
    /* JADX WARN: Removed duplicated region for block: B:513:0x07d5  */
    /* JADX WARN: Removed duplicated region for block: B:560:0x095c  */
    /* JADX WARN: Removed duplicated region for block: B:562:0x0978  */
    /* JADX WARN: Removed duplicated region for block: B:578:0x0b28  */
    /* JADX WARN: Removed duplicated region for block: B:596:0x0b96  */
    /* JADX WARN: Removed duplicated region for block: B:599:0x0bbb  */
    /* JADX WARN: Removed duplicated region for block: B:606:0x0be3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x14a9 A[LOOP:2: B:58:0x14a3->B:60:0x14a9, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:612:0x0c1a  */
    /* JADX WARN: Removed duplicated region for block: B:615:0x0c22  */
    /* JADX WARN: Removed duplicated region for block: B:618:0x0c2d  */
    /* JADX WARN: Removed duplicated region for block: B:621:0x0c3f  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x1509  */
    /* JADX WARN: Removed duplicated region for block: B:699:0x0de0  */
    /* JADX WARN: Removed duplicated region for block: B:707:0x0dfc  */
    /* JADX WARN: Removed duplicated region for block: B:711:0x0f9c  */
    /* JADX WARN: Removed duplicated region for block: B:715:0x1196  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x1536  */
    /* JADX WARN: Removed duplicated region for block: B:747:0x124f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:748:0x1250  */
    /* JADX WARN: Removed duplicated region for block: B:755:0x0e11  */
    /* JADX WARN: Removed duplicated region for block: B:775:0x0c25  */
    /* JADX WARN: Removed duplicated region for block: B:779:0x0b99  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x155b  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x15a8  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x15b5  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x132f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:236:0x1057 -> B:198:0x105a). Please report as a decompilation issue!!! */
    @Override // p108d2.AbstractC1377a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        boolean m4276G0;
        long currentTimeMillis;
        String str7;
        JarvisAccessibilityService jarvisAccessibilityService;
        JarvisAccessibilityService jarvisAccessibilityService2;
        long j;
        boolean m4276G02;
        boolean m4276G03;
        C0752e c0752e;
        C0752e c0752e2;
        boolean m4276G04;
        boolean m4276G05;
        boolean m4276G06;
        CharSequence packageName;
        Integer num;
        String str8;
        EnumC1187a enumC1187a;
        String str9;
        String str10;
        String str11;
        CharSequence charSequence;
        JarvisAccessibilityService jarvisAccessibilityService3;
        String str12;
        String str13;
        String str14;
        CharSequence charSequence2;
        String str15;
        CharSequence charSequence3;
        AccessibilityNodeInfo m3034D;
        C0752e c0752e3;
        List m1628B;
        String obj2;
        String str16;
        boolean z2;
        Pattern compile;
        String str17;
        boolean z3;
        C0752e c0752e4;
        C0752e c0752e5;
        boolean z4;
        String str18;
        String str19;
        String str20;
        C0854f c0854f;
        CharSequence charSequence4;
        CharSequence charSequence5;
        C0752e c0752e6;
        Object m1751n;
        AccessibilityNodeInfo accessibilityNodeInfo;
        JarvisAccessibilityService jarvisAccessibilityService4;
        C0752e c0752e7;
        String str21;
        boolean m4276G07;
        boolean z5;
        boolean z6;
        String str22;
        String str23;
        Object m1751n2;
        JarvisAccessibilityService jarvisAccessibilityService5;
        boolean m4276G08;
        boolean m4276G09;
        CharSequence packageName2;
        List list;
        JarvisAccessibilityService jarvisAccessibilityService6;
        int i;
        C1558t c1558t;
        AccessibilityNodeInfo accessibilityNodeInfo2;
        CharSequence packageName3;
        boolean z7;
        C0752e c0752e8;
        CharSequence packageName4;
        String obj3;
        String str24;
        C0059p c0059p;
        C0752e c0752e9;
        CharSequence charSequence6;
        C0752e c0752e10;
        C0854f c0854f2;
        Object m1751n3;
        CharSequence charSequence7;
        Iterator it;
        Integer num2;
        C0852d c0852d;
        C0752e c0752e11;
        Object next;
        CharSequence charSequence8;
        Integer num3;
        C1556r c1556r;
        C1556r c1556r2;
        C1556r c1556r3;
        C1556r c1556r4;
        CharSequence charSequence9;
        String str25;
        int i3;
        String str26;
        String str27;
        Integer num4;
        Integer num5;
        JarvisAccessibilityService jarvisAccessibilityService7;
        float f3;
        float f4;
        Integer num6;
        boolean m4276G010;
        JarvisAccessibilityService jarvisAccessibilityService8;
        WindowManager windowManager;
        DisplayMetrics displayMetrics;
        Display defaultDisplay;
        C0059p m881m;
        C0861m c0861m;
        int i4;
        Object m1751n4;
        EnumC1187a enumC1187a2;
        boolean m4276G011;
        boolean m4276G012;
        boolean m4276G013;
        boolean m4276G014;
        boolean m4276G015;
        float f5;
        boolean m4276G016;
        boolean m4276G017;
        boolean m4276G018;
        boolean m4276G019;
        boolean m4276G020;
        boolean m4276G021;
        boolean m4276G022;
        boolean m4276G023;
        boolean m4276G024;
        boolean m4276G025;
        boolean m4276G026;
        boolean m4276G027;
        boolean m4276G028;
        CharSequence packageName5;
        String obj4;
        List list2;
        boolean m4276G029;
        boolean m4276G030;
        Integer num7;
        Iterator it2;
        String str28;
        Display defaultDisplay2;
        boolean booleanValue;
        long j3;
        boolean z8;
        JarvisAccessibilityService jarvisAccessibilityService9;
        C0752e c0752e12;
        C0752e c0752e13;
        JarvisAccessibilityService jarvisAccessibilityService10;
        C0854f c0854f3;
        boolean z9;
        C0752e c0752e14;
        C0752e c0752e15;
        C0752e c0752e16;
        C0752e c0752e17;
        C0752e c0752e18;
        C0854f m1619n;
        Object m1751n5;
        JarvisAccessibilityService jarvisAccessibilityService11;
        C0059p c0059p2;
        AccessibilityNodeInfo accessibilityNodeInfo3;
        List list3;
        C0752e c0752e19;
        C0752e c0752e20;
        AccessibilityNodeInfo m3034D2;
        C0752e c0752e21;
        List<C0854f> m1628B2;
        boolean z10;
        C0752e c0752e22;
        CharSequence packageName6;
        String obj5;
        int i5;
        C0059p c0059p3;
        AccessibilityNodeInfo accessibilityNodeInfo4;
        Object obj6;
        C0048e c0048e;
        JarvisAccessibilityService jarvisAccessibilityService12;
        C0752e c0752e23;
        Object m1751n6;
        int i6;
        C0752e c0752e24;
        C0752e c0752e25;
        C0854f m1618m;
        JarvisAccessibilityService jarvisAccessibilityService13;
        boolean z11;
        String str29;
        long j4;
        C0854f c0854f4;
        String str30;
        String str31;
        String str32;
        C0848A c0848a;
        String str33;
        Object m1760w;
        C0854f c0854f5;
        String str34;
        C0059p c0059p4;
        boolean z12;
        long j5;
        String str35;
        AccessibilityNodeInfo accessibilityNodeInfo5;
        List list4;
        C0059p m1783b;
        boolean m196c;
        AccessibilityNodeInfo accessibilityNodeInfo6;
        String str36;
        String str37;
        JarvisAccessibilityService jarvisAccessibilityService14;
        boolean z13;
        String str38;
        String m1622s;
        String m244q;
        boolean z14;
        boolean m4276G031;
        Iterator it3;
        List m1931g0;
        boolean m4276G032;
        boolean z15;
        Matcher matcher;
        Collection collection;
        Iterator it4;
        ArrayList arrayList;
        Iterator it5;
        boolean z16;
        String str39;
        C0752e c0752e26;
        boolean m4276G033;
        boolean m4276G034;
        boolean m4276G035;
        boolean m4276G036;
        boolean m4276G037;
        boolean m4276G038;
        boolean m4276G039;
        Object obj7;
        C0752e c0752e27;
        C0861m c0861m2 = this;
        EnumC1187a enumC1187a3 = EnumC1187a.f4024b;
        int i7 = c0861m2.f2816j;
        String str40 = c0861m2.f2818l;
        String str41 = c0861m2.f2821o;
        String str42 = c0861m2.f2820n;
        C0848A c0848a2 = c0861m2.f2819m;
        String str43 = "Tap was dispatched for '";
        switch (i7) {
            case 0:
                str = "VisualTaskOrchestrator";
                AbstractC0730a.m1569P(obj);
                InterfaceC2164t interfaceC2164t = (InterfaceC2164t) c0861m2.f2817k;
                if (!AbstractC2049j.m4286Q0(str40)) {
                    C0057n.f227a.m179b(str40, "accessibility");
                }
                C0057n.f227a.m192x(EnumC0050g.f187d);
                c0848a2.f2737c = 0;
                c0848a2.f2738d = GeminiConstants.RELEASE_API_KEY;
                c0848a2.f2739e = 0;
                C0752e c0752e28 = JarvisAccessibilityService.f4595v;
                JarvisAccessibilityService m1621r = C0752e.m1621r();
                if (m1621r == null) {
                    return new C0853e(false, "Accessibility Service is not enabled. Please enable it in Settings.", null, false, null, 28);
                }
                if (C0848A.m1749l(c0848a2, str42, str41)) {
                    return new C0853e(false, AbstractC0087a.m241n("Sensitive action detected ('", str42, "'). Please ask the user for explicit confirmation before proceeding."), null, true, null, 20);
                }
                AccessibilityNodeInfo m3034D3 = m1621r.m3034D();
                String obj8 = (m3034D3 == null || (packageName = m3034D3.getPackageName()) == null) ? null : packageName.toString();
                if (obj8 == null) {
                    str4 = GeminiConstants.RELEASE_API_KEY;
                    str2 = "compile(...)";
                    str3 = str4;
                } else {
                    str2 = "compile(...)";
                    str3 = obj8;
                    str4 = GeminiConstants.RELEASE_API_KEY;
                }
                Locale locale = Locale.ROOT;
                String m244q2 = AbstractC0087a.m244q(locale, "ROOT", str3, locale, "toLowerCase(...)");
                str5 = str41;
                String lowerCase = str42.toLowerCase(locale);
                AbstractC1547i.m3504d("toLowerCase(...)", lowerCase);
                String obj9 = AbstractC2049j.m4303h1(lowerCase).toString();
                str6 = "Tapped '";
                m4276G0 = AbstractC2049j.m4276G0(m244q2, "com.google.android.gm", false);
                if (m4276G0 && (AbstractC1547i.m3501a(obj9, "send") || AbstractC1547i.m3501a(obj9, "send email") || AbstractC1547i.m3501a(obj9, "send message"))) {
                    String lowerCase2 = str40.toLowerCase(locale);
                    AbstractC1547i.m3504d("toLowerCase(...)", lowerCase2);
                    m4276G02 = AbstractC2049j.m4276G0(lowerCase2, "email", false);
                    if (!m4276G02) {
                        m4276G06 = AbstractC2049j.m4276G0(lowerCase2, "gmail", false);
                        break;
                    }
                    m4276G03 = AbstractC2049j.m4276G0(lowerCase2, "send", false);
                    if (!m4276G03) {
                        m4276G04 = AbstractC2049j.m4276G0(lowerCase2, "email this", false);
                        if (!m4276G04) {
                            m4276G05 = AbstractC2049j.m4276G0(lowerCase2, "mail this", false);
                            break;
                        }
                    }
                    c0752e = c0848a2.f2735a;
                    List m1628B3 = c0752e.m1628B(m3034D3);
                    if (!m1628B3.isEmpty()) {
                        Iterator it6 = m1628B3.iterator();
                        while (it6.hasNext()) {
                            Iterator it7 = it6;
                            if (AbstractC2049j.m4276G0(((C0854f) it6.next()).m1775f(), "add at least one recipient", true)) {
                                c0752e2 = c0848a2.f2735a;
                                c0752e2.getClass();
                                return new C0853e(false, "Blocked Gmail Send because Gmail says no recipient is present. Add and verify the intended recipient first.", C0752e.m1620o(m3034D3, m1628B3), false, AbstractC1382f.m3301a(false), 8);
                            }
                            it6 = it7;
                        }
                    }
                }
                currentTimeMillis = System.currentTimeMillis();
                str7 = str40;
                long j6 = currentTimeMillis - c0848a2.f2740f;
                if (j6 < 280) {
                    c0861m2.f2817k = interfaceC2164t;
                    c0861m2.f2808b = m1621r;
                    c0861m2.f2812f = currentTimeMillis;
                    c0861m2.f2816j = 1;
                    if (AbstractC2168v.m4504g(280 - j6, c0861m2) == enumC1187a3) {
                        return enumC1187a3;
                    }
                    jarvisAccessibilityService2 = m1621r;
                    j = currentTimeMillis;
                    jarvisAccessibilityService = jarvisAccessibilityService2;
                    currentTimeMillis = j;
                    num = c0861m2.f2822p;
                    String str44 = ")";
                    str8 = str7;
                    if (num != null || (num2 = c0861m2.f2823q) == null) {
                        enumC1187a = enumC1187a3;
                        str9 = ")";
                        str10 = str;
                        str11 = str2;
                        charSequence = "chrome";
                        jarvisAccessibilityService3 = jarvisAccessibilityService;
                        str12 = str43;
                    } else {
                        EnumC1187a enumC1187a4 = enumC1187a3;
                        if (new C1951c().m4195f(num.intValue()) && new C1951c().m4195f(num2.intValue())) {
                            c0852d = c0848a2.f2736b;
                            if (((Boolean) c0852d.m1763c().m3648q()).booleanValue()) {
                                DisplayMetrics displayMetrics2 = new DisplayMetrics();
                                long j7 = currentTimeMillis;
                                Object systemService = jarvisAccessibilityService.getSystemService("window");
                                WindowManager windowManager2 = systemService instanceof WindowManager ? (WindowManager) systemService : null;
                                if (windowManager2 != null && (defaultDisplay2 = windowManager2.getDefaultDisplay()) != null) {
                                    defaultDisplay2.getRealMetrics(displayMetrics2);
                                }
                                if (displayMetrics2.widthPixels <= 0 || displayMetrics2.heightPixels <= 0) {
                                    displayMetrics2.setTo(jarvisAccessibilityService.getResources().getDisplayMetrics());
                                }
                                C1556r c1556r5 = new C1556r();
                                String str45 = "window";
                                c1556r5.f5534b = (num.intValue() / 1000.0f) * displayMetrics2.widthPixels;
                                C1556r c1556r6 = new C1556r();
                                CharSequence charSequence10 = "send";
                                c1556r6.f5534b = (num2.intValue() / 1000.0f) * displayMetrics2.heightPixels;
                                AccessibilityNodeInfo m3034D4 = jarvisAccessibilityService.m3034D();
                                c0752e11 = c0848a2.f2735a;
                                List m1628B4 = c0752e11.m1628B(m3034D4);
                                ArrayList arrayList2 = new ArrayList();
                                Iterator it8 = m1628B4.iterator();
                                while (it8.hasNext()) {
                                    DisplayMetrics displayMetrics3 = displayMetrics2;
                                    Object next2 = it8.next();
                                    C0854f c0854f6 = (C0854f) next2;
                                    if (c0854f6.m1778i()) {
                                        it2 = it8;
                                        str28 = str44;
                                        num7 = num2;
                                        if (c0854f6.m1770a().contains((int) c1556r5.f5534b, (int) c1556r6.f5534b)) {
                                            arrayList2.add(next2);
                                        }
                                    } else {
                                        num7 = num2;
                                        it2 = it8;
                                        str28 = str44;
                                    }
                                    it8 = it2;
                                    displayMetrics2 = displayMetrics3;
                                    str44 = str28;
                                    num2 = num7;
                                }
                                DisplayMetrics displayMetrics4 = displayMetrics2;
                                Integer num8 = num2;
                                String str46 = str44;
                                Iterator it9 = arrayList2.iterator();
                                if (it9.hasNext()) {
                                    next = it9.next();
                                    if (it9.hasNext()) {
                                        C0854f c0854f7 = (C0854f) next;
                                        charSequence8 = "chrome";
                                        num3 = num;
                                        long width = c0854f7.m1770a().width() * c0854f7.m1770a().height();
                                        while (true) {
                                            Object next3 = it9.next();
                                            C0854f c0854f8 = (C0854f) next3;
                                            Object obj10 = next;
                                            c1556r = c1556r5;
                                            c1556r2 = c1556r6;
                                            long width2 = c0854f8.m1770a().width() * c0854f8.m1770a().height();
                                            if (width > width2) {
                                                width = width2;
                                                next = next3;
                                            } else {
                                                next = obj10;
                                            }
                                            if (it9.hasNext()) {
                                                it9 = it9;
                                                width = width;
                                                next = next;
                                                str45 = str45;
                                                c1556r5 = c1556r;
                                                enumC1187a4 = enumC1187a4;
                                                charSequence8 = charSequence8;
                                                c1556r6 = c1556r2;
                                            }
                                        }
                                    } else {
                                        charSequence8 = "chrome";
                                        num3 = num;
                                        c1556r = c1556r5;
                                        c1556r2 = c1556r6;
                                    }
                                } else {
                                    charSequence8 = "chrome";
                                    num3 = num;
                                    c1556r = c1556r5;
                                    c1556r2 = c1556r6;
                                    next = null;
                                }
                                C0854f c0854f9 = (C0854f) next;
                                if (c0854f9 == null || !c0854f9.m1773d()) {
                                    c1556r3 = c1556r;
                                    c1556r4 = c1556r2;
                                } else {
                                    Locale locale2 = Locale.ROOT;
                                    String str47 = str2;
                                    String m242o = AbstractC0087a.m242o("\\b(icon|button|item|the|on|screen)\\b", str47, AbstractC0087a.m244q(locale2, "ROOT", str42, locale2, "toLowerCase(...)"), " ", "replaceAll(...)");
                                    Pattern compile2 = Pattern.compile("[^a-z0-9]+");
                                    AbstractC1547i.m3504d(str47, compile2);
                                    AbstractC2049j.m4294Y0(0);
                                    Matcher matcher2 = compile2.matcher(m242o);
                                    if (matcher2.find()) {
                                        ArrayList arrayList3 = new ArrayList(10);
                                        int i8 = 0;
                                        do {
                                            i8 = AbstractC0087a.m235h(matcher2, m242o, i8, arrayList3);
                                        } while (matcher2.find());
                                        AbstractC0087a.m223A(m242o, i8, arrayList3);
                                        list2 = arrayList3;
                                    } else {
                                        list2 = AbstractC0979a.m2020C(m242o.toString());
                                    }
                                    ArrayList arrayList4 = new ArrayList();
                                    for (Object obj11 : list2) {
                                        if (((String) obj11).length() >= 3) {
                                            arrayList4.add(obj11);
                                        }
                                    }
                                    String m1775f = c0854f9.m1775f();
                                    Locale locale3 = Locale.ROOT;
                                    String m244q3 = AbstractC0087a.m244q(locale3, "ROOT", m1775f, locale3, "toLowerCase(...)");
                                    if (!arrayList4.isEmpty()) {
                                        if (!arrayList4.isEmpty()) {
                                            Iterator it10 = arrayList4.iterator();
                                            while (it10.hasNext()) {
                                                m4276G030 = AbstractC2049j.m4276G0(m244q3, (String) it10.next(), false);
                                                if (m4276G030) {
                                                }
                                            }
                                        }
                                        Locale locale4 = Locale.ROOT;
                                        m4276G029 = AbstractC2049j.m4276G0(AbstractC0087a.m244q(locale4, "ROOT", str42, locale4, "toLowerCase(...)"), m244q3, false);
                                        if (!m4276G029) {
                                            return new C0853e(false, AbstractC0087a.m225C("The screen point lands on '", c0854f9.m1775f(), "', which does not match '", str42, "'. No tap was made."), C0848A.m1738a(c0848a2, jarvisAccessibilityService), false, null, 24);
                                        }
                                    }
                                    c1556r3 = c1556r;
                                    c1556r3.f5534b = c0854f9.m1770a().exactCenterX();
                                    c1556r4 = c1556r2;
                                    c1556r4.f5534b = c0854f9.m1770a().exactCenterY();
                                }
                                AccessibilityNodeInfo m3034D5 = jarvisAccessibilityService.m3034D();
                                if (m3034D5 == null || (packageName5 = m3034D5.getPackageName()) == null || (obj4 = packageName5.toString()) == null) {
                                    charSequence9 = charSequence8;
                                    str25 = str4;
                                } else {
                                    str25 = obj4;
                                    charSequence9 = charSequence8;
                                }
                                int i9 = (AbstractC2049j.m4276G0(str25, charSequence9, true) || AbstractC2049j.m4276G0(str25, "browser", true)) ? 1 : 0;
                                Locale locale5 = Locale.ROOT;
                                String m244q4 = AbstractC0087a.m244q(locale5, "ROOT", str42, locale5, "toLowerCase(...)");
                                if (i9 == 0) {
                                    i3 = i9;
                                    str26 = str;
                                    str27 = str46;
                                    num4 = num8;
                                    num5 = num3;
                                } else {
                                    if (num3.intValue() >= 850 && num8.intValue() <= 150) {
                                        Log.w(str, "Blocked accidental tap on Chrome 3-dots menu button at (" + num3 + ", " + num8 + str46);
                                        return new C0853e(false, "Refusing to click Chrome 3-dots browser menu. Stay on the web creation page.", null, false, null, 28);
                                    }
                                    i3 = i9;
                                    str26 = str;
                                    str27 = str46;
                                    num4 = num8;
                                    num5 = num3;
                                    m4276G016 = AbstractC2049j.m4276G0(m244q4, "generate", false);
                                    if (!m4276G016) {
                                        m4276G017 = AbstractC2049j.m4276G0(m244q4, "submit", false);
                                        if (!m4276G017) {
                                            m4276G018 = AbstractC2049j.m4276G0(m244q4, "arrow", false);
                                            if (!m4276G018) {
                                                m4276G019 = AbstractC2049j.m4276G0(m244q4, "create", false);
                                                if (!m4276G019) {
                                                    m4276G020 = AbstractC2049j.m4276G0(m244q4, "enter", false);
                                                    if (!m4276G020) {
                                                        jarvisAccessibilityService7 = jarvisAccessibilityService;
                                                        m4276G021 = AbstractC2049j.m4276G0(m244q4, charSequence10, false);
                                                        if (!m4276G021) {
                                                            charSequence10 = charSequence10;
                                                            m4276G022 = AbstractC2049j.m4276G0(m244q4, "video", false);
                                                            if (!m4276G022) {
                                                                m4276G023 = AbstractC2049j.m4276G0(m244q4, "720p", false);
                                                                if (!m4276G023) {
                                                                    m4276G024 = AbstractC2049j.m4276G0(m244q4, "8s", false);
                                                                    if (!m4276G024) {
                                                                        m4276G025 = AbstractC2049j.m4276G0(m244q4, "x1", false);
                                                                        if (!m4276G025) {
                                                                            m4276G026 = AbstractC2049j.m4276G0(m244q4, "frames", false);
                                                                            if (!m4276G026) {
                                                                                m4276G027 = AbstractC2049j.m4276G0(m244q4, "omni", false);
                                                                                if (!m4276G027) {
                                                                                    m4276G028 = AbstractC2049j.m4276G0(m244q4, "ingredients", false);
                                                                                    break;
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            Log.w(str26, "Blocked accidental tap on Google Flow settings chip: '" + str42 + "' at (" + num5 + ", " + num4 + str27);
                                                            return new C0853e(false, "Refusing to click video settings chip. The prompt is ready; click the Generate arrow [→] on the right to start.", null, false, null, 28);
                                                        }
                                                        charSequence10 = charSequence10;
                                                        f3 = c1556r3.f5534b;
                                                        f4 = c0848a2.f2741g;
                                                        if (Math.abs(f3 - f4) < 30.0f) {
                                                            float f6 = c1556r4.f5534b;
                                                            f5 = c0848a2.f2742h;
                                                            if (Math.abs(f6 - f5) < 30.0f) {
                                                                num6 = num5;
                                                                if (j7 - c0848a2.f2740f < 1800) {
                                                                    Log.w(str26, "Suppressed rapid duplicate click at (" + c1556r3.f5534b + ", " + c1556r4.f5534b + str27);
                                                                    return new C0853e(true, "Already tapped at this location. Waiting for UI update.", null, false, null, 28);
                                                                }
                                                                m4276G010 = AbstractC2049j.m4276G0(m244q4, "generate", false);
                                                                if (!m4276G010) {
                                                                    m4276G011 = AbstractC2049j.m4276G0(m244q4, "submit", false);
                                                                    if (!m4276G011) {
                                                                        m4276G012 = AbstractC2049j.m4276G0(m244q4, "arrow", false);
                                                                        if (!m4276G012) {
                                                                            m4276G013 = AbstractC2049j.m4276G0(m244q4, "create", false);
                                                                            if (!m4276G013) {
                                                                                m4276G014 = AbstractC2049j.m4276G0(m244q4, "enter", false);
                                                                                if (!m4276G014) {
                                                                                    m4276G015 = AbstractC2049j.m4276G0(m244q4, charSequence10, false);
                                                                                    if (!m4276G015) {
                                                                                        if (num6.intValue() >= 800) {
                                                                                            break;
                                                                                        }
                                                                                        jarvisAccessibilityService8 = jarvisAccessibilityService7;
                                                                                        c0848a2.f2740f = System.currentTimeMillis();
                                                                                        c0848a2.f2741g = c1556r3.f5534b;
                                                                                        c0848a2.f2742h = c1556r4.f5534b;
                                                                                        Log.i(str26, "Direct visual tap at normalized (" + num6 + ", " + num4 + ") -> physical (" + c1556r3.f5534b + ", " + c1556r4.f5534b + str27);
                                                                                        m881m = AbstractC0407d.m881m(m3034D4);
                                                                                        C0057n.f227a.m192x(EnumC0050g.f189f);
                                                                                        String concat = "visual-click:".concat(str42);
                                                                                        C0857i c0857i = new C0857i(jarvisAccessibilityService8, c1556r3, c1556r4, 0);
                                                                                        c0861m = this;
                                                                                        c0861m.f2817k = jarvisAccessibilityService8;
                                                                                        c0861m.f2808b = m881m;
                                                                                        i4 = i3;
                                                                                        c0861m.f2813g = i4;
                                                                                        c0861m.f2816j = 2;
                                                                                        m1751n4 = C0848A.m1751n(c0848a2, concat, c0857i, c0861m);
                                                                                        enumC1187a2 = enumC1187a4;
                                                                                        if (m1751n4 == enumC1187a2) {
                                                                                            return enumC1187a2;
                                                                                        }
                                                                                        booleanValue = ((Boolean) m1751n4).booleanValue();
                                                                                        j3 = i4 != 0 ? 800L : 400L;
                                                                                        c0861m.f2817k = jarvisAccessibilityService8;
                                                                                        c0861m.f2808b = m881m;
                                                                                        c0861m.f2815i = booleanValue;
                                                                                        c0861m.f2816j = 3;
                                                                                        if (AbstractC2168v.m4504g(j3, c0861m) == enumC1187a2) {
                                                                                            return enumC1187a2;
                                                                                        }
                                                                                        c0861m.f2817k = jarvisAccessibilityService8;
                                                                                        c0861m.f2808b = m881m;
                                                                                        c0861m.f2815i = booleanValue;
                                                                                        c0861m.f2816j = 4;
                                                                                        if (C0848A.m1739b(c0848a2, c0861m) != enumC1187a2) {
                                                                                            return enumC1187a2;
                                                                                        }
                                                                                        z8 = booleanValue;
                                                                                        jarvisAccessibilityService9 = jarvisAccessibilityService8;
                                                                                        AccessibilityNodeInfo m3034D6 = jarvisAccessibilityService9.m3034D();
                                                                                        c0752e12 = c0848a2.f2735a;
                                                                                        List m1628B5 = c0752e12.m1628B(m3034D6);
                                                                                        String m241n = z8 ? AbstractC0087a.m241n("Tap could not be dispatched for '", str42, "'. No action was completed.") : !AbstractC0407d.m881m(m3034D6).m196c(m881m) ? AbstractC0087a.m241n(str6, str42, "' and observed a screen change, but the requested result is not semantically verified. Inspect the fresh screen before continuing.") : AbstractC0087a.m241n(str43, str42, "', but a screen change was not detected. Do not claim it succeeded; inspect the screen before deciding what to do next.");
                                                                                        c0752e13 = c0848a2.f2735a;
                                                                                        c0752e13.getClass();
                                                                                        return new C0853e(z8, m241n, C0752e.m1620o(m3034D6, m1628B5), false, AbstractC1382f.m3301a(false), 8);
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                if (!jarvisAccessibilityService7.m3036G() && i3 != 0) {
                                                                    jarvisAccessibilityService8 = jarvisAccessibilityService7;
                                                                    Object systemService2 = jarvisAccessibilityService8.getSystemService(str45);
                                                                    windowManager = !(systemService2 instanceof WindowManager) ? (WindowManager) systemService2 : null;
                                                                    displayMetrics = new DisplayMetrics();
                                                                    if (windowManager != null || (defaultDisplay = windowManager.getDefaultDisplay()) == null) {
                                                                        displayMetrics.widthPixels = displayMetrics4.widthPixels;
                                                                        displayMetrics.heightPixels = 2408;
                                                                    } else {
                                                                        defaultDisplay.getRealMetrics(displayMetrics);
                                                                    }
                                                                    float f7 = displayMetrics.widthPixels * 0.9333f;
                                                                    float f8 = displayMetrics.heightPixels * 0.944f;
                                                                    Log.i(str26, "Snapping Generate/Submit arrow click from (" + c1556r3.f5534b + ", " + c1556r4.f5534b + ") -> exact button center (" + f7 + ", " + f8 + str27);
                                                                    c1556r3.f5534b = f7;
                                                                    c1556r4.f5534b = f8;
                                                                    c0848a2.f2740f = System.currentTimeMillis();
                                                                    c0848a2.f2741g = c1556r3.f5534b;
                                                                    c0848a2.f2742h = c1556r4.f5534b;
                                                                    Log.i(str26, "Direct visual tap at normalized (" + num6 + ", " + num4 + ") -> physical (" + c1556r3.f5534b + ", " + c1556r4.f5534b + str27);
                                                                    m881m = AbstractC0407d.m881m(m3034D4);
                                                                    C0057n.f227a.m192x(EnumC0050g.f189f);
                                                                    String concat2 = "visual-click:".concat(str42);
                                                                    C0857i c0857i2 = new C0857i(jarvisAccessibilityService8, c1556r3, c1556r4, 0);
                                                                    c0861m = this;
                                                                    c0861m.f2817k = jarvisAccessibilityService8;
                                                                    c0861m.f2808b = m881m;
                                                                    i4 = i3;
                                                                    c0861m.f2813g = i4;
                                                                    c0861m.f2816j = 2;
                                                                    m1751n4 = C0848A.m1751n(c0848a2, concat2, c0857i2, c0861m);
                                                                    enumC1187a2 = enumC1187a4;
                                                                    if (m1751n4 == enumC1187a2) {
                                                                    }
                                                                    booleanValue = ((Boolean) m1751n4).booleanValue();
                                                                    if (i4 != 0) {
                                                                    }
                                                                    c0861m.f2817k = jarvisAccessibilityService8;
                                                                    c0861m.f2808b = m881m;
                                                                    c0861m.f2815i = booleanValue;
                                                                    c0861m.f2816j = 3;
                                                                    if (AbstractC2168v.m4504g(j3, c0861m) == enumC1187a2) {
                                                                    }
                                                                    c0861m.f2817k = jarvisAccessibilityService8;
                                                                    c0861m.f2808b = m881m;
                                                                    c0861m.f2815i = booleanValue;
                                                                    c0861m.f2816j = 4;
                                                                    if (C0848A.m1739b(c0848a2, c0861m) != enumC1187a2) {
                                                                    }
                                                                }
                                                                jarvisAccessibilityService8 = jarvisAccessibilityService7;
                                                                c0848a2.f2740f = System.currentTimeMillis();
                                                                c0848a2.f2741g = c1556r3.f5534b;
                                                                c0848a2.f2742h = c1556r4.f5534b;
                                                                Log.i(str26, "Direct visual tap at normalized (" + num6 + ", " + num4 + ") -> physical (" + c1556r3.f5534b + ", " + c1556r4.f5534b + str27);
                                                                m881m = AbstractC0407d.m881m(m3034D4);
                                                                C0057n.f227a.m192x(EnumC0050g.f189f);
                                                                String concat22 = "visual-click:".concat(str42);
                                                                C0857i c0857i22 = new C0857i(jarvisAccessibilityService8, c1556r3, c1556r4, 0);
                                                                c0861m = this;
                                                                c0861m.f2817k = jarvisAccessibilityService8;
                                                                c0861m.f2808b = m881m;
                                                                i4 = i3;
                                                                c0861m.f2813g = i4;
                                                                c0861m.f2816j = 2;
                                                                m1751n4 = C0848A.m1751n(c0848a2, concat22, c0857i22, c0861m);
                                                                enumC1187a2 = enumC1187a4;
                                                                if (m1751n4 == enumC1187a2) {
                                                                }
                                                                booleanValue = ((Boolean) m1751n4).booleanValue();
                                                                if (i4 != 0) {
                                                                }
                                                                c0861m.f2817k = jarvisAccessibilityService8;
                                                                c0861m.f2808b = m881m;
                                                                c0861m.f2815i = booleanValue;
                                                                c0861m.f2816j = 3;
                                                                if (AbstractC2168v.m4504g(j3, c0861m) == enumC1187a2) {
                                                                }
                                                                c0861m.f2817k = jarvisAccessibilityService8;
                                                                c0861m.f2808b = m881m;
                                                                c0861m.f2815i = booleanValue;
                                                                c0861m.f2816j = 4;
                                                                if (C0848A.m1739b(c0848a2, c0861m) != enumC1187a2) {
                                                                }
                                                            }
                                                        }
                                                        num6 = num5;
                                                        m4276G010 = AbstractC2049j.m4276G0(m244q4, "generate", false);
                                                        if (!m4276G010) {
                                                        }
                                                        if (!jarvisAccessibilityService7.m3036G()) {
                                                            jarvisAccessibilityService8 = jarvisAccessibilityService7;
                                                            Object systemService22 = jarvisAccessibilityService8.getSystemService(str45);
                                                            if (!(systemService22 instanceof WindowManager)) {
                                                            }
                                                            displayMetrics = new DisplayMetrics();
                                                            if (windowManager != null) {
                                                            }
                                                            displayMetrics.widthPixels = displayMetrics4.widthPixels;
                                                            displayMetrics.heightPixels = 2408;
                                                            float f72 = displayMetrics.widthPixels * 0.9333f;
                                                            float f82 = displayMetrics.heightPixels * 0.944f;
                                                            Log.i(str26, "Snapping Generate/Submit arrow click from (" + c1556r3.f5534b + ", " + c1556r4.f5534b + ") -> exact button center (" + f72 + ", " + f82 + str27);
                                                            c1556r3.f5534b = f72;
                                                            c1556r4.f5534b = f82;
                                                            c0848a2.f2740f = System.currentTimeMillis();
                                                            c0848a2.f2741g = c1556r3.f5534b;
                                                            c0848a2.f2742h = c1556r4.f5534b;
                                                            Log.i(str26, "Direct visual tap at normalized (" + num6 + ", " + num4 + ") -> physical (" + c1556r3.f5534b + ", " + c1556r4.f5534b + str27);
                                                            m881m = AbstractC0407d.m881m(m3034D4);
                                                            C0057n.f227a.m192x(EnumC0050g.f189f);
                                                            String concat222 = "visual-click:".concat(str42);
                                                            C0857i c0857i222 = new C0857i(jarvisAccessibilityService8, c1556r3, c1556r4, 0);
                                                            c0861m = this;
                                                            c0861m.f2817k = jarvisAccessibilityService8;
                                                            c0861m.f2808b = m881m;
                                                            i4 = i3;
                                                            c0861m.f2813g = i4;
                                                            c0861m.f2816j = 2;
                                                            m1751n4 = C0848A.m1751n(c0848a2, concat222, c0857i222, c0861m);
                                                            enumC1187a2 = enumC1187a4;
                                                            if (m1751n4 == enumC1187a2) {
                                                            }
                                                            booleanValue = ((Boolean) m1751n4).booleanValue();
                                                            if (i4 != 0) {
                                                            }
                                                            c0861m.f2817k = jarvisAccessibilityService8;
                                                            c0861m.f2808b = m881m;
                                                            c0861m.f2815i = booleanValue;
                                                            c0861m.f2816j = 3;
                                                            if (AbstractC2168v.m4504g(j3, c0861m) == enumC1187a2) {
                                                            }
                                                            c0861m.f2817k = jarvisAccessibilityService8;
                                                            c0861m.f2808b = m881m;
                                                            c0861m.f2815i = booleanValue;
                                                            c0861m.f2816j = 4;
                                                            if (C0848A.m1739b(c0848a2, c0861m) != enumC1187a2) {
                                                            }
                                                        }
                                                        jarvisAccessibilityService8 = jarvisAccessibilityService7;
                                                        c0848a2.f2740f = System.currentTimeMillis();
                                                        c0848a2.f2741g = c1556r3.f5534b;
                                                        c0848a2.f2742h = c1556r4.f5534b;
                                                        Log.i(str26, "Direct visual tap at normalized (" + num6 + ", " + num4 + ") -> physical (" + c1556r3.f5534b + ", " + c1556r4.f5534b + str27);
                                                        m881m = AbstractC0407d.m881m(m3034D4);
                                                        C0057n.f227a.m192x(EnumC0050g.f189f);
                                                        String concat2222 = "visual-click:".concat(str42);
                                                        C0857i c0857i2222 = new C0857i(jarvisAccessibilityService8, c1556r3, c1556r4, 0);
                                                        c0861m = this;
                                                        c0861m.f2817k = jarvisAccessibilityService8;
                                                        c0861m.f2808b = m881m;
                                                        i4 = i3;
                                                        c0861m.f2813g = i4;
                                                        c0861m.f2816j = 2;
                                                        m1751n4 = C0848A.m1751n(c0848a2, concat2222, c0857i2222, c0861m);
                                                        enumC1187a2 = enumC1187a4;
                                                        if (m1751n4 == enumC1187a2) {
                                                        }
                                                        booleanValue = ((Boolean) m1751n4).booleanValue();
                                                        if (i4 != 0) {
                                                        }
                                                        c0861m.f2817k = jarvisAccessibilityService8;
                                                        c0861m.f2808b = m881m;
                                                        c0861m.f2815i = booleanValue;
                                                        c0861m.f2816j = 3;
                                                        if (AbstractC2168v.m4504g(j3, c0861m) == enumC1187a2) {
                                                        }
                                                        c0861m.f2817k = jarvisAccessibilityService8;
                                                        c0861m.f2808b = m881m;
                                                        c0861m.f2815i = booleanValue;
                                                        c0861m.f2816j = 4;
                                                        if (C0848A.m1739b(c0848a2, c0861m) != enumC1187a2) {
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                jarvisAccessibilityService7 = jarvisAccessibilityService;
                                f3 = c1556r3.f5534b;
                                f4 = c0848a2.f2741g;
                                if (Math.abs(f3 - f4) < 30.0f) {
                                }
                                num6 = num5;
                                m4276G010 = AbstractC2049j.m4276G0(m244q4, "generate", false);
                                if (!m4276G010) {
                                }
                                if (!jarvisAccessibilityService7.m3036G()) {
                                }
                                jarvisAccessibilityService8 = jarvisAccessibilityService7;
                                c0848a2.f2740f = System.currentTimeMillis();
                                c0848a2.f2741g = c1556r3.f5534b;
                                c0848a2.f2742h = c1556r4.f5534b;
                                Log.i(str26, "Direct visual tap at normalized (" + num6 + ", " + num4 + ") -> physical (" + c1556r3.f5534b + ", " + c1556r4.f5534b + str27);
                                m881m = AbstractC0407d.m881m(m3034D4);
                                C0057n.f227a.m192x(EnumC0050g.f189f);
                                String concat22222 = "visual-click:".concat(str42);
                                C0857i c0857i22222 = new C0857i(jarvisAccessibilityService8, c1556r3, c1556r4, 0);
                                c0861m = this;
                                c0861m.f2817k = jarvisAccessibilityService8;
                                c0861m.f2808b = m881m;
                                i4 = i3;
                                c0861m.f2813g = i4;
                                c0861m.f2816j = 2;
                                m1751n4 = C0848A.m1751n(c0848a2, concat22222, c0857i22222, c0861m);
                                enumC1187a2 = enumC1187a4;
                                if (m1751n4 == enumC1187a2) {
                                }
                                booleanValue = ((Boolean) m1751n4).booleanValue();
                                if (i4 != 0) {
                                }
                                c0861m.f2817k = jarvisAccessibilityService8;
                                c0861m.f2808b = m881m;
                                c0861m.f2815i = booleanValue;
                                c0861m.f2816j = 3;
                                if (AbstractC2168v.m4504g(j3, c0861m) == enumC1187a2) {
                                }
                                c0861m.f2817k = jarvisAccessibilityService8;
                                c0861m.f2808b = m881m;
                                c0861m.f2815i = booleanValue;
                                c0861m.f2816j = 4;
                                if (C0848A.m1739b(c0848a2, c0861m) != enumC1187a2) {
                                }
                            }
                        }
                        c0861m2 = this;
                        charSequence = "chrome";
                        str9 = ")";
                        str12 = str43;
                        str10 = str;
                        str11 = str2;
                        enumC1187a = enumC1187a4;
                        jarvisAccessibilityService3 = jarvisAccessibilityService;
                    }
                    str13 = str5;
                    if (C0848A.m1748k(c0848a2, str42, str13)) {
                        return new C0853e(false, AbstractC0087a.m241n("Refusing to click '", str42, "'. Do not clear or erase the search input! Instead, click a matching result/folder from the list below, or submit."), C0848A.m1738a(c0848a2, jarvisAccessibilityService3), false, null, 24);
                    }
                    Set m1908d0 = AbstractC0928h.m1908d0(new String[]{"16:9", "9:16", "360p", "480p", "720p", "1080p", "4s", "6s", "8s", "10s", "12s", "15s", "x1", "x2", "x3", "x4", "x5", "frames", "ingredients", "omni 1.1 flash", "omni", "veo 2"});
                    str43 = str12;
                    String lowerCase3 = AbstractC2049j.m4303h1(str42).toString().toLowerCase(Locale.ROOT);
                    AbstractC1547i.m3504d("toLowerCase(...)", lowerCase3);
                    if (m1908d0.contains(lowerCase3) || AbstractC0087a.m224B("\\d+[sp]|x\\d+|\\d+[sS]ec?", str11, lowerCase3)) {
                        return new C0853e(false, AbstractC0087a.m241n("BLOCKED: '", str42, "' is a Google Flow video settings control (quality/duration/multiplier). Do NOT click these. The ONLY thing you should do is: call type_text(text='<your prompt>', target_input_name='What do you want to create') to type the video description into the prompt box. THEN call inspect_screen() to find the arrow/generate button ID and click it."), C0848A.m1738a(c0848a2, jarvisAccessibilityService3), false, null, 24);
                    }
                    if (C0848A.m1747j(c0848a2, jarvisAccessibilityService3)) {
                        str15 = "search";
                        if (AbstractC2057r.m4316z0(str42, str15) || AbstractC2049j.m4276G0(str42, "search bar", true)) {
                            charSequence6 = "url_bar";
                        } else {
                            charSequence6 = "url_bar";
                            if (!AbstractC2049j.m4276G0(str42, charSequence6, true)) {
                                str14 = str9;
                                charSequence2 = charSequence6;
                            }
                        }
                        AccessibilityNodeInfo m3034D7 = jarvisAccessibilityService3.m3034D();
                        charSequence3 = charSequence;
                        c0752e10 = c0848a2.f2735a;
                        List m1628B6 = c0752e10.m1628B(m3034D7);
                        ArrayList arrayList5 = new ArrayList();
                        Iterator it11 = m1628B6.iterator();
                        while (it11.hasNext()) {
                            String str48 = str9;
                            Object next4 = it11.next();
                            C0854f c0854f10 = (C0854f) next4;
                            if (!c0854f10.m1778i() || c0854f10.m1779j()) {
                                charSequence7 = charSequence6;
                                it = it11;
                            } else {
                                it = it11;
                                charSequence7 = charSequence6;
                                if (c0854f10.m1770a().top > 250 && !AbstractC2049j.m4286Q0(c0854f10.m1776g())) {
                                    arrayList5.add(next4);
                                }
                            }
                            it11 = it;
                            charSequence6 = charSequence7;
                            str9 = str48;
                        }
                        str14 = str9;
                        charSequence2 = charSequence6;
                        if (!arrayList5.isEmpty()) {
                            c0854f2 = (C0854f) AbstractC0929i.m1918p0(arrayList5);
                            Log.i(str10, "Re-routing search bar click on search results page to top result link: '" + c0854f2.m1775f() + "'");
                            C0858j c0858j = new C0858j(jarvisAccessibilityService3, c0854f2, 0);
                            c0861m2.f2817k = jarvisAccessibilityService3;
                            c0861m2.f2808b = c0854f2;
                            c0861m2.f2816j = 5;
                            m1751n3 = C0848A.m1751n(c0848a2, "click-search-result", c0858j, c0861m2);
                            if (m1751n3 == enumC1187a) {
                                return enumC1187a;
                            }
                            boolean booleanValue2 = ((Boolean) m1751n3).booleanValue();
                            c0861m2.f2817k = jarvisAccessibilityService3;
                            c0861m2.f2808b = c0854f2;
                            c0861m2.f2815i = booleanValue2;
                            c0861m2.f2816j = 6;
                            if (AbstractC2168v.m4504g(700L, c0861m2) != enumC1187a) {
                                return enumC1187a;
                            }
                            jarvisAccessibilityService10 = jarvisAccessibilityService3;
                            c0854f3 = c0854f2;
                            z9 = booleanValue2;
                            c0861m2.f2817k = jarvisAccessibilityService10;
                            c0861m2.f2808b = c0854f3;
                            c0861m2.f2815i = z9;
                            c0861m2.f2816j = 7;
                            if (C0848A.m1739b(c0848a2, c0861m2) == enumC1187a) {
                                return enumC1187a;
                            }
                            boolean z17 = z9;
                            AccessibilityNodeInfo m3034D8 = jarvisAccessibilityService10.m3034D();
                            c0752e14 = c0848a2.f2735a;
                            List m1628B7 = c0752e14.m1628B(m3034D8);
                            String m241n2 = AbstractC0087a.m241n("Navigating to website: automatically clicked search result link '", c0854f3.m1775f(), "'. Wait for page to load and locate generation prompt input.");
                            c0752e15 = c0848a2.f2735a;
                            c0752e15.getClass();
                            return new C0853e(z17, m241n2, C0752e.m1620o(m3034D8, m1628B7), false, null, 24);
                        }
                        m3034D = jarvisAccessibilityService3.m3034D();
                        c0752e3 = c0848a2.f2735a;
                        m1628B = c0752e3.m1628B(m3034D);
                        C0059p m881m2 = AbstractC0407d.m881m(m3034D);
                        Locale locale6 = Locale.ROOT;
                        AbstractC1547i.m3504d("ROOT", locale6);
                        String lowerCase4 = str42.toLowerCase(locale6);
                        AbstractC1547i.m3504d("toLowerCase(...)", lowerCase4);
                        obj2 = AbstractC2049j.m4303h1(lowerCase4).toString();
                        EnumC1187a enumC1187a5 = enumC1187a;
                        if (!AbstractC2049j.m4286Q0(obj2)) {
                            str24 = c0848a2.f2743i;
                            if (AbstractC1547i.m3501a(obj2, str24) && c0059p != null && c0059p.m196c(m881m2)) {
                                String m241n3 = AbstractC0087a.m241n("Refusing to repeat '", str42, "': the previous tap did not change this screen. No second tap was made; inspect the current screen or choose a different target.");
                                c0752e9 = c0848a2.f2735a;
                                c0752e9.getClass();
                                return new C0853e(false, m241n3, C0752e.m1620o(m3034D, m1628B), false, AbstractC1382f.m3301a(false), 8);
                            }
                        }
                        if (m3034D != null || (packageName4 = m3034D.getPackageName()) == null || (obj3 = packageName4.toString()) == null) {
                            str16 = obj2;
                        } else {
                            str16 = obj2;
                            if (AbstractC2049j.m4276G0(obj3, "instagram", true)) {
                                z2 = true;
                                EnumC2048i[] enumC2048iArr = EnumC2048i.f6873b;
                                compile = Pattern.compile("\\blike\\b", 66);
                                AbstractC1547i.m3504d(str11, compile);
                                String str49 = str10;
                                str17 = str42 + " " + (str13 == null ? str4 : str13);
                                AbstractC1547i.m3505e("input", str17);
                                if (compile.matcher(str17).find()) {
                                    if (!AbstractC2049j.m4276G0(str42 + " " + (str13 == null ? str4 : str13), "unlike", true)) {
                                        z3 = true;
                                        if (!c0861m2.f2824r && z2 && z3) {
                                            c0752e8 = c0848a2.f2735a;
                                            c0752e8.getClass();
                                            return new C0853e(false, "Blocked a Like action during an Instagram bulk unlike task. Use the Likes screen's Select mode and its Unlike action; do not open a Reel or add likes.", C0752e.m1620o(m3034D, m1628B), false, AbstractC1382f.m3301a(false), 8);
                                        }
                                        c0752e4 = c0848a2.f2735a;
                                        c0752e4.getClass();
                                        boolean m1626x = C0752e.m1626x(m1628B);
                                        c0752e5 = c0848a2.f2735a;
                                        if (!c0861m2.f2825s && !C0848A.m1750m(c0848a2, str42)) {
                                            if (!C0848A.m1750m(c0848a2, str13 != null ? str4 : str13)) {
                                                z4 = false;
                                                Integer num9 = c0861m2.f2826t;
                                                c0752e5.getClass();
                                                C0854f m1618m2 = C0752e.m1618m(m1628B, str42, z4, num9);
                                                if (C0848A.m1747j(c0848a2, jarvisAccessibilityService3)) {
                                                    if (m1618m2 != null) {
                                                        z7 = true;
                                                        break;
                                                    } else {
                                                        z7 = true;
                                                    }
                                                    if (m1618m2 != null) {
                                                        String m1777h = m1618m2.m1777h();
                                                        if (m1777h != null) {
                                                            break;
                                                        }
                                                    }
                                                    if (m1618m2 != null) {
                                                        String m1777h2 = m1618m2.m1777h();
                                                        if (m1777h2 != null) {
                                                            break;
                                                        }
                                                    }
                                                }
                                                str18 = str15;
                                                str19 = str11;
                                                C0854f c0854f11 = m1618m2;
                                                str20 = str49;
                                                c0854f = c0854f11;
                                                if (m3034D != null || (packageName3 = m3034D.getPackageName()) == null || (r10 = packageName3.toString()) == null) {
                                                    charSequence4 = charSequence3;
                                                    String str50 = str4;
                                                } else {
                                                    charSequence4 = charSequence3;
                                                }
                                                boolean m4276G040 = AbstractC2049j.m4276G0(str50, charSequence4, true);
                                                if ((c0854f != null || C0848A.m1746i(c0848a2, c0854f)) && m4276G040) {
                                                    charSequence5 = "settings";
                                                    if (AbstractC2049j.m4276G0(str42, charSequence5, true)) {
                                                        c0752e6 = c0848a2.f2735a;
                                                        C0854f m1619n2 = C0752e.m1619n(c0752e6, m1628B, "More options");
                                                        if (m1619n2 == null) {
                                                            c0752e7 = c0848a2.f2735a;
                                                            m1619n2 = C0752e.m1619n(c0752e7, m1628B, "Customize and control Chrome");
                                                        }
                                                        if (m1619n2 != null) {
                                                            C0858j c0858j2 = new C0858j(jarvisAccessibilityService3, m1619n2, 1);
                                                            c0861m2.f2817k = jarvisAccessibilityService3;
                                                            c0861m2.f2808b = m3034D;
                                                            c0861m2.f2809c = m1628B;
                                                            c0861m2.f2816j = 8;
                                                            m1751n = C0848A.m1751n(c0848a2, "open-chrome-menu", c0858j2, c0861m2);
                                                            enumC1187a3 = enumC1187a5;
                                                            if (m1751n == enumC1187a3) {
                                                                return enumC1187a3;
                                                            }
                                                            accessibilityNodeInfo = m3034D;
                                                            jarvisAccessibilityService4 = jarvisAccessibilityService3;
                                                            if (!((Boolean) m1751n).booleanValue()) {
                                                                c0861m2.f2817k = jarvisAccessibilityService4;
                                                                c0861m2.f2808b = null;
                                                                c0861m2.f2809c = null;
                                                                c0861m2.f2816j = 9;
                                                                if (AbstractC2168v.m4504g(350L, c0861m2) == enumC1187a3) {
                                                                    return enumC1187a3;
                                                                }
                                                                AccessibilityNodeInfo m3034D9 = jarvisAccessibilityService4.m3034D();
                                                                c0752e17 = c0848a2.f2735a;
                                                                List m1628B8 = c0752e17.m1628B(m3034D9);
                                                                c0752e18 = c0848a2.f2735a;
                                                                m1619n = C0752e.m1619n(c0752e18, m1628B8, "Settings");
                                                                if (m1619n != null) {
                                                                    c0752e19 = c0848a2.f2735a;
                                                                    c0752e19.getClass();
                                                                    return new C0853e(false, "Opened Chrome's menu, but its Settings item is not visible. Inspect the fresh screen before continuing.", C0752e.m1620o(m3034D9, m1628B8), false, AbstractC1382f.m3301a(false), 8);
                                                                }
                                                                C0059p m881m3 = AbstractC0407d.m881m(m3034D9);
                                                                C0858j c0858j3 = new C0858j(jarvisAccessibilityService4, m1619n, 2);
                                                                c0861m2.f2817k = jarvisAccessibilityService4;
                                                                c0861m2.f2808b = m3034D9;
                                                                c0861m2.f2809c = m1628B8;
                                                                c0861m2.f2810d = m881m3;
                                                                c0861m2.f2816j = 10;
                                                                m1751n5 = C0848A.m1751n(c0848a2, "open-chrome-settings", c0858j3, c0861m2);
                                                                if (m1751n5 == enumC1187a3) {
                                                                    return enumC1187a3;
                                                                }
                                                                jarvisAccessibilityService11 = jarvisAccessibilityService4;
                                                                c0059p2 = m881m3;
                                                                accessibilityNodeInfo3 = m3034D9;
                                                                list3 = m1628B8;
                                                                if (((Boolean) m1751n5).booleanValue()) {
                                                                    c0752e20 = c0848a2.f2735a;
                                                                    c0752e20.getClass();
                                                                    return new C0853e(false, "Could not tap Chrome Settings.", C0752e.m1620o(accessibilityNodeInfo3, list3), false, AbstractC1382f.m3301a(false), 8);
                                                                }
                                                                c0861m2.f2817k = jarvisAccessibilityService11;
                                                                c0861m2.f2808b = c0059p2;
                                                                c0861m2.f2809c = null;
                                                                c0861m2.f2810d = null;
                                                                c0861m2.f2816j = 11;
                                                                if (AbstractC2168v.m4504g(700L, c0861m2) == enumC1187a3) {
                                                                    return enumC1187a3;
                                                                }
                                                                m3034D2 = jarvisAccessibilityService11.m3034D();
                                                                c0752e21 = c0848a2.f2735a;
                                                                m1628B2 = c0752e21.m1628B(m3034D2);
                                                                C0059p m881m4 = AbstractC0407d.m881m(m3034D2);
                                                                if (m3034D2 != null && (packageName6 = m3034D2.getPackageName()) != null && (obj5 = packageName6.toString()) != null && AbstractC2049j.m4276G0(obj5, charSequence4, true) && !m881m4.m196c(c0059p2) && !m1628B2.isEmpty()) {
                                                                    for (C0854f c0854f12 : m1628B2) {
                                                                        if (AbstractC2049j.m4276G0(c0854f12.m1775f(), charSequence5, true) || AbstractC2049j.m4276G0(c0854f12.m1777h(), charSequence5, true)) {
                                                                            z10 = true;
                                                                            String str51 = z10 ? "Chrome Settings opened and screen change verified." : "Tapped Chrome Settings, but could not verify the Settings screen. Inspect the current screen.";
                                                                            c0752e22 = c0848a2.f2735a;
                                                                            c0752e22.getClass();
                                                                            return new C0853e(z10, str51, C0752e.m1620o(m3034D2, m1628B2), false, AbstractC1382f.m3301a(z10), 8);
                                                                        }
                                                                    }
                                                                }
                                                                z10 = false;
                                                                String str512 = z10 ? "Chrome Settings opened and screen change verified." : "Tapped Chrome Settings, but could not verify the Settings screen. Inspect the current screen.";
                                                                c0752e22 = c0848a2.f2735a;
                                                                c0752e22.getClass();
                                                                return new C0853e(z10, str512, C0752e.m1620o(m3034D2, m1628B2), false, AbstractC1382f.m3301a(z10), 8);
                                                            }
                                                            m3034D = accessibilityNodeInfo;
                                                        }
                                                        c0752e16 = c0848a2.f2735a;
                                                        c0752e16.getClass();
                                                        return new C0853e(false, "Chrome's Settings menu button was not found; no tap was made.", C0752e.m1620o(m3034D, m1628B), false, AbstractC1382f.m3301a(false), 8);
                                                    }
                                                }
                                                enumC1187a3 = enumC1187a5;
                                                if (c0854f == null) {
                                                    if (m1626x) {
                                                        return new C0853e(false, AbstractC0087a.m241n("Could not find '", str42, "' as an actionable control on Google Flow. No tap or scroll was made; inspect the current screen and choose a visible Flow control."), C0848A.m1738a(c0848a2, jarvisAccessibilityService3), false, AbstractC1382f.m3301a(false), 8);
                                                    }
                                                    Log.d(str20, "Target '" + str42 + "' not visible on current screen. Running auto-scroll search...");
                                                    list = m1628B;
                                                    jarvisAccessibilityService6 = jarvisAccessibilityService3;
                                                    i = 1;
                                                    int i10 = 0;
                                                    c1558t = new C1558t();
                                                    accessibilityNodeInfo2 = m3034D;
                                                    C0059p c0059p5 = null;
                                                    if (i < 21) {
                                                        C0057n.f227a.m192x(EnumC0050g.f189f);
                                                        C0859k c0859k = new C0859k(jarvisAccessibilityService6, 0);
                                                        c0861m2.f2817k = jarvisAccessibilityService6;
                                                        c0861m2.f2808b = accessibilityNodeInfo2;
                                                        c0861m2.f2809c = list;
                                                        c0861m2.f2810d = c1558t;
                                                        c0861m2.f2811e = c0059p5;
                                                        c0861m2.f2813g = i10;
                                                        c0861m2.f2814h = i;
                                                        c0861m2.f2816j = 12;
                                                        obj6 = C0848A.m1751n(c0848a2, "auto-scroll-search:" + str42, c0859k, c0861m2);
                                                        if (obj6 == enumC1187a3) {
                                                            return enumC1187a3;
                                                        }
                                                        AccessibilityNodeInfo accessibilityNodeInfo7 = accessibilityNodeInfo2;
                                                        c0059p3 = c0059p5;
                                                        i5 = i10;
                                                        accessibilityNodeInfo4 = accessibilityNodeInfo7;
                                                        boolean booleanValue3 = ((Boolean) obj6).booleanValue();
                                                        C0057n c0057n = C0057n.f227a;
                                                        c0048e = C0057n.f228b;
                                                        if (c0048e != null) {
                                                            C0048e c0048e2 = C0057n.f228b;
                                                            c0048e.m167c((c0048e2 != null ? c0048e2.m166b() : 0) + 1);
                                                        }
                                                        if (!C0057n.m170i() && booleanValue3) {
                                                            c0861m2.f2817k = jarvisAccessibilityService6;
                                                            c0861m2.f2808b = accessibilityNodeInfo4;
                                                            c0861m2.f2809c = list;
                                                            c0861m2.f2810d = c1558t;
                                                            c0861m2.f2811e = c0059p3;
                                                            c0861m2.f2813g = i5;
                                                            c0861m2.f2814h = i;
                                                            c0861m2.f2816j = 13;
                                                            if (AbstractC2168v.m4504g(600L, c0861m2) == enumC1187a3) {
                                                                return enumC1187a3;
                                                            }
                                                            AccessibilityNodeInfo m3034D10 = jarvisAccessibilityService6.m3034D();
                                                            C0059p m881m5 = AbstractC0407d.m881m(m3034D10);
                                                            if (c0059p3 == null && m881m5.m196c(c0059p3)) {
                                                                i6 = i5 + 1;
                                                                if (i6 >= 3) {
                                                                    Log.i(str20, "Stopping target search after " + i6 + " consecutive unchanged screen signatures.");
                                                                }
                                                            } else {
                                                                i6 = 0;
                                                            }
                                                            c0752e24 = c0848a2.f2735a;
                                                            List m1628B9 = c0752e24.m1628B(m3034D10);
                                                            c0752e25 = c0848a2.f2735a;
                                                            boolean z18 = c0861m2.f2825s;
                                                            Integer num10 = c0861m2.f2826t;
                                                            c0752e25.getClass();
                                                            m1618m = C0752e.m1618m(m1628B9, str42, z18, num10);
                                                            if (m1618m != null) {
                                                                c1558t.f5536b = m1618m;
                                                                Log.i(str20, "Found target '" + str42 + "' after " + i + " scroll(s)!");
                                                            } else {
                                                                i++;
                                                                accessibilityNodeInfo2 = accessibilityNodeInfo4;
                                                                i10 = i6;
                                                                c0059p5 = m881m5;
                                                                if (i < 21) {
                                                                }
                                                            }
                                                        }
                                                        accessibilityNodeInfo2 = accessibilityNodeInfo4;
                                                    }
                                                    jarvisAccessibilityService12 = jarvisAccessibilityService6;
                                                    if (c1558t.f5536b != null) {
                                                        c0752e23 = c0848a2.f2735a;
                                                        c0752e23.getClass();
                                                        C0908d m1617l = C0752e.m1617l(accessibilityNodeInfo2, list);
                                                        String str52 = (String) m1617l.f3059b;
                                                        String str53 = (String) m1617l.m1860a();
                                                        StringBuilder sb = new StringBuilder("Could not find element '");
                                                        sb.append(str42);
                                                        sb.append("' on current screen ('");
                                                        sb.append(str53);
                                                        sb.append("' in ");
                                                        return new C0853e(false, AbstractC0087a.m243p(sb, str52, "). Check screen title or navigate to the correct section."), C0848A.m1738a(c0848a2, jarvisAccessibilityService12), false, null, 24);
                                                    }
                                                    C0057n.f227a.m192x(EnumC0050g.f189f);
                                                    C0860l c0860l = new C0860l(jarvisAccessibilityService12, c1558t, 0);
                                                    c0861m2.f2817k = jarvisAccessibilityService12;
                                                    c0861m2.f2808b = null;
                                                    c0861m2.f2809c = null;
                                                    c0861m2.f2810d = null;
                                                    c0861m2.f2811e = null;
                                                    c0861m2.f2816j = 14;
                                                    m1751n6 = C0848A.m1751n(c0848a2, "click-after-scroll:" + str42, c0860l, c0861m2);
                                                    if (m1751n6 == enumC1187a3) {
                                                        return enumC1187a3;
                                                    }
                                                    boolean booleanValue4 = ((Boolean) m1751n6).booleanValue();
                                                    c0861m2.f2817k = jarvisAccessibilityService12;
                                                    c0861m2.f2815i = booleanValue4;
                                                    c0861m2.f2816j = 15;
                                                    if (AbstractC2168v.m4504g(300L, c0861m2) != enumC1187a3) {
                                                        return enumC1187a3;
                                                    }
                                                    jarvisAccessibilityService13 = jarvisAccessibilityService12;
                                                    z11 = booleanValue4;
                                                    c0861m2.f2817k = jarvisAccessibilityService13;
                                                    c0861m2.f2815i = z11;
                                                    c0861m2.f2816j = 16;
                                                    if (C0848A.m1739b(c0848a2, c0861m2) == enumC1187a3) {
                                                        return enumC1187a3;
                                                    }
                                                    boolean z19 = z11;
                                                    return new C0853e(z19, z19 ? AbstractC0087a.m241n(str43, str42, "' after scrolling. Inspect the updated screen before claiming success or taking the next action.") : AbstractC0087a.m241n("Could not dispatch a tap for '", str42, "' after scrolling."), C0848A.m1738a(c0848a2, jarvisAccessibilityService13), false, AbstractC1382f.m3301a(false), 8);
                                                }
                                                if (m3034D == null || (packageName2 = m3034D.getPackageName()) == null || (str21 = packageName2.toString()) == null) {
                                                    str21 = str4;
                                                }
                                                boolean z20 = AbstractC2049j.m4276G0(str21, charSequence4, true) || AbstractC2049j.m4276G0(str21, "browser", true);
                                                Locale locale7 = Locale.ROOT;
                                                m4276G07 = AbstractC2049j.m4276G0(AbstractC0087a.m244q(locale7, "ROOT", str42, locale7, "toLowerCase(...)"), "menu", false);
                                                if (!m4276G07) {
                                                    String lowerCase5 = str42.toLowerCase(locale7);
                                                    AbstractC1547i.m3504d("toLowerCase(...)", lowerCase5);
                                                    m4276G08 = AbstractC2049j.m4276G0(lowerCase5, "more options", false);
                                                    if (!m4276G08) {
                                                        if (str13 == null) {
                                                            str13 = str4;
                                                        }
                                                        String lowerCase6 = str13.toLowerCase(locale7);
                                                        AbstractC1547i.m3504d("toLowerCase(...)", lowerCase6);
                                                        m4276G09 = AbstractC2049j.m4276G0(lowerCase6, "menu", false);
                                                        if (!m4276G09 && (!c0861m2.f2827u || !z20)) {
                                                            z5 = false;
                                                            if (!z20 && !z5 && C0848A.m1746i(c0848a2, c0854f)) {
                                                                Log.w(str20, "Blocked clicking browser overflow menu ('More options' / 3 dots). Target: ".concat(c0854f.m1775f()));
                                                                return new C0853e(false, "Refusing to click Chrome's browser menu ('More options' / three dots). Please interact directly with the website content, search results, or prompt input instead of the browser menu.", C0848A.m1738a(c0848a2, jarvisAccessibilityService3), false, null, 24);
                                                            }
                                                            z6 = c0854f.f2783i;
                                                            C0057n.f227a.m192x(EnumC0050g.f189f);
                                                            str22 = "click:";
                                                            String concat3 = str22.concat(c0854f.m1775f());
                                                            C0858j c0858j4 = new C0858j(jarvisAccessibilityService3, c0854f, 3);
                                                            c0861m2.f2817k = jarvisAccessibilityService3;
                                                            c0861m2.f2808b = m3034D;
                                                            str23 = str16;
                                                            c0861m2.f2809c = str23;
                                                            c0861m2.f2810d = c0854f;
                                                            c0861m2.f2811e = str21;
                                                            c0861m2.f2815i = z6;
                                                            c0861m2.f2816j = 17;
                                                            m1751n2 = C0848A.m1751n(c0848a2, concat3, c0858j4, c0861m2);
                                                            if (m1751n2 != enumC1187a3) {
                                                                return enumC1187a3;
                                                            }
                                                            jarvisAccessibilityService5 = jarvisAccessibilityService3;
                                                            if (((Boolean) m1751n2).booleanValue()) {
                                                                return new C0853e(false, AbstractC0087a.m241n("Failed to tap coordinates for '", c0854f.m1775f(), "'."), C0848A.m1738a(c0848a2, jarvisAccessibilityService5), false, null, 24);
                                                            }
                                                            str29 = "ROOT";
                                                            long j8 = (c0854f.m1778i() && (AbstractC2049j.m4276G0(c0854f.m1775f(), "http", true) || AbstractC2049j.m4276G0(c0854f.m1775f(), ".com", true) || AbstractC2049j.m4276G0(c0854f.m1775f(), "www.", true) || AbstractC2049j.m4276G0(c0854f.m1775f(), str18, true) || AbstractC2049j.m4276G0(c0854f.m1775f(), "flow", true))) ? 12000L : 8000L;
                                                            c0861m2.f2817k = jarvisAccessibilityService5;
                                                            c0861m2.f2808b = m3034D;
                                                            c0861m2.f2809c = str23;
                                                            c0861m2.f2810d = c0854f;
                                                            c0861m2.f2811e = str21;
                                                            c0861m2.f2815i = z6;
                                                            c0861m2.f2812f = j8;
                                                            c0861m2.f2816j = 18;
                                                            if (C0848A.m1739b(c0848a2, c0861m2) == enumC1187a3) {
                                                                return enumC1187a3;
                                                            }
                                                            j4 = j8;
                                                            c0854f4 = c0854f;
                                                            str30 = str21;
                                                            boolean z21 = z6;
                                                            C0059p m881m6 = AbstractC0407d.m881m(m3034D);
                                                            long currentTimeMillis2 = System.currentTimeMillis();
                                                            c0861m2.f2817k = jarvisAccessibilityService5;
                                                            c0861m2.f2808b = str23;
                                                            c0861m2.f2809c = c0854f4;
                                                            c0861m2.f2810d = str30;
                                                            c0861m2.f2811e = m881m6;
                                                            c0861m2.f2815i = z21;
                                                            c0861m2.f2812f = currentTimeMillis2;
                                                            c0861m2.f2816j = 19;
                                                            C0848A c0848a3 = c0861m2.f2819m;
                                                            str31 = str20;
                                                            String str54 = str30;
                                                            String str55 = str30;
                                                            str32 = str29;
                                                            c0848a = c0848a2;
                                                            str33 = str6;
                                                            long j9 = j4;
                                                            String str56 = str23;
                                                            m1760w = c0848a3.m1760w(m881m6, str54, j9, this);
                                                            if (m1760w != enumC1187a3) {
                                                                return enumC1187a3;
                                                            }
                                                            c0854f5 = c0854f4;
                                                            str34 = str56;
                                                            c0059p4 = m881m6;
                                                            z12 = z21;
                                                            j5 = currentTimeMillis2;
                                                            str35 = str55;
                                                            C0855g c0855g = (C0855g) m1760w;
                                                            accessibilityNodeInfo5 = c0855g.f2787b;
                                                            if (accessibilityNodeInfo5 == null) {
                                                                accessibilityNodeInfo5 = jarvisAccessibilityService5.m3034D();
                                                            }
                                                            list4 = c0855g.f2788c;
                                                            if (list4.isEmpty()) {
                                                                c0752e27 = c0848a.f2735a;
                                                                list4 = c0752e27.m1628B(accessibilityNodeInfo5);
                                                            }
                                                            m1783b = c0855g.m1783b();
                                                            if (m1783b == null) {
                                                                m1783b = AbstractC0407d.m881m(accessibilityNodeInfo5);
                                                            }
                                                            m196c = m1783b.m196c(c0059p4);
                                                            String str57 = str35;
                                                            long currentTimeMillis3 = System.currentTimeMillis() - j5;
                                                            if (c0854f5.m1781l()) {
                                                                accessibilityNodeInfo6 = accessibilityNodeInfo5;
                                                                str36 = str33;
                                                                str37 = str22;
                                                                jarvisAccessibilityService14 = jarvisAccessibilityService5;
                                                                z13 = false;
                                                            } else {
                                                                Iterator it12 = list4.iterator();
                                                                while (true) {
                                                                    if (it12.hasNext()) {
                                                                        obj7 = it12.next();
                                                                        C0854f c0854f13 = (C0854f) obj7;
                                                                        str37 = str22;
                                                                        jarvisAccessibilityService14 = jarvisAccessibilityService5;
                                                                        if (!AbstractC1547i.m3501a(c0854f13.m1770a(), c0854f5.m1770a()) && c0854f13.m1774e() != c0854f5.m1774e()) {
                                                                            jarvisAccessibilityService5 = jarvisAccessibilityService14;
                                                                            str22 = str37;
                                                                        }
                                                                    } else {
                                                                        str37 = str22;
                                                                        jarvisAccessibilityService14 = jarvisAccessibilityService5;
                                                                        obj7 = null;
                                                                    }
                                                                }
                                                                C0854f c0854f14 = (C0854f) obj7;
                                                                Boolean m3301a = c0854f14 != null ? AbstractC1382f.m3301a(c0854f14.f2783i) : null;
                                                                boolean z22 = !AbstractC1547i.m3501a(m3301a, AbstractC1382f.m3301a(z12));
                                                                accessibilityNodeInfo6 = accessibilityNodeInfo5;
                                                                str36 = str33;
                                                                Log.i(str31, "Toggle verified: was=" + z12 + ", now=" + m3301a + ", changed=" + z22);
                                                                z13 = z22;
                                                            }
                                                            if (m196c || c0854f5.m1781l()) {
                                                                str38 = str4;
                                                                c0848a.f2743i = str38;
                                                                c0848a.f2744j = null;
                                                            } else {
                                                                Log.w(str31, "No UI state transition after " + currentTimeMillis3 + "ms for '" + c0854f5.m1775f() + "'. NOT re-tapping (a second tap could undo a toggle).");
                                                                c0848a.f2743i = str34;
                                                                c0848a.f2744j = m1783b;
                                                                str38 = str4;
                                                            }
                                                            C0752e c0752e29 = JarvisAccessibilityService.f4595v;
                                                            m1622s = C0752e.m1622s();
                                                            if (m1622s != null) {
                                                                str38 = AbstractC0087a.m241n("\n[SYSTEM NOTICE: Detected incoming SMS/Notification OTP: '", m1622s, "' (available for auto-entry)]");
                                                            }
                                                            String m1775f2 = c0854f5.m1775f();
                                                            Locale locale8 = Locale.ROOT;
                                                            m244q = AbstractC0087a.m244q(locale8, str32, m1775f2, locale8, "toLowerCase(...)");
                                                            if (!AbstractC1547i.m3501a(m244q, "install")) {
                                                                m4276G038 = AbstractC2049j.m4276G0(m244q, "install", false);
                                                                if (!m4276G038 && !AbstractC1547i.m3501a(m244q, "download")) {
                                                                    m4276G039 = AbstractC2049j.m4276G0(m244q, "download", false);
                                                                    if (!m4276G039) {
                                                                        z14 = false;
                                                                        m4276G031 = AbstractC2049j.m4276G0(str57, "vending", true);
                                                                        String lowerCase7 = str8.toLowerCase(locale8);
                                                                        AbstractC1547i.m3504d("toLowerCase(...)", lowerCase7);
                                                                        String lowerCase8 = c0854f5.m1775f().toLowerCase(locale8);
                                                                        AbstractC1547i.m3504d("toLowerCase(...)", lowerCase8);
                                                                        ArrayList arrayList6 = new ArrayList();
                                                                        for (Object obj12 : list4) {
                                                                            if (!((C0854f) obj12).m1779j()) {
                                                                                arrayList6.add(obj12);
                                                                            }
                                                                        }
                                                                        String str58 = str38;
                                                                        ArrayList arrayList7 = new ArrayList(AbstractC0931k.m1935k0(arrayList6));
                                                                        it3 = arrayList6.iterator();
                                                                        while (it3.hasNext()) {
                                                                            String m1775f3 = ((C0854f) it3.next()).m1775f();
                                                                            Iterator it13 = it3;
                                                                            Locale locale9 = Locale.ROOT;
                                                                            arrayList7.add(AbstractC0087a.m244q(locale9, str32, m1775f3, locale9, "toLowerCase(...)"));
                                                                            it3 = it13;
                                                                        }
                                                                        m1931g0 = AbstractC0930j.m1931g0("play", "play it", "play karo", "bajao");
                                                                        if (!m1931g0.isEmpty()) {
                                                                            Iterator it14 = m1931g0.iterator();
                                                                            while (it14.hasNext()) {
                                                                                m4276G032 = AbstractC2049j.m4276G0(lowerCase7, (CharSequence) it14.next(), false);
                                                                                if (m4276G032) {
                                                                                    z15 = true;
                                                                                    Pattern compile3 = Pattern.compile("[^\\p{L}\\p{N}]+");
                                                                                    AbstractC1547i.m3504d(str19, compile3);
                                                                                    AbstractC2049j.m4294Y0(0);
                                                                                    matcher = compile3.matcher(lowerCase7);
                                                                                    if (matcher.find()) {
                                                                                        collection = AbstractC0979a.m2020C(lowerCase7.toString());
                                                                                    } else {
                                                                                        int i11 = 0;
                                                                                        ArrayList arrayList8 = new ArrayList(10);
                                                                                        while (true) {
                                                                                            i11 = AbstractC0087a.m235h(matcher, lowerCase7, i11, arrayList8);
                                                                                            if (matcher.find()) {
                                                                                                arrayList8 = arrayList8;
                                                                                            } else {
                                                                                                AbstractC0087a.m223A(lowerCase7, i11, arrayList8);
                                                                                                collection = arrayList8;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    ArrayList arrayList9 = new ArrayList();
                                                                                    it4 = collection.iterator();
                                                                                    while (it4.hasNext()) {
                                                                                        Object next5 = it4.next();
                                                                                        Iterator it15 = it4;
                                                                                        if (((String) next5).length() >= 3) {
                                                                                            arrayList9.add(next5);
                                                                                        }
                                                                                        it4 = it15;
                                                                                    }
                                                                                    arrayList = new ArrayList();
                                                                                    it5 = arrayList9.iterator();
                                                                                    while (it5.hasNext()) {
                                                                                        Object next6 = it5.next();
                                                                                        Iterator it16 = it5;
                                                                                        if (!AbstractC0928h.m1908d0(new String[]{"please", "spotify", "youtube", "playlist", "meri", "mera", "par", "mein", "song", "track", "find", "search", "play", "karo", "kar", "do", "dhundo", "dhoondh", "aur", "the", "for", "and", "with"}).contains((String) next6)) {
                                                                                            arrayList.add(next6);
                                                                                        }
                                                                                        it5 = it16;
                                                                                    }
                                                                                    if (z15 && !arrayList.isEmpty()) {
                                                                                        if (!arrayList.isEmpty()) {
                                                                                            Iterator it17 = arrayList.iterator();
                                                                                            while (it17.hasNext()) {
                                                                                                m4276G037 = AbstractC2049j.m4276G0(lowerCase8, (CharSequence) it17.next(), false);
                                                                                                if (!m4276G037) {
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        if (!arrayList7.isEmpty()) {
                                                                                            Iterator it18 = arrayList7.iterator();
                                                                                            while (true) {
                                                                                                if (it18.hasNext()) {
                                                                                                    m4276G033 = AbstractC2049j.m4276G0((String) it18.next(), lowerCase8, false);
                                                                                                    if (m4276G033) {
                                                                                                        if (!arrayList7.isEmpty()) {
                                                                                                            Iterator it19 = arrayList7.iterator();
                                                                                                            while (it19.hasNext()) {
                                                                                                                String str59 = (String) it19.next();
                                                                                                                m4276G034 = AbstractC2049j.m4276G0(str59, "pause", false);
                                                                                                                if (!m4276G034) {
                                                                                                                    m4276G035 = AbstractC2049j.m4276G0(str59, "now playing", false);
                                                                                                                    if (!m4276G035) {
                                                                                                                        m4276G036 = AbstractC2049j.m4276G0(str59, "currently playing", false);
                                                                                                                        if (m4276G036) {
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                                z16 = true;
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    z16 = false;
                                                                                    boolean z23 = !z13 || z16;
                                                                                    if (!m4276G031 && z14) {
                                                                                        str39 = "Tapped Install on Google Play Store. The app is downloading and installing. NEXT ACTION: Wait for installation to complete and inspect screen for the 'Open' button, then tap 'Open' to launch and set up the app. DO NOT stop the task!";
                                                                                    } else if (!z13) {
                                                                                        str39 = AbstractC0087a.m241n("Clicked '", c0854f5.m1775f(), "' and verified its checked state changed.");
                                                                                    } else if (z16) {
                                                                                        str39 = AbstractC0087a.m241n("Clicked '", c0854f5.m1775f(), "'; the requested track is visible and the player exposes an active playback state.");
                                                                                    } else if (m196c) {
                                                                                        str39 = str36 + c0854f5.m1775f() + "' once, but no screen change appeared after " + (currentTimeMillis3 / 1000.0d) + "s. Do NOT tap it again blindly (it may be a toggle that already worked): call inspect_screen and look at the screen first.";
                                                                                    } else {
                                                                                        str39 = AbstractC0087a.m241n("Clicked '", c0854f5.m1775f(), "' and observed a UI change, but the requested result is unverified. Inspect the fresh screen before claiming success or taking a dependent action.");
                                                                                    }
                                                                                    c0752e26 = c0848a.f2735a;
                                                                                    c0752e26.getClass();
                                                                                    String str60 = C0752e.m1620o(accessibilityNodeInfo6, list4) + str58;
                                                                                    C0848A.m1756u(jarvisAccessibilityService14, str60);
                                                                                    C0057n c0057n2 = C0057n.f227a;
                                                                                    c0057n2.m185o(str37.concat(c0854f5.m1775f()), str39, z23);
                                                                                    c0057n2.m192x(!z23 ? EnumC0050g.f191h : EnumC0050g.f193j);
                                                                                    return new C0853e(m196c || z13, str39, str60, false, AbstractC1382f.m3301a(z23), 8);
                                                                                }
                                                                            }
                                                                        }
                                                                        z15 = false;
                                                                        Pattern compile32 = Pattern.compile("[^\\p{L}\\p{N}]+");
                                                                        AbstractC1547i.m3504d(str19, compile32);
                                                                        AbstractC2049j.m4294Y0(0);
                                                                        matcher = compile32.matcher(lowerCase7);
                                                                        if (matcher.find()) {
                                                                        }
                                                                        ArrayList arrayList92 = new ArrayList();
                                                                        it4 = collection.iterator();
                                                                        while (it4.hasNext()) {
                                                                        }
                                                                        arrayList = new ArrayList();
                                                                        it5 = arrayList92.iterator();
                                                                        while (it5.hasNext()) {
                                                                        }
                                                                        if (z15) {
                                                                            if (!arrayList.isEmpty()) {
                                                                            }
                                                                            if (!arrayList7.isEmpty()) {
                                                                            }
                                                                        }
                                                                        z16 = false;
                                                                        if (z13) {
                                                                        }
                                                                        if (!m4276G031) {
                                                                        }
                                                                        if (!z13) {
                                                                        }
                                                                        c0752e26 = c0848a.f2735a;
                                                                        c0752e26.getClass();
                                                                        String str602 = C0752e.m1620o(accessibilityNodeInfo6, list4) + str58;
                                                                        C0848A.m1756u(jarvisAccessibilityService14, str602);
                                                                        C0057n c0057n22 = C0057n.f227a;
                                                                        c0057n22.m185o(str37.concat(c0854f5.m1775f()), str39, z23);
                                                                        c0057n22.m192x(!z23 ? EnumC0050g.f191h : EnumC0050g.f193j);
                                                                        return new C0853e(m196c || z13, str39, str602, false, AbstractC1382f.m3301a(z23), 8);
                                                                    }
                                                                }
                                                            }
                                                            z14 = true;
                                                            m4276G031 = AbstractC2049j.m4276G0(str57, "vending", true);
                                                            String lowerCase72 = str8.toLowerCase(locale8);
                                                            AbstractC1547i.m3504d("toLowerCase(...)", lowerCase72);
                                                            String lowerCase82 = c0854f5.m1775f().toLowerCase(locale8);
                                                            AbstractC1547i.m3504d("toLowerCase(...)", lowerCase82);
                                                            ArrayList arrayList62 = new ArrayList();
                                                            while (r17.hasNext()) {
                                                            }
                                                            String str582 = str38;
                                                            ArrayList arrayList72 = new ArrayList(AbstractC0931k.m1935k0(arrayList62));
                                                            it3 = arrayList62.iterator();
                                                            while (it3.hasNext()) {
                                                            }
                                                            m1931g0 = AbstractC0930j.m1931g0("play", "play it", "play karo", "bajao");
                                                            if (!m1931g0.isEmpty()) {
                                                            }
                                                            z15 = false;
                                                            Pattern compile322 = Pattern.compile("[^\\p{L}\\p{N}]+");
                                                            AbstractC1547i.m3504d(str19, compile322);
                                                            AbstractC2049j.m4294Y0(0);
                                                            matcher = compile322.matcher(lowerCase72);
                                                            if (matcher.find()) {
                                                            }
                                                            ArrayList arrayList922 = new ArrayList();
                                                            it4 = collection.iterator();
                                                            while (it4.hasNext()) {
                                                            }
                                                            arrayList = new ArrayList();
                                                            it5 = arrayList922.iterator();
                                                            while (it5.hasNext()) {
                                                            }
                                                            if (z15) {
                                                            }
                                                            z16 = false;
                                                            if (z13) {
                                                            }
                                                            if (!m4276G031) {
                                                            }
                                                            if (!z13) {
                                                            }
                                                            c0752e26 = c0848a.f2735a;
                                                            c0752e26.getClass();
                                                            String str6022 = C0752e.m1620o(accessibilityNodeInfo6, list4) + str582;
                                                            C0848A.m1756u(jarvisAccessibilityService14, str6022);
                                                            C0057n c0057n222 = C0057n.f227a;
                                                            c0057n222.m185o(str37.concat(c0854f5.m1775f()), str39, z23);
                                                            c0057n222.m192x(!z23 ? EnumC0050g.f191h : EnumC0050g.f193j);
                                                            return new C0853e(m196c || z13, str39, str6022, false, AbstractC1382f.m3301a(z23), 8);
                                                        }
                                                    }
                                                }
                                                z5 = true;
                                                if (!z20) {
                                                }
                                                z6 = c0854f.f2783i;
                                                C0057n.f227a.m192x(EnumC0050g.f189f);
                                                str22 = "click:";
                                                String concat32 = str22.concat(c0854f.m1775f());
                                                C0858j c0858j42 = new C0858j(jarvisAccessibilityService3, c0854f, 3);
                                                c0861m2.f2817k = jarvisAccessibilityService3;
                                                c0861m2.f2808b = m3034D;
                                                str23 = str16;
                                                c0861m2.f2809c = str23;
                                                c0861m2.f2810d = c0854f;
                                                c0861m2.f2811e = str21;
                                                c0861m2.f2815i = z6;
                                                c0861m2.f2816j = 17;
                                                m1751n2 = C0848A.m1751n(c0848a2, concat32, c0858j42, c0861m2);
                                                if (m1751n2 != enumC1187a3) {
                                                }
                                            }
                                        }
                                        z4 = true;
                                        Integer num92 = c0861m2.f2826t;
                                        c0752e5.getClass();
                                        C0854f m1618m22 = C0752e.m1618m(m1628B, str42, z4, num92);
                                        if (C0848A.m1747j(c0848a2, jarvisAccessibilityService3)) {
                                        }
                                        str18 = str15;
                                        str19 = str11;
                                        C0854f c0854f112 = m1618m22;
                                        str20 = str49;
                                        c0854f = c0854f112;
                                        if (m3034D != null) {
                                        }
                                        charSequence4 = charSequence3;
                                        String str502 = str4;
                                        boolean m4276G0402 = AbstractC2049j.m4276G0(str502, charSequence4, true);
                                        if (c0854f != null) {
                                        }
                                        charSequence5 = "settings";
                                        if (AbstractC2049j.m4276G0(str42, charSequence5, true)) {
                                        }
                                        enumC1187a3 = enumC1187a5;
                                        if (c0854f == null) {
                                        }
                                    }
                                }
                                z3 = false;
                                if (!c0861m2.f2824r) {
                                }
                                c0752e4 = c0848a2.f2735a;
                                c0752e4.getClass();
                                boolean m1626x2 = C0752e.m1626x(m1628B);
                                c0752e5 = c0848a2.f2735a;
                                if (!c0861m2.f2825s) {
                                    if (!C0848A.m1750m(c0848a2, str13 != null ? str4 : str13)) {
                                    }
                                }
                                z4 = true;
                                Integer num922 = c0861m2.f2826t;
                                c0752e5.getClass();
                                C0854f m1618m222 = C0752e.m1618m(m1628B, str42, z4, num922);
                                if (C0848A.m1747j(c0848a2, jarvisAccessibilityService3)) {
                                }
                                str18 = str15;
                                str19 = str11;
                                C0854f c0854f1122 = m1618m222;
                                str20 = str49;
                                c0854f = c0854f1122;
                                if (m3034D != null) {
                                }
                                charSequence4 = charSequence3;
                                String str5022 = str4;
                                boolean m4276G04022 = AbstractC2049j.m4276G0(str5022, charSequence4, true);
                                if (c0854f != null) {
                                }
                                charSequence5 = "settings";
                                if (AbstractC2049j.m4276G0(str42, charSequence5, true)) {
                                }
                                enumC1187a3 = enumC1187a5;
                                if (c0854f == null) {
                                }
                            }
                        }
                        z2 = false;
                        EnumC2048i[] enumC2048iArr2 = EnumC2048i.f6873b;
                        compile = Pattern.compile("\\blike\\b", 66);
                        AbstractC1547i.m3504d(str11, compile);
                        String str492 = str10;
                        if (str13 == null) {
                        }
                        str17 = str42 + " " + (str13 == null ? str4 : str13);
                        AbstractC1547i.m3505e("input", str17);
                        if (compile.matcher(str17).find()) {
                        }
                        z3 = false;
                        if (!c0861m2.f2824r) {
                        }
                        c0752e4 = c0848a2.f2735a;
                        c0752e4.getClass();
                        boolean m1626x22 = C0752e.m1626x(m1628B);
                        c0752e5 = c0848a2.f2735a;
                        if (!c0861m2.f2825s) {
                        }
                        z4 = true;
                        Integer num9222 = c0861m2.f2826t;
                        c0752e5.getClass();
                        C0854f m1618m2222 = C0752e.m1618m(m1628B, str42, z4, num9222);
                        if (C0848A.m1747j(c0848a2, jarvisAccessibilityService3)) {
                        }
                        str18 = str15;
                        str19 = str11;
                        C0854f c0854f11222 = m1618m2222;
                        str20 = str492;
                        c0854f = c0854f11222;
                        if (m3034D != null) {
                        }
                        charSequence4 = charSequence3;
                        String str50222 = str4;
                        boolean m4276G040222 = AbstractC2049j.m4276G0(str50222, charSequence4, true);
                        if (c0854f != null) {
                        }
                        charSequence5 = "settings";
                        if (AbstractC2049j.m4276G0(str42, charSequence5, true)) {
                        }
                        enumC1187a3 = enumC1187a5;
                        if (c0854f == null) {
                        }
                    } else {
                        str14 = str9;
                        charSequence2 = "url_bar";
                        str15 = "search";
                    }
                    charSequence3 = charSequence;
                    m3034D = jarvisAccessibilityService3.m3034D();
                    c0752e3 = c0848a2.f2735a;
                    m1628B = c0752e3.m1628B(m3034D);
                    C0059p m881m22 = AbstractC0407d.m881m(m3034D);
                    Locale locale62 = Locale.ROOT;
                    AbstractC1547i.m3504d("ROOT", locale62);
                    String lowerCase42 = str42.toLowerCase(locale62);
                    AbstractC1547i.m3504d("toLowerCase(...)", lowerCase42);
                    obj2 = AbstractC2049j.m4303h1(lowerCase42).toString();
                    EnumC1187a enumC1187a52 = enumC1187a;
                    if (!AbstractC2049j.m4286Q0(obj2)) {
                    }
                    if (m3034D != null) {
                    }
                    str16 = obj2;
                    z2 = false;
                    EnumC2048i[] enumC2048iArr22 = EnumC2048i.f6873b;
                    compile = Pattern.compile("\\blike\\b", 66);
                    AbstractC1547i.m3504d(str11, compile);
                    String str4922 = str10;
                    if (str13 == null) {
                    }
                    str17 = str42 + " " + (str13 == null ? str4 : str13);
                    AbstractC1547i.m3505e("input", str17);
                    if (compile.matcher(str17).find()) {
                    }
                    z3 = false;
                    if (!c0861m2.f2824r) {
                    }
                    c0752e4 = c0848a2.f2735a;
                    c0752e4.getClass();
                    boolean m1626x222 = C0752e.m1626x(m1628B);
                    c0752e5 = c0848a2.f2735a;
                    if (!c0861m2.f2825s) {
                    }
                    z4 = true;
                    Integer num92222 = c0861m2.f2826t;
                    c0752e5.getClass();
                    C0854f m1618m22222 = C0752e.m1618m(m1628B, str42, z4, num92222);
                    if (C0848A.m1747j(c0848a2, jarvisAccessibilityService3)) {
                    }
                    str18 = str15;
                    str19 = str11;
                    C0854f c0854f112222 = m1618m22222;
                    str20 = str4922;
                    c0854f = c0854f112222;
                    if (m3034D != null) {
                    }
                    charSequence4 = charSequence3;
                    String str502222 = str4;
                    boolean m4276G0402222 = AbstractC2049j.m4276G0(str502222, charSequence4, true);
                    if (c0854f != null) {
                    }
                    charSequence5 = "settings";
                    if (AbstractC2049j.m4276G0(str42, charSequence5, true)) {
                    }
                    enumC1187a3 = enumC1187a52;
                    if (c0854f == null) {
                    }
                } else {
                    jarvisAccessibilityService = m1621r;
                    num = c0861m2.f2822p;
                    String str442 = ")";
                    str8 = str7;
                    if (num != null) {
                    }
                    enumC1187a = enumC1187a3;
                    str9 = ")";
                    str10 = str;
                    str11 = str2;
                    charSequence = "chrome";
                    jarvisAccessibilityService3 = jarvisAccessibilityService;
                    str12 = str43;
                    str13 = str5;
                    if (C0848A.m1748k(c0848a2, str42, str13)) {
                    }
                }
                break;
            case 1:
                str = "VisualTaskOrchestrator";
                j = c0861m2.f2812f;
                JarvisAccessibilityService jarvisAccessibilityService15 = (JarvisAccessibilityService) c0861m2.f2808b;
                AbstractC0730a.m1569P(obj);
                str5 = str41;
                str6 = "Tapped '";
                str2 = "compile(...)";
                jarvisAccessibilityService2 = jarvisAccessibilityService15;
                str4 = GeminiConstants.RELEASE_API_KEY;
                str7 = str40;
                jarvisAccessibilityService = jarvisAccessibilityService2;
                currentTimeMillis = j;
                num = c0861m2.f2822p;
                String str4422 = ")";
                str8 = str7;
                if (num != null) {
                }
                enumC1187a = enumC1187a3;
                str9 = ")";
                str10 = str;
                str11 = str2;
                charSequence = "chrome";
                jarvisAccessibilityService3 = jarvisAccessibilityService;
                str12 = str43;
                str13 = str5;
                if (C0848A.m1748k(c0848a2, str42, str13)) {
                }
                break;
            case 2:
                int i12 = c0861m2.f2813g;
                m881m = (C0059p) c0861m2.f2808b;
                JarvisAccessibilityService jarvisAccessibilityService16 = (JarvisAccessibilityService) c0861m2.f2817k;
                AbstractC0730a.m1569P(obj);
                jarvisAccessibilityService8 = jarvisAccessibilityService16;
                c0861m = c0861m2;
                str6 = "Tapped '";
                enumC1187a2 = enumC1187a3;
                i4 = i12;
                m1751n4 = obj;
                booleanValue = ((Boolean) m1751n4).booleanValue();
                if (i4 != 0) {
                }
                c0861m.f2817k = jarvisAccessibilityService8;
                c0861m.f2808b = m881m;
                c0861m.f2815i = booleanValue;
                c0861m.f2816j = 3;
                if (AbstractC2168v.m4504g(j3, c0861m) == enumC1187a2) {
                }
                c0861m.f2817k = jarvisAccessibilityService8;
                c0861m.f2808b = m881m;
                c0861m.f2815i = booleanValue;
                c0861m.f2816j = 4;
                if (C0848A.m1739b(c0848a2, c0861m) != enumC1187a2) {
                }
                break;
            case 3:
                booleanValue = c0861m2.f2815i;
                m881m = (C0059p) c0861m2.f2808b;
                JarvisAccessibilityService jarvisAccessibilityService17 = (JarvisAccessibilityService) c0861m2.f2817k;
                AbstractC0730a.m1569P(obj);
                jarvisAccessibilityService8 = jarvisAccessibilityService17;
                c0861m = c0861m2;
                str6 = "Tapped '";
                enumC1187a2 = enumC1187a3;
                c0861m.f2817k = jarvisAccessibilityService8;
                c0861m.f2808b = m881m;
                c0861m.f2815i = booleanValue;
                c0861m.f2816j = 4;
                if (C0848A.m1739b(c0848a2, c0861m) != enumC1187a2) {
                }
                break;
            case 4:
                boolean z24 = c0861m2.f2815i;
                m881m = (C0059p) c0861m2.f2808b;
                jarvisAccessibilityService9 = (JarvisAccessibilityService) c0861m2.f2817k;
                AbstractC0730a.m1569P(obj);
                z8 = z24;
                str6 = "Tapped '";
                AccessibilityNodeInfo m3034D62 = jarvisAccessibilityService9.m3034D();
                c0752e12 = c0848a2.f2735a;
                List m1628B52 = c0752e12.m1628B(m3034D62);
                String m241n4 = z8 ? AbstractC0087a.m241n("Tap could not be dispatched for '", str42, "'. No action was completed.") : !AbstractC0407d.m881m(m3034D62).m196c(m881m) ? AbstractC0087a.m241n(str6, str42, "' and observed a screen change, but the requested result is not semantically verified. Inspect the fresh screen before continuing.") : AbstractC0087a.m241n(str43, str42, "', but a screen change was not detected. Do not claim it succeeded; inspect the screen before deciding what to do next.");
                c0752e13 = c0848a2.f2735a;
                c0752e13.getClass();
                return new C0853e(z8, m241n4, C0752e.m1620o(m3034D62, m1628B52), false, AbstractC1382f.m3301a(false), 8);
            case 5:
                c0854f2 = (C0854f) c0861m2.f2808b;
                JarvisAccessibilityService jarvisAccessibilityService18 = (JarvisAccessibilityService) c0861m2.f2817k;
                AbstractC0730a.m1569P(obj);
                jarvisAccessibilityService3 = jarvisAccessibilityService18;
                enumC1187a = enumC1187a3;
                m1751n3 = obj;
                boolean booleanValue22 = ((Boolean) m1751n3).booleanValue();
                c0861m2.f2817k = jarvisAccessibilityService3;
                c0861m2.f2808b = c0854f2;
                c0861m2.f2815i = booleanValue22;
                c0861m2.f2816j = 6;
                if (AbstractC2168v.m4504g(700L, c0861m2) != enumC1187a) {
                }
                break;
            case 6:
                z9 = c0861m2.f2815i;
                c0854f3 = (C0854f) c0861m2.f2808b;
                jarvisAccessibilityService10 = (JarvisAccessibilityService) c0861m2.f2817k;
                AbstractC0730a.m1569P(obj);
                enumC1187a = enumC1187a3;
                c0861m2.f2817k = jarvisAccessibilityService10;
                c0861m2.f2808b = c0854f3;
                c0861m2.f2815i = z9;
                c0861m2.f2816j = 7;
                if (C0848A.m1739b(c0848a2, c0861m2) == enumC1187a) {
                }
                boolean z172 = z9;
                AccessibilityNodeInfo m3034D82 = jarvisAccessibilityService10.m3034D();
                c0752e14 = c0848a2.f2735a;
                List m1628B72 = c0752e14.m1628B(m3034D82);
                String m241n22 = AbstractC0087a.m241n("Navigating to website: automatically clicked search result link '", c0854f3.m1775f(), "'. Wait for page to load and locate generation prompt input.");
                c0752e15 = c0848a2.f2735a;
                c0752e15.getClass();
                return new C0853e(z172, m241n22, C0752e.m1620o(m3034D82, m1628B72), false, null, 24);
            case Platform.AIX /* 7 */:
                z9 = c0861m2.f2815i;
                c0854f3 = (C0854f) c0861m2.f2808b;
                jarvisAccessibilityService10 = (JarvisAccessibilityService) c0861m2.f2817k;
                AbstractC0730a.m1569P(obj);
                boolean z1722 = z9;
                AccessibilityNodeInfo m3034D822 = jarvisAccessibilityService10.m3034D();
                c0752e14 = c0848a2.f2735a;
                List m1628B722 = c0752e14.m1628B(m3034D822);
                String m241n222 = AbstractC0087a.m241n("Navigating to website: automatically clicked search result link '", c0854f3.m1775f(), "'. Wait for page to load and locate generation prompt input.");
                c0752e15 = c0848a2.f2735a;
                c0752e15.getClass();
                return new C0853e(z1722, m241n222, C0752e.m1620o(m3034D822, m1628B722), false, null, 24);
            case Platform.ANDROID /* 8 */:
                List list5 = (List) c0861m2.f2809c;
                accessibilityNodeInfo = (AccessibilityNodeInfo) c0861m2.f2808b;
                JarvisAccessibilityService jarvisAccessibilityService19 = (JarvisAccessibilityService) c0861m2.f2817k;
                AbstractC0730a.m1569P(obj);
                charSequence4 = "chrome";
                m1628B = list5;
                jarvisAccessibilityService4 = jarvisAccessibilityService19;
                charSequence5 = "settings";
                m1751n = obj;
                if (!((Boolean) m1751n).booleanValue()) {
                }
                break;
            case Platform.GNU /* 9 */:
                jarvisAccessibilityService4 = (JarvisAccessibilityService) c0861m2.f2817k;
                AbstractC0730a.m1569P(obj);
                charSequence4 = "chrome";
                charSequence5 = "settings";
                AccessibilityNodeInfo m3034D92 = jarvisAccessibilityService4.m3034D();
                c0752e17 = c0848a2.f2735a;
                List m1628B82 = c0752e17.m1628B(m3034D92);
                c0752e18 = c0848a2.f2735a;
                m1619n = C0752e.m1619n(c0752e18, m1628B82, "Settings");
                if (m1619n != null) {
                }
                break;
            case 10:
                c0059p2 = (C0059p) c0861m2.f2810d;
                List list6 = (List) c0861m2.f2809c;
                AccessibilityNodeInfo accessibilityNodeInfo8 = (AccessibilityNodeInfo) c0861m2.f2808b;
                JarvisAccessibilityService jarvisAccessibilityService20 = (JarvisAccessibilityService) c0861m2.f2817k;
                AbstractC0730a.m1569P(obj);
                charSequence4 = "chrome";
                charSequence5 = "settings";
                m1751n5 = obj;
                list3 = list6;
                jarvisAccessibilityService11 = jarvisAccessibilityService20;
                accessibilityNodeInfo3 = accessibilityNodeInfo8;
                if (((Boolean) m1751n5).booleanValue()) {
                }
                break;
            case Platform.NETBSD /* 11 */:
                c0059p2 = (C0059p) c0861m2.f2808b;
                jarvisAccessibilityService11 = (JarvisAccessibilityService) c0861m2.f2817k;
                AbstractC0730a.m1569P(obj);
                charSequence4 = "chrome";
                charSequence5 = "settings";
                m3034D2 = jarvisAccessibilityService11.m3034D();
                c0752e21 = c0848a2.f2735a;
                m1628B2 = c0752e21.m1628B(m3034D2);
                C0059p m881m42 = AbstractC0407d.m881m(m3034D2);
                if (m3034D2 != null) {
                    while (r1.hasNext()) {
                    }
                    break;
                }
                z10 = false;
                String str5122 = z10 ? "Chrome Settings opened and screen change verified." : "Tapped Chrome Settings, but could not verify the Settings screen. Inspect the current screen.";
                c0752e22 = c0848a2.f2735a;
                c0752e22.getClass();
                return new C0853e(z10, str5122, C0752e.m1620o(m3034D2, m1628B2), false, AbstractC1382f.m3301a(z10), 8);
            case 12:
                int i13 = c0861m2.f2814h;
                i5 = c0861m2.f2813g;
                c0059p3 = (C0059p) c0861m2.f2811e;
                c1558t = (C1558t) c0861m2.f2810d;
                list = (List) c0861m2.f2809c;
                accessibilityNodeInfo4 = (AccessibilityNodeInfo) c0861m2.f2808b;
                JarvisAccessibilityService jarvisAccessibilityService21 = (JarvisAccessibilityService) c0861m2.f2817k;
                AbstractC0730a.m1569P(obj);
                jarvisAccessibilityService6 = jarvisAccessibilityService21;
                obj6 = obj;
                i = i13;
                str20 = "VisualTaskOrchestrator";
                boolean booleanValue32 = ((Boolean) obj6).booleanValue();
                C0057n c0057n3 = C0057n.f227a;
                c0048e = C0057n.f228b;
                if (c0048e != null) {
                }
                if (!C0057n.m170i()) {
                    c0861m2.f2817k = jarvisAccessibilityService6;
                    c0861m2.f2808b = accessibilityNodeInfo4;
                    c0861m2.f2809c = list;
                    c0861m2.f2810d = c1558t;
                    c0861m2.f2811e = c0059p3;
                    c0861m2.f2813g = i5;
                    c0861m2.f2814h = i;
                    c0861m2.f2816j = 13;
                    if (AbstractC2168v.m4504g(600L, c0861m2) == enumC1187a3) {
                    }
                    AccessibilityNodeInfo m3034D102 = jarvisAccessibilityService6.m3034D();
                    C0059p m881m52 = AbstractC0407d.m881m(m3034D102);
                    if (c0059p3 == null) {
                        break;
                    }
                    i6 = 0;
                    c0752e24 = c0848a2.f2735a;
                    List m1628B92 = c0752e24.m1628B(m3034D102);
                    c0752e25 = c0848a2.f2735a;
                    boolean z182 = c0861m2.f2825s;
                    Integer num102 = c0861m2.f2826t;
                    c0752e25.getClass();
                    m1618m = C0752e.m1618m(m1628B92, str42, z182, num102);
                    if (m1618m != null) {
                    }
                }
                accessibilityNodeInfo2 = accessibilityNodeInfo4;
                jarvisAccessibilityService12 = jarvisAccessibilityService6;
                if (c1558t.f5536b != null) {
                }
                break;
            case 13:
                int i14 = c0861m2.f2814h;
                i5 = c0861m2.f2813g;
                c0059p3 = (C0059p) c0861m2.f2811e;
                c1558t = (C1558t) c0861m2.f2810d;
                list = (List) c0861m2.f2809c;
                accessibilityNodeInfo4 = (AccessibilityNodeInfo) c0861m2.f2808b;
                JarvisAccessibilityService jarvisAccessibilityService22 = (JarvisAccessibilityService) c0861m2.f2817k;
                AbstractC0730a.m1569P(obj);
                jarvisAccessibilityService6 = jarvisAccessibilityService22;
                i = i14;
                str20 = "VisualTaskOrchestrator";
                AccessibilityNodeInfo m3034D1022 = jarvisAccessibilityService6.m3034D();
                C0059p m881m522 = AbstractC0407d.m881m(m3034D1022);
                if (c0059p3 == null) {
                }
                i6 = 0;
                c0752e24 = c0848a2.f2735a;
                List m1628B922 = c0752e24.m1628B(m3034D1022);
                c0752e25 = c0848a2.f2735a;
                boolean z1822 = c0861m2.f2825s;
                Integer num1022 = c0861m2.f2826t;
                c0752e25.getClass();
                m1618m = C0752e.m1618m(m1628B922, str42, z1822, num1022);
                if (m1618m != null) {
                }
                break;
            case 14:
                jarvisAccessibilityService12 = (JarvisAccessibilityService) c0861m2.f2817k;
                AbstractC0730a.m1569P(obj);
                m1751n6 = obj;
                boolean booleanValue42 = ((Boolean) m1751n6).booleanValue();
                c0861m2.f2817k = jarvisAccessibilityService12;
                c0861m2.f2815i = booleanValue42;
                c0861m2.f2816j = 15;
                if (AbstractC2168v.m4504g(300L, c0861m2) != enumC1187a3) {
                }
                break;
            case RoomSQLiteQuery.POOL_LIMIT /* 15 */:
                z11 = c0861m2.f2815i;
                jarvisAccessibilityService13 = (JarvisAccessibilityService) c0861m2.f2817k;
                AbstractC0730a.m1569P(obj);
                c0861m2.f2817k = jarvisAccessibilityService13;
                c0861m2.f2815i = z11;
                c0861m2.f2816j = 16;
                if (C0848A.m1739b(c0848a2, c0861m2) == enumC1187a3) {
                }
                boolean z192 = z11;
                return new C0853e(z192, z192 ? AbstractC0087a.m241n(str43, str42, "' after scrolling. Inspect the updated screen before claiming success or taking the next action.") : AbstractC0087a.m241n("Could not dispatch a tap for '", str42, "' after scrolling."), C0848A.m1738a(c0848a2, jarvisAccessibilityService13), false, AbstractC1382f.m3301a(false), 8);
            case DLLCallback.DLL_FPTRS /* 16 */:
                z11 = c0861m2.f2815i;
                jarvisAccessibilityService13 = (JarvisAccessibilityService) c0861m2.f2817k;
                AbstractC0730a.m1569P(obj);
                boolean z1922 = z11;
                return new C0853e(z1922, z1922 ? AbstractC0087a.m241n(str43, str42, "' after scrolling. Inspect the updated screen before claiming success or taking the next action.") : AbstractC0087a.m241n("Could not dispatch a tap for '", str42, "' after scrolling."), C0848A.m1738a(c0848a2, jarvisAccessibilityService13), false, AbstractC1382f.m3301a(false), 8);
            case 17:
                boolean z25 = c0861m2.f2815i;
                String str61 = (String) c0861m2.f2811e;
                C0854f c0854f15 = (C0854f) c0861m2.f2810d;
                String str62 = (String) c0861m2.f2809c;
                AccessibilityNodeInfo accessibilityNodeInfo9 = (AccessibilityNodeInfo) c0861m2.f2808b;
                jarvisAccessibilityService5 = (JarvisAccessibilityService) c0861m2.f2817k;
                AbstractC0730a.m1569P(obj);
                str19 = "compile(...)";
                str6 = "Tapped '";
                str4 = GeminiConstants.RELEASE_API_KEY;
                str8 = str40;
                str22 = "click:";
                str18 = "search";
                c0854f = c0854f15;
                z6 = z25;
                str20 = "VisualTaskOrchestrator";
                str21 = str61;
                m3034D = accessibilityNodeInfo9;
                str23 = str62;
                m1751n2 = obj;
                if (((Boolean) m1751n2).booleanValue()) {
                }
                break;
            case 18:
                long j10 = c0861m2.f2812f;
                z6 = c0861m2.f2815i;
                String str63 = (String) c0861m2.f2811e;
                C0854f c0854f16 = (C0854f) c0861m2.f2810d;
                String str64 = (String) c0861m2.f2809c;
                j4 = j10;
                AccessibilityNodeInfo accessibilityNodeInfo10 = (AccessibilityNodeInfo) c0861m2.f2808b;
                JarvisAccessibilityService jarvisAccessibilityService23 = (JarvisAccessibilityService) c0861m2.f2817k;
                AbstractC0730a.m1569P(obj);
                str19 = "compile(...)";
                str6 = "Tapped '";
                str4 = GeminiConstants.RELEASE_API_KEY;
                str8 = str40;
                str22 = "click:";
                str29 = "ROOT";
                str30 = str63;
                c0854f4 = c0854f16;
                str23 = str64;
                jarvisAccessibilityService5 = jarvisAccessibilityService23;
                m3034D = accessibilityNodeInfo10;
                str20 = "VisualTaskOrchestrator";
                boolean z212 = z6;
                C0059p m881m62 = AbstractC0407d.m881m(m3034D);
                long currentTimeMillis22 = System.currentTimeMillis();
                c0861m2.f2817k = jarvisAccessibilityService5;
                c0861m2.f2808b = str23;
                c0861m2.f2809c = c0854f4;
                c0861m2.f2810d = str30;
                c0861m2.f2811e = m881m62;
                c0861m2.f2815i = z212;
                c0861m2.f2812f = currentTimeMillis22;
                c0861m2.f2816j = 19;
                C0848A c0848a32 = c0861m2.f2819m;
                str31 = str20;
                String str542 = str30;
                String str552 = str30;
                str32 = str29;
                c0848a = c0848a2;
                str33 = str6;
                long j92 = j4;
                String str562 = str23;
                m1760w = c0848a32.m1760w(m881m62, str542, j92, this);
                if (m1760w != enumC1187a3) {
                }
                break;
            case 19:
                long j11 = c0861m2.f2812f;
                z12 = c0861m2.f2815i;
                C0059p c0059p6 = (C0059p) c0861m2.f2811e;
                str35 = (String) c0861m2.f2810d;
                C0854f c0854f17 = (C0854f) c0861m2.f2809c;
                str34 = (String) c0861m2.f2808b;
                j5 = j11;
                JarvisAccessibilityService jarvisAccessibilityService24 = (JarvisAccessibilityService) c0861m2.f2817k;
                AbstractC0730a.m1569P(obj);
                str31 = "VisualTaskOrchestrator";
                str19 = "compile(...)";
                str33 = "Tapped '";
                str4 = GeminiConstants.RELEASE_API_KEY;
                c0059p4 = c0059p6;
                str8 = str40;
                str22 = "click:";
                c0848a = c0848a2;
                str32 = "ROOT";
                c0854f5 = c0854f17;
                jarvisAccessibilityService5 = jarvisAccessibilityService24;
                m1760w = obj;
                C0855g c0855g2 = (C0855g) m1760w;
                accessibilityNodeInfo5 = c0855g2.f2787b;
                if (accessibilityNodeInfo5 == null) {
                }
                list4 = c0855g2.f2788c;
                if (list4.isEmpty()) {
                }
                m1783b = c0855g2.m1783b();
                if (m1783b == null) {
                }
                m196c = m1783b.m196c(c0059p4);
                String str572 = str35;
                long currentTimeMillis32 = System.currentTimeMillis() - j5;
                if (c0854f5.m1781l()) {
                }
                if (m196c) {
                    break;
                }
                str38 = str4;
                c0848a.f2743i = str38;
                c0848a.f2744j = null;
                C0752e c0752e292 = JarvisAccessibilityService.f4595v;
                m1622s = C0752e.m1622s();
                if (m1622s != null) {
                }
                String m1775f22 = c0854f5.m1775f();
                Locale locale82 = Locale.ROOT;
                m244q = AbstractC0087a.m244q(locale82, str32, m1775f22, locale82, "toLowerCase(...)");
                if (!AbstractC1547i.m3501a(m244q, "install")) {
                }
                z14 = true;
                m4276G031 = AbstractC2049j.m4276G0(str572, "vending", true);
                String lowerCase722 = str8.toLowerCase(locale82);
                AbstractC1547i.m3504d("toLowerCase(...)", lowerCase722);
                String lowerCase822 = c0854f5.m1775f().toLowerCase(locale82);
                AbstractC1547i.m3504d("toLowerCase(...)", lowerCase822);
                ArrayList arrayList622 = new ArrayList();
                while (r17.hasNext()) {
                }
                String str5822 = str38;
                ArrayList arrayList722 = new ArrayList(AbstractC0931k.m1935k0(arrayList622));
                it3 = arrayList622.iterator();
                while (it3.hasNext()) {
                }
                m1931g0 = AbstractC0930j.m1931g0("play", "play it", "play karo", "bajao");
                if (!m1931g0.isEmpty()) {
                }
                z15 = false;
                Pattern compile3222 = Pattern.compile("[^\\p{L}\\p{N}]+");
                AbstractC1547i.m3504d(str19, compile3222);
                AbstractC2049j.m4294Y0(0);
                matcher = compile3222.matcher(lowerCase722);
                if (matcher.find()) {
                }
                ArrayList arrayList9222 = new ArrayList();
                it4 = collection.iterator();
                while (it4.hasNext()) {
                }
                arrayList = new ArrayList();
                it5 = arrayList9222.iterator();
                while (it5.hasNext()) {
                }
                if (z15) {
                }
                z16 = false;
                if (z13) {
                }
                if (!m4276G031) {
                }
                if (!z13) {
                }
                c0752e26 = c0848a.f2735a;
                c0752e26.getClass();
                String str60222 = C0752e.m1620o(accessibilityNodeInfo6, list4) + str5822;
                C0848A.m1756u(jarvisAccessibilityService14, str60222);
                C0057n c0057n2222 = C0057n.f227a;
                c0057n2222.m185o(str37.concat(c0854f5.m1775f()), str39, z23);
                c0057n2222.m192x(!z23 ? EnumC0050g.f191h : EnumC0050g.f193j);
                return new C0853e(m196c || z13, str39, str60222, false, AbstractC1382f.m3301a(z23), 8);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
