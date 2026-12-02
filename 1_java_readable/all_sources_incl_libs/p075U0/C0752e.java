package p075U0;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Build;
import android.text.Editable;
import android.text.Selection;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.jarvis.assistant.automation.accessibility.JarvisAccessibilityService;
import com.jarvis.assistant.data.model.GeminiConstants;
import com.sun.jna.Platform;
import java.io.ByteArrayOutputStream;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.AbstractC1547i;
import kotlin.jvm.internal.C1557s;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;
import p002A1.C0007d;
import p002A1.C0008e;
import p002A1.C0010g;
import p002A1.C0011h;
import p002A1.RunnableC0006c;
import p006B1.C0044a;
import p010C1.AbstractC0087a;
import p011C2.EnumC0134u;
import p015D2.AbstractC0170c;
import p021F0.C0219d;
import p040K2.AbstractC0407d;
import p051O.AbstractC0485e;
import p055P.C0569t;
import p062Q2.AbstractC0680b;
import p062Q2.C0686h;
import p062Q2.C0689k;
import p066R2.AbstractC0724b;
import p070S2.AbstractC0730a;
import p082W1.C0848A;
import p082W1.C0852d;
import p082W1.C0854f;
import p085X1.C0908d;
import p088Y1.AbstractC0928h;
import p088Y1.AbstractC0929i;
import p088Y1.AbstractC0930j;
import p088Y1.AbstractC0931k;
import p088Y1.C0936p;
import p088Y1.C0938r;
import p089Z.C0966x;
import p092a.AbstractC0979a;
import p097b0.C1133b;
import p103c2.EnumC1187a;
import p108d2.AbstractC1379c;
import p126i2.C1495g;
import p127j0.InterfaceC1502e;
import p160r2.AbstractC2005i;
import p163s2.AbstractC2040a;
import p163s2.AbstractC2049j;
import p163s2.AbstractC2057r;
import p163s2.EnumC2048i;
import p164t.AbstractC2059a;
import p167t2.AbstractC2168v;
import p188z0.AbstractC2397a;

/* renamed from: U0.e */
/* loaded from: classes.dex */
public class C0752e implements InterfaceC1502e {

    /* renamed from: b */
    public static C0752e f2462b;

    public C0752e() {
    }

    /* renamed from: A */
    public static C0689k m1605A(byte[] bArr) {
        C0689k c0689k = C0689k.f2307e;
        int length = bArr.length;
        AbstractC0680b.m1450d(bArr.length, 0, length);
        return new C0689k(AbstractC0928h.m1902X(0, length, bArr));
    }

    /* renamed from: C */
    public static final void m1606C(C0752e c0752e, ArrayList arrayList, C1557s c1557s, AccessibilityNodeInfo accessibilityNodeInfo) {
        String str;
        boolean z2;
        boolean z3;
        String obj;
        String obj2;
        String obj3;
        String obj4;
        Rect rect = new Rect();
        accessibilityNodeInfo.getBoundsInScreen(rect);
        CharSequence text = accessibilityNodeInfo.getText();
        if (text == null || (obj4 = text.toString()) == null || (str = AbstractC2049j.m4303h1(obj4).toString()) == null) {
            str = GeminiConstants.RELEASE_API_KEY;
        }
        CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
        String str2 = (contentDescription == null || (obj2 = contentDescription.toString()) == null || (obj3 = AbstractC2049j.m4303h1(obj2).toString()) == null) ? GeminiConstants.RELEASE_API_KEY : obj3;
        CharSequence className = accessibilityNodeInfo.getClassName();
        String str3 = (className == null || (obj = className.toString()) == null) ? GeminiConstants.RELEASE_API_KEY : obj;
        String viewIdResourceName = accessibilityNodeInfo.getViewIdResourceName();
        String str4 = viewIdResourceName == null ? GeminiConstants.RELEASE_API_KEY : viewIdResourceName;
        AccessibilityNodeInfo parent = accessibilityNodeInfo.getParent();
        for (int i = 0; parent != null && i < 3; i++) {
            if (parent.isClickable()) {
                z2 = true;
                break;
            }
            parent = parent.getParent();
        }
        z2 = false;
        boolean z4 = accessibilityNodeInfo.isClickable() || z2;
        boolean isCheckable = accessibilityNodeInfo.isCheckable();
        List<AccessibilityNodeInfo.AccessibilityAction> actionList = accessibilityNodeInfo.getActionList();
        AbstractC1547i.m3504d("getActionList(...)", actionList);
        if (!actionList.isEmpty()) {
            for (AccessibilityNodeInfo.AccessibilityAction accessibilityAction : actionList) {
                if (accessibilityAction.getId() == 2097152 || accessibilityAction.getId() == 32768) {
                    z3 = true;
                    break;
                }
            }
        }
        z3 = false;
        boolean z5 = accessibilityNodeInfo.isEditable() || AbstractC2049j.m4276G0(str3, "EditText", true) || z3;
        boolean isScrollable = accessibilityNodeInfo.isScrollable();
        if (AbstractC2049j.m4286Q0(str) && AbstractC2049j.m4286Q0(str2) && accessibilityNodeInfo.getChildCount() > 0 && z4) {
            c0752e.getClass();
            List m1612f = m1612f(accessibilityNodeInfo, 0);
            if (!m1612f.isEmpty()) {
                str = AbstractC0929i.m1923u0(m1612f, " • ", null, null, null, 62);
            }
        }
        String str5 = str;
        if (rect.width() > 5 && rect.height() > 5 && (z4 || isCheckable || z5 || isScrollable || !AbstractC2049j.m4286Q0(str5) || !AbstractC2049j.m4286Q0(str2))) {
            int i3 = c1557s.f5535b;
            c1557s.f5535b = i3 + 1;
            arrayList.add(new C0854f(i3, str5, str2, str3, str4, rect, z4, isCheckable, accessibilityNodeInfo.isChecked(), z5, isScrollable));
        }
        int childCount = accessibilityNodeInfo.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            AccessibilityNodeInfo child = accessibilityNodeInfo.getChild(i4);
            if (child != null) {
                m1606C(c0752e, arrayList, c1557s, child);
            }
        }
    }

    /* renamed from: D */
    public static void m1607D(boolean z2) {
        JarvisAccessibilityService jarvisAccessibilityService = JarvisAccessibilityService.f4598y;
        if (jarvisAccessibilityService != null) {
            jarvisAccessibilityService.f4605g = true;
            jarvisAccessibilityService.f4606h = z2;
            jarvisAccessibilityService.f4607i = System.currentTimeMillis();
            jarvisAccessibilityService.f4608j = 0;
            Log.i("JarvisAccessibility", "Armed for WhatsApp auto-call (video=" + z2 + ")");
            jarvisAccessibilityService.f4600b.postDelayed(new RunnableC0006c(jarvisAccessibilityService, 0), 700L);
        }
    }

    /* renamed from: E */
    public static void m1608E(boolean z2) {
        JarvisAccessibilityService jarvisAccessibilityService = JarvisAccessibilityService.f4598y;
        if (jarvisAccessibilityService != null) {
            jarvisAccessibilityService.f4615q = true;
            jarvisAccessibilityService.f4616r = z2;
            jarvisAccessibilityService.f4617s = System.currentTimeMillis();
            jarvisAccessibilityService.f4618t = 0;
            Log.i("JarvisAccessibility", "Armed for WhatsApp delete message (forEveryone=" + z2 + ")");
            jarvisAccessibilityService.f4600b.postDelayed(new RunnableC0006c(jarvisAccessibilityService, 6), 900L);
        }
    }

    /* renamed from: F */
    public static void m1609F(String str) {
        JarvisAccessibilityService jarvisAccessibilityService = JarvisAccessibilityService.f4598y;
        if (jarvisAccessibilityService != null) {
            jarvisAccessibilityService.f4601c = true;
            jarvisAccessibilityService.f4602d = str;
            jarvisAccessibilityService.f4603e = System.currentTimeMillis();
            jarvisAccessibilityService.f4604f = 0;
            boolean z2 = str == null || AbstractC2049j.m4286Q0(str);
            StringBuilder sb = new StringBuilder("Armed for WhatsApp auto-send (has text=");
            sb.append(!z2);
            sb.append(")");
            Log.i("JarvisAccessibility", sb.toString());
            jarvisAccessibilityService.f4600b.postDelayed(new RunnableC0006c(jarvisAccessibilityService, 1), 600L);
        }
    }

    /* renamed from: a */
    public static final String m1610a(byte[] bArr, byte[][] bArr2, int i) {
        int i3;
        boolean z2;
        int i4;
        int i5;
        int i6 = -1;
        byte[] bArr3 = PublicSuffixDatabase.f6532e;
        int length = bArr.length;
        int i7 = 0;
        while (i7 < length) {
            int i8 = (i7 + length) / 2;
            while (i8 > i6 && bArr[i8] != 10) {
                i8 += i6;
            }
            int i9 = i8 + 1;
            int i10 = 1;
            while (true) {
                i3 = i9 + i10;
                if (bArr[i3] == 10) {
                    break;
                }
                i10++;
            }
            int i11 = i3 - i9;
            int i12 = i;
            boolean z3 = false;
            int i13 = 0;
            int i14 = 0;
            while (true) {
                if (z3) {
                    i4 = 46;
                    z2 = false;
                } else {
                    byte b3 = bArr2[i12][i13];
                    byte[] bArr4 = AbstractC0170c.f640a;
                    int i15 = b3 & 255;
                    z2 = z3;
                    i4 = i15;
                }
                byte b4 = bArr[i9 + i14];
                byte[] bArr5 = AbstractC0170c.f640a;
                i5 = i4 - (b4 & 255);
                if (i5 != 0) {
                    break;
                }
                i14++;
                i13++;
                if (i14 == i11) {
                    break;
                }
                if (bArr2[i12].length != i13) {
                    z3 = z2;
                } else {
                    if (i12 == bArr2.length - 1) {
                        break;
                    }
                    i12++;
                    z3 = true;
                    i13 = -1;
                }
            }
            if (i5 >= 0) {
                if (i5 <= 0) {
                    int i16 = i11 - i14;
                    int length2 = bArr2[i12].length - i13;
                    int length3 = bArr2.length;
                    for (int i17 = i12 + 1; i17 < length3; i17++) {
                        length2 += bArr2[i17].length;
                    }
                    if (length2 >= i16) {
                        if (length2 <= i16) {
                            Charset charset = StandardCharsets.UTF_8;
                            AbstractC1547i.m3504d("UTF_8", charset);
                            return new String(bArr, i9, i11, charset);
                        }
                    }
                }
                i7 = i3 + 1;
                i6 = -1;
            }
            length = i8;
            i6 = -1;
        }
        return null;
    }

    /* renamed from: b */
    public static ArrayList m1611b(List list) {
        AbstractC1547i.m3505e("protocols", list);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((EnumC0134u) obj) != EnumC0134u.f550c) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(AbstractC0931k.m1935k0(arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((EnumC0134u) it.next()).f557b);
        }
        return arrayList2;
    }

    /* renamed from: f */
    public static List m1612f(AccessibilityNodeInfo accessibilityNodeInfo, int i) {
        String obj;
        String obj2;
        String obj3;
        if (i > 3) {
            return C0938r.f3124b;
        }
        ArrayList arrayList = new ArrayList();
        int childCount = accessibilityNodeInfo.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            AccessibilityNodeInfo child = accessibilityNodeInfo.getChild(i3);
            if (child != null) {
                CharSequence text = child.getText();
                if (text == null || (obj3 = text.toString()) == null || (obj = AbstractC2049j.m4303h1(obj3).toString()) == null) {
                    CharSequence contentDescription = child.getContentDescription();
                    obj = (contentDescription == null || (obj2 = contentDescription.toString()) == null) ? GeminiConstants.RELEASE_API_KEY : AbstractC2049j.m4303h1(obj2).toString();
                }
                if (!AbstractC2049j.m4286Q0(obj) && !arrayList.contains(obj)) {
                    arrayList.add(obj);
                }
                if (child.getChildCount() > 0) {
                    arrayList.addAll(m1612f(child, i + 1));
                }
            }
        }
        return arrayList;
    }

    /* renamed from: g */
    public static byte[] m1613g(List list) {
        AbstractC1547i.m3505e("protocols", list);
        C0686h c0686h = new C0686h();
        Iterator it = m1611b(list).iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            c0686h.m1486z(str.length());
            c0686h.m1461D(str);
        }
        return c0686h.m1472l(c0686h.f2306c);
    }

    /* renamed from: i */
    public static C0752e m1614i(Context context, int i) {
        AbstractC0485e.m1092a("Cannot create a CalendarItemStyle with a styleResId of 0", i != 0);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i, AbstractC2397a.f8084o);
        Rect rect = new Rect(obtainStyledAttributes.getDimensionPixelOffset(0, 0), obtainStyledAttributes.getDimensionPixelOffset(2, 0), obtainStyledAttributes.getDimensionPixelOffset(1, 0), obtainStyledAttributes.getDimensionPixelOffset(3, 0));
        AbstractC0407d.m859B(context, obtainStyledAttributes, 4);
        AbstractC0407d.m859B(context, obtainStyledAttributes, 9);
        AbstractC0407d.m859B(context, obtainStyledAttributes, 7);
        obtainStyledAttributes.getDimensionPixelSize(8, 0);
        C0757j.m1652a(context, obtainStyledAttributes.getResourceId(5, 0), obtainStyledAttributes.getResourceId(6, 0), new C0748a(0)).m1025a();
        obtainStyledAttributes.recycle();
        C0752e c0752e = new C0752e();
        AbstractC0485e.m1094c(rect.left);
        AbstractC0485e.m1094c(rect.top);
        AbstractC0485e.m1094c(rect.right);
        AbstractC0485e.m1094c(rect.bottom);
        return c0752e;
    }

    /* renamed from: j */
    public static C0689k m1615j(String str) {
        if (str.length() % 2 != 0) {
            throw new IllegalArgumentException("Unexpected hex string: ".concat(str).toString());
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i3 = i * 2;
            bArr[i] = (byte) (AbstractC0724b.m1550a(str.charAt(i3 + 1)) + (AbstractC0724b.m1550a(str.charAt(i3)) << 4));
        }
        return new C0689k(bArr);
    }

    /* renamed from: k */
    public static C0689k m1616k(String str) {
        AbstractC1547i.m3505e("<this>", str);
        byte[] bytes = str.getBytes(AbstractC2040a.f6851a);
        AbstractC1547i.m3504d("this as java.lang.String).getBytes(charset)", bytes);
        C0689k c0689k = new C0689k(bytes);
        c0689k.f2310d = str;
        return c0689k;
    }

    /* renamed from: l */
    public static C0908d m1617l(AccessibilityNodeInfo accessibilityNodeInfo, List list) {
        String str;
        Object obj;
        Rect rect;
        int i;
        int height;
        int length;
        CharSequence packageName;
        AbstractC1547i.m3505e("elements", list);
        String str2 = GeminiConstants.RELEASE_API_KEY;
        if (accessibilityNodeInfo == null || (packageName = accessibilityNodeInfo.getPackageName()) == null || (str = packageName.toString()) == null) {
            str = GeminiConstants.RELEASE_API_KEY;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            C0854f c0854f = (C0854f) obj2;
            if (!AbstractC2049j.m4286Q0(c0854f.f2776b) && 60 <= (i = (rect = c0854f.f2780f).top) && i < 381 && 20 <= (height = rect.height()) && height < 221 && 3 <= (length = c0854f.f2776b.length()) && length < 61) {
                arrayList.add(obj2);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                int i3 = ((C0854f) next).f2780f.top;
                do {
                    Object next2 = it.next();
                    int i4 = ((C0854f) next2).f2780f.top;
                    if (i3 > i4) {
                        next = next2;
                        i3 = i4;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        C0854f c0854f2 = (C0854f) obj;
        if (c0854f2 != null) {
            str2 = c0854f2.f2776b;
        }
        return new C0908d(str, str2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:158:0x030a, code lost:
    
        if (r13 != false) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:265:0x04f9, code lost:
    
        if (r13 == false) goto L239;
     */
    /* JADX WARN: Code restructure failed: missing block: B:360:0x070d, code lost:
    
        r8 = r35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:378:0x07c6, code lost:
    
        if (r11 == false) goto L365;
     */
    /* JADX WARN: Code restructure failed: missing block: B:501:0x0ae4, code lost:
    
        r9 = r19;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:255:0x04ae  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0666  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x06be  */
    /* JADX WARN: Removed duplicated region for block: B:447:0x0a1c  */
    /* JADX WARN: Removed duplicated region for block: B:465:0x0a46  */
    /* JADX WARN: Removed duplicated region for block: B:476:0x0a66  */
    /* JADX WARN: Removed duplicated region for block: B:487:0x0a91  */
    /* JADX WARN: Removed duplicated region for block: B:528:0x0b19  */
    /* JADX WARN: Removed duplicated region for block: B:583:0x0bfa  */
    /* JADX WARN: Removed duplicated region for block: B:587:0x0c28  */
    /* JADX WARN: Removed duplicated region for block: B:597:0x0c40  */
    /* JADX WARN: Removed duplicated region for block: B:625:0x0d2b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:627:? A[LOOP:28: B:598:0x0c44->B:627:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:679:0x0d6e  */
    /* JADX WARN: Removed duplicated region for block: B:720:0x0df8  */
    /* JADX WARN: Removed duplicated region for block: B:726:0x0e0d  */
    /* JADX WARN: Removed duplicated region for block: B:731:0x0e20 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:732:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:734:0x0e1b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:736:0x0c03  */
    /* JADX WARN: Removed duplicated region for block: B:822:0x0a08  */
    /* JADX WARN: Removed duplicated region for block: B:823:0x06b4  */
    /* JADX WARN: Removed duplicated region for block: B:846:0x0658  */
    /* JADX WARN: Type inference failed for: r0v56, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v6, types: [Y1.r] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Iterable, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r2v14, types: [java.lang.Object] */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C0854f m1618m(List list, String str, boolean z2, Integer num) {
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        ?? r02;
        String str12;
        String str13;
        String str14;
        Iterator it;
        Iterator it2;
        Matcher matcher;
        List list2;
        ArrayList arrayList;
        Iterator it3;
        Object obj;
        C0854f c0854f;
        boolean m4276G0;
        boolean m4276G02;
        boolean m4276G03;
        Object obj2;
        int i;
        boolean m4276G04;
        int i3;
        boolean m4276G05;
        Object obj3;
        C0854f c0854f2;
        boolean m4276G06;
        Object next;
        boolean m4276G07;
        boolean m4276G08;
        boolean m4276G09;
        boolean m4276G010;
        String str15;
        Object obj4;
        String str16;
        Object obj5;
        Object next2;
        Collection collection;
        Object next3;
        int i4;
        Object obj6;
        boolean m4276G011;
        ArrayList arrayList2;
        int i5;
        boolean m4276G012;
        boolean m4276G013;
        boolean m4276G014;
        boolean m4276G015;
        boolean m4276G016;
        boolean m4276G017;
        Object next4;
        Object next5;
        String str17;
        boolean m4276G018;
        String str18;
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
        Object obj7;
        Object obj8;
        C0854f c0854f3;
        Iterator it4;
        String str19;
        String str20;
        boolean z3;
        boolean m4276G029;
        boolean m4276G030;
        boolean m4276G031;
        boolean m4276G032;
        boolean m4276G033;
        boolean m4276G034;
        boolean m4276G035;
        boolean m4276G036;
        boolean m4276G037;
        boolean m4276G038;
        boolean m4276G039;
        Object obj9;
        List list3;
        AbstractC1547i.m3505e("elements", list);
        AbstractC1547i.m3505e("targetName", str);
        String str21 = "ROOT";
        if (num != null && num.intValue() > 0) {
            Iterator it5 = list.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    obj9 = null;
                    break;
                }
                obj9 = it5.next();
                if (((C0854f) obj9).f2775a == num.intValue()) {
                    break;
                }
            }
            C0854f c0854f4 = (C0854f) obj9;
            if (c0854f4 != null) {
                String obj10 = AbstractC2049j.m4303h1(str).toString();
                Locale locale = Locale.ROOT;
                String m244q = AbstractC0087a.m244q(locale, "ROOT", obj10, locale, "toLowerCase(...)");
                if (!AbstractC2049j.m4286Q0(m244q)) {
                    List<String> m1931g0 = AbstractC0930j.m1931g0(c0854f4.f2776b, c0854f4.f2777c, AbstractC2049j.m4301f1(c0854f4.f2779e, "/"));
                    ArrayList arrayList3 = new ArrayList(AbstractC0931k.m1935k0(m1931g0));
                    for (String str22 : m1931g0) {
                        Locale locale2 = Locale.ROOT;
                        AbstractC1547i.m3504d("ROOT", locale2);
                        String lowerCase = str22.toLowerCase(locale2);
                        AbstractC1547i.m3504d("toLowerCase(...)", lowerCase);
                        arrayList3.add(AbstractC2049j.m4303h1(lowerCase).toString());
                    }
                    ArrayList arrayList4 = new ArrayList();
                    Iterator it6 = arrayList3.iterator();
                    while (it6.hasNext()) {
                        Object next6 = it6.next();
                        if (!AbstractC2049j.m4286Q0((String) next6)) {
                            arrayList4.add(next6);
                        }
                    }
                    if (!arrayList4.isEmpty()) {
                        Pattern compile = Pattern.compile("[^a-z0-9]+");
                        AbstractC1547i.m3504d("compile(...)", compile);
                        AbstractC2049j.m4294Y0(0);
                        Matcher matcher2 = compile.matcher(m244q);
                        if (matcher2.find()) {
                            ArrayList arrayList5 = new ArrayList(10);
                            int i6 = 0;
                            do {
                                i6 = AbstractC0087a.m235h(matcher2, m244q, i6, arrayList5);
                            } while (matcher2.find());
                            AbstractC0087a.m223A(m244q, i6, arrayList5);
                            list3 = arrayList5;
                        } else {
                            list3 = AbstractC0979a.m2020C(m244q.toString());
                        }
                        ArrayList arrayList6 = new ArrayList();
                        for (Object obj11 : list3) {
                            if (((String) obj11).length() >= 3) {
                                arrayList6.add(obj11);
                            }
                        }
                        if (!arrayList4.isEmpty()) {
                            Iterator it7 = arrayList4.iterator();
                            while (it7.hasNext()) {
                                String str23 = (String) it7.next();
                                if (!AbstractC2049j.m4276G0(str23, m244q, false) && (str23.length() < 3 || !AbstractC2049j.m4276G0(m244q, str23, false))) {
                                    if (!arrayList6.isEmpty()) {
                                        Iterator it8 = arrayList6.iterator();
                                        while (it8.hasNext()) {
                                            if (AbstractC2049j.m4276G0(str23, (String) it8.next(), false)) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        Log.w("UiGroundingEngine", "element_id=" + num + " now points to '" + c0854f4.m1775f() + "' but target_name='" + str + "'. Screen changed since inspect_screen; matching by label instead of tapping the id.");
                    }
                }
                return c0854f4;
            }
        }
        String obj12 = AbstractC2049j.m4303h1(str).toString();
        Locale locale3 = Locale.ROOT;
        String m244q2 = AbstractC0087a.m244q(locale3, "ROOT", obj12, locale3, "toLowerCase(...)");
        if (AbstractC2049j.m4286Q0(m244q2)) {
            return null;
        }
        if (m1626x(list) && AbstractC2049j.m4276G0(m244q2, "google flow", false) && !AbstractC2049j.m4276G0(m244q2, "new project", false) && !AbstractC2049j.m4276G0(m244q2, "open project", false)) {
            return null;
        }
        String str24 = "[^a-zA-Z0-9]";
        String m242o = AbstractC0087a.m242o("[^a-zA-Z0-9]", "compile(...)", m244q2, GeminiConstants.RELEASE_API_KEY, "replaceAll(...)");
        EnumC2048i[] enumC2048iArr = EnumC2048i.f6873b;
        Pattern compile2 = Pattern.compile("\\b(channel|group|folder|chat|app|page|tab|telegram|whatsapp|file)\\b", 66);
        AbstractC1547i.m3504d("compile(...)", compile2);
        String replaceAll = compile2.matcher(m244q2).replaceAll(GeminiConstants.RELEASE_API_KEY);
        AbstractC1547i.m3504d("replaceAll(...)", replaceAll);
        String obj13 = AbstractC2049j.m4303h1(replaceAll).toString();
        Pattern compile3 = Pattern.compile("[^a-zA-Z0-9]");
        AbstractC1547i.m3504d("compile(...)", compile3);
        AbstractC1547i.m3505e("input", obj13);
        String replaceAll2 = compile3.matcher(obj13).replaceAll(GeminiConstants.RELEASE_API_KEY);
        AbstractC1547i.m3504d("replaceAll(...)", replaceAll2);
        String str25 = ")";
        String str26 = "' (id=";
        if (!AbstractC2049j.m4276G0(m244q2, "send button", false) && !AbstractC2049j.m4276G0(m244q2, "generate button", false) && !AbstractC2049j.m4276G0(m244q2, "submit button", false)) {
            m4276G022 = AbstractC2049j.m4276G0(m244q2, "enter button", false);
            if (!m4276G022) {
                m4276G023 = AbstractC2049j.m4276G0(m244q2, "create button", false);
                if (!m4276G023) {
                    m4276G024 = AbstractC2049j.m4276G0(m244q2, "go button", false);
                    if (!m4276G024 && !AbstractC1547i.m3501a(m244q2, "send") && !AbstractC1547i.m3501a(m244q2, "generate") && !AbstractC1547i.m3501a(m244q2, "submit") && !AbstractC1547i.m3501a(m244q2, "enter") && !AbstractC1547i.m3501a(m244q2, "done") && !AbstractC1547i.m3501a(m244q2, "run")) {
                        m4276G025 = AbstractC2049j.m4276G0(m244q2, "click send", false);
                        if (!m4276G025) {
                            m4276G026 = AbstractC2049j.m4276G0(m244q2, "press send", false);
                            if (!m4276G026) {
                                m4276G027 = AbstractC2049j.m4276G0(m244q2, "press enter", false);
                                if (!m4276G027) {
                                    m4276G028 = AbstractC2049j.m4276G0(m244q2, "press generate", false);
                                    if (!m4276G028) {
                                        if (!AbstractC1547i.m3501a(m244q2, "search") && !AbstractC1547i.m3501a(m244q2, "search bar") && !AbstractC1547i.m3501a(m244q2, "search box") && !AbstractC1547i.m3501a(m244q2, "search input") && !AbstractC1547i.m3501a(m244q2, "search field") && !AbstractC1547i.m3501a(m244q2, "type") && !AbstractC1547i.m3501a(m244q2, "url bar") && !AbstractC1547i.m3501a(m244q2, "address bar") && !AbstractC1547i.m3501a(m244q2, "input box") && !AbstractC1547i.m3501a(m244q2, "search query") && !AbstractC1547i.m3501a(m244q2, "text box")) {
                                            m4276G036 = AbstractC2049j.m4276G0(m244q2, "prompt", false);
                                            if (!m4276G036) {
                                                m4276G037 = AbstractC2049j.m4276G0(m244q2, "creation", false);
                                                if (!m4276G037) {
                                                    m4276G038 = AbstractC2049j.m4276G0(m244q2, "describe", false);
                                                    if (!m4276G038) {
                                                        m4276G039 = AbstractC2049j.m4276G0(m244q2, "input", false);
                                                    }
                                                }
                                            }
                                        }
                                        Iterator it9 = list.iterator();
                                        while (true) {
                                            str6 = replaceAll2;
                                            str5 = m242o;
                                            if (!it9.hasNext()) {
                                                str2 = m244q2;
                                                str3 = str24;
                                                obj7 = null;
                                                break;
                                            }
                                            obj7 = it9.next();
                                            Iterator it10 = it9;
                                            C0854f c0854f5 = (C0854f) obj7;
                                            str2 = m244q2;
                                            String m1775f = c0854f5.m1775f();
                                            str3 = str24;
                                            Locale locale4 = Locale.ROOT;
                                            String m244q3 = AbstractC0087a.m244q(locale4, "ROOT", m1775f, locale4, "toLowerCase(...)");
                                            m4276G029 = AbstractC2049j.m4276G0(m244q3, "what do you want to create", false);
                                            if (!m4276G029) {
                                                m4276G030 = AbstractC2049j.m4276G0(m244q3, "describe your", false);
                                                if (!m4276G030) {
                                                    m4276G031 = AbstractC2049j.m4276G0(m244q3, "type a prompt", false);
                                                    if (!m4276G031) {
                                                        m4276G032 = AbstractC2049j.m4276G0(m244q3, "enter a prompt", false);
                                                        if (!m4276G032) {
                                                            m4276G033 = AbstractC2049j.m4276G0(m244q3, "enter prompt", false);
                                                            if (!m4276G033) {
                                                                m4276G034 = AbstractC2049j.m4276G0(m244q3, "ask gemini", false);
                                                                if (!m4276G034) {
                                                                    m4276G035 = AbstractC2049j.m4276G0(m244q3, "search or type", false);
                                                                    if (!m4276G035) {
                                                                        continue;
                                                                        replaceAll2 = str6;
                                                                        m242o = str5;
                                                                        it9 = it10;
                                                                        m244q2 = str2;
                                                                        str24 = str3;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            if (!AbstractC2049j.m4276G0(c0854f5.f2779e, "url_bar", true) && !AbstractC2049j.m4276G0(c0854f5.m1777h(), "omnibox", true)) {
                                                break;
                                            }
                                            replaceAll2 = str6;
                                            m242o = str5;
                                            it9 = it10;
                                            m244q2 = str2;
                                            str24 = str3;
                                        }
                                        C0854f c0854f6 = (C0854f) obj7;
                                        if (c0854f6 != null) {
                                            Log.i("UiGroundingEngine", "Grounded web prompt placeholder input: '" + c0854f6.m1775f() + "' (id=" + c0854f6.m1774e() + ")");
                                            return c0854f6;
                                        }
                                        ArrayList arrayList7 = new ArrayList();
                                        Iterator it11 = list.iterator();
                                        while (it11.hasNext()) {
                                            Object next7 = it11.next();
                                            C0854f c0854f7 = (C0854f) next7;
                                            if (c0854f7.m1779j()) {
                                                it4 = it11;
                                                str19 = str26;
                                                str20 = str25;
                                                z3 = true;
                                            } else {
                                                it4 = it11;
                                                str20 = str25;
                                                str19 = str26;
                                                z3 = true;
                                                if (!AbstractC2049j.m4276G0(c0854f7.m1771b(), "EditText", true)) {
                                                    it11 = it4;
                                                    str25 = str20;
                                                    str26 = str19;
                                                }
                                            }
                                            if (!AbstractC2049j.m4276G0(c0854f7.m1777h(), "url_bar", z3) && !AbstractC2049j.m4276G0(c0854f7.m1777h(), "omnibox", z3)) {
                                                arrayList7.add(next7);
                                            }
                                            it11 = it4;
                                            str25 = str20;
                                            str26 = str19;
                                        }
                                        str4 = str26;
                                        str7 = str25;
                                        if (!arrayList7.isEmpty()) {
                                            Iterator it12 = arrayList7.iterator();
                                            while (it12.hasNext()) {
                                                ?? next8 = it12.next();
                                                C0854f c0854f8 = (C0854f) next8;
                                                if (AbstractC2049j.m4276G0(c0854f8.m1776g(), "prompt", true) || AbstractC2049j.m4276G0(c0854f8.m1772c(), "prompt", true) || AbstractC2049j.m4276G0(c0854f8.m1776g(), "describe", true) || AbstractC2049j.m4276G0(c0854f8.m1772c(), "describe", true) || AbstractC2049j.m4276G0(c0854f8.m1777h(), "prompt", true) || AbstractC2049j.m4276G0(c0854f8.m1777h(), "input", true)) {
                                                    c0854f3 = next8;
                                                    break;
                                                }
                                            }
                                            c0854f3 = null;
                                            C0854f c0854f9 = c0854f3;
                                            return c0854f9 == null ? (C0854f) AbstractC0929i.m1918p0(arrayList7) : c0854f9;
                                        }
                                        Iterator it13 = list.iterator();
                                        while (true) {
                                            if (!it13.hasNext()) {
                                                obj8 = null;
                                                break;
                                            }
                                            obj8 = it13.next();
                                            C0854f c0854f10 = (C0854f) obj8;
                                            if (c0854f10.m1779j() && !AbstractC2049j.m4276G0(c0854f10.m1777h(), "url_bar", true) && !AbstractC2049j.m4276G0(c0854f10.m1777h(), "omnibox", true)) {
                                                break;
                                            }
                                        }
                                        C0854f c0854f11 = (C0854f) obj8;
                                        if (c0854f11 != null) {
                                            return c0854f11;
                                        }
                                        String str27 = "____";
                                        if (z2) {
                                            str8 = str5;
                                            str9 = "____";
                                            str10 = str2;
                                            str11 = str3;
                                        } else {
                                            ArrayList arrayList8 = new ArrayList();
                                            for (Object obj14 : list) {
                                                C0854f c0854f12 = (C0854f) obj14;
                                                String m1776g = c0854f12.m1776g();
                                                Locale locale5 = Locale.ROOT;
                                                String m244q4 = AbstractC0087a.m244q(locale5, "ROOT", m1776g, locale5, "toLowerCase(...)");
                                                String lowerCase2 = c0854f12.m1772c().toLowerCase(locale5);
                                                AbstractC1547i.m3504d("toLowerCase(...)", lowerCase2);
                                                String str28 = str3;
                                                String m242o2 = AbstractC0087a.m242o(str28, "compile(...)", m244q4, GeminiConstants.RELEASE_API_KEY, "replaceAll(...)");
                                                String str29 = str2;
                                                m4276G018 = AbstractC2049j.m4276G0(m244q4, str29, false);
                                                if (!m4276G018) {
                                                    m4276G019 = AbstractC2049j.m4276G0(lowerCase2, str29, false);
                                                    if (!m4276G019) {
                                                        if (str5.length() > 0) {
                                                            str18 = str5;
                                                            m4276G021 = AbstractC2049j.m4276G0(m242o2, str18, false);
                                                        } else {
                                                            str18 = str5;
                                                        }
                                                        if (m244q4.length() <= 3) {
                                                            m244q4 = null;
                                                        }
                                                        if (m244q4 == null) {
                                                            m244q4 = "____";
                                                        }
                                                        m4276G020 = AbstractC2049j.m4276G0(str29, m244q4, false);
                                                        if (!m4276G020) {
                                                            str5 = str18;
                                                            str3 = str28;
                                                            str2 = str29;
                                                        }
                                                        arrayList8.add(obj14);
                                                        str5 = str18;
                                                        str3 = str28;
                                                        str2 = str29;
                                                    }
                                                }
                                                str18 = str5;
                                                arrayList8.add(obj14);
                                                str5 = str18;
                                                str3 = str28;
                                                str2 = str29;
                                            }
                                            str8 = str5;
                                            str10 = str2;
                                            str11 = str3;
                                            Iterator it14 = arrayList8.iterator();
                                            if (it14.hasNext()) {
                                                next4 = it14.next();
                                                if (it14.hasNext()) {
                                                    int abs = Math.abs(((C0854f) next4).m1775f().length() - str10.length());
                                                    do {
                                                        Object next9 = it14.next();
                                                        int abs2 = Math.abs(((C0854f) next9).m1775f().length() - str10.length());
                                                        if (abs > abs2) {
                                                            next4 = next9;
                                                            abs = abs2;
                                                        }
                                                    } while (it14.hasNext());
                                                }
                                            } else {
                                                next4 = null;
                                            }
                                            C0854f c0854f13 = (C0854f) next4;
                                            if (c0854f13 != null) {
                                                ArrayList arrayList9 = new ArrayList();
                                                for (Object obj15 : list) {
                                                    C0854f c0854f14 = (C0854f) obj15;
                                                    if (c0854f14.m1781l()) {
                                                        str17 = str27;
                                                        if (Math.abs(c0854f14.m1770a().centerY() - c0854f13.m1770a().centerY()) < 150 && c0854f14.m1770a().centerX() >= c0854f13.m1770a().centerX()) {
                                                            arrayList9.add(obj15);
                                                        }
                                                    } else {
                                                        str17 = str27;
                                                    }
                                                    str27 = str17;
                                                }
                                                str9 = str27;
                                                Iterator it15 = arrayList9.iterator();
                                                if (it15.hasNext()) {
                                                    next5 = it15.next();
                                                    if (it15.hasNext()) {
                                                        int abs3 = Math.abs(((C0854f) next5).m1770a().centerY() - c0854f13.m1770a().centerY());
                                                        do {
                                                            Object next10 = it15.next();
                                                            int abs4 = Math.abs(((C0854f) next10).m1770a().centerY() - c0854f13.m1770a().centerY());
                                                            if (abs3 > abs4) {
                                                                next5 = next10;
                                                                abs3 = abs4;
                                                            }
                                                        } while (it15.hasNext());
                                                    }
                                                } else {
                                                    next5 = null;
                                                }
                                                C0854f c0854f15 = (C0854f) next5;
                                                if (c0854f15 != null) {
                                                    Log.i("UiGroundingEngine", "Grounded toggle intent: matched adjacent switch " + c0854f15.m1774e() + " for label '" + c0854f13.m1776g() + "'");
                                                    return c0854f15;
                                                }
                                                if (c0854f13.m1778i() || c0854f13.f2782h) {
                                                    return c0854f13;
                                                }
                                            } else {
                                                str9 = "____";
                                            }
                                        }
                                        if (m1627y(list)) {
                                            r02 = C0938r.f3124b;
                                        } else {
                                            r02 = new ArrayList();
                                            for (Object obj16 : list) {
                                                C0854f c0854f16 = (C0854f) obj16;
                                                if (!c0854f16.m1779j() && c0854f16.m1770a().top > 200 && (c0854f16.m1778i() || c0854f16.m1770a().top > 250)) {
                                                    if (!AbstractC2049j.m4286Q0(c0854f16.m1776g()) || !AbstractC2049j.m4286Q0(c0854f16.m1772c())) {
                                                        r02.add(obj16);
                                                    }
                                                }
                                            }
                                        }
                                        String str30 = "\\s+";
                                        if (r02.isEmpty()) {
                                            Iterator it16 = r02.iterator();
                                            while (true) {
                                                if (!it16.hasNext()) {
                                                    str16 = str6;
                                                    obj5 = null;
                                                    break;
                                                }
                                                obj5 = it16.next();
                                                C0854f c0854f17 = (C0854f) obj5;
                                                String m1776g2 = c0854f17.m1776g();
                                                Locale locale6 = Locale.ROOT;
                                                String m244q5 = AbstractC0087a.m244q(locale6, "ROOT", m1776g2, locale6, "toLowerCase(...)");
                                                String lowerCase3 = c0854f17.m1772c().toLowerCase(locale6);
                                                AbstractC1547i.m3504d("toLowerCase(...)", lowerCase3);
                                                String m242o3 = AbstractC0087a.m242o(str11, "compile(...)", m244q5, GeminiConstants.RELEASE_API_KEY, "replaceAll(...)");
                                                Iterator it17 = it16;
                                                String m242o4 = AbstractC0087a.m242o(str11, "compile(...)", lowerCase3, GeminiConstants.RELEASE_API_KEY, "replaceAll(...)");
                                                if (AbstractC1547i.m3501a(m244q5, str10) || AbstractC1547i.m3501a(lowerCase3, str10) || (str8.length() > 0 && (AbstractC1547i.m3501a(m242o3, str8) || AbstractC1547i.m3501a(m242o4, str8)))) {
                                                    break;
                                                }
                                                if (str6.length() > 0) {
                                                    str16 = str6;
                                                    if (AbstractC1547i.m3501a(m242o3, str16) || AbstractC1547i.m3501a(m242o4, str16)) {
                                                        break;
                                                    }
                                                } else {
                                                    str16 = str6;
                                                }
                                                it16 = it17;
                                                str6 = str16;
                                            }
                                            C0854f c0854f18 = (C0854f) obj5;
                                            if (c0854f18 != null) {
                                                Log.i("UiGroundingEngine", "Grounded search result link exact match: '" + c0854f18.m1775f() + str4 + c0854f18.m1774e() + str7);
                                                return c0854f18;
                                            }
                                            String str31 = str7;
                                            String str32 = str4;
                                            ArrayList arrayList10 = new ArrayList();
                                            Iterator it18 = r02.iterator();
                                            Iterable iterable = r02;
                                            while (it18.hasNext()) {
                                                Iterable iterable2 = iterable;
                                                Object next11 = it18.next();
                                                C0854f c0854f19 = (C0854f) next11;
                                                Iterator it19 = it18;
                                                String m1776g3 = c0854f19.m1776g();
                                                String str33 = str10;
                                                Locale locale7 = Locale.ROOT;
                                                String m244q6 = AbstractC0087a.m244q(locale7, str21, m1776g3, locale7, "toLowerCase(...)");
                                                String str34 = str21;
                                                String lowerCase4 = c0854f19.m1772c().toLowerCase(locale7);
                                                AbstractC1547i.m3504d("toLowerCase(...)", lowerCase4);
                                                String m242o5 = AbstractC0087a.m242o(str11, "compile(...)", m244q6, GeminiConstants.RELEASE_API_KEY, "replaceAll(...)");
                                                Pattern compile4 = Pattern.compile(str11);
                                                AbstractC1547i.m3504d("compile(...)", compile4);
                                                AbstractC1547i.m3504d("replaceAll(...)", compile4.matcher(lowerCase4).replaceAll(GeminiConstants.RELEASE_API_KEY));
                                                if (str8.length() >= 3) {
                                                    m4276G016 = AbstractC2049j.m4276G0(m242o5, str8, false);
                                                    if (!m4276G016) {
                                                        String str35 = m242o5.length() >= 3 ? m242o5 : null;
                                                        if (str35 == null) {
                                                            str35 = str9;
                                                        }
                                                        m4276G017 = AbstractC2049j.m4276G0(str8, str35, false);
                                                    }
                                                    arrayList10.add(next11);
                                                    iterable = iterable2;
                                                    it18 = it19;
                                                    str21 = str34;
                                                    str10 = str33;
                                                }
                                                if (str16.length() >= 3) {
                                                    m4276G014 = AbstractC2049j.m4276G0(m242o5, str16, false);
                                                    if (!m4276G014) {
                                                        if (m242o5.length() < 3) {
                                                            m242o5 = null;
                                                        }
                                                        if (m242o5 == null) {
                                                            m242o5 = str9;
                                                        }
                                                        m4276G015 = AbstractC2049j.m4276G0(str16, m242o5, false);
                                                        if (!m4276G015) {
                                                        }
                                                    }
                                                    arrayList10.add(next11);
                                                }
                                                iterable = iterable2;
                                                it18 = it19;
                                                str21 = str34;
                                                str10 = str33;
                                            }
                                            Iterable iterable3 = iterable;
                                            String str36 = str21;
                                            String str37 = str10;
                                            Iterator it20 = arrayList10.iterator();
                                            if (it20.hasNext()) {
                                                next2 = it20.next();
                                                if (it20.hasNext()) {
                                                    int length = ((C0854f) next2).m1775f().length();
                                                    do {
                                                        Object next12 = it20.next();
                                                        int length2 = ((C0854f) next12).m1775f().length();
                                                        if (length > length2) {
                                                            next2 = next12;
                                                            length = length2;
                                                        }
                                                    } while (it20.hasNext());
                                                }
                                            } else {
                                                next2 = null;
                                            }
                                            C0854f c0854f20 = (C0854f) next2;
                                            if (c0854f20 != null) {
                                                Log.i("UiGroundingEngine", "Grounded search result link substring match: '" + c0854f20.m1775f() + str32 + c0854f20.m1774e() + str31);
                                                return c0854f20;
                                            }
                                            Pattern compile5 = Pattern.compile("\\s+");
                                            AbstractC1547i.m3504d("compile(...)", compile5);
                                            AbstractC2049j.m4294Y0(0);
                                            str10 = str37;
                                            Matcher matcher3 = compile5.matcher(str10);
                                            if (matcher3.find()) {
                                                ArrayList arrayList11 = new ArrayList(10);
                                                int i7 = 0;
                                                do {
                                                    i7 = AbstractC0087a.m235h(matcher3, str10, i7, arrayList11);
                                                } while (matcher3.find());
                                                AbstractC0087a.m223A(str10, i7, arrayList11);
                                                collection = arrayList11;
                                            } else {
                                                collection = AbstractC0979a.m2020C(str10.toString());
                                            }
                                            ArrayList arrayList12 = new ArrayList();
                                            Iterator it21 = collection.iterator();
                                            while (it21.hasNext()) {
                                                Object next13 = it21.next();
                                                Iterator it22 = it21;
                                                if (((String) next13).length() > 2) {
                                                    arrayList12.add(next13);
                                                }
                                                it21 = it22;
                                            }
                                            if (arrayList12.isEmpty()) {
                                                str13 = "\\s+";
                                                str12 = str16;
                                                str14 = str36;
                                            } else {
                                                ArrayList arrayList13 = new ArrayList();
                                                Iterator it23 = iterable3.iterator();
                                                while (it23.hasNext()) {
                                                    Object next14 = it23.next();
                                                    Iterator it24 = it23;
                                                    String m1775f2 = ((C0854f) next14).m1775f();
                                                    String str38 = str30;
                                                    Locale locale8 = Locale.ROOT;
                                                    String str39 = str16;
                                                    String str40 = str36;
                                                    String m244q7 = AbstractC0087a.m244q(locale8, str40, m1775f2, locale8, "toLowerCase(...)");
                                                    if (!arrayList12.isEmpty()) {
                                                        Iterator it25 = arrayList12.iterator();
                                                        while (true) {
                                                            if (it25.hasNext()) {
                                                                Iterator it26 = it25;
                                                                m4276G013 = AbstractC2049j.m4276G0(m244q7, (String) it25.next(), false);
                                                                if (m4276G013) {
                                                                    arrayList13.add(next14);
                                                                    break;
                                                                }
                                                                it25 = it26;
                                                            }
                                                        }
                                                    }
                                                    it23 = it24;
                                                    str30 = str38;
                                                    str36 = str40;
                                                    str16 = str39;
                                                }
                                                str13 = str30;
                                                str12 = str16;
                                                str14 = str36;
                                                Iterator it27 = arrayList13.iterator();
                                                if (it27.hasNext()) {
                                                    next3 = it27.next();
                                                    if (it27.hasNext()) {
                                                        String m1775f3 = ((C0854f) next3).m1775f();
                                                        Locale locale9 = Locale.ROOT;
                                                        String m244q8 = AbstractC0087a.m244q(locale9, str14, m1775f3, locale9, "toLowerCase(...)");
                                                        if (arrayList12.isEmpty()) {
                                                            obj6 = next3;
                                                            i4 = 0;
                                                        } else {
                                                            Iterator it28 = arrayList12.iterator();
                                                            i4 = 0;
                                                            while (it28.hasNext()) {
                                                                Object obj17 = next3;
                                                                m4276G011 = AbstractC2049j.m4276G0(m244q8, (String) it28.next(), false);
                                                                if (m4276G011 && (i4 = i4 + 1) < 0) {
                                                                    AbstractC0930j.m1933i0();
                                                                    throw null;
                                                                }
                                                                next3 = obj17;
                                                            }
                                                            obj6 = next3;
                                                        }
                                                        next3 = obj6;
                                                        int i8 = i4;
                                                        while (true) {
                                                            Object next15 = it27.next();
                                                            Object obj18 = next3;
                                                            String m1775f4 = ((C0854f) next15).m1775f();
                                                            Locale locale10 = Locale.ROOT;
                                                            String m244q9 = AbstractC0087a.m244q(locale10, str14, m1775f4, locale10, "toLowerCase(...)");
                                                            if (arrayList12.isEmpty()) {
                                                                arrayList2 = arrayList12;
                                                                i5 = 0;
                                                            } else {
                                                                Iterator it29 = arrayList12.iterator();
                                                                int i9 = 0;
                                                                while (it29.hasNext()) {
                                                                    ArrayList arrayList14 = arrayList12;
                                                                    m4276G012 = AbstractC2049j.m4276G0(m244q9, (String) it29.next(), false);
                                                                    if (m4276G012 && (i9 = i9 + 1) < 0) {
                                                                        AbstractC0930j.m1933i0();
                                                                        throw null;
                                                                    }
                                                                    arrayList12 = arrayList14;
                                                                }
                                                                arrayList2 = arrayList12;
                                                                i5 = i9;
                                                            }
                                                            if (i8 < i5) {
                                                                i8 = i5;
                                                                next3 = next15;
                                                            } else {
                                                                next3 = obj18;
                                                            }
                                                            if (!it27.hasNext()) {
                                                                break;
                                                            }
                                                            arrayList12 = arrayList2;
                                                        }
                                                    }
                                                } else {
                                                    next3 = null;
                                                }
                                                C0854f c0854f21 = (C0854f) next3;
                                                if (c0854f21 != null) {
                                                    Log.i("UiGroundingEngine", "Grounded search result link token overlap: '" + c0854f21.m1775f() + str32 + c0854f21.m1774e() + str31);
                                                    return c0854f21;
                                                }
                                            }
                                        } else {
                                            str12 = str6;
                                            str13 = "\\s+";
                                            str14 = "ROOT";
                                        }
                                        ArrayList arrayList15 = new ArrayList();
                                        for (Object obj19 : list) {
                                            C0854f c0854f22 = (C0854f) obj19;
                                            if (!c0854f22.m1779j() && (c0854f22.m1778i() || c0854f22.f2782h)) {
                                                arrayList15.add(obj19);
                                            }
                                        }
                                        ArrayList arrayList16 = new ArrayList();
                                        for (Object obj20 : list) {
                                            if (!((C0854f) obj20).m1779j()) {
                                                arrayList16.add(obj20);
                                            }
                                        }
                                        ArrayList arrayList17 = new ArrayList();
                                        for (Object obj21 : list) {
                                            if (((C0854f) obj21).m1779j()) {
                                                arrayList17.add(obj21);
                                            }
                                        }
                                        List<List> m1931g02 = AbstractC0930j.m1931g0(arrayList15, arrayList16, arrayList17);
                                        it = m1931g02.iterator();
                                        while (it.hasNext()) {
                                            Iterator it30 = ((List) it.next()).iterator();
                                            while (true) {
                                                if (!it30.hasNext()) {
                                                    str15 = str12;
                                                    obj4 = null;
                                                    break;
                                                }
                                                obj4 = it30.next();
                                                C0854f c0854f23 = (C0854f) obj4;
                                                String m1776g4 = c0854f23.m1776g();
                                                Locale locale11 = Locale.ROOT;
                                                String m244q10 = AbstractC0087a.m244q(locale11, str14, m1776g4, locale11, "toLowerCase(...)");
                                                String lowerCase5 = c0854f23.m1772c().toLowerCase(locale11);
                                                AbstractC1547i.m3504d("toLowerCase(...)", lowerCase5);
                                                String m242o6 = AbstractC0087a.m242o(str11, "compile(...)", m244q10, GeminiConstants.RELEASE_API_KEY, "replaceAll(...)");
                                                String m242o7 = AbstractC0087a.m242o(str11, "compile(...)", lowerCase5, GeminiConstants.RELEASE_API_KEY, "replaceAll(...)");
                                                if (AbstractC1547i.m3501a(m244q10, str10) || AbstractC1547i.m3501a(lowerCase5, str10) || (str8.length() > 0 && (AbstractC1547i.m3501a(m242o6, str8) || AbstractC1547i.m3501a(m242o7, str8)))) {
                                                    break;
                                                }
                                                if (str12.length() > 0) {
                                                    str15 = str12;
                                                    if (AbstractC1547i.m3501a(m242o6, str15) || AbstractC1547i.m3501a(m242o7, str15)) {
                                                        break;
                                                    }
                                                } else {
                                                    str15 = str12;
                                                }
                                                str12 = str15;
                                            }
                                            C0854f c0854f24 = (C0854f) obj4;
                                            if (c0854f24 != null) {
                                                return c0854f24;
                                            }
                                            str12 = str15;
                                        }
                                        String str41 = str12;
                                        it2 = m1931g02.iterator();
                                        while (it2.hasNext()) {
                                            List list4 = (List) it2.next();
                                            ArrayList arrayList18 = new ArrayList();
                                            for (Object obj22 : list4) {
                                                C0854f c0854f25 = (C0854f) obj22;
                                                String m1776g5 = c0854f25.m1776g();
                                                Iterator it31 = it2;
                                                Locale locale12 = Locale.ROOT;
                                                String m244q11 = AbstractC0087a.m244q(locale12, str14, m1776g5, locale12, "toLowerCase(...)");
                                                String lowerCase6 = c0854f25.m1772c().toLowerCase(locale12);
                                                AbstractC1547i.m3504d("toLowerCase(...)", lowerCase6);
                                                String m242o8 = AbstractC0087a.m242o(str11, "compile(...)", m244q11, GeminiConstants.RELEASE_API_KEY, "replaceAll(...)");
                                                Pattern compile6 = Pattern.compile(str11);
                                                AbstractC1547i.m3504d("compile(...)", compile6);
                                                AbstractC1547i.m3504d("replaceAll(...)", compile6.matcher(lowerCase6).replaceAll(GeminiConstants.RELEASE_API_KEY));
                                                if (str8.length() >= 3) {
                                                    m4276G09 = AbstractC2049j.m4276G0(m242o8, str8, false);
                                                    if (!m4276G09) {
                                                        String str42 = m242o8.length() >= 3 ? m242o8 : null;
                                                        if (str42 == null) {
                                                            str42 = str9;
                                                        }
                                                        m4276G010 = AbstractC2049j.m4276G0(str8, str42, false);
                                                        if (m4276G010) {
                                                        }
                                                    }
                                                    arrayList18.add(obj22);
                                                    it2 = it31;
                                                }
                                                if (str41.length() >= 3) {
                                                    m4276G07 = AbstractC2049j.m4276G0(m242o8, str41, false);
                                                    if (!m4276G07) {
                                                        if (m242o8.length() < 3) {
                                                            m242o8 = null;
                                                        }
                                                        if (m242o8 == null) {
                                                            m242o8 = str9;
                                                        }
                                                        m4276G08 = AbstractC2049j.m4276G0(str41, m242o8, false);
                                                        if (!m4276G08) {
                                                        }
                                                    }
                                                    arrayList18.add(obj22);
                                                }
                                                it2 = it31;
                                            }
                                            Iterator it32 = it2;
                                            C0219d c0219d = new C0219d(2, new C0219d(1, str8));
                                            Iterator it33 = arrayList18.iterator();
                                            if (it33.hasNext()) {
                                                next = it33.next();
                                                while (it33.hasNext()) {
                                                    Object next16 = it33.next();
                                                    if (c0219d.compare(next, next16) > 0) {
                                                        next = next16;
                                                    }
                                                }
                                            } else {
                                                next = null;
                                            }
                                            C0854f c0854f26 = (C0854f) next;
                                            if (c0854f26 != null) {
                                                return c0854f26;
                                            }
                                            it2 = it32;
                                        }
                                        Pattern compile7 = Pattern.compile(str13);
                                        AbstractC1547i.m3504d("compile(...)", compile7);
                                        AbstractC2049j.m4294Y0(0);
                                        matcher = compile7.matcher(str10);
                                        if (matcher.find()) {
                                            list2 = AbstractC0979a.m2020C(str10.toString());
                                        } else {
                                            ArrayList arrayList19 = new ArrayList(10);
                                            int i10 = 0;
                                            do {
                                                i10 = AbstractC0087a.m235h(matcher, str10, i10, arrayList19);
                                            } while (matcher.find());
                                            AbstractC0087a.m223A(str10, i10, arrayList19);
                                            list2 = arrayList19;
                                        }
                                        arrayList = new ArrayList();
                                        for (Object obj23 : list2) {
                                            if (((String) obj23).length() > 2) {
                                                arrayList.add(obj23);
                                            }
                                        }
                                        if (!arrayList.isEmpty()) {
                                            for (List list5 : m1931g02) {
                                                ArrayList arrayList20 = new ArrayList();
                                                for (Object obj24 : list5) {
                                                    String m1775f5 = ((C0854f) obj24).m1775f();
                                                    Locale locale13 = Locale.ROOT;
                                                    String m244q12 = AbstractC0087a.m244q(locale13, str14, m1775f5, locale13, "toLowerCase(...)");
                                                    if (!arrayList.isEmpty()) {
                                                        Iterator it34 = arrayList.iterator();
                                                        while (true) {
                                                            if (it34.hasNext()) {
                                                                m4276G06 = AbstractC2049j.m4276G0(m244q12, (String) it34.next(), false);
                                                                if (m4276G06) {
                                                                    arrayList20.add(obj24);
                                                                    break;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                Iterator it35 = arrayList20.iterator();
                                                if (it35.hasNext()) {
                                                    Object next17 = it35.next();
                                                    if (it35.hasNext()) {
                                                        String m1775f6 = ((C0854f) next17).m1775f();
                                                        Locale locale14 = Locale.ROOT;
                                                        String m244q13 = AbstractC0087a.m244q(locale14, str14, m1775f6, locale14, "toLowerCase(...)");
                                                        if (arrayList.isEmpty()) {
                                                            i = 0;
                                                        } else {
                                                            Iterator it36 = arrayList.iterator();
                                                            i = 0;
                                                            while (it36.hasNext()) {
                                                                m4276G04 = AbstractC2049j.m4276G0(m244q13, (String) it36.next(), false);
                                                                if (m4276G04 && (i = i + 1) < 0) {
                                                                    AbstractC0930j.m1933i0();
                                                                    throw null;
                                                                }
                                                            }
                                                        }
                                                        do {
                                                            Object next18 = it35.next();
                                                            String m1775f7 = ((C0854f) next18).m1775f();
                                                            Locale locale15 = Locale.ROOT;
                                                            String m244q14 = AbstractC0087a.m244q(locale15, str14, m1775f7, locale15, "toLowerCase(...)");
                                                            if (arrayList.isEmpty()) {
                                                                i3 = 0;
                                                            } else {
                                                                Iterator it37 = arrayList.iterator();
                                                                i3 = 0;
                                                                while (it37.hasNext()) {
                                                                    m4276G05 = AbstractC2049j.m4276G0(m244q14, (String) it37.next(), false);
                                                                    if (m4276G05 && (i3 = i3 + 1) < 0) {
                                                                        AbstractC0930j.m1933i0();
                                                                        throw null;
                                                                    }
                                                                }
                                                            }
                                                            if (i < i3) {
                                                                next17 = next18;
                                                                i = i3;
                                                            }
                                                        } while (it35.hasNext());
                                                        obj3 = next17;
                                                        c0854f2 = (C0854f) obj3;
                                                        if (c0854f2 == null) {
                                                            return c0854f2;
                                                        }
                                                    } else {
                                                        obj3 = next17;
                                                    }
                                                } else {
                                                    obj3 = null;
                                                }
                                                c0854f2 = (C0854f) obj3;
                                                if (c0854f2 == null) {
                                                }
                                            }
                                        }
                                        List<String> m1931g03 = AbstractC0930j.m1931g0("top-left", "top left", "top-center", "top center", "top-right", "top right", "mid-left", "mid left", "mid-center", "mid center", "mid-right", "mid right", "bottom-left", "bottom left", "bottom-center", "bottom center", "bottom-right", "bottom right");
                                        String m4318b = AbstractC2059a.m4318b(str10, " ", str41);
                                        Locale locale16 = Locale.ROOT;
                                        String m244q15 = AbstractC0087a.m244q(locale16, str14, m4318b, locale16, "toLowerCase(...)");
                                        for (String str43 : m1931g03) {
                                            m4276G03 = AbstractC2049j.m4276G0(m244q15, str43, false);
                                            if (m4276G03) {
                                                String m4311C0 = AbstractC2057r.m4311C0(str43, " ", "-");
                                                ArrayList arrayList21 = new ArrayList();
                                                for (Object obj25 : list) {
                                                    if (((C0854f) obj25).m1780k()) {
                                                        arrayList21.add(obj25);
                                                    }
                                                }
                                                Iterator it38 = arrayList21.iterator();
                                                while (true) {
                                                    if (!it38.hasNext()) {
                                                        obj2 = null;
                                                        break;
                                                    }
                                                    obj2 = it38.next();
                                                    String m1623u = m1623u(((C0854f) obj2).m1770a(), 1080, 2400);
                                                    Locale locale17 = Locale.ROOT;
                                                    if (AbstractC1547i.m3501a(AbstractC0087a.m244q(locale17, str14, m1623u, locale17, "toLowerCase(...)"), m4311C0)) {
                                                        break;
                                                    }
                                                }
                                                C0854f c0854f27 = (C0854f) obj2;
                                                if (c0854f27 != null) {
                                                    return c0854f27;
                                                }
                                            }
                                        }
                                        if (!AbstractC1547i.m3501a(str10, "image") && !AbstractC1547i.m3501a(str10, "photo") && !AbstractC1547i.m3501a(str10, "thumbnail") && !AbstractC1547i.m3501a(str10, "picture")) {
                                            m4276G0 = AbstractC2049j.m4276G0(str10, "first photo", false);
                                            if (!m4276G0) {
                                                m4276G02 = AbstractC2049j.m4276G0(str10, "first image", false);
                                                if (!m4276G02) {
                                                    return null;
                                                }
                                            }
                                        }
                                        it3 = list.iterator();
                                        while (true) {
                                            if (it3.hasNext()) {
                                                obj = null;
                                                break;
                                            }
                                            obj = it3.next();
                                            if (((C0854f) obj).m1780k()) {
                                                break;
                                            }
                                        }
                                        c0854f = (C0854f) obj;
                                        if (c0854f == null) {
                                            return c0854f;
                                        }
                                        return null;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        str2 = m244q2;
        str3 = "[^a-zA-Z0-9]";
        str4 = "' (id=";
        str5 = m242o;
        str6 = replaceAll2;
        str7 = ")";
        String str272 = "____";
        if (z2) {
        }
        if (m1627y(list)) {
        }
        String str302 = "\\s+";
        if (r02.isEmpty()) {
        }
        ArrayList arrayList152 = new ArrayList();
        while (r1.hasNext()) {
        }
        ArrayList arrayList162 = new ArrayList();
        while (r4.hasNext()) {
        }
        ArrayList arrayList172 = new ArrayList();
        while (r5.hasNext()) {
        }
        List<List> m1931g022 = AbstractC0930j.m1931g0(arrayList152, arrayList162, arrayList172);
        it = m1931g022.iterator();
        while (it.hasNext()) {
        }
        String str412 = str12;
        it2 = m1931g022.iterator();
        while (it2.hasNext()) {
        }
        Pattern compile72 = Pattern.compile(str13);
        AbstractC1547i.m3504d("compile(...)", compile72);
        AbstractC2049j.m4294Y0(0);
        matcher = compile72.matcher(str10);
        if (matcher.find()) {
        }
        arrayList = new ArrayList();
        while (r1.hasNext()) {
        }
        if (!arrayList.isEmpty()) {
        }
        List<String> m1931g032 = AbstractC0930j.m1931g0("top-left", "top left", "top-center", "top center", "top-right", "top right", "mid-left", "mid left", "mid-center", "mid center", "mid-right", "mid right", "bottom-left", "bottom left", "bottom-center", "bottom center", "bottom-right", "bottom right");
        String m4318b2 = AbstractC2059a.m4318b(str10, " ", str412);
        Locale locale162 = Locale.ROOT;
        String m244q152 = AbstractC0087a.m244q(locale162, str14, m4318b2, locale162, "toLowerCase(...)");
        while (r0.hasNext()) {
        }
        if (!AbstractC1547i.m3501a(str10, "image")) {
            m4276G0 = AbstractC2049j.m4276G0(str10, "first photo", false);
            if (!m4276G0) {
            }
        }
        it3 = list.iterator();
        while (true) {
            if (it3.hasNext()) {
            }
        }
        c0854f = (C0854f) obj;
        if (c0854f == null) {
        }
    }

    /* renamed from: n */
    public static /* synthetic */ C0854f m1619n(C0752e c0752e, List list, String str) {
        c0752e.getClass();
        return m1618m(list, str, false, null);
    }

    /* renamed from: o */
    public static String m1620o(AccessibilityNodeInfo accessibilityNodeInfo, List list) {
        boolean z2;
        Integer valueOf;
        int intValue;
        int intValue2;
        boolean contains;
        AbstractC1547i.m3505e("elements", list);
        StringBuilder sb = new StringBuilder();
        C0908d m1617l = m1617l(accessibilityNodeInfo, list);
        String str = (String) m1617l.f3059b;
        String str2 = (String) m1617l.f3060c;
        if (!AbstractC2049j.m4286Q0(str)) {
            sb.append("App: " + str + " | ");
        }
        if (!AbstractC2049j.m4286Q0(str2)) {
            sb.append("Screen Title: \"" + str2 + "\"\n");
        } else if (!AbstractC2049j.m4286Q0(str)) {
            sb.append("\n");
        }
        sb.append("Visible Elements:\n");
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            z2 = false;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            C0854f c0854f = (C0854f) next;
            if (!AbstractC2049j.m4286Q0(c0854f.f2776b) || !AbstractC2049j.m4286Q0(c0854f.f2777c) || c0854f.f2784j || c0854f.f2782h || (c0854f.f2781g && c0854f.m1780k())) {
                if (c0854f.m1773d() || c0854f.m1780k()) {
                    contains = false;
                } else {
                    String m4301f1 = AbstractC2049j.m4301f1(c0854f.f2778d, ".");
                    Locale locale = Locale.ROOT;
                    contains = C0854f.f2774l.contains(AbstractC0087a.m244q(locale, "ROOT", m4301f1, locale, "toLowerCase(...)"));
                }
                if (!contains) {
                    z2 = true;
                }
            }
            if (z2) {
                arrayList.add(next);
            }
        }
        Rect rect = new Rect();
        if (accessibilityNodeInfo != null) {
            accessibilityNodeInfo.getBoundsInScreen(rect);
        }
        Integer num = null;
        if (rect.width() > 0) {
            intValue = rect.width();
        } else {
            Iterator it2 = list.iterator();
            if (it2.hasNext()) {
                valueOf = Integer.valueOf(((C0854f) it2.next()).f2780f.right);
                while (it2.hasNext()) {
                    Integer valueOf2 = Integer.valueOf(((C0854f) it2.next()).f2780f.right);
                    if (valueOf.compareTo(valueOf2) < 0) {
                        valueOf = valueOf2;
                    }
                }
            } else {
                valueOf = null;
            }
            intValue = valueOf != null ? valueOf.intValue() : 1080;
        }
        if (rect.height() > 0) {
            intValue2 = rect.height();
        } else {
            Iterator it3 = list.iterator();
            if (it3.hasNext()) {
                num = Integer.valueOf(((C0854f) it3.next()).f2780f.bottom);
                while (it3.hasNext()) {
                    Integer valueOf3 = Integer.valueOf(((C0854f) it3.next()).f2780f.bottom);
                    if (num.compareTo(valueOf3) < 0) {
                        num = valueOf3;
                    }
                }
            }
            intValue2 = num != null ? num.intValue() : 2400;
        }
        if ((AbstractC2049j.m4276G0(str, "chrome", true) || AbstractC2049j.m4276G0(str, "browser", true)) && m1627y(list)) {
            z2 = true;
        }
        if (z2) {
            sb.append("⚠️ [CURRENT VIEW: WEB SEARCH RESULTS]\nRULE: Do NOT type your generation/creative prompt into the Google search bar! Look at the clickable website result links below and click the matching result to enter the website.\n");
        }
        for (C0854f c0854f2 : AbstractC0929i.m1909A0(arrayList, 75)) {
            String m1775f = (c0854f2.m1780k() && (AbstractC2049j.m4286Q0(c0854f2.m1775f()) || AbstractC2049j.m4276G0(c0854f2.m1775f(), "ImageView", true))) ? "Image Thumbnail" : c0854f2.m1775f();
            int i = c0854f2.f2775a;
            boolean z3 = c0854f2.f2784j;
            if (z2 && z3) {
                sb.append("[#" + i + "] Search / URL Bar (InputField - DO NOT TYPE CREATIVE PROMPTS HERE)\n");
            } else {
                Rect rect2 = c0854f2.f2780f;
                if (!z2 || !c0854f2.f2781g || z3 || rect2.top <= 250 || AbstractC2049j.m4286Q0(c0854f2.f2776b)) {
                    sb.append("[#" + i + "] " + m1775f);
                    if (c0854f2.m1781l()) {
                        sb.append(" (Switch: " + (c0854f2.f2783i ? "ON" : "OFF") + ")");
                    } else if (z3) {
                        sb.append(" (InputField)");
                    } else if (c0854f2.m1780k()) {
                        sb.append(" (Position: " + m1623u(rect2, intValue, intValue2) + ", bounds=[" + rect2.left + "," + rect2.top + "," + rect2.right + "," + rect2.bottom + "])");
                    }
                    sb.append("\n");
                } else {
                    sb.append("[#" + i + "] Search Result Link: \"" + m1775f + "\" (Clickable - Tap to open site)\n");
                }
            }
        }
        String sb2 = sb.toString();
        AbstractC1547i.m3504d("toString(...)", sb2);
        return AbstractC2049j.m4303h1(sb2).toString();
    }

    /* renamed from: r */
    public static JarvisAccessibilityService m1621r() {
        return JarvisAccessibilityService.f4598y;
    }

    /* renamed from: s */
    public static String m1622s() {
        C0007d c0007d = JarvisAccessibilityService.f4599z;
        if (c0007d != null && System.currentTimeMillis() - c0007d.f19b < 120000) {
            return c0007d.f18a;
        }
        return null;
    }

    /* renamed from: u */
    public static String m1623u(Rect rect, int i, int i3) {
        AbstractC1547i.m3505e("bounds", rect);
        int centerX = rect.centerX();
        float centerY = rect.centerY();
        float f3 = i3;
        String str = centerY < 0.35f * f3 ? "Top" : centerY < f3 * 0.65f ? "Mid" : "Bottom";
        float f4 = centerX;
        float f5 = i;
        return AbstractC2059a.m4318b(str, "-", f4 < 0.33f * f5 ? "Left" : f4 < f5 * 0.67f ? "Center" : "Right");
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0045, code lost:
    
        if (java.lang.Character.isHighSurrogate(r5) != false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0082, code lost:
    
        if (java.lang.Character.isLowSurrogate(r5) != false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0075, code lost:
    
        if (r11 != false) goto L46;
     */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m1624v(C1133b c1133b, Editable editable, int i, int i3, boolean z2) {
        int min;
        if (editable == null || i < 0 || i3 < 0) {
            return false;
        }
        int selectionStart = Selection.getSelectionStart(editable);
        int selectionEnd = Selection.getSelectionEnd(editable);
        if (selectionStart == -1 || selectionEnd == -1 || selectionStart != selectionEnd) {
            return false;
        }
        if (z2) {
            int max = Math.max(i, 0);
            int length = editable.length();
            if (selectionStart >= 0 && length >= selectionStart && max >= 0) {
                loop0: while (true) {
                    boolean z3 = false;
                    while (true) {
                        if (max == 0) {
                            break loop0;
                        }
                        selectionStart--;
                        if (selectionStart >= 0) {
                            char charAt = editable.charAt(selectionStart);
                            if (z3) {
                                break;
                            }
                            if (!Character.isSurrogate(charAt)) {
                                max--;
                            } else {
                                if (Character.isHighSurrogate(charAt)) {
                                    break loop0;
                                }
                                z3 = true;
                            }
                        } else if (!z3) {
                            selectionStart = 0;
                        }
                    }
                    max--;
                }
            }
            selectionStart = -1;
            int max2 = Math.max(i3, 0);
            min = editable.length();
            if (selectionEnd >= 0 && min >= selectionEnd && max2 >= 0) {
                loop2: while (true) {
                    boolean z4 = false;
                    while (true) {
                        if (max2 == 0) {
                            min = selectionEnd;
                            break loop2;
                        }
                        if (selectionEnd < min) {
                            char charAt2 = editable.charAt(selectionEnd);
                            if (z4) {
                                break;
                            }
                            if (!Character.isSurrogate(charAt2)) {
                                max2--;
                                selectionEnd++;
                            } else {
                                if (Character.isLowSurrogate(charAt2)) {
                                    break loop2;
                                }
                                selectionEnd++;
                                z4 = true;
                            }
                        }
                    }
                    max2--;
                    selectionEnd++;
                }
            }
            min = -1;
            if (selectionStart == -1 || min == -1) {
                return false;
            }
        } else {
            selectionStart = Math.max(selectionStart - i, 0);
            min = Math.min(selectionEnd + i3, editable.length());
        }
        C0966x[] c0966xArr = (C0966x[]) editable.getSpans(selectionStart, min, C0966x.class);
        if (c0966xArr == null || c0966xArr.length <= 0) {
            return false;
        }
        for (C0966x c0966x : c0966xArr) {
            int spanStart = editable.getSpanStart(c0966x);
            int spanEnd = editable.getSpanEnd(c0966x);
            selectionStart = Math.min(spanStart, selectionStart);
            min = Math.max(spanEnd, min);
        }
        int max3 = Math.max(selectionStart, 0);
        int min2 = Math.min(min, editable.length());
        c1133b.beginBatchEdit();
        editable.delete(max3, min2);
        c1133b.endBatchEdit();
        return true;
    }

    /* renamed from: w */
    public static boolean m1625w() {
        return "Dalvik".equals(System.getProperty("java.vm.name"));
    }

    /* renamed from: x */
    public static boolean m1626x(List list) {
        int i;
        AbstractC1547i.m3505e("elements", list);
        String m4231u0 = AbstractC2005i.m4231u0(new C1495g(new C0936p(0, list), new C0044a(10), 1), " ", new C0044a(11), 30);
        Locale locale = Locale.ROOT;
        String m244q = AbstractC0087a.m244q(locale, "ROOT", m4231u0, locale, "toLowerCase(...)");
        if (AbstractC2049j.m4276G0(m244q, "flow.google", false) || AbstractC2049j.m4276G0(m244q, "labs.google/fx/tools/flow", false)) {
            return true;
        }
        String m1923u0 = AbstractC0929i.m1923u0(list, " ", null, null, new C0044a(12), 30);
        List m1931g0 = AbstractC0930j.m1931g0("what do you want to create", "start creating or drop media", "long live the process", "google flow can make mistakes", "omni 1.1 flash", "generating will use", "new project");
        if (m1931g0.isEmpty()) {
            i = 0;
        } else {
            Iterator it = m1931g0.iterator();
            i = 0;
            while (it.hasNext()) {
                if (AbstractC2049j.m4276G0(m1923u0, (CharSequence) it.next(), false) && (i = i + 1) < 0) {
                    AbstractC0930j.m1933i0();
                    throw null;
                }
            }
        }
        return i >= 2;
    }

    /* renamed from: y */
    public static boolean m1627y(List list) {
        AbstractC1547i.m3505e("elements", list);
        if (m1626x(list)) {
            return false;
        }
        String m4231u0 = AbstractC2005i.m4231u0(new C1495g(new C0936p(0, list), new C0044a(13), 1), " ", new C0044a(14), 30);
        Locale locale = Locale.ROOT;
        String m244q = AbstractC0087a.m244q(locale, "ROOT", m4231u0, locale, "toLowerCase(...)");
        if ((AbstractC2049j.m4276G0(m244q, "google.", false) && (AbstractC2049j.m4276G0(m244q, "/search", false) || AbstractC2049j.m4276G0(m244q, "?q=", false) || AbstractC2049j.m4276G0(m244q, "&q=", false))) || AbstractC2049j.m4276G0(m244q, "google.com/search", false)) {
            return true;
        }
        String m1923u0 = AbstractC0929i.m1923u0(list, " ", null, null, new C0044a(15), 30);
        return AbstractC2049j.m4276G0(m1923u0, "google search results", false) || AbstractC2049j.m4276G0(m1923u0, "search results for", false);
    }

    /* renamed from: B */
    public List m1628B(AccessibilityNodeInfo accessibilityNodeInfo) {
        if (accessibilityNodeInfo == null) {
            return C0938r.f3124b;
        }
        ArrayList arrayList = new ArrayList();
        C1557s c1557s = new C1557s();
        c1557s.f5535b = 1;
        try {
            m1606C(this, arrayList, c1557s, accessibilityNodeInfo);
        } catch (Exception e) {
            AbstractC2059a.m4319c("Error traversing accessibility tree: ", e.getMessage(), "UiGroundingEngine");
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object m1629c(AbstractC1379c abstractC1379c) {
        C0008e c0008e;
        int i;
        try {
            if (abstractC1379c instanceof C0008e) {
                c0008e = (C0008e) abstractC1379c;
                int i3 = c0008e.f23d;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    c0008e.f23d = i3 - Integer.MIN_VALUE;
                    Object obj = c0008e.f21b;
                    EnumC1187a enumC1187a = EnumC1187a.f4024b;
                    i = c0008e.f23d;
                    if (i != 0) {
                        AbstractC0730a.m1569P(obj);
                        JarvisAccessibilityService jarvisAccessibilityService = JarvisAccessibilityService.f4598y;
                        if (jarvisAccessibilityService == null || Build.VERSION.SDK_INT < 30) {
                            return null;
                        }
                        C0010g c0010g = new C0010g(jarvisAccessibilityService, null);
                        c0008e.f23d = 1;
                        obj = AbstractC2168v.m4497A(1500L, c0010g, c0008e);
                        if (obj == enumC1187a) {
                            return enumC1187a;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC0730a.m1569P(obj);
                    }
                    return (Bitmap) obj;
                }
            }
            if (i != 0) {
            }
            return (Bitmap) obj;
        } catch (Exception e) {
            Log.w("JarvisAccessibility", "captureScreenBitmap timed out or failed: " + e.getMessage());
            return null;
        }
        c0008e = new C0008e(this, abstractC1379c);
        Object obj2 = c0008e.f21b;
        EnumC1187a enumC1187a2 = EnumC1187a.f4024b;
        i = c0008e.f23d;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0062 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /* JADX WARN: Type inference failed for: r10v4, types: [byte[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r10v9, types: [byte[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r9v2, types: [byte[], java.io.Serializable] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Serializable m1630d(int i, AbstractC1379c abstractC1379c) {
        C0011h c0011h;
        int i3;
        ?? m1762a;
        Bitmap bitmap;
        if (abstractC1379c instanceof C0011h) {
            c0011h = (C0011h) abstractC1379c;
            int i4 = c0011h.f30e;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c0011h.f30e = i4 - Integer.MIN_VALUE;
                Object obj = c0011h.f28c;
                EnumC1187a enumC1187a = EnumC1187a.f4024b;
                i3 = c0011h.f30e;
                C0752e c0752e = C0852d.f2749s;
                if (i3 != 0) {
                    AbstractC0730a.m1569P(obj);
                    C0852d m1631p = c0752e.m1631p();
                    if (((Boolean) m1631p.f2757g.m4750f()).booleanValue() && (m1762a = m1631p.m1762a(i)) != 0) {
                        return m1762a;
                    }
                    c0011h.f27b = i;
                    c0011h.f30e = 1;
                    obj = m1629c(c0011h);
                    if (obj == enumC1187a) {
                        return enumC1187a;
                    }
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i = c0011h.f27b;
                    AbstractC0730a.m1569P(obj);
                }
                bitmap = (Bitmap) obj;
                if (bitmap != null) {
                    try {
                        float max = 640.0f / Math.max(bitmap.getWidth(), bitmap.getHeight());
                        if (max > 1.0f) {
                            max = 1.0f;
                        }
                        int width = ((int) (bitmap.getWidth() * max)) & (-2);
                        int height = ((int) (bitmap.getHeight() * max)) & (-2);
                        Bitmap createScaledBitmap = (max >= 1.0f || width <= 0 || height <= 0) ? bitmap : Bitmap.createScaledBitmap(bitmap, width, height, true);
                        AbstractC1547i.m3502b(createScaledBitmap);
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        createScaledBitmap.compress(Bitmap.CompressFormat.JPEG, i, byteArrayOutputStream);
                        if (!createScaledBitmap.equals(bitmap)) {
                            createScaledBitmap.recycle();
                        }
                        bitmap.recycle();
                        ?? byteArray = byteArrayOutputStream.toByteArray();
                        Log.d("JarvisAccessibility", "Captured native accessibility screenshot: " + (byteArray.length / 1024) + " KB (" + width + "x" + height + ")");
                        return byteArray;
                    } catch (Exception e) {
                        AbstractC2059a.m4319c("Failed encoding accessibility screenshot to JPEG: ", e.getMessage(), "JarvisAccessibility");
                    }
                }
                return c0752e.m1631p().m1762a(i);
            }
        }
        c0011h = new C0011h(this, abstractC1379c);
        Object obj2 = c0011h.f28c;
        EnumC1187a enumC1187a2 = EnumC1187a.f4024b;
        i3 = c0011h.f30e;
        C0752e c0752e2 = C0852d.f2749s;
        if (i3 != 0) {
        }
        bitmap = (Bitmap) obj2;
        if (bitmap != null) {
        }
        return c0752e2.m1631p().m1762a(i);
    }

    @Override // p127j0.InterfaceC1502e
    /* renamed from: e */
    public void mo90e(int i, Serializable serializable) {
    }

    @Override // p127j0.InterfaceC1502e
    /* renamed from: h */
    public void mo93h() {
    }

    /* renamed from: p */
    public C0852d m1631p() {
        C0852d c0852d = C0852d.f2750t;
        if (c0852d == null) {
            synchronized (this) {
                c0852d = C0852d.f2750t;
                if (c0852d == null) {
                    c0852d = new C0852d();
                    C0852d.f2750t = c0852d;
                }
            }
        }
        return c0852d;
    }

    /* renamed from: q */
    public C0848A m1632q() {
        C0848A c0848a = C0848A.f2734l;
        if (c0848a == null) {
            synchronized (this) {
                c0848a = C0848A.f2734l;
                if (c0848a == null) {
                    c0848a = new C0848A();
                    C0848A.f2734l = c0848a;
                }
            }
        }
        return c0848a;
    }

    /* renamed from: t */
    public Signature[] mo1633t(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }

    /* renamed from: z */
    public boolean mo1634z(CharSequence charSequence) {
        return false;
    }

    public C0752e(View view, int i) {
        switch (i) {
            case Platform.AIX /* 7 */:
                if (Build.VERSION.SDK_INT < 30) {
                    new C0752e(view, 6);
                    break;
                } else {
                    new C0569t(view, 6);
                    break;
                }
        }
    }
}
