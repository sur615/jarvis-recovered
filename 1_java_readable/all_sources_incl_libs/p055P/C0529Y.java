package p055P;

import android.view.View;
import java.lang.ref.WeakReference;
import p009C0.C0079a;

/* renamed from: P.Y */
/* loaded from: classes.dex */
public final class C0529Y {

    /* renamed from: a */
    public final WeakReference f1930a;

    public C0529Y(View view) {
        this.f1930a = new WeakReference(view);
    }

    /* renamed from: a */
    public final void m1239a(float f3) {
        View view = (View) this.f1930a.get();
        if (view != null) {
            view.animate().alpha(f3);
        }
    }

    /* renamed from: b */
    public final void m1240b() {
        View view = (View) this.f1930a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    /* renamed from: c */
    public final void m1241c(long j) {
        View view = (View) this.f1930a.get();
        if (view != null) {
            view.animate().setDuration(j);
        }
    }

    /* renamed from: d */
    public final void m1242d(InterfaceC0530Z interfaceC0530Z) {
        View view = (View) this.f1930a.get();
        if (view != null) {
            if (interfaceC0530Z != null) {
                view.animate().setListener(new C0079a(interfaceC0530Z, view));
            } else {
                view.animate().setListener(null);
            }
        }
    }

    /* renamed from: e */
    public final void m1243e(float f3) {
        View view = (View) this.f1930a.get();
        if (view != null) {
            view.animate().translationY(f3);
        }
    }
}
