package p082W1;

import android.view.accessibility.AccessibilityNodeInfo;
import com.jarvis.assistant.automation.accessibility.JarvisAccessibilityService;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.AbstractC1547i;
import kotlin.jvm.internal.C1557s;
import kotlin.jvm.internal.C1558t;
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
import p088Y1.AbstractC0931k;
import p092a.AbstractC0979a;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1382f;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1533q;
import p163s2.AbstractC2049j;
import p163s2.AbstractC2057r;
import p167t2.AbstractC2103C;
import p167t2.AbstractC2168v;

/* renamed from: W1.v */
/* loaded from: classes.dex */
public final class C0870v extends AbstractC1384h implements InterfaceC1533q {

    /* renamed from: b */
    public AccessibilityNodeInfo f2887b;

    /* renamed from: c */
    public Object f2888c;

    /* renamed from: d */
    public C0059p f2889d;

    /* renamed from: e */
    public int f2890e;

    /* renamed from: f */
    public /* synthetic */ int f2891f;

    /* renamed from: g */
    public final /* synthetic */ C1558t f2892g;

    /* renamed from: h */
    public final /* synthetic */ JarvisAccessibilityService f2893h;

    /* renamed from: i */
    public final /* synthetic */ C0848A f2894i;

    /* renamed from: j */
    public final /* synthetic */ String f2895j;

    /* renamed from: k */
    public final /* synthetic */ C1558t f2896k;

    /* renamed from: l */
    public final /* synthetic */ C1558t f2897l;

    /* renamed from: m */
    public final /* synthetic */ C1557s f2898m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0870v(C1558t c1558t, JarvisAccessibilityService jarvisAccessibilityService, C0848A c0848a, String str, C1558t c1558t2, C1558t c1558t3, C1557s c1557s, InterfaceC1170d interfaceC1170d) {
        super(3, interfaceC1170d);
        this.f2892g = c1558t;
        this.f2893h = jarvisAccessibilityService;
        this.f2894i = c0848a;
        this.f2895j = str;
        this.f2896k = c1558t2;
        this.f2897l = c1558t3;
        this.f2898m = c1557s;
    }

    @Override // p133k2.InterfaceC1533q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int intValue = ((Number) obj).intValue();
        String str = this.f2895j;
        C1558t c1558t = this.f2896k;
        C0870v c0870v = new C0870v(this.f2892g, this.f2893h, this.f2894i, str, c1558t, this.f2897l, this.f2898m, (InterfaceC1170d) obj3);
        c0870v.f2891f = intValue;
        return c0870v.invokeSuspend(C0914j.f3069a);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0353  */
    @Override // p108d2.AbstractC1377a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CharSequence packageName;
        String obj2;
        List m1628B;
        List list;
        Integer num;
        Object m4522y;
        C0059p c0059p;
        AccessibilityNodeInfo accessibilityNodeInfo;
        int i;
        Set set;
        Iterator it;
        Object m1760w;
        C0855g c0855g;
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        int i3 = this.f2890e;
        C1558t c1558t = this.f2892g;
        C0848A c0848a = this.f2894i;
        int i4 = 2;
        if (i3 == 0) {
            AbstractC0730a.m1569P(obj);
            int i5 = this.f2891f;
            C0057n c0057n = C0057n.f227a;
            if (C0057n.m170i()) {
                Boolean bool = Boolean.FALSE;
                c1558t.f5536b = new C0853e(false, "Spotify search was cancelled.", null, false, bool, 12);
                return bool;
            }
            AccessibilityNodeInfo m3034D = this.f2893h.m3034D();
            if (m3034D == null || (packageName = m3034D.getPackageName()) == null || (obj2 = packageName.toString()) == null || !AbstractC2049j.m4276G0(obj2, "spotify", true)) {
                Boolean bool2 = Boolean.FALSE;
                c1558t.f5536b = new C0853e(false, "Spotify left the foreground during search; stopped without selecting a result.", null, false, bool2, 12);
                c0057n.m182g("Spotify is no longer the foreground app.", true);
                return bool2;
            }
            m1628B = c0848a.f2735a.m1628B(m3034D);
            Locale locale = Locale.ROOT;
            AbstractC1547i.m3504d("ROOT", locale);
            String str = this.f2895j;
            String lowerCase = str.toLowerCase(locale);
            AbstractC1547i.m3504d("toLowerCase(...)", lowerCase);
            Pattern compile = Pattern.compile("[^\\p{L}\\p{N}]+");
            AbstractC1547i.m3504d("compile(...)", compile);
            AbstractC2049j.m4294Y0(0);
            Matcher matcher = compile.matcher(lowerCase);
            if (matcher.find()) {
                ArrayList arrayList = new ArrayList(10);
                int i6 = 0;
                while (true) {
                    i6 = AbstractC0087a.m235h(matcher, lowerCase, i6, arrayList);
                    if (!matcher.find()) {
                        break;
                    }
                    i4 = i4;
                }
                AbstractC0087a.m223A(lowerCase, i6, arrayList);
                list = arrayList;
            } else {
                list = AbstractC0979a.m2020C(lowerCase.toString());
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj3 : list) {
                if (((String) obj3).length() >= i4) {
                    arrayList2.add(obj3);
                }
            }
            Set m1915G0 = AbstractC0929i.m1915G0(arrayList2);
            ArrayList arrayList3 = new ArrayList();
            for (Object obj4 : m1628B) {
                C0854f c0854f = (C0854f) obj4;
                if (c0854f.m1773d() && !c0854f.f2784j && c0854f.f2781g) {
                    arrayList3.add(obj4);
                }
            }
            ArrayList arrayList4 = new ArrayList();
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                String m1775f = ((C0854f) next).m1775f();
                Locale locale2 = Locale.ROOT;
                String m244q = AbstractC0087a.m244q(locale2, "ROOT", m1775f, locale2, "toLowerCase(...)");
                if (m1915G0.isEmpty()) {
                    set = m1915G0;
                    it = it2;
                } else {
                    if (!m1915G0.isEmpty()) {
                        Iterator it3 = m1915G0.iterator();
                        while (it3.hasNext()) {
                            set = m1915G0;
                            it = it2;
                            if (!AbstractC2049j.m4276G0(m244q, (CharSequence) it3.next(), false)) {
                                break;
                            }
                            it2 = it;
                            m1915G0 = set;
                        }
                    }
                    set = m1915G0;
                    it = it2;
                    if (!AbstractC2049j.m4276G0(m244q, "search results", false) && !AbstractC2049j.m4276G0(m244q, "see all", false)) {
                        arrayList4.add(next);
                    }
                }
                it2 = it;
                m1915G0 = set;
            }
            ArrayList arrayList5 = new ArrayList(AbstractC0931k.m1935k0(arrayList4));
            Iterator it4 = arrayList4.iterator();
            while (it4.hasNext()) {
                C0854f c0854f2 = (C0854f) it4.next();
                String obj5 = AbstractC2049j.m4303h1(c0854f2.m1775f()).toString();
                Locale locale3 = Locale.ROOT;
                String m244q2 = AbstractC0087a.m244q(locale3, "ROOT", obj5, locale3, "toLowerCase(...)");
                String lowerCase2 = str.toLowerCase(locale3);
                AbstractC1547i.m3504d("toLowerCase(...)", lowerCase2);
                if (m244q2.equals(lowerCase2)) {
                    i = 3;
                } else {
                    String lowerCase3 = str.toLowerCase(locale3);
                    AbstractC1547i.m3504d("toLowerCase(...)", lowerCase3);
                    i = AbstractC2057r.m4312D0(m244q2, lowerCase3, false) ? 2 : 1;
                }
                arrayList5.add(new C0908d(c0854f2, new Integer(i)));
            }
            Iterator it5 = arrayList5.iterator();
            if (it5.hasNext()) {
                num = new Integer(((Number) ((C0908d) it5.next()).f3060c).intValue());
                while (it5.hasNext()) {
                    Integer num2 = new Integer(((Number) ((C0908d) it5.next()).f3060c).intValue());
                    if (num.compareTo(num2) < 0) {
                        num = num2;
                    }
                }
            } else {
                num = null;
            }
            int intValue = num != null ? num.intValue() : 0;
            ArrayList arrayList6 = new ArrayList();
            Iterator it6 = arrayList5.iterator();
            while (it6.hasNext()) {
                Object next2 = it6.next();
                if (((Number) ((C0908d) next2).f3060c).intValue() == intValue) {
                    arrayList6.add(next2);
                }
            }
            HashSet hashSet = new HashSet();
            ArrayList arrayList7 = new ArrayList();
            Iterator it7 = arrayList6.iterator();
            while (it7.hasNext()) {
                Object next3 = it7.next();
                String m1775f2 = ((C0854f) ((C0908d) next3).f3059b).m1775f();
                Iterator it8 = it7;
                Locale locale4 = Locale.ROOT;
                if (hashSet.add(AbstractC0087a.m244q(locale4, "ROOT", m1775f2, locale4, "toLowerCase(...)"))) {
                    arrayList7.add(next3);
                }
                it7 = it8;
            }
            if (intValue >= 2 && arrayList7.size() == 1) {
                this.f2896k.f5536b = ((C0908d) AbstractC0929i.m1926x0(arrayList7)).f3059b;
                return Boolean.FALSE;
            }
            if (arrayList7.size() > 1 && intValue >= 2) {
                C0057n.f227a.m192x(EnumC0050g.f193j);
                String m241n = AbstractC0087a.m241n("Spotify shows multiple similarly named matches for '", str, "'; stopped without selecting one.");
                String m1620o = C0752e.m1620o(m3034D, m1628B);
                Boolean bool3 = Boolean.FALSE;
                c1558t.f5536b = new C0853e(false, m241n, m1620o, false, bool3, 8);
                return bool3;
            }
            if (i5 == 6) {
                return Boolean.FALSE;
            }
            C0059p m881m = AbstractC0407d.m881m(m3034D);
            C1558t c1558t2 = this.f2897l;
            boolean m196c = m881m.m196c((C0059p) c1558t2.f5536b);
            C1557s c1557s = this.f2898m;
            if (m196c) {
                int i7 = c1557s.f5535b;
                c1557s.f5535b = i7 + 1;
                AbstractC1382f.m3302b(i7);
            } else {
                c1557s.f5535b = 0;
            }
            if (c1557s.f5535b >= 2) {
                return Boolean.FALSE;
            }
            c1558t2.f5536b = m881m;
            this.f2887b = m3034D;
            this.f2888c = m1628B;
            this.f2889d = m881m;
            this.f2890e = 1;
            m4522y = AbstractC2168v.m4522y(AbstractC2103C.f7001b, new C0863o(c0848a, "down", "medium", null), this);
            if (m4522y == enumC1187a) {
                return enumC1187a;
            }
            c0059p = m881m;
            accessibilityNodeInfo = m3034D;
        } else {
            if (i3 != 1) {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC0730a.m1569P(obj);
                m1760w = obj;
                c0855g = (C0855g) m1760w;
                if (!c0855g.f2786a) {
                    return Boolean.TRUE;
                }
                C0752e c0752e = c0848a.f2735a;
                String m1620o2 = C0752e.m1620o(c0855g.f2787b, c0855g.f2788c);
                Boolean bool4 = Boolean.FALSE;
                c1558t.f5536b = new C0853e(false, "Spotify results did not settle after scrolling.", m1620o2, false, bool4, 8);
                return bool4;
            }
            C0059p c0059p2 = this.f2889d;
            List list2 = (List) this.f2888c;
            accessibilityNodeInfo = this.f2887b;
            AbstractC0730a.m1569P(obj);
            c0059p = c0059p2;
            m1628B = list2;
            m4522y = obj;
        }
        if (!((C0853e) m4522y).f2769a) {
            C0752e c0752e2 = c0848a.f2735a;
            String m1620o3 = C0752e.m1620o(accessibilityNodeInfo, m1628B);
            Boolean bool5 = Boolean.FALSE;
            c1558t.f5536b = new C0853e(false, "Spotify results could not be scrolled safely.", m1620o3, false, bool5, 8);
            return bool5;
        }
        this.f2887b = null;
        this.f2888c = null;
        this.f2889d = null;
        this.f2890e = 2;
        m1760w = this.f2894i.m1760w(c0059p, "spotify", 6000L, this);
        if (m1760w == enumC1187a) {
            return enumC1187a;
        }
        c0855g = (C0855g) m1760w;
        if (!c0855g.f2786a) {
        }
    }
}
