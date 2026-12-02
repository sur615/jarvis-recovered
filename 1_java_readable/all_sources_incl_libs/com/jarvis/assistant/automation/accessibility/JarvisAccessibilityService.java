package com.jarvis.assistant.automation.accessibility;

import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.GestureDescription;
import android.content.Intent;
import android.graphics.Path;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityWindowInfo;
import com.jarvis.assistant.background.JarvisConversationService;
import com.jarvis.assistant.data.model.GeminiConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.AbstractC1547i;
import p002A1.C0007d;
import p002A1.C0012i;
import p002A1.RunnableC0005b;
import p002A1.RunnableC0006c;
import p010C1.AbstractC0087a;
import p016E.AbstractC0173c;
import p075U0.C0752e;
import p088Y1.AbstractC0923c;
import p088Y1.AbstractC0928h;
import p088Y1.AbstractC0929i;
import p088Y1.AbstractC0930j;
import p088Y1.C0921a;
import p092a.AbstractC0979a;
import p135l0.C1606d;
import p163s2.AbstractC2049j;
import p163s2.AbstractC2057r;
import p163s2.C2044e;
import p163s2.EnumC2048i;
import p164t.AbstractC2059a;
import p178w2.AbstractC2265r;
import p178w2.C2269v;
import p178w2.InterfaceC2261n;

/* loaded from: classes.dex */
public final class JarvisAccessibilityService extends AccessibilityService {

    /* renamed from: v */
    public static final C0752e f4595v = new C0752e();

    /* renamed from: w */
    public static final C2269v f4596w;

    /* renamed from: x */
    public static final C1606d f4597x;

    /* renamed from: y */
    public static volatile JarvisAccessibilityService f4598y;

    /* renamed from: z */
    public static volatile C0007d f4599z;

    /* renamed from: b */
    public final Handler f4600b = new Handler(Looper.getMainLooper());

    /* renamed from: c */
    public boolean f4601c;

    /* renamed from: d */
    public String f4602d;

    /* renamed from: e */
    public long f4603e;

    /* renamed from: f */
    public int f4604f;

    /* renamed from: g */
    public boolean f4605g;

    /* renamed from: h */
    public boolean f4606h;

    /* renamed from: i */
    public long f4607i;

    /* renamed from: j */
    public int f4608j;

    /* renamed from: k */
    public boolean f4609k;

    /* renamed from: l */
    public long f4610l;

    /* renamed from: m */
    public boolean f4611m;

    /* renamed from: n */
    public long f4612n;

    /* renamed from: o */
    public boolean f4613o;

    /* renamed from: p */
    public long f4614p;

    /* renamed from: q */
    public boolean f4615q;

    /* renamed from: r */
    public boolean f4616r;

    /* renamed from: s */
    public long f4617s;

    /* renamed from: t */
    public int f4618t;

    /* renamed from: u */
    public volatile boolean f4619u;

    static {
        C2269v m4744b = AbstractC2265r.m4744b(new C0012i(0L, GeminiConstants.RELEASE_API_KEY, 0, 0L));
        f4596w = m4744b;
        f4597x = new C1606d(11, m4744b);
    }

    /* renamed from: A */
    public static AccessibilityNodeInfo m3011A(AccessibilityNodeInfo accessibilityNodeInfo, boolean z2) {
        String str;
        AccessibilityNodeInfo parent;
        AccessibilityNodeInfo m3011A;
        String obj;
        CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
        String str2 = GeminiConstants.RELEASE_API_KEY;
        if (contentDescription == null || (obj = contentDescription.toString()) == null) {
            str = GeminiConstants.RELEASE_API_KEY;
        } else {
            str = obj.toLowerCase(Locale.ROOT);
            AbstractC1547i.m3504d("toLowerCase(...)", str);
        }
        String viewIdResourceName = accessibilityNodeInfo.getViewIdResourceName();
        if (viewIdResourceName != null) {
            str2 = viewIdResourceName.toLowerCase(Locale.ROOT);
            AbstractC1547i.m3504d("toLowerCase(...)", str2);
        }
        if (!AbstractC2049j.m4276G0(str, "profile", false) && !AbstractC2049j.m4276G0(str, "photo", false) && !AbstractC2049j.m4276G0(str, "picture", false) && !AbstractC2049j.m4276G0(str, "avatar", false) && !AbstractC2049j.m4276G0(str, "header", false) && !AbstractC2049j.m4276G0(str, "navigate up", false) && !AbstractC2049j.m4276G0(str, "back", false) && !AbstractC2049j.m4276G0(str2, "picture", false) && !AbstractC2049j.m4276G0(str2, "avatar", false)) {
            if (!z2) {
                if (!accessibilityNodeInfo.isClickable()) {
                }
                return accessibilityNodeInfo;
            }
            if (!accessibilityNodeInfo.isClickable() || ((parent = accessibilityNodeInfo.getParent()) != null && parent.isClickable())) {
                return accessibilityNodeInfo;
            }
            int childCount = accessibilityNodeInfo.getChildCount();
            for (int i = 0; i < childCount; i++) {
                AccessibilityNodeInfo child = accessibilityNodeInfo.getChild(i);
                if (child != null && (m3011A = m3011A(child, z2)) != null) {
                    return m3011A;
                }
            }
        }
        return null;
    }

    /* renamed from: B */
    public static AccessibilityNodeInfo m3012B(AccessibilityNodeInfo accessibilityNodeInfo) {
        String str;
        String str2;
        AccessibilityNodeInfo m3012B;
        String obj;
        String obj2;
        String obj3;
        String obj4;
        CharSequence text = accessibilityNodeInfo.getText();
        String str3 = GeminiConstants.RELEASE_API_KEY;
        if (text == null || (obj3 = text.toString()) == null || (obj4 = AbstractC2049j.m4303h1(obj3).toString()) == null) {
            str = GeminiConstants.RELEASE_API_KEY;
        } else {
            str = obj4.toLowerCase(Locale.ROOT);
            AbstractC1547i.m3504d("toLowerCase(...)", str);
        }
        CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
        if (contentDescription == null || (obj = contentDescription.toString()) == null || (obj2 = AbstractC2049j.m4303h1(obj).toString()) == null) {
            str2 = GeminiConstants.RELEASE_API_KEY;
        } else {
            str2 = obj2.toLowerCase(Locale.ROOT);
            AbstractC1547i.m3504d("toLowerCase(...)", str2);
        }
        String viewIdResourceName = accessibilityNodeInfo.getViewIdResourceName();
        if (viewIdResourceName != null) {
            str3 = viewIdResourceName.toLowerCase(Locale.ROOT);
            AbstractC1547i.m3504d("toLowerCase(...)", str3);
        }
        if (AbstractC2057r.m4315y0(str3, ":id/button1") || str.equals("call") || str.equals("video call") || str.equals("start call") || str.equals("कॉल करें") || str.equals("कॉल") || str2.equals("call") || str2.equals("video call") || str2.equals("start call")) {
            if (accessibilityNodeInfo.isClickable()) {
                return accessibilityNodeInfo;
            }
            AccessibilityNodeInfo parent = accessibilityNodeInfo.getParent();
            if (parent != null && parent.isClickable()) {
                return accessibilityNodeInfo;
            }
        }
        int childCount = accessibilityNodeInfo.getChildCount();
        for (int i = 0; i < childCount; i++) {
            AccessibilityNodeInfo child = accessibilityNodeInfo.getChild(i);
            if (child != null && (m3012B = m3012B(child)) != null) {
                return m3012B;
            }
        }
        return null;
    }

    /* renamed from: C */
    public static AccessibilityNodeInfo m3013C(AccessibilityNodeInfo accessibilityNodeInfo) {
        String str;
        String str2;
        AccessibilityNodeInfo m3013C;
        String obj;
        String obj2;
        CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
        String str3 = GeminiConstants.RELEASE_API_KEY;
        if (contentDescription == null || (obj2 = contentDescription.toString()) == null) {
            str = GeminiConstants.RELEASE_API_KEY;
        } else {
            str = obj2.toLowerCase(Locale.ROOT);
            AbstractC1547i.m3504d("toLowerCase(...)", str);
        }
        CharSequence text = accessibilityNodeInfo.getText();
        if (text == null || (obj = text.toString()) == null) {
            str2 = GeminiConstants.RELEASE_API_KEY;
        } else {
            str2 = obj.toLowerCase(Locale.ROOT);
            AbstractC1547i.m3504d("toLowerCase(...)", str2);
        }
        String viewIdResourceName = accessibilityNodeInfo.getViewIdResourceName();
        if (viewIdResourceName != null) {
            str3 = viewIdResourceName.toLowerCase(Locale.ROOT);
            AbstractC1547i.m3504d("toLowerCase(...)", str3);
        }
        if (str.equals("send") || str.equals("send message") || str2.equals("send") || AbstractC2057r.m4315y0(str3, ":id/send")) {
            return accessibilityNodeInfo;
        }
        int childCount = accessibilityNodeInfo.getChildCount();
        for (int i = 0; i < childCount; i++) {
            AccessibilityNodeInfo child = accessibilityNodeInfo.getChild(i);
            if (child != null && (m3013C = m3013C(child)) != null) {
                return m3013C;
            }
        }
        return null;
    }

    /* renamed from: F */
    public static String m3014F(AccessibilityNodeInfo accessibilityNodeInfo) {
        Iterator it = AbstractC0930j.m1931g0("com.whatsapp:id/entry", "com.whatsapp.w4b:id/entry").iterator();
        while (it.hasNext()) {
            Iterator<AccessibilityNodeInfo> it2 = accessibilityNodeInfo.findAccessibilityNodeInfosByViewId((String) it.next()).iterator();
            while (it2.hasNext()) {
                CharSequence text = it2.next().getText();
                String obj = text != null ? text.toString() : null;
                if (obj != null) {
                    return AbstractC2049j.m4303h1(obj).toString();
                }
            }
        }
        return m3027t(accessibilityNodeInfo);
    }

    /* renamed from: H */
    public static boolean m3015H(AccessibilityNodeInfo accessibilityNodeInfo) {
        String str;
        String viewIdResourceName = accessibilityNodeInfo.getViewIdResourceName();
        if (viewIdResourceName != null) {
            Locale locale = Locale.ROOT;
            str = AbstractC0087a.m244q(locale, "ROOT", viewIdResourceName, locale, "toLowerCase(...)");
        } else {
            str = GeminiConstants.RELEASE_API_KEY;
        }
        return AbstractC2049j.m4276G0(str, "url_bar", false) || AbstractC2049j.m4276G0(str, "omnibox", false) || AbstractC2049j.m4276G0(str, "location_bar", false) || AbstractC2049j.m4276G0(str, "search_box_text", false);
    }

    /* renamed from: I */
    public static boolean m3016I(AccessibilityNodeInfo accessibilityNodeInfo) {
        String str;
        String str2;
        String str3;
        String str4;
        String obj;
        String obj2;
        String obj3;
        CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
        if (contentDescription == null || (obj3 = contentDescription.toString()) == null) {
            str = GeminiConstants.RELEASE_API_KEY;
        } else {
            str = obj3.toLowerCase(Locale.ROOT);
            AbstractC1547i.m3504d("toLowerCase(...)", str);
        }
        String viewIdResourceName = accessibilityNodeInfo.getViewIdResourceName();
        if (viewIdResourceName != null) {
            str2 = viewIdResourceName.toLowerCase(Locale.ROOT);
            AbstractC1547i.m3504d("toLowerCase(...)", str2);
        } else {
            str2 = GeminiConstants.RELEASE_API_KEY;
        }
        CharSequence className = accessibilityNodeInfo.getClassName();
        if (className != null && (obj2 = className.toString()) != null) {
            AbstractC1547i.m3504d("toLowerCase(...)", obj2.toLowerCase(Locale.ROOT));
        }
        if (AbstractC2049j.m4276G0(str, "voice", false) || AbstractC2049j.m4276G0(str, "record", false) || AbstractC2049j.m4276G0(str, "audio", false) || AbstractC2049j.m4276G0(str, "mic", false) || AbstractC2049j.m4276G0(str, "microphone", false) || AbstractC2049j.m4276G0(str, "ptt", false) || AbstractC2049j.m4276G0(str, "hold to", false) || AbstractC2049j.m4276G0(str, "ध्वनि", false) || AbstractC2049j.m4276G0(str, "बोलकर", false) || AbstractC2049j.m4276G0(str2, "voice", false) || AbstractC2049j.m4276G0(str2, "record", false) || AbstractC2049j.m4276G0(str2, "mic", false) || AbstractC2049j.m4276G0(str2, "ptt", false)) {
            return true;
        }
        int childCount = accessibilityNodeInfo.getChildCount();
        for (int i = 0; i < childCount; i++) {
            AccessibilityNodeInfo child = accessibilityNodeInfo.getChild(i);
            if (child != null) {
                CharSequence contentDescription2 = child.getContentDescription();
                if (contentDescription2 == null || (obj = contentDescription2.toString()) == null) {
                    str3 = GeminiConstants.RELEASE_API_KEY;
                } else {
                    str3 = obj.toLowerCase(Locale.ROOT);
                    AbstractC1547i.m3504d("toLowerCase(...)", str3);
                }
                String viewIdResourceName2 = child.getViewIdResourceName();
                if (viewIdResourceName2 != null) {
                    str4 = viewIdResourceName2.toLowerCase(Locale.ROOT);
                    AbstractC1547i.m3504d("toLowerCase(...)", str4);
                } else {
                    str4 = GeminiConstants.RELEASE_API_KEY;
                }
                if (AbstractC2049j.m4276G0(str3, "voice", false) || AbstractC2049j.m4276G0(str3, "record", false) || AbstractC2049j.m4276G0(str3, "audio", false) || AbstractC2049j.m4276G0(str3, "mic", false) || AbstractC2049j.m4276G0(str3, "ptt", false) || AbstractC2049j.m4276G0(str4, "mic", false) || AbstractC2049j.m4276G0(str4, "voice", false)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: K */
    public static String m3017K(AccessibilityNodeInfo accessibilityNodeInfo) {
        String obj;
        CharSequence text = accessibilityNodeInfo.getText();
        if (text != null && (obj = text.toString()) != null) {
            return obj;
        }
        CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
        return contentDescription != null ? contentDescription.toString() : GeminiConstants.RELEASE_API_KEY;
    }

    /* renamed from: V */
    public static final AccessibilityNodeInfo m3018V(JarvisAccessibilityService jarvisAccessibilityService, Rect rect) {
        AccessibilityNodeInfo m3034D = jarvisAccessibilityService.m3034D();
        if (m3034D == null && (m3034D = jarvisAccessibilityService.m3034D()) == null) {
            return null;
        }
        return m3019W(rect, jarvisAccessibilityService, m3034D);
    }

    /* renamed from: W */
    public static final AccessibilityNodeInfo m3019W(Rect rect, JarvisAccessibilityService jarvisAccessibilityService, AccessibilityNodeInfo accessibilityNodeInfo) {
        CharSequence className;
        String obj;
        if (rect == null || rect.width() <= 0) {
            AccessibilityNodeInfo findFocus = accessibilityNodeInfo.findFocus(1);
            if (findFocus != null) {
                return findFocus;
            }
            jarvisAccessibilityService.getClass();
            AccessibilityNodeInfo m3032y = m3032y(accessibilityNodeInfo);
            return m3032y == null ? m3028u(accessibilityNodeInfo) : m3032y;
        }
        jarvisAccessibilityService.getClass();
        for (AccessibilityNodeInfo m3030w = m3030w(accessibilityNodeInfo, rect); m3030w != null; m3030w = m3030w.getParent()) {
            if (m3030w.isEditable() || !((className = m3030w.getClassName()) == null || (obj = className.toString()) == null || !AbstractC2049j.m4276G0(obj, "EditText", true))) {
                return m3030w;
            }
        }
        return null;
    }

    /* renamed from: X */
    public static final boolean m3020X(AccessibilityNodeInfo accessibilityNodeInfo, String str) {
        CharSequence text;
        String obj;
        String obj2 = (accessibilityNodeInfo == null || (text = accessibilityNodeInfo.getText()) == null || (obj = text.toString()) == null) ? null : AbstractC2049j.m4303h1(AbstractC2057r.m4311C0(obj, "\r\n", "\n")).toString();
        if (obj2 == null) {
            obj2 = GeminiConstants.RELEASE_API_KEY;
        }
        return obj2.equals(AbstractC2049j.m4303h1(AbstractC2057r.m4311C0(str, "\r\n", "\n")).toString());
    }

    /* renamed from: a */
    public static final void m3021a(JarvisAccessibilityService jarvisAccessibilityService, AccessibilityNodeInfo accessibilityNodeInfo) {
        jarvisAccessibilityService.getClass();
        for (AccessibilityNodeInfo accessibilityNodeInfo2 = accessibilityNodeInfo; accessibilityNodeInfo2 != null; accessibilityNodeInfo2 = accessibilityNodeInfo2.getParent()) {
            if (accessibilityNodeInfo2.isClickable() && accessibilityNodeInfo2.performAction(16)) {
                return;
            }
        }
        Rect rect = new Rect();
        accessibilityNodeInfo.getBoundsInScreen(rect);
        if (rect.width() <= 0 || rect.height() <= 0) {
            return;
        }
        jarvisAccessibilityService.m3056h(rect.centerX(), rect.centerY());
    }

    /* renamed from: m */
    public static void m3022m(AccessibilityNodeInfo accessibilityNodeInfo, String str, ArrayList arrayList) {
        String str2;
        try {
            String viewIdResourceName = accessibilityNodeInfo.getViewIdResourceName();
            if (viewIdResourceName != null) {
                str2 = viewIdResourceName.toLowerCase(Locale.ROOT);
                AbstractC1547i.m3504d("toLowerCase(...)", str2);
            } else {
                str2 = GeminiConstants.RELEASE_API_KEY;
            }
            if (AbstractC2049j.m4276G0(str2, str, false)) {
                arrayList.add(accessibilityNodeInfo);
            }
            int childCount = accessibilityNodeInfo.getChildCount();
            for (int i = 0; i < childCount; i++) {
                AccessibilityNodeInfo child = accessibilityNodeInfo.getChild(i);
                if (child != null) {
                    m3022m(child, str, arrayList);
                }
            }
        } catch (Exception e) {
            Log.w("JarvisAccessibility", "collectByResourceId exception", e);
        }
    }

    /* renamed from: n */
    public static void m3023n(AccessibilityNodeInfo accessibilityNodeInfo, ArrayList arrayList) {
        CharSequence className;
        CharSequence className2;
        CharSequence className3;
        if (accessibilityNodeInfo.isClickable() && ((((className = accessibilityNodeInfo.getClassName()) != null && AbstractC2049j.m4276G0(className, "ViewGroup", false)) || (((className2 = accessibilityNodeInfo.getClassName()) != null && AbstractC2049j.m4276G0(className2, "RelativeLayout", false)) || ((className3 = accessibilityNodeInfo.getClassName()) != null && AbstractC2049j.m4276G0(className3, "FrameLayout", false)))) && m3017K(accessibilityNodeInfo).length() > 20)) {
            arrayList.add(accessibilityNodeInfo);
        }
        int childCount = accessibilityNodeInfo.getChildCount();
        for (int i = 0; i < childCount; i++) {
            AccessibilityNodeInfo child = accessibilityNodeInfo.getChild(i);
            if (child != null) {
                m3023n(child, arrayList);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0039, code lost:
    
        if (p163s2.AbstractC2049j.m4276G0(r0, r6, false) != false) goto L23;
     */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m3024o(AccessibilityNodeInfo accessibilityNodeInfo, ArrayList arrayList, String str, ArrayList arrayList2) {
        try {
            String lowerCase = m3017K(accessibilityNodeInfo).toLowerCase(Locale.ROOT);
            AbstractC1547i.m3504d("toLowerCase(...)", lowerCase);
            if (!AbstractC2049j.m4286Q0(lowerCase) && !arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (AbstractC2049j.m4276G0(lowerCase, (String) it.next(), false)) {
                        if (str != null) {
                        }
                        if (!accessibilityNodeInfo.isClickable()) {
                            if (accessibilityNodeInfo.isCheckable()) {
                            }
                        }
                        arrayList2.add(accessibilityNodeInfo);
                    }
                }
            }
            int childCount = accessibilityNodeInfo.getChildCount();
            for (int i = 0; i < childCount; i++) {
                AccessibilityNodeInfo child = accessibilityNodeInfo.getChild(i);
                if (child != null) {
                    m3024o(child, arrayList, str, arrayList2);
                }
            }
        } catch (Exception e) {
            Log.w("JarvisAccessibility", "collectMatches exception", e);
        }
    }

    /* renamed from: r */
    public static boolean m3025r(AccessibilityNodeInfo accessibilityNodeInfo, String str) {
        String obj;
        String str2;
        String obj2;
        CharSequence className = accessibilityNodeInfo.getClassName();
        if (className != null && (obj = className.toString()) != null && AbstractC2049j.m4276G0(obj, "EditText", false)) {
            CharSequence text = accessibilityNodeInfo.getText();
            if (text == null || (obj2 = text.toString()) == null || (str2 = AbstractC2049j.m4303h1(obj2).toString()) == null) {
                str2 = GeminiConstants.RELEASE_API_KEY;
            }
            if (AbstractC2049j.m4286Q0(str2)) {
                Bundle bundle = new Bundle();
                bundle.putCharSequence("ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE", str);
                Log.i("JarvisAccessibility", "Injected text into generic EditText: success=" + accessibilityNodeInfo.performAction(2097152, bundle));
                return true;
            }
        }
        int childCount = accessibilityNodeInfo.getChildCount();
        for (int i = 0; i < childCount; i++) {
            AccessibilityNodeInfo child = accessibilityNodeInfo.getChild(i);
            if (child != null && m3025r(child, str)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: s */
    public static AccessibilityNodeInfo m3026s(AccessibilityNodeInfo accessibilityNodeInfo, List list) {
        String str;
        AccessibilityNodeInfo m3026s;
        String obj;
        CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
        if (contentDescription == null || (obj = contentDescription.toString()) == null) {
            str = GeminiConstants.RELEASE_API_KEY;
        } else {
            str = obj.toLowerCase(Locale.ROOT);
            AbstractC1547i.m3504d("toLowerCase(...)", str);
        }
        if (!AbstractC2049j.m4286Q0(str) && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (AbstractC2049j.m4276G0(str, (String) it.next(), false)) {
                    return accessibilityNodeInfo;
                }
            }
        }
        int childCount = accessibilityNodeInfo.getChildCount();
        for (int i = 0; i < childCount; i++) {
            AccessibilityNodeInfo child = accessibilityNodeInfo.getChild(i);
            if (child != null && (m3026s = m3026s(child, list)) != null) {
                return m3026s;
            }
        }
        return null;
    }

    /* renamed from: t */
    public static String m3027t(AccessibilityNodeInfo accessibilityNodeInfo) {
        String m3027t;
        String obj;
        String obj2;
        CharSequence className = accessibilityNodeInfo.getClassName();
        if (className != null && (obj = className.toString()) != null && AbstractC2049j.m4276G0(obj, "EditText", false)) {
            CharSequence text = accessibilityNodeInfo.getText();
            if (text == null || (obj2 = text.toString()) == null) {
                return null;
            }
            return AbstractC2049j.m4303h1(obj2).toString();
        }
        int childCount = accessibilityNodeInfo.getChildCount();
        for (int i = 0; i < childCount; i++) {
            AccessibilityNodeInfo child = accessibilityNodeInfo.getChild(i);
            if (child != null && (m3027t = m3027t(child)) != null) {
                return m3027t;
            }
        }
        return null;
    }

    /* renamed from: u */
    public static AccessibilityNodeInfo m3028u(AccessibilityNodeInfo accessibilityNodeInfo) {
        AccessibilityNodeInfo m3028u;
        CharSequence className;
        String obj;
        if ((accessibilityNodeInfo.isEditable() || !((className = accessibilityNodeInfo.getClassName()) == null || (obj = className.toString()) == null || !AbstractC2049j.m4276G0(obj, "EditText", false))) && !m3015H(accessibilityNodeInfo)) {
            return accessibilityNodeInfo;
        }
        int childCount = accessibilityNodeInfo.getChildCount();
        for (int i = 0; i < childCount; i++) {
            AccessibilityNodeInfo child = accessibilityNodeInfo.getChild(i);
            if (child != null && (m3028u = m3028u(child)) != null) {
                return m3028u;
            }
        }
        return null;
    }

    /* renamed from: v */
    public static AccessibilityNodeInfo m3029v(AccessibilityNodeInfo accessibilityNodeInfo) {
        AccessibilityNodeInfo m3029v;
        String viewIdResourceName = accessibilityNodeInfo.getViewIdResourceName();
        if (viewIdResourceName == null) {
            viewIdResourceName = GeminiConstants.RELEASE_API_KEY;
        }
        AccessibilityNodeInfo accessibilityNodeInfo2 = (AbstractC2049j.m4276G0(viewIdResourceName, "message_text", false) || AbstractC2049j.m4276G0(viewIdResourceName, "conversation_text_row", false)) ? accessibilityNodeInfo : null;
        int childCount = accessibilityNodeInfo.getChildCount();
        for (int i = 0; i < childCount; i++) {
            AccessibilityNodeInfo child = accessibilityNodeInfo.getChild(i);
            if (child != null && (m3029v = m3029v(child)) != null) {
                accessibilityNodeInfo2 = m3029v;
            }
        }
        return accessibilityNodeInfo2;
    }

    /* renamed from: w */
    public static AccessibilityNodeInfo m3030w(AccessibilityNodeInfo accessibilityNodeInfo, Rect rect) {
        AbstractC1547i.m3505e("targetRect", rect);
        return m3031x(new Rect(), rect, accessibilityNodeInfo);
    }

    /* renamed from: x */
    public static final AccessibilityNodeInfo m3031x(Rect rect, Rect rect2, AccessibilityNodeInfo accessibilityNodeInfo) {
        AccessibilityNodeInfo m3031x;
        accessibilityNodeInfo.getBoundsInScreen(rect);
        if (!Rect.intersects(rect, rect2)) {
            return null;
        }
        int childCount = accessibilityNodeInfo.getChildCount();
        while (true) {
            childCount--;
            if (-1 >= childCount) {
                return accessibilityNodeInfo;
            }
            AccessibilityNodeInfo child = accessibilityNodeInfo.getChild(childCount);
            if (child != null && (m3031x = m3031x(rect, rect2, child)) != null) {
                return m3031x;
            }
        }
    }

    /* renamed from: y */
    public static AccessibilityNodeInfo m3032y(AccessibilityNodeInfo accessibilityNodeInfo) {
        AccessibilityNodeInfo m3032y;
        if (accessibilityNodeInfo.isFocused()) {
            return accessibilityNodeInfo;
        }
        int childCount = accessibilityNodeInfo.getChildCount();
        for (int i = 0; i < childCount; i++) {
            AccessibilityNodeInfo child = accessibilityNodeInfo.getChild(i);
            if (child != null && (m3032y = m3032y(child)) != null) {
                return m3032y;
            }
        }
        return null;
    }

    /* renamed from: z */
    public static AccessibilityNodeInfo m3033z(AccessibilityNodeInfo accessibilityNodeInfo) {
        String str;
        AccessibilityNodeInfo parent;
        AccessibilityNodeInfo m3033z;
        String obj;
        String obj2;
        CharSequence text = accessibilityNodeInfo.getText();
        String str2 = GeminiConstants.RELEASE_API_KEY;
        if (text == null || (obj2 = text.toString()) == null) {
            str = GeminiConstants.RELEASE_API_KEY;
        } else {
            str = obj2.toLowerCase(Locale.ROOT);
            AbstractC1547i.m3504d("toLowerCase(...)", str);
        }
        CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
        if (contentDescription != null && (obj = contentDescription.toString()) != null) {
            str2 = obj.toLowerCase(Locale.ROOT);
            AbstractC1547i.m3504d("toLowerCase(...)", str2);
        }
        boolean z2 = AbstractC2049j.m4276G0(str, "subscribed", false) || AbstractC2049j.m4276G0(str2, "subscribed", false);
        if ((str.equals("subscribe") || str2.equals("subscribe")) && !z2 && (accessibilityNodeInfo.isClickable() || ((parent = accessibilityNodeInfo.getParent()) != null && parent.isClickable()))) {
            return accessibilityNodeInfo;
        }
        int childCount = accessibilityNodeInfo.getChildCount();
        for (int i = 0; i < childCount; i++) {
            AccessibilityNodeInfo child = accessibilityNodeInfo.getChild(i);
            if (child != null && (m3033z = m3033z(child)) != null) {
                return m3033z;
            }
        }
        return null;
    }

    /* renamed from: D */
    public final AccessibilityNodeInfo m3034D() {
        Object obj;
        Object obj2;
        AccessibilityNodeInfo rootInActiveWindow = getRootInActiveWindow();
        if (rootInActiveWindow != null) {
            return rootInActiveWindow;
        }
        try {
            List<AccessibilityWindowInfo> windows = getWindows();
            AbstractC1547i.m3504d("getWindows(...)", windows);
            Iterator<T> it = windows.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                AccessibilityWindowInfo accessibilityWindowInfo = (AccessibilityWindowInfo) obj;
                if (accessibilityWindowInfo.getType() == 1 && accessibilityWindowInfo.isFocused()) {
                    break;
                }
            }
            AccessibilityWindowInfo accessibilityWindowInfo2 = (AccessibilityWindowInfo) obj;
            if ((accessibilityWindowInfo2 != null ? accessibilityWindowInfo2.getRoot() : null) != null) {
                return accessibilityWindowInfo2.getRoot();
            }
            List<AccessibilityWindowInfo> windows2 = getWindows();
            AbstractC1547i.m3504d("getWindows(...)", windows2);
            Iterator<T> it2 = windows2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    obj2 = null;
                    break;
                }
                obj2 = it2.next();
                AccessibilityWindowInfo accessibilityWindowInfo3 = (AccessibilityWindowInfo) obj2;
                if (accessibilityWindowInfo3.getType() == 1 && accessibilityWindowInfo3.isActive()) {
                    break;
                }
            }
            AccessibilityWindowInfo accessibilityWindowInfo4 = (AccessibilityWindowInfo) obj2;
            if ((accessibilityWindowInfo4 != null ? accessibilityWindowInfo4.getRoot() : null) != null) {
                return accessibilityWindowInfo4.getRoot();
            }
            return null;
        } catch (Exception e) {
            Log.w("JarvisAccessibility", "Error resolving active root node across windows: " + e.getMessage());
            return null;
        }
    }

    /* renamed from: E */
    public final boolean m3035E() {
        return this.f4619u;
    }

    /* renamed from: G */
    public final boolean m3036G() {
        try {
            List<AccessibilityWindowInfo> windows = getWindows();
            AbstractC1547i.m3504d("getWindows(...)", windows);
            if (windows.isEmpty()) {
                return false;
            }
            Iterator<T> it = windows.iterator();
            while (it.hasNext()) {
                if (((AccessibilityWindowInfo) it.next()).getType() == 2) {
                    return true;
                }
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: J */
    public final boolean m3037J() {
        return m3060l("dislike", new String[]{"like"});
    }

    /* renamed from: L */
    public final boolean m3038L() {
        Object obj;
        AccessibilityNodeInfo rootInActiveWindow = getRootInActiveWindow();
        if (rootInActiveWindow == null) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        m3022m(rootInActiveWindow, "channel", arrayList);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((AccessibilityNodeInfo) next).isClickable()) {
                arrayList2.add(next);
            }
        }
        Iterator it2 = arrayList2.iterator();
        if (it2.hasNext()) {
            Object next2 = it2.next();
            if (it2.hasNext()) {
                int length = m3017K((AccessibilityNodeInfo) next2).length();
                do {
                    Object next3 = it2.next();
                    int length2 = m3017K((AccessibilityNodeInfo) next3).length();
                    if (length > length2) {
                        next2 = next3;
                        length = length2;
                    }
                } while (it2.hasNext());
            }
            obj = next2;
        } else {
            obj = null;
        }
        AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
        return accessibilityNodeInfo != null ? accessibilityNodeInfo.performAction(16) : m3060l("subscribe", new String[]{"channel"});
    }

    /* renamed from: M */
    public final boolean m3039M(Rect rect) {
        CharSequence packageName;
        AbstractC1547i.m3505e("rect", rect);
        if (rect.width() <= 0 || rect.height() <= 0) {
            return false;
        }
        float exactCenterX = rect.exactCenterX();
        float exactCenterY = rect.exactCenterY();
        AccessibilityNodeInfo m3034D = m3034D();
        if (AbstractC1547i.m3501a((m3034D == null || (packageName = m3034D.getPackageName()) == null) ? null : packageName.toString(), "com.android.chrome") && m3056h(exactCenterX, exactCenterY)) {
            return true;
        }
        AccessibilityNodeInfo m3030w = m3034D != null ? m3030w(m3034D, rect) : null;
        while (true) {
            if (m3030w == null) {
                break;
            }
            Rect rect2 = new Rect();
            m3030w.getBoundsInScreen(rect2);
            if (!m3030w.isVisibleToUser() || !m3030w.isClickable() || !rect2.contains((int) exactCenterX, (int) exactCenterY)) {
                m3030w = m3030w.getParent();
            } else if (m3030w.performAction(16)) {
                return true;
            }
        }
        Log.i("JarvisAccessibility", "Using coordinate fallback at (" + exactCenterX + ", " + exactCenterY + ") [bounds: " + rect + "]");
        return m3056h(exactCenterX, exactCenterY);
    }

    /* renamed from: N */
    public final boolean m3040N(String str, String str2) {
        List m1931g0;
        Path path;
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        float f3 = displayMetrics.widthPixels;
        float f4 = displayMetrics.heightPixels;
        Locale locale = Locale.ROOT;
        String lowerCase = str2.toLowerCase(locale);
        AbstractC1547i.m3504d("toLowerCase(...)", lowerCase);
        float f5 = (lowerCase.equals("small") ? 0.18f : lowerCase.equals("large") ? 0.45f : 0.28f) * f4;
        String lowerCase2 = str2.toLowerCase(locale);
        AbstractC1547i.m3504d("toLowerCase(...)", lowerCase2);
        long j = lowerCase2.equals("small") ? 600L : lowerCase2.equals("large") ? 400L : 550L;
        String lowerCase3 = str.toLowerCase(locale);
        AbstractC1547i.m3504d("toLowerCase(...)", lowerCase3);
        int hashCode = lowerCase3.hashCode();
        if (hashCode == 3739) {
            if (lowerCase3.equals("up")) {
                float f6 = f3 * 0.5f;
                float f7 = f4 * 0.42f;
                m1931g0 = AbstractC0930j.m1931g0(Float.valueOf(f6), Float.valueOf(f7), Float.valueOf(f6), Float.valueOf(f7 + f5));
            }
            float f8 = f3 * 0.5f;
            float f9 = f4 * 0.58f;
            m1931g0 = AbstractC0930j.m1931g0(Float.valueOf(f8), Float.valueOf(f9), Float.valueOf(f8), Float.valueOf(f9 - f5));
        } else if (hashCode == 3089570) {
            if (lowerCase3.equals("down")) {
                float f10 = f3 * 0.5f;
                float f11 = f4 * 0.58f;
                m1931g0 = AbstractC0930j.m1931g0(Float.valueOf(f10), Float.valueOf(f11), Float.valueOf(f10), Float.valueOf(f11 - f5));
            }
            float f82 = f3 * 0.5f;
            float f92 = f4 * 0.58f;
            m1931g0 = AbstractC0930j.m1931g0(Float.valueOf(f82), Float.valueOf(f92), Float.valueOf(f82), Float.valueOf(f92 - f5));
        } else if (hashCode != 3317767) {
            if (hashCode == 108511772 && lowerCase3.equals("right")) {
                float f12 = f4 * 0.5f;
                m1931g0 = AbstractC0930j.m1931g0(Float.valueOf(0.25f * f3), Float.valueOf(f12), Float.valueOf(f3 * 0.75f), Float.valueOf(f12));
            }
            float f822 = f3 * 0.5f;
            float f922 = f4 * 0.58f;
            m1931g0 = AbstractC0930j.m1931g0(Float.valueOf(f822), Float.valueOf(f922), Float.valueOf(f822), Float.valueOf(f922 - f5));
        } else {
            if (lowerCase3.equals("left")) {
                float f13 = f4 * 0.5f;
                m1931g0 = AbstractC0930j.m1931g0(Float.valueOf(0.75f * f3), Float.valueOf(f13), Float.valueOf(f3 * 0.25f), Float.valueOf(f13));
            }
            float f8222 = f3 * 0.5f;
            float f9222 = f4 * 0.58f;
            m1931g0 = AbstractC0930j.m1931g0(Float.valueOf(f8222), Float.valueOf(f9222), Float.valueOf(f8222), Float.valueOf(f9222 - f5));
        }
        float floatValue = ((Number) m1931g0.get(0)).floatValue();
        float floatValue2 = ((Number) m1931g0.get(1)).floatValue();
        float floatValue3 = ((Number) m1931g0.get(2)).floatValue();
        float floatValue4 = ((Number) m1931g0.get(3)).floatValue();
        try {
            path = new Path();
            path.moveTo(floatValue, floatValue2);
            path.lineTo(floatValue3, floatValue4);
        } catch (Exception e) {
            e = e;
        }
        try {
            boolean dispatchGesture = dispatchGesture(new GestureDescription.Builder().addStroke(new GestureDescription.StrokeDescription(path, 0L, j)).build(), null, null);
            Log.i("JarvisAccessibility", "Dispatched scroll " + str + " gesture (distance=" + str2 + ", deltaY=" + f5 + ", duration=" + j + "ms): " + dispatchGesture);
            return dispatchGesture;
        } catch (Exception e3) {
            e = e3;
            AbstractC2059a.m4319c("Scroll gesture failed: ", e.getMessage(), "JarvisAccessibility");
            return false;
        }
    }

    /* renamed from: O */
    public final void m3041O(int i) {
        if (!this.f4605g || i > 16) {
            this.f4605g = false;
        } else if (!m3051c() || this.f4608j < 2) {
            this.f4600b.postDelayed(new RunnableC0005b(this, i, 3), i < 4 ? 400L : 700L);
        } else {
            this.f4605g = false;
        }
    }

    /* renamed from: P */
    public final void m3042P(int i) {
        if (!this.f4615q || i > 20) {
            this.f4615q = false;
        } else {
            if (m3052d()) {
                return;
            }
            this.f4600b.postDelayed(new RunnableC0005b(this, i, 4), 550L);
        }
    }

    /* renamed from: Q */
    public final void m3043Q(int i) {
        if (!this.f4601c || i > 12) {
            this.f4601c = false;
            this.f4602d = null;
            return;
        }
        if (m3053e(i) && this.f4604f >= 1) {
            AccessibilityNodeInfo m3034D = m3034D();
            String m3014F = m3034D != null ? m3014F(m3034D) : null;
            if (m3014F == null || AbstractC2049j.m4286Q0(m3014F)) {
                Log.i("JarvisAccessibility", "WhatsApp message sent! Entry field cleared. Ending auto-send polling.");
                this.f4601c = false;
                this.f4602d = null;
                return;
            }
        }
        this.f4600b.postDelayed(new RunnableC0005b(this, i, 2), i < 3 ? 400L : 600L);
    }

    /* renamed from: R */
    public final void m3044R(int i) {
        if (!this.f4613o || i > 8) {
            this.f4613o = false;
        } else {
            if (m3054f(i)) {
                return;
            }
            this.f4600b.postDelayed(new RunnableC0005b(this, i, 0), 450L);
        }
    }

    /* renamed from: S */
    public final void m3045S(int i) {
        if (!this.f4609k || i > 10) {
            this.f4609k = false;
        } else {
            if (m3050b(i)) {
                return;
            }
            this.f4600b.postDelayed(new RunnableC0005b(this, i, 5), 600L);
        }
    }

    /* renamed from: T */
    public final void m3046T(int i) {
        if (!this.f4611m || i > 12) {
            this.f4611m = false;
        } else {
            if (m3055g()) {
                return;
            }
            this.f4600b.postDelayed(new RunnableC0005b(this, i, 1), 500L);
        }
    }

    /* renamed from: U */
    public final boolean m3047U() {
        return m3060l(null, new String[]{"skip ad"});
    }

    /* renamed from: Y */
    public final boolean m3048Y() {
        return m3060l(null, new String[]{"subscribe"});
    }

    /* renamed from: Z */
    public final boolean m3049Z() {
        Object obj = null;
        if (m3060l(null, new String[]{"full screen", "fullscreen"})) {
            return true;
        }
        AccessibilityNodeInfo rootInActiveWindow = getRootInActiveWindow();
        if (rootInActiveWindow == null) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        m3022m(rootInActiveWindow, "fullscreen", arrayList);
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((AccessibilityNodeInfo) next).isClickable()) {
                obj = next;
                break;
            }
        }
        AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
        if (accessibilityNodeInfo == null) {
            return false;
        }
        return accessibilityNodeInfo.performAction(16);
    }

    /* renamed from: b */
    public final boolean m3050b(int i) {
        AccessibilityNodeInfo rootInActiveWindow = getRootInActiveWindow();
        if (rootInActiveWindow == null) {
            return false;
        }
        for (String str : AbstractC0930j.m1931g0("com.google.android.youtube:id/thumbnail", "com.google.android.youtube:id/video_info", "com.google.android.youtube:id/title", "com.google.android.youtube:id/compact_renderer", "app.revanced.android.youtube:id/thumbnail", "app.revanced.android.youtube:id/title")) {
            for (AccessibilityNodeInfo accessibilityNodeInfo : rootInActiveWindow.findAccessibilityNodeInfosByViewId(str)) {
                AbstractC1547i.m3502b(accessibilityNodeInfo);
                if (m3059k(accessibilityNodeInfo)) {
                    Log.i("JarvisAccessibility", "Clicked first YouTube video item by ID: " + str + " (attempt " + i + ")");
                    this.f4609k = false;
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: c */
    public final boolean m3051c() {
        AccessibilityNodeInfo parent;
        AccessibilityNodeInfo m3034D = m3034D();
        boolean z2 = false;
        if (m3034D == null) {
            return false;
        }
        for (String str : AbstractC0930j.m1931g0("android:id/button1", "com.whatsapp:id/ok", "com.whatsapp:id/call_button")) {
            Iterator<AccessibilityNodeInfo> it = m3034D.findAccessibilityNodeInfosByViewId(str).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                AccessibilityNodeInfo next = it.next();
                AbstractC1547i.m3502b(next);
                if (m3059k(next)) {
                    Log.i("JarvisAccessibility", "Clicked call confirmation dialog button: " + str);
                    this.f4608j = this.f4608j + 1;
                    z2 = true;
                    break;
                }
            }
            if (z2) {
                break;
            }
        }
        if (!z2) {
            Iterator<AccessibilityNodeInfo> it2 = m3034D.findAccessibilityNodeInfosByText("Call").iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                AccessibilityNodeInfo next2 = it2.next();
                if (next2.isClickable() || ((parent = next2.getParent()) != null && parent.isClickable())) {
                    if (m3059k(next2)) {
                        Log.i("JarvisAccessibility", "Clicked confirmation dialog button by text 'Call'");
                        this.f4608j++;
                        z2 = true;
                        break;
                    }
                }
            }
        }
        for (String str2 : this.f4606h ? AbstractC0930j.m1931g0("com.whatsapp:id/video_call", "com.whatsapp.w4b:id/video_call", "com.whatsapp:id/menuitem_conversations_call_video") : AbstractC0930j.m1931g0("com.whatsapp:id/voice_call", "com.whatsapp.w4b:id/voice_call", "com.whatsapp:id/menuitem_conversations_call_voice")) {
            Iterator<AccessibilityNodeInfo> it3 = m3034D.findAccessibilityNodeInfosByViewId(str2).iterator();
            while (true) {
                if (!it3.hasNext()) {
                    break;
                }
                AccessibilityNodeInfo next3 = it3.next();
                AbstractC1547i.m3502b(next3);
                if (m3059k(next3)) {
                    Log.i("JarvisAccessibility", "Clicked WhatsApp call button by ID: " + str2 + " (video=" + this.f4606h + ")");
                    this.f4608j = this.f4608j + 1;
                    z2 = true;
                    break;
                }
            }
            if (z2) {
                break;
            }
        }
        if (!z2 && (z2 = m3061p(m3034D, this.f4606h))) {
            this.f4608j++;
        }
        return z2;
    }

    /* renamed from: d */
    public final boolean m3052d() {
        AccessibilityNodeInfo m3026s;
        AccessibilityNodeInfo m3034D = m3034D();
        if (m3034D == null) {
            return false;
        }
        int i = this.f4618t;
        boolean z2 = true;
        if (i == 0) {
            Iterator it = AbstractC0930j.m1931g0("com.whatsapp:id/message_text", "com.whatsapp.w4b:id/message_text", "com.whatsapp:id/conversation_text_row", "com.whatsapp.w4b:id/conversation_text_row").iterator();
            AccessibilityNodeInfo accessibilityNodeInfo = null;
            while (it.hasNext()) {
                List<AccessibilityNodeInfo> findAccessibilityNodeInfosByViewId = m3034D.findAccessibilityNodeInfosByViewId((String) it.next());
                AbstractC1547i.m3502b(findAccessibilityNodeInfosByViewId);
                if (!findAccessibilityNodeInfosByViewId.isEmpty()) {
                    accessibilityNodeInfo = (AccessibilityNodeInfo) AbstractC0929i.m1924v0(findAccessibilityNodeInfosByViewId);
                }
            }
            if (accessibilityNodeInfo == null) {
                accessibilityNodeInfo = m3029v(m3034D);
            }
            if (accessibilityNodeInfo == null) {
                return false;
            }
            boolean performAction = accessibilityNodeInfo.performAction(32);
            if (!performAction) {
                Rect rect = new Rect();
                accessibilityNodeInfo.getBoundsInScreen(rect);
                if (rect.width() > 0 && rect.height() > 0) {
                    float centerX = rect.centerX();
                    float centerY = rect.centerY();
                    try {
                        Path path = new Path();
                        path.moveTo(centerX, centerY);
                        dispatchGesture(new GestureDescription.Builder().addStroke(new GestureDescription.StrokeDescription(path, 0L, 700L)).build(), null, null);
                    } catch (Exception e) {
                        Log.d("JarvisAccessibility", "Long-press gesture failed: " + e.getMessage());
                    }
                    performAction = true;
                }
            }
            if (!performAction) {
                return false;
            }
            Log.i("JarvisAccessibility", "Long-pressed last WhatsApp message bubble");
            this.f4618t = 1;
            return false;
        }
        if (i == 1) {
            Iterator it2 = AbstractC0930j.m1931g0("com.whatsapp:id/menuitem_delete", "com.whatsapp.w4b:id/menuitem_delete").iterator();
            boolean z3 = false;
            while (it2.hasNext()) {
                Iterator<AccessibilityNodeInfo> it3 = m3034D.findAccessibilityNodeInfosByViewId((String) it2.next()).iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        break;
                    }
                    AccessibilityNodeInfo next = it3.next();
                    AbstractC1547i.m3502b(next);
                    if (m3059k(next)) {
                        Log.i("JarvisAccessibility", "Clicked WhatsApp delete icon");
                        z3 = true;
                        break;
                    }
                }
                if (z3) {
                    break;
                }
            }
            if (z3 || (m3026s = m3026s(m3034D, AbstractC0979a.m2020C("delete"))) == null || !m3059k(m3026s)) {
                z2 = z3;
            } else {
                Log.i("JarvisAccessibility", "Clicked WhatsApp delete icon via content description");
            }
            if (!z2) {
                return false;
            }
            this.f4618t = 2;
            return false;
        }
        if (i == 2) {
            String str = this.f4616r ? "Delete for everyone" : "Delete for me";
            boolean m3057i = m3057i(m3034D, str);
            if (!m3057i && this.f4616r) {
                m3057i = m3057i(m3034D, "everyone");
            }
            if (!m3057i && !this.f4616r) {
                m3057i = m3057i(m3034D, "delete for me");
            }
            if (!m3057i) {
                return false;
            }
            Log.i("JarvisAccessibility", "Selected WhatsApp delete option: ".concat(str));
            this.f4618t = 3;
            return false;
        }
        if (i != 3) {
            this.f4615q = false;
        } else {
            if (!m3057i(m3034D, "delete")) {
                List<AccessibilityNodeInfo> findAccessibilityNodeInfosByViewId2 = m3034D.findAccessibilityNodeInfosByViewId("android:id/button1");
                AbstractC1547i.m3504d("findAccessibilityNodeInfosByViewId(...)", findAccessibilityNodeInfosByViewId2);
                if (!findAccessibilityNodeInfosByViewId2.isEmpty()) {
                    for (AccessibilityNodeInfo accessibilityNodeInfo2 : findAccessibilityNodeInfosByViewId2) {
                        AbstractC1547i.m3502b(accessibilityNodeInfo2);
                        if (m3059k(accessibilityNodeInfo2)) {
                        }
                    }
                }
                this.f4615q = false;
            }
            Log.i("JarvisAccessibility", "Confirmed WhatsApp message deletion");
            this.f4615q = false;
        }
        return true;
    }

    /* renamed from: e */
    public final boolean m3053e(int i) {
        String str;
        String str2;
        String obj;
        AccessibilityNodeInfo m3034D = m3034D();
        boolean z2 = false;
        if (m3034D == null) {
            return false;
        }
        String m3014F = m3014F(m3034D);
        if (this.f4604f >= 1) {
            if (m3014F == null || AbstractC2049j.m4286Q0(m3014F)) {
                Log.i("JarvisAccessibility", "WhatsApp message sent successfully (entry is empty). Disarming.");
                this.f4601c = false;
                this.f4602d = null;
                return true;
            }
            Log.d("JarvisAccessibility", "Send already tapped once, waiting for entry to clear (attempt " + i + ")");
            return false;
        }
        if ((m3014F == null || AbstractC2049j.m4286Q0(m3014F)) && (str = this.f4602d) != null && !AbstractC2049j.m4286Q0(str)) {
            Iterator it = AbstractC0930j.m1931g0("com.whatsapp:id/entry", "com.whatsapp.w4b:id/entry").iterator();
            loop2: while (true) {
                if (!it.hasNext()) {
                    m3025r(m3034D, str);
                    break;
                }
                for (AccessibilityNodeInfo accessibilityNodeInfo : m3034D.findAccessibilityNodeInfosByViewId((String) it.next())) {
                    CharSequence text = accessibilityNodeInfo.getText();
                    if (text == null || (obj = text.toString()) == null || (str2 = AbstractC2049j.m4303h1(obj).toString()) == null) {
                        str2 = GeminiConstants.RELEASE_API_KEY;
                    }
                    if (AbstractC2049j.m4286Q0(str2)) {
                        Bundle bundle = new Bundle();
                        bundle.putCharSequence("ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE", str);
                        Log.i("JarvisAccessibility", "Injected text into WhatsApp entry field: success=" + accessibilityNodeInfo.performAction(2097152, bundle));
                        break loop2;
                    }
                }
            }
        }
        String m3014F2 = m3014F(m3034D);
        if (m3014F2 == null || AbstractC2049j.m4286Q0(m3014F2)) {
            Log.d("JarvisAccessibility", "Entry field is empty; skipping send click to prevent clicking mic (attempt " + i + ")");
            return false;
        }
        for (String str3 : AbstractC0930j.m1931g0("com.whatsapp:id/send", "com.whatsapp.w4b:id/send", "com.whatsapp:id/send_btn", "com.whatsapp:id/send_media_button", "com.whatsapp.w4b:id/send_btn")) {
            Iterator<AccessibilityNodeInfo> it2 = m3034D.findAccessibilityNodeInfosByViewId(str3).iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                AccessibilityNodeInfo next = it2.next();
                AbstractC1547i.m3502b(next);
                if (!m3016I(next)) {
                    if (m3059k(next)) {
                        Log.i("JarvisAccessibility", "Successfully clicked WhatsApp send button by ID: " + str3 + " (attempt " + i + ")");
                        this.f4604f = this.f4604f + 1;
                        z2 = true;
                        break;
                    }
                } else {
                    Log.d("JarvisAccessibility", "Ignoring voice/mic node with ID " + str3);
                }
            }
            if (z2) {
                break;
            }
        }
        if (!z2 && (z2 = m3062q(m3034D))) {
            this.f4604f++;
        }
        if (z2) {
            this.f4600b.postDelayed(new RunnableC0006c(this, 2), 300L);
        }
        return z2;
    }

    /* renamed from: f */
    public final boolean m3054f(int i) {
        AccessibilityNodeInfo rootInActiveWindow = getRootInActiveWindow();
        if (rootInActiveWindow == null) {
            return false;
        }
        for (String str : AbstractC0930j.m1931g0("com.google.android.youtube:id/fullscreen_button", "app.revanced.android.youtube:id/fullscreen_button")) {
            for (AccessibilityNodeInfo accessibilityNodeInfo : rootInActiveWindow.findAccessibilityNodeInfosByViewId(str)) {
                AbstractC1547i.m3502b(accessibilityNodeInfo);
                if (m3059k(accessibilityNodeInfo)) {
                    Log.i("JarvisAccessibility", "Clicked YouTube fullscreen button by ID: " + str);
                    this.f4613o = false;
                    return true;
                }
            }
        }
        AccessibilityNodeInfo m3026s = m3026s(rootInActiveWindow, AbstractC0930j.m1931g0("enter full screen", "full screen", "fullscreen"));
        if (m3026s != null && m3059k(m3026s)) {
            Log.i("JarvisAccessibility", "Clicked YouTube fullscreen via content description fallback");
            this.f4613o = false;
            return true;
        }
        if (i <= 3) {
            Rect rect = new Rect();
            rootInActiveWindow.getBoundsInScreen(rect);
            if (rect.width() > 0 && rect.height() > 0) {
                m3056h(rect.centerX(), rect.centerY());
            }
        }
        return false;
    }

    /* renamed from: g */
    public final boolean m3055g() {
        String str;
        String obj;
        String obj2;
        AccessibilityNodeInfo rootInActiveWindow = getRootInActiveWindow();
        if (rootInActiveWindow == null) {
            return false;
        }
        for (String str2 : AbstractC0930j.m1931g0("com.google.android.youtube:id/subscribe_button", "app.revanced.android.youtube:id/subscribe_button")) {
            for (AccessibilityNodeInfo accessibilityNodeInfo : rootInActiveWindow.findAccessibilityNodeInfosByViewId(str2)) {
                CharSequence text = accessibilityNodeInfo.getText();
                String str3 = GeminiConstants.RELEASE_API_KEY;
                if (text == null || (obj2 = text.toString()) == null) {
                    str = GeminiConstants.RELEASE_API_KEY;
                } else {
                    str = obj2.toLowerCase(Locale.ROOT);
                    AbstractC1547i.m3504d("toLowerCase(...)", str);
                }
                CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
                if (contentDescription != null && (obj = contentDescription.toString()) != null) {
                    str3 = obj.toLowerCase(Locale.ROOT);
                    AbstractC1547i.m3504d("toLowerCase(...)", str3);
                }
                if (AbstractC2049j.m4276G0(str, "subscribed", false) || AbstractC2049j.m4276G0(str3, "subscribed", false)) {
                    Log.i("JarvisAccessibility", "Already subscribed to this channel; nothing to do.");
                    this.f4611m = false;
                    return true;
                }
                if (m3059k(accessibilityNodeInfo)) {
                    Log.i("JarvisAccessibility", "Clicked YouTube subscribe button by ID: " + str2);
                    this.f4611m = false;
                    return true;
                }
            }
        }
        AccessibilityNodeInfo m3033z = m3033z(rootInActiveWindow);
        if (m3033z == null || !m3059k(m3033z)) {
            return false;
        }
        Log.i("JarvisAccessibility", "Clicked YouTube subscribe button via tree fallback");
        this.f4611m = false;
        return true;
    }

    /* renamed from: h */
    public final boolean m3056h(float f3, float f4) {
        try {
            Path path = new Path();
            path.moveTo(f3, f4);
            return dispatchGesture(new GestureDescription.Builder().addStroke(new GestureDescription.StrokeDescription(path, 0L, 50L)).build(), null, null);
        } catch (Exception e) {
            Log.d("JarvisAccessibility", "Gesture click at (" + f3 + ", " + f4 + ") failed: " + e.getMessage());
            return false;
        }
    }

    /* renamed from: i */
    public final boolean m3057i(AccessibilityNodeInfo accessibilityNodeInfo, String str) {
        AccessibilityNodeInfo parent;
        for (AccessibilityNodeInfo accessibilityNodeInfo2 : accessibilityNodeInfo.findAccessibilityNodeInfosByText(str)) {
            if (accessibilityNodeInfo2.isClickable() || ((parent = accessibilityNodeInfo2.getParent()) != null && parent.isClickable())) {
                if (m3059k(accessibilityNodeInfo2)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: j */
    public final boolean m3058j() {
        AccessibilityNodeInfo rootInActiveWindow = getRootInActiveWindow();
        if (rootInActiveWindow == null) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        m3023n(rootInActiveWindow, arrayList);
        if (!arrayList.isEmpty()) {
            return ((AccessibilityNodeInfo) AbstractC0929i.m1918p0(arrayList)).performAction(16);
        }
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        m3056h(0.5f * displayMetrics.widthPixels, 0.3f * displayMetrics.heightPixels);
        return true;
    }

    /* renamed from: k */
    public final boolean m3059k(AccessibilityNodeInfo accessibilityNodeInfo) {
        if (accessibilityNodeInfo.isClickable() && accessibilityNodeInfo.performAction(16)) {
            Log.d("JarvisAccessibility", "Programmatic ACTION_CLICK succeeded on node");
            return true;
        }
        AccessibilityNodeInfo parent = accessibilityNodeInfo.getParent();
        for (int i = 0; parent != null && i < 3; i++) {
            if (parent.isClickable() && parent.performAction(16)) {
                Log.d("JarvisAccessibility", "Programmatic ACTION_CLICK succeeded on parent at depth " + i);
                return true;
            }
            parent = parent.getParent();
        }
        Rect rect = new Rect();
        accessibilityNodeInfo.getBoundsInScreen(rect);
        if (rect.width() <= 0 || rect.height() <= 0) {
            return false;
        }
        Log.d("JarvisAccessibility", "Falling back to coordinate gesture tap at center: (" + rect.centerX() + ", " + rect.centerY() + ")");
        return m3056h(rect.centerX(), rect.centerY());
    }

    /* renamed from: l */
    public final boolean m3060l(String str, String[] strArr) {
        String str2;
        try {
            AccessibilityNodeInfo rootInActiveWindow = getRootInActiveWindow();
            if (rootInActiveWindow == null) {
                return false;
            }
            ArrayList arrayList = new ArrayList(strArr.length);
            for (String str3 : strArr) {
                String lowerCase = str3.toLowerCase(Locale.ROOT);
                AbstractC1547i.m3504d("toLowerCase(...)", lowerCase);
                arrayList.add(lowerCase);
            }
            Object obj = null;
            if (str != null) {
                str2 = str.toLowerCase(Locale.ROOT);
                AbstractC1547i.m3504d("toLowerCase(...)", str2);
            } else {
                str2 = null;
            }
            ArrayList arrayList2 = new ArrayList();
            m3024o(rootInActiveWindow, arrayList, str2, arrayList2);
            if (arrayList2.isEmpty()) {
                return false;
            }
            Iterator it = arrayList2.iterator();
            if (it.hasNext()) {
                obj = it.next();
                if (it.hasNext()) {
                    int length = m3017K((AccessibilityNodeInfo) obj).length();
                    do {
                        Object next = it.next();
                        int length2 = m3017K((AccessibilityNodeInfo) next).length();
                        if (length > length2) {
                            obj = next;
                            length = length2;
                        }
                    } while (it.hasNext());
                }
            }
            AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
            if (accessibilityNodeInfo == null) {
                return false;
            }
            return accessibilityNodeInfo.performAction(16);
        } catch (Exception e) {
            Log.w("JarvisAccessibility", "clickNodeMatching exception", e);
            return false;
        }
    }

    @Override // android.accessibilityservice.AccessibilityService
    public final void onAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        int length;
        if (accessibilityEvent == null) {
            return;
        }
        CharSequence packageName = accessibilityEvent.getPackageName();
        Object obj = null;
        String obj2 = packageName != null ? packageName.toString() : null;
        if (obj2 == null) {
            obj2 = GeminiConstants.RELEASE_API_KEY;
        }
        if (AbstractC0928h.m1908d0(new Integer[]{32, 2048, 4194304, 4096}).contains(Integer.valueOf(accessibilityEvent.getEventType()))) {
            C2269v c2269v = f4596w;
            c2269v.m4751g(new C0012i(((C0012i) c2269v.m4750f()).f31a + 1, obj2, accessibilityEvent.getEventType(), System.currentTimeMillis()));
        }
        if (accessibilityEvent.getEventType() == 64) {
            try {
                List<CharSequence> text = accessibilityEvent.getText();
                AbstractC1547i.m3504d("getText(...)", text);
                String m1923u0 = AbstractC0929i.m1923u0(text, " ", null, null, null, 62);
                if (!AbstractC2049j.m4286Q0(m1923u0)) {
                    EnumC2048i[] enumC2048iArr = EnumC2048i.f6873b;
                    Pattern compile = Pattern.compile("\\b(?:OTP|code|verification|passcode|is|pin|password)[^\\d]*(\\d{4,8})\\b", 66);
                    AbstractC1547i.m3504d("compile(...)", compile);
                    Matcher matcher = compile.matcher(m1923u0);
                    AbstractC1547i.m3504d("matcher(...)", matcher);
                    C2044e m2040c = AbstractC0979a.m2040c(matcher, 0, m1923u0);
                    if (m2040c == null) {
                        Pattern compile2 = Pattern.compile("\\b(\\d{4,6})\\b");
                        AbstractC1547i.m3504d("compile(...)", compile2);
                        Matcher matcher2 = compile2.matcher(m1923u0);
                        AbstractC1547i.m3504d("matcher(...)", matcher2);
                        m2040c = AbstractC0979a.m2040c(matcher2, 0, m1923u0);
                    }
                    if (m2040c != null) {
                        List m4274a = m2040c.m4274a();
                        C0921a c0921a = new C0921a((AbstractC0923c) m4274a, ((AbstractC0923c) m4274a).mo1509f());
                        loop0: while (true) {
                            if (!c0921a.hasPrevious()) {
                                break;
                            }
                            Object previous = c0921a.previous();
                            String str = (String) previous;
                            if (!AbstractC2049j.m4286Q0(str)) {
                                for (int i = 0; i < str.length(); i++) {
                                    if (!Character.isDigit(str.charAt(i))) {
                                        break;
                                    }
                                }
                                obj = previous;
                                break loop0;
                            }
                        }
                        String str2 = (String) obj;
                        if (str2 != null && 4 <= (length = str2.length()) && length < 9) {
                            Log.i("JarvisAccessibility", "Auto-detected incoming OTP/code from notification (" + obj2 + "): " + str2);
                            f4599z = new C0007d(System.currentTimeMillis(), str2, obj2);
                        }
                    }
                }
            } catch (Exception e) {
                Log.d("JarvisAccessibility", "Error inspecting notification for OTP: " + e.getMessage());
            }
        }
        if (this.f4601c && (obj2.equals("com.whatsapp") || obj2.equals("com.whatsapp.w4b"))) {
            if (System.currentTimeMillis() - this.f4603e < 14000) {
                m3053e(0);
            } else {
                this.f4601c = false;
            }
        }
        if (this.f4605g && (obj2.equals("com.whatsapp") || obj2.equals("com.whatsapp.w4b"))) {
            if (System.currentTimeMillis() - this.f4607i < 14000) {
                m3051c();
            } else {
                this.f4605g = false;
            }
        }
        if (this.f4609k && (obj2.equals("com.google.android.youtube") || obj2.equals("app.revanced.android.youtube"))) {
            if (System.currentTimeMillis() - this.f4610l < 10000) {
                m3050b(0);
            } else {
                this.f4609k = false;
            }
        }
        if (this.f4611m && (obj2.equals("com.google.android.youtube") || obj2.equals("app.revanced.android.youtube"))) {
            if (System.currentTimeMillis() - this.f4612n < 10000) {
                m3055g();
            } else {
                this.f4611m = false;
            }
        }
        if (this.f4613o && (obj2.equals("com.google.android.youtube") || obj2.equals("app.revanced.android.youtube"))) {
            if (System.currentTimeMillis() - this.f4614p < 8000) {
                m3054f(1);
            } else {
                this.f4613o = false;
            }
        }
        if (this.f4615q) {
            if (obj2.equals("com.whatsapp") || obj2.equals("com.whatsapp.w4b")) {
                if (System.currentTimeMillis() - this.f4617s < 15000) {
                    m3052d();
                } else {
                    this.f4615q = false;
                }
            }
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        if (f4598y == this) {
            f4598y = null;
        }
        super.onDestroy();
    }

    @Override // android.accessibilityservice.AccessibilityService
    public final void onInterrupt() {
        Log.w("JarvisAccessibility", "JarvisAccessibilityService interrupted");
    }

    @Override // android.accessibilityservice.AccessibilityService
    public final void onServiceConnected() {
        super.onServiceConnected();
        f4598y = this;
        Log.i("JarvisAccessibility", "JarvisAccessibilityService connected and active");
        try {
            if (((Boolean) ((C2269v) ((InterfaceC2261n) JarvisConversationService.f4622E0.f5726c)).m4750f()).booleanValue() || ((Boolean) ((C2269v) ((InterfaceC2261n) JarvisConversationService.f4624G0.f5726c)).m4750f()).booleanValue()) {
                return;
            }
            Intent intent = new Intent(this, (Class<?>) JarvisConversationService.class);
            intent.setAction("com.jarvis.assistant.ENTER_STANDBY");
            AbstractC0173c.m397b(this, intent);
            Log.i("JarvisAccessibility", "JarvisAccessibilityService ensured JarvisConversationService is running in standby");
        } catch (Exception e) {
            AbstractC2059a.m4319c("Failed to start JarvisConversationService from accessibility service: ", e.getMessage(), "JarvisAccessibility");
        }
    }

    /* renamed from: p */
    public final boolean m3061p(AccessibilityNodeInfo accessibilityNodeInfo, boolean z2) {
        String str;
        String obj;
        CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
        if (contentDescription == null || (obj = contentDescription.toString()) == null) {
            str = GeminiConstants.RELEASE_API_KEY;
        } else {
            str = obj.toLowerCase(Locale.ROOT);
            AbstractC1547i.m3504d("toLowerCase(...)", str);
        }
        if ((AbstractC2049j.m4276G0(str, z2 ? "video call" : "voice call", false) || (!z2 && (str.equals("call") || AbstractC2049j.m4276G0(str, "audio call", false)))) && m3059k(accessibilityNodeInfo)) {
            Log.i("JarvisAccessibility", "Clicked call button by content description: ".concat(str));
            return true;
        }
        int childCount = accessibilityNodeInfo.getChildCount();
        for (int i = 0; i < childCount; i++) {
            AccessibilityNodeInfo child = accessibilityNodeInfo.getChild(i);
            if (child != null && m3061p(child, z2)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0041, code lost:
    
        if (r0.equals("send message") != false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0063, code lost:
    
        if (m3059k(r6) == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0065, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004a, code lost:
    
        if (r0.equals("send") == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0053, code lost:
    
        if (r0.equals("enviar") == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005c, code lost:
    
        if (r0.equals("भेजें") == false) goto L32;
     */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m3062q(AccessibilityNodeInfo accessibilityNodeInfo) {
        String str;
        String obj;
        if (m3016I(accessibilityNodeInfo)) {
            return false;
        }
        CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
        String str2 = GeminiConstants.RELEASE_API_KEY;
        if (contentDescription == null || (obj = contentDescription.toString()) == null) {
            str = GeminiConstants.RELEASE_API_KEY;
        } else {
            str = obj.toLowerCase(Locale.ROOT);
            AbstractC1547i.m3504d("toLowerCase(...)", str);
        }
        String viewIdResourceName = accessibilityNodeInfo.getViewIdResourceName();
        if (viewIdResourceName != null) {
            str2 = viewIdResourceName.toLowerCase(Locale.ROOT);
            AbstractC1547i.m3504d("toLowerCase(...)", str2);
        }
        switch (str.hashCode()) {
            case -2052545859:
                break;
            case -1298216371:
                break;
            case 3526536:
                break;
            case 1247961967:
                break;
            default:
                if ((AbstractC2057r.m4315y0(str2, "/send") || AbstractC2057r.m4315y0(str2, "/send_btn") || AbstractC2057r.m4315y0(str2, "/send_button") || AbstractC2057r.m4315y0(str2, "/send_media_button")) && m3059k(accessibilityNodeInfo)) {
                    return true;
                }
                int childCount = accessibilityNodeInfo.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    AccessibilityNodeInfo child = accessibilityNodeInfo.getChild(i);
                    if (child != null && m3062q(child)) {
                        return true;
                    }
                }
                return false;
        }
    }
}
