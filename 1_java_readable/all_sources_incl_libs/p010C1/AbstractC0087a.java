package p010C1;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.crypto.tink.shaded.protobuf.C1277n;
import java.util.ArrayList;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.AbstractC1547i;
import org.json.JSONArray;
import org.json.JSONObject;
import p110e1.AbstractC1389a;
import p168u.AbstractC2179e;

/* renamed from: C1.a */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC0087a {
    /* renamed from: A */
    public static void m223A(String str, int i, ArrayList arrayList) {
        arrayList.add(str.subSequence(i, str.length()).toString());
    }

    /* renamed from: B */
    public static boolean m224B(String str, String str2, String str3) {
        Pattern compile = Pattern.compile(str);
        AbstractC1547i.m3504d(str2, compile);
        return compile.matcher(str3).matches();
    }

    /* renamed from: C */
    public static String m225C(String str, String str2, String str3, String str4, String str5) {
        return str + str2 + str3 + str4 + str5;
    }

    /* renamed from: D */
    public static /* synthetic */ String m226D(int i) {
        return i != 1 ? i != 2 ? i != 3 ? "null" : "REMOVING" : "ADDING" : "NONE";
    }

    /* renamed from: E */
    public static /* synthetic */ String m227E(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? "null" : "INVISIBLE" : "GONE" : "VISIBLE" : "REMOVED";
    }

    /* renamed from: a */
    public static final void m228a(View view, int i) {
        int m4564a = AbstractC2179e.m4564a(i);
        if (m4564a == 0) {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            if (viewGroup != null) {
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Removing view " + view + " from container " + viewGroup);
                }
                viewGroup.removeView(view);
                return;
            }
            return;
        }
        if (m4564a == 1) {
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to VISIBLE");
            }
            view.setVisibility(0);
            return;
        }
        if (m4564a == 2) {
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to GONE");
            }
            view.setVisibility(8);
            return;
        }
        if (m4564a != 3) {
            return;
        }
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to INVISIBLE");
        }
        view.setVisibility(4);
    }

    /* renamed from: b */
    public static int m229b(int i) {
        if (i == 0) {
            return 2;
        }
        if (i == 4) {
            return 4;
        }
        if (i == 8) {
            return 3;
        }
        throw new IllegalArgumentException(m237j(i, "Unknown visibility "));
    }

    /* renamed from: c */
    public static int m230c(View view) {
        if (view.getAlpha() == 0.0f && view.getVisibility() == 0) {
            return 4;
        }
        return m229b(view.getVisibility());
    }

    /* renamed from: d */
    public static final boolean m231d(int i) {
        return !AbstractC1389a.f5088b.get();
    }

    /* renamed from: e */
    public static final boolean m232e(int i) {
        Boolean bool;
        if (AbstractC1389a.f5088b.get()) {
            try {
                bool = (Boolean) Class.forName("org.conscrypt.Conscrypt").getMethod("isBoringSslFIPSBuild", null).invoke(null, null);
            } catch (Exception unused) {
                AbstractC1389a.f5087a.info("Conscrypt is not available or does not support checking for FIPS build.");
                bool = Boolean.FALSE;
            }
            if (!bool.booleanValue()) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: f */
    public static int m233f(int i, int i3, int i4, int i5) {
        return C1277n.m2918o0(i) + i3 + i4 + i5;
    }

    /* renamed from: g */
    public static int m234g(String str, int i, int i3) {
        return (str.hashCode() + i) * i3;
    }

    /* renamed from: h */
    public static int m235h(Matcher matcher, String str, int i, ArrayList arrayList) {
        arrayList.add(str.subSequence(i, matcher.start()).toString());
        return matcher.end();
    }

    /* renamed from: i */
    public static String m236i(int i, int i3, String str, String str2) {
        return str + i + str2 + i3;
    }

    /* renamed from: j */
    public static String m237j(int i, String str) {
        return str + i;
    }

    /* renamed from: k */
    public static String m238k(int i, String str, String str2) {
        return str + i + str2;
    }

    /* renamed from: l */
    public static String m239l(RecyclerView recyclerView, StringBuilder sb) {
        sb.append(recyclerView.m2342B());
        return sb.toString();
    }

    /* renamed from: m */
    public static String m240m(Class cls, StringBuilder sb) {
        sb.append(cls.getCanonicalName());
        return sb.toString();
    }

    /* renamed from: n */
    public static String m241n(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    /* renamed from: o */
    public static String m242o(String str, String str2, String str3, String str4, String str5) {
        Pattern compile = Pattern.compile(str);
        AbstractC1547i.m3504d(str2, compile);
        String replaceAll = compile.matcher(str3).replaceAll(str4);
        AbstractC1547i.m3504d(str5, replaceAll);
        return replaceAll;
    }

    /* renamed from: p */
    public static String m243p(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append(str2);
        return sb.toString();
    }

    /* renamed from: q */
    public static String m244q(Locale locale, String str, String str2, Locale locale2, String str3) {
        AbstractC1547i.m3504d(str, locale);
        String lowerCase = str2.toLowerCase(locale2);
        AbstractC1547i.m3504d(str3, lowerCase);
        return lowerCase;
    }

    /* renamed from: r */
    public static StringBuilder m245r(int i, String str, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i);
        sb.append(str2);
        return sb;
    }

    /* renamed from: s */
    public static StringBuilder m246s(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        return sb;
    }

    /* renamed from: t */
    public static Matcher m247t(String str, String str2, String str3, String str4) {
        Pattern compile = Pattern.compile(str);
        AbstractC1547i.m3504d(str2, compile);
        Matcher matcher = compile.matcher(str3);
        AbstractC1547i.m3504d(str4, matcher);
        return matcher;
    }

    /* renamed from: u */
    public static JSONObject m248u(JSONObject jSONObject, String str, String str2, String str3, String str4) {
        jSONObject.put(str, str2);
        jSONObject.put(str3, str4);
        return new JSONObject();
    }

    /* renamed from: v */
    public static JSONObject m249v(JSONObject jSONObject, String str, JSONObject jSONObject2, String str2, String str3) {
        jSONObject.put(str, jSONObject2);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put(str2, str3);
        return jSONObject3;
    }

    /* renamed from: w */
    public static JSONObject m250w(JSONObject jSONObject, String str, JSONObject jSONObject2, JSONArray jSONArray, JSONObject jSONObject3) {
        jSONObject.put(str, jSONObject2);
        jSONArray.put(jSONObject3);
        return new JSONObject();
    }

    /* renamed from: x */
    public static /* synthetic */ void m251x(int i) {
        if (i != 0) {
            return;
        }
        NullPointerException nullPointerException = new NullPointerException();
        AbstractC1547i.m3507g(nullPointerException, AbstractC1547i.class.getName());
        throw nullPointerException;
    }

    /* renamed from: y */
    public static /* synthetic */ void m252y(int i, String str) {
        if (i == 0) {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            String name = AbstractC1547i.class.getName();
            int i3 = 0;
            while (!stackTrace[i3].getClassName().equals(name)) {
                i3++;
            }
            while (stackTrace[i3].getClassName().equals(name)) {
                i3++;
            }
            StackTraceElement stackTraceElement = stackTrace[i3];
            NullPointerException nullPointerException = new NullPointerException("Parameter specified as non-null is null: method " + stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName() + ", parameter " + str);
            AbstractC1547i.m3507g(nullPointerException, AbstractC1547i.class.getName());
            throw nullPointerException;
        }
    }

    /* renamed from: z */
    public static /* synthetic */ void m253z(Object obj) {
        if (obj != null) {
            throw new ClassCastException();
        }
    }
}
