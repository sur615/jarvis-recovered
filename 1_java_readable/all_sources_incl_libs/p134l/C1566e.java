package p134l;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import p138m.MenuC1652B;

/* renamed from: l.e */
/* loaded from: classes.dex */
public final class C1566e extends ActionMode {

    /* renamed from: a */
    public final Context f5552a;

    /* renamed from: b */
    public final AbstractC1562a f5553b;

    public C1566e(Context context, AbstractC1562a abstractC1562a) {
        this.f5552a = context;
        this.f5553b = abstractC1562a;
    }

    @Override // android.view.ActionMode
    public final void finish() {
        this.f5553b.mo3357a();
    }

    @Override // android.view.ActionMode
    public final View getCustomView() {
        return this.f5553b.mo3358b();
    }

    @Override // android.view.ActionMode
    public final Menu getMenu() {
        return new MenuC1652B(this.f5552a, this.f5553b.mo3359d());
    }

    @Override // android.view.ActionMode
    public final MenuInflater getMenuInflater() {
        return this.f5553b.mo3360e();
    }

    @Override // android.view.ActionMode
    public final CharSequence getSubtitle() {
        return this.f5553b.mo3361f();
    }

    @Override // android.view.ActionMode
    public final Object getTag() {
        return this.f5553b.f5538b;
    }

    @Override // android.view.ActionMode
    public final CharSequence getTitle() {
        return this.f5553b.mo3362g();
    }

    @Override // android.view.ActionMode
    public final boolean getTitleOptionalHint() {
        return this.f5553b.f5539c;
    }

    @Override // android.view.ActionMode
    public final void invalidate() {
        this.f5553b.mo3363h();
    }

    @Override // android.view.ActionMode
    public final boolean isTitleOptional() {
        return this.f5553b.mo3364i();
    }

    @Override // android.view.ActionMode
    public final void setCustomView(View view) {
        this.f5553b.mo3365j(view);
    }

    @Override // android.view.ActionMode
    public final void setSubtitle(CharSequence charSequence) {
        this.f5553b.mo3367m(charSequence);
    }

    @Override // android.view.ActionMode
    public final void setTag(Object obj) {
        this.f5553b.f5538b = obj;
    }

    @Override // android.view.ActionMode
    public final void setTitle(CharSequence charSequence) {
        this.f5553b.mo3369o(charSequence);
    }

    @Override // android.view.ActionMode
    public final void setTitleOptionalHint(boolean z2) {
        this.f5553b.mo3370p(z2);
    }

    @Override // android.view.ActionMode
    public final void setSubtitle(int i) {
        this.f5553b.mo3366l(i);
    }

    @Override // android.view.ActionMode
    public final void setTitle(int i) {
        this.f5553b.mo3368n(i);
    }
}
