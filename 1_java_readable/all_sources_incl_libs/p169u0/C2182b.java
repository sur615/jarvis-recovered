package p169u0;

import android.content.res.ColorStateList;
import android.graphics.drawable.Animatable2;
import android.graphics.drawable.Drawable;
import p028H.AbstractC0265a;
import p033I0.C0328a;
import p033I0.C0331d;

/* renamed from: u0.b */
/* loaded from: classes.dex */
public final class C2182b extends Animatable2.AnimationCallback {

    /* renamed from: a */
    public final /* synthetic */ C0328a f7163a;

    public C2182b(C0328a c0328a) {
        this.f7163a = c0328a;
    }

    @Override // android.graphics.drawable.Animatable2.AnimationCallback
    public final void onAnimationEnd(Drawable drawable) {
        ColorStateList colorStateList = this.f7163a.f1133b.f1150p;
        if (colorStateList != null) {
            AbstractC0265a.m675h(drawable, colorStateList);
        }
    }

    @Override // android.graphics.drawable.Animatable2.AnimationCallback
    public final void onAnimationStart(Drawable drawable) {
        C0331d c0331d = this.f7163a.f1133b;
        ColorStateList colorStateList = c0331d.f1150p;
        if (colorStateList != null) {
            AbstractC0265a.m674g(drawable, colorStateList.getColorForState(c0331d.f1154t, colorStateList.getDefaultColor()));
        }
    }
}
