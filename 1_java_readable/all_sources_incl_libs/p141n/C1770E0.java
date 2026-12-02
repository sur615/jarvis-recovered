package p141n;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import java.lang.reflect.Method;
import p040K2.AbstractC0415l;
import p077V.AbstractC0787l;
import p116g.AbstractC1399a;
import p138m.InterfaceC1653C;

/* renamed from: n.E0 */
/* loaded from: classes.dex */
public class C1770E0 implements InterfaceC1653C {

    /* renamed from: B */
    public static final Method f6180B;

    /* renamed from: C */
    public static final Method f6181C;

    /* renamed from: A */
    public final C1870z f6182A;

    /* renamed from: b */
    public final Context f6183b;

    /* renamed from: c */
    public ListAdapter f6184c;

    /* renamed from: d */
    public C1855r0 f6185d;

    /* renamed from: g */
    public int f6188g;

    /* renamed from: h */
    public int f6189h;

    /* renamed from: j */
    public boolean f6191j;

    /* renamed from: k */
    public boolean f6192k;

    /* renamed from: l */
    public boolean f6193l;

    /* renamed from: o */
    public C1764B0 f6196o;

    /* renamed from: p */
    public View f6197p;

    /* renamed from: q */
    public AdapterView.OnItemClickListener f6198q;

    /* renamed from: r */
    public AdapterView.OnItemSelectedListener f6199r;

    /* renamed from: w */
    public final Handler f6204w;

    /* renamed from: y */
    public Rect f6206y;

    /* renamed from: z */
    public boolean f6207z;

    /* renamed from: e */
    public final int f6186e = -2;

    /* renamed from: f */
    public int f6187f = -2;

    /* renamed from: i */
    public final int f6190i = 1002;

    /* renamed from: m */
    public int f6194m = 0;

    /* renamed from: n */
    public final int f6195n = Integer.MAX_VALUE;

    /* renamed from: s */
    public final RunnableC1762A0 f6200s = new RunnableC1762A0(this, 1);

    /* renamed from: t */
    public final ViewOnTouchListenerC1768D0 f6201t = new ViewOnTouchListenerC1768D0(this);

    /* renamed from: u */
    public final C1766C0 f6202u = new C1766C0(this);

    /* renamed from: v */
    public final RunnableC1762A0 f6203v = new RunnableC1762A0(this, 0);

    /* renamed from: x */
    public final Rect f6205x = new Rect();

    static {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                f6180B = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
                Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                f6181C = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
                Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
    }

    public C1770E0(Context context, AttributeSet attributeSet, int i) {
        int resourceId;
        this.f6183b = context;
        this.f6204w = new Handler(context.getMainLooper());
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC1399a.f5117o, i, 0);
        this.f6188g = obtainStyledAttributes.getDimensionPixelOffset(0, 0);
        int dimensionPixelOffset = obtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.f6189h = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f6191j = true;
        }
        obtainStyledAttributes.recycle();
        C1870z c1870z = new C1870z(context, attributeSet, i, 0);
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, AbstractC1399a.f5121s, i, 0);
        if (obtainStyledAttributes2.hasValue(2)) {
            AbstractC0787l.m1688c(c1870z, obtainStyledAttributes2.getBoolean(2, false));
        }
        c1870z.setBackgroundDrawable((!obtainStyledAttributes2.hasValue(0) || (resourceId = obtainStyledAttributes2.getResourceId(0, 0)) == 0) ? obtainStyledAttributes2.getDrawable(0) : AbstractC0415l.m962d0(context, resourceId));
        obtainStyledAttributes2.recycle();
        this.f6182A = c1870z;
        c1870z.setInputMethodMode(1);
    }

    /* renamed from: a */
    public final void m4006a(int i) {
        this.f6188g = i;
    }

    @Override // p138m.InterfaceC1653C
    /* renamed from: b */
    public final boolean mo3717b() {
        return this.f6182A.isShowing();
    }

    /* renamed from: c */
    public final int m4007c() {
        return this.f6188g;
    }

    @Override // p138m.InterfaceC1653C
    public final void dismiss() {
        C1870z c1870z = this.f6182A;
        c1870z.dismiss();
        c1870z.setContentView(null);
        this.f6185d = null;
        this.f6204w.removeCallbacks(this.f6200s);
    }

    @Override // p138m.InterfaceC1653C
    /* renamed from: e */
    public final void mo3718e() {
        int i;
        int paddingBottom;
        C1855r0 c1855r0;
        C1855r0 c1855r02 = this.f6185d;
        C1870z c1870z = this.f6182A;
        Context context = this.f6183b;
        if (c1855r02 == null) {
            C1855r0 mo4013q = mo4013q(context, !this.f6207z);
            this.f6185d = mo4013q;
            mo4013q.setAdapter(this.f6184c);
            this.f6185d.setOnItemClickListener(this.f6198q);
            this.f6185d.setFocusable(true);
            this.f6185d.setFocusableInTouchMode(true);
            this.f6185d.setOnItemSelectedListener(new C1867x0(this));
            this.f6185d.setOnScrollListener(this.f6202u);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.f6199r;
            if (onItemSelectedListener != null) {
                this.f6185d.setOnItemSelectedListener(onItemSelectedListener);
            }
            c1870z.setContentView(this.f6185d);
        }
        Drawable background = c1870z.getBackground();
        Rect rect = this.f6205x;
        if (background != null) {
            background.getPadding(rect);
            int i3 = rect.top;
            i = rect.bottom + i3;
            if (!this.f6191j) {
                this.f6189h = -i3;
            }
        } else {
            rect.setEmpty();
            i = 0;
        }
        int m4126a = AbstractC1869y0.m4126a(c1870z, this.f6197p, this.f6189h, c1870z.getInputMethodMode() == 2);
        int i4 = this.f6186e;
        if (i4 == -1) {
            paddingBottom = m4126a + i;
        } else {
            int i5 = this.f6187f;
            int m4111a = this.f6185d.m4111a(i5 != -2 ? i5 != -1 ? View.MeasureSpec.makeMeasureSpec(i5, 1073741824) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), 1073741824) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), Integer.MIN_VALUE), m4126a);
            paddingBottom = m4111a + (m4111a > 0 ? this.f6185d.getPaddingBottom() + this.f6185d.getPaddingTop() + i : 0);
        }
        boolean z2 = this.f6182A.getInputMethodMode() == 2;
        AbstractC0787l.m1689d(c1870z, this.f6190i);
        if (c1870z.isShowing()) {
            if (this.f6197p.isAttachedToWindow()) {
                int i6 = this.f6187f;
                if (i6 == -1) {
                    i6 = -1;
                } else if (i6 == -2) {
                    i6 = this.f6197p.getWidth();
                }
                if (i4 == -1) {
                    i4 = z2 ? paddingBottom : -1;
                    if (z2) {
                        c1870z.setWidth(this.f6187f == -1 ? -1 : 0);
                        c1870z.setHeight(0);
                    } else {
                        c1870z.setWidth(this.f6187f == -1 ? -1 : 0);
                        c1870z.setHeight(-1);
                    }
                } else if (i4 == -2) {
                    i4 = paddingBottom;
                }
                c1870z.setOutsideTouchable(true);
                View view = this.f6197p;
                int i7 = this.f6188g;
                int i8 = this.f6189h;
                if (i6 < 0) {
                    i6 = -1;
                }
                c1870z.update(view, i7, i8, i6, i4 < 0 ? -1 : i4);
                return;
            }
            return;
        }
        int i9 = this.f6187f;
        if (i9 == -1) {
            i9 = -1;
        } else if (i9 == -2) {
            i9 = this.f6197p.getWidth();
        }
        if (i4 == -1) {
            i4 = -1;
        } else if (i4 == -2) {
            i4 = paddingBottom;
        }
        c1870z.setWidth(i9);
        c1870z.setHeight(i4);
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = f6180B;
            if (method != null) {
                try {
                    method.invoke(c1870z, Boolean.TRUE);
                } catch (Exception unused) {
                    Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
                }
            }
        } else {
            AbstractC1871z0.m4128b(c1870z, true);
        }
        c1870z.setOutsideTouchable(true);
        c1870z.setTouchInterceptor(this.f6201t);
        if (this.f6193l) {
            AbstractC0787l.m1688c(c1870z, this.f6192k);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method2 = f6181C;
            if (method2 != null) {
                try {
                    method2.invoke(c1870z, this.f6206y);
                } catch (Exception e) {
                    Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e);
                }
            }
        } else {
            AbstractC1871z0.m4127a(c1870z, this.f6206y);
        }
        c1870z.showAsDropDown(this.f6197p, this.f6188g, this.f6189h, this.f6194m);
        this.f6185d.setSelection(-1);
        if ((!this.f6207z || this.f6185d.isInTouchMode()) && (c1855r0 = this.f6185d) != null) {
            c1855r0.setListSelectionHidden(true);
            c1855r0.requestLayout();
        }
        if (this.f6207z) {
            return;
        }
        this.f6204w.post(this.f6203v);
    }

    /* renamed from: f */
    public final int m4008f() {
        if (this.f6191j) {
            return this.f6189h;
        }
        return 0;
    }

    /* renamed from: h */
    public final Drawable m4009h() {
        return this.f6182A.getBackground();
    }

    @Override // p138m.InterfaceC1653C
    /* renamed from: j */
    public final C1855r0 mo3719j() {
        return this.f6185d;
    }

    /* renamed from: m */
    public final void m4010m(Drawable drawable) {
        this.f6182A.setBackgroundDrawable(drawable);
    }

    /* renamed from: n */
    public final void m4011n(int i) {
        this.f6189h = i;
        this.f6191j = true;
    }

    /* renamed from: o */
    public void mo4012o(ListAdapter listAdapter) {
        C1764B0 c1764b0 = this.f6196o;
        if (c1764b0 == null) {
            this.f6196o = new C1764B0(this);
        } else {
            ListAdapter listAdapter2 = this.f6184c;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(c1764b0);
            }
        }
        this.f6184c = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f6196o);
        }
        C1855r0 c1855r0 = this.f6185d;
        if (c1855r0 != null) {
            c1855r0.setAdapter(this.f6184c);
        }
    }

    /* renamed from: q */
    public C1855r0 mo4013q(Context context, boolean z2) {
        return new C1855r0(context, z2);
    }

    /* renamed from: r */
    public final void m4014r(int i) {
        Drawable background = this.f6182A.getBackground();
        if (background == null) {
            this.f6187f = i;
            return;
        }
        Rect rect = this.f6205x;
        background.getPadding(rect);
        this.f6187f = rect.left + rect.right + i;
    }
}
