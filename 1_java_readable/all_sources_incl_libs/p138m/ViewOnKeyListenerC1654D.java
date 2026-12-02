package p138m;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.jarvis.assistant.R;
import p084X0.ViewOnAttachStateChangeListenerC0890l;
import p141n.C1780J0;
import p141n.C1855r0;

/* renamed from: m.D */
/* loaded from: classes.dex */
public final class ViewOnKeyListenerC1654D extends AbstractC1676u implements PopupWindow.OnDismissListener, View.OnKeyListener {

    /* renamed from: c */
    public final Context f5954c;

    /* renamed from: d */
    public final MenuC1668m f5955d;

    /* renamed from: e */
    public final C1665j f5956e;

    /* renamed from: f */
    public final boolean f5957f;

    /* renamed from: g */
    public final int f5958g;

    /* renamed from: h */
    public final int f5959h;

    /* renamed from: i */
    public final C1780J0 f5960i;

    /* renamed from: l */
    public C1677v f5963l;

    /* renamed from: m */
    public View f5964m;

    /* renamed from: n */
    public View f5965n;

    /* renamed from: o */
    public InterfaceC1679x f5966o;

    /* renamed from: p */
    public ViewTreeObserver f5967p;

    /* renamed from: q */
    public boolean f5968q;

    /* renamed from: r */
    public boolean f5969r;

    /* renamed from: s */
    public int f5970s;

    /* renamed from: u */
    public boolean f5972u;

    /* renamed from: j */
    public final ViewTreeObserverOnGlobalLayoutListenerC1659d f5961j = new ViewTreeObserverOnGlobalLayoutListenerC1659d(1, this);

    /* renamed from: k */
    public final ViewOnAttachStateChangeListenerC0890l f5962k = new ViewOnAttachStateChangeListenerC0890l(3, this);

    /* renamed from: t */
    public int f5971t = 0;

    public ViewOnKeyListenerC1654D(int i, Context context, View view, MenuC1668m menuC1668m, boolean z2) {
        this.f5954c = context;
        this.f5955d = menuC1668m;
        this.f5957f = z2;
        this.f5956e = new C1665j(menuC1668m, LayoutInflater.from(context), z2, R.layout.abc_popup_menu_item_layout);
        this.f5959h = i;
        Resources resources = context.getResources();
        this.f5958g = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f5964m = view;
        this.f5960i = new C1780J0(context, null, i);
        menuC1668m.m3754b(this, context);
    }

    @Override // p138m.InterfaceC1680y
    /* renamed from: a */
    public final void mo3720a(MenuC1668m menuC1668m, boolean z2) {
        if (menuC1668m != this.f5955d) {
            return;
        }
        dismiss();
        InterfaceC1679x interfaceC1679x = this.f5966o;
        if (interfaceC1679x != null) {
            interfaceC1679x.mo3396a(menuC1668m, z2);
        }
    }

    @Override // p138m.InterfaceC1653C
    /* renamed from: b */
    public final boolean mo3717b() {
        return !this.f5968q && this.f5960i.f6182A.isShowing();
    }

    @Override // p138m.InterfaceC1653C
    public final void dismiss() {
        if (mo3717b()) {
            this.f5960i.dismiss();
        }
    }

    @Override // p138m.InterfaceC1653C
    /* renamed from: e */
    public final void mo3718e() {
        View view;
        if (mo3717b()) {
            return;
        }
        if (this.f5968q || (view = this.f5964m) == null) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
        this.f5965n = view;
        C1780J0 c1780j0 = this.f5960i;
        c1780j0.f6182A.setOnDismissListener(this);
        c1780j0.f6198q = this;
        c1780j0.f6207z = true;
        c1780j0.f6182A.setFocusable(true);
        View view2 = this.f5965n;
        boolean z2 = this.f5967p == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.f5967p = viewTreeObserver;
        if (z2) {
            viewTreeObserver.addOnGlobalLayoutListener(this.f5961j);
        }
        view2.addOnAttachStateChangeListener(this.f5962k);
        c1780j0.f6197p = view2;
        c1780j0.f6194m = this.f5971t;
        boolean z3 = this.f5969r;
        Context context = this.f5954c;
        C1665j c1665j = this.f5956e;
        if (!z3) {
            this.f5970s = AbstractC1676u.m3773m(c1665j, context, this.f5958g);
            this.f5969r = true;
        }
        c1780j0.m4014r(this.f5970s);
        c1780j0.f6182A.setInputMethodMode(2);
        Rect rect = this.f6108b;
        c1780j0.f6206y = rect != null ? new Rect(rect) : null;
        c1780j0.mo3718e();
        C1855r0 c1855r0 = c1780j0.f6185d;
        c1855r0.setOnKeyListener(this);
        if (this.f5972u) {
            MenuC1668m menuC1668m = this.f5955d;
            if (menuC1668m.f6054m != null) {
                FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) c1855r0, false);
                TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
                if (textView != null) {
                    textView.setText(menuC1668m.f6054m);
                }
                frameLayout.setEnabled(false);
                c1855r0.addHeaderView(frameLayout, null, false);
            }
        }
        c1780j0.mo4012o(c1665j);
        c1780j0.mo3718e();
    }

    @Override // p138m.InterfaceC1680y
    /* renamed from: f */
    public final boolean mo3721f() {
        return false;
    }

    @Override // p138m.InterfaceC1680y
    /* renamed from: g */
    public final boolean mo3722g(SubMenuC1655E subMenuC1655E) {
        if (subMenuC1655E.hasVisibleItems()) {
            View view = this.f5965n;
            C1678w c1678w = new C1678w(this.f5959h, this.f5954c, view, subMenuC1655E, this.f5957f);
            InterfaceC1679x interfaceC1679x = this.f5966o;
            c1678w.f6117h = interfaceC1679x;
            AbstractC1676u abstractC1676u = c1678w.f6118i;
            if (abstractC1676u != null) {
                abstractC1676u.mo3724i(interfaceC1679x);
            }
            boolean m3774u = AbstractC1676u.m3774u(subMenuC1655E);
            c1678w.f6116g = m3774u;
            AbstractC1676u abstractC1676u2 = c1678w.f6118i;
            if (abstractC1676u2 != null) {
                abstractC1676u2.mo3727o(m3774u);
            }
            c1678w.f6119j = this.f5963l;
            this.f5963l = null;
            this.f5955d.m3755c(false);
            C1780J0 c1780j0 = this.f5960i;
            int i = c1780j0.f6188g;
            int m4008f = c1780j0.m4008f();
            if ((Gravity.getAbsoluteGravity(this.f5971t, this.f5964m.getLayoutDirection()) & 7) == 5) {
                i += this.f5964m.getWidth();
            }
            if (!c1678w.m3776b()) {
                if (c1678w.f6114e != null) {
                    c1678w.m3778d(i, m4008f, true, true);
                }
            }
            InterfaceC1679x interfaceC1679x2 = this.f5966o;
            if (interfaceC1679x2 != null) {
                interfaceC1679x2.mo3397b(subMenuC1655E);
            }
            return true;
        }
        return false;
    }

    @Override // p138m.InterfaceC1680y
    /* renamed from: h */
    public final void mo3723h() {
        this.f5969r = false;
        C1665j c1665j = this.f5956e;
        if (c1665j != null) {
            c1665j.notifyDataSetChanged();
        }
    }

    @Override // p138m.InterfaceC1680y
    /* renamed from: i */
    public final void mo3724i(InterfaceC1679x interfaceC1679x) {
        this.f5966o = interfaceC1679x;
    }

    @Override // p138m.InterfaceC1653C
    /* renamed from: j */
    public final C1855r0 mo3719j() {
        return this.f5960i.f6185d;
    }

    @Override // p138m.AbstractC1676u
    /* renamed from: l */
    public final void mo3725l(MenuC1668m menuC1668m) {
    }

    @Override // p138m.AbstractC1676u
    /* renamed from: n */
    public final void mo3726n(View view) {
        this.f5964m = view;
    }

    @Override // p138m.AbstractC1676u
    /* renamed from: o */
    public final void mo3727o(boolean z2) {
        this.f5956e.f6037c = z2;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.f5968q = true;
        this.f5955d.m3755c(true);
        ViewTreeObserver viewTreeObserver = this.f5967p;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f5967p = this.f5965n.getViewTreeObserver();
            }
            this.f5967p.removeGlobalOnLayoutListener(this.f5961j);
            this.f5967p = null;
        }
        this.f5965n.removeOnAttachStateChangeListener(this.f5962k);
        C1677v c1677v = this.f5963l;
        if (c1677v != null) {
            c1677v.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // p138m.AbstractC1676u
    /* renamed from: p */
    public final void mo3728p(int i) {
        this.f5971t = i;
    }

    @Override // p138m.AbstractC1676u
    /* renamed from: q */
    public final void mo3729q(int i) {
        this.f5960i.f6188g = i;
    }

    @Override // p138m.AbstractC1676u
    /* renamed from: r */
    public final void mo3730r(PopupWindow.OnDismissListener onDismissListener) {
        this.f5963l = (C1677v) onDismissListener;
    }

    @Override // p138m.AbstractC1676u
    /* renamed from: s */
    public final void mo3731s(boolean z2) {
        this.f5972u = z2;
    }

    @Override // p138m.AbstractC1676u
    /* renamed from: t */
    public final void mo3732t(int i) {
        this.f5960i.m4011n(i);
    }
}
