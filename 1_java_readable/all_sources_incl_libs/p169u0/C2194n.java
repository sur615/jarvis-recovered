package p169u0;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;

/* renamed from: u0.n */
/* loaded from: classes.dex */
public final class C2194n extends Drawable.ConstantState {

    /* renamed from: a */
    public int f7217a;

    /* renamed from: b */
    public C2193m f7218b;

    /* renamed from: c */
    public ColorStateList f7219c;

    /* renamed from: d */
    public PorterDuff.Mode f7220d;

    /* renamed from: e */
    public boolean f7221e;

    /* renamed from: f */
    public Bitmap f7222f;

    /* renamed from: g */
    public ColorStateList f7223g;

    /* renamed from: h */
    public PorterDuff.Mode f7224h;

    /* renamed from: i */
    public int f7225i;

    /* renamed from: j */
    public boolean f7226j;

    /* renamed from: k */
    public boolean f7227k;

    /* renamed from: l */
    public Paint f7228l;

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        return this.f7217a;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        return new C2196p(this);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        return new C2196p(this);
    }
}
