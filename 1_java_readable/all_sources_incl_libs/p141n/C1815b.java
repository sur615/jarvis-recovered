package p141n;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.drawable.Drawable;
import androidx.appcompat.widget.ActionBarContainer;

/* renamed from: n.b */
/* loaded from: classes.dex */
public final class C1815b extends Drawable {

    /* renamed from: a */
    public final ActionBarContainer f6309a;

    public C1815b(ActionBarContainer actionBarContainer) {
        this.f6309a = actionBarContainer;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        ActionBarContainer actionBarContainer = this.f6309a;
        if (actionBarContainer.f3301h) {
            Drawable drawable = actionBarContainer.f3300g;
            if (drawable != null) {
                drawable.draw(canvas);
                return;
            }
            return;
        }
        Drawable drawable2 = actionBarContainer.f3298e;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        Drawable drawable3 = actionBarContainer.f3299f;
        if (drawable3 == null || !actionBarContainer.f3302i) {
            return;
        }
        drawable3.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        ActionBarContainer actionBarContainer = this.f6309a;
        if (actionBarContainer.f3301h) {
            if (actionBarContainer.f3300g != null) {
                actionBarContainer.f3298e.getOutline(outline);
            }
        } else {
            Drawable drawable = actionBarContainer.f3298e;
            if (drawable != null) {
                drawable.getOutline(outline);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
