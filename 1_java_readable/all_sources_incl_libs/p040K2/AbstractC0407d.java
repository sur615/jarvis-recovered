package p040K2;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.net.Uri;
import android.os.Build;
import android.provider.ContactsContract;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import com.jarvis.assistant.R;
import com.jarvis.assistant.data.model.GeminiConstants;
import java.io.IOException;
import java.lang.reflect.Method;
import java.net.IDN;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.GregorianCalendar;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.AbstractC1547i;
import kotlin.jvm.internal.AbstractC1561w;
import p002A1.AbstractC0015l;
import p004B.C0031a;
import p006B1.C0059p;
import p010C1.AbstractC0087a;
import p011C2.C0123j;
import p011C2.EnumC0134u;
import p015D2.AbstractC0170c;
import p024G.C0231f;
import p026G1.C0247h;
import p028H.AbstractC0265a;
import p055P.AbstractC0521P;
import p055P.InterfaceC0530Z;
import p062Q2.C0686h;
import p063R.AbstractC0705a;
import p070S2.AbstractC0730a;
import p075U0.C0767t;
import p077V.InterfaceC0785j;
import p079V1.C0818j;
import p079V1.C0819k;
import p079V1.C0820l;
import p079V1.C0821m;
import p079V1.C0822n;
import p079V1.C0823o;
import p079V1.C0824p;
import p088Y1.AbstractC0929i;
import p088Y1.AbstractC0930j;
import p088Y1.AbstractC0931k;
import p088Y1.C0927g;
import p088Y1.C0938r;
import p088Y1.C0940t;
import p092a.AbstractC0979a;
import p096b.InterfaceC1105A;
import p099b2.C1176j;
import p099b2.InterfaceC1170d;
import p099b2.InterfaceC1175i;
import p103c2.C1188b;
import p103c2.C1189c;
import p103c2.C1190d;
import p103c2.C1191e;
import p108d2.AbstractC1377a;
import p108d2.AbstractC1379c;
import p120h.AbstractActivityC1430i;
import p133k2.InterfaceC1528l;
import p133k2.InterfaceC1532p;
import p163s2.AbstractC2049j;
import p163s2.AbstractC2057r;
import p164t.AbstractC2059a;

/* renamed from: K2.d */
/* loaded from: classes.dex */
public abstract class AbstractC0407d implements InterfaceC0530Z, InterfaceC0785j {

    /* renamed from: a */
    public static Class f1464a;

    /* renamed from: b */
    public static Method f1465b;

    /* renamed from: c */
    public static Method f1466c;

    /* renamed from: d */
    public static Method f1467d;

    /* renamed from: e */
    public static Method f1468e;

    /* renamed from: A */
    public static ColorStateList m858A(Context context, C0247h c0247h, int i) {
        int resourceId;
        ColorStateList m961c0;
        TypedArray typedArray = (TypedArray) c0247h.f886c;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (m961c0 = AbstractC0415l.m961c0(context, resourceId)) == null) ? c0247h.m600k(i) : m961c0;
    }

    /* renamed from: B */
    public static ColorStateList m859B(Context context, TypedArray typedArray, int i) {
        int resourceId;
        ColorStateList m961c0;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (m961c0 = AbstractC0415l.m961c0(context, resourceId)) == null) ? typedArray.getColorStateList(i) : m961c0;
    }

    /* renamed from: C */
    public static ColorStateList m860C(Drawable drawable) {
        ColorStateList colorStateList;
        if (drawable instanceof ColorDrawable) {
            return ColorStateList.valueOf(((ColorDrawable) drawable).getColor());
        }
        if (Build.VERSION.SDK_INT < 29 || !AbstractC0015l.m57r(drawable)) {
            return null;
        }
        colorStateList = AbstractC0015l.m44e(drawable).getColorStateList();
        return colorStateList;
    }

    /* renamed from: F */
    public static Drawable m861F(Context context, TypedArray typedArray, int i) {
        int resourceId;
        Drawable m962d0;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (m962d0 = AbstractC0415l.m962d0(context, resourceId)) == null) ? typedArray.getDrawable(i) : m962d0;
    }

    /* renamed from: G */
    public static Set m862G() {
        try {
            Object invoke = Class.forName("android.text.EmojiConsistency").getMethod("getEmojiConsistencySet", null).invoke(null, null);
            if (invoke == null) {
                return Collections.emptySet();
            }
            Set set = (Set) invoke;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                if (!(it.next() instanceof int[])) {
                    return Collections.emptySet();
                }
            }
            return set;
        } catch (Throwable unused) {
            return Collections.emptySet();
        }
    }

    /* renamed from: J */
    public static float m863J(int i, String[] strArr) {
        float parseFloat = Float.parseFloat(strArr[i]);
        if (parseFloat >= 0.0f && parseFloat <= 1.0f) {
            return parseFloat;
        }
        throw new IllegalArgumentException("Motion easing control point value must be between 0 and 1; instead got: " + parseFloat);
    }

    /* renamed from: S */
    public static InterfaceC1170d m864S(InterfaceC1170d interfaceC1170d) {
        InterfaceC1170d intercepted;
        AbstractC1547i.m3505e("<this>", interfaceC1170d);
        AbstractC1379c abstractC1379c = interfaceC1170d instanceof AbstractC1379c ? (AbstractC1379c) interfaceC1170d : null;
        return (abstractC1379c == null || (intercepted = abstractC1379c.intercepted()) == null) ? interfaceC1170d : intercepted;
    }

    /* renamed from: U */
    public static boolean m865U(Context context) {
        return context.getResources().getConfiguration().fontScale >= 1.3f;
    }

    /* renamed from: V */
    public static boolean m866V(String str, String str2) {
        return str.startsWith(str2.concat("(")) && str.endsWith(")");
    }

    /* renamed from: W */
    public static boolean m867W(byte b3) {
        return b3 > -65;
    }

    /* renamed from: Y */
    public static boolean m868Y() {
        return C0408e.f1469d;
    }

    /* renamed from: a0 */
    public static void m869a0(EditorInfo editorInfo, InputConnection inputConnection, TextView textView) {
        if (inputConnection == null || editorInfo.hintText != null) {
            return;
        }
        for (ViewParent parent = textView.getParent(); parent instanceof View; parent = parent.getParent()) {
        }
    }

    /* renamed from: d */
    public static void m870d(StringBuilder sb, Object obj, InterfaceC1528l interfaceC1528l) {
        if (interfaceC1528l != null) {
            sb.append((CharSequence) interfaceC1528l.invoke(obj));
            return;
        }
        if (obj == null ? true : obj instanceof CharSequence) {
            sb.append((CharSequence) obj);
        } else if (obj instanceof Character) {
            sb.append(((Character) obj).charValue());
        } else {
            sb.append((CharSequence) String.valueOf(obj));
        }
    }

    /* renamed from: e */
    public static void m871e(TextInputLayout textInputLayout, CheckableImageButton checkableImageButton, ColorStateList colorStateList, PorterDuff.Mode mode) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (drawable != null) {
            drawable = drawable.mutate();
            if (colorStateList == null || !colorStateList.isStateful()) {
                AbstractC0265a.m675h(drawable, colorStateList);
            } else {
                int[] drawableState = textInputLayout.getDrawableState();
                int[] drawableState2 = checkableImageButton.getDrawableState();
                int length = drawableState.length;
                int[] copyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
                System.arraycopy(drawableState2, 0, copyOf, length, drawableState2.length);
                AbstractC0265a.m675h(drawable, ColorStateList.valueOf(colorStateList.getColorForState(copyOf, colorStateList.getDefaultColor())));
            }
            if (mode != null) {
                AbstractC0265a.m676i(drawable, mode);
            }
        }
        if (checkableImageButton.getDrawable() != drawable) {
            checkableImageButton.setImageDrawable(drawable);
        }
    }

    /* renamed from: f0 */
    public static long m872f0(int i, String str) {
        int m890t = m890t(str, 0, i, false);
        Matcher matcher = C0123j.f454m.matcher(str);
        int i3 = -1;
        int i4 = -1;
        int i5 = -1;
        int i6 = -1;
        int i7 = -1;
        int i8 = -1;
        while (m890t < i) {
            int m890t2 = m890t(str, m890t + 1, i, true);
            matcher.region(m890t, m890t2);
            if (i4 == -1 && matcher.usePattern(C0123j.f454m).matches()) {
                String group = matcher.group(1);
                AbstractC1547i.m3504d("matcher.group(1)", group);
                i4 = Integer.parseInt(group);
                String group2 = matcher.group(2);
                AbstractC1547i.m3504d("matcher.group(2)", group2);
                i7 = Integer.parseInt(group2);
                String group3 = matcher.group(3);
                AbstractC1547i.m3504d("matcher.group(3)", group3);
                i8 = Integer.parseInt(group3);
            } else if (i5 == -1 && matcher.usePattern(C0123j.f453l).matches()) {
                String group4 = matcher.group(1);
                AbstractC1547i.m3504d("matcher.group(1)", group4);
                i5 = Integer.parseInt(group4);
            } else {
                if (i6 == -1) {
                    Pattern pattern = C0123j.f452k;
                    if (matcher.usePattern(pattern).matches()) {
                        String group5 = matcher.group(1);
                        AbstractC1547i.m3504d("matcher.group(1)", group5);
                        Locale locale = Locale.US;
                        String m244q = AbstractC0087a.m244q(locale, "US", group5, locale, "this as java.lang.String).toLowerCase(locale)");
                        String pattern2 = pattern.pattern();
                        AbstractC1547i.m3504d("MONTH_PATTERN.pattern()", pattern2);
                        i6 = AbstractC2049j.m4284O0(pattern2, m244q, 0, false, 6) / 4;
                    }
                }
                if (i3 == -1 && matcher.usePattern(C0123j.f451j).matches()) {
                    String group6 = matcher.group(1);
                    AbstractC1547i.m3504d("matcher.group(1)", group6);
                    i3 = Integer.parseInt(group6);
                }
            }
            m890t = m890t(str, m890t2 + 1, i, false);
        }
        if (70 <= i3 && i3 < 100) {
            i3 += 1900;
        }
        if (i3 >= 0 && i3 < 70) {
            i3 += 2000;
        }
        if (i3 < 1601) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (i6 == -1) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (1 > i5 || i5 >= 32) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (i4 < 0 || i4 >= 24) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (i7 < 0 || i7 >= 60) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (i8 < 0 || i8 >= 60) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar(AbstractC0170c.f644e);
        gregorianCalendar.setLenient(false);
        gregorianCalendar.set(1, i3);
        gregorianCalendar.set(2, i6 - 1);
        gregorianCalendar.set(5, i5);
        gregorianCalendar.set(11, i4);
        gregorianCalendar.set(12, i7);
        gregorianCalendar.set(13, i8);
        gregorianCalendar.set(14, 0);
        return gregorianCalendar.getTimeInMillis();
    }

    /* renamed from: h */
    public static AbstractC0979a m873h(Context context, String str) {
        Object obj;
        AbstractC1547i.m3505e("spokenName", str);
        if (AbstractC0415l.m966h(context, "android.permission.READ_CONTACTS") != 0) {
            return C0820l.f2649g;
        }
        if (AbstractC0415l.m966h(context, "android.permission.CALL_PHONE") != 0) {
            return C0819k.f2648g;
        }
        String obj2 = AbstractC2049j.m4303h1(str).toString();
        if (obj2.length() == 0) {
            return new C0822n(str);
        }
        StringBuilder sb = new StringBuilder();
        int length = obj2.length();
        for (int i = 0; i < length; i++) {
            char charAt = obj2.charAt(i);
            if (Character.isDigit(charAt) || charAt == '+') {
                sb.append(charAt);
            }
        }
        String sb2 = sb.toString();
        AbstractC1547i.m3504d("toString(...)", sb2);
        if (sb2.length() >= 3) {
            for (int i3 = 0; i3 < obj2.length(); i3++) {
                char charAt2 = obj2.charAt(i3);
                if (Character.isDigit(charAt2) || charAt2 == '+' || charAt2 == ' ' || charAt2 == '-' || charAt2 == '(' || charAt2 == ')') {
                }
            }
            return m874h0(context, new C0824p(obj2, sb2));
        }
        List m895x = m895x(context, str);
        if (m895x.isEmpty()) {
            return new C0822n(str);
        }
        ArrayList arrayList = new ArrayList(AbstractC0931k.m1935k0(m895x));
        Iterator it = m895x.iterator();
        while (it.hasNext()) {
            String lowerCase = ((C0824p) it.next()).f2654a.toLowerCase(Locale.ROOT);
            AbstractC1547i.m3504d("toLowerCase(...)", lowerCase);
            arrayList.add(lowerCase);
        }
        if (AbstractC0929i.m1916n0(arrayList).size() <= 1) {
            return m874h0(context, (C0824p) AbstractC0929i.m1918p0(m895x));
        }
        String m877k = m877k(str);
        Iterator it2 = m895x.iterator();
        while (true) {
            if (!it2.hasNext()) {
                obj = null;
                break;
            }
            obj = it2.next();
            String lowerCase2 = ((C0824p) obj).f2654a.toLowerCase(Locale.ROOT);
            AbstractC1547i.m3504d("toLowerCase(...)", lowerCase2);
            if (lowerCase2.equals(m877k)) {
                break;
            }
        }
        C0824p c0824p = (C0824p) obj;
        return c0824p != null ? m874h0(context, c0824p) : new C0821m(str, m895x);
    }

    /* renamed from: h0 */
    public static AbstractC0979a m874h0(Context context, C0824p c0824p) {
        try {
            Intent intent = new Intent("android.intent.action.CALL", Uri.parse("tel:" + Uri.encode(c0824p.f2655b)));
            intent.addFlags(268435456);
            AbstractC0415l.m937G0(context, intent);
            return new C0823o(c0824p);
        } catch (Exception e) {
            AbstractC2059a.m4320d("Failed to place call to ", c0824p.f2654a, "ContactCaller", e);
            return C0818j.f2647g;
        }
    }

    /* renamed from: i0 */
    public static void m875i0(TextInputLayout textInputLayout, CheckableImageButton checkableImageButton, ColorStateList colorStateList) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (checkableImageButton.getDrawable() == null || colorStateList == null || !colorStateList.isStateful()) {
            return;
        }
        int[] drawableState = textInputLayout.getDrawableState();
        int[] drawableState2 = checkableImageButton.getDrawableState();
        int length = drawableState.length;
        int[] copyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
        System.arraycopy(drawableState2, 0, copyOf, length, drawableState2.length);
        int colorForState = colorStateList.getColorForState(copyOf, colorStateList.getDefaultColor());
        Drawable mutate = drawable.mutate();
        AbstractC0265a.m675h(mutate, ColorStateList.valueOf(colorForState));
        checkableImageButton.setImageDrawable(mutate);
    }

    /* renamed from: j0 */
    public static int m876j0(Context context, int i, int i3) {
        TypedValue m2025L = AbstractC0979a.m2025L(context, i);
        return (m2025L == null || m2025L.type != 16) ? i3 : m2025L.data;
    }

    /* renamed from: k */
    public static String m877k(String str) {
        boolean z2;
        String lowerCase = AbstractC2049j.m4303h1(str).toString().toLowerCase(Locale.ROOT);
        AbstractC1547i.m3504d("toLowerCase(...)", lowerCase);
        List<String> m1931g0 = AbstractC0930j.m1931g0("message ", "send message to ", "send whatsapp to ", "whatsapp ", "open contact ", "open ", "call ", "phone ", "dial ", "contact ", "to ", "my ", "please ", "karo ", "lagao ", "bhejo ");
        List<String> m1931g02 = AbstractC0930j.m1931g0(" ko message bhejo", " ko whatsapp karo", " ko call karo", " ko call lagao", " ko phone karo", " ko message karo", " ko message", " ko whatsapp", " ko call", " ko phone", " ke paas", " ko", " ji", " bhai", " bhaiya", " sir", " beta", " madam", " didi", " uncle", " aunty");
        for (boolean z3 = true; z3; z3 = z2) {
            z2 = false;
            for (String str2 : m1931g0) {
                if (AbstractC2057r.m4312D0(lowerCase, str2, false)) {
                    lowerCase = AbstractC2049j.m4303h1(AbstractC2049j.m4292W0(lowerCase, str2)).toString();
                    z2 = true;
                }
            }
            for (String str3 : m1931g02) {
                if (AbstractC2057r.m4315y0(lowerCase, str3)) {
                    lowerCase = AbstractC2049j.m4303h1(AbstractC2049j.m4293X0(lowerCase, str3)).toString();
                    z2 = true;
                }
            }
        }
        return lowerCase;
    }

    /* renamed from: k0 */
    public static TimeInterpolator m878k0(Context context, int i, Interpolator interpolator) {
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(i, typedValue, true)) {
            return interpolator;
        }
        if (typedValue.type != 3) {
            throw new IllegalArgumentException("Motion easing theme attribute must be an @interpolator resource for ?attr/motionEasing*Interpolator attributes or a string for ?attr/motionEasing* attributes.");
        }
        String valueOf = String.valueOf(typedValue.string);
        if (!m866V(valueOf, "cubic-bezier") && !m866V(valueOf, "path")) {
            return AnimationUtils.loadInterpolator(context, typedValue.resourceId);
        }
        if (m866V(valueOf, "cubic-bezier")) {
            String[] split = valueOf.substring(13, valueOf.length() - 1).split(",");
            if (split.length == 4) {
                return AbstractC0705a.m1535b(m863J(0, split), m863J(1, split), m863J(2, split), m863J(3, split));
            }
            throw new IllegalArgumentException("Motion easing theme attribute must have 4 control points if using bezier curve format; instead got: " + split.length);
        }
        if (!m866V(valueOf, "path")) {
            throw new IllegalArgumentException("Invalid motion easing type: ".concat(valueOf));
        }
        String substring = valueOf.substring(5, valueOf.length() - 1);
        Path path = new Path();
        try {
            C0231f.m553b(m888r(substring), path);
            return AbstractC0705a.m1536c(path);
        } catch (RuntimeException e) {
            throw new RuntimeException("Error in parsing ".concat(substring), e);
        }
    }

    /* renamed from: l */
    public static Drawable m879l(Drawable drawable, Drawable drawable2, int i, int i3) {
        if (drawable == null) {
            return drawable2;
        }
        if (drawable2 == null) {
            return drawable;
        }
        if (i == -1 && (i = drawable2.getIntrinsicWidth()) == -1) {
            i = drawable.getIntrinsicWidth();
        }
        if (i3 == -1 && (i3 = drawable2.getIntrinsicHeight()) == -1) {
            i3 = drawable.getIntrinsicHeight();
        }
        if (i > drawable.getIntrinsicWidth() || i3 > drawable.getIntrinsicHeight()) {
            float f3 = i / i3;
            if (f3 >= drawable.getIntrinsicWidth() / drawable.getIntrinsicHeight()) {
                int intrinsicWidth = drawable.getIntrinsicWidth();
                i3 = (int) (intrinsicWidth / f3);
                i = intrinsicWidth;
            } else {
                i3 = drawable.getIntrinsicHeight();
                i = (int) (f3 * i3);
            }
        }
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{drawable, drawable2});
        layerDrawable.setLayerSize(1, i, i3);
        layerDrawable.setLayerGravity(1, 17);
        return layerDrawable;
    }

    /* renamed from: l0 */
    public static final void m880l0(View view, InterfaceC1105A interfaceC1105A) {
        AbstractC1547i.m3505e("<this>", view);
        view.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, interfaceC1105A);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f0  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C0059p m881m(AccessibilityNodeInfo accessibilityNodeInfo) {
        String str;
        String str2;
        String str3;
        String str4;
        int childCount;
        int i;
        String obj;
        String obj2;
        String obj3;
        String obj4;
        if (accessibilityNodeInfo == null) {
            return new C0059p(GeminiConstants.RELEASE_API_KEY, GeminiConstants.RELEASE_API_KEY, 0, 0L, C0938r.f3124b);
        }
        CharSequence packageName = accessibilityNodeInfo.getPackageName();
        String str5 = GeminiConstants.RELEASE_API_KEY;
        String str6 = (packageName == null || (obj4 = packageName.toString()) == null) ? GeminiConstants.RELEASE_API_KEY : obj4;
        CharSequence className = accessibilityNodeInfo.getClassName();
        String str7 = (className == null || (obj3 = className.toString()) == null) ? GeminiConstants.RELEASE_API_KEY : obj3;
        ArrayList arrayList = new ArrayList();
        C0927g c0927g = new C0927g();
        c0927g.m1890h(accessibilityNodeInfo);
        Rect rect = new Rect();
        long j = 1125899906842597L;
        int i3 = 0;
        while (!c0927g.isEmpty() && i3 < 300) {
            AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) c0927g.m1898p();
            int i4 = i3 + 1;
            CharSequence text = accessibilityNodeInfo2.getText();
            if (text == null || (obj2 = text.toString()) == null || (str = AbstractC2049j.m4303h1(obj2).toString()) == null) {
                str = str5;
            }
            CharSequence contentDescription = accessibilityNodeInfo2.getContentDescription();
            if (contentDescription == null || (obj = contentDescription.toString()) == null || (str2 = AbstractC2049j.m4303h1(obj).toString()) == null) {
                str2 = str5;
            }
            String viewIdResourceName = accessibilityNodeInfo2.getViewIdResourceName();
            if (viewIdResourceName == null || (str3 = viewIdResourceName.toString()) == null) {
                str3 = str5;
            }
            boolean isClickable = accessibilityNodeInfo2.isClickable();
            boolean isEditable = accessibilityNodeInfo2.isEditable();
            accessibilityNodeInfo2.getBoundsInScreen(rect);
            if (str.length() > 0) {
                str4 = str5;
                if (arrayList.size() < 15) {
                    arrayList.add(str);
                    long j3 = 31;
                    String str8 = str7;
                    j = (((((((((((((j * j3) + str.hashCode()) * j3) + str2.hashCode()) * j3) + str3.hashCode()) * j3) + (isClickable ? 1L : 0L)) * j3) + (!isEditable ? 2 : 0)) * j3) + rect.centerX()) * j3) + rect.centerY();
                    childCount = accessibilityNodeInfo2.getChildCount();
                    for (i = 0; i < childCount; i++) {
                        AccessibilityNodeInfo child = accessibilityNodeInfo2.getChild(i);
                        if (child != null) {
                            c0927g.m1890h(child);
                        }
                    }
                    str5 = str4;
                    str7 = str8;
                    i3 = i4;
                }
            } else {
                str4 = str5;
            }
            if (str2.length() > 0 && arrayList.size() < 15) {
                arrayList.add(str2);
            }
            long j32 = 31;
            String str82 = str7;
            j = (((((((((((((j * j32) + str.hashCode()) * j32) + str2.hashCode()) * j32) + str3.hashCode()) * j32) + (isClickable ? 1L : 0L)) * j32) + (!isEditable ? 2 : 0)) * j32) + rect.centerX()) * j32) + rect.centerY();
            childCount = accessibilityNodeInfo2.getChildCount();
            while (i < childCount) {
            }
            str5 = str4;
            str7 = str82;
            i3 = i4;
        }
        return new C0059p(str6, str7, i3, j, arrayList);
    }

    /* renamed from: m0 */
    public static void m882m0(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        WeakHashMap weakHashMap = AbstractC0521P.f1916a;
        boolean hasOnClickListeners = checkableImageButton.hasOnClickListeners();
        boolean z2 = onLongClickListener != null;
        boolean z3 = hasOnClickListeners || z2;
        checkableImageButton.setFocusable(z3);
        checkableImageButton.setClickable(hasOnClickListeners);
        checkableImageButton.setPressable(hasOnClickListeners);
        checkableImageButton.setLongClickable(z2);
        checkableImageButton.setImportantForAccessibility(z3 ? 1 : 2);
    }

    /* renamed from: n */
    public static ImageView.ScaleType m883n(int i) {
        return i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 5 ? i != 6 ? ImageView.ScaleType.CENTER : ImageView.ScaleType.CENTER_INSIDE : ImageView.ScaleType.CENTER_CROP : ImageView.ScaleType.FIT_END : ImageView.ScaleType.FIT_CENTER : ImageView.ScaleType.FIT_START : ImageView.ScaleType.FIT_XY;
    }

    /* renamed from: n0 */
    public static void m884n0(Drawable drawable, int i) {
        AbstractC0265a.m674g(drawable, i);
    }

    /* renamed from: o */
    public static float[] m885o(float[] fArr, int i) {
        if (i < 0) {
            throw new IllegalArgumentException();
        }
        int length = fArr.length;
        if (length < 0) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int min = Math.min(i, length);
        float[] fArr2 = new float[i];
        System.arraycopy(fArr, 0, fArr2, 0, min);
        return fArr2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: p */
    public static InterfaceC1170d m886p(InterfaceC1170d interfaceC1170d, InterfaceC1170d interfaceC1170d2, InterfaceC1532p interfaceC1532p) {
        AbstractC1547i.m3505e("<this>", interfaceC1532p);
        if (interfaceC1532p instanceof AbstractC1377a) {
            return ((AbstractC1377a) interfaceC1532p).create(interfaceC1170d, interfaceC1170d2);
        }
        InterfaceC1175i context = interfaceC1170d2.getContext();
        return context == C1176j.f4007b ? new C1188b(interfaceC1170d2, interfaceC1170d, interfaceC1532p) : new C1189c(interfaceC1170d2, context, interfaceC1532p, interfaceC1170d);
    }

    /* renamed from: p0 */
    public static final String m887p0(String str) {
        AbstractC1547i.m3505e("<this>", str);
        int i = 0;
        int i3 = -1;
        if (!AbstractC2049j.m4276G0(str, ":", false)) {
            try {
                String ascii = IDN.toASCII(str);
                AbstractC1547i.m3504d("toASCII(host)", ascii);
                Locale locale = Locale.US;
                AbstractC1547i.m3504d("US", locale);
                String lowerCase = ascii.toLowerCase(locale);
                AbstractC1547i.m3504d("this as java.lang.String).toLowerCase(locale)", lowerCase);
                if (lowerCase.length() == 0) {
                    return null;
                }
                int length = lowerCase.length();
                for (int i4 = 0; i4 < length; i4++) {
                    char charAt = lowerCase.charAt(i4);
                    if (AbstractC1547i.m3506f(charAt, 31) <= 0 || AbstractC1547i.m3506f(charAt, 127) >= 0 || AbstractC2049j.m4283N0(" #%/:?@[\\]", charAt, 0, false, 6) != -1) {
                        return null;
                    }
                }
                return lowerCase;
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
        InetAddress m893v = (AbstractC2057r.m4312D0(str, "[", false) && AbstractC2057r.m4315y0(str, "]")) ? m893v(str, 1, str.length() - 1) : m893v(str, 0, str.length());
        if (m893v == null) {
            return null;
        }
        byte[] address = m893v.getAddress();
        if (address.length != 16) {
            if (address.length == 4) {
                return m893v.getHostAddress();
            }
            throw new AssertionError("Invalid IPv6 address: '" + str + '\'');
        }
        int i5 = 0;
        int i6 = 0;
        while (i5 < address.length) {
            int i7 = i5;
            while (i7 < 16 && address[i7] == 0 && address[i7 + 1] == 0) {
                i7 += 2;
            }
            int i8 = i7 - i5;
            if (i8 > i6 && i8 >= 4) {
                i3 = i5;
                i6 = i8;
            }
            i5 = i7 + 2;
        }
        C0686h c0686h = new C0686h();
        while (i < address.length) {
            if (i == i3) {
                c0686h.m1486z(58);
                i += i6;
                if (i == 16) {
                    c0686h.m1486z(58);
                }
            } else {
                if (i > 0) {
                    c0686h.m1486z(58);
                }
                byte b3 = address[i];
                byte[] bArr = AbstractC0170c.f640a;
                c0686h.m1458A(((b3 & 255) << 8) | (address[i + 1] & 255));
                i += 2;
            }
        }
        return c0686h.m1478r();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0096 A[Catch: NumberFormatException -> 0x00aa, LOOP:3: B:25:0x0068->B:35:0x0096, LOOP_END, TryCatch #0 {NumberFormatException -> 0x00aa, blocks: (B:22:0x0054, B:25:0x0068, B:27:0x006e, B:31:0x007a, B:35:0x0096, B:39:0x009c, B:44:0x00b1, B:56:0x00b4), top: B:21:0x0054 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0095 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009c A[Catch: NumberFormatException -> 0x00aa, TryCatch #0 {NumberFormatException -> 0x00aa, blocks: (B:22:0x0054, B:25:0x0068, B:27:0x006e, B:31:0x007a, B:35:0x0096, B:39:0x009c, B:44:0x00b1, B:56:0x00b4), top: B:21:0x0054 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b1 A[Catch: NumberFormatException -> 0x00aa, TryCatch #0 {NumberFormatException -> 0x00aa, blocks: (B:22:0x0054, B:25:0x0068, B:27:0x006e, B:31:0x007a, B:35:0x0096, B:39:0x009c, B:44:0x00b1, B:56:0x00b4), top: B:21:0x0054 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d7 A[SYNTHETIC] */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C0231f[] m888r(String str) {
        int i;
        String trim;
        float[] fArr;
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        int i4 = 0;
        int i5 = 1;
        while (i5 < str.length()) {
            while (i5 < str.length()) {
                char charAt = str.charAt(i5);
                if ((charAt - 'Z') * (charAt - 'A') > 0) {
                    if ((charAt - 'z') * (charAt - 'a') > 0) {
                        continue;
                        i5++;
                    }
                }
                if (charAt != 'e' && charAt != 'E') {
                    trim = str.substring(i4, i5).trim();
                    if (!trim.isEmpty()) {
                        if (trim.charAt(i3) == 'z' || trim.charAt(i3) == 'Z') {
                            fArr = new float[i3];
                        } else {
                            try {
                                float[] fArr2 = new float[trim.length()];
                                int length = trim.length();
                                int i6 = i3;
                                int i7 = 1;
                                while (i7 < length) {
                                    int i8 = i3;
                                    int i9 = i8;
                                    int i10 = i9;
                                    int i11 = i10;
                                    for (int i12 = i7; i12 < trim.length(); i12++) {
                                        char charAt2 = trim.charAt(i12);
                                        if (charAt2 != ' ') {
                                            if (charAt2 != 'E' && charAt2 != 'e') {
                                                switch (charAt2) {
                                                    case ',':
                                                        break;
                                                    case '-':
                                                        if (i12 != i7 && i8 == 0) {
                                                            i8 = 0;
                                                            i10 = 1;
                                                            i11 = 1;
                                                            break;
                                                        }
                                                        i8 = 0;
                                                        break;
                                                    case '.':
                                                        if (i9 == 0) {
                                                            i8 = 0;
                                                            i9 = 1;
                                                            break;
                                                        }
                                                        i8 = 0;
                                                        i10 = 1;
                                                        i11 = 1;
                                                        break;
                                                    default:
                                                        i8 = 0;
                                                        break;
                                                }
                                            } else {
                                                i8 = 1;
                                            }
                                            if (i10 == 0) {
                                                if (i7 < i12) {
                                                    fArr2[i6] = Float.parseFloat(trim.substring(i7, i12));
                                                    i6++;
                                                }
                                                i7 = i11 == 0 ? i12 : i12 + 1;
                                                i3 = 0;
                                            }
                                        }
                                        i8 = 0;
                                        i10 = 1;
                                        if (i10 == 0) {
                                        }
                                    }
                                    if (i7 < i12) {
                                    }
                                    if (i11 == 0) {
                                    }
                                    i3 = 0;
                                }
                                fArr = m885o(fArr2, i6);
                                i3 = 0;
                            } catch (NumberFormatException e) {
                                throw new RuntimeException(AbstractC0087a.m241n("error in parsing \"", trim, "\""), e);
                            }
                        }
                        arrayList.add(new C0231f(trim.charAt(i3), fArr));
                    }
                    i4 = i5;
                    i5++;
                    i3 = 0;
                }
                i5++;
            }
            trim = str.substring(i4, i5).trim();
            if (!trim.isEmpty()) {
            }
            i4 = i5;
            i5++;
            i3 = 0;
        }
        if (i5 - i4 != 1 || i4 >= str.length()) {
            i = 0;
        } else {
            i = 0;
            arrayList.add(new C0231f(str.charAt(i4), new float[0]));
        }
        return (C0231f[]) arrayList.toArray(new C0231f[i]);
    }

    /* renamed from: s */
    public static Drawable m889s(Drawable drawable, ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (drawable == null) {
            return null;
        }
        if (colorStateList != null) {
            drawable = drawable.mutate();
            if (mode != null) {
                AbstractC0265a.m676i(drawable, mode);
            }
        }
        return drawable;
    }

    /* renamed from: t */
    public static int m890t(String str, int i, int i3, boolean z2) {
        while (i < i3) {
            char charAt = str.charAt(i);
            if (((charAt < ' ' && charAt != '\t') || charAt >= 127 || ('0' <= charAt && charAt < ':') || (('a' <= charAt && charAt < '{') || (('A' <= charAt && charAt < '[') || charAt == ':'))) == (!z2)) {
                return i;
            }
            i++;
        }
        return i3;
    }

    /* renamed from: t0 */
    public static Object m891t0(InterfaceC1532p interfaceC1532p, Object obj, InterfaceC1170d interfaceC1170d) {
        AbstractC1547i.m3505e("<this>", interfaceC1532p);
        InterfaceC1175i context = interfaceC1170d.getContext();
        Object c1190d = context == C1176j.f4007b ? new C1190d(interfaceC1170d) : new C1191e(interfaceC1170d, context);
        AbstractC1561w.m3513a(2, interfaceC1532p);
        return interfaceC1532p.invoke(obj, c1190d);
    }

    /* renamed from: u */
    public static byte[] m892u(byte[] bArr) {
        if (bArr.length != 16) {
            throw new IllegalArgumentException("value must be a block.");
        }
        byte[] bArr2 = new byte[16];
        for (int i = 0; i < 16; i++) {
            byte b3 = (byte) ((bArr[i] << 1) & 254);
            bArr2[i] = b3;
            if (i < 15) {
                bArr2[i] = (byte) (((byte) ((bArr[i + 1] >> 7) & 1)) | b3);
            }
        }
        bArr2[15] = (byte) (((byte) ((bArr[0] >> 7) & 135)) ^ bArr2[15]);
        return bArr2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00d5, code lost:
    
        if (r7 == r0) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00d7, code lost:
    
        if (r8 != (-1)) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00d9, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00da, code lost:
    
        r1 = r7 - r8;
        java.lang.System.arraycopy(r3, r8, r3, 16 - r1, r1);
        java.util.Arrays.fill(r3, r8, (16 - r7) + r8, (byte) 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00ec, code lost:
    
        return java.net.InetAddress.getByAddress(r3);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00a7  */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [int] */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final InetAddress m893v(String str, int i, int i3) {
        int i4;
        int i5;
        int i6;
        int i7 = 16;
        byte[] bArr = new byte[16];
        boolean z2 = false;
        int i8 = i;
        int i9 = 0;
        int i10 = -1;
        int i11 = -1;
        while (true) {
            if (i8 >= i3) {
                i4 = i7;
                break;
            }
            if (i9 != i7) {
                int i12 = i8 + 2;
                if (i12 <= i3 && AbstractC2057r.m4313E0(str, "::", z2, i8)) {
                    if (i10 == -1) {
                        i9 += 2;
                        if (i12 != i3) {
                            i10 = i9;
                            i11 = i12;
                            i8 = i11;
                            int i13 = 0;
                            while (i8 < i3) {
                            }
                            i6 = i8 - i11;
                            if (i6 == 0) {
                                break;
                            }
                            break;
                        }
                        i4 = i7;
                        i10 = i9;
                        break;
                    }
                    return null;
                }
                if (i9 != 0) {
                    if (!AbstractC2057r.m4313E0(str, ":", z2, i8)) {
                        if (AbstractC2057r.m4313E0(str, ".", z2, i8)) {
                            int i14 = i9 - 2;
                            int i15 = i14;
                            loop2: while (true) {
                                if (i11 < i3) {
                                    if (i15 == i7) {
                                        break;
                                    }
                                    if (i15 != i14) {
                                        if (str.charAt(i11) != '.') {
                                            break;
                                        }
                                        i11++;
                                    }
                                    ?? r14 = z2;
                                    int i16 = i11;
                                    while (i16 < i3) {
                                        char charAt = str.charAt(i16);
                                        if (AbstractC1547i.m3506f(charAt, 48) < 0 || AbstractC1547i.m3506f(charAt, 57) > 0) {
                                            break;
                                        }
                                        if ((r14 == 0 && i11 != i16) || (i5 = ((r14 * 10) + charAt) - 48) > 255) {
                                            break loop2;
                                        }
                                        i16++;
                                        r14 = i5;
                                    }
                                    if (i16 - i11 == 0) {
                                        break;
                                    }
                                    bArr[i15] = (byte) r14;
                                    i15++;
                                    i11 = i16;
                                    i7 = 16;
                                    z2 = false;
                                } else if (i15 == i9 + 2) {
                                    i9 += 2;
                                    i4 = 16;
                                }
                            }
                        }
                        return null;
                    }
                    i8++;
                }
                i11 = i8;
                i8 = i11;
                int i132 = 0;
                while (i8 < i3) {
                    int m381r = AbstractC0170c.m381r(str.charAt(i8));
                    if (m381r == -1) {
                        break;
                    }
                    i132 = (i132 << 4) + m381r;
                    i8++;
                }
                i6 = i8 - i11;
                if (i6 == 0 || i6 > 4) {
                    break;
                }
                int i17 = i9 + 1;
                bArr[i9] = (byte) ((i132 >>> 8) & 255);
                i9 += 2;
                bArr[i17] = (byte) (i132 & 255);
                i7 = 16;
                z2 = false;
            } else {
                return null;
            }
        }
        return null;
    }

    /* renamed from: w */
    public static C0231f[] m894w(C0231f[] c0231fArr) {
        C0231f[] c0231fArr2 = new C0231f[c0231fArr.length];
        for (int i = 0; i < c0231fArr.length; i++) {
            c0231fArr2[i] = new C0231f(c0231fArr[i]);
        }
        return c0231fArr2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:266:0x010b, code lost:
    
        if (r1.equals("daddy") == false) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:267:0x0179, code lost:
    
        r0 = p088Y1.AbstractC0928h.m1908d0(new java.lang.String[]{"dad", "daddy", "father", "papa", "abbu", "baba"});
     */
    /* JADX WARN: Code restructure failed: missing block: B:269:0x0115, code lost:
    
        if (r1.equals("papa") == false) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:271:0x011e, code lost:
    
        if (r1.equals("ammi") == false) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:273:0x0127, code lost:
    
        if (r1.equals("abbu") == false) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:275:0x0130, code lost:
    
        if (r1.equals("mum") == false) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:277:0x0139, code lost:
    
        if (r1.equals("mom") == false) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:279:0x0142, code lost:
    
        if (r1.equals("maa") != false) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:281:0x014b, code lost:
    
        if (r1.equals("dad") == false) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:283:0x0154, code lost:
    
        if (r1.equals("mother") == false) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:285:0x0174, code lost:
    
        if (r1.equals("father") == false) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0101, code lost:
    
        if (r1.equals("mummy") == false) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0157, code lost:
    
        r0 = p088Y1.AbstractC0928h.m1908d0(new java.lang.String[]{"mom", "mum", "mummy", "mother", "maa", "ammi", "mommy"});
     */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List m895x(Context context, String str) {
        Set set;
        List list;
        List list2;
        List list3;
        List list4;
        Iterator it;
        List list5;
        String string;
        AbstractC1547i.m3505e("spokenName", str);
        int m966h = AbstractC0415l.m966h(context, "android.permission.READ_CONTACTS");
        C0938r c0938r = C0938r.f3124b;
        if (m966h == 0) {
            String m877k = m877k(str);
            if (m877k.length() == 0) {
                return c0938r;
            }
            String m242o = AbstractC0087a.m242o("[^a-z0-9]", "compile(...)", m877k, GeminiConstants.RELEASE_API_KEY, "replaceAll(...)");
            ArrayList arrayList = new ArrayList();
            try {
                Cursor query = context.getContentResolver().query(ContactsContract.CommonDataKinds.Phone.CONTENT_URI, new String[]{"display_name", "data1"}, null, null, null);
                if (query != null) {
                    try {
                        int columnIndexOrThrow = query.getColumnIndexOrThrow("display_name");
                        int columnIndexOrThrow2 = query.getColumnIndexOrThrow("data1");
                        while (query.moveToNext()) {
                            String string2 = query.getString(columnIndexOrThrow);
                            if (string2 != null && (string = query.getString(columnIndexOrThrow2)) != null && !AbstractC2049j.m4286Q0(string2) && !AbstractC2049j.m4286Q0(string)) {
                                arrayList.add(new C0824p(AbstractC2049j.m4303h1(string2).toString(), AbstractC2049j.m4303h1(string).toString()));
                            }
                        }
                        AbstractC0730a.m1584l(query, null);
                    } finally {
                    }
                }
            } catch (Exception e) {
                Log.e("ContactCaller", "Contact query failed", e);
            }
            if (arrayList.isEmpty()) {
                return c0938r;
            }
            HashSet hashSet = new HashSet();
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                String str2 = ((C0824p) next).f2655b;
                StringBuilder sb = new StringBuilder();
                int length = str2.length();
                for (int i = 0; i < length; i++) {
                    char charAt = str2.charAt(i);
                    if (Character.isDigit(charAt)) {
                        sb.append(charAt);
                    }
                }
                String sb2 = sb.toString();
                AbstractC1547i.m3504d("toString(...)", sb2);
                if (hashSet.add(sb2)) {
                    arrayList2.add(next);
                }
            }
            switch (m877k.hashCode()) {
                case -1281653412:
                    break;
                case -1068320061:
                    break;
                case 99207:
                    break;
                case 107853:
                    break;
                case 108299:
                    break;
                case 108485:
                    break;
                case 2987060:
                    break;
                case 2997960:
                    break;
                case 3433378:
                    break;
                case 95341148:
                    break;
                case 104257585:
                    break;
                default:
                    set = C0940t.f3126b;
                    break;
            }
            if (!set.isEmpty()) {
                ArrayList arrayList3 = new ArrayList();
                for (Iterator it3 = arrayList2.iterator(); it3.hasNext(); it3 = it) {
                    Object next2 = it3.next();
                    String str3 = ((C0824p) next2).f2654a;
                    Locale locale = Locale.ROOT;
                    String m244q = AbstractC0087a.m244q(locale, "ROOT", str3, locale, "toLowerCase(...)");
                    Pattern compile = Pattern.compile("[^\\p{L}\\p{N}]+");
                    AbstractC1547i.m3504d("compile(...)", compile);
                    AbstractC2049j.m4294Y0(0);
                    Matcher matcher = compile.matcher(m244q);
                    if (matcher.find()) {
                        it = it3;
                        ArrayList arrayList4 = new ArrayList(10);
                        int i3 = 0;
                        do {
                            i3 = AbstractC0087a.m235h(matcher, m244q, i3, arrayList4);
                        } while (matcher.find());
                        AbstractC0087a.m223A(m244q, i3, arrayList4);
                        list5 = arrayList4;
                    } else {
                        list5 = AbstractC0979a.m2020C(m244q.toString());
                        it = it3;
                    }
                    if (!list5.isEmpty()) {
                        Iterator it4 = list5.iterator();
                        while (true) {
                            if (!it4.hasNext()) {
                                break;
                            }
                            if (set.contains((String) it4.next())) {
                                arrayList3.add(next2);
                            }
                        }
                    }
                }
                if (!arrayList3.isEmpty()) {
                    return arrayList3;
                }
            }
            ArrayList arrayList5 = new ArrayList();
            Iterator it5 = arrayList2.iterator();
            while (it5.hasNext()) {
                Object next3 = it5.next();
                String lowerCase = ((C0824p) next3).f2654a.toLowerCase(Locale.ROOT);
                AbstractC1547i.m3504d("toLowerCase(...)", lowerCase);
                if (lowerCase.equals(m877k)) {
                    arrayList5.add(next3);
                }
            }
            if (!arrayList5.isEmpty()) {
                return arrayList5;
            }
            ArrayList arrayList6 = new ArrayList();
            Iterator it6 = arrayList2.iterator();
            while (it6.hasNext()) {
                Object next4 = it6.next();
                String lowerCase2 = ((C0824p) next4).f2654a.toLowerCase(Locale.ROOT);
                AbstractC1547i.m3504d("toLowerCase(...)", lowerCase2);
                Pattern compile2 = Pattern.compile("[^a-z0-9]");
                AbstractC1547i.m3504d("compile(...)", compile2);
                String replaceAll = compile2.matcher(lowerCase2).replaceAll(GeminiConstants.RELEASE_API_KEY);
                AbstractC1547i.m3504d("replaceAll(...)", replaceAll);
                if (replaceAll.equals(m242o)) {
                    arrayList6.add(next4);
                }
            }
            if (!arrayList6.isEmpty()) {
                return arrayList6;
            }
            if (m877k.length() >= 2) {
                ArrayList arrayList7 = new ArrayList();
                Iterator it7 = arrayList2.iterator();
                while (it7.hasNext()) {
                    Object next5 = it7.next();
                    String lowerCase3 = ((C0824p) next5).f2654a.toLowerCase(Locale.ROOT);
                    AbstractC1547i.m3504d("toLowerCase(...)", lowerCase3);
                    if (AbstractC2057r.m4312D0(lowerCase3, m877k, false)) {
                        arrayList7.add(next5);
                    }
                }
                if (!arrayList7.isEmpty()) {
                    return arrayList7;
                }
            }
            ArrayList arrayList8 = new ArrayList();
            Iterator it8 = arrayList2.iterator();
            while (it8.hasNext()) {
                Object next6 = it8.next();
                String lowerCase4 = ((C0824p) next6).f2654a.toLowerCase(Locale.ROOT);
                AbstractC1547i.m3504d("toLowerCase(...)", lowerCase4);
                Pattern compile3 = Pattern.compile("[^a-z0-9]+");
                AbstractC1547i.m3504d("compile(...)", compile3);
                AbstractC2049j.m4294Y0(0);
                Matcher matcher2 = compile3.matcher(lowerCase4);
                if (matcher2.find()) {
                    ArrayList arrayList9 = new ArrayList(10);
                    int i4 = 0;
                    do {
                        i4 = AbstractC0087a.m235h(matcher2, lowerCase4, i4, arrayList9);
                    } while (matcher2.find());
                    AbstractC0087a.m223A(lowerCase4, i4, arrayList9);
                    list4 = arrayList9;
                } else {
                    list4 = AbstractC0979a.m2020C(lowerCase4.toString());
                }
                ArrayList arrayList10 = new ArrayList();
                for (Object obj : list4) {
                    if (!AbstractC2049j.m4286Q0((String) obj)) {
                        arrayList10.add(obj);
                    }
                }
                if (!arrayList10.isEmpty()) {
                    Iterator it9 = arrayList10.iterator();
                    while (true) {
                        if (!it9.hasNext()) {
                            break;
                        }
                        if (AbstractC1547i.m3501a((String) it9.next(), m877k)) {
                            arrayList8.add(next6);
                        }
                    }
                }
            }
            if (!arrayList8.isEmpty()) {
                return arrayList8;
            }
            if (m877k.length() >= 3) {
                ArrayList arrayList11 = new ArrayList();
                Iterator it10 = arrayList2.iterator();
                while (it10.hasNext()) {
                    Object next7 = it10.next();
                    String lowerCase5 = ((C0824p) next7).f2654a.toLowerCase(Locale.ROOT);
                    AbstractC1547i.m3504d("toLowerCase(...)", lowerCase5);
                    Pattern compile4 = Pattern.compile("[^a-z0-9]+");
                    AbstractC1547i.m3504d("compile(...)", compile4);
                    AbstractC2049j.m4294Y0(0);
                    Matcher matcher3 = compile4.matcher(lowerCase5);
                    if (matcher3.find()) {
                        ArrayList arrayList12 = new ArrayList(10);
                        int i5 = 0;
                        do {
                            i5 = AbstractC0087a.m235h(matcher3, lowerCase5, i5, arrayList12);
                        } while (matcher3.find());
                        AbstractC0087a.m223A(lowerCase5, i5, arrayList12);
                        list3 = arrayList12;
                    } else {
                        list3 = AbstractC0979a.m2020C(lowerCase5.toString());
                    }
                    ArrayList arrayList13 = new ArrayList();
                    for (Object obj2 : list3) {
                        if (!AbstractC2049j.m4286Q0((String) obj2)) {
                            arrayList13.add(obj2);
                        }
                    }
                    if (!arrayList13.isEmpty()) {
                        Iterator it11 = arrayList13.iterator();
                        while (true) {
                            if (!it11.hasNext()) {
                                break;
                            }
                            if (AbstractC2057r.m4312D0((String) it11.next(), m877k, false)) {
                                arrayList11.add(next7);
                            }
                        }
                    }
                }
                if (!arrayList11.isEmpty()) {
                    return arrayList11;
                }
            }
            Pattern compile5 = Pattern.compile("\\s+");
            AbstractC1547i.m3504d("compile(...)", compile5);
            AbstractC2049j.m4294Y0(0);
            Matcher matcher4 = compile5.matcher(m877k);
            if (matcher4.find()) {
                ArrayList arrayList14 = new ArrayList(10);
                int i6 = 0;
                do {
                    i6 = AbstractC0087a.m235h(matcher4, m877k, i6, arrayList14);
                } while (matcher4.find());
                AbstractC0087a.m223A(m877k, i6, arrayList14);
                list = arrayList14;
            } else {
                list = AbstractC0979a.m2020C(m877k.toString());
            }
            ArrayList arrayList15 = new ArrayList();
            for (Object obj3 : list) {
                if (((String) obj3).length() >= 3) {
                    arrayList15.add(obj3);
                }
            }
            if (!arrayList15.isEmpty()) {
                ArrayList arrayList16 = new ArrayList();
                Iterator it12 = arrayList2.iterator();
                while (it12.hasNext()) {
                    Object next8 = it12.next();
                    String lowerCase6 = ((C0824p) next8).f2654a.toLowerCase(Locale.ROOT);
                    AbstractC1547i.m3504d("toLowerCase(...)", lowerCase6);
                    Pattern compile6 = Pattern.compile("[^a-z0-9]+");
                    AbstractC1547i.m3504d("compile(...)", compile6);
                    AbstractC2049j.m4294Y0(0);
                    Matcher matcher5 = compile6.matcher(lowerCase6);
                    if (matcher5.find()) {
                        ArrayList arrayList17 = new ArrayList(10);
                        int i7 = 0;
                        do {
                            i7 = AbstractC0087a.m235h(matcher5, lowerCase6, i7, arrayList17);
                        } while (matcher5.find());
                        AbstractC0087a.m223A(lowerCase6, i7, arrayList17);
                        list2 = arrayList17;
                    } else {
                        list2 = AbstractC0979a.m2020C(lowerCase6.toString());
                    }
                    ArrayList arrayList18 = new ArrayList();
                    for (Object obj4 : list2) {
                        if (((String) obj4).length() >= 3) {
                            arrayList18.add(obj4);
                        }
                    }
                    if (!arrayList18.isEmpty()) {
                        Iterator it13 = arrayList18.iterator();
                        while (true) {
                            if (!it13.hasNext()) {
                                break;
                            }
                            if (arrayList15.contains((String) it13.next())) {
                                arrayList16.add(next8);
                            }
                        }
                    }
                }
                if (!arrayList16.isEmpty()) {
                    return arrayList16;
                }
            }
        }
        return c0938r;
    }

    /* renamed from: y */
    public static EnumC0134u m896y(String str) {
        if (str.equals("http/1.0")) {
            return EnumC0134u.f550c;
        }
        if (str.equals("http/1.1")) {
            return EnumC0134u.f551d;
        }
        if (str.equals("h2_prior_knowledge")) {
            return EnumC0134u.f554g;
        }
        if (str.equals("h2")) {
            return EnumC0134u.f553f;
        }
        if (str.equals("spdy/3.1")) {
            return EnumC0134u.f552e;
        }
        if (str.equals("quic")) {
            return EnumC0134u.f555h;
        }
        throw new IOException("Unexpected protocol: ".concat(str));
    }

    /* renamed from: z */
    public static int[] m897z(int[] iArr) {
        for (int i = 0; i < iArr.length; i++) {
            int i3 = iArr[i];
            if (i3 == 16842912) {
                return iArr;
            }
            if (i3 == 0) {
                int[] iArr2 = (int[]) iArr.clone();
                iArr2[i] = 16842912;
                return iArr2;
            }
        }
        int[] copyOf = Arrays.copyOf(iArr, iArr.length + 1);
        copyOf[iArr.length] = 16842912;
        return copyOf;
    }

    /* renamed from: D */
    public abstract int mo898D(ViewGroup.MarginLayoutParams marginLayoutParams);

    /* renamed from: E */
    public abstract void mo899E(C0767t c0767t, float f3, float f4);

    /* renamed from: H */
    public abstract int mo900H();

    /* renamed from: I */
    public abstract int mo901I();

    /* renamed from: K */
    public abstract int mo902K();

    /* renamed from: L */
    public abstract int mo903L();

    /* renamed from: M */
    public abstract int mo904M(View view);

    /* renamed from: N */
    public abstract int mo905N(CoordinatorLayout coordinatorLayout);

    /* renamed from: O */
    public abstract int mo906O();

    /* renamed from: P */
    public C0031a mo907P(AbstractActivityC1430i abstractActivityC1430i, Object obj) {
        return null;
    }

    /* renamed from: Q */
    public int mo215Q(View view) {
        return 0;
    }

    /* renamed from: R */
    public int mo420R() {
        return 0;
    }

    /* renamed from: T */
    public abstract boolean mo908T(float f3);

    /* renamed from: X */
    public abstract boolean mo909X(View view);

    /* renamed from: Z */
    public abstract boolean mo910Z(float f3, float f4);

    @Override // p055P.InterfaceC0530Z
    /* renamed from: b */
    public void mo911b() {
    }

    /* renamed from: b0 */
    public void mo216b0(View view, int i) {
    }

    @Override // p055P.InterfaceC0530Z
    /* renamed from: c */
    public void mo912c() {
    }

    /* renamed from: c0 */
    public abstract void mo217c0(int i);

    /* renamed from: d0 */
    public abstract void mo218d0(View view, int i, int i3);

    /* renamed from: e0 */
    public abstract void mo219e0(View view, float f3, float f4);

    /* renamed from: f */
    public abstract int mo913f(ViewGroup.MarginLayoutParams marginLayoutParams);

    /* renamed from: g */
    public abstract float mo914g(int i);

    /* renamed from: g0 */
    public abstract Object mo915g0(int i, Intent intent);

    /* renamed from: i */
    public abstract int mo220i(View view, int i);

    /* renamed from: j */
    public abstract int mo221j(View view, int i);

    /* renamed from: o0 */
    public abstract boolean mo916o0(View view, float f3);

    /* renamed from: q */
    public abstract Intent mo917q(AbstractActivityC1430i abstractActivityC1430i, Object obj);

    /* renamed from: q0 */
    public abstract boolean mo222q0(View view, int i);

    /* renamed from: r0 */
    public abstract void mo918r0(ViewGroup.MarginLayoutParams marginLayoutParams, int i);

    /* renamed from: s0 */
    public abstract void mo919s0(ViewGroup.MarginLayoutParams marginLayoutParams, int i, int i3);
}
