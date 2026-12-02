package p141n;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;
import p011C2.C0121h;
import p020F.C0201d;
import p040K2.AbstractC0415l;
import p135l0.C1602b;

/* renamed from: n.x */
/* loaded from: classes.dex */
public class C1866x extends ImageView {

    /* renamed from: b */
    public final C1602b f6468b;

    /* renamed from: c */
    public final C0201d f6469c;

    /* renamed from: d */
    public boolean f6470d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1866x(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        AbstractC1797S0.m4049a(context);
        this.f6470d = false;
        AbstractC1795R0.m4043a(this, getContext());
        C1602b c1602b = new C1602b(this);
        this.f6468b = c1602b;
        c1602b.m3610k(attributeSet, i);
        C0201d c0201d = new C0201d(this);
        this.f6469c = c0201d;
        c0201d.m514e(attributeSet, i);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C1602b c1602b = this.f6468b;
        if (c1602b != null) {
            c1602b.m3600a();
        }
        C0201d c0201d = this.f6469c;
        if (c0201d != null) {
            c0201d.m511a();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C1602b c1602b = this.f6468b;
        if (c1602b != null) {
            return c1602b.m3607h();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C1602b c1602b = this.f6468b;
        if (c1602b != null) {
            return c1602b.m3608i();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        C0121h c0121h;
        C0201d c0201d = this.f6469c;
        if (c0201d == null || (c0121h = (C0121h) c0201d.f728d) == null) {
            return null;
        }
        return (ColorStateList) c0121h.f443c;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        C0121h c0121h;
        C0201d c0201d = this.f6469c;
        if (c0201d == null || (c0121h = (C0121h) c0201d.f728d) == null) {
            return null;
        }
        return (PorterDuff.Mode) c0121h.f444d;
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        return !(((ImageView) this.f6469c.f727c).getBackground() instanceof RippleDrawable) && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C1602b c1602b = this.f6468b;
        if (c1602b != null) {
            c1602b.m3612m();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        C1602b c1602b = this.f6468b;
        if (c1602b != null) {
            c1602b.m3613n(i);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        C0201d c0201d = this.f6469c;
        if (c0201d != null) {
            c0201d.m511a();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        C0201d c0201d = this.f6469c;
        if (c0201d != null && drawable != null && !this.f6470d) {
            c0201d.f726b = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        if (c0201d != null) {
            c0201d.m511a();
            if (this.f6470d) {
                return;
            }
            ImageView imageView = (ImageView) c0201d.f727c;
            if (imageView.getDrawable() != null) {
                imageView.getDrawable().setLevel(c0201d.f726b);
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i) {
        super.setImageLevel(i);
        this.f6470d = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        C0201d c0201d = this.f6469c;
        if (c0201d != null) {
            ImageView imageView = (ImageView) c0201d.f727c;
            if (i != 0) {
                Drawable m962d0 = AbstractC0415l.m962d0(imageView.getContext(), i);
                if (m962d0 != null) {
                    AbstractC1843l0.m4101a(m962d0);
                }
                imageView.setImageDrawable(m962d0);
            } else {
                imageView.setImageDrawable(null);
            }
            c0201d.m511a();
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        C0201d c0201d = this.f6469c;
        if (c0201d != null) {
            c0201d.m511a();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C1602b c1602b = this.f6468b;
        if (c1602b != null) {
            c1602b.m3618s(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C1602b c1602b = this.f6468b;
        if (c1602b != null) {
            c1602b.m3619t(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        C0201d c0201d = this.f6469c;
        if (c0201d != null) {
            if (((C0121h) c0201d.f728d) == null) {
                c0201d.f728d = new C0121h();
            }
            C0121h c0121h = (C0121h) c0201d.f728d;
            c0121h.f443c = colorStateList;
            c0121h.f442b = true;
            c0201d.m511a();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        C0201d c0201d = this.f6469c;
        if (c0201d != null) {
            if (((C0121h) c0201d.f728d) == null) {
                c0201d.f728d = new C0121h();
            }
            C0121h c0121h = (C0121h) c0201d.f728d;
            c0121h.f444d = mode;
            c0121h.f441a = true;
            c0201d.m511a();
        }
    }
}
