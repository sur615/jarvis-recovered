package p055P;

import android.view.View;
import com.jarvis.assistant.R;
import java.util.Objects;
import p067S.AbstractC0725a;
import p161s.C2021k;

/* renamed from: P.I */
/* loaded from: classes.dex */
public abstract class AbstractC0514I {
    /* renamed from: a */
    public static void m1188a(View view, InterfaceC0519N interfaceC0519N) {
        C2021k c2021k = (C2021k) view.getTag(R.id.tag_unhandled_key_listeners);
        if (c2021k == null) {
            c2021k = new C2021k();
            view.setTag(R.id.tag_unhandled_key_listeners, c2021k);
        }
        Objects.requireNonNull(interfaceC0519N);
        View.OnUnhandledKeyEventListener viewOnUnhandledKeyEventListenerC0513H = new ViewOnUnhandledKeyEventListenerC0513H();
        c2021k.put(interfaceC0519N, viewOnUnhandledKeyEventListenerC0513H);
        view.addOnUnhandledKeyEventListener(viewOnUnhandledKeyEventListenerC0513H);
    }

    /* renamed from: b */
    public static CharSequence m1189b(View view) {
        return view.getAccessibilityPaneTitle();
    }

    /* renamed from: c */
    public static boolean m1190c(View view) {
        return view.isAccessibilityHeading();
    }

    /* renamed from: d */
    public static boolean m1191d(View view) {
        return view.isScreenReaderFocusable();
    }

    /* renamed from: e */
    public static void m1192e(View view, InterfaceC0519N interfaceC0519N) {
        View.OnUnhandledKeyEventListener onUnhandledKeyEventListener;
        C2021k c2021k = (C2021k) view.getTag(R.id.tag_unhandled_key_listeners);
        if (c2021k == null || (onUnhandledKeyEventListener = (View.OnUnhandledKeyEventListener) c2021k.getOrDefault(interfaceC0519N, null)) == null) {
            return;
        }
        view.removeOnUnhandledKeyEventListener(onUnhandledKeyEventListener);
    }

    /* renamed from: f */
    public static <T> T m1193f(View view, int i) {
        return (T) view.requireViewById(i);
    }

    /* renamed from: g */
    public static void m1194g(View view, boolean z2) {
        view.setAccessibilityHeading(z2);
    }

    /* renamed from: h */
    public static void m1195h(View view, CharSequence charSequence) {
        view.setAccessibilityPaneTitle(charSequence);
    }

    /* renamed from: i */
    public static void m1196i(View view, AbstractC0725a abstractC0725a) {
        view.setAutofillId(null);
    }

    /* renamed from: j */
    public static void m1197j(View view, boolean z2) {
        view.setScreenReaderFocusable(z2);
    }
}
