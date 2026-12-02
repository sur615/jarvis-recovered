package p141n;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.Toolbar;

/* renamed from: n.c1 */
/* loaded from: classes.dex */
public final class C1820c1 implements InterfaceC1837i0 {

    /* renamed from: a */
    public Toolbar f6314a;

    /* renamed from: b */
    public int f6315b;

    /* renamed from: c */
    public View f6316c;

    /* renamed from: d */
    public Drawable f6317d;

    /* renamed from: e */
    public Drawable f6318e;

    /* renamed from: f */
    public Drawable f6319f;

    /* renamed from: g */
    public boolean f6320g;

    /* renamed from: h */
    public CharSequence f6321h;

    /* renamed from: i */
    public CharSequence f6322i;

    /* renamed from: j */
    public CharSequence f6323j;

    /* renamed from: k */
    public Window.Callback f6324k;

    /* renamed from: l */
    public boolean f6325l;

    /* renamed from: m */
    public C1840k f6326m;

    /* renamed from: n */
    public int f6327n;

    /* renamed from: o */
    public Drawable f6328o;

    /* renamed from: a */
    public final void m4080a(int i) {
        View view;
        int i3 = this.f6315b ^ i;
        this.f6315b = i;
        if (i3 != 0) {
            if ((i3 & 4) != 0) {
                if ((i & 4) != 0) {
                    m4081b();
                }
                int i4 = this.f6315b & 4;
                Toolbar toolbar = this.f6314a;
                if (i4 != 0) {
                    Drawable drawable = this.f6319f;
                    if (drawable == null) {
                        drawable = this.f6328o;
                    }
                    toolbar.setNavigationIcon(drawable);
                } else {
                    toolbar.setNavigationIcon((Drawable) null);
                }
            }
            if ((i3 & 3) != 0) {
                m4082c();
            }
            int i5 = i3 & 8;
            Toolbar toolbar2 = this.f6314a;
            if (i5 != 0) {
                if ((i & 8) != 0) {
                    toolbar2.setTitle(this.f6321h);
                    toolbar2.setSubtitle(this.f6322i);
                } else {
                    toolbar2.setTitle((CharSequence) null);
                    toolbar2.setSubtitle((CharSequence) null);
                }
            }
            if ((i3 & 16) == 0 || (view = this.f6316c) == null) {
                return;
            }
            if ((i & 16) != 0) {
                toolbar2.addView(view);
            } else {
                toolbar2.removeView(view);
            }
        }
    }

    /* renamed from: b */
    public final void m4081b() {
        if ((this.f6315b & 4) != 0) {
            boolean isEmpty = TextUtils.isEmpty(this.f6323j);
            Toolbar toolbar = this.f6314a;
            if (isEmpty) {
                toolbar.setNavigationContentDescription(this.f6327n);
            } else {
                toolbar.setNavigationContentDescription(this.f6323j);
            }
        }
    }

    /* renamed from: c */
    public final void m4082c() {
        Drawable drawable;
        int i = this.f6315b;
        if ((i & 2) == 0) {
            drawable = null;
        } else if ((i & 1) != 0) {
            drawable = this.f6318e;
            if (drawable == null) {
                drawable = this.f6317d;
            }
        } else {
            drawable = this.f6317d;
        }
        this.f6314a.setLogo(drawable);
    }
}
