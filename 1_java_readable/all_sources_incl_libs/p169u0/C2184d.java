package p169u0;

import android.animation.AnimatorSet;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import p161s.C2012b;

/* renamed from: u0.d */
/* loaded from: classes.dex */
public final class C2184d extends Drawable.ConstantState {

    /* renamed from: a */
    public C2196p f7165a;

    /* renamed from: b */
    public AnimatorSet f7166b;

    /* renamed from: c */
    public ArrayList f7167c;

    /* renamed from: d */
    public C2012b f7168d;

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        throw new IllegalStateException("No constant state support for SDK < 24.");
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        throw new IllegalStateException("No constant state support for SDK < 24.");
    }
}
