package p169u0;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;

/* renamed from: u0.o */
/* loaded from: classes.dex */
public final class C2195o extends Drawable.ConstantState {

    /* renamed from: a */
    public final Drawable.ConstantState f7229a;

    public C2195o(Drawable.ConstantState constantState) {
        this.f7229a = constantState;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final boolean canApplyTheme() {
        return this.f7229a.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        return this.f7229a.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        C2196p c2196p = new C2196p();
        c2196p.f7175b = (VectorDrawable) this.f7229a.newDrawable();
        return c2196p;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        C2196p c2196p = new C2196p();
        c2196p.f7175b = (VectorDrawable) this.f7229a.newDrawable(resources);
        return c2196p;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        C2196p c2196p = new C2196p();
        c2196p.f7175b = (VectorDrawable) this.f7229a.newDrawable(resources, theme);
        return c2196p;
    }
}
