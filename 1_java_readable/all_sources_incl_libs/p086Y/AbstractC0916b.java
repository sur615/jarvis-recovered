package p086Y;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.android.material.chip.Chip;
import java.util.ArrayList;
import java.util.Collections;
import java.util.WeakHashMap;
import p004B.C0031a;
import p037J0.C0369d;
import p055P.AbstractC0521P;
import p055P.C0533b;
import p059Q.C0619i;
import p075U0.C0752e;
import p092a.AbstractC0979a;
import p161s.C2022l;

/* renamed from: Y.b */
/* loaded from: classes.dex */
public abstract class AbstractC0916b extends C0533b {

    /* renamed from: n */
    public static final Rect f3071n = new Rect(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);

    /* renamed from: o */
    public static final C0752e f3072o = new C0752e();

    /* renamed from: p */
    public static final C0752e f3073p = new C0752e();

    /* renamed from: h */
    public final AccessibilityManager f3078h;

    /* renamed from: i */
    public final Chip f3079i;

    /* renamed from: j */
    public C0915a f3080j;

    /* renamed from: d */
    public final Rect f3074d = new Rect();

    /* renamed from: e */
    public final Rect f3075e = new Rect();

    /* renamed from: f */
    public final Rect f3076f = new Rect();

    /* renamed from: g */
    public final int[] f3077g = new int[2];

    /* renamed from: k */
    public int f3081k = Integer.MIN_VALUE;

    /* renamed from: l */
    public int f3082l = Integer.MIN_VALUE;

    /* renamed from: m */
    public int f3083m = Integer.MIN_VALUE;

    public AbstractC0916b(Chip chip) {
        if (chip == null) {
            throw new IllegalArgumentException("View may not be null");
        }
        this.f3079i = chip;
        this.f3078h = (AccessibilityManager) chip.getContext().getSystemService("accessibility");
        chip.setFocusable(true);
        WeakHashMap weakHashMap = AbstractC0521P.f1916a;
        if (chip.getImportantForAccessibility() == 0) {
            chip.setImportantForAccessibility(1);
        }
    }

    @Override // p055P.C0533b
    /* renamed from: b */
    public final C0031a mo1247b(View view) {
        if (this.f3080j == null) {
            this.f3080j = new C0915a(this);
        }
        return this.f3080j;
    }

    @Override // p055P.C0533b
    /* renamed from: d */
    public final void mo429d(View view, C0619i c0619i) {
        View.AccessibilityDelegate accessibilityDelegate = this.f1933a;
        AccessibilityNodeInfo accessibilityNodeInfo = c0619i.f2147a;
        accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        Chip chip = ((C0369d) this).f1251q;
        accessibilityNodeInfo.setCheckable(chip.m2596d());
        accessibilityNodeInfo.setClickable(chip.isClickable());
        c0619i.m1432h(chip.getAccessibilityClassName());
        accessibilityNodeInfo.setText(chip.getText());
    }

    /* renamed from: j */
    public final boolean m1863j(int i) {
        if (this.f3082l != i) {
            return false;
        }
        this.f3082l = Integer.MIN_VALUE;
        C0369d c0369d = (C0369d) this;
        if (i == 1) {
            Chip chip = c0369d.f1251q;
            chip.f4167n = false;
            chip.refreshDrawableState();
        }
        m1868q(i, 8);
        return true;
    }

    /* renamed from: k */
    public final C0619i m1864k(int i) {
        AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain();
        C0619i c0619i = new C0619i(obtain);
        obtain.setEnabled(true);
        obtain.setFocusable(true);
        c0619i.m1432h("android.view.View");
        Rect rect = f3071n;
        obtain.setBoundsInParent(rect);
        obtain.setBoundsInScreen(rect);
        Chip chip = this.f3079i;
        obtain.setParent(chip);
        mo743o(i, c0619i);
        if (c0619i.m1431g() == null && obtain.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        Rect rect2 = this.f3075e;
        c0619i.m1430f(rect2);
        if (rect2.equals(rect)) {
            throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
        }
        int actions = obtain.getActions();
        if ((actions & 64) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        if ((actions & 128) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        obtain.setPackageName(chip.getContext().getPackageName());
        c0619i.f2148b = i;
        obtain.setSource(chip, i);
        if (this.f3081k == i) {
            obtain.setAccessibilityFocused(true);
            c0619i.m1426a(128);
        } else {
            obtain.setAccessibilityFocused(false);
            c0619i.m1426a(64);
        }
        boolean z2 = this.f3082l == i;
        if (z2) {
            c0619i.m1426a(2);
        } else if (obtain.isFocusable()) {
            c0619i.m1426a(1);
        }
        obtain.setFocused(z2);
        int[] iArr = this.f3077g;
        chip.getLocationOnScreen(iArr);
        Rect rect3 = this.f3074d;
        obtain.getBoundsInScreen(rect3);
        if (rect3.equals(rect)) {
            c0619i.m1430f(rect3);
            rect3.offset(iArr[0] - chip.getScrollX(), iArr[1] - chip.getScrollY());
        }
        Rect rect4 = this.f3076f;
        if (chip.getLocalVisibleRect(rect4)) {
            rect4.offset(iArr[0] - chip.getScrollX(), iArr[1] - chip.getScrollY());
            if (rect3.intersect(rect4)) {
                obtain.setBoundsInScreen(rect3);
                if (!rect3.isEmpty() && chip.getWindowVisibility() == 0) {
                    Object parent = chip.getParent();
                    while (true) {
                        if (parent instanceof View) {
                            View view = (View) parent;
                            if (view.getAlpha() <= 0.0f || view.getVisibility() != 0) {
                                break;
                            }
                            parent = view.getParent();
                        } else if (parent != null) {
                            obtain.setVisibleToUser(true);
                        }
                    }
                }
            }
        }
        return c0619i;
    }

    /* renamed from: l */
    public abstract void mo742l(ArrayList arrayList);

    /* JADX WARN: Removed duplicated region for block: B:26:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ef  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m1865m(int i, Rect rect) {
        int i3;
        int i4;
        Object obj;
        C0619i c0619i;
        int i5;
        int i6;
        int i7;
        ArrayList arrayList = new ArrayList();
        mo742l(arrayList);
        C2022l c2022l = new C2022l();
        for (int i8 = 0; i8 < arrayList.size(); i8++) {
            c2022l.m4261c(((Integer) arrayList.get(i8)).intValue(), m1864k(((Integer) arrayList.get(i8)).intValue()));
        }
        int i9 = this.f3082l;
        int i10 = Integer.MIN_VALUE;
        C0619i c0619i2 = i9 == Integer.MIN_VALUE ? null : (C0619i) c2022l.m4260b(i9, null);
        C0752e c0752e = f3072o;
        C0752e c0752e2 = f3073p;
        Chip chip = this.f3079i;
        if (i == 1 || i == 2) {
            i3 = 0;
            i4 = -1;
            WeakHashMap weakHashMap = AbstractC0521P.f1916a;
            boolean z2 = chip.getLayoutDirection() == 1;
            c0752e2.getClass();
            int i11 = c2022l.f6773d;
            ArrayList arrayList2 = new ArrayList(i11);
            for (int i12 = 0; i12 < i11; i12++) {
                arrayList2.add((C0619i) c2022l.f6772c[i12]);
            }
            Collections.sort(arrayList2, new C0917c(z2, c0752e));
            if (i == 1) {
                int size = arrayList2.size();
                if (c0619i2 != null) {
                    size = arrayList2.indexOf(c0619i2);
                }
                int i13 = size - 1;
                if (i13 >= 0) {
                    obj = arrayList2.get(i13);
                    c0619i = (C0619i) obj;
                }
                obj = null;
                c0619i = (C0619i) obj;
            } else {
                if (i != 2) {
                    throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD}.");
                }
                int size2 = arrayList2.size();
                int lastIndexOf = (c0619i2 == null ? -1 : arrayList2.lastIndexOf(c0619i2)) + 1;
                if (lastIndexOf < size2) {
                    obj = arrayList2.get(lastIndexOf);
                    c0619i = (C0619i) obj;
                }
                obj = null;
                c0619i = (C0619i) obj;
            }
        } else {
            if (i != 17 && i != 33 && i != 66 && i != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            Rect rect2 = new Rect();
            int i14 = this.f3082l;
            if (i14 != Integer.MIN_VALUE) {
                m1866n(i14).m1430f(rect2);
            } else if (rect != null) {
                rect2.set(rect);
            } else {
                int width = chip.getWidth();
                int height = chip.getHeight();
                if (i == 17) {
                    i4 = -1;
                    rect2.set(width, 0, width, height);
                } else if (i == 33) {
                    i4 = -1;
                    rect2.set(0, height, width, height);
                } else if (i == 66) {
                    rect2.set(-1, 0, -1, height);
                    i4 = -1;
                } else {
                    if (i != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                    rect2.set(0, -1, width, -1);
                    i4 = -1;
                }
                Rect rect3 = new Rect(rect2);
                if (i != 17) {
                    i3 = 0;
                    rect3.offset(rect2.width() + 1, 0);
                } else if (i == 33) {
                    i3 = 0;
                    rect3.offset(0, rect2.height() + 1);
                } else if (i == 66) {
                    i3 = 0;
                    rect3.offset(-(rect2.width() + 1), 0);
                } else {
                    if (i != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                    i3 = 0;
                    rect3.offset(0, -(rect2.height() + 1));
                }
                c0752e2.getClass();
                i6 = c2022l.f6773d;
                Rect rect4 = new Rect();
                c0619i = null;
                for (i7 = i3; i7 < i6; i7++) {
                    C0619i c0619i3 = (C0619i) c2022l.f6772c[i7];
                    if (c0619i3 != c0619i2) {
                        c0752e.getClass();
                        c0619i3.m1430f(rect4);
                        if (AbstractC0979a.m2018A(i, rect2, rect4)) {
                            if (AbstractC0979a.m2018A(i, rect2, rect3) && !AbstractC0979a.m2044g(i, rect2, rect4, rect3)) {
                                if (!AbstractC0979a.m2044g(i, rect2, rect3, rect4)) {
                                    int m2022E = AbstractC0979a.m2022E(i, rect2, rect4);
                                    int m2023F = AbstractC0979a.m2023F(i, rect2, rect4);
                                    int i15 = (m2023F * m2023F) + (m2022E * 13 * m2022E);
                                    int m2022E2 = AbstractC0979a.m2022E(i, rect2, rect3);
                                    int m2023F2 = AbstractC0979a.m2023F(i, rect2, rect3);
                                    if (i15 >= (m2023F2 * m2023F2) + (m2022E2 * 13 * m2022E2)) {
                                    }
                                }
                            }
                            rect3.set(rect4);
                            c0619i = c0619i3;
                        }
                    }
                }
            }
            i4 = -1;
            Rect rect32 = new Rect(rect2);
            if (i != 17) {
            }
            c0752e2.getClass();
            i6 = c2022l.f6773d;
            Rect rect42 = new Rect();
            c0619i = null;
            while (i7 < i6) {
            }
        }
        C0619i c0619i4 = c0619i;
        if (c0619i4 != null) {
            int i16 = i3;
            while (true) {
                if (i16 >= c2022l.f6773d) {
                    i5 = i4;
                    break;
                }
                if (c2022l.f6772c[i16] == c0619i4) {
                    i5 = i16;
                    break;
                }
                i16++;
            }
            i10 = c2022l.f6771b[i5];
        }
        return m1867p(i10);
    }

    /* renamed from: n */
    public final C0619i m1866n(int i) {
        if (i != -1) {
            return m1864k(i);
        }
        Chip chip = this.f3079i;
        AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain(chip);
        C0619i c0619i = new C0619i(obtain);
        WeakHashMap weakHashMap = AbstractC0521P.f1916a;
        chip.onInitializeAccessibilityNodeInfo(obtain);
        ArrayList arrayList = new ArrayList();
        mo742l(arrayList);
        if (obtain.getChildCount() > 0 && arrayList.size() > 0) {
            throw new RuntimeException("Views cannot have both real and virtual children");
        }
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            c0619i.f2147a.addChild(chip, ((Integer) arrayList.get(i3)).intValue());
        }
        return c0619i;
    }

    /* renamed from: o */
    public abstract void mo743o(int i, C0619i c0619i);

    /* renamed from: p */
    public final boolean m1867p(int i) {
        int i3;
        Chip chip = this.f3079i;
        if ((!chip.isFocused() && !chip.requestFocus()) || (i3 = this.f3082l) == i) {
            return false;
        }
        if (i3 != Integer.MIN_VALUE) {
            m1863j(i3);
        }
        if (i == Integer.MIN_VALUE) {
            return false;
        }
        this.f3082l = i;
        C0369d c0369d = (C0369d) this;
        if (i == 1) {
            Chip chip2 = c0369d.f1251q;
            chip2.f4167n = true;
            chip2.refreshDrawableState();
        }
        m1868q(i, 8);
        return true;
    }

    /* renamed from: q */
    public final void m1868q(int i, int i3) {
        View view;
        ViewParent parent;
        AccessibilityEvent obtain;
        if (i == Integer.MIN_VALUE || !this.f3078h.isEnabled() || (parent = (view = this.f3079i).getParent()) == null) {
            return;
        }
        if (i != -1) {
            obtain = AccessibilityEvent.obtain(i3);
            C0619i m1866n = m1866n(i);
            obtain.getText().add(m1866n.m1431g());
            AccessibilityNodeInfo accessibilityNodeInfo = m1866n.f2147a;
            obtain.setContentDescription(accessibilityNodeInfo.getContentDescription());
            obtain.setScrollable(accessibilityNodeInfo.isScrollable());
            obtain.setPassword(accessibilityNodeInfo.isPassword());
            obtain.setEnabled(accessibilityNodeInfo.isEnabled());
            obtain.setChecked(accessibilityNodeInfo.isChecked());
            if (obtain.getText().isEmpty() && obtain.getContentDescription() == null) {
                throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
            }
            obtain.setClassName(accessibilityNodeInfo.getClassName());
            obtain.setSource(view, i);
            obtain.setPackageName(view.getContext().getPackageName());
        } else {
            obtain = AccessibilityEvent.obtain(i3);
            view.onInitializeAccessibilityEvent(obtain);
        }
        parent.requestSendAccessibilityEvent(view, obtain);
    }
}
