package p075U0;

import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import p050N0.C0480a;

/* renamed from: U0.f */
/* loaded from: classes.dex */
public class C0753f extends Drawable.ConstantState {

    /* renamed from: a */
    public C0757j f2463a;

    /* renamed from: b */
    public C0480a f2464b;

    /* renamed from: c */
    public ColorStateList f2465c;

    /* renamed from: d */
    public ColorStateList f2466d;

    /* renamed from: e */
    public ColorStateList f2467e;

    /* renamed from: f */
    public PorterDuff.Mode f2468f;

    /* renamed from: g */
    public Rect f2469g;

    /* renamed from: h */
    public final float f2470h;

    /* renamed from: i */
    public float f2471i;

    /* renamed from: j */
    public float f2472j;

    /* renamed from: k */
    public int f2473k;

    /* renamed from: l */
    public float f2474l;

    /* renamed from: m */
    public float f2475m;

    /* renamed from: n */
    public int f2476n;

    /* renamed from: o */
    public int f2477o;

    /* renamed from: p */
    public final Paint.Style f2478p;

    public C0753f(C0757j c0757j) {
        this.f2465c = null;
        this.f2466d = null;
        this.f2467e = null;
        this.f2468f = PorterDuff.Mode.SRC_IN;
        this.f2469g = null;
        this.f2470h = 1.0f;
        this.f2471i = 1.0f;
        this.f2473k = 255;
        this.f2474l = 0.0f;
        this.f2475m = 0.0f;
        this.f2476n = 0;
        this.f2477o = 0;
        this.f2478p = Paint.Style.FILL_AND_STROKE;
        this.f2463a = c0757j;
        this.f2464b = null;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable() {
        C0754g c0754g = new C0754g(this);
        c0754g.f2484f = true;
        return c0754g;
    }

    public C0753f(C0753f c0753f) {
        this.f2465c = null;
        this.f2466d = null;
        this.f2467e = null;
        this.f2468f = PorterDuff.Mode.SRC_IN;
        this.f2469g = null;
        this.f2470h = 1.0f;
        this.f2471i = 1.0f;
        this.f2473k = 255;
        this.f2474l = 0.0f;
        this.f2475m = 0.0f;
        this.f2476n = 0;
        this.f2477o = 0;
        this.f2478p = Paint.Style.FILL_AND_STROKE;
        this.f2463a = c0753f.f2463a;
        this.f2464b = c0753f.f2464b;
        this.f2472j = c0753f.f2472j;
        this.f2465c = c0753f.f2465c;
        this.f2466d = c0753f.f2466d;
        this.f2468f = c0753f.f2468f;
        this.f2467e = c0753f.f2467e;
        this.f2473k = c0753f.f2473k;
        this.f2470h = c0753f.f2470h;
        this.f2477o = c0753f.f2477o;
        this.f2471i = c0753f.f2471i;
        this.f2474l = c0753f.f2474l;
        this.f2475m = c0753f.f2475m;
        this.f2476n = c0753f.f2476n;
        this.f2478p = c0753f.f2478p;
        if (c0753f.f2469g != null) {
            this.f2469g = new Rect(c0753f.f2469g);
        }
    }
}
