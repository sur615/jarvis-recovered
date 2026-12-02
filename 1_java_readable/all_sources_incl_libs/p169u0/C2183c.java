package p169u0;

import android.graphics.drawable.Drawable;

/* renamed from: u0.c */
/* loaded from: classes.dex */
public final class C2183c implements Drawable.Callback {

    /* renamed from: b */
    public final /* synthetic */ C2186f f7164b;

    public C2183c(C2186f c2186f) {
        this.f7164b = c2186f;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        this.f7164b.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        this.f7164b.scheduleSelf(runnable, j);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        this.f7164b.unscheduleSelf(runnable);
    }
}
