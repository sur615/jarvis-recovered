package p072T0;

import android.graphics.Paint;
import android.graphics.Path;
import p024G.AbstractC0226a;

/* renamed from: T0.a */
/* loaded from: classes.dex */
public final class C0732a {

    /* renamed from: i */
    public static final int[] f2417i = new int[3];

    /* renamed from: j */
    public static final float[] f2418j = {0.0f, 0.5f, 1.0f};

    /* renamed from: k */
    public static final int[] f2419k = new int[4];

    /* renamed from: l */
    public static final float[] f2420l = {0.0f, 0.0f, 0.5f, 1.0f};

    /* renamed from: a */
    public final Paint f2421a;

    /* renamed from: b */
    public final Paint f2422b;

    /* renamed from: c */
    public final Paint f2423c;

    /* renamed from: d */
    public int f2424d;

    /* renamed from: e */
    public int f2425e;

    /* renamed from: f */
    public int f2426f;

    /* renamed from: g */
    public final Path f2427g = new Path();

    /* renamed from: h */
    public final Paint f2428h;

    public C0732a() {
        Paint paint = new Paint();
        this.f2428h = paint;
        this.f2421a = new Paint();
        m1599a(-16777216);
        paint.setColor(0);
        Paint paint2 = new Paint(4);
        this.f2422b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        this.f2423c = new Paint(paint2);
    }

    /* renamed from: a */
    public final void m1599a(int i) {
        this.f2424d = AbstractC0226a.m545e(i, 68);
        this.f2425e = AbstractC0226a.m545e(i, 20);
        this.f2426f = AbstractC0226a.m545e(i, 0);
        this.f2421a.setColor(this.f2424d);
    }
}
