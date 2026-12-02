package p141n;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.ThemedSpinnerAdapter;
import p026G1.C0247h;
import p040K2.AbstractC0415l;
import p116g.AbstractC1399a;
import p134l.C1564c;
import p135l0.C1602b;
import p138m.ViewTreeObserverOnGlobalLayoutListenerC1659d;

/* renamed from: n.O */
/* loaded from: classes.dex */
public final class C1789O extends Spinner {

    /* renamed from: j */
    public static final int[] f6252j = {R.attr.spinnerMode};

    /* renamed from: b */
    public final C1602b f6253b;

    /* renamed from: c */
    public final Context f6254c;

    /* renamed from: d */
    public final C1773G f6255d;

    /* renamed from: e */
    public SpinnerAdapter f6256e;

    /* renamed from: f */
    public final boolean f6257f;

    /* renamed from: g */
    public final InterfaceC1787N f6258g;

    /* renamed from: h */
    public int f6259h;

    /* renamed from: i */
    public final Rect f6260i;

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0060, code lost:
    
        if (r7 == null) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1789O(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.jarvis.assistant.R.attr.spinnerStyle);
        TypedArray typedArray;
        this.f6260i = new Rect();
        AbstractC1795R0.m4043a(this, getContext());
        int[] iArr = AbstractC1399a.f5123u;
        C0247h m589t = C0247h.m589t(context, attributeSet, iArr, com.jarvis.assistant.R.attr.spinnerStyle);
        this.f6253b = new C1602b(this);
        TypedArray typedArray2 = (TypedArray) m589t.f886c;
        int resourceId = typedArray2.getResourceId(4, 0);
        if (resourceId != 0) {
            this.f6254c = new C1564c(context, resourceId);
        } else {
            this.f6254c = context;
        }
        int i = -1;
        TypedArray typedArray3 = null;
        try {
            typedArray = context.obtainStyledAttributes(attributeSet, f6252j, com.jarvis.assistant.R.attr.spinnerStyle, 0);
            try {
                try {
                    if (typedArray.hasValue(0)) {
                        i = typedArray.getInt(0, 0);
                    }
                } catch (Exception e) {
                    e = e;
                    Log.i("AppCompatSpinner", "Could not read android:spinnerMode", e);
                }
            } catch (Throwable th) {
                th = th;
                typedArray3 = typedArray;
                if (typedArray3 != null) {
                    typedArray3.recycle();
                }
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
            typedArray = null;
        } catch (Throwable th2) {
            th = th2;
            if (typedArray3 != null) {
            }
            throw th;
        }
        typedArray.recycle();
        if (i == 0) {
            DialogInterfaceOnClickListenerC1777I dialogInterfaceOnClickListenerC1777I = new DialogInterfaceOnClickListenerC1777I(this);
            this.f6258g = dialogInterfaceOnClickListenerC1777I;
            dialogInterfaceOnClickListenerC1777I.f6218d = typedArray2.getString(2);
        } else if (i == 1) {
            C1783L c1783l = new C1783L(this, this.f6254c, attributeSet);
            C0247h m589t2 = C0247h.m589t(this.f6254c, attributeSet, iArr, com.jarvis.assistant.R.attr.spinnerStyle);
            this.f6259h = ((TypedArray) m589t2.f886c).getLayoutDimension(3, -2);
            c1783l.m4010m(m589t2.m601l(1));
            c1783l.f6230D = typedArray2.getString(2);
            m589t2.m610w();
            this.f6258g = c1783l;
            this.f6255d = new C1773G(this, this, c1783l);
        }
        CharSequence[] textArray = typedArray2.getTextArray(0);
        if (textArray != null) {
            ArrayAdapter arrayAdapter = new ArrayAdapter(context, R.layout.simple_spinner_item, textArray);
            arrayAdapter.setDropDownViewResource(com.jarvis.assistant.R.layout.support_simple_spinner_dropdown_item);
            setAdapter((SpinnerAdapter) arrayAdapter);
        }
        m589t.m610w();
        this.f6257f = true;
        SpinnerAdapter spinnerAdapter = this.f6256e;
        if (spinnerAdapter != null) {
            setAdapter(spinnerAdapter);
            this.f6256e = null;
        }
        this.f6253b.m3610k(attributeSet, com.jarvis.assistant.R.attr.spinnerStyle);
    }

    /* renamed from: a */
    public final int m4041a(SpinnerAdapter spinnerAdapter, Drawable drawable) {
        int i = 0;
        if (spinnerAdapter == null) {
            return 0;
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int max = Math.max(0, getSelectedItemPosition());
        int min = Math.min(spinnerAdapter.getCount(), max + 15);
        View view = null;
        int i3 = 0;
        for (int max2 = Math.max(0, max - (15 - (min - max))); max2 < min; max2++) {
            int itemViewType = spinnerAdapter.getItemViewType(max2);
            if (itemViewType != i) {
                view = null;
                i = itemViewType;
            }
            view = spinnerAdapter.getView(max2, view, this);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(makeMeasureSpec, makeMeasureSpec2);
            i3 = Math.max(i3, view.getMeasuredWidth());
        }
        if (drawable == null) {
            return i3;
        }
        Rect rect = this.f6260i;
        drawable.getPadding(rect);
        return i3 + rect.left + rect.right;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C1602b c1602b = this.f6253b;
        if (c1602b != null) {
            c1602b.m3600a();
        }
    }

    @Override // android.widget.Spinner
    public int getDropDownHorizontalOffset() {
        InterfaceC1787N interfaceC1787N = this.f6258g;
        return interfaceC1787N != null ? interfaceC1787N.mo4023c() : super.getDropDownHorizontalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownVerticalOffset() {
        InterfaceC1787N interfaceC1787N = this.f6258g;
        return interfaceC1787N != null ? interfaceC1787N.mo4025f() : super.getDropDownVerticalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownWidth() {
        return this.f6258g != null ? this.f6259h : super.getDropDownWidth();
    }

    public final InterfaceC1787N getInternalPopup() {
        return this.f6258g;
    }

    @Override // android.widget.Spinner
    public Drawable getPopupBackground() {
        InterfaceC1787N interfaceC1787N = this.f6258g;
        return interfaceC1787N != null ? interfaceC1787N.mo4026h() : super.getPopupBackground();
    }

    @Override // android.widget.Spinner
    public Context getPopupContext() {
        return this.f6254c;
    }

    @Override // android.widget.Spinner
    public CharSequence getPrompt() {
        InterfaceC1787N interfaceC1787N = this.f6258g;
        return interfaceC1787N != null ? interfaceC1787N.mo4027i() : super.getPrompt();
    }

    public ColorStateList getSupportBackgroundTintList() {
        C1602b c1602b = this.f6253b;
        if (c1602b != null) {
            return c1602b.m3607h();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C1602b c1602b = this.f6253b;
        if (c1602b != null) {
            return c1602b.m3608i();
        }
        return null;
    }

    @Override // android.widget.Spinner, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        InterfaceC1787N interfaceC1787N = this.f6258g;
        if (interfaceC1787N == null || !interfaceC1787N.mo4022b()) {
            return;
        }
        interfaceC1787N.dismiss();
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final void onMeasure(int i, int i3) {
        super.onMeasure(i, i3);
        if (this.f6258g == null || View.MeasureSpec.getMode(i) != Integer.MIN_VALUE) {
            return;
        }
        setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), m4041a(getAdapter(), getBackground())), View.MeasureSpec.getSize(i)), getMeasuredHeight());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        ViewTreeObserver viewTreeObserver;
        C1785M c1785m = (C1785M) parcelable;
        super.onRestoreInstanceState(c1785m.getSuperState());
        if (!c1785m.f6243b || (viewTreeObserver = getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC1659d(2, this));
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final Parcelable onSaveInstanceState() {
        C1785M c1785m = new C1785M(super.onSaveInstanceState());
        InterfaceC1787N interfaceC1787N = this.f6258g;
        c1785m.f6243b = interfaceC1787N != null && interfaceC1787N.mo4022b();
        return c1785m;
    }

    @Override // android.widget.Spinner, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        C1773G c1773g = this.f6255d;
        if (c1773g == null || !c1773g.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.widget.Spinner, android.view.View
    public final boolean performClick() {
        InterfaceC1787N interfaceC1787N = this.f6258g;
        if (interfaceC1787N == null) {
            return super.performClick();
        }
        if (interfaceC1787N.mo4022b()) {
            return true;
        }
        this.f6258g.mo4024d(getTextDirection(), getTextAlignment());
        return true;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C1602b c1602b = this.f6253b;
        if (c1602b != null) {
            c1602b.m3612m();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        C1602b c1602b = this.f6253b;
        if (c1602b != null) {
            c1602b.m3613n(i);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownHorizontalOffset(int i) {
        InterfaceC1787N interfaceC1787N = this.f6258g;
        if (interfaceC1787N == null) {
            super.setDropDownHorizontalOffset(i);
        } else {
            interfaceC1787N.mo4031p(i);
            interfaceC1787N.mo4021a(i);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownVerticalOffset(int i) {
        InterfaceC1787N interfaceC1787N = this.f6258g;
        if (interfaceC1787N != null) {
            interfaceC1787N.mo4030n(i);
        } else {
            super.setDropDownVerticalOffset(i);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownWidth(int i) {
        if (this.f6258g != null) {
            this.f6259h = i;
        } else {
            super.setDropDownWidth(i);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundDrawable(Drawable drawable) {
        InterfaceC1787N interfaceC1787N = this.f6258g;
        if (interfaceC1787N != null) {
            interfaceC1787N.mo4029m(drawable);
        } else {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundResource(int i) {
        setPopupBackgroundDrawable(AbstractC0415l.m962d0(getPopupContext(), i));
    }

    @Override // android.widget.Spinner
    public void setPrompt(CharSequence charSequence) {
        InterfaceC1787N interfaceC1787N = this.f6258g;
        if (interfaceC1787N != null) {
            interfaceC1787N.mo4028k(charSequence);
        } else {
            super.setPrompt(charSequence);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C1602b c1602b = this.f6253b;
        if (c1602b != null) {
            c1602b.m3618s(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C1602b c1602b = this.f6253b;
        if (c1602b != null) {
            c1602b.m3619t(mode);
        }
    }

    @Override // android.widget.AdapterView
    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (!this.f6257f) {
            this.f6256e = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        InterfaceC1787N interfaceC1787N = this.f6258g;
        if (interfaceC1787N != null) {
            Context context = this.f6254c;
            if (context == null) {
                context = getContext();
            }
            Resources.Theme theme = context.getTheme();
            C1779J c1779j = new C1779J();
            c1779j.f6224a = spinnerAdapter;
            if (spinnerAdapter instanceof ListAdapter) {
                c1779j.f6225b = (ListAdapter) spinnerAdapter;
            }
            if (theme != null && (spinnerAdapter instanceof ThemedSpinnerAdapter)) {
                AbstractC1775H.m4019a((ThemedSpinnerAdapter) spinnerAdapter, theme);
            }
            interfaceC1787N.mo4012o(c1779j);
        }
    }
}
