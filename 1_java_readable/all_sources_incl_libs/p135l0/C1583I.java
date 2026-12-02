package p135l0;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import p089Z.AbstractC0949g;

/* renamed from: l0.I */
/* loaded from: classes.dex */
public final class C1583I extends AbstractC0949g {

    /* renamed from: f */
    public final /* synthetic */ int f5655f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1583I(AbstractC1595V abstractC1595V, int i) {
        super(abstractC1595V);
        this.f5655f = i;
    }

    @Override // p089Z.AbstractC0949g
    /* renamed from: c */
    public final int mo1947c(View view) {
        switch (this.f5655f) {
            case 0:
                C1596W c1596w = (C1596W) view.getLayoutParams();
                ((AbstractC1595V) this.f3138d).getClass();
                return view.getRight() + ((C1596W) view.getLayoutParams()).f5694b.right + ((ViewGroup.MarginLayoutParams) c1596w).rightMargin;
            default:
                C1596W c1596w2 = (C1596W) view.getLayoutParams();
                ((AbstractC1595V) this.f3138d).getClass();
                return view.getBottom() + ((C1596W) view.getLayoutParams()).f5694b.bottom + ((ViewGroup.MarginLayoutParams) c1596w2).bottomMargin;
        }
    }

    @Override // p089Z.AbstractC0949g
    /* renamed from: d */
    public final int mo1948d(View view) {
        switch (this.f5655f) {
            case 0:
                C1596W c1596w = (C1596W) view.getLayoutParams();
                ((AbstractC1595V) this.f3138d).getClass();
                return AbstractC1595V.m3567A(view) + ((ViewGroup.MarginLayoutParams) c1596w).leftMargin + ((ViewGroup.MarginLayoutParams) c1596w).rightMargin;
            default:
                C1596W c1596w2 = (C1596W) view.getLayoutParams();
                ((AbstractC1595V) this.f3138d).getClass();
                return AbstractC1595V.m3574z(view) + ((ViewGroup.MarginLayoutParams) c1596w2).topMargin + ((ViewGroup.MarginLayoutParams) c1596w2).bottomMargin;
        }
    }

    @Override // p089Z.AbstractC0949g
    /* renamed from: e */
    public final int mo1949e(View view) {
        switch (this.f5655f) {
            case 0:
                C1596W c1596w = (C1596W) view.getLayoutParams();
                ((AbstractC1595V) this.f3138d).getClass();
                return AbstractC1595V.m3574z(view) + ((ViewGroup.MarginLayoutParams) c1596w).topMargin + ((ViewGroup.MarginLayoutParams) c1596w).bottomMargin;
            default:
                C1596W c1596w2 = (C1596W) view.getLayoutParams();
                ((AbstractC1595V) this.f3138d).getClass();
                return AbstractC1595V.m3567A(view) + ((ViewGroup.MarginLayoutParams) c1596w2).leftMargin + ((ViewGroup.MarginLayoutParams) c1596w2).rightMargin;
        }
    }

    @Override // p089Z.AbstractC0949g
    /* renamed from: f */
    public final int mo1950f(View view) {
        switch (this.f5655f) {
            case 0:
                C1596W c1596w = (C1596W) view.getLayoutParams();
                ((AbstractC1595V) this.f3138d).getClass();
                return (view.getLeft() - ((C1596W) view.getLayoutParams()).f5694b.left) - ((ViewGroup.MarginLayoutParams) c1596w).leftMargin;
            default:
                C1596W c1596w2 = (C1596W) view.getLayoutParams();
                ((AbstractC1595V) this.f3138d).getClass();
                return (view.getTop() - ((C1596W) view.getLayoutParams()).f5694b.top) - ((ViewGroup.MarginLayoutParams) c1596w2).topMargin;
        }
    }

    @Override // p089Z.AbstractC0949g
    /* renamed from: g */
    public final int mo1951g() {
        switch (this.f5655f) {
            case 0:
                return ((AbstractC1595V) this.f3138d).f5691n;
            default:
                return ((AbstractC1595V) this.f3138d).f5692o;
        }
    }

    @Override // p089Z.AbstractC0949g
    /* renamed from: i */
    public final int mo1953i() {
        switch (this.f5655f) {
            case 0:
                AbstractC1595V abstractC1595V = (AbstractC1595V) this.f3138d;
                return abstractC1595V.f5691n - abstractC1595V.m3580F();
            default:
                AbstractC1595V abstractC1595V2 = (AbstractC1595V) this.f3138d;
                return abstractC1595V2.f5692o - abstractC1595V2.m3578D();
        }
    }

    @Override // p089Z.AbstractC0949g
    /* renamed from: j */
    public final int mo1954j() {
        switch (this.f5655f) {
            case 0:
                return ((AbstractC1595V) this.f3138d).m3580F();
            default:
                return ((AbstractC1595V) this.f3138d).m3578D();
        }
    }

    @Override // p089Z.AbstractC0949g
    /* renamed from: k */
    public final int mo1955k() {
        switch (this.f5655f) {
            case 0:
                return ((AbstractC1595V) this.f3138d).f5689l;
            default:
                return ((AbstractC1595V) this.f3138d).f5690m;
        }
    }

    @Override // p089Z.AbstractC0949g
    /* renamed from: l */
    public final int mo1956l() {
        switch (this.f5655f) {
            case 0:
                return ((AbstractC1595V) this.f3138d).f5690m;
            default:
                return ((AbstractC1595V) this.f3138d).f5689l;
        }
    }

    @Override // p089Z.AbstractC0949g
    /* renamed from: m */
    public final int mo1957m() {
        switch (this.f5655f) {
            case 0:
                return ((AbstractC1595V) this.f3138d).m3579E();
            default:
                return ((AbstractC1595V) this.f3138d).m3581G();
        }
    }

    @Override // p089Z.AbstractC0949g
    /* renamed from: n */
    public final int mo1958n() {
        switch (this.f5655f) {
            case 0:
                AbstractC1595V abstractC1595V = (AbstractC1595V) this.f3138d;
                return (abstractC1595V.f5691n - abstractC1595V.m3579E()) - abstractC1595V.m3580F();
            default:
                AbstractC1595V abstractC1595V2 = (AbstractC1595V) this.f3138d;
                return (abstractC1595V2.f5692o - abstractC1595V2.m3581G()) - abstractC1595V2.m3578D();
        }
    }

    @Override // p089Z.AbstractC0949g
    /* renamed from: p */
    public final int mo1960p(View view) {
        switch (this.f5655f) {
            case 0:
                AbstractC1595V abstractC1595V = (AbstractC1595V) this.f3138d;
                Rect rect = (Rect) this.f3139e;
                abstractC1595V.m3582K(view, rect);
                return rect.right;
            default:
                AbstractC1595V abstractC1595V2 = (AbstractC1595V) this.f3138d;
                Rect rect2 = (Rect) this.f3139e;
                abstractC1595V2.m3582K(view, rect2);
                return rect2.bottom;
        }
    }

    @Override // p089Z.AbstractC0949g
    /* renamed from: q */
    public final int mo1961q(View view) {
        switch (this.f5655f) {
            case 0:
                AbstractC1595V abstractC1595V = (AbstractC1595V) this.f3138d;
                Rect rect = (Rect) this.f3139e;
                abstractC1595V.m3582K(view, rect);
                return rect.left;
            default:
                AbstractC1595V abstractC1595V2 = (AbstractC1595V) this.f3138d;
                Rect rect2 = (Rect) this.f3139e;
                abstractC1595V2.m3582K(view, rect2);
                return rect2.top;
        }
    }

    @Override // p089Z.AbstractC0949g
    /* renamed from: r */
    public final void mo1962r(int i) {
        switch (this.f5655f) {
            case 0:
                ((AbstractC1595V) this.f3138d).mo2405O(i);
                break;
            default:
                ((AbstractC1595V) this.f3138d).mo2407P(i);
                break;
        }
    }
}
