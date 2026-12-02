package p004B;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.Map;
import p000A.AbstractC0000a;
import p164t.AbstractC2059a;

/* renamed from: B.e */
/* loaded from: classes.dex */
public final class C0035e extends ViewGroup.MarginLayoutParams {

    /* renamed from: a */
    public AbstractC0032b f97a;

    /* renamed from: b */
    public boolean f98b;

    /* renamed from: c */
    public final int f99c;

    /* renamed from: d */
    public final int f100d;

    /* renamed from: e */
    public final int f101e;

    /* renamed from: f */
    public final int f102f;

    /* renamed from: g */
    public int f103g;

    /* renamed from: h */
    public int f104h;

    /* renamed from: i */
    public int f105i;

    /* renamed from: j */
    public int f106j;

    /* renamed from: k */
    public View f107k;

    /* renamed from: l */
    public View f108l;

    /* renamed from: m */
    public boolean f109m;

    /* renamed from: n */
    public boolean f110n;

    /* renamed from: o */
    public final Rect f111o;

    public C0035e() {
        super(-2, -2);
        this.f98b = false;
        this.f99c = 0;
        this.f100d = 0;
        this.f101e = -1;
        this.f102f = -1;
        this.f103g = 0;
        this.f104h = 0;
        this.f111o = new Rect();
    }

    /* renamed from: a */
    public final boolean m125a(int i) {
        if (i == 0) {
            return this.f109m;
        }
        if (i != 1) {
            return false;
        }
        return this.f110n;
    }

    public C0035e(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        AbstractC0032b abstractC0032b;
        this.f98b = false;
        this.f99c = 0;
        this.f100d = 0;
        this.f101e = -1;
        this.f102f = -1;
        this.f103g = 0;
        this.f104h = 0;
        this.f111o = new Rect();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC0000a.f1b);
        this.f99c = obtainStyledAttributes.getInteger(0, 0);
        this.f102f = obtainStyledAttributes.getResourceId(1, -1);
        this.f100d = obtainStyledAttributes.getInteger(2, 0);
        this.f101e = obtainStyledAttributes.getInteger(6, -1);
        this.f103g = obtainStyledAttributes.getInt(5, 0);
        this.f104h = obtainStyledAttributes.getInt(4, 0);
        boolean hasValue = obtainStyledAttributes.hasValue(3);
        this.f98b = hasValue;
        if (hasValue) {
            String string = obtainStyledAttributes.getString(3);
            String str = CoordinatorLayout.f3492u;
            if (TextUtils.isEmpty(string)) {
                abstractC0032b = null;
            } else {
                if (string.startsWith(".")) {
                    string = context.getPackageName() + string;
                } else if (string.indexOf(46) < 0) {
                    String str2 = CoordinatorLayout.f3492u;
                    if (!TextUtils.isEmpty(str2)) {
                        string = str2 + '.' + string;
                    }
                }
                try {
                    ThreadLocal threadLocal = CoordinatorLayout.f3494w;
                    Map map = (Map) threadLocal.get();
                    if (map == null) {
                        map = new HashMap();
                        threadLocal.set(map);
                    }
                    Constructor<?> constructor = (Constructor) map.get(string);
                    if (constructor == null) {
                        constructor = Class.forName(string, false, context.getClassLoader()).getConstructor(CoordinatorLayout.f3493v);
                        constructor.setAccessible(true);
                        map.put(string, constructor);
                    }
                    abstractC0032b = (AbstractC0032b) constructor.newInstance(context, attributeSet);
                } catch (Exception e) {
                    throw new RuntimeException(AbstractC2059a.m4321e("Could not inflate Behavior subclass ", string), e);
                }
            }
            this.f97a = abstractC0032b;
        }
        obtainStyledAttributes.recycle();
        AbstractC0032b abstractC0032b2 = this.f97a;
        if (abstractC0032b2 != null) {
            abstractC0032b2.mo110g(this);
        }
    }

    public C0035e(C0035e c0035e) {
        super((ViewGroup.MarginLayoutParams) c0035e);
        this.f98b = false;
        this.f99c = 0;
        this.f100d = 0;
        this.f101e = -1;
        this.f102f = -1;
        this.f103g = 0;
        this.f104h = 0;
        this.f111o = new Rect();
    }

    public C0035e(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.f98b = false;
        this.f99c = 0;
        this.f100d = 0;
        this.f101e = -1;
        this.f102f = -1;
        this.f103g = 0;
        this.f104h = 0;
        this.f111o = new Rect();
    }

    public C0035e(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.f98b = false;
        this.f99c = 0;
        this.f100d = 0;
        this.f101e = -1;
        this.f102f = -1;
        this.f103g = 0;
        this.f104h = 0;
        this.f111o = new Rect();
    }
}
