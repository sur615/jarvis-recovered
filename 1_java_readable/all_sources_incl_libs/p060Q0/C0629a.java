package p060Q0;

import android.R;
import android.content.res.ColorStateList;
import p070S2.AbstractC0730a;
import p077V.AbstractC0777b;
import p141n.C1763B;

/* renamed from: Q0.a */
/* loaded from: classes.dex */
public final class C0629a extends C1763B {

    /* renamed from: h */
    public static final int[][] f2150h = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};

    /* renamed from: f */
    public ColorStateList f2151f;

    /* renamed from: g */
    public boolean f2152g;

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f2151f == null) {
            int m1596x = AbstractC0730a.m1596x(this, com.jarvis.assistant.R.attr.colorControlActivated);
            int m1596x2 = AbstractC0730a.m1596x(this, com.jarvis.assistant.R.attr.colorOnSurface);
            int m1596x3 = AbstractC0730a.m1596x(this, com.jarvis.assistant.R.attr.colorSurface);
            this.f2151f = new ColorStateList(f2150h, new int[]{AbstractC0730a.m1559F(m1596x3, m1596x, 1.0f), AbstractC0730a.m1559F(m1596x3, m1596x2, 0.54f), AbstractC0730a.m1559F(m1596x3, m1596x2, 0.38f), AbstractC0730a.m1559F(m1596x3, m1596x2, 0.38f)});
        }
        return this.f2151f;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f2152g && AbstractC0777b.m1667a(this) == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z2) {
        this.f2152g = z2;
        if (z2) {
            AbstractC0777b.m1669c(this, getMaterialThemeColorsTintList());
        } else {
            AbstractC0777b.m1669c(this, null);
        }
    }
}
