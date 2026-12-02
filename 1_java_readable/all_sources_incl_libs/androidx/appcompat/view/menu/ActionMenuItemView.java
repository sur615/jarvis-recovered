package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import p116g.AbstractC1399a;
import p138m.AbstractC1658c;
import p138m.C1657b;
import p138m.C1670o;
import p138m.InterfaceC1667l;
import p138m.InterfaceC1681z;
import p138m.MenuC1668m;
import p141n.AbstractC1823d1;
import p141n.C1810Z;
import p141n.InterfaceC1842l;

/* loaded from: classes.dex */
public class ActionMenuItemView extends C1810Z implements InterfaceC1681z, View.OnClickListener, InterfaceC1842l {

    /* renamed from: i */
    public C1670o f3265i;

    /* renamed from: j */
    public CharSequence f3266j;

    /* renamed from: k */
    public Drawable f3267k;

    /* renamed from: l */
    public InterfaceC1667l f3268l;

    /* renamed from: m */
    public C1657b f3269m;

    /* renamed from: n */
    public AbstractC1658c f3270n;

    /* renamed from: o */
    public boolean f3271o;

    /* renamed from: p */
    public boolean f3272p;

    /* renamed from: q */
    public final int f3273q;

    /* renamed from: r */
    public int f3274r;

    /* renamed from: s */
    public final int f3275s;

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Resources resources = context.getResources();
        this.f3271o = m2095h();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC1399a.f5105c, 0, 0);
        this.f3273q = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        obtainStyledAttributes.recycle();
        this.f3275s = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.f3274r = -1;
        setSaveEnabled(false);
    }

    @Override // p141n.InterfaceC1842l
    /* renamed from: a */
    public final boolean mo2092a() {
        return !TextUtils.isEmpty(getText());
    }

    @Override // p138m.InterfaceC1681z
    /* renamed from: b */
    public final void mo2093b(C1670o c1670o) {
        this.f3265i = c1670o;
        setIcon(c1670o.getIcon());
        setTitle(c1670o.getTitleCondensed());
        setId(c1670o.f6072a);
        setVisibility(c1670o.isVisible() ? 0 : 8);
        setEnabled(c1670o.isEnabled());
        if (c1670o.hasSubMenu() && this.f3269m == null) {
            this.f3269m = new C1657b(this);
        }
    }

    @Override // p141n.InterfaceC1842l
    /* renamed from: c */
    public final boolean mo2094c() {
        return !TextUtils.isEmpty(getText()) && this.f3265i.getIcon() == null;
    }

    @Override // android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return Button.class.getName();
    }

    @Override // p138m.InterfaceC1681z
    public C1670o getItemData() {
        return this.f3265i;
    }

    /* renamed from: h */
    public final boolean m2095h() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i = configuration.screenWidthDp;
        return i >= 480 || (i >= 640 && configuration.screenHeightDp >= 480) || configuration.orientation == 2;
    }

    /* renamed from: i */
    public final void m2096i() {
        boolean z2 = true;
        boolean z3 = !TextUtils.isEmpty(this.f3266j);
        if (this.f3267k != null && ((this.f3265i.f6096y & 4) != 4 || (!this.f3271o && !this.f3272p))) {
            z2 = false;
        }
        boolean z4 = z3 & z2;
        setText(z4 ? this.f3266j : null);
        CharSequence charSequence = this.f3265i.f6088q;
        if (TextUtils.isEmpty(charSequence)) {
            setContentDescription(z4 ? null : this.f3265i.f6076e);
        } else {
            setContentDescription(charSequence);
        }
        CharSequence charSequence2 = this.f3265i.f6089r;
        if (TextUtils.isEmpty(charSequence2)) {
            AbstractC1823d1.m4083a(this, z4 ? null : this.f3265i.f6076e);
        } else {
            AbstractC1823d1.m4083a(this, charSequence2);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        InterfaceC1667l interfaceC1667l = this.f3268l;
        if (interfaceC1667l != null) {
            interfaceC1667l.mo2098c(this.f3265i);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f3271o = m2095h();
        m2096i();
    }

    @Override // p141n.C1810Z, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i3) {
        int i4;
        boolean isEmpty = TextUtils.isEmpty(getText());
        if (!isEmpty && (i4 = this.f3274r) >= 0) {
            super.setPadding(i4, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i, i3);
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int measuredWidth = getMeasuredWidth();
        int i5 = this.f3273q;
        int min = mode == Integer.MIN_VALUE ? Math.min(size, i5) : i5;
        if (mode != 1073741824 && i5 > 0 && measuredWidth < min) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, 1073741824), i3);
        }
        if (!isEmpty || this.f3267k == null) {
            return;
        }
        super.setPadding((getMeasuredWidth() - this.f3267k.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        C1657b c1657b;
        if (this.f3265i.hasSubMenu() && (c1657b = this.f3269m) != null && c1657b.onTouch(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setCheckable(boolean z2) {
    }

    public void setChecked(boolean z2) {
    }

    public void setExpandedFormat(boolean z2) {
        if (this.f3272p != z2) {
            this.f3272p = z2;
            C1670o c1670o = this.f3265i;
            if (c1670o != null) {
                MenuC1668m menuC1668m = c1670o.f6085n;
                menuC1668m.f6052k = true;
                menuC1668m.m3760p(true);
            }
        }
    }

    public void setIcon(Drawable drawable) {
        this.f3267k = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i = this.f3275s;
            if (intrinsicWidth > i) {
                intrinsicHeight = (int) (intrinsicHeight * (i / intrinsicWidth));
                intrinsicWidth = i;
            }
            if (intrinsicHeight > i) {
                intrinsicWidth = (int) (intrinsicWidth * (i / intrinsicHeight));
            } else {
                i = intrinsicHeight;
            }
            drawable.setBounds(0, 0, intrinsicWidth, i);
        }
        setCompoundDrawables(drawable, null, null, null);
        m2096i();
    }

    public void setItemInvoker(InterfaceC1667l interfaceC1667l) {
        this.f3268l = interfaceC1667l;
    }

    @Override // android.widget.TextView, android.view.View
    public final void setPadding(int i, int i3, int i4, int i5) {
        this.f3274r = i;
        super.setPadding(i, i3, i4, i5);
    }

    public void setPopupCallback(AbstractC1658c abstractC1658c) {
        this.f3270n = abstractC1658c;
    }

    public void setTitle(CharSequence charSequence) {
        this.f3266j = charSequence;
        m2096i();
    }
}
