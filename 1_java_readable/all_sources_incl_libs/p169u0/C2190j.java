package p169u0;

import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;
import p161s.C2012b;

/* renamed from: u0.j */
/* loaded from: classes.dex */
public final class C2190j extends AbstractC2191k {

    /* renamed from: a */
    public final Matrix f7187a;

    /* renamed from: b */
    public final ArrayList f7188b;

    /* renamed from: c */
    public float f7189c;

    /* renamed from: d */
    public float f7190d;

    /* renamed from: e */
    public float f7191e;

    /* renamed from: f */
    public float f7192f;

    /* renamed from: g */
    public float f7193g;

    /* renamed from: h */
    public float f7194h;

    /* renamed from: i */
    public float f7195i;

    /* renamed from: j */
    public final Matrix f7196j;

    /* renamed from: k */
    public String f7197k;

    public C2190j() {
        this.f7187a = new Matrix();
        this.f7188b = new ArrayList();
        this.f7189c = 0.0f;
        this.f7190d = 0.0f;
        this.f7191e = 0.0f;
        this.f7192f = 1.0f;
        this.f7193g = 1.0f;
        this.f7194h = 0.0f;
        this.f7195i = 0.0f;
        this.f7196j = new Matrix();
        this.f7197k = null;
    }

    @Override // p169u0.AbstractC2191k
    /* renamed from: a */
    public final boolean mo4571a() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f7188b;
            if (i >= arrayList.size()) {
                return false;
            }
            if (((AbstractC2191k) arrayList.get(i)).mo4571a()) {
                return true;
            }
            i++;
        }
    }

    @Override // p169u0.AbstractC2191k
    /* renamed from: b */
    public final boolean mo4572b(int[] iArr) {
        int i = 0;
        boolean z2 = false;
        while (true) {
            ArrayList arrayList = this.f7188b;
            if (i >= arrayList.size()) {
                return z2;
            }
            z2 |= ((AbstractC2191k) arrayList.get(i)).mo4572b(iArr);
            i++;
        }
    }

    /* renamed from: c */
    public final void m4573c() {
        Matrix matrix = this.f7196j;
        matrix.reset();
        matrix.postTranslate(-this.f7190d, -this.f7191e);
        matrix.postScale(this.f7192f, this.f7193g);
        matrix.postRotate(this.f7189c, 0.0f, 0.0f);
        matrix.postTranslate(this.f7194h + this.f7190d, this.f7195i + this.f7191e);
    }

    public String getGroupName() {
        return this.f7197k;
    }

    public Matrix getLocalMatrix() {
        return this.f7196j;
    }

    public float getPivotX() {
        return this.f7190d;
    }

    public float getPivotY() {
        return this.f7191e;
    }

    public float getRotation() {
        return this.f7189c;
    }

    public float getScaleX() {
        return this.f7192f;
    }

    public float getScaleY() {
        return this.f7193g;
    }

    public float getTranslateX() {
        return this.f7194h;
    }

    public float getTranslateY() {
        return this.f7195i;
    }

    public void setPivotX(float f3) {
        if (f3 != this.f7190d) {
            this.f7190d = f3;
            m4573c();
        }
    }

    public void setPivotY(float f3) {
        if (f3 != this.f7191e) {
            this.f7191e = f3;
            m4573c();
        }
    }

    public void setRotation(float f3) {
        if (f3 != this.f7189c) {
            this.f7189c = f3;
            m4573c();
        }
    }

    public void setScaleX(float f3) {
        if (f3 != this.f7192f) {
            this.f7192f = f3;
            m4573c();
        }
    }

    public void setScaleY(float f3) {
        if (f3 != this.f7193g) {
            this.f7193g = f3;
            m4573c();
        }
    }

    public void setTranslateX(float f3) {
        if (f3 != this.f7194h) {
            this.f7194h = f3;
            m4573c();
        }
    }

    public void setTranslateY(float f3) {
        if (f3 != this.f7195i) {
            this.f7195i = f3;
            m4573c();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2190j(C2190j c2190j, C2012b c2012b) {
        C2188h c2188h;
        this.f7187a = new Matrix();
        this.f7188b = new ArrayList();
        this.f7189c = 0.0f;
        this.f7190d = 0.0f;
        this.f7191e = 0.0f;
        this.f7192f = 1.0f;
        this.f7193g = 1.0f;
        this.f7194h = 0.0f;
        this.f7195i = 0.0f;
        Matrix matrix = new Matrix();
        this.f7196j = matrix;
        this.f7197k = null;
        this.f7189c = c2190j.f7189c;
        this.f7190d = c2190j.f7190d;
        this.f7191e = c2190j.f7191e;
        this.f7192f = c2190j.f7192f;
        this.f7193g = c2190j.f7193g;
        this.f7194h = c2190j.f7194h;
        this.f7195i = c2190j.f7195i;
        String str = c2190j.f7197k;
        this.f7197k = str;
        if (str != null) {
            c2012b.put(str, this);
        }
        matrix.set(c2190j.f7196j);
        ArrayList arrayList = c2190j.f7188b;
        for (int i = 0; i < arrayList.size(); i++) {
            Object obj = arrayList.get(i);
            if (obj instanceof C2190j) {
                this.f7188b.add(new C2190j((C2190j) obj, c2012b));
            } else {
                if (obj instanceof C2189i) {
                    C2189i c2189i = (C2189i) obj;
                    C2189i c2189i2 = new C2189i(c2189i);
                    c2189i2.f7177e = 0.0f;
                    c2189i2.f7179g = 1.0f;
                    c2189i2.f7180h = 1.0f;
                    c2189i2.f7181i = 0.0f;
                    c2189i2.f7182j = 1.0f;
                    c2189i2.f7183k = 0.0f;
                    c2189i2.f7184l = Paint.Cap.BUTT;
                    c2189i2.f7185m = Paint.Join.MITER;
                    c2189i2.f7186n = 4.0f;
                    c2189i2.f7176d = c2189i.f7176d;
                    c2189i2.f7177e = c2189i.f7177e;
                    c2189i2.f7179g = c2189i.f7179g;
                    c2189i2.f7178f = c2189i.f7178f;
                    c2189i2.f7200c = c2189i.f7200c;
                    c2189i2.f7180h = c2189i.f7180h;
                    c2189i2.f7181i = c2189i.f7181i;
                    c2189i2.f7182j = c2189i.f7182j;
                    c2189i2.f7183k = c2189i.f7183k;
                    c2189i2.f7184l = c2189i.f7184l;
                    c2189i2.f7185m = c2189i.f7185m;
                    c2189i2.f7186n = c2189i.f7186n;
                    c2188h = c2189i2;
                } else if (obj instanceof C2188h) {
                    c2188h = new C2188h((C2188h) obj);
                } else {
                    throw new IllegalStateException("Unknown object in the tree!");
                }
                this.f7188b.add(c2188h);
                Object obj2 = c2188h.f7199b;
                if (obj2 != null) {
                    c2012b.put(obj2, c2188h);
                }
            }
        }
    }
}
