package p017E0;

import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.sidesheet.SideSheetBehavior;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import p004B.AbstractC0032b;
import p012D.RunnableC0140a;
import p055P.AbstractC0521P;

/* renamed from: E0.i */
/* loaded from: classes.dex */
public final class C0182i {

    /* renamed from: a */
    public final /* synthetic */ int f662a;

    /* renamed from: b */
    public int f663b;

    /* renamed from: c */
    public boolean f664c;

    /* renamed from: d */
    public final Runnable f665d;

    /* renamed from: e */
    public final /* synthetic */ AbstractC0032b f666e;

    public C0182i(SideSheetBehavior sideSheetBehavior) {
        this.f662a = 1;
        this.f666e = sideSheetBehavior;
        this.f665d = new RunnableC0140a(6, this);
    }

    /* renamed from: a */
    public final void m427a(int i) {
        Runnable runnable = this.f665d;
        AbstractC0032b abstractC0032b = this.f666e;
        switch (this.f662a) {
            case 0:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) abstractC0032b;
                WeakReference weakReference = bottomSheetBehavior.f4082U;
                if (weakReference != null && weakReference.get() != null) {
                    this.f663b = i;
                    if (!this.f664c) {
                        WeakHashMap weakHashMap = AbstractC0521P.f1916a;
                        ((View) bottomSheetBehavior.f4082U.get()).postOnAnimation((RunnableC0181h) runnable);
                        this.f664c = true;
                        break;
                    }
                }
                break;
            default:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) abstractC0032b;
                WeakReference weakReference2 = sideSheetBehavior.f4309p;
                if (weakReference2 != null && weakReference2.get() != null) {
                    this.f663b = i;
                    if (!this.f664c) {
                        WeakHashMap weakHashMap2 = AbstractC0521P.f1916a;
                        ((View) sideSheetBehavior.f4309p.get()).postOnAnimation((RunnableC0140a) runnable);
                        this.f664c = true;
                        break;
                    }
                }
                break;
        }
    }

    public C0182i(BottomSheetBehavior bottomSheetBehavior) {
        this.f662a = 0;
        this.f666e = bottomSheetBehavior;
        this.f665d = new RunnableC0181h(0, this);
    }
}
