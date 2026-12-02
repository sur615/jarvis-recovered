package p096b;

import android.os.Build;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.C1057x;
import androidx.lifecycle.EnumC1048o;
import androidx.lifecycle.InterfaceC1055v;
import com.jarvis.assistant.p104ui.home.MainActivity;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.jvm.internal.AbstractC1547i;
import p061Q1.C0637H;
import p088Y1.C0927g;
import p106d0.C1337I;

/* renamed from: b.z */
/* loaded from: classes.dex */
public final class C1131z {

    /* renamed from: a */
    public final Runnable f3912a;

    /* renamed from: b */
    public final C0927g f3913b = new C0927g();

    /* renamed from: c */
    public C0637H f3914c;

    /* renamed from: d */
    public final OnBackInvokedCallback f3915d;

    /* renamed from: e */
    public OnBackInvokedDispatcher f3916e;

    /* renamed from: f */
    public boolean f3917f;

    /* renamed from: g */
    public boolean f3918g;

    public C1131z(Runnable runnable) {
        this.f3912a = runnable;
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            this.f3915d = i >= 34 ? C1127v.f3904a.m2482a(new C1123r(this, 0), new C1123r(this, 1), new C1124s(this, 0), new C1124s(this, 1)) : C1125t.f3899a.m2479a(new C1124s(this, 2));
        }
    }

    /* renamed from: a */
    public final void m2483a(InterfaceC1055v interfaceC1055v, C0637H c0637h) {
        AbstractC1547i.m3505e("onBackPressedCallback", c0637h);
        C1057x mo2203e = interfaceC1055v.mo2203e();
        if (mo2203e.f3674d == EnumC1048o.f3658b) {
            return;
        }
        c0637h.f2169b.add(new C1128w(this, mo2203e, c0637h));
        m2487e();
        c0637h.f2170c = new C1130y(0, this, C1131z.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, 0);
    }

    /* renamed from: b */
    public final void m2484b() {
        Object obj;
        if (this.f3914c == null) {
            C0927g c0927g = this.f3913b;
            ListIterator<E> listIterator = c0927g.listIterator(c0927g.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    obj = null;
                    break;
                } else {
                    obj = listIterator.previous();
                    if (((C0637H) obj).f2168a) {
                        break;
                    }
                }
            }
        }
        this.f3914c = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [k2.a, kotlin.jvm.internal.h] */
    /* JADX WARN: Type inference failed for: r2v1, types: [k2.a, kotlin.jvm.internal.h] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Object] */
    /* renamed from: c */
    public final void m2485c() {
        C0637H c0637h;
        C0637H c0637h2 = this.f3914c;
        if (c0637h2 == null) {
            C0927g c0927g = this.f3913b;
            ListIterator listIterator = c0927g.listIterator(c0927g.mo1887f());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    c0637h = 0;
                    break;
                } else {
                    c0637h = listIterator.previous();
                    if (((C0637H) c0637h).f2168a) {
                        break;
                    }
                }
            }
            c0637h2 = c0637h;
        }
        this.f3914c = null;
        if (c0637h2 == null) {
            this.f3912a.run();
            return;
        }
        switch (c0637h2.f2171d) {
            case 0:
                MainActivity mainActivity = (MainActivity) c0637h2.f2172e;
                if (mainActivity.f4727E == 0) {
                    c0637h2.f2168a = false;
                    ?? r22 = c0637h2.f2170c;
                    if (r22 != 0) {
                        r22.invoke();
                    }
                    mainActivity.m2472i().m2485c();
                    c0637h2.f2168a = true;
                    ?? r02 = c0637h2.f2170c;
                    if (r02 != 0) {
                        r02.invoke();
                        break;
                    }
                } else {
                    mainActivity.m3132z(0);
                    break;
                }
                break;
            default:
                C1337I c1337i = (C1337I) c0637h2.f2172e;
                c1337i.m3219y(true);
                if (!c1337i.f4842h.f2168a) {
                    c1337i.f4841g.m2485c();
                    break;
                } else {
                    c1337i.m3180M();
                    break;
                }
        }
    }

    /* renamed from: d */
    public final void m2486d(boolean z2) {
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.f3916e;
        OnBackInvokedCallback onBackInvokedCallback = this.f3915d;
        if (onBackInvokedDispatcher == null || onBackInvokedCallback == null) {
            return;
        }
        C1125t c1125t = C1125t.f3899a;
        if (z2 && !this.f3917f) {
            c1125t.m2480b(onBackInvokedDispatcher, 0, onBackInvokedCallback);
            this.f3917f = true;
        } else {
            if (z2 || !this.f3917f) {
                return;
            }
            c1125t.m2481c(onBackInvokedDispatcher, onBackInvokedCallback);
            this.f3917f = false;
        }
    }

    /* renamed from: e */
    public final void m2487e() {
        boolean z2 = this.f3918g;
        boolean z3 = false;
        C0927g c0927g = this.f3913b;
        if (c0927g == null || !c0927g.isEmpty()) {
            Iterator<E> it = c0927g.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (((C0637H) it.next()).f2168a) {
                    z3 = true;
                    break;
                }
            }
        }
        this.f3918g = z3;
        if (z3 == z2 || Build.VERSION.SDK_INT < 33) {
            return;
        }
        m2486d(z3);
    }
}
