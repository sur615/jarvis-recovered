package p034I1;

import android.util.Log;
import com.jarvis.assistant.data.model.GeminiConstants;
import com.sun.jna.Platform;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import kotlin.jvm.internal.AbstractC1547i;
import p010C1.AbstractC0087a;
import p038J1.C0373b;
import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p088Y1.AbstractC0930j;
import p092a.AbstractC0979a;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p122h1.C1465o;
import p133k2.InterfaceC1532p;
import p163s2.AbstractC2049j;
import p163s2.C2043d;
import p163s2.C2044e;
import p164t.AbstractC2059a;
import p167t2.InterfaceC2164t;

/* renamed from: I1.q */
/* loaded from: classes.dex */
public final class C0348q extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public String f1206b;

    /* renamed from: c */
    public String f1207c;

    /* renamed from: d */
    public int f1208d;

    /* renamed from: e */
    public final /* synthetic */ String f1209e;

    /* renamed from: f */
    public final /* synthetic */ C1465o f1210f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0348q(String str, C1465o c1465o, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f1209e = str;
        this.f1210f = c1465o;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        return new C0348q(this.f1209e, this.f1210f, interfaceC1170d);
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0348q) create((InterfaceC2164t) obj, (InterfaceC1170d) obj2)).invokeSuspend(C0914j.f3069a);
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0324 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x06d4  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x05e9  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x05f5  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0551  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0530 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0531  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x04c3  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0445  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0345  */
    @Override // p108d2.AbstractC1377a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        C1465o c1465o;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        C2044e m2040c;
        String str6;
        C1465o c1465o2;
        String str7;
        String str8;
        int i;
        String str9;
        C2044e m2040c2;
        String obj2;
        String str10;
        C0351t c0351t;
        String m4321e;
        String str11;
        C2044e m2040c3;
        String str12;
        String str13;
        String str14;
        int i3;
        String str15;
        String str16;
        String str17;
        C2044e m2040c4;
        String str18;
        C2044e m2040c5;
        String obj3;
        String str19;
        C0351t c0351t2;
        String m4321e2;
        String str20;
        C2044e m2040c6;
        String str21;
        C2044e m2040c7;
        String str22;
        String str23;
        String str24;
        C2044e m2040c8;
        String str25;
        String str26;
        C0348q c0348q = this;
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        int i4 = c0348q.f1208d;
        String str27 = c0348q.f1209e;
        C1465o c1465o3 = c0348q.f1210f;
        switch (i4) {
            case 0:
                AbstractC0730a.m1569P(obj);
                Locale locale = Locale.ROOT;
                AbstractC1547i.m3504d("ROOT", locale);
                AbstractC1547i.m3504d("toLowerCase(...)", str27.toLowerCase(locale));
                C2044e m2040c9 = AbstractC0979a.m2040c(AbstractC0087a.m247t("(?i).*(?:remember\\s+that|remember\\s+to|remember|yaad\\s+rakhna\\s+ki|yaad\\s+rakhna)\\s+(.+)$", "compile(...)", str27, "matcher(...)"), 0, str27);
                if (m2040c9 != null) {
                    String obj4 = AbstractC2049j.m4303h1((String) ((C2043d) m2040c9.m4274a()).get(1)).toString();
                    if (obj4.length() > 3) {
                        C0351t c0351t3 = (C0351t) c1465o3.f5393a;
                        String m4302g1 = AbstractC2049j.m4302g1(30, obj4);
                        c0348q.f1206b = obj4;
                        c0348q.f1208d = 1;
                        str3 = " is ";
                        c1465o = c1465o3;
                        str = "compile(...)";
                        str2 = "matcher(...)";
                        str4 = "MemoryManager";
                        if (c0351t3.m720c(obj4, "Notes", m4302g1, obj4, this) == enumC1187a) {
                            return enumC1187a;
                        }
                        str5 = obj4;
                        Log.i(str4, "Learned explicit fact: " + str5);
                        m2040c = AbstractC0979a.m2040c(AbstractC0087a.m247t("(?i).*\\b(?:my\\s+name\\s+is|call\\s+me|i\\s+am\\s+called|mera\\s+naam\\s+hai|mera\\s+naam)\\s+([a-zA-Z]+)(?:[.,!]|\\s+$|\\s+hai)?", str, str27, str2), 0, str27);
                        if (m2040c != null) {
                            String obj5 = AbstractC2049j.m4303h1((String) ((C2043d) m2040c.m4274a()).get(1)).toString();
                            if (obj5.length() > 0) {
                                StringBuilder sb = new StringBuilder();
                                String valueOf = String.valueOf(obj5.charAt(0));
                                AbstractC1547i.m3503c("null cannot be cast to non-null type java.lang.String", valueOf);
                                String upperCase = valueOf.toUpperCase(Locale.ROOT);
                                AbstractC1547i.m3504d("toUpperCase(...)", upperCase);
                                sb.append((Object) upperCase);
                                i = 1;
                                String substring = obj5.substring(1);
                                AbstractC1547i.m3504d("substring(...)", substring);
                                sb.append(substring);
                                obj5 = sb.toString();
                            } else {
                                i = 1;
                            }
                            String str28 = obj5;
                            if (str28.length() > i) {
                                List m1931g0 = AbstractC0930j.m1931g0("jarvis", "sir", "boss", "you", "who", "not");
                                Locale locale2 = Locale.ROOT;
                                if (!m1931g0.contains(AbstractC0087a.m244q(locale2, "ROOT", str28, locale2, "toLowerCase(...)"))) {
                                    C1465o c1465o4 = c1465o;
                                    ((C0373b) c1465o4.f5394b).m798u(str28);
                                    C0351t c0351t4 = (C0351t) c1465o4.f5393a;
                                    String concat = "User's preferred name is ".concat(str28);
                                    String str29 = str;
                                    c0348q = this;
                                    c0348q.f1206b = str28;
                                    c0348q.f1208d = 2;
                                    str7 = "substring(...)";
                                    str8 = str29;
                                    str6 = "toUpperCase(...)";
                                    c1465o2 = c1465o4;
                                    if (c0351t4.m720c(concat, "Personal", "user_name", str28, this) == enumC1187a) {
                                        return enumC1187a;
                                    }
                                    str9 = str28;
                                    Log.i(str4, "Learned user name: " + str9);
                                    m2040c2 = AbstractC0979a.m2040c(AbstractC0087a.m247t("(?i).*\\b(?:my\\s+birthday\\s+is|born\\s+on|my\\s+bday\\s+is)\\s+(?:on\\s+)?([a-zA-Z0-9\\s,]+?)(?:[.,!]|$|\\s+sir|\\s+jarvis)", str8, str27, str2), 0, str27);
                                    if (m2040c2 == null && (m2040c2 = AbstractC0979a.m2040c(AbstractC0087a.m247t("(?i).*\\b(?:mera\\s+)?(?:birthday|bday|janamdin)\\s+(?:hai\\s+)?([a-zA-Z0-9\\s]+?)(?:\\s+ko\\s+hai|\\s+ko|\\s+hai)?$", str8, str27, str2), 0, str27)) == null) {
                                        m2040c2 = AbstractC0979a.m2040c(AbstractC0087a.m247t("(?i).*\\b([a-zA-Z0-9\\s]+?)\\s+(?:ko\\s+mera\\s+birthday\\s+hai|mera\\s+birthday\\s+hai).*", str8, str27, str2), 0, str27);
                                    }
                                    if (m2040c2 != null) {
                                        String obj6 = AbstractC2049j.m4303h1((String) ((C2043d) m2040c2.m4274a()).get(1)).toString();
                                        Pattern compile = Pattern.compile("(?i)^(on|ko|hai)\\s+");
                                        AbstractC1547i.m3504d(str8, compile);
                                        AbstractC1547i.m3505e("input", obj6);
                                        String replaceAll = compile.matcher(obj6).replaceAll(GeminiConstants.RELEASE_API_KEY);
                                        AbstractC1547i.m3504d("replaceAll(...)", replaceAll);
                                        Pattern compile2 = Pattern.compile("(?i)\\s+(ko|hai|sir|jarvis|please)$");
                                        AbstractC1547i.m3504d(str8, compile2);
                                        String replaceAll2 = compile2.matcher(replaceAll).replaceAll(GeminiConstants.RELEASE_API_KEY);
                                        AbstractC1547i.m3504d("replaceAll(...)", replaceAll2);
                                        obj2 = AbstractC2049j.m4303h1(replaceAll2).toString();
                                        if (!AbstractC2049j.m4286Q0(obj2) && obj2.length() >= 3) {
                                            List m1931g02 = AbstractC0930j.m1931g0("sir", "jarvis", "today", "tomorrow", "when");
                                            Locale locale3 = Locale.ROOT;
                                            if (!m1931g02.contains(AbstractC0087a.m244q(locale3, "ROOT", obj2, locale3, "toLowerCase(...)"))) {
                                                ((C0373b) c1465o2.f5394b).f1314a.edit().putString("key_user_birthday", AbstractC2049j.m4303h1(obj2).toString()).commit();
                                                C0351t c0351t5 = (C0351t) c1465o2.f5393a;
                                                c0348q.f1206b = obj2;
                                                c0348q.f1208d = 3;
                                                if (c0351t5.m718a("birthday", c0348q) == enumC1187a) {
                                                    return enumC1187a;
                                                }
                                                str10 = obj2;
                                                c0351t = (C0351t) c1465o2.f5393a;
                                                m4321e = AbstractC2059a.m4321e("User's birthday is ", str10);
                                                c0348q.f1206b = str10;
                                                c0348q.f1208d = 4;
                                                if (c0351t.m720c(m4321e, "Personal", "user_birthday", str10, this) != enumC1187a) {
                                                    return enumC1187a;
                                                }
                                                str11 = str10;
                                                Log.i(str4, "Learned user's birthday: " + str11);
                                            }
                                        }
                                    }
                                    m2040c3 = AbstractC0979a.m2040c(AbstractC0087a.m247t("(?i).*\\b(?:i\\s+live\\s+in|i\\s+stay\\s+in|my\\s+hometown\\s+is|my\\s+city\\s+is|main\\s+rehta\\s+hoon|mera\\s+ghar\\s+hai)\\s+([a-zA-Z\\s]+?)(?:[.,!]|$|\\s+me|\\s+mein)", str8, str27, str2), 0, str27);
                                    if (m2040c3 == null) {
                                        String obj7 = AbstractC2049j.m4303h1((String) ((C2043d) m2040c3.m4274a()).get(1)).toString();
                                        if (obj7.length() > 0) {
                                            StringBuilder sb2 = new StringBuilder();
                                            String valueOf2 = String.valueOf(obj7.charAt(0));
                                            AbstractC1547i.m3503c("null cannot be cast to non-null type java.lang.String", valueOf2);
                                            String upperCase2 = valueOf2.toUpperCase(Locale.ROOT);
                                            str16 = str6;
                                            AbstractC1547i.m3504d(str16, upperCase2);
                                            sb2.append((Object) upperCase2);
                                            String substring2 = obj7.substring(1);
                                            str15 = str7;
                                            AbstractC1547i.m3504d(str15, substring2);
                                            sb2.append(substring2);
                                            obj7 = sb2.toString();
                                        } else {
                                            str15 = str7;
                                            str16 = str6;
                                        }
                                        String str30 = obj7;
                                        if (AbstractC2049j.m4286Q0(str30)) {
                                            str13 = str15;
                                            str14 = str16;
                                            str12 = "null cannot be cast to non-null type java.lang.String";
                                        } else {
                                            if (str30.length() <= 2) {
                                                str13 = str15;
                                                str14 = str16;
                                                str12 = "null cannot be cast to non-null type java.lang.String";
                                                i3 = 2;
                                                m2040c4 = AbstractC0979a.m2040c(AbstractC0087a.m247t("(?i).*\\b(?:i\\s+work\\s+as\\s+(?:a\\s+)?|i\\s+am\\s+a\\s+|my\\s+job\\s+is\\s+(?:a\\s+)?|mera\\s+kaam\\s+hai\\s+)([a-zA-Z\\s]+?)(?:[.,!]|$|\\s+engineer|\\s+developer|\\s+doctor)", str8, str27, str2), 0, str27);
                                                if (m2040c4 != null) {
                                                }
                                                m2040c5 = AbstractC0979a.m2040c(AbstractC0087a.m247t("(?i).*\\b(?:my\\s+favou?rite\\s+song\\s+is|i\\s+love\\s+the\\s+song|mera\\s+favou?rite\\s+gana\\s+hai|mera\\s+pasandida\\s+gana)\\s+([a-zA-Z0-9\\s]+?)(?:[.,!]|$|\\s+by|\\s+hai)", str8, str27, str2), 0, str27);
                                                if (m2040c5 != null) {
                                                }
                                                m2040c6 = AbstractC0979a.m2040c(AbstractC0087a.m247t("(?i).*\\b(?:my\\s+favou?rite\\s+app\\s+is|i\\s+use\\s+)([a-zA-Z0-9\\s]+?)(?:\\s+the\\s+most|\\s+app)?(?:[.,!]|$)?$", str8, str27, str2), 0, str27);
                                                if (m2040c6 != null) {
                                                }
                                                m2040c7 = AbstractC0979a.m2040c(AbstractC0087a.m247t("(?i).*\\b([a-zA-Z0-9]+)\\s+is\\s+my\\s+(brother|sister|friend|best\\s+friend|mom|dad|father|mother|cousin|boss|wife|husband)[.,!]?$", str8, str27, str2), 0, str27);
                                                if (m2040c7 == null) {
                                                }
                                                if (m2040c7 != null) {
                                                }
                                                str22 = str3;
                                                m2040c8 = AbstractC0979a.m2040c(AbstractC0087a.m247t("(?i).*\\b(?:i\\s+love\\s+|i\\s+like\\s+|my\\s+favou?rite\\s+)([a-zA-Z0-9\\s]+?)\\s+(?:is|are)\\s+([a-zA-Z0-9\\s]+?)[.,!]?$", str8, str27, str2), 0, str27);
                                                if (m2040c8 != null) {
                                                }
                                                return C0914j.f3069a;
                                            }
                                            String str31 = str15;
                                            List m1931g03 = AbstractC0930j.m1931g0("here", "there", "home", "house");
                                            Locale locale4 = Locale.ROOT;
                                            if (!m1931g03.contains(AbstractC0087a.m244q(locale4, "ROOT", str30, locale4, "toLowerCase(...)"))) {
                                                ((C0373b) c1465o2.f5394b).f1314a.edit().putString("key_user_location", AbstractC2049j.m4303h1(str30).toString()).commit();
                                                C0351t c0351t6 = (C0351t) c1465o2.f5393a;
                                                String concat2 = "User lives in ".concat(str30);
                                                c0348q.f1206b = str30;
                                                c0348q.f1208d = 5;
                                                str12 = "null cannot be cast to non-null type java.lang.String";
                                                i3 = 2;
                                                str13 = str31;
                                                str14 = str16;
                                                if (c0351t6.m720c(concat2, "Personal", "user_location", str30, this) == enumC1187a) {
                                                    return enumC1187a;
                                                }
                                                str17 = str30;
                                                Log.i(str4, "Learned user location: " + str17);
                                                m2040c4 = AbstractC0979a.m2040c(AbstractC0087a.m247t("(?i).*\\b(?:i\\s+work\\s+as\\s+(?:a\\s+)?|i\\s+am\\s+a\\s+|my\\s+job\\s+is\\s+(?:a\\s+)?|mera\\s+kaam\\s+hai\\s+)([a-zA-Z\\s]+?)(?:[.,!]|$|\\s+engineer|\\s+developer|\\s+doctor)", str8, str27, str2), 0, str27);
                                                if (m2040c4 != null) {
                                                    String obj8 = AbstractC2049j.m4303h1((String) ((C2043d) m2040c4.m4274a()).get(1)).toString();
                                                    if (!AbstractC2049j.m4286Q0(obj8) && obj8.length() > i3) {
                                                        List m1931g04 = AbstractC0930j.m1931g0("human", "person", "user", "good", "bad");
                                                        Locale locale5 = Locale.ROOT;
                                                        if (!m1931g04.contains(AbstractC0087a.m244q(locale5, "ROOT", obj8, locale5, "toLowerCase(...)"))) {
                                                            C0351t c0351t7 = (C0351t) c1465o2.f5393a;
                                                            String concat3 = "User's profession/job is ".concat(obj8);
                                                            c0348q.f1206b = obj8;
                                                            c0348q.f1208d = 6;
                                                            if (c0351t7.m720c(concat3, "Personal", "user_profession", obj8, this) == enumC1187a) {
                                                                return enumC1187a;
                                                            }
                                                            str18 = obj8;
                                                            Log.i(str4, "Learned user profession: " + str18);
                                                        }
                                                    }
                                                }
                                                m2040c5 = AbstractC0979a.m2040c(AbstractC0087a.m247t("(?i).*\\b(?:my\\s+favou?rite\\s+song\\s+is|i\\s+love\\s+the\\s+song|mera\\s+favou?rite\\s+gana\\s+hai|mera\\s+pasandida\\s+gana)\\s+([a-zA-Z0-9\\s]+?)(?:[.,!]|$|\\s+by|\\s+hai)", str8, str27, str2), 0, str27);
                                                if (m2040c5 != null) {
                                                    obj3 = AbstractC2049j.m4303h1((String) ((C2043d) m2040c5.m4274a()).get(1)).toString();
                                                    if (!AbstractC2049j.m4286Q0(obj3) && obj3.length() > i3) {
                                                        ((C0373b) c1465o2.f5394b).f1314a.edit().putString("key_favorite_song", AbstractC2049j.m4303h1(obj3).toString()).commit();
                                                        C0351t c0351t8 = (C0351t) c1465o2.f5393a;
                                                        c0348q.f1206b = obj3;
                                                        c0348q.f1208d = 7;
                                                        if (c0351t8.m718a("favorite_song", c0348q) == enumC1187a) {
                                                            return enumC1187a;
                                                        }
                                                        str19 = obj3;
                                                        c0351t2 = (C0351t) c1465o2.f5393a;
                                                        m4321e2 = AbstractC2059a.m4321e("User's favorite song is ", str19);
                                                        c0348q.f1206b = str19;
                                                        c0348q.f1208d = 8;
                                                        if (c0351t2.m720c(m4321e2, "Preferences", "favorite_song", str19, this) != enumC1187a) {
                                                            return enumC1187a;
                                                        }
                                                        str20 = str19;
                                                        Log.i(str4, "Learned user's favorite song: " + str20);
                                                    }
                                                }
                                                m2040c6 = AbstractC0979a.m2040c(AbstractC0087a.m247t("(?i).*\\b(?:my\\s+favou?rite\\s+app\\s+is|i\\s+use\\s+)([a-zA-Z0-9\\s]+?)(?:\\s+the\\s+most|\\s+app)?(?:[.,!]|$)?$", str8, str27, str2), 0, str27);
                                                if (m2040c6 != null) {
                                                    String obj9 = AbstractC2049j.m4303h1((String) ((C2043d) m2040c6.m4274a()).get(1)).toString();
                                                    if (!AbstractC2049j.m4286Q0(obj9) && obj9.length() > i3) {
                                                        List m1931g05 = AbstractC0930j.m1931g0("this", "phone", "internet", "device");
                                                        Locale locale6 = Locale.ROOT;
                                                        if (!m1931g05.contains(AbstractC0087a.m244q(locale6, "ROOT", obj9, locale6, "toLowerCase(...)"))) {
                                                            ((C0373b) c1465o2.f5394b).f1314a.edit().putString("key_favorite_app", AbstractC2049j.m4303h1(obj9).toString()).commit();
                                                            C0351t c0351t9 = (C0351t) c1465o2.f5393a;
                                                            String concat4 = "User's favorite app is ".concat(obj9);
                                                            c0348q.f1206b = obj9;
                                                            c0348q.f1208d = 9;
                                                            if (c0351t9.m720c(concat4, "Preferences", "favorite_app", obj9, this) == enumC1187a) {
                                                                return enumC1187a;
                                                            }
                                                            str21 = obj9;
                                                            Log.i(str4, "Learned user's favorite app: " + str21);
                                                        }
                                                    }
                                                }
                                                m2040c7 = AbstractC0979a.m2040c(AbstractC0087a.m247t("(?i).*\\b([a-zA-Z0-9]+)\\s+is\\s+my\\s+(brother|sister|friend|best\\s+friend|mom|dad|father|mother|cousin|boss|wife|husband)[.,!]?$", str8, str27, str2), 0, str27);
                                                if (m2040c7 == null) {
                                                    m2040c7 = AbstractC0979a.m2040c(AbstractC0087a.m247t("(?i).*\\b([a-zA-Z0-9]+)\\s+mera\\s+(bhai|dost|yaar|papa|mummy)[.,!]?$", str8, str27, str2), 0, str27);
                                                }
                                                if (m2040c7 != null) {
                                                    String obj10 = AbstractC2049j.m4303h1((String) ((C2043d) m2040c7.m4274a()).get(1)).toString();
                                                    if (obj10.length() > 0) {
                                                        StringBuilder sb3 = new StringBuilder();
                                                        String valueOf3 = String.valueOf(obj10.charAt(0));
                                                        AbstractC1547i.m3503c(str12, valueOf3);
                                                        String upperCase3 = valueOf3.toUpperCase(Locale.ROOT);
                                                        AbstractC1547i.m3504d(str14, upperCase3);
                                                        sb3.append((Object) upperCase3);
                                                        String substring3 = obj10.substring(1);
                                                        AbstractC1547i.m3504d(str13, substring3);
                                                        sb3.append(substring3);
                                                        obj10 = sb3.toString();
                                                    }
                                                    String str32 = obj10;
                                                    String obj11 = AbstractC2049j.m4303h1((String) ((C2043d) m2040c7.m4274a()).get(i3)).toString();
                                                    if (!AbstractC2049j.m4286Q0(str32) && str32.length() > 1) {
                                                        List m1931g06 = AbstractC0930j.m1931g0("who", "he", "she", "this", "that", "it");
                                                        Locale locale7 = Locale.ROOT;
                                                        if (!m1931g06.contains(AbstractC0087a.m244q(locale7, "ROOT", str32, locale7, "toLowerCase(...)"))) {
                                                            C0351t c0351t10 = (C0351t) c1465o2.f5393a;
                                                            String m4318b = AbstractC2059a.m4318b(str32, " is user's ", obj11);
                                                            String concat5 = "relation_".concat(str32);
                                                            c0348q.f1206b = str32;
                                                            c0348q.f1207c = obj11;
                                                            c0348q.f1208d = 10;
                                                            str23 = str32;
                                                            if (c0351t10.m720c(m4318b, "Contacts", concat5, obj11, this) == enumC1187a) {
                                                                return enumC1187a;
                                                            }
                                                            str24 = obj11;
                                                            StringBuilder sb4 = new StringBuilder("Learned personal relationship: ");
                                                            sb4.append(str23);
                                                            str22 = str3;
                                                            sb4.append(str22);
                                                            sb4.append(str24);
                                                            Log.i(str4, sb4.toString());
                                                            m2040c8 = AbstractC0979a.m2040c(AbstractC0087a.m247t("(?i).*\\b(?:i\\s+love\\s+|i\\s+like\\s+|my\\s+favou?rite\\s+)([a-zA-Z0-9\\s]+?)\\s+(?:is|are)\\s+([a-zA-Z0-9\\s]+?)[.,!]?$", str8, str27, str2), 0, str27);
                                                            if (m2040c8 != null) {
                                                                String obj12 = AbstractC2049j.m4303h1((String) ((C2043d) m2040c8.m4274a()).get(1)).toString();
                                                                String obj13 = AbstractC2049j.m4303h1((String) ((C2043d) m2040c8.m4274a()).get(i3)).toString();
                                                                if (!AbstractC2049j.m4286Q0(obj12) && !AbstractC2049j.m4286Q0(obj13) && obj12.length() < 25 && obj13.length() < 40) {
                                                                    C0351t c0351t11 = (C0351t) c1465o2.f5393a;
                                                                    String str33 = "User's favorite " + obj12 + str22 + obj13;
                                                                    String concat6 = "pref_".concat(AbstractC2049j.m4302g1(20, obj12));
                                                                    c0348q.f1206b = obj12;
                                                                    c0348q.f1207c = obj13;
                                                                    c0348q.f1208d = 11;
                                                                    if (c0351t11.m720c(str33, "Preferences", concat6, obj13, this) == enumC1187a) {
                                                                        return enumC1187a;
                                                                    }
                                                                    str25 = obj12;
                                                                    str26 = obj13;
                                                                    Log.i(str4, "Learned general preference: " + str25 + " -> " + str26);
                                                                }
                                                            }
                                                            return C0914j.f3069a;
                                                        }
                                                    }
                                                }
                                                str22 = str3;
                                                m2040c8 = AbstractC0979a.m2040c(AbstractC0087a.m247t("(?i).*\\b(?:i\\s+love\\s+|i\\s+like\\s+|my\\s+favou?rite\\s+)([a-zA-Z0-9\\s]+?)\\s+(?:is|are)\\s+([a-zA-Z0-9\\s]+?)[.,!]?$", str8, str27, str2), 0, str27);
                                                if (m2040c8 != null) {
                                                }
                                                return C0914j.f3069a;
                                            }
                                            str14 = str16;
                                            str12 = "null cannot be cast to non-null type java.lang.String";
                                            str13 = str31;
                                        }
                                    } else {
                                        str12 = "null cannot be cast to non-null type java.lang.String";
                                        str13 = str7;
                                        str14 = str6;
                                    }
                                    i3 = 2;
                                    m2040c4 = AbstractC0979a.m2040c(AbstractC0087a.m247t("(?i).*\\b(?:i\\s+work\\s+as\\s+(?:a\\s+)?|i\\s+am\\s+a\\s+|my\\s+job\\s+is\\s+(?:a\\s+)?|mera\\s+kaam\\s+hai\\s+)([a-zA-Z\\s]+?)(?:[.,!]|$|\\s+engineer|\\s+developer|\\s+doctor)", str8, str27, str2), 0, str27);
                                    if (m2040c4 != null) {
                                    }
                                    m2040c5 = AbstractC0979a.m2040c(AbstractC0087a.m247t("(?i).*\\b(?:my\\s+favou?rite\\s+song\\s+is|i\\s+love\\s+the\\s+song|mera\\s+favou?rite\\s+gana\\s+hai|mera\\s+pasandida\\s+gana)\\s+([a-zA-Z0-9\\s]+?)(?:[.,!]|$|\\s+by|\\s+hai)", str8, str27, str2), 0, str27);
                                    if (m2040c5 != null) {
                                    }
                                    m2040c6 = AbstractC0979a.m2040c(AbstractC0087a.m247t("(?i).*\\b(?:my\\s+favou?rite\\s+app\\s+is|i\\s+use\\s+)([a-zA-Z0-9\\s]+?)(?:\\s+the\\s+most|\\s+app)?(?:[.,!]|$)?$", str8, str27, str2), 0, str27);
                                    if (m2040c6 != null) {
                                    }
                                    m2040c7 = AbstractC0979a.m2040c(AbstractC0087a.m247t("(?i).*\\b([a-zA-Z0-9]+)\\s+is\\s+my\\s+(brother|sister|friend|best\\s+friend|mom|dad|father|mother|cousin|boss|wife|husband)[.,!]?$", str8, str27, str2), 0, str27);
                                    if (m2040c7 == null) {
                                    }
                                    if (m2040c7 != null) {
                                    }
                                    str22 = str3;
                                    m2040c8 = AbstractC0979a.m2040c(AbstractC0087a.m247t("(?i).*\\b(?:i\\s+love\\s+|i\\s+like\\s+|my\\s+favou?rite\\s+)([a-zA-Z0-9\\s]+?)\\s+(?:is|are)\\s+([a-zA-Z0-9\\s]+?)[.,!]?$", str8, str27, str2), 0, str27);
                                    if (m2040c8 != null) {
                                    }
                                    return C0914j.f3069a;
                                }
                            }
                        }
                        str6 = "toUpperCase(...)";
                        c1465o2 = c1465o;
                        str7 = "substring(...)";
                        str8 = str;
                        c0348q = this;
                        m2040c2 = AbstractC0979a.m2040c(AbstractC0087a.m247t("(?i).*\\b(?:my\\s+birthday\\s+is|born\\s+on|my\\s+bday\\s+is)\\s+(?:on\\s+)?([a-zA-Z0-9\\s,]+?)(?:[.,!]|$|\\s+sir|\\s+jarvis)", str8, str27, str2), 0, str27);
                        if (m2040c2 == null) {
                            m2040c2 = AbstractC0979a.m2040c(AbstractC0087a.m247t("(?i).*\\b([a-zA-Z0-9\\s]+?)\\s+(?:ko\\s+mera\\s+birthday\\s+hai|mera\\s+birthday\\s+hai).*", str8, str27, str2), 0, str27);
                        }
                        if (m2040c2 != null) {
                        }
                        m2040c3 = AbstractC0979a.m2040c(AbstractC0087a.m247t("(?i).*\\b(?:i\\s+live\\s+in|i\\s+stay\\s+in|my\\s+hometown\\s+is|my\\s+city\\s+is|main\\s+rehta\\s+hoon|mera\\s+ghar\\s+hai)\\s+([a-zA-Z\\s]+?)(?:[.,!]|$|\\s+me|\\s+mein)", str8, str27, str2), 0, str27);
                        if (m2040c3 == null) {
                        }
                        i3 = 2;
                        m2040c4 = AbstractC0979a.m2040c(AbstractC0087a.m247t("(?i).*\\b(?:i\\s+work\\s+as\\s+(?:a\\s+)?|i\\s+am\\s+a\\s+|my\\s+job\\s+is\\s+(?:a\\s+)?|mera\\s+kaam\\s+hai\\s+)([a-zA-Z\\s]+?)(?:[.,!]|$|\\s+engineer|\\s+developer|\\s+doctor)", str8, str27, str2), 0, str27);
                        if (m2040c4 != null) {
                        }
                        m2040c5 = AbstractC0979a.m2040c(AbstractC0087a.m247t("(?i).*\\b(?:my\\s+favou?rite\\s+song\\s+is|i\\s+love\\s+the\\s+song|mera\\s+favou?rite\\s+gana\\s+hai|mera\\s+pasandida\\s+gana)\\s+([a-zA-Z0-9\\s]+?)(?:[.,!]|$|\\s+by|\\s+hai)", str8, str27, str2), 0, str27);
                        if (m2040c5 != null) {
                        }
                        m2040c6 = AbstractC0979a.m2040c(AbstractC0087a.m247t("(?i).*\\b(?:my\\s+favou?rite\\s+app\\s+is|i\\s+use\\s+)([a-zA-Z0-9\\s]+?)(?:\\s+the\\s+most|\\s+app)?(?:[.,!]|$)?$", str8, str27, str2), 0, str27);
                        if (m2040c6 != null) {
                        }
                        m2040c7 = AbstractC0979a.m2040c(AbstractC0087a.m247t("(?i).*\\b([a-zA-Z0-9]+)\\s+is\\s+my\\s+(brother|sister|friend|best\\s+friend|mom|dad|father|mother|cousin|boss|wife|husband)[.,!]?$", str8, str27, str2), 0, str27);
                        if (m2040c7 == null) {
                        }
                        if (m2040c7 != null) {
                        }
                        str22 = str3;
                        m2040c8 = AbstractC0979a.m2040c(AbstractC0087a.m247t("(?i).*\\b(?:i\\s+love\\s+|i\\s+like\\s+|my\\s+favou?rite\\s+)([a-zA-Z0-9\\s]+?)\\s+(?:is|are)\\s+([a-zA-Z0-9\\s]+?)[.,!]?$", str8, str27, str2), 0, str27);
                        if (m2040c8 != null) {
                        }
                        return C0914j.f3069a;
                    }
                }
                c1465o = c1465o3;
                str = "compile(...)";
                str2 = "matcher(...)";
                str3 = " is ";
                str4 = "MemoryManager";
                m2040c = AbstractC0979a.m2040c(AbstractC0087a.m247t("(?i).*\\b(?:my\\s+name\\s+is|call\\s+me|i\\s+am\\s+called|mera\\s+naam\\s+hai|mera\\s+naam)\\s+([a-zA-Z]+)(?:[.,!]|\\s+$|\\s+hai)?", str, str27, str2), 0, str27);
                if (m2040c != null) {
                }
                str6 = "toUpperCase(...)";
                c1465o2 = c1465o;
                str7 = "substring(...)";
                str8 = str;
                c0348q = this;
                m2040c2 = AbstractC0979a.m2040c(AbstractC0087a.m247t("(?i).*\\b(?:my\\s+birthday\\s+is|born\\s+on|my\\s+bday\\s+is)\\s+(?:on\\s+)?([a-zA-Z0-9\\s,]+?)(?:[.,!]|$|\\s+sir|\\s+jarvis)", str8, str27, str2), 0, str27);
                if (m2040c2 == null) {
                }
                if (m2040c2 != null) {
                }
                m2040c3 = AbstractC0979a.m2040c(AbstractC0087a.m247t("(?i).*\\b(?:i\\s+live\\s+in|i\\s+stay\\s+in|my\\s+hometown\\s+is|my\\s+city\\s+is|main\\s+rehta\\s+hoon|mera\\s+ghar\\s+hai)\\s+([a-zA-Z\\s]+?)(?:[.,!]|$|\\s+me|\\s+mein)", str8, str27, str2), 0, str27);
                if (m2040c3 == null) {
                }
                i3 = 2;
                m2040c4 = AbstractC0979a.m2040c(AbstractC0087a.m247t("(?i).*\\b(?:i\\s+work\\s+as\\s+(?:a\\s+)?|i\\s+am\\s+a\\s+|my\\s+job\\s+is\\s+(?:a\\s+)?|mera\\s+kaam\\s+hai\\s+)([a-zA-Z\\s]+?)(?:[.,!]|$|\\s+engineer|\\s+developer|\\s+doctor)", str8, str27, str2), 0, str27);
                if (m2040c4 != null) {
                }
                m2040c5 = AbstractC0979a.m2040c(AbstractC0087a.m247t("(?i).*\\b(?:my\\s+favou?rite\\s+song\\s+is|i\\s+love\\s+the\\s+song|mera\\s+favou?rite\\s+gana\\s+hai|mera\\s+pasandida\\s+gana)\\s+([a-zA-Z0-9\\s]+?)(?:[.,!]|$|\\s+by|\\s+hai)", str8, str27, str2), 0, str27);
                if (m2040c5 != null) {
                }
                m2040c6 = AbstractC0979a.m2040c(AbstractC0087a.m247t("(?i).*\\b(?:my\\s+favou?rite\\s+app\\s+is|i\\s+use\\s+)([a-zA-Z0-9\\s]+?)(?:\\s+the\\s+most|\\s+app)?(?:[.,!]|$)?$", str8, str27, str2), 0, str27);
                if (m2040c6 != null) {
                }
                m2040c7 = AbstractC0979a.m2040c(AbstractC0087a.m247t("(?i).*\\b([a-zA-Z0-9]+)\\s+is\\s+my\\s+(brother|sister|friend|best\\s+friend|mom|dad|father|mother|cousin|boss|wife|husband)[.,!]?$", str8, str27, str2), 0, str27);
                if (m2040c7 == null) {
                }
                if (m2040c7 != null) {
                }
                str22 = str3;
                m2040c8 = AbstractC0979a.m2040c(AbstractC0087a.m247t("(?i).*\\b(?:i\\s+love\\s+|i\\s+like\\s+|my\\s+favou?rite\\s+)([a-zA-Z0-9\\s]+?)\\s+(?:is|are)\\s+([a-zA-Z0-9\\s]+?)[.,!]?$", str8, str27, str2), 0, str27);
                if (m2040c8 != null) {
                }
                return C0914j.f3069a;
            case 1:
                str5 = c0348q.f1206b;
                AbstractC0730a.m1569P(obj);
                c1465o = c1465o3;
                str = "compile(...)";
                str2 = "matcher(...)";
                str3 = " is ";
                str4 = "MemoryManager";
                Log.i(str4, "Learned explicit fact: " + str5);
                m2040c = AbstractC0979a.m2040c(AbstractC0087a.m247t("(?i).*\\b(?:my\\s+name\\s+is|call\\s+me|i\\s+am\\s+called|mera\\s+naam\\s+hai|mera\\s+naam)\\s+([a-zA-Z]+)(?:[.,!]|\\s+$|\\s+hai)?", str, str27, str2), 0, str27);
                if (m2040c != null) {
                }
                str6 = "toUpperCase(...)";
                c1465o2 = c1465o;
                str7 = "substring(...)";
                str8 = str;
                c0348q = this;
                m2040c2 = AbstractC0979a.m2040c(AbstractC0087a.m247t("(?i).*\\b(?:my\\s+birthday\\s+is|born\\s+on|my\\s+bday\\s+is)\\s+(?:on\\s+)?([a-zA-Z0-9\\s,]+?)(?:[.,!]|$|\\s+sir|\\s+jarvis)", str8, str27, str2), 0, str27);
                if (m2040c2 == null) {
                }
                if (m2040c2 != null) {
                }
                m2040c3 = AbstractC0979a.m2040c(AbstractC0087a.m247t("(?i).*\\b(?:i\\s+live\\s+in|i\\s+stay\\s+in|my\\s+hometown\\s+is|my\\s+city\\s+is|main\\s+rehta\\s+hoon|mera\\s+ghar\\s+hai)\\s+([a-zA-Z\\s]+?)(?:[.,!]|$|\\s+me|\\s+mein)", str8, str27, str2), 0, str27);
                if (m2040c3 == null) {
                }
                i3 = 2;
                m2040c4 = AbstractC0979a.m2040c(AbstractC0087a.m247t("(?i).*\\b(?:i\\s+work\\s+as\\s+(?:a\\s+)?|i\\s+am\\s+a\\s+|my\\s+job\\s+is\\s+(?:a\\s+)?|mera\\s+kaam\\s+hai\\s+)([a-zA-Z\\s]+?)(?:[.,!]|$|\\s+engineer|\\s+developer|\\s+doctor)", str8, str27, str2), 0, str27);
                if (m2040c4 != null) {
                }
                m2040c5 = AbstractC0979a.m2040c(AbstractC0087a.m247t("(?i).*\\b(?:my\\s+favou?rite\\s+song\\s+is|i\\s+love\\s+the\\s+song|mera\\s+favou?rite\\s+gana\\s+hai|mera\\s+pasandida\\s+gana)\\s+([a-zA-Z0-9\\s]+?)(?:[.,!]|$|\\s+by|\\s+hai)", str8, str27, str2), 0, str27);
                if (m2040c5 != null) {
                }
                m2040c6 = AbstractC0979a.m2040c(AbstractC0087a.m247t("(?i).*\\b(?:my\\s+favou?rite\\s+app\\s+is|i\\s+use\\s+)([a-zA-Z0-9\\s]+?)(?:\\s+the\\s+most|\\s+app)?(?:[.,!]|$)?$", str8, str27, str2), 0, str27);
                if (m2040c6 != null) {
                }
                m2040c7 = AbstractC0979a.m2040c(AbstractC0087a.m247t("(?i).*\\b([a-zA-Z0-9]+)\\s+is\\s+my\\s+(brother|sister|friend|best\\s+friend|mom|dad|father|mother|cousin|boss|wife|husband)[.,!]?$", str8, str27, str2), 0, str27);
                if (m2040c7 == null) {
                }
                if (m2040c7 != null) {
                }
                str22 = str3;
                m2040c8 = AbstractC0979a.m2040c(AbstractC0087a.m247t("(?i).*\\b(?:i\\s+love\\s+|i\\s+like\\s+|my\\s+favou?rite\\s+)([a-zA-Z0-9\\s]+?)\\s+(?:is|are)\\s+([a-zA-Z0-9\\s]+?)[.,!]?$", str8, str27, str2), 0, str27);
                if (m2040c8 != null) {
                }
                return C0914j.f3069a;
            case 2:
                str9 = c0348q.f1206b;
                AbstractC0730a.m1569P(obj);
                str2 = "matcher(...)";
                str3 = " is ";
                str7 = "substring(...)";
                str6 = "toUpperCase(...)";
                c1465o2 = c1465o3;
                str8 = "compile(...)";
                str4 = "MemoryManager";
                Log.i(str4, "Learned user name: " + str9);
                m2040c2 = AbstractC0979a.m2040c(AbstractC0087a.m247t("(?i).*\\b(?:my\\s+birthday\\s+is|born\\s+on|my\\s+bday\\s+is)\\s+(?:on\\s+)?([a-zA-Z0-9\\s,]+?)(?:[.,!]|$|\\s+sir|\\s+jarvis)", str8, str27, str2), 0, str27);
                if (m2040c2 == null) {
                }
                if (m2040c2 != null) {
                }
                m2040c3 = AbstractC0979a.m2040c(AbstractC0087a.m247t("(?i).*\\b(?:i\\s+live\\s+in|i\\s+stay\\s+in|my\\s+hometown\\s+is|my\\s+city\\s+is|main\\s+rehta\\s+hoon|mera\\s+ghar\\s+hai)\\s+([a-zA-Z\\s]+?)(?:[.,!]|$|\\s+me|\\s+mein)", str8, str27, str2), 0, str27);
                if (m2040c3 == null) {
                }
                i3 = 2;
                m2040c4 = AbstractC0979a.m2040c(AbstractC0087a.m247t("(?i).*\\b(?:i\\s+work\\s+as\\s+(?:a\\s+)?|i\\s+am\\s+a\\s+|my\\s+job\\s+is\\s+(?:a\\s+)?|mera\\s+kaam\\s+hai\\s+)([a-zA-Z\\s]+?)(?:[.,!]|$|\\s+engineer|\\s+developer|\\s+doctor)", str8, str27, str2), 0, str27);
                if (m2040c4 != null) {
                }
                m2040c5 = AbstractC0979a.m2040c(AbstractC0087a.m247t("(?i).*\\b(?:my\\s+favou?rite\\s+song\\s+is|i\\s+love\\s+the\\s+song|mera\\s+favou?rite\\s+gana\\s+hai|mera\\s+pasandida\\s+gana)\\s+([a-zA-Z0-9\\s]+?)(?:[.,!]|$|\\s+by|\\s+hai)", str8, str27, str2), 0, str27);
                if (m2040c5 != null) {
                }
                m2040c6 = AbstractC0979a.m2040c(AbstractC0087a.m247t("(?i).*\\b(?:my\\s+favou?rite\\s+app\\s+is|i\\s+use\\s+)([a-zA-Z0-9\\s]+?)(?:\\s+the\\s+most|\\s+app)?(?:[.,!]|$)?$", str8, str27, str2), 0, str27);
                if (m2040c6 != null) {
                }
                m2040c7 = AbstractC0979a.m2040c(AbstractC0087a.m247t("(?i).*\\b([a-zA-Z0-9]+)\\s+is\\s+my\\s+(brother|sister|friend|best\\s+friend|mom|dad|father|mother|cousin|boss|wife|husband)[.,!]?$", str8, str27, str2), 0, str27);
                if (m2040c7 == null) {
                }
                if (m2040c7 != null) {
                }
                str22 = str3;
                m2040c8 = AbstractC0979a.m2040c(AbstractC0087a.m247t("(?i).*\\b(?:i\\s+love\\s+|i\\s+like\\s+|my\\s+favou?rite\\s+)([a-zA-Z0-9\\s]+?)\\s+(?:is|are)\\s+([a-zA-Z0-9\\s]+?)[.,!]?$", str8, str27, str2), 0, str27);
                if (m2040c8 != null) {
                }
                return C0914j.f3069a;
            case 3:
                obj2 = c0348q.f1206b;
                AbstractC0730a.m1569P(obj);
                str2 = "matcher(...)";
                str3 = " is ";
                str7 = "substring(...)";
                str6 = "toUpperCase(...)";
                c1465o2 = c1465o3;
                str8 = "compile(...)";
                str4 = "MemoryManager";
                str10 = obj2;
                c0351t = (C0351t) c1465o2.f5393a;
                m4321e = AbstractC2059a.m4321e("User's birthday is ", str10);
                c0348q.f1206b = str10;
                c0348q.f1208d = 4;
                if (c0351t.m720c(m4321e, "Personal", "user_birthday", str10, this) != enumC1187a) {
                }
                break;
            case 4:
                str11 = c0348q.f1206b;
                AbstractC0730a.m1569P(obj);
                str2 = "matcher(...)";
                str3 = " is ";
                str7 = "substring(...)";
                str6 = "toUpperCase(...)";
                c1465o2 = c1465o3;
                str8 = "compile(...)";
                str4 = "MemoryManager";
                Log.i(str4, "Learned user's birthday: " + str11);
                m2040c3 = AbstractC0979a.m2040c(AbstractC0087a.m247t("(?i).*\\b(?:i\\s+live\\s+in|i\\s+stay\\s+in|my\\s+hometown\\s+is|my\\s+city\\s+is|main\\s+rehta\\s+hoon|mera\\s+ghar\\s+hai)\\s+([a-zA-Z\\s]+?)(?:[.,!]|$|\\s+me|\\s+mein)", str8, str27, str2), 0, str27);
                if (m2040c3 == null) {
                }
                i3 = 2;
                m2040c4 = AbstractC0979a.m2040c(AbstractC0087a.m247t("(?i).*\\b(?:i\\s+work\\s+as\\s+(?:a\\s+)?|i\\s+am\\s+a\\s+|my\\s+job\\s+is\\s+(?:a\\s+)?|mera\\s+kaam\\s+hai\\s+)([a-zA-Z\\s]+?)(?:[.,!]|$|\\s+engineer|\\s+developer|\\s+doctor)", str8, str27, str2), 0, str27);
                if (m2040c4 != null) {
                }
                m2040c5 = AbstractC0979a.m2040c(AbstractC0087a.m247t("(?i).*\\b(?:my\\s+favou?rite\\s+song\\s+is|i\\s+love\\s+the\\s+song|mera\\s+favou?rite\\s+gana\\s+hai|mera\\s+pasandida\\s+gana)\\s+([a-zA-Z0-9\\s]+?)(?:[.,!]|$|\\s+by|\\s+hai)", str8, str27, str2), 0, str27);
                if (m2040c5 != null) {
                }
                m2040c6 = AbstractC0979a.m2040c(AbstractC0087a.m247t("(?i).*\\b(?:my\\s+favou?rite\\s+app\\s+is|i\\s+use\\s+)([a-zA-Z0-9\\s]+?)(?:\\s+the\\s+most|\\s+app)?(?:[.,!]|$)?$", str8, str27, str2), 0, str27);
                if (m2040c6 != null) {
                }
                m2040c7 = AbstractC0979a.m2040c(AbstractC0087a.m247t("(?i).*\\b([a-zA-Z0-9]+)\\s+is\\s+my\\s+(brother|sister|friend|best\\s+friend|mom|dad|father|mother|cousin|boss|wife|husband)[.,!]?$", str8, str27, str2), 0, str27);
                if (m2040c7 == null) {
                }
                if (m2040c7 != null) {
                }
                str22 = str3;
                m2040c8 = AbstractC0979a.m2040c(AbstractC0087a.m247t("(?i).*\\b(?:i\\s+love\\s+|i\\s+like\\s+|my\\s+favou?rite\\s+)([a-zA-Z0-9\\s]+?)\\s+(?:is|are)\\s+([a-zA-Z0-9\\s]+?)[.,!]?$", str8, str27, str2), 0, str27);
                if (m2040c8 != null) {
                }
                return C0914j.f3069a;
            case 5:
                str17 = c0348q.f1206b;
                AbstractC0730a.m1569P(obj);
                str2 = "matcher(...)";
                str3 = " is ";
                str13 = "substring(...)";
                str14 = "toUpperCase(...)";
                str12 = "null cannot be cast to non-null type java.lang.String";
                i3 = 2;
                c1465o2 = c1465o3;
                str8 = "compile(...)";
                str4 = "MemoryManager";
                Log.i(str4, "Learned user location: " + str17);
                m2040c4 = AbstractC0979a.m2040c(AbstractC0087a.m247t("(?i).*\\b(?:i\\s+work\\s+as\\s+(?:a\\s+)?|i\\s+am\\s+a\\s+|my\\s+job\\s+is\\s+(?:a\\s+)?|mera\\s+kaam\\s+hai\\s+)([a-zA-Z\\s]+?)(?:[.,!]|$|\\s+engineer|\\s+developer|\\s+doctor)", str8, str27, str2), 0, str27);
                if (m2040c4 != null) {
                }
                m2040c5 = AbstractC0979a.m2040c(AbstractC0087a.m247t("(?i).*\\b(?:my\\s+favou?rite\\s+song\\s+is|i\\s+love\\s+the\\s+song|mera\\s+favou?rite\\s+gana\\s+hai|mera\\s+pasandida\\s+gana)\\s+([a-zA-Z0-9\\s]+?)(?:[.,!]|$|\\s+by|\\s+hai)", str8, str27, str2), 0, str27);
                if (m2040c5 != null) {
                }
                m2040c6 = AbstractC0979a.m2040c(AbstractC0087a.m247t("(?i).*\\b(?:my\\s+favou?rite\\s+app\\s+is|i\\s+use\\s+)([a-zA-Z0-9\\s]+?)(?:\\s+the\\s+most|\\s+app)?(?:[.,!]|$)?$", str8, str27, str2), 0, str27);
                if (m2040c6 != null) {
                }
                m2040c7 = AbstractC0979a.m2040c(AbstractC0087a.m247t("(?i).*\\b([a-zA-Z0-9]+)\\s+is\\s+my\\s+(brother|sister|friend|best\\s+friend|mom|dad|father|mother|cousin|boss|wife|husband)[.,!]?$", str8, str27, str2), 0, str27);
                if (m2040c7 == null) {
                }
                if (m2040c7 != null) {
                }
                str22 = str3;
                m2040c8 = AbstractC0979a.m2040c(AbstractC0087a.m247t("(?i).*\\b(?:i\\s+love\\s+|i\\s+like\\s+|my\\s+favou?rite\\s+)([a-zA-Z0-9\\s]+?)\\s+(?:is|are)\\s+([a-zA-Z0-9\\s]+?)[.,!]?$", str8, str27, str2), 0, str27);
                if (m2040c8 != null) {
                }
                return C0914j.f3069a;
            case 6:
                str18 = c0348q.f1206b;
                AbstractC0730a.m1569P(obj);
                str2 = "matcher(...)";
                str3 = " is ";
                str13 = "substring(...)";
                str14 = "toUpperCase(...)";
                str12 = "null cannot be cast to non-null type java.lang.String";
                i3 = 2;
                c1465o2 = c1465o3;
                str8 = "compile(...)";
                str4 = "MemoryManager";
                Log.i(str4, "Learned user profession: " + str18);
                m2040c5 = AbstractC0979a.m2040c(AbstractC0087a.m247t("(?i).*\\b(?:my\\s+favou?rite\\s+song\\s+is|i\\s+love\\s+the\\s+song|mera\\s+favou?rite\\s+gana\\s+hai|mera\\s+pasandida\\s+gana)\\s+([a-zA-Z0-9\\s]+?)(?:[.,!]|$|\\s+by|\\s+hai)", str8, str27, str2), 0, str27);
                if (m2040c5 != null) {
                }
                m2040c6 = AbstractC0979a.m2040c(AbstractC0087a.m247t("(?i).*\\b(?:my\\s+favou?rite\\s+app\\s+is|i\\s+use\\s+)([a-zA-Z0-9\\s]+?)(?:\\s+the\\s+most|\\s+app)?(?:[.,!]|$)?$", str8, str27, str2), 0, str27);
                if (m2040c6 != null) {
                }
                m2040c7 = AbstractC0979a.m2040c(AbstractC0087a.m247t("(?i).*\\b([a-zA-Z0-9]+)\\s+is\\s+my\\s+(brother|sister|friend|best\\s+friend|mom|dad|father|mother|cousin|boss|wife|husband)[.,!]?$", str8, str27, str2), 0, str27);
                if (m2040c7 == null) {
                }
                if (m2040c7 != null) {
                }
                str22 = str3;
                m2040c8 = AbstractC0979a.m2040c(AbstractC0087a.m247t("(?i).*\\b(?:i\\s+love\\s+|i\\s+like\\s+|my\\s+favou?rite\\s+)([a-zA-Z0-9\\s]+?)\\s+(?:is|are)\\s+([a-zA-Z0-9\\s]+?)[.,!]?$", str8, str27, str2), 0, str27);
                if (m2040c8 != null) {
                }
                return C0914j.f3069a;
            case Platform.AIX /* 7 */:
                obj3 = c0348q.f1206b;
                AbstractC0730a.m1569P(obj);
                str2 = "matcher(...)";
                str3 = " is ";
                str13 = "substring(...)";
                str14 = "toUpperCase(...)";
                str12 = "null cannot be cast to non-null type java.lang.String";
                i3 = 2;
                c1465o2 = c1465o3;
                str8 = "compile(...)";
                str4 = "MemoryManager";
                str19 = obj3;
                c0351t2 = (C0351t) c1465o2.f5393a;
                m4321e2 = AbstractC2059a.m4321e("User's favorite song is ", str19);
                c0348q.f1206b = str19;
                c0348q.f1208d = 8;
                if (c0351t2.m720c(m4321e2, "Preferences", "favorite_song", str19, this) != enumC1187a) {
                }
                break;
            case Platform.ANDROID /* 8 */:
                str20 = c0348q.f1206b;
                AbstractC0730a.m1569P(obj);
                str2 = "matcher(...)";
                str3 = " is ";
                str13 = "substring(...)";
                str14 = "toUpperCase(...)";
                str12 = "null cannot be cast to non-null type java.lang.String";
                i3 = 2;
                c1465o2 = c1465o3;
                str8 = "compile(...)";
                str4 = "MemoryManager";
                Log.i(str4, "Learned user's favorite song: " + str20);
                m2040c6 = AbstractC0979a.m2040c(AbstractC0087a.m247t("(?i).*\\b(?:my\\s+favou?rite\\s+app\\s+is|i\\s+use\\s+)([a-zA-Z0-9\\s]+?)(?:\\s+the\\s+most|\\s+app)?(?:[.,!]|$)?$", str8, str27, str2), 0, str27);
                if (m2040c6 != null) {
                }
                m2040c7 = AbstractC0979a.m2040c(AbstractC0087a.m247t("(?i).*\\b([a-zA-Z0-9]+)\\s+is\\s+my\\s+(brother|sister|friend|best\\s+friend|mom|dad|father|mother|cousin|boss|wife|husband)[.,!]?$", str8, str27, str2), 0, str27);
                if (m2040c7 == null) {
                }
                if (m2040c7 != null) {
                }
                str22 = str3;
                m2040c8 = AbstractC0979a.m2040c(AbstractC0087a.m247t("(?i).*\\b(?:i\\s+love\\s+|i\\s+like\\s+|my\\s+favou?rite\\s+)([a-zA-Z0-9\\s]+?)\\s+(?:is|are)\\s+([a-zA-Z0-9\\s]+?)[.,!]?$", str8, str27, str2), 0, str27);
                if (m2040c8 != null) {
                }
                return C0914j.f3069a;
            case Platform.GNU /* 9 */:
                str21 = c0348q.f1206b;
                AbstractC0730a.m1569P(obj);
                str2 = "matcher(...)";
                str3 = " is ";
                str13 = "substring(...)";
                str14 = "toUpperCase(...)";
                str12 = "null cannot be cast to non-null type java.lang.String";
                i3 = 2;
                c1465o2 = c1465o3;
                str8 = "compile(...)";
                str4 = "MemoryManager";
                Log.i(str4, "Learned user's favorite app: " + str21);
                m2040c7 = AbstractC0979a.m2040c(AbstractC0087a.m247t("(?i).*\\b([a-zA-Z0-9]+)\\s+is\\s+my\\s+(brother|sister|friend|best\\s+friend|mom|dad|father|mother|cousin|boss|wife|husband)[.,!]?$", str8, str27, str2), 0, str27);
                if (m2040c7 == null) {
                }
                if (m2040c7 != null) {
                }
                str22 = str3;
                m2040c8 = AbstractC0979a.m2040c(AbstractC0087a.m247t("(?i).*\\b(?:i\\s+love\\s+|i\\s+like\\s+|my\\s+favou?rite\\s+)([a-zA-Z0-9\\s]+?)\\s+(?:is|are)\\s+([a-zA-Z0-9\\s]+?)[.,!]?$", str8, str27, str2), 0, str27);
                if (m2040c8 != null) {
                }
                return C0914j.f3069a;
            case 10:
                str24 = c0348q.f1207c;
                String str34 = c0348q.f1206b;
                AbstractC0730a.m1569P(obj);
                c1465o2 = c1465o3;
                str2 = "matcher(...)";
                str3 = " is ";
                str23 = str34;
                i3 = 2;
                str8 = "compile(...)";
                str4 = "MemoryManager";
                StringBuilder sb42 = new StringBuilder("Learned personal relationship: ");
                sb42.append(str23);
                str22 = str3;
                sb42.append(str22);
                sb42.append(str24);
                Log.i(str4, sb42.toString());
                m2040c8 = AbstractC0979a.m2040c(AbstractC0087a.m247t("(?i).*\\b(?:i\\s+love\\s+|i\\s+like\\s+|my\\s+favou?rite\\s+)([a-zA-Z0-9\\s]+?)\\s+(?:is|are)\\s+([a-zA-Z0-9\\s]+?)[.,!]?$", str8, str27, str2), 0, str27);
                if (m2040c8 != null) {
                }
                return C0914j.f3069a;
            case Platform.NETBSD /* 11 */:
                str26 = c0348q.f1207c;
                str25 = c0348q.f1206b;
                AbstractC0730a.m1569P(obj);
                str4 = "MemoryManager";
                Log.i(str4, "Learned general preference: " + str25 + " -> " + str26);
                return C0914j.f3069a;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
