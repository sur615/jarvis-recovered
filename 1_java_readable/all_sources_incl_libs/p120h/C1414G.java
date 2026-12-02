package p120h;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import java.lang.reflect.Constructor;
import p141n.C1763B;
import p141n.C1810Z;
import p141n.C1848o;
import p141n.C1850p;
import p141n.C1852q;
import p161s.C2021k;

/* renamed from: h.G */
/* loaded from: classes.dex */
public class C1414G {

    /* renamed from: b */
    public static final Class[] f5220b = {Context.class, AttributeSet.class};

    /* renamed from: c */
    public static final int[] f5221c = {R.attr.onClick};

    /* renamed from: d */
    public static final int[] f5222d = {R.attr.accessibilityHeading};

    /* renamed from: e */
    public static final int[] f5223e = {R.attr.accessibilityPaneTitle};

    /* renamed from: f */
    public static final int[] f5224f = {R.attr.screenReaderFocusable};

    /* renamed from: g */
    public static final String[] f5225g = {"android.widget.", "android.view.", "android.webkit."};

    /* renamed from: h */
    public static final C2021k f5226h = new C2021k();

    /* renamed from: a */
    public final Object[] f5227a = new Object[2];

    /* renamed from: a */
    public C1848o mo2660a(Context context, AttributeSet attributeSet) {
        return new C1848o(context, attributeSet);
    }

    /* renamed from: b */
    public C1850p mo2661b(Context context, AttributeSet attributeSet) {
        return new C1850p(context, attributeSet, com.jarvis.assistant.R.attr.buttonStyle);
    }

    /* renamed from: c */
    public C1852q mo2662c(Context context, AttributeSet attributeSet) {
        return new C1852q(context, attributeSet, com.jarvis.assistant.R.attr.checkboxStyle);
    }

    /* renamed from: d */
    public C1763B mo2663d(Context context, AttributeSet attributeSet) {
        return new C1763B(context, attributeSet);
    }

    /* renamed from: e */
    public C1810Z mo2664e(Context context, AttributeSet attributeSet) {
        return new C1810Z(context, attributeSet);
    }

    /* renamed from: f */
    public final View m3354f(Context context, String str, String str2) {
        String concat;
        C2021k c2021k = f5226h;
        Constructor constructor = (Constructor) c2021k.getOrDefault(str, null);
        if (constructor == null) {
            if (str2 != null) {
                try {
                    concat = str2.concat(str);
                } catch (Exception unused) {
                    return null;
                }
            } else {
                concat = str;
            }
            constructor = Class.forName(concat, false, context.getClassLoader()).asSubclass(View.class).getConstructor(f5220b);
            c2021k.put(str, constructor);
        }
        constructor.setAccessible(true);
        return (View) constructor.newInstance(this.f5227a);
    }
}
