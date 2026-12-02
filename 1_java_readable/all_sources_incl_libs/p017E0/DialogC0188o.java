package p017E0;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.jarvis.assistant.R;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p004B.C0031a;
import p026G1.C0247h;
import p040K2.AbstractC0415l;
import p055P.AbstractC0510E;
import p055P.AbstractC0521P;
import p056P0.C0586e;
import p056P0.InterfaceC0583b;
import p120h.DialogC1411D;

/* renamed from: E0.o */
/* loaded from: classes.dex */
public final class DialogC0188o extends DialogC1411D {

    /* renamed from: g */
    public BottomSheetBehavior f677g;

    /* renamed from: h */
    public FrameLayout f678h;

    /* renamed from: i */
    public CoordinatorLayout f679i;

    /* renamed from: j */
    public FrameLayout f680j;

    /* renamed from: k */
    public boolean f681k;

    /* renamed from: l */
    public boolean f682l;

    /* renamed from: m */
    public boolean f683m;

    /* renamed from: n */
    public C0187n f684n;

    /* renamed from: o */
    public boolean f685o;

    /* renamed from: p */
    public C0247h f686p;

    /* renamed from: q */
    public C0186m f687q;

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void cancel() {
        if (this.f677g == null) {
            m433i();
        }
        super.cancel();
    }

    /* renamed from: i */
    public final void m433i() {
        if (this.f678h == null) {
            FrameLayout frameLayout = (FrameLayout) View.inflate(getContext(), R.layout.design_bottom_sheet_dialog, null);
            this.f678h = frameLayout;
            this.f679i = (CoordinatorLayout) frameLayout.findViewById(R.id.coordinator);
            FrameLayout frameLayout2 = (FrameLayout) this.f678h.findViewById(R.id.design_bottom_sheet);
            this.f680j = frameLayout2;
            BottomSheetBehavior m2556A = BottomSheetBehavior.m2556A(frameLayout2);
            this.f677g = m2556A;
            C0186m c0186m = this.f687q;
            ArrayList arrayList = m2556A.f4084W;
            if (!arrayList.contains(c0186m)) {
                arrayList.add(c0186m);
            }
            this.f677g.m2562F(this.f681k);
            this.f686p = new C0247h(this.f677g, this.f680j);
        }
    }

    /* renamed from: j */
    public final FrameLayout m434j(View view, int i, ViewGroup.LayoutParams layoutParams) {
        int i3 = 0;
        m433i();
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.f678h.findViewById(R.id.coordinator);
        if (i != 0 && view == null) {
            view = getLayoutInflater().inflate(i, (ViewGroup) coordinatorLayout, false);
        }
        if (this.f685o) {
            FrameLayout frameLayout = this.f680j;
            C0031a c0031a = new C0031a(3, this);
            WeakHashMap weakHashMap = AbstractC0521P.f1916a;
            AbstractC0510E.m1162u(frameLayout, c0031a);
        }
        this.f680j.removeAllViews();
        if (layoutParams == null) {
            this.f680j.addView(view);
        } else {
            this.f680j.addView(view, layoutParams);
        }
        coordinatorLayout.findViewById(R.id.touch_outside).setOnClickListener(new ViewOnClickListenerC0183j(i3, this));
        AbstractC0521P.m1224l(this.f680j, new C0184k(i3, this));
        this.f680j.setOnTouchListener(new ViewOnTouchListenerC0185l(0));
        return this.f678h;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Window window = getWindow();
        if (window != null) {
            boolean z2 = this.f685o && Color.alpha(window.getNavigationBarColor()) < 255;
            FrameLayout frameLayout = this.f678h;
            if (frameLayout != null) {
                frameLayout.setFitsSystemWindows(!z2);
            }
            CoordinatorLayout coordinatorLayout = this.f679i;
            if (coordinatorLayout != null) {
                coordinatorLayout.setFitsSystemWindows(!z2);
            }
            AbstractC0415l.m930C0(window, !z2);
            C0187n c0187n = this.f684n;
            if (c0187n != null) {
                c0187n.m432e(window);
            }
        }
        C0247h c0247h = this.f686p;
        if (c0247h == null) {
            return;
        }
        boolean z3 = this.f681k;
        View view = (View) c0247h.f887d;
        C0586e c0586e = (C0586e) c0247h.f885b;
        if (z3) {
            if (c0586e != null) {
                c0586e.m1370b((InterfaceC0583b) c0247h.f886c, view, false);
            }
        } else if (c0586e != null) {
            c0586e.m1371c(view);
        }
    }

    @Override // p120h.DialogC1411D, p096b.DialogC1121p, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setStatusBarColor(0);
            window.addFlags(Integer.MIN_VALUE);
            window.setLayout(-1, -1);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        C0586e c0586e;
        C0187n c0187n = this.f684n;
        if (c0187n != null) {
            c0187n.m432e(null);
        }
        C0247h c0247h = this.f686p;
        if (c0247h == null || (c0586e = (C0586e) c0247h.f885b) == null) {
            return;
        }
        c0586e.m1371c((View) c0247h.f887d);
    }

    @Override // p096b.DialogC1121p, android.app.Dialog
    public final void onStart() {
        super.onStart();
        BottomSheetBehavior bottomSheetBehavior = this.f677g;
        if (bottomSheetBehavior == null || bottomSheetBehavior.f4073L != 5) {
            return;
        }
        bottomSheetBehavior.m2564H(4);
    }

    @Override // android.app.Dialog
    public final void setCancelable(boolean z2) {
        C0247h c0247h;
        super.setCancelable(z2);
        if (this.f681k != z2) {
            this.f681k = z2;
            BottomSheetBehavior bottomSheetBehavior = this.f677g;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.m2562F(z2);
            }
            if (getWindow() == null || (c0247h = this.f686p) == null) {
                return;
            }
            boolean z3 = this.f681k;
            View view = (View) c0247h.f887d;
            C0586e c0586e = (C0586e) c0247h.f885b;
            if (z3) {
                if (c0586e != null) {
                    c0586e.m1370b((InterfaceC0583b) c0247h.f886c, view, false);
                }
            } else if (c0586e != null) {
                c0586e.m1371c(view);
            }
        }
    }

    @Override // android.app.Dialog
    public final void setCanceledOnTouchOutside(boolean z2) {
        super.setCanceledOnTouchOutside(z2);
        if (z2 && !this.f681k) {
            this.f681k = true;
        }
        this.f682l = z2;
        this.f683m = true;
    }

    @Override // p120h.DialogC1411D, p096b.DialogC1121p, android.app.Dialog
    public final void setContentView(int i) {
        super.setContentView(m434j(null, i, null));
    }

    @Override // p120h.DialogC1411D, p096b.DialogC1121p, android.app.Dialog
    public final void setContentView(View view) {
        super.setContentView(m434j(view, 0, null));
    }

    @Override // p120h.DialogC1411D, p096b.DialogC1121p, android.app.Dialog
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(m434j(view, 0, layoutParams));
    }
}
