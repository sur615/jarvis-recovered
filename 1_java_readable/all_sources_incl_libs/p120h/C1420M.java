package p120h;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;
import p004B.C0040j;
import p019E2.C0197c;
import p134l.AbstractC1562a;
import p134l.C1569h;
import p138m.InterfaceC1666k;
import p138m.MenuC1668m;
import p141n.C1840k;

/* renamed from: h.M */
/* loaded from: classes.dex */
public final class C1420M extends AbstractC1562a implements InterfaceC1666k {

    /* renamed from: d */
    public final Context f5237d;

    /* renamed from: e */
    public final MenuC1668m f5238e;

    /* renamed from: f */
    public C0197c f5239f;

    /* renamed from: g */
    public WeakReference f5240g;

    /* renamed from: h */
    public final /* synthetic */ C1421N f5241h;

    public C1420M(C1421N c1421n, Context context, C0197c c0197c) {
        this.f5241h = c1421n;
        this.f5237d = context;
        this.f5239f = c0197c;
        MenuC1668m menuC1668m = new MenuC1668m(context);
        menuC1668m.f6053l = 1;
        this.f5238e = menuC1668m;
        menuC1668m.f6046e = this;
    }

    @Override // p134l.AbstractC1562a
    /* renamed from: a */
    public final void mo3357a() {
        C1421N c1421n = this.f5241h;
        if (c1421n.f5256o != this) {
            return;
        }
        if (c1421n.f5263v) {
            c1421n.f5257p = this;
            c1421n.f5258q = this.f5239f;
        } else {
            this.f5239f.m460E(this);
        }
        this.f5239f = null;
        c1421n.m3371e0(false);
        ActionBarContextView actionBarContextView = c1421n.f5253l;
        if (actionBarContextView.f3314l == null) {
            actionBarContextView.m2105e();
        }
        c1421n.f5250i.setHideOnContentScrollEnabled(c1421n.f5244A);
        c1421n.f5256o = null;
    }

    @Override // p134l.AbstractC1562a
    /* renamed from: b */
    public final View mo3358b() {
        WeakReference weakReference = this.f5240g;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // p138m.InterfaceC1666k
    /* renamed from: c */
    public final boolean mo3330c(MenuC1668m menuC1668m, MenuItem menuItem) {
        C0197c c0197c = this.f5239f;
        if (c0197c != null) {
            return ((C0040j) c0197c.f709c).m159y(this, menuItem);
        }
        return false;
    }

    @Override // p134l.AbstractC1562a
    /* renamed from: d */
    public final MenuC1668m mo3359d() {
        return this.f5238e;
    }

    @Override // p134l.AbstractC1562a
    /* renamed from: e */
    public final MenuInflater mo3360e() {
        return new C1569h(this.f5237d);
    }

    @Override // p134l.AbstractC1562a
    /* renamed from: f */
    public final CharSequence mo3361f() {
        return this.f5241h.f5253l.getSubtitle();
    }

    @Override // p134l.AbstractC1562a
    /* renamed from: g */
    public final CharSequence mo3362g() {
        return this.f5241h.f5253l.getTitle();
    }

    @Override // p134l.AbstractC1562a
    /* renamed from: h */
    public final void mo3363h() {
        if (this.f5241h.f5256o != this) {
            return;
        }
        MenuC1668m menuC1668m = this.f5238e;
        menuC1668m.m3767w();
        try {
            this.f5239f.m461F(this, menuC1668m);
        } finally {
            menuC1668m.m3766v();
        }
    }

    @Override // p134l.AbstractC1562a
    /* renamed from: i */
    public final boolean mo3364i() {
        return this.f5241h.f5253l.f3322t;
    }

    @Override // p134l.AbstractC1562a
    /* renamed from: j */
    public final void mo3365j(View view) {
        this.f5241h.f5253l.setCustomView(view);
        this.f5240g = new WeakReference(view);
    }

    @Override // p138m.InterfaceC1666k
    /* renamed from: k */
    public final void mo3337k(MenuC1668m menuC1668m) {
        if (this.f5239f == null) {
            return;
        }
        mo3363h();
        C1840k c1840k = this.f5241h.f5253l.f3307e;
        if (c1840k != null) {
            c1840k.m4099l();
        }
    }

    @Override // p134l.AbstractC1562a
    /* renamed from: l */
    public final void mo3366l(int i) {
        mo3367m(this.f5241h.f5248g.getResources().getString(i));
    }

    @Override // p134l.AbstractC1562a
    /* renamed from: m */
    public final void mo3367m(CharSequence charSequence) {
        this.f5241h.f5253l.setSubtitle(charSequence);
    }

    @Override // p134l.AbstractC1562a
    /* renamed from: n */
    public final void mo3368n(int i) {
        mo3369o(this.f5241h.f5248g.getResources().getString(i));
    }

    @Override // p134l.AbstractC1562a
    /* renamed from: o */
    public final void mo3369o(CharSequence charSequence) {
        this.f5241h.f5253l.setTitle(charSequence);
    }

    @Override // p134l.AbstractC1562a
    /* renamed from: p */
    public final void mo3370p(boolean z2) {
        this.f5539c = z2;
        this.f5241h.f5253l.setTitleOptional(z2);
    }
}
