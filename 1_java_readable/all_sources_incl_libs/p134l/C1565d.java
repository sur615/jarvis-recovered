package p134l;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;
import p004B.C0040j;
import p019E2.C0197c;
import p138m.InterfaceC1666k;
import p138m.MenuC1668m;
import p141n.C1840k;

/* renamed from: l.d */
/* loaded from: classes.dex */
public final class C1565d extends AbstractC1562a implements InterfaceC1666k {

    /* renamed from: d */
    public Context f5546d;

    /* renamed from: e */
    public ActionBarContextView f5547e;

    /* renamed from: f */
    public C0197c f5548f;

    /* renamed from: g */
    public WeakReference f5549g;

    /* renamed from: h */
    public boolean f5550h;

    /* renamed from: i */
    public MenuC1668m f5551i;

    @Override // p134l.AbstractC1562a
    /* renamed from: a */
    public final void mo3357a() {
        if (this.f5550h) {
            return;
        }
        this.f5550h = true;
        this.f5548f.m460E(this);
    }

    @Override // p134l.AbstractC1562a
    /* renamed from: b */
    public final View mo3358b() {
        WeakReference weakReference = this.f5549g;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // p138m.InterfaceC1666k
    /* renamed from: c */
    public final boolean mo3330c(MenuC1668m menuC1668m, MenuItem menuItem) {
        return ((C0040j) this.f5548f.f709c).m159y(this, menuItem);
    }

    @Override // p134l.AbstractC1562a
    /* renamed from: d */
    public final MenuC1668m mo3359d() {
        return this.f5551i;
    }

    @Override // p134l.AbstractC1562a
    /* renamed from: e */
    public final MenuInflater mo3360e() {
        return new C1569h(this.f5547e.getContext());
    }

    @Override // p134l.AbstractC1562a
    /* renamed from: f */
    public final CharSequence mo3361f() {
        return this.f5547e.getSubtitle();
    }

    @Override // p134l.AbstractC1562a
    /* renamed from: g */
    public final CharSequence mo3362g() {
        return this.f5547e.getTitle();
    }

    @Override // p134l.AbstractC1562a
    /* renamed from: h */
    public final void mo3363h() {
        this.f5548f.m461F(this, this.f5551i);
    }

    @Override // p134l.AbstractC1562a
    /* renamed from: i */
    public final boolean mo3364i() {
        return this.f5547e.f3322t;
    }

    @Override // p134l.AbstractC1562a
    /* renamed from: j */
    public final void mo3365j(View view) {
        this.f5547e.setCustomView(view);
        this.f5549g = view != null ? new WeakReference(view) : null;
    }

    @Override // p138m.InterfaceC1666k
    /* renamed from: k */
    public final void mo3337k(MenuC1668m menuC1668m) {
        mo3363h();
        C1840k c1840k = this.f5547e.f3307e;
        if (c1840k != null) {
            c1840k.m4099l();
        }
    }

    @Override // p134l.AbstractC1562a
    /* renamed from: l */
    public final void mo3366l(int i) {
        mo3367m(this.f5546d.getString(i));
    }

    @Override // p134l.AbstractC1562a
    /* renamed from: m */
    public final void mo3367m(CharSequence charSequence) {
        this.f5547e.setSubtitle(charSequence);
    }

    @Override // p134l.AbstractC1562a
    /* renamed from: n */
    public final void mo3368n(int i) {
        mo3369o(this.f5546d.getString(i));
    }

    @Override // p134l.AbstractC1562a
    /* renamed from: o */
    public final void mo3369o(CharSequence charSequence) {
        this.f5547e.setTitle(charSequence);
    }

    @Override // p134l.AbstractC1562a
    /* renamed from: p */
    public final void mo3370p(boolean z2) {
        this.f5539c = z2;
        this.f5547e.setTitleOptional(z2);
    }
}
