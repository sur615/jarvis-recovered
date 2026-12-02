package p059Q;

import android.R;
import android.os.Build;
import android.view.accessibility.AccessibilityNodeInfo;
import com.sun.jna.Function;

/* renamed from: Q.d */
/* loaded from: classes.dex */
public final class C0614d {

    /* renamed from: e */
    public static final C0614d f2135e;

    /* renamed from: f */
    public static final C0614d f2136f;

    /* renamed from: g */
    public static final C0614d f2137g;

    /* renamed from: h */
    public static final C0614d f2138h;

    /* renamed from: i */
    public static final C0614d f2139i;

    /* renamed from: j */
    public static final C0614d f2140j;

    /* renamed from: k */
    public static final C0614d f2141k;

    /* renamed from: l */
    public static final C0614d f2142l;

    /* renamed from: a */
    public final Object f2143a;

    /* renamed from: b */
    public final int f2144b;

    /* renamed from: c */
    public final Class f2145c;

    /* renamed from: d */
    public final InterfaceC0628r f2146d;

    static {
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction2;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction3;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction4;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction5;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction6;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction7;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction8;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction9;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction10;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction11;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction12;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction13;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction14;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction15;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction16;
        new C0614d(1);
        new C0614d(2);
        new C0614d(4);
        new C0614d(8);
        f2135e = new C0614d(16);
        new C0614d(32);
        new C0614d(64);
        new C0614d(128);
        new C0614d(AbstractC0621k.class, Function.MAX_NARGS);
        new C0614d(AbstractC0621k.class, 512);
        new C0614d(AbstractC0622l.class, 1024);
        new C0614d(AbstractC0622l.class, 2048);
        f2136f = new C0614d(4096);
        f2137g = new C0614d(8192);
        new C0614d(16384);
        new C0614d(32768);
        new C0614d(65536);
        new C0614d(AbstractC0626p.class, 131072);
        f2138h = new C0614d(262144);
        f2139i = new C0614d(524288);
        f2140j = new C0614d(1048576);
        new C0614d(AbstractC0627q.class, 2097152);
        int i = Build.VERSION.SDK_INT;
        new C0614d(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN, R.id.accessibilityActionShowOnScreen, null, null, null);
        new C0614d(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION, R.id.accessibilityActionScrollToPosition, null, null, AbstractC0624n.class);
        f2141k = new C0614d(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP, R.id.accessibilityActionScrollUp, null, null, null);
        new C0614d(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT, R.id.accessibilityActionScrollLeft, null, null, null);
        f2142l = new C0614d(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN, R.id.accessibilityActionScrollDown, null, null, null);
        new C0614d(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT, R.id.accessibilityActionScrollRight, null, null, null);
        new C0614d(i >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP : null, R.id.accessibilityActionPageUp, null, null, null);
        if (i >= 29) {
            accessibilityAction16 = AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN;
            accessibilityAction = accessibilityAction16;
        } else {
            accessibilityAction = null;
        }
        new C0614d(accessibilityAction, R.id.accessibilityActionPageDown, null, null, null);
        new C0614d(i >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT : null, R.id.accessibilityActionPageLeft, null, null, null);
        if (i >= 29) {
            accessibilityAction15 = AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT;
            accessibilityAction2 = accessibilityAction15;
        } else {
            accessibilityAction2 = null;
        }
        new C0614d(accessibilityAction2, R.id.accessibilityActionPageRight, null, null, null);
        new C0614d(AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK, R.id.accessibilityActionContextClick, null, null, null);
        new C0614d(AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS, R.id.accessibilityActionSetProgress, null, null, AbstractC0625o.class);
        new C0614d(AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW, R.id.accessibilityActionMoveWindow, null, null, AbstractC0623m.class);
        if (i >= 28) {
            accessibilityAction14 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP;
            accessibilityAction3 = accessibilityAction14;
        } else {
            accessibilityAction3 = null;
        }
        new C0614d(accessibilityAction3, R.id.accessibilityActionShowTooltip, null, null, null);
        if (i >= 28) {
            accessibilityAction13 = AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP;
            accessibilityAction4 = accessibilityAction13;
        } else {
            accessibilityAction4 = null;
        }
        new C0614d(accessibilityAction4, R.id.accessibilityActionHideTooltip, null, null, null);
        new C0614d(i >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD : null, R.id.accessibilityActionPressAndHold, null, null, null);
        if (i >= 30) {
            accessibilityAction12 = AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER;
            accessibilityAction5 = accessibilityAction12;
        } else {
            accessibilityAction5 = null;
        }
        new C0614d(accessibilityAction5, R.id.accessibilityActionImeEnter, null, null, null);
        new C0614d(i >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_START : null, R.id.accessibilityActionDragStart, null, null, null);
        if (i >= 32) {
            accessibilityAction11 = AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_DROP;
            accessibilityAction6 = accessibilityAction11;
        } else {
            accessibilityAction6 = null;
        }
        new C0614d(accessibilityAction6, R.id.accessibilityActionDragDrop, null, null, null);
        if (i >= 32) {
            accessibilityAction10 = AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_CANCEL;
            accessibilityAction7 = accessibilityAction10;
        } else {
            accessibilityAction7 = null;
        }
        new C0614d(accessibilityAction7, R.id.accessibilityActionDragCancel, null, null, null);
        if (i >= 33) {
            accessibilityAction9 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TEXT_SUGGESTIONS;
            accessibilityAction8 = accessibilityAction9;
        } else {
            accessibilityAction8 = null;
        }
        new C0614d(accessibilityAction8, R.id.accessibilityActionShowTextSuggestions, null, null, null);
        new C0614d(i >= 34 ? AbstractC0617g.m1413a() : null, R.id.accessibilityActionScrollInDirection, null, null, null);
    }

    public C0614d(int i) {
        this(null, i, null, null, null);
    }

    /* renamed from: a */
    public final int m1399a() {
        return ((AccessibilityNodeInfo.AccessibilityAction) this.f2143a).getId();
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C0614d)) {
            return false;
        }
        Object obj2 = ((C0614d) obj).f2143a;
        Object obj3 = this.f2143a;
        return obj3 == null ? obj2 == null : obj3.equals(obj2);
    }

    public final int hashCode() {
        Object obj = this.f2143a;
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AccessibilityActionCompat: ");
        String m1425d = C0619i.m1425d(this.f2144b);
        if (m1425d.equals("ACTION_UNKNOWN")) {
            Object obj = this.f2143a;
            if (((AccessibilityNodeInfo.AccessibilityAction) obj).getLabel() != null) {
                m1425d = ((AccessibilityNodeInfo.AccessibilityAction) obj).getLabel().toString();
            }
        }
        sb.append(m1425d);
        return sb.toString();
    }

    public C0614d(Class cls, int i) {
        this(null, i, null, null, cls);
    }

    public C0614d(Object obj, int i, String str, InterfaceC0628r interfaceC0628r, Class cls) {
        this.f2144b = i;
        this.f2146d = interfaceC0628r;
        if (obj == null) {
            this.f2143a = new AccessibilityNodeInfo.AccessibilityAction(i, str);
        } else {
            this.f2143a = obj;
        }
        this.f2145c = cls;
    }
}
