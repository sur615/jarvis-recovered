package p075U0;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import p040K2.AbstractC0407d;
import p040K2.AbstractC0415l;
import p043L1.C0431b;
import p188z0.AbstractC2397a;

/* renamed from: U0.j */
/* loaded from: classes.dex */
public final class C0757j {

    /* renamed from: a */
    public AbstractC0407d f2503a = new C0756i();

    /* renamed from: b */
    public AbstractC0407d f2504b = new C0756i();

    /* renamed from: c */
    public AbstractC0407d f2505c = new C0756i();

    /* renamed from: d */
    public AbstractC0407d f2506d = new C0756i();

    /* renamed from: e */
    public InterfaceC0750c f2507e = new C0748a(0.0f);

    /* renamed from: f */
    public InterfaceC0750c f2508f = new C0748a(0.0f);

    /* renamed from: g */
    public InterfaceC0750c f2509g = new C0748a(0.0f);

    /* renamed from: h */
    public InterfaceC0750c f2510h = new C0748a(0.0f);

    /* renamed from: i */
    public C0752e f2511i = new C0752e();

    /* renamed from: j */
    public C0752e f2512j = new C0752e();

    /* renamed from: k */
    public C0752e f2513k = new C0752e();

    /* renamed from: l */
    public C0752e f2514l = new C0752e();

    /* renamed from: a */
    public static C0431b m1652a(Context context, int i, int i3, C0748a c0748a) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i);
        if (i3 != 0) {
            contextThemeWrapper = new ContextThemeWrapper(contextThemeWrapper, i3);
        }
        TypedArray obtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(AbstractC2397a.f8095z);
        try {
            int i4 = obtainStyledAttributes.getInt(0, 0);
            int i5 = obtainStyledAttributes.getInt(3, i4);
            int i6 = obtainStyledAttributes.getInt(4, i4);
            int i7 = obtainStyledAttributes.getInt(2, i4);
            int i8 = obtainStyledAttributes.getInt(1, i4);
            InterfaceC0750c m1654c = m1654c(obtainStyledAttributes, 5, c0748a);
            InterfaceC0750c m1654c2 = m1654c(obtainStyledAttributes, 8, m1654c);
            InterfaceC0750c m1654c3 = m1654c(obtainStyledAttributes, 9, m1654c);
            InterfaceC0750c m1654c4 = m1654c(obtainStyledAttributes, 7, m1654c);
            InterfaceC0750c m1654c5 = m1654c(obtainStyledAttributes, 6, m1654c);
            C0431b c0431b = new C0431b();
            AbstractC0407d m970j = AbstractC0415l.m970j(i5);
            c0431b.f1521a = m970j;
            C0431b.m1024b(m970j);
            c0431b.f1525e = m1654c2;
            AbstractC0407d m970j2 = AbstractC0415l.m970j(i6);
            c0431b.f1522b = m970j2;
            C0431b.m1024b(m970j2);
            c0431b.f1526f = m1654c3;
            AbstractC0407d m970j3 = AbstractC0415l.m970j(i7);
            c0431b.f1523c = m970j3;
            C0431b.m1024b(m970j3);
            c0431b.f1527g = m1654c4;
            AbstractC0407d m970j4 = AbstractC0415l.m970j(i8);
            c0431b.f1524d = m970j4;
            C0431b.m1024b(m970j4);
            c0431b.f1528h = m1654c5;
            return c0431b;
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: b */
    public static C0431b m1653b(Context context, AttributeSet attributeSet, int i, int i3) {
        C0748a c0748a = new C0748a(0);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC2397a.f8088s, i, i3);
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = obtainStyledAttributes.getResourceId(1, 0);
        obtainStyledAttributes.recycle();
        return m1652a(context, resourceId, resourceId2, c0748a);
    }

    /* renamed from: c */
    public static InterfaceC0750c m1654c(TypedArray typedArray, int i, InterfaceC0750c interfaceC0750c) {
        TypedValue peekValue = typedArray.peekValue(i);
        if (peekValue == null) {
            return interfaceC0750c;
        }
        int i3 = peekValue.type;
        return i3 == 5 ? new C0748a(TypedValue.complexToDimensionPixelSize(peekValue.data, typedArray.getResources().getDisplayMetrics())) : i3 == 6 ? new C0755h(peekValue.getFraction(1.0f, 1.0f)) : interfaceC0750c;
    }

    /* renamed from: d */
    public final boolean m1655d(RectF rectF) {
        boolean z2 = this.f2514l.getClass().equals(C0752e.class) && this.f2512j.getClass().equals(C0752e.class) && this.f2511i.getClass().equals(C0752e.class) && this.f2513k.getClass().equals(C0752e.class);
        float mo1604a = this.f2507e.mo1604a(rectF);
        return z2 && ((this.f2508f.mo1604a(rectF) > mo1604a ? 1 : (this.f2508f.mo1604a(rectF) == mo1604a ? 0 : -1)) == 0 && (this.f2510h.mo1604a(rectF) > mo1604a ? 1 : (this.f2510h.mo1604a(rectF) == mo1604a ? 0 : -1)) == 0 && (this.f2509g.mo1604a(rectF) > mo1604a ? 1 : (this.f2509g.mo1604a(rectF) == mo1604a ? 0 : -1)) == 0) && ((this.f2504b instanceof C0756i) && (this.f2503a instanceof C0756i) && (this.f2505c instanceof C0756i) && (this.f2506d instanceof C0756i));
    }

    /* renamed from: e */
    public final C0431b m1656e() {
        C0431b c0431b = new C0431b();
        c0431b.f1521a = this.f2503a;
        c0431b.f1522b = this.f2504b;
        c0431b.f1523c = this.f2505c;
        c0431b.f1524d = this.f2506d;
        c0431b.f1525e = this.f2507e;
        c0431b.f1526f = this.f2508f;
        c0431b.f1527g = this.f2509g;
        c0431b.f1528h = this.f2510h;
        c0431b.f1529i = this.f2511i;
        c0431b.f1530j = this.f2512j;
        c0431b.f1531k = this.f2513k;
        c0431b.f1532l = this.f2514l;
        return c0431b;
    }
}
