package p169u0;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;

/* renamed from: u0.e */
/* loaded from: classes.dex */
public final class C2185e extends Drawable.ConstantState {

    /* renamed from: a */
    public final Drawable.ConstantState f7169a;

    public C2185e(Drawable.ConstantState constantState) {
        this.f7169a = constantState;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final boolean canApplyTheme() {
        return this.f7169a.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return this.f7169a.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        C2186f c2186f = new C2186f(null);
        Drawable newDrawable = this.f7169a.newDrawable();
        c2186f.f7175b = newDrawable;
        newDrawable.setCallback(c2186f.f7174g);
        return c2186f;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        C2186f c2186f = new C2186f(null);
        Drawable newDrawable = this.f7169a.newDrawable(resources);
        c2186f.f7175b = newDrawable;
        newDrawable.setCallback(c2186f.f7174g);
        return c2186f;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        C2186f c2186f = new C2186f(null);
        Drawable newDrawable = this.f7169a.newDrawable(resources, theme);
        c2186f.f7175b = newDrawable;
        newDrawable.setCallback(c2186f.f7174g);
        return c2186f;
    }
}
