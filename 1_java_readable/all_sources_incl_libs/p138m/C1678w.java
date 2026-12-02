package p138m;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import com.jarvis.assistant.R;

/* renamed from: m.w */
/* loaded from: classes.dex */
public class C1678w {

    /* renamed from: a */
    public final Context f6110a;

    /* renamed from: b */
    public final MenuC1668m f6111b;

    /* renamed from: c */
    public final boolean f6112c;

    /* renamed from: d */
    public final int f6113d;

    /* renamed from: e */
    public View f6114e;

    /* renamed from: g */
    public boolean f6116g;

    /* renamed from: h */
    public InterfaceC1679x f6117h;

    /* renamed from: i */
    public AbstractC1676u f6118i;

    /* renamed from: j */
    public C1677v f6119j;

    /* renamed from: f */
    public int f6115f = 8388611;

    /* renamed from: k */
    public final C1677v f6120k = new C1677v(this);

    public C1678w(int i, Context context, View view, MenuC1668m menuC1668m, boolean z2) {
        this.f6110a = context;
        this.f6111b = menuC1668m;
        this.f6114e = view;
        this.f6112c = z2;
        this.f6113d = i;
    }

    /* renamed from: a */
    public final AbstractC1676u m3775a() {
        AbstractC1676u viewOnKeyListenerC1654D;
        if (this.f6118i == null) {
            Context context = this.f6110a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            if (Math.min(point.x, point.y) >= context.getResources().getDimensionPixelSize(R.dimen.abc_cascading_menus_min_smallest_width)) {
                viewOnKeyListenerC1654D = new ViewOnKeyListenerC1662g(context, this.f6114e, this.f6113d, this.f6112c);
            } else {
                View view = this.f6114e;
                Context context2 = this.f6110a;
                boolean z2 = this.f6112c;
                viewOnKeyListenerC1654D = new ViewOnKeyListenerC1654D(this.f6113d, context2, view, this.f6111b, z2);
            }
            viewOnKeyListenerC1654D.mo3725l(this.f6111b);
            viewOnKeyListenerC1654D.mo3730r(this.f6120k);
            viewOnKeyListenerC1654D.mo3726n(this.f6114e);
            viewOnKeyListenerC1654D.mo3724i(this.f6117h);
            viewOnKeyListenerC1654D.mo3727o(this.f6116g);
            viewOnKeyListenerC1654D.mo3728p(this.f6115f);
            this.f6118i = viewOnKeyListenerC1654D;
        }
        return this.f6118i;
    }

    /* renamed from: b */
    public final boolean m3776b() {
        AbstractC1676u abstractC1676u = this.f6118i;
        return abstractC1676u != null && abstractC1676u.mo3717b();
    }

    /* renamed from: c */
    public void mo3777c() {
        this.f6118i = null;
        C1677v c1677v = this.f6119j;
        if (c1677v != null) {
            c1677v.onDismiss();
        }
    }

    /* renamed from: d */
    public final void m3778d(int i, int i3, boolean z2, boolean z3) {
        AbstractC1676u m3775a = m3775a();
        m3775a.mo3731s(z3);
        if (z2) {
            if ((Gravity.getAbsoluteGravity(this.f6115f, this.f6114e.getLayoutDirection()) & 7) == 5) {
                i -= this.f6114e.getWidth();
            }
            m3775a.mo3729q(i);
            m3775a.mo3732t(i3);
            int i4 = (int) ((this.f6110a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            m3775a.f6108b = new Rect(i - i4, i3 - i4, i + i4, i3 + i4);
        }
        m3775a.mo3718e();
    }
}
