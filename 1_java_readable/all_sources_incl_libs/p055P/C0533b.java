package p055P;

import android.os.Bundle;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeProvider;
import com.jarvis.assistant.R;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.List;
import p004B.C0031a;
import p059Q.C0614d;
import p059Q.C0619i;
import p059Q.InterfaceC0628r;

/* renamed from: P.b */
/* loaded from: classes.dex */
public class C0533b {

    /* renamed from: c */
    public static final View.AccessibilityDelegate f1932c = new View.AccessibilityDelegate();

    /* renamed from: a */
    public final View.AccessibilityDelegate f1933a;

    /* renamed from: b */
    public final C0531a f1934b;

    public C0533b() {
        this(f1932c);
    }

    /* renamed from: a */
    public boolean mo1246a(View view, AccessibilityEvent accessibilityEvent) {
        return this.f1933a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    /* renamed from: b */
    public C0031a mo1247b(View view) {
        AccessibilityNodeProvider accessibilityNodeProvider = this.f1933a.getAccessibilityNodeProvider(view);
        if (accessibilityNodeProvider != null) {
            return new C0031a(13, accessibilityNodeProvider);
        }
        return null;
    }

    /* renamed from: c */
    public void mo428c(View view, AccessibilityEvent accessibilityEvent) {
        this.f1933a.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    /* renamed from: d */
    public void mo429d(View view, C0619i c0619i) {
        this.f1933a.onInitializeAccessibilityNodeInfo(view, c0619i.f2147a);
    }

    /* renamed from: e */
    public void mo1248e(View view, AccessibilityEvent accessibilityEvent) {
        this.f1933a.onPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    /* renamed from: f */
    public boolean mo1249f(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        return this.f1933a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    /* renamed from: g */
    public boolean mo430g(View view, int i, Bundle bundle) {
        boolean z2;
        WeakReference weakReference;
        ClickableSpan clickableSpan;
        List list = (List) view.getTag(R.id.tag_accessibility_actions);
        if (list == null) {
            list = Collections.emptyList();
        }
        boolean z3 = false;
        int i3 = 0;
        while (true) {
            if (i3 >= list.size()) {
                break;
            }
            C0614d c0614d = (C0614d) list.get(i3);
            if (c0614d.m1399a() == i) {
                InterfaceC0628r interfaceC0628r = c0614d.f2146d;
                if (interfaceC0628r != null) {
                    Class cls = c0614d.f2145c;
                    if (cls != null) {
                        try {
                            if (cls.getDeclaredConstructor(null).newInstance(null) == null) {
                                throw null;
                            }
                            throw new ClassCastException();
                        } catch (Exception e) {
                            Log.e("A11yActionCompat", "Failed to execute command with argument class ViewCommandArgument: ".concat(cls.getName()), e);
                        }
                    }
                    z2 = interfaceC0628r.mo88c(view);
                }
            } else {
                i3++;
            }
        }
        z2 = false;
        if (!z2) {
            z2 = this.f1933a.performAccessibilityAction(view, i, bundle);
        }
        if (z2 || i != R.id.accessibility_action_clickable_span || bundle == null) {
            return z2;
        }
        int i4 = bundle.getInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", -1);
        SparseArray sparseArray = (SparseArray) view.getTag(R.id.tag_accessibility_clickable_spans);
        if (sparseArray != null && (weakReference = (WeakReference) sparseArray.get(i4)) != null && (clickableSpan = (ClickableSpan) weakReference.get()) != null) {
            CharSequence text = view.createAccessibilityNodeInfo().getText();
            ClickableSpan[] clickableSpanArr = text instanceof Spanned ? (ClickableSpan[]) ((Spanned) text).getSpans(0, text.length(), ClickableSpan.class) : null;
            int i5 = 0;
            while (true) {
                if (clickableSpanArr == null || i5 >= clickableSpanArr.length) {
                    break;
                }
                if (clickableSpan.equals(clickableSpanArr[i5])) {
                    clickableSpan.onClick(view);
                    z3 = true;
                    break;
                }
                i5++;
            }
        }
        return z3;
    }

    /* renamed from: h */
    public void mo1250h(View view, int i) {
        this.f1933a.sendAccessibilityEvent(view, i);
    }

    /* renamed from: i */
    public void mo1251i(View view, AccessibilityEvent accessibilityEvent) {
        this.f1933a.sendAccessibilityEventUnchecked(view, accessibilityEvent);
    }

    public C0533b(View.AccessibilityDelegate accessibilityDelegate) {
        this.f1933a = accessibilityDelegate;
        this.f1934b = new C0531a(this);
    }
}
