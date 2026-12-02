package p165t0;

import android.widget.FrameLayout;
import com.jarvis.assistant.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import p161s.C2012b;

/* renamed from: t0.p */
/* loaded from: classes.dex */
public abstract class AbstractC2089p {

    /* renamed from: a */
    public static final C2074a f6983a;

    /* renamed from: b */
    public static final ThreadLocal f6984b;

    /* renamed from: c */
    public static final ArrayList f6985c;

    static {
        C2074a c2074a = new C2074a();
        c2074a.f6918B = new ArrayList();
        c2074a.f6921E = false;
        c2074a.f6922F = 0;
        c2074a.f6919C = false;
        c2074a.m4350I(new C2080g(2));
        c2074a.m4350I(new C2078e());
        c2074a.m4350I(new C2080g(1));
        f6983a = c2074a;
        f6984b = new ThreadLocal();
        f6985c = new ArrayList();
    }

    /* renamed from: a */
    public static void m4385a(FrameLayout frameLayout, AbstractC2085l abstractC2085l) {
        ArrayList arrayList = f6985c;
        if (arrayList.contains(frameLayout) || !frameLayout.isLaidOut()) {
            return;
        }
        arrayList.add(frameLayout);
        if (abstractC2085l == null) {
            abstractC2085l = f6983a;
        }
        AbstractC2085l clone = abstractC2085l.clone();
        ArrayList arrayList2 = (ArrayList) m4386b().getOrDefault(frameLayout, null);
        if (arrayList2 != null && arrayList2.size() > 0) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                ((AbstractC2085l) it.next()).mo4357w(frameLayout);
            }
        }
        clone.m4377h(frameLayout, true);
        if (frameLayout.getTag(R.id.transition_current_scene) != null) {
            throw new ClassCastException();
        }
        frameLayout.setTag(R.id.transition_current_scene, null);
        ViewTreeObserverOnPreDrawListenerC2088o viewTreeObserverOnPreDrawListenerC2088o = new ViewTreeObserverOnPreDrawListenerC2088o();
        viewTreeObserverOnPreDrawListenerC2088o.f6981b = clone;
        viewTreeObserverOnPreDrawListenerC2088o.f6982c = frameLayout;
        frameLayout.addOnAttachStateChangeListener(viewTreeObserverOnPreDrawListenerC2088o);
        frameLayout.getViewTreeObserver().addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC2088o);
    }

    /* renamed from: b */
    public static C2012b m4386b() {
        C2012b c2012b;
        ThreadLocal threadLocal = f6984b;
        WeakReference weakReference = (WeakReference) threadLocal.get();
        if (weakReference != null && (c2012b = (C2012b) weakReference.get()) != null) {
            return c2012b;
        }
        C2012b c2012b2 = new C2012b();
        threadLocal.set(new WeakReference(c2012b2));
        return c2012b2;
    }
}
