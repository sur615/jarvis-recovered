package p021F0;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import com.google.android.material.button.MaterialButton;
import com.jarvis.assistant.R;
import java.util.WeakHashMap;
import p028H.AbstractC0265a;
import p055P.AbstractC0521P;
import p068S0.AbstractC0726a;
import p070S2.AbstractC0730a;
import p075U0.C0753f;
import p075U0.C0754g;
import p075U0.C0757j;
import p075U0.InterfaceC0768u;

/* renamed from: F0.c */
/* loaded from: classes.dex */
public final class C0218c {

    /* renamed from: a */
    public final MaterialButton f766a;

    /* renamed from: b */
    public C0757j f767b;

    /* renamed from: c */
    public int f768c;

    /* renamed from: d */
    public int f769d;

    /* renamed from: e */
    public int f770e;

    /* renamed from: f */
    public int f771f;

    /* renamed from: g */
    public int f772g;

    /* renamed from: h */
    public int f773h;

    /* renamed from: i */
    public PorterDuff.Mode f774i;

    /* renamed from: j */
    public ColorStateList f775j;

    /* renamed from: k */
    public ColorStateList f776k;

    /* renamed from: l */
    public ColorStateList f777l;

    /* renamed from: m */
    public C0754g f778m;

    /* renamed from: q */
    public boolean f782q;

    /* renamed from: s */
    public RippleDrawable f784s;

    /* renamed from: t */
    public int f785t;

    /* renamed from: n */
    public boolean f779n = false;

    /* renamed from: o */
    public boolean f780o = false;

    /* renamed from: p */
    public boolean f781p = false;

    /* renamed from: r */
    public boolean f783r = true;

    public C0218c(MaterialButton materialButton, C0757j c0757j) {
        this.f766a = materialButton;
        this.f767b = c0757j;
    }

    /* renamed from: a */
    public final InterfaceC0768u m524a() {
        RippleDrawable rippleDrawable = this.f784s;
        if (rippleDrawable == null || rippleDrawable.getNumberOfLayers() <= 1) {
            return null;
        }
        return this.f784s.getNumberOfLayers() > 2 ? (InterfaceC0768u) this.f784s.getDrawable(2) : (InterfaceC0768u) this.f784s.getDrawable(1);
    }

    /* renamed from: b */
    public final C0754g m525b(boolean z2) {
        RippleDrawable rippleDrawable = this.f784s;
        if (rippleDrawable == null || rippleDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return (C0754g) ((LayerDrawable) ((InsetDrawable) this.f784s.getDrawable(0)).getDrawable()).getDrawable(!z2 ? 1 : 0);
    }

    /* renamed from: c */
    public final void m526c(C0757j c0757j) {
        this.f767b = c0757j;
        if (m525b(false) != null) {
            m525b(false).setShapeAppearanceModel(c0757j);
        }
        if (m525b(true) != null) {
            m525b(true).setShapeAppearanceModel(c0757j);
        }
        if (m524a() != null) {
            m524a().setShapeAppearanceModel(c0757j);
        }
    }

    /* renamed from: d */
    public final void m527d(int i, int i3) {
        WeakHashMap weakHashMap = AbstractC0521P.f1916a;
        MaterialButton materialButton = this.f766a;
        int paddingStart = materialButton.getPaddingStart();
        int paddingTop = materialButton.getPaddingTop();
        int paddingEnd = materialButton.getPaddingEnd();
        int paddingBottom = materialButton.getPaddingBottom();
        int i4 = this.f770e;
        int i5 = this.f771f;
        this.f771f = i3;
        this.f770e = i;
        if (!this.f780o) {
            m528e();
        }
        materialButton.setPaddingRelative(paddingStart, (paddingTop + i) - i4, paddingEnd, (paddingBottom + i3) - i5);
    }

    /* renamed from: e */
    public final void m528e() {
        C0754g c0754g = new C0754g(this.f767b);
        MaterialButton materialButton = this.f766a;
        c0754g.m1643i(materialButton.getContext());
        AbstractC0265a.m675h(c0754g, this.f775j);
        PorterDuff.Mode mode = this.f774i;
        if (mode != null) {
            AbstractC0265a.m676i(c0754g, mode);
        }
        float f3 = this.f773h;
        ColorStateList colorStateList = this.f776k;
        c0754g.f2480b.f2472j = f3;
        c0754g.invalidateSelf();
        C0753f c0753f = c0754g.f2480b;
        if (c0753f.f2466d != colorStateList) {
            c0753f.f2466d = colorStateList;
            c0754g.onStateChange(c0754g.getState());
        }
        C0754g c0754g2 = new C0754g(this.f767b);
        c0754g2.setTint(0);
        float f4 = this.f773h;
        int m1596x = this.f779n ? AbstractC0730a.m1596x(materialButton, R.attr.colorSurface) : 0;
        c0754g2.f2480b.f2472j = f4;
        c0754g2.invalidateSelf();
        ColorStateList valueOf = ColorStateList.valueOf(m1596x);
        C0753f c0753f2 = c0754g2.f2480b;
        if (c0753f2.f2466d != valueOf) {
            c0753f2.f2466d = valueOf;
            c0754g2.onStateChange(c0754g2.getState());
        }
        C0754g c0754g3 = new C0754g(this.f767b);
        this.f778m = c0754g3;
        AbstractC0265a.m674g(c0754g3, -1);
        RippleDrawable rippleDrawable = new RippleDrawable(AbstractC0726a.m1552a(this.f777l), new InsetDrawable((Drawable) new LayerDrawable(new Drawable[]{c0754g2, c0754g}), this.f768c, this.f770e, this.f769d, this.f771f), this.f778m);
        this.f784s = rippleDrawable;
        materialButton.setInternalBackground(rippleDrawable);
        C0754g m525b = m525b(false);
        if (m525b != null) {
            m525b.m1645k(this.f785t);
            m525b.setState(materialButton.getDrawableState());
        }
    }

    /* renamed from: f */
    public final void m529f() {
        C0754g m525b = m525b(false);
        C0754g m525b2 = m525b(true);
        if (m525b != null) {
            float f3 = this.f773h;
            ColorStateList colorStateList = this.f776k;
            m525b.f2480b.f2472j = f3;
            m525b.invalidateSelf();
            C0753f c0753f = m525b.f2480b;
            if (c0753f.f2466d != colorStateList) {
                c0753f.f2466d = colorStateList;
                m525b.onStateChange(m525b.getState());
            }
            if (m525b2 != null) {
                float f4 = this.f773h;
                int m1596x = this.f779n ? AbstractC0730a.m1596x(this.f766a, R.attr.colorSurface) : 0;
                m525b2.f2480b.f2472j = f4;
                m525b2.invalidateSelf();
                ColorStateList valueOf = ColorStateList.valueOf(m1596x);
                C0753f c0753f2 = m525b2.f2480b;
                if (c0753f2.f2466d != valueOf) {
                    c0753f2.f2466d = valueOf;
                    m525b2.onStateChange(m525b2.getState());
                }
            }
        }
    }
}
