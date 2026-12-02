package p019E2;

import android.animation.Animator;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.XmlResourceParser;
import android.graphics.Rect;
import android.os.Handler;
import android.text.Spannable;
import android.text.SpannableString;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.EditText;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.jarvis.assistant.JarvisApp;
import com.jarvis.assistant.data.model.GeminiConstants;
import com.sun.jna.Platform;
import com.sun.jna.win32.DLLCallback;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.AbstractC1547i;
import org.xmlpull.v1.XmlPullParserException;
import p004B.C0031a;
import p004B.C0040j;
import p011C2.C0127n;
import p011C2.C0129p;
import p011C2.C0136w;
import p012D.RunnableC0142c;
import p015D2.AbstractC0170c;
import p017E0.C0176c;
import p020F.C0201d;
import p024G.C0228c;
import p027G2.C0253e;
import p027G2.C0258j;
import p027G2.C0260l;
import p034I1.C0338g;
import p040K2.AbstractC0415l;
import p041L.InterfaceC0420c;
import p045M.C0460f;
import p045M.RunnableC0455a;
import p052O0.AbstractC0496k;
import p052O0.C0498m;
import p055P.AbstractC0508C;
import p055P.AbstractC0521P;
import p055P.C0529Y;
import p055P.C0559o;
import p055P.C0570t0;
import p055P.C0574v0;
import p055P.InterfaceC0561p;
import p058P2.C0607f;
import p058P2.C0608g;
import p075U0.C0752e;
import p089Z.C0958p;
import p089Z.C0965w;
import p089Z.C0966x;
import p089Z.C0968z;
import p089Z.InterfaceC0957o;
import p094a1.InterfaceC0994m;
import p097b0.C1132a;
import p097b0.C1140i;
import p106d0.AbstractComponentCallbacksC1369t;
import p106d0.C1337I;
import p106d0.C1348U;
import p120h.AbstractActivityC1430i;
import p120h.C1440s;
import p120h.LayoutInflaterFactory2C1409B;
import p122h1.C1462l;
import p122h1.C1463m;
import p122h1.C1464n;
import p125i1.InterfaceC1479g;
import p127j0.C1501d;
import p134l.AbstractC1562a;
import p134l.C1566e;
import p135l0.AbstractC1623l0;
import p135l0.C1593T;
import p135l0.C1606d;
import p135l0.C1635r0;
import p135l0.C1641u0;
import p135l0.C1643v0;
import p138m.MenuC1652B;
import p138m.MenuC1668m;
import p142n0.SharedPreferencesC1873b;
import p142n0.SharedPreferencesEditorC1872a;
import p146o0.InterfaceC1904h;
import p146o0.InterfaceC1905i;
import p152p2.C1951c;
import p157r.AbstractC1970a;
import p159r1.AbstractC1978d;
import p159r1.C1979e;
import p159r1.InterfaceC1988n;
import p161s.C2015e;
import p161s.C2021k;
import p163s2.AbstractC2049j;
import p163s2.AbstractC2056q;
import p163s2.AbstractC2057r;
import p168u.C2180f;
import p170u1.AbstractC2197a;
import p170u1.AbstractC2200d;
import p177w1.C2247a;
import p187z.C2378b;
import p187z.C2385i;
import p187z.C2390n;

/* renamed from: E2.c */
/* loaded from: classes.dex */
public final class C0197c implements InterfaceC0561p, InterfaceC0957o, InterfaceC0420c, InterfaceC1905i {

    /* renamed from: b */
    public final /* synthetic */ int f708b;

    /* renamed from: c */
    public Object f709c;

    /* renamed from: d */
    public Object f710d;

    public /* synthetic */ C0197c(int i, Object obj) {
        this.f708b = i;
        this.f710d = obj;
    }

    /* renamed from: d */
    public static String m454d(Class cls) {
        int modifiers = cls.getModifiers();
        if (Modifier.isInterface(modifiers)) {
            return "Interfaces can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Interface name: ".concat(cls.getName());
        }
        if (Modifier.isAbstract(modifiers)) {
            return "Abstract classes can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Class name: ".concat(cls.getName());
        }
        return null;
    }

    /* renamed from: y */
    public static int m455y(int i, int i3) {
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < i; i6++) {
            i4++;
            if (i4 == i3) {
                i5++;
                i4 = 0;
            } else if (i4 > i3) {
                i5++;
                i4 = 1;
            }
        }
        return i4 + 1 > i3 ? i5 + 1 : i5;
    }

    /* renamed from: A */
    public void m456A() {
        ((SparseIntArray) this.f709c).clear();
    }

    /* renamed from: B */
    public boolean m457B(View view) {
        C1593T c1593t = (C1593T) this.f709c;
        int m3566d = c1593t.m3566d();
        int m3565c = c1593t.m3565c();
        int m3564b = c1593t.m3564b(view);
        int m3563a = c1593t.m3563a(view);
        C1641u0 c1641u0 = (C1641u0) this.f710d;
        c1641u0.f5900b = m3566d;
        c1641u0.f5901c = m3565c;
        c1641u0.f5902d = m3564b;
        c1641u0.f5903e = m3563a;
        c1641u0.f5899a = 24579;
        return c1641u0.m3707a();
    }

    /* renamed from: C */
    public void m458C(int i, int i3) {
        int[] iArr = (int[]) this.f709c;
        if (iArr == null || i >= iArr.length) {
            return;
        }
        int i4 = i + i3;
        m489v(i4);
        int[] iArr2 = (int[]) this.f709c;
        System.arraycopy(iArr2, i, iArr2, i4, (iArr2.length - i) - i3);
        Arrays.fill((int[]) this.f709c, i, i4, -1);
        ArrayList arrayList = (ArrayList) this.f710d;
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            C1635r0 c1635r0 = (C1635r0) ((ArrayList) this.f710d).get(size);
            int i5 = c1635r0.f5869b;
            if (i5 >= i) {
                c1635r0.f5869b = i5 + i3;
            }
        }
    }

    /* renamed from: D */
    public void m459D(int i, int i3) {
        int[] iArr = (int[]) this.f709c;
        if (iArr == null || i >= iArr.length) {
            return;
        }
        int i4 = i + i3;
        m489v(i4);
        int[] iArr2 = (int[]) this.f709c;
        System.arraycopy(iArr2, i4, iArr2, i, (iArr2.length - i) - i3);
        int[] iArr3 = (int[]) this.f709c;
        Arrays.fill(iArr3, iArr3.length - i3, iArr3.length, -1);
        ArrayList arrayList = (ArrayList) this.f710d;
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            C1635r0 c1635r0 = (C1635r0) ((ArrayList) this.f710d).get(size);
            int i5 = c1635r0.f5869b;
            if (i5 >= i) {
                if (i5 < i4) {
                    ((ArrayList) this.f710d).remove(size);
                } else {
                    c1635r0.f5869b = i5 - i3;
                }
            }
        }
    }

    /* renamed from: E */
    public void m460E(AbstractC1562a abstractC1562a) {
        C0040j c0040j = (C0040j) this.f709c;
        ((ActionMode.Callback) c0040j.f117b).onDestroyActionMode(c0040j.m149n(abstractC1562a));
        LayoutInflaterFactory2C1409B layoutInflaterFactory2C1409B = (LayoutInflaterFactory2C1409B) this.f710d;
        if (layoutInflaterFactory2C1409B.f5210x != null) {
            layoutInflaterFactory2C1409B.f5199m.getDecorView().removeCallbacks(layoutInflaterFactory2C1409B.f5211y);
        }
        if (layoutInflaterFactory2C1409B.f5209w != null) {
            C0529Y c0529y = layoutInflaterFactory2C1409B.f5212z;
            if (c0529y != null) {
                c0529y.m1240b();
            }
            C0529Y m1213a = AbstractC0521P.m1213a(layoutInflaterFactory2C1409B.f5209w);
            m1213a.m1239a(0.0f);
            layoutInflaterFactory2C1409B.f5212z = m1213a;
            m1213a.m1242d(new C1440s(2, this));
        }
        layoutInflaterFactory2C1409B.f5208v = null;
        ViewGroup viewGroup = layoutInflaterFactory2C1409B.f5164B;
        WeakHashMap weakHashMap = AbstractC0521P.f1916a;
        AbstractC0508C.m1141c(viewGroup);
        layoutInflaterFactory2C1409B.m3328H();
    }

    /* renamed from: F */
    public boolean m461F(AbstractC1562a abstractC1562a, MenuC1668m menuC1668m) {
        ViewGroup viewGroup = ((LayoutInflaterFactory2C1409B) this.f710d).f5164B;
        WeakHashMap weakHashMap = AbstractC0521P.f1916a;
        AbstractC0508C.m1141c(viewGroup);
        C0040j c0040j = (C0040j) this.f709c;
        C1566e m149n = c0040j.m149n(abstractC1562a);
        C2021k c2021k = (C2021k) c0040j.f118c;
        Menu menu = (Menu) c2021k.getOrDefault(menuC1668m, null);
        if (menu == null) {
            menu = new MenuC1652B((Context) c0040j.f120e, menuC1668m);
            c2021k.put(menuC1668m, menu);
        }
        return ((ActionMode.Callback) c0040j.f117b).onPrepareActionMode(m149n, menu);
    }

    /* renamed from: G */
    public void m462G(C0258j c0258j, C0136w c0136w) {
        C0127n c0127n;
        String str;
        C0253e c0253e = c0136w.f583n;
        int i = 1;
        try {
            ((C0607f) this.f710d).m1384a(c0136w, c0253e);
            C0260l m625b = c0253e.m625b();
            C0127n c0127n2 = c0136w.f576g;
            int size = c0127n2.size();
            int i3 = 0;
            boolean z2 = false;
            boolean z3 = false;
            boolean z4 = false;
            boolean z5 = false;
            Integer num = null;
            Integer num2 = null;
            while (i3 < size) {
                if (AbstractC2057r.m4316z0(c0127n2.m278g(i3), "Sec-WebSocket-Extensions")) {
                    String m280i = c0127n2.m280i(i3);
                    int i4 = 0;
                    while (i4 < m280i.length()) {
                        int m370g = AbstractC0170c.m370g(m280i, ',', i4, 0, 4);
                        char c3 = ';';
                        int m369f = AbstractC0170c.m369f(m280i, ';', i4, m370g);
                        String m389z = AbstractC0170c.m389z(m280i, i4, m369f);
                        int i5 = m369f + i;
                        if (m389z.equalsIgnoreCase("permessage-deflate")) {
                            if (z2) {
                                z5 = true;
                            }
                            i4 = i5;
                            while (i4 < m370g) {
                                int m369f2 = AbstractC0170c.m369f(m280i, c3, i4, m370g);
                                int m369f3 = AbstractC0170c.m369f(m280i, '=', i4, m369f2);
                                String m389z2 = AbstractC0170c.m389z(m280i, i4, m369f3);
                                if (m369f3 < m369f2) {
                                    String m389z3 = AbstractC0170c.m389z(m280i, m369f3 + 1, m369f2);
                                    c0127n = c0127n2;
                                    if (m389z3.length() >= 2 && AbstractC2057r.m4312D0(m389z3, "\"", false) && AbstractC2049j.m4279J0(m389z3, "\"")) {
                                        str = m389z3.substring(1, m389z3.length() - 1);
                                        AbstractC1547i.m3504d("substring(...)", str);
                                    } else {
                                        str = m389z3;
                                    }
                                } else {
                                    c0127n = c0127n2;
                                    str = null;
                                }
                                i4 = m369f2 + 1;
                                if (m389z2.equalsIgnoreCase("client_max_window_bits")) {
                                    if (num != null) {
                                        z5 = true;
                                    }
                                    num = str != null ? AbstractC2056q.m4308x0(str) : null;
                                    if (num == null) {
                                        c0127n2 = c0127n;
                                        c3 = ';';
                                        z5 = true;
                                    } else {
                                        c0127n2 = c0127n;
                                        c3 = ';';
                                    }
                                } else {
                                    if (m389z2.equalsIgnoreCase("client_no_context_takeover")) {
                                        if (z3) {
                                            z5 = true;
                                        }
                                        if (str != null) {
                                            z5 = true;
                                        }
                                        c0127n2 = c0127n;
                                        z3 = true;
                                    } else {
                                        if (m389z2.equalsIgnoreCase("server_max_window_bits")) {
                                            if (num2 != null) {
                                                z5 = true;
                                            }
                                            num2 = str != null ? AbstractC2056q.m4308x0(str) : null;
                                            if (num2 != null) {
                                                c0127n2 = c0127n;
                                            }
                                        } else if (m389z2.equalsIgnoreCase("server_no_context_takeover")) {
                                            if (z4) {
                                                z5 = true;
                                            }
                                            if (str != null) {
                                                z5 = true;
                                            }
                                            c0127n2 = c0127n;
                                            z4 = true;
                                        }
                                        c0127n2 = c0127n;
                                        c3 = ';';
                                        z5 = true;
                                    }
                                    c3 = ';';
                                }
                            }
                            i = 1;
                            z2 = true;
                        } else {
                            i4 = i5;
                            i = 1;
                            z5 = true;
                        }
                    }
                }
                i3++;
                c0127n2 = c0127n2;
                i = 1;
            }
            ((C0607f) this.f710d).f2081d = new C0608g(z2, num, z3, num2, z4, z5);
            if (z5 || num != null || (num2 != null && !new C1951c(8, 15, 1).m4195f(num2.intValue()))) {
                C0607f c0607f = (C0607f) this.f710d;
                synchronized (c0607f) {
                    c0607f.f2092o.clear();
                    c0607f.m1385b(1010, "unexpected Sec-WebSocket-Extensions in response header");
                }
            }
            try {
                ((C0607f) this.f710d).m1387d(AbstractC0170c.f646g + " WebSocket " + ((C0129p) ((C0338g) this.f709c).f1171c).m289f(), m625b);
                C0607f c0607f2 = (C0607f) this.f710d;
                c0607f2.f2078a.m105t(c0607f2, c0136w);
                ((C0607f) this.f710d).m1388e();
            } catch (Exception e) {
                ((C0607f) this.f710d).m1386c(e, null);
            }
        } catch (IOException e3) {
            ((C0607f) this.f710d).m1386c(e3, c0136w);
            AbstractC0170c.m366c(c0136w);
            if (c0253e != null) {
                c0253e.m624a(true, true, null);
            }
        }
    }

    /* renamed from: H */
    public void m463H(C0460f c0460f) {
        int i = c0460f.f1713b;
        Handler handler = (Handler) this.f710d;
        C0031a c0031a = (C0031a) this.f709c;
        if (i != 0) {
            handler.post(new RunnableC0455a(i, 0, c0031a));
        } else {
            handler.post(new RunnableC0142c(c0031a, 3, c0460f.f1712a));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:99:0x022b, code lost:
    
        continue;
     */
    /* renamed from: I */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m464I(Context context, XmlResourceParser xmlResourceParser) {
        int eventType;
        C2385i c2385i;
        char c3;
        C2390n c2390n = new C2390n();
        int attributeCount = xmlResourceParser.getAttributeCount();
        for (int i = 0; i < attributeCount; i++) {
            String attributeName = xmlResourceParser.getAttributeName(i);
            String attributeValue = xmlResourceParser.getAttributeValue(i);
            if (attributeName != null && attributeValue != null && "id".equals(attributeName)) {
                int identifier = attributeValue.contains("/") ? context.getResources().getIdentifier(attributeValue.substring(attributeValue.indexOf(47) + 1), "id", context.getPackageName()) : -1;
                if (identifier == -1) {
                    if (attributeValue.length() > 1) {
                        identifier = Integer.parseInt(attributeValue.substring(1));
                    } else {
                        Log.e("ConstraintLayoutStates", "error in parsing id");
                    }
                }
                try {
                    eventType = xmlResourceParser.getEventType();
                    c2385i = null;
                } catch (IOException e) {
                    e.printStackTrace();
                } catch (XmlPullParserException e3) {
                    e3.printStackTrace();
                }
                while (eventType != 1) {
                    if (eventType != 0) {
                        char c4 = 3;
                        if (eventType == 2) {
                            String name = xmlResourceParser.getName();
                            switch (name.hashCode()) {
                                case -2025855158:
                                    if (name.equals("Layout")) {
                                        c4 = 6;
                                        break;
                                    }
                                    c4 = 65535;
                                    break;
                                case -1984451626:
                                    if (name.equals("Motion")) {
                                        c4 = 7;
                                        break;
                                    }
                                    c4 = 65535;
                                    break;
                                case -1962203927:
                                    if (name.equals("ConstraintOverride")) {
                                        c4 = 1;
                                        break;
                                    }
                                    c4 = 65535;
                                    break;
                                case -1269513683:
                                    if (name.equals("PropertySet")) {
                                        c4 = 4;
                                        break;
                                    }
                                    c4 = 65535;
                                    break;
                                case -1238332596:
                                    if (name.equals("Transform")) {
                                        c4 = 5;
                                        break;
                                    }
                                    c4 = 65535;
                                    break;
                                case -71750448:
                                    if (name.equals("Guideline")) {
                                        c4 = 2;
                                        break;
                                    }
                                    c4 = 65535;
                                    break;
                                case 366511058:
                                    if (name.equals("CustomMethod")) {
                                        c4 = '\t';
                                        break;
                                    }
                                    c4 = 65535;
                                    break;
                                case 1331510167:
                                    if (name.equals("Barrier")) {
                                        break;
                                    }
                                    c4 = 65535;
                                    break;
                                case 1791837707:
                                    if (name.equals("CustomAttribute")) {
                                        c4 = '\b';
                                        break;
                                    }
                                    c4 = 65535;
                                    break;
                                case 1803088381:
                                    if (name.equals("Constraint")) {
                                        c4 = 0;
                                        break;
                                    }
                                    c4 = 65535;
                                    break;
                                default:
                                    c4 = 65535;
                                    break;
                            }
                            switch (c4) {
                                case 0:
                                    c2385i = C2390n.m4958d(context, Xml.asAttributeSet(xmlResourceParser), false);
                                    break;
                                case 1:
                                    c2385i = C2390n.m4958d(context, Xml.asAttributeSet(xmlResourceParser), true);
                                    break;
                                case 2:
                                    c2385i = C2390n.m4958d(context, Xml.asAttributeSet(xmlResourceParser), false);
                                    c2385i.f7946d.f7976a = true;
                                    break;
                                case 3:
                                    c2385i = C2390n.m4958d(context, Xml.asAttributeSet(xmlResourceParser), false);
                                    c2385i.f7946d.f7991h0 = 1;
                                    break;
                                case 4:
                                    if (c2385i == null) {
                                        throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                    }
                                    c2385i.f7944b.m4955a(context, Xml.asAttributeSet(xmlResourceParser));
                                    break;
                                case 5:
                                    if (c2385i == null) {
                                        throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                    }
                                    c2385i.f7947e.m4956a(context, Xml.asAttributeSet(xmlResourceParser));
                                    break;
                                case 6:
                                    if (c2385i == null) {
                                        throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                    }
                                    c2385i.f7946d.m4953a(context, Xml.asAttributeSet(xmlResourceParser));
                                    break;
                                case Platform.AIX /* 7 */:
                                    if (c2385i == null) {
                                        throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                    }
                                    c2385i.f7945c.m4954a(context, Xml.asAttributeSet(xmlResourceParser));
                                    break;
                                case Platform.ANDROID /* 8 */:
                                case Platform.GNU /* 9 */:
                                    if (c2385i == null) {
                                        throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                    }
                                    C2378b.m4935a(context, xmlResourceParser, c2385i.f7948f);
                                    break;
                            }
                        } else if (eventType == 3) {
                            String lowerCase = xmlResourceParser.getName().toLowerCase(Locale.ROOT);
                            switch (lowerCase.hashCode()) {
                                case -2075718416:
                                    if (lowerCase.equals("guideline")) {
                                        c3 = 3;
                                        break;
                                    }
                                    c3 = 65535;
                                    break;
                                case -190376483:
                                    if (lowerCase.equals("constraint")) {
                                        c3 = 1;
                                        break;
                                    }
                                    c3 = 65535;
                                    break;
                                case 426575017:
                                    if (lowerCase.equals("constraintoverride")) {
                                        c3 = 2;
                                        break;
                                    }
                                    c3 = 65535;
                                    break;
                                case 2146106725:
                                    if (lowerCase.equals("constraintset")) {
                                        c3 = 0;
                                        break;
                                    }
                                    c3 = 65535;
                                    break;
                                default:
                                    c3 = 65535;
                                    break;
                            }
                            if (c3 == 0) {
                                ((SparseArray) this.f710d).put(identifier, c2390n);
                                return;
                            } else if (c3 == 1 || c3 == 2 || c3 == 3) {
                                c2390n.f8050c.put(Integer.valueOf(c2385i.f7943a), c2385i);
                                c2385i = null;
                            }
                        }
                    } else {
                        xmlResourceParser.getName();
                    }
                    eventType = xmlResourceParser.next();
                }
                ((SparseArray) this.f710d).put(identifier, c2390n);
                return;
            }
        }
    }

    /* renamed from: J */
    public C0559o m465J(AbstractC1623l0 abstractC1623l0, int i) {
        C1643v0 c1643v0;
        C0559o c0559o;
        C2021k c2021k = (C2021k) this.f709c;
        int m4253e = c2021k.m4253e(abstractC1623l0);
        if (m4253e >= 0 && (c1643v0 = (C1643v0) c2021k.m4258j(m4253e)) != null) {
            int i3 = c1643v0.f5907a;
            if ((i3 & i) != 0) {
                int i4 = i3 & (~i);
                c1643v0.f5907a = i4;
                if (i == 4) {
                    c0559o = c1643v0.f5908b;
                } else {
                    if (i != 8) {
                        throw new IllegalArgumentException("Must provide flag PRE or POST");
                    }
                    c0559o = c1643v0.f5909c;
                }
                if ((i4 & 12) == 0) {
                    c2021k.m4257i(m4253e);
                    c1643v0.f5907a = 0;
                    c1643v0.f5908b = null;
                    c1643v0.f5909c = null;
                    C1643v0.f5906d.mo1091c(c1643v0);
                }
                return c0559o;
            }
        }
        return null;
    }

    /* renamed from: K */
    public void m466K(C1462l c1462l) {
        C1463m c1463m = new C1463m(c1462l.f5387a, InterfaceC1479g.class);
        HashMap hashMap = (HashMap) this.f709c;
        if (!hashMap.containsKey(c1463m)) {
            hashMap.put(c1463m, c1462l);
            return;
        }
        C1462l c1462l2 = (C1462l) hashMap.get(c1463m);
        if (c1462l2.equals(c1462l) && c1462l.equals(c1462l2)) {
            return;
        }
        throw new GeneralSecurityException("Attempt to register non-equal PrimitiveConstructor object for already existing object of type: " + c1463m);
    }

    /* renamed from: L */
    public void m467L(InterfaceC0994m interfaceC0994m) {
        if (interfaceC0994m == null) {
            throw new NullPointerException("wrapper must be non-null");
        }
        Class mo2083c = interfaceC0994m.mo2083c();
        HashMap hashMap = (HashMap) this.f710d;
        if (!hashMap.containsKey(mo2083c)) {
            hashMap.put(mo2083c, interfaceC0994m);
            return;
        }
        InterfaceC0994m interfaceC0994m2 = (InterfaceC0994m) hashMap.get(mo2083c);
        if (interfaceC0994m2.equals(interfaceC0994m) && interfaceC0994m.equals(interfaceC0994m2)) {
            return;
        }
        throw new GeneralSecurityException("Attempt to register non-equal PrimitiveWrapper object or input class object for already existing object of type" + mo2083c);
    }

    /* renamed from: M */
    public void m468M(AbstractC1623l0 abstractC1623l0) {
        C1643v0 c1643v0 = (C1643v0) ((C2021k) this.f709c).getOrDefault(abstractC1623l0, null);
        if (c1643v0 == null) {
            return;
        }
        c1643v0.f5907a &= -2;
    }

    /* renamed from: N */
    public void m469N(AbstractC1623l0 abstractC1623l0) {
        C2015e c2015e = (C2015e) this.f710d;
        int m4245f = c2015e.m4245f() - 1;
        while (true) {
            if (m4245f < 0) {
                break;
            }
            if (abstractC1623l0 == c2015e.m4246g(m4245f)) {
                Object[] objArr = c2015e.f6744d;
                Object obj = objArr[m4245f];
                Object obj2 = C2015e.f6741f;
                if (obj != obj2) {
                    objArr[m4245f] = obj2;
                    c2015e.f6742b = true;
                }
            } else {
                m4245f--;
            }
        }
        C1643v0 c1643v0 = (C1643v0) ((C2021k) this.f709c).remove(abstractC1623l0);
        if (c1643v0 != null) {
            c1643v0.f5907a = 0;
            c1643v0.f5908b = null;
            c1643v0.f5909c = null;
            C1643v0.f5906d.mo1091c(c1643v0);
        }
    }

    /* renamed from: O */
    public void m470O(int i, int i3, int i4, int i5) {
        AbstractC1970a abstractC1970a = (AbstractC1970a) this.f710d;
        abstractC1970a.f6633e.set(i, i3, i4, i5);
        Rect rect = abstractC1970a.f6632d;
        super/*android.view.View*/.setPadding(i + rect.left, i3 + rect.top, i4 + rect.right, i5 + rect.bottom);
    }

    @Override // p089Z.InterfaceC0957o
    /* renamed from: a */
    public Object mo471a() {
        return (C0968z) this.f709c;
    }

    @Override // p089Z.InterfaceC0957o
    /* renamed from: b */
    public boolean mo472b(CharSequence charSequence, int i, int i3, C0965w c0965w) {
        if ((c0965w.f3181c & 4) > 0) {
            return true;
        }
        if (((C0968z) this.f709c) == null) {
            this.f709c = new C0968z(charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence));
        }
        ((C0752e) this.f710d).getClass();
        ((C0968z) this.f709c).setSpan(new C0966x(c0965w), i, i3, 33);
        return true;
    }

    @Override // p146o0.InterfaceC1905i
    public void bindTo(InterfaceC1904h interfaceC1904h) {
        AbstractC0415l.m958b(interfaceC1904h, (Object[]) this.f710d);
    }

    /* renamed from: c */
    public void m473c(AbstractC1623l0 abstractC1623l0, C0559o c0559o) {
        C2021k c2021k = (C2021k) this.f709c;
        C1643v0 c1643v0 = (C1643v0) c2021k.getOrDefault(abstractC1623l0, null);
        if (c1643v0 == null) {
            c1643v0 = C1643v0.m3708a();
            c2021k.put(abstractC1623l0, c1643v0);
        }
        c1643v0.f5909c = c0559o;
        c1643v0.f5907a |= 8;
    }

    /* renamed from: e */
    public void m474e() {
        int[] iArr = (int[]) this.f709c;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
        this.f710d = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0099  */
    @Override // p055P.InterfaceC0561p
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C0574v0 mo91f(View view, C0574v0 c0574v0) {
        boolean z2;
        boolean z3;
        C0498m c0498m = (C0498m) this.f710d;
        int i = c0498m.f1870a;
        C0176c c0176c = (C0176c) this.f709c;
        C0570t0 c0570t0 = c0574v0.f2018a;
        C0228c mo1313f = c0570t0.mo1313f(7);
        C0228c mo1313f2 = c0570t0.mo1313f(32);
        int i3 = mo1313f.f822b;
        BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) c0176c.f650b;
        bottomSheetBehavior.f4115w = i3;
        boolean m1119e = AbstractC0496k.m1119e(view);
        int paddingBottom = view.getPaddingBottom();
        int paddingLeft = view.getPaddingLeft();
        int paddingRight = view.getPaddingRight();
        boolean z4 = bottomSheetBehavior.f4107o;
        if (z4) {
            int m1339a = c0574v0.m1339a();
            bottomSheetBehavior.f4114v = m1339a;
            paddingBottom = m1339a + c0498m.f1872c;
        }
        int i4 = c0498m.f1871b;
        boolean z5 = bottomSheetBehavior.f4108p;
        int i5 = mo1313f.f821a;
        if (z5) {
            paddingLeft = (m1119e ? i4 : i) + i5;
        }
        boolean z6 = bottomSheetBehavior.f4109q;
        int i6 = mo1313f.f823c;
        if (z6) {
            if (!m1119e) {
                i = i4;
            }
            paddingRight = i + i6;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        boolean z7 = true;
        if (!bottomSheetBehavior.f4111s || marginLayoutParams.leftMargin == i5) {
            z2 = false;
        } else {
            marginLayoutParams.leftMargin = i5;
            z2 = true;
        }
        if (bottomSheetBehavior.f4112t && marginLayoutParams.rightMargin != i6) {
            marginLayoutParams.rightMargin = i6;
            z2 = true;
        }
        if (bottomSheetBehavior.f4113u) {
            int i7 = marginLayoutParams.topMargin;
            int i8 = mo1313f.f822b;
            if (i7 != i8) {
                marginLayoutParams.topMargin = i8;
                if (z7) {
                    view.setLayoutParams(marginLayoutParams);
                }
                view.setPadding(paddingLeft, view.getPaddingTop(), paddingRight, paddingBottom);
                z3 = c0176c.f649a;
                if (z3) {
                    bottomSheetBehavior.f4105m = mo1313f2.f824d;
                }
                if (!z4 || z3) {
                    bottomSheetBehavior.m2571O();
                }
                return c0574v0;
            }
        }
        z7 = z2;
        if (z7) {
        }
        view.setPadding(paddingLeft, view.getPaddingTop(), paddingRight, paddingBottom);
        z3 = c0176c.f649a;
        if (z3) {
        }
        if (!z4) {
        }
        bottomSheetBehavior.m2571O();
        return c0574v0;
    }

    /* renamed from: g */
    public void m475g(boolean z2) {
        AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t = ((C1337I) this.f710d).f4856v;
        if (abstractComponentCallbacksC1369t != null) {
            abstractComponentCallbacksC1369t.m3286k().f4846l.m475g(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f709c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (!z2) {
                throw null;
            }
            throw null;
        }
    }

    @Override // p146o0.InterfaceC1905i
    public int getArgCount() {
        Object[] objArr = (Object[]) this.f710d;
        if (objArr != null) {
            return objArr.length;
        }
        return 0;
    }

    @Override // p146o0.InterfaceC1905i
    public String getSql() {
        return (String) this.f709c;
    }

    /* renamed from: h */
    public void m476h(boolean z2) {
        C1337I c1337i = (C1337I) this.f710d;
        AbstractActivityC1430i abstractActivityC1430i = c1337i.f4854t.f5061h;
        AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t = c1337i.f4856v;
        if (abstractComponentCallbacksC1369t != null) {
            abstractComponentCallbacksC1369t.m3286k().f4846l.m476h(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f709c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (!z2) {
                throw null;
            }
            throw null;
        }
    }

    /* renamed from: i */
    public void m477i(boolean z2) {
        AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t = ((C1337I) this.f710d).f4856v;
        if (abstractComponentCallbacksC1369t != null) {
            abstractComponentCallbacksC1369t.m3286k().f4846l.m477i(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f709c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (!z2) {
                throw null;
            }
            throw null;
        }
    }

    /* renamed from: j */
    public void m478j(boolean z2) {
        AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t = ((C1337I) this.f710d).f4856v;
        if (abstractComponentCallbacksC1369t != null) {
            abstractComponentCallbacksC1369t.m3286k().f4846l.m478j(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f709c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (!z2) {
                throw null;
            }
            throw null;
        }
    }

    /* renamed from: k */
    public void m479k(boolean z2) {
        AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t = ((C1337I) this.f710d).f4856v;
        if (abstractComponentCallbacksC1369t != null) {
            abstractComponentCallbacksC1369t.m3286k().f4846l.m479k(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f709c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (!z2) {
                throw null;
            }
            throw null;
        }
    }

    @Override // p041L.InterfaceC0420c
    /* renamed from: l */
    public void mo97l() {
        ((Animator) this.f709c).end();
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Animator from operation " + ((C1348U) this.f710d) + " has been canceled.");
        }
    }

    /* renamed from: m */
    public void m480m(boolean z2) {
        AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t = ((C1337I) this.f710d).f4856v;
        if (abstractComponentCallbacksC1369t != null) {
            abstractComponentCallbacksC1369t.m3286k().f4846l.m480m(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f709c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (!z2) {
                throw null;
            }
            throw null;
        }
    }

    /* renamed from: n */
    public void m481n(boolean z2) {
        C1337I c1337i = (C1337I) this.f710d;
        AbstractActivityC1430i abstractActivityC1430i = c1337i.f4854t.f5061h;
        AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t = c1337i.f4856v;
        if (abstractComponentCallbacksC1369t != null) {
            abstractComponentCallbacksC1369t.m3286k().f4846l.m481n(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f709c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (!z2) {
                throw null;
            }
            throw null;
        }
    }

    /* renamed from: o */
    public void m482o(boolean z2) {
        AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t = ((C1337I) this.f710d).f4856v;
        if (abstractComponentCallbacksC1369t != null) {
            abstractComponentCallbacksC1369t.m3286k().f4846l.m482o(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f709c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (!z2) {
                throw null;
            }
            throw null;
        }
    }

    /* renamed from: p */
    public void m483p(boolean z2) {
        AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t = ((C1337I) this.f710d).f4856v;
        if (abstractComponentCallbacksC1369t != null) {
            abstractComponentCallbacksC1369t.m3286k().f4846l.m483p(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f709c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (!z2) {
                throw null;
            }
            throw null;
        }
    }

    /* renamed from: q */
    public void m484q(boolean z2) {
        AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t = ((C1337I) this.f710d).f4856v;
        if (abstractComponentCallbacksC1369t != null) {
            abstractComponentCallbacksC1369t.m3286k().f4846l.m484q(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f709c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (!z2) {
                throw null;
            }
            throw null;
        }
    }

    /* renamed from: r */
    public void m485r(boolean z2) {
        AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t = ((C1337I) this.f710d).f4856v;
        if (abstractComponentCallbacksC1369t != null) {
            abstractComponentCallbacksC1369t.m3286k().f4846l.m485r(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f709c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (!z2) {
                throw null;
            }
            throw null;
        }
    }

    /* renamed from: s */
    public void m486s(boolean z2) {
        AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t = ((C1337I) this.f710d).f4856v;
        if (abstractComponentCallbacksC1369t != null) {
            abstractComponentCallbacksC1369t.m3286k().f4846l.m486s(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f709c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (!z2) {
                throw null;
            }
            throw null;
        }
    }

    /* renamed from: t */
    public void m487t(boolean z2) {
        AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t = ((C1337I) this.f710d).f4856v;
        if (abstractComponentCallbacksC1369t != null) {
            abstractComponentCallbacksC1369t.m3286k().f4846l.m487t(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f709c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (!z2) {
                throw null;
            }
            throw null;
        }
    }

    public String toString() {
        switch (this.f708b) {
            case 6:
                return "Bounds{lower=" + ((C0228c) this.f709c) + " upper=" + ((C0228c) this.f710d) + "}";
            case 22:
                return ((Map) this.f709c).toString();
            case 23:
                String str = "[ ";
                if (((C2180f) this.f709c) != null) {
                    for (int i = 0; i < 9; i++) {
                        str = str + ((C2180f) this.f709c).f7152i[i] + " ";
                    }
                }
                return str + "] " + ((C2180f) this.f709c);
            default:
                return super.toString();
        }
    }

    /* renamed from: u */
    public void m488u(boolean z2) {
        AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t = ((C1337I) this.f710d).f4856v;
        if (abstractComponentCallbacksC1369t != null) {
            abstractComponentCallbacksC1369t.m3286k().f4846l.m488u(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f709c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (!z2) {
                throw null;
            }
            throw null;
        }
    }

    /* renamed from: v */
    public void m489v(int i) {
        int[] iArr = (int[]) this.f709c;
        if (iArr == null) {
            int[] iArr2 = new int[Math.max(i, 10) + 1];
            this.f709c = iArr2;
            Arrays.fill(iArr2, -1);
        } else if (i >= iArr.length) {
            int length = iArr.length;
            while (length <= i) {
                length *= 2;
            }
            int[] iArr3 = new int[length];
            this.f709c = iArr3;
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            int[] iArr4 = (int[]) this.f709c;
            Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
        }
    }

    /* renamed from: w */
    public View m490w(int i, int i3, int i4, int i5) {
        View m3593u;
        C1593T c1593t = (C1593T) this.f709c;
        int m3566d = c1593t.m3566d();
        int m3565c = c1593t.m3565c();
        int i6 = i3 > i ? 1 : -1;
        View view = null;
        while (i != i3) {
            switch (c1593t.f5672a) {
                case 0:
                    m3593u = c1593t.f5673b.m3593u(i);
                    break;
                default:
                    m3593u = c1593t.f5673b.m3593u(i);
                    break;
            }
            int m3564b = c1593t.m3564b(m3593u);
            int m3563a = c1593t.m3563a(m3593u);
            C1641u0 c1641u0 = (C1641u0) this.f710d;
            c1641u0.f5900b = m3566d;
            c1641u0.f5901c = m3565c;
            c1641u0.f5902d = m3564b;
            c1641u0.f5903e = m3563a;
            if (i4 != 0) {
                c1641u0.f5899a = i4;
                if (c1641u0.m3707a()) {
                    return m3593u;
                }
            }
            if (i5 != 0) {
                c1641u0.f5899a = i5;
                if (c1641u0.m3707a()) {
                    view = m3593u;
                }
            }
            i += i6;
        }
        return view;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0083 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0084  */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public InterfaceC1988n m491x(C2247a c2247a) {
        String str;
        InterfaceC1988n c0958p;
        Map map = (Map) this.f709c;
        Type type = c2247a.f7514b;
        if (map.get(type) != null) {
            throw new ClassCastException();
        }
        Class cls = c2247a.f7513a;
        if (map.get(cls) != null) {
            throw new ClassCastException();
        }
        C1501d c1501d = null;
        C1979e c1979e = EnumSet.class.isAssignableFrom(cls) ? new C1979e(type, 0) : cls == EnumMap.class ? new C1979e(type, 1) : null;
        if (c1979e != null) {
            return c1979e;
        }
        AbstractC1978d.m4210e((List) this.f710d);
        if (!Modifier.isAbstract(cls.getModifiers())) {
            try {
                Constructor declaredConstructor = cls.getDeclaredConstructor(null);
                AbstractC2197a abstractC2197a = AbstractC2200d.f7243a;
                try {
                    declaredConstructor.setAccessible(true);
                    str = null;
                } catch (Exception e) {
                    str = "Failed making constructor '" + AbstractC2200d.m4584b(declaredConstructor) + "' accessible; either increase its visibility or write a custom InstanceCreator or TypeAdapter for its declaring type: " + e.getMessage();
                }
                c0958p = str != null ? new C0958p(str, 3) : new C1606d(9, declaredConstructor);
            } catch (NoSuchMethodException unused) {
            }
            if (c0958p == null) {
                return c0958p;
            }
            if (Collection.class.isAssignableFrom(cls)) {
                c1501d = SortedSet.class.isAssignableFrom(cls) ? new C1501d(13) : Set.class.isAssignableFrom(cls) ? new C1501d(14) : Queue.class.isAssignableFrom(cls) ? new C1501d(15) : new C1501d(16);
            } else if (Map.class.isAssignableFrom(cls)) {
                if (ConcurrentNavigableMap.class.isAssignableFrom(cls)) {
                    c1501d = new C1501d(17);
                } else if (ConcurrentMap.class.isAssignableFrom(cls)) {
                    c1501d = new C1501d(18);
                } else if (SortedMap.class.isAssignableFrom(cls)) {
                    c1501d = new C1501d(19);
                } else {
                    if (type instanceof ParameterizedType) {
                        Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
                        Objects.requireNonNull(type2);
                        Type m4206a = AbstractC1978d.m4206a(type2);
                        Class m4212g = AbstractC1978d.m4212g(m4206a);
                        m4206a.hashCode();
                        if (!String.class.isAssignableFrom(m4212g)) {
                            c1501d = new C1501d(20);
                        }
                    }
                    c1501d = new C1501d(21);
                }
            }
            if (c1501d != null) {
                return c1501d;
            }
            String m454d = m454d(cls);
            return m454d != null ? new C0958p(m454d, 2) : new C1606d(8, cls);
        }
        c0958p = null;
        if (c0958p == null) {
        }
    }

    /* renamed from: z */
    public String m492z() {
        String string;
        SharedPreferencesC1873b sharedPreferencesC1873b = (SharedPreferencesC1873b) this.f710d;
        return (sharedPreferencesC1873b == null || (string = sharedPreferencesC1873b.getString("key_youtube_api_key", GeminiConstants.RELEASE_API_KEY)) == null) ? GeminiConstants.RELEASE_API_KEY : string;
    }

    public /* synthetic */ C0197c(int i, boolean z2) {
        this.f708b = i;
    }

    public /* synthetic */ C0197c(Object obj, int i, Object obj2) {
        this.f708b = i;
        this.f709c = obj;
        this.f710d = obj2;
    }

    public /* synthetic */ C0197c(Object obj, Object obj2, int i, boolean z2) {
        this.f708b = i;
        this.f710d = obj;
        this.f709c = obj2;
    }

    public C0197c(JarvisApp jarvisApp) {
        SharedPreferencesC1873b sharedPreferencesC1873b;
        String string;
        this.f708b = 2;
        this.f709c = jarvisApp.getSharedPreferences("jarvis_youtube_prefs", 0);
        try {
            C0201d c0201d = new C0201d(jarvisApp);
            c0201d.m515f();
            sharedPreferencesC1873b = SharedPreferencesC1873b.m4132a(jarvisApp, "jarvis_youtube_secure_prefs", c0201d.m512b());
        } catch (Exception e) {
            Log.e("YouTubePreferences", "Encrypted YouTube API-key storage could not be initialized", e);
            sharedPreferencesC1873b = null;
        }
        this.f710d = sharedPreferencesC1873b;
        SharedPreferences sharedPreferences = (SharedPreferences) this.f709c;
        String string2 = sharedPreferences.getString("key_youtube_api_key", null);
        String obj = string2 != null ? AbstractC2049j.m4303h1(string2).toString() : null;
        obj = obj == null ? GeminiConstants.RELEASE_API_KEY : obj;
        if (obj.length() == 0) {
            return;
        }
        if (sharedPreferencesC1873b == null) {
            sharedPreferences.edit().remove("key_youtube_api_key").commit();
            return;
        }
        try {
            String string3 = sharedPreferencesC1873b.getString("key_youtube_api_key", null);
            if (string3 != null) {
                if (string3.length() == 0) {
                }
                string = sharedPreferencesC1873b.getString("key_youtube_api_key", null);
                if (string == null && string.length() != 0) {
                    sharedPreferences.edit().remove("key_youtube_api_key").commit();
                }
                return;
            }
            SharedPreferencesEditorC1872a sharedPreferencesEditorC1872a = (SharedPreferencesEditorC1872a) sharedPreferencesC1873b.edit();
            sharedPreferencesEditorC1872a.putString("key_youtube_api_key", obj);
            if (!sharedPreferencesEditorC1872a.commit()) {
                throw new IllegalStateException("Check failed.");
            }
            string = sharedPreferencesC1873b.getString("key_youtube_api_key", null);
            if (string == null) {
                return;
            }
            sharedPreferences.edit().remove("key_youtube_api_key").commit();
        } catch (Exception e3) {
            Log.e("YouTubePreferences", "Legacy YouTube API-key migration failed", e3);
        }
    }

    public C0197c(String str, Object[] objArr) {
        this.f708b = 20;
        AbstractC1547i.m3505e("query", str);
        this.f709c = str;
        this.f710d = objArr;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0197c(String str) {
        this(str, (Object[]) null);
        this.f708b = 20;
        AbstractC1547i.m3505e("query", str);
    }

    public C0197c(int i) {
        this.f708b = i;
        switch (i) {
            case DLLCallback.DLL_FPTRS /* 16 */:
                this.f709c = new SparseIntArray();
                this.f710d = new SparseIntArray();
                break;
            case 19:
                this.f709c = new C2021k();
                this.f710d = new C2015e();
                break;
            default:
                this.f709c = new HashMap();
                this.f710d = new HashMap();
                break;
        }
    }

    public C0197c(C1464n c1464n) {
        this.f708b = 14;
        this.f709c = new HashMap(c1464n.f5391a);
        this.f710d = new HashMap(c1464n.f5392b);
    }

    public C0197c(C1337I c1337i) {
        this.f708b = 12;
        this.f709c = new CopyOnWriteArrayList();
        this.f710d = c1337i;
    }

    public C0197c(C1593T c1593t) {
        this.f708b = 18;
        this.f709c = c1593t;
        C1641u0 c1641u0 = new C1641u0();
        c1641u0.f5899a = 0;
        this.f710d = c1641u0;
    }

    public C0197c(Animation animation) {
        this.f708b = 11;
        this.f709c = animation;
        this.f710d = null;
    }

    public C0197c(Animator animator) {
        this.f708b = 11;
        this.f709c = null;
        this.f710d = animator;
    }

    public C0197c(ArrayList arrayList, ArrayList arrayList2) {
        this.f708b = 1;
        int size = arrayList.size();
        this.f709c = new int[size];
        this.f710d = new float[size];
        for (int i = 0; i < size; i++) {
            ((int[]) this.f709c)[i] = ((Integer) arrayList.get(i)).intValue();
            ((float[]) this.f710d)[i] = ((Float) arrayList2.get(i)).floatValue();
        }
    }

    public C0197c(int i, int i3) {
        this.f708b = 1;
        this.f709c = new int[]{i, i3};
        this.f710d = new float[]{0.0f, 1.0f};
    }

    public C0197c(int i, int i3, int i4) {
        this.f708b = 1;
        this.f709c = new int[]{i, i3, i4};
        this.f710d = new float[]{0.0f, 0.5f, 1.0f};
    }

    public C0197c(EditText editText) {
        this.f708b = 9;
        this.f709c = editText;
        C1140i c1140i = new C1140i(editText);
        this.f710d = c1140i;
        editText.addTextChangedListener(c1140i);
        if (C1132a.f3920b == null) {
            synchronized (C1132a.f3919a) {
                try {
                    if (C1132a.f3920b == null) {
                        C1132a c1132a = new C1132a();
                        try {
                            C1132a.f3921c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, C1132a.class.getClassLoader());
                        } catch (Throwable unused) {
                        }
                        C1132a.f3920b = c1132a;
                    }
                } finally {
                }
            }
        }
        editText.setEditableFactory(C1132a.f3920b);
    }
}
