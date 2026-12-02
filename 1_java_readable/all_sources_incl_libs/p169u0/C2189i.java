package p169u0;

import android.content.res.ColorStateList;
import android.graphics.Paint;
import p020F.C0201d;

/* renamed from: u0.i */
/* loaded from: classes.dex */
public final class C2189i extends AbstractC2192l {

    /* renamed from: d */
    public C0201d f7176d;

    /* renamed from: e */
    public float f7177e;

    /* renamed from: f */
    public C0201d f7178f;

    /* renamed from: g */
    public float f7179g;

    /* renamed from: h */
    public float f7180h;

    /* renamed from: i */
    public float f7181i;

    /* renamed from: j */
    public float f7182j;

    /* renamed from: k */
    public float f7183k;

    /* renamed from: l */
    public Paint.Cap f7184l;

    /* renamed from: m */
    public Paint.Join f7185m;

    /* renamed from: n */
    public float f7186n;

    @Override // p169u0.AbstractC2191k
    /* renamed from: a */
    public final boolean mo4571a() {
        return this.f7178f.m513d() || this.f7176d.m513d();
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    @Override // p169u0.AbstractC2191k
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean mo4572b(int[] iArr) {
        boolean z2;
        C0201d c0201d;
        C0201d c0201d2 = this.f7178f;
        boolean z3 = false;
        if (c0201d2.m513d()) {
            ColorStateList colorStateList = (ColorStateList) c0201d2.f728d;
            int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
            if (colorForState != c0201d2.f726b) {
                c0201d2.f726b = colorForState;
                z2 = true;
                c0201d = this.f7176d;
                if (c0201d.m513d()) {
                    ColorStateList colorStateList2 = (ColorStateList) c0201d.f728d;
                    int colorForState2 = colorStateList2.getColorForState(iArr, colorStateList2.getDefaultColor());
                    if (colorForState2 != c0201d.f726b) {
                        c0201d.f726b = colorForState2;
                        z3 = true;
                    }
                }
                return z2 | z3;
            }
        }
        z2 = false;
        c0201d = this.f7176d;
        if (c0201d.m513d()) {
        }
        return z2 | z3;
    }

    public float getFillAlpha() {
        return this.f7180h;
    }

    public int getFillColor() {
        return this.f7178f.f726b;
    }

    public float getStrokeAlpha() {
        return this.f7179g;
    }

    public int getStrokeColor() {
        return this.f7176d.f726b;
    }

    public float getStrokeWidth() {
        return this.f7177e;
    }

    public float getTrimPathEnd() {
        return this.f7182j;
    }

    public float getTrimPathOffset() {
        return this.f7183k;
    }

    public float getTrimPathStart() {
        return this.f7181i;
    }

    public void setFillAlpha(float f3) {
        this.f7180h = f3;
    }

    public void setFillColor(int i) {
        this.f7178f.f726b = i;
    }

    public void setStrokeAlpha(float f3) {
        this.f7179g = f3;
    }

    public void setStrokeColor(int i) {
        this.f7176d.f726b = i;
    }

    public void setStrokeWidth(float f3) {
        this.f7177e = f3;
    }

    public void setTrimPathEnd(float f3) {
        this.f7182j = f3;
    }

    public void setTrimPathOffset(float f3) {
        this.f7183k = f3;
    }

    public void setTrimPathStart(float f3) {
        this.f7181i = f3;
    }
}
