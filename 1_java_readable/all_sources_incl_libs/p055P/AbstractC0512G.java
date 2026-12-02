package p055P;

import android.view.View;
import android.view.autofill.AutofillId;
import java.util.Collection;

/* renamed from: P.G */
/* loaded from: classes.dex */
public abstract class AbstractC0512G {
    /* renamed from: a */
    public static void m1172a(View view, Collection<View> collection, int i) {
        view.addKeyboardNavigationClusters(collection, i);
    }

    /* renamed from: b */
    public static AutofillId m1173b(View view) {
        return view.getAutofillId();
    }

    /* renamed from: c */
    public static int m1174c(View view) {
        return view.getImportantForAutofill();
    }

    /* renamed from: d */
    public static int m1175d(View view) {
        return view.getNextClusterForwardId();
    }

    /* renamed from: e */
    public static boolean m1176e(View view) {
        return view.hasExplicitFocusable();
    }

    /* renamed from: f */
    public static boolean m1177f(View view) {
        return view.isFocusedByDefault();
    }

    /* renamed from: g */
    public static boolean m1178g(View view) {
        return view.isImportantForAutofill();
    }

    /* renamed from: h */
    public static boolean m1179h(View view) {
        return view.isKeyboardNavigationCluster();
    }

    /* renamed from: i */
    public static View m1180i(View view, View view2, int i) {
        return view.keyboardNavigationClusterSearch(view2, i);
    }

    /* renamed from: j */
    public static boolean m1181j(View view) {
        return view.restoreDefaultFocus();
    }

    /* renamed from: k */
    public static void m1182k(View view, String... strArr) {
        view.setAutofillHints(strArr);
    }

    /* renamed from: l */
    public static void m1183l(View view, boolean z2) {
        view.setFocusedByDefault(z2);
    }

    /* renamed from: m */
    public static void m1184m(View view, int i) {
        view.setImportantForAutofill(i);
    }

    /* renamed from: n */
    public static void m1185n(View view, boolean z2) {
        view.setKeyboardNavigationCluster(z2);
    }

    /* renamed from: o */
    public static void m1186o(View view, int i) {
        view.setNextClusterForwardId(i);
    }

    /* renamed from: p */
    public static void m1187p(View view, CharSequence charSequence) {
        view.setTooltipText(charSequence);
    }
}
