package p055P;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import com.jarvis.assistant.R;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p059Q.C0614d;
import p059Q.InterfaceC0628r;
import p077V.C0793r;
import p141n.C1860u;

/* renamed from: P.P */
/* loaded from: classes.dex */
public abstract class AbstractC0521P {

    /* renamed from: a */
    public static WeakHashMap f1916a;

    /* renamed from: b */
    public static Field f1917b;

    /* renamed from: c */
    public static boolean f1918c;

    /* renamed from: d */
    public static final int[] f1919d = {R.id.accessibility_custom_action_0, R.id.accessibility_custom_action_1, R.id.accessibility_custom_action_2, R.id.accessibility_custom_action_3, R.id.accessibility_custom_action_4, R.id.accessibility_custom_action_5, R.id.accessibility_custom_action_6, R.id.accessibility_custom_action_7, R.id.accessibility_custom_action_8, R.id.accessibility_custom_action_9, R.id.accessibility_custom_action_10, R.id.accessibility_custom_action_11, R.id.accessibility_custom_action_12, R.id.accessibility_custom_action_13, R.id.accessibility_custom_action_14, R.id.accessibility_custom_action_15, R.id.accessibility_custom_action_16, R.id.accessibility_custom_action_17, R.id.accessibility_custom_action_18, R.id.accessibility_custom_action_19, R.id.accessibility_custom_action_20, R.id.accessibility_custom_action_21, R.id.accessibility_custom_action_22, R.id.accessibility_custom_action_23, R.id.accessibility_custom_action_24, R.id.accessibility_custom_action_25, R.id.accessibility_custom_action_26, R.id.accessibility_custom_action_27, R.id.accessibility_custom_action_28, R.id.accessibility_custom_action_29, R.id.accessibility_custom_action_30, R.id.accessibility_custom_action_31};

    /* renamed from: e */
    public static final C0579y f1920e = new C0579y();

    /* renamed from: f */
    public static final ViewTreeObserverOnGlobalLayoutListenerC0506A f1921f = new ViewTreeObserverOnGlobalLayoutListenerC0506A();

    /* renamed from: a */
    public static C0529Y m1213a(View view) {
        if (f1916a == null) {
            f1916a = new WeakHashMap();
        }
        C0529Y c0529y = (C0529Y) f1916a.get(view);
        if (c0529y != null) {
            return c0529y;
        }
        C0529Y c0529y2 = new C0529Y(view);
        f1916a.put(view, c0529y2);
        return c0529y2;
    }

    /* renamed from: b */
    public static boolean m1214b(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        ArrayList arrayList = C0520O.f1912d;
        C0520O c0520o = (C0520O) view.getTag(R.id.tag_unhandled_key_event_manager);
        if (c0520o == null) {
            c0520o = new C0520O();
            c0520o.f1913a = null;
            c0520o.f1914b = null;
            c0520o.f1915c = null;
            view.setTag(R.id.tag_unhandled_key_event_manager, c0520o);
        }
        if (keyEvent.getAction() == 0) {
            WeakHashMap weakHashMap = c0520o.f1913a;
            if (weakHashMap != null) {
                weakHashMap.clear();
            }
            ArrayList arrayList2 = C0520O.f1912d;
            if (!arrayList2.isEmpty()) {
                synchronized (arrayList2) {
                    try {
                        if (c0520o.f1913a == null) {
                            c0520o.f1913a = new WeakHashMap();
                        }
                        for (int size = arrayList2.size() - 1; size >= 0; size--) {
                            ArrayList arrayList3 = C0520O.f1912d;
                            View view2 = (View) ((WeakReference) arrayList3.get(size)).get();
                            if (view2 == null) {
                                arrayList3.remove(size);
                            } else {
                                c0520o.f1913a.put(view2, Boolean.TRUE);
                                for (ViewParent parent = view2.getParent(); parent instanceof View; parent = parent.getParent()) {
                                    c0520o.f1913a.put((View) parent, Boolean.TRUE);
                                }
                            }
                        }
                    } finally {
                    }
                }
            }
        }
        View m1212a = c0520o.m1212a(view);
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (m1212a != null && !KeyEvent.isModifierKey(keyCode)) {
                if (c0520o.f1914b == null) {
                    c0520o.f1914b = new SparseArray();
                }
                c0520o.f1914b.put(keyCode, new WeakReference(m1212a));
            }
        }
        return m1212a != null;
    }

    /* renamed from: c */
    public static View.AccessibilityDelegate m1215c(View view) {
        if (Build.VERSION.SDK_INT >= 29) {
            return AbstractC0515J.m1198a(view);
        }
        if (f1918c) {
            return null;
        }
        if (f1917b == null) {
            try {
                Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                f1917b = declaredField;
                declaredField.setAccessible(true);
            } catch (Throwable unused) {
                f1918c = true;
                return null;
            }
        }
        try {
            Object obj = f1917b.get(view);
            if (obj instanceof View.AccessibilityDelegate) {
                return (View.AccessibilityDelegate) obj;
            }
            return null;
        } catch (Throwable unused2) {
            f1918c = true;
            return null;
        }
    }

    /* renamed from: d */
    public static CharSequence m1216d(View view) {
        Object tag;
        if (Build.VERSION.SDK_INT >= 28) {
            tag = AbstractC0514I.m1189b(view);
        } else {
            tag = view.getTag(R.id.tag_accessibility_pane_title);
            if (!CharSequence.class.isInstance(tag)) {
                tag = null;
            }
        }
        return (CharSequence) tag;
    }

    /* renamed from: e */
    public static ArrayList m1217e(View view) {
        ArrayList arrayList = (ArrayList) view.getTag(R.id.tag_accessibility_actions);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        view.setTag(R.id.tag_accessibility_actions, arrayList2);
        return arrayList2;
    }

    /* renamed from: f */
    public static String[] m1218f(C1860u c1860u) {
        return Build.VERSION.SDK_INT >= 31 ? AbstractC0517L.m1209a(c1860u) : (String[]) c1860u.getTag(R.id.tag_on_receive_content_mime_types);
    }

    /* renamed from: g */
    public static void m1219g(View view, int i) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            boolean z2 = m1216d(view) != null && view.isShown() && view.getWindowVisibility() == 0;
            if (view.getAccessibilityLiveRegion() != 0 || z2) {
                AccessibilityEvent obtain = AccessibilityEvent.obtain();
                obtain.setEventType(z2 ? 32 : 2048);
                obtain.setContentChangeTypes(i);
                if (z2) {
                    obtain.getText().add(m1216d(view));
                    if (view.getImportantForAccessibility() == 0) {
                        view.setImportantForAccessibility(1);
                    }
                }
                view.sendAccessibilityEventUnchecked(obtain);
                return;
            }
            if (i != 32) {
                if (view.getParent() != null) {
                    try {
                        view.getParent().notifySubtreeAccessibilityStateChanged(view, view, i);
                        return;
                    } catch (AbstractMethodError e) {
                        Log.e("ViewCompat", view.getParent().getClass().getSimpleName().concat(" does not fully implement ViewParent"), e);
                        return;
                    }
                }
                return;
            }
            AccessibilityEvent obtain2 = AccessibilityEvent.obtain();
            view.onInitializeAccessibilityEvent(obtain2);
            obtain2.setEventType(32);
            obtain2.setContentChangeTypes(i);
            obtain2.setSource(view);
            view.onPopulateAccessibilityEvent(obtain2);
            obtain2.getText().add(m1216d(view));
            accessibilityManager.sendAccessibilityEvent(obtain2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: h */
    public static C0541f m1220h(View view, C0541f c0541f) {
        if (Log.isLoggable("ViewCompat", 3)) {
            Log.d("ViewCompat", "performReceiveContent: " + c0541f + ", view=" + view.getClass().getSimpleName() + "[" + view.getId() + "]");
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return AbstractC0517L.m1210b(view, c0541f);
        }
        InterfaceC0563q interfaceC0563q = (InterfaceC0563q) view.getTag(R.id.tag_on_receive_content_listener);
        InterfaceC0565r interfaceC0565r = f1920e;
        if (interfaceC0563q == null) {
            if (view instanceof InterfaceC0565r) {
                interfaceC0565r = (InterfaceC0565r) view;
            }
            return interfaceC0565r.mo1328a(c0541f);
        }
        C0541f m1704a = ((C0793r) interfaceC0563q).m1704a(view, c0541f);
        if (m1704a == null) {
            return null;
        }
        if (view instanceof InterfaceC0565r) {
            interfaceC0565r = (InterfaceC0565r) view;
        }
        return interfaceC0565r.mo1328a(m1704a);
    }

    /* renamed from: i */
    public static void m1221i(View view, int i) {
        ArrayList m1217e = m1217e(view);
        for (int i3 = 0; i3 < m1217e.size(); i3++) {
            if (((C0614d) m1217e.get(i3)).m1399a() == i) {
                m1217e.remove(i3);
                return;
            }
        }
    }

    /* renamed from: j */
    public static void m1222j(View view, C0614d c0614d, InterfaceC0628r interfaceC0628r) {
        C0614d c0614d2 = new C0614d(null, c0614d.f2144b, null, interfaceC0628r, c0614d.f2145c);
        View.AccessibilityDelegate m1215c = m1215c(view);
        C0533b c0533b = m1215c == null ? null : m1215c instanceof C0531a ? ((C0531a) m1215c).f1931a : new C0533b(m1215c);
        if (c0533b == null) {
            c0533b = new C0533b();
        }
        m1224l(view, c0533b);
        m1221i(view, c0614d2.m1399a());
        m1217e(view).add(c0614d2);
        m1219g(view, 0);
    }

    /* renamed from: k */
    public static void m1223k(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i) {
        if (Build.VERSION.SDK_INT >= 29) {
            AbstractC0515J.m1201d(view, context, iArr, attributeSet, typedArray, i, 0);
        }
    }

    /* renamed from: l */
    public static void m1224l(View view, C0533b c0533b) {
        if (c0533b == null && (m1215c(view) instanceof C0531a)) {
            c0533b = new C0533b();
        }
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
        view.setAccessibilityDelegate(c0533b == null ? null : c0533b.f1934b);
    }

    /* renamed from: m */
    public static void m1225m(View view, CharSequence charSequence) {
        new C0581z(R.id.tag_accessibility_pane_title, CharSequence.class, 8, 28, 1).m1137f(view, charSequence);
        ViewTreeObserverOnGlobalLayoutListenerC0506A viewTreeObserverOnGlobalLayoutListenerC0506A = f1921f;
        if (charSequence == null) {
            viewTreeObserverOnGlobalLayoutListenerC0506A.f1903b.remove(view);
            view.removeOnAttachStateChangeListener(viewTreeObserverOnGlobalLayoutListenerC0506A);
            view.getViewTreeObserver().removeOnGlobalLayoutListener(viewTreeObserverOnGlobalLayoutListenerC0506A);
        } else {
            viewTreeObserverOnGlobalLayoutListenerC0506A.f1903b.put(view, Boolean.valueOf(view.isShown() && view.getWindowVisibility() == 0));
            view.addOnAttachStateChangeListener(viewTreeObserverOnGlobalLayoutListenerC0506A);
            if (view.isAttachedToWindow()) {
                view.getViewTreeObserver().addOnGlobalLayoutListener(viewTreeObserverOnGlobalLayoutListenerC0506A);
            }
        }
    }
}
