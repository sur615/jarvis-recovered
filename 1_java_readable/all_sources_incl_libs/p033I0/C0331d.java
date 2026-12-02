package p033I0;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.AnimatedStateListDrawable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.autofill.AutofillManager;
import android.widget.CompoundButton;
import com.jarvis.assistant.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p009C0.C0079a;
import p020F.AbstractC0207j;
import p020F.AbstractC0214q;
import p026G1.C0247h;
import p028H.AbstractC0265a;
import p040K2.AbstractC0407d;
import p040K2.AbstractC0415l;
import p052O0.AbstractC0496k;
import p070S2.AbstractC0730a;
import p077V.AbstractC0777b;
import p077V.AbstractC0778c;
import p090Z0.AbstractC0969a;
import p092a.AbstractC0979a;
import p141n.C1852q;
import p169u0.C2182b;
import p169u0.C2184d;
import p169u0.C2185e;
import p169u0.C2186f;
import p188z0.AbstractC2397a;

/* renamed from: I0.d */
/* loaded from: classes.dex */
public final class C0331d extends C1852q {

    /* renamed from: f */
    public final LinkedHashSet f1140f;

    /* renamed from: g */
    public final LinkedHashSet f1141g;

    /* renamed from: h */
    public ColorStateList f1142h;

    /* renamed from: i */
    public boolean f1143i;

    /* renamed from: j */
    public boolean f1144j;

    /* renamed from: k */
    public boolean f1145k;

    /* renamed from: l */
    public CharSequence f1146l;

    /* renamed from: m */
    public Drawable f1147m;

    /* renamed from: n */
    public Drawable f1148n;

    /* renamed from: o */
    public boolean f1149o;

    /* renamed from: p */
    public ColorStateList f1150p;

    /* renamed from: q */
    public ColorStateList f1151q;

    /* renamed from: r */
    public PorterDuff.Mode f1152r;

    /* renamed from: s */
    public int f1153s;

    /* renamed from: t */
    public int[] f1154t;

    /* renamed from: u */
    public boolean f1155u;

    /* renamed from: v */
    public CharSequence f1156v;

    /* renamed from: w */
    public CompoundButton.OnCheckedChangeListener f1157w;

    /* renamed from: x */
    public final C2186f f1158x;

    /* renamed from: y */
    public final C0328a f1159y;

    /* renamed from: z */
    public static final int[] f1139z = {R.attr.state_indeterminate};

    /* renamed from: A */
    public static final int[] f1136A = {R.attr.state_error};

    /* renamed from: B */
    public static final int[][] f1137B = {new int[]{android.R.attr.state_enabled, R.attr.state_error}, new int[]{android.R.attr.state_enabled, android.R.attr.state_checked}, new int[]{android.R.attr.state_enabled, -16842912}, new int[]{-16842910, android.R.attr.state_checked}, new int[]{-16842910, -16842912}};

    /* renamed from: C */
    public static final int f1138C = Resources.getSystem().getIdentifier("btn_check_material_anim", "drawable", "android");

    public C0331d(Context context, AttributeSet attributeSet) {
        super(AbstractC0969a.m1987a(context, attributeSet, R.attr.checkboxStyle, R.style.Widget_MaterialComponents_CompoundButton_CheckBox), attributeSet, R.attr.checkboxStyle);
        this.f1140f = new LinkedHashSet();
        this.f1141g = new LinkedHashSet();
        Context context2 = getContext();
        C2186f c2186f = new C2186f(context2);
        Resources resources = context2.getResources();
        Resources.Theme theme = context2.getTheme();
        ThreadLocal threadLocal = AbstractC0214q.f751a;
        Drawable m517a = AbstractC0207j.m517a(resources, R.drawable.mtrl_checkbox_button_checked_unchecked, theme);
        c2186f.f7175b = m517a;
        m517a.setCallback(c2186f.f7174g);
        new C2185e(c2186f.f7175b.getConstantState());
        this.f1158x = c2186f;
        this.f1159y = new C0328a(this);
        Context context3 = getContext();
        this.f1147m = AbstractC0778c.m1671a(this);
        this.f1150p = getSuperButtonTintList();
        setSupportButtonTintList(null);
        int[] iArr = AbstractC2397a.f8086q;
        AbstractC0496k.m1115a(context3, attributeSet, R.attr.checkboxStyle, R.style.Widget_MaterialComponents_CompoundButton_CheckBox);
        AbstractC0496k.m1116b(context3, attributeSet, iArr, R.attr.checkboxStyle, R.style.Widget_MaterialComponents_CompoundButton_CheckBox, new int[0]);
        TypedArray obtainStyledAttributes = context3.obtainStyledAttributes(attributeSet, iArr, R.attr.checkboxStyle, R.style.Widget_MaterialComponents_CompoundButton_CheckBox);
        C0247h c0247h = new C0247h(context3, obtainStyledAttributes);
        this.f1148n = c0247h.m601l(2);
        if (this.f1147m != null && AbstractC0979a.m2026M(context3, R.attr.isMaterial3Theme, false)) {
            int resourceId = obtainStyledAttributes.getResourceId(0, 0);
            int resourceId2 = obtainStyledAttributes.getResourceId(1, 0);
            if (resourceId == f1138C && resourceId2 == 0) {
                super.setButtonDrawable((Drawable) null);
                this.f1147m = AbstractC0415l.m962d0(context3, R.drawable.mtrl_checkbox_button);
                this.f1149o = true;
                if (this.f1148n == null) {
                    this.f1148n = AbstractC0415l.m962d0(context3, R.drawable.mtrl_checkbox_button_icon);
                }
            }
        }
        this.f1151q = AbstractC0407d.m858A(context3, c0247h, 3);
        this.f1152r = AbstractC0496k.m1121g(obtainStyledAttributes.getInt(4, -1), PorterDuff.Mode.SRC_IN);
        this.f1143i = obtainStyledAttributes.getBoolean(10, false);
        this.f1144j = obtainStyledAttributes.getBoolean(6, true);
        this.f1145k = obtainStyledAttributes.getBoolean(9, false);
        this.f1146l = obtainStyledAttributes.getText(8);
        if (obtainStyledAttributes.hasValue(7)) {
            setCheckedState(obtainStyledAttributes.getInt(7, 0));
        }
        c0247h.m610w();
        m716a();
    }

    private String getButtonStateDescription() {
        int i = this.f1153s;
        return i == 1 ? getResources().getString(R.string.mtrl_checkbox_state_description_checked) : i == 0 ? getResources().getString(R.string.mtrl_checkbox_state_description_unchecked) : getResources().getString(R.string.mtrl_checkbox_state_description_indeterminate);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f1142h == null) {
            int m1596x = AbstractC0730a.m1596x(this, R.attr.colorControlActivated);
            int m1596x2 = AbstractC0730a.m1596x(this, R.attr.colorError);
            int m1596x3 = AbstractC0730a.m1596x(this, R.attr.colorSurface);
            int m1596x4 = AbstractC0730a.m1596x(this, R.attr.colorOnSurface);
            this.f1142h = new ColorStateList(f1137B, new int[]{AbstractC0730a.m1559F(m1596x3, m1596x2, 1.0f), AbstractC0730a.m1559F(m1596x3, m1596x, 1.0f), AbstractC0730a.m1559F(m1596x3, m1596x4, 0.54f), AbstractC0730a.m1559F(m1596x3, m1596x4, 0.38f), AbstractC0730a.m1559F(m1596x3, m1596x4, 0.38f)});
        }
        return this.f1142h;
    }

    private ColorStateList getSuperButtonTintList() {
        ColorStateList colorStateList = this.f1150p;
        return colorStateList != null ? colorStateList : super.getButtonTintList() != null ? super.getButtonTintList() : getSupportButtonTintList();
    }

    /* renamed from: a */
    public final void m716a() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        C0079a c0079a;
        this.f1147m = AbstractC0407d.m889s(this.f1147m, this.f1150p, AbstractC0777b.m1668b(this));
        this.f1148n = AbstractC0407d.m889s(this.f1148n, this.f1151q, this.f1152r);
        if (this.f1149o) {
            C2186f c2186f = this.f1158x;
            if (c2186f != null) {
                Drawable drawable = c2186f.f7175b;
                C0328a c0328a = this.f1159y;
                if (drawable != null) {
                    AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) drawable;
                    if (c0328a.f1132a == null) {
                        c0328a.f1132a = new C2182b(c0328a);
                    }
                    animatedVectorDrawable.unregisterAnimationCallback(c0328a.f1132a);
                }
                ArrayList arrayList = c2186f.f7173f;
                C2184d c2184d = c2186f.f7170c;
                if (arrayList != null && c0328a != null) {
                    arrayList.remove(c0328a);
                    if (c2186f.f7173f.size() == 0 && (c0079a = c2186f.f7172e) != null) {
                        c2184d.f7166b.removeListener(c0079a);
                        c2186f.f7172e = null;
                    }
                }
                Drawable drawable2 = c2186f.f7175b;
                if (drawable2 != null) {
                    AnimatedVectorDrawable animatedVectorDrawable2 = (AnimatedVectorDrawable) drawable2;
                    if (c0328a.f1132a == null) {
                        c0328a.f1132a = new C2182b(c0328a);
                    }
                    animatedVectorDrawable2.registerAnimationCallback(c0328a.f1132a);
                } else if (c0328a != null) {
                    if (c2186f.f7173f == null) {
                        c2186f.f7173f = new ArrayList();
                    }
                    if (!c2186f.f7173f.contains(c0328a)) {
                        c2186f.f7173f.add(c0328a);
                        if (c2186f.f7172e == null) {
                            c2186f.f7172e = new C0079a(8, c2186f);
                        }
                        c2184d.f7166b.addListener(c2186f.f7172e);
                    }
                }
            }
            Drawable drawable3 = this.f1147m;
            if ((drawable3 instanceof AnimatedStateListDrawable) && c2186f != null) {
                ((AnimatedStateListDrawable) drawable3).addTransition(R.id.checked, R.id.unchecked, c2186f, false);
                ((AnimatedStateListDrawable) this.f1147m).addTransition(R.id.indeterminate, R.id.unchecked, c2186f, false);
            }
        }
        Drawable drawable4 = this.f1147m;
        if (drawable4 != null && (colorStateList2 = this.f1150p) != null) {
            AbstractC0265a.m675h(drawable4, colorStateList2);
        }
        Drawable drawable5 = this.f1148n;
        if (drawable5 != null && (colorStateList = this.f1151q) != null) {
            AbstractC0265a.m675h(drawable5, colorStateList);
        }
        super.setButtonDrawable(AbstractC0407d.m879l(this.f1147m, this.f1148n, -1, -1));
        refreshDrawableState();
    }

    @Override // android.widget.CompoundButton
    public Drawable getButtonDrawable() {
        return this.f1147m;
    }

    public Drawable getButtonIconDrawable() {
        return this.f1148n;
    }

    public ColorStateList getButtonIconTintList() {
        return this.f1151q;
    }

    public PorterDuff.Mode getButtonIconTintMode() {
        return this.f1152r;
    }

    @Override // android.widget.CompoundButton
    public ColorStateList getButtonTintList() {
        return this.f1150p;
    }

    public int getCheckedState() {
        return this.f1153s;
    }

    public CharSequence getErrorAccessibilityLabel() {
        return this.f1146l;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final boolean isChecked() {
        return this.f1153s == 1;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f1143i && this.f1150p == null && this.f1151q == null) {
            setUseMaterialThemeColors(true);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 2);
        if (getCheckedState() == 2) {
            View.mergeDrawableStates(onCreateDrawableState, f1139z);
        }
        if (this.f1145k) {
            View.mergeDrawableStates(onCreateDrawableState, f1136A);
        }
        this.f1154t = AbstractC0407d.m897z(onCreateDrawableState);
        return onCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Drawable m1671a;
        if (!this.f1144j || !TextUtils.isEmpty(getText()) || (m1671a = AbstractC0778c.m1671a(this)) == null) {
            super.onDraw(canvas);
            return;
        }
        int width = ((getWidth() - m1671a.getIntrinsicWidth()) / 2) * (AbstractC0496k.m1119e(this) ? -1 : 1);
        int save = canvas.save();
        canvas.translate(width, 0.0f);
        super.onDraw(canvas);
        canvas.restoreToCount(save);
        if (getBackground() != null) {
            Rect bounds = m1671a.getBounds();
            AbstractC0265a.m673f(getBackground(), bounds.left + width, bounds.top, bounds.right + width, bounds.bottom);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo != null && this.f1145k) {
            accessibilityNodeInfo.setText(((Object) accessibilityNodeInfo.getText()) + ", " + ((Object) this.f1146l));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C0330c)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0330c c0330c = (C0330c) parcelable;
        super.onRestoreInstanceState(c0330c.getSuperState());
        setCheckedState(c0330c.f1135b);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        C0330c c0330c = new C0330c(super.onSaveInstanceState());
        c0330c.f1135b = getCheckedState();
        return c0330c;
    }

    @Override // p141n.C1852q, android.widget.CompoundButton
    public void setButtonDrawable(int i) {
        setButtonDrawable(AbstractC0415l.m962d0(getContext(), i));
    }

    public void setButtonIconDrawable(Drawable drawable) {
        this.f1148n = drawable;
        m716a();
    }

    public void setButtonIconDrawableResource(int i) {
        setButtonIconDrawable(AbstractC0415l.m962d0(getContext(), i));
    }

    public void setButtonIconTintList(ColorStateList colorStateList) {
        if (this.f1151q == colorStateList) {
            return;
        }
        this.f1151q = colorStateList;
        m716a();
    }

    public void setButtonIconTintMode(PorterDuff.Mode mode) {
        if (this.f1152r == mode) {
            return;
        }
        this.f1152r = mode;
        m716a();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintList(ColorStateList colorStateList) {
        if (this.f1150p == colorStateList) {
            return;
        }
        this.f1150p = colorStateList;
        m716a();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintMode(PorterDuff.Mode mode) {
        setSupportButtonTintMode(mode);
        m716a();
    }

    public void setCenterIfNoTextEnabled(boolean z2) {
        this.f1144j = z2;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z2) {
        setCheckedState(z2 ? 1 : 0);
    }

    public void setCheckedState(int i) {
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        if (this.f1153s != i) {
            this.f1153s = i;
            super.setChecked(i == 1);
            refreshDrawableState();
            if (Build.VERSION.SDK_INT >= 30 && this.f1156v == null) {
                super.setStateDescription(getButtonStateDescription());
            }
            if (this.f1155u) {
                return;
            }
            this.f1155u = true;
            LinkedHashSet linkedHashSet = this.f1141g;
            if (linkedHashSet != null) {
                Iterator it = linkedHashSet.iterator();
                if (it.hasNext()) {
                    it.next().getClass();
                    throw new ClassCastException();
                }
            }
            if (this.f1153s != 2 && (onCheckedChangeListener = this.f1157w) != null) {
                onCheckedChangeListener.onCheckedChanged(this, isChecked());
            }
            AutofillManager autofillManager = (AutofillManager) getContext().getSystemService(AutofillManager.class);
            if (autofillManager != null) {
                autofillManager.notifyValueChanged(this);
            }
            this.f1155u = false;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z2) {
        super.setEnabled(z2);
    }

    public void setErrorAccessibilityLabel(CharSequence charSequence) {
        this.f1146l = charSequence;
    }

    public void setErrorAccessibilityLabelResource(int i) {
        setErrorAccessibilityLabel(i != 0 ? getResources().getText(i) : null);
    }

    public void setErrorShown(boolean z2) {
        if (this.f1145k == z2) {
            return;
        }
        this.f1145k = z2;
        refreshDrawableState();
        Iterator it = this.f1140f.iterator();
        if (it.hasNext()) {
            it.next().getClass();
            throw new ClassCastException();
        }
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f1157w = onCheckedChangeListener;
    }

    @Override // android.widget.CompoundButton, android.view.View
    public void setStateDescription(CharSequence charSequence) {
        this.f1156v = charSequence;
        if (charSequence != null) {
            super.setStateDescription(charSequence);
        } else {
            if (Build.VERSION.SDK_INT < 30 || charSequence != null) {
                return;
            }
            super.setStateDescription(getButtonStateDescription());
        }
    }

    public void setUseMaterialThemeColors(boolean z2) {
        this.f1143i = z2;
        if (z2) {
            AbstractC0777b.m1669c(this, getMaterialThemeColorsTintList());
        } else {
            AbstractC0777b.m1669c(this, null);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final void toggle() {
        setChecked(!isChecked());
    }

    @Override // p141n.C1852q, android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        this.f1147m = drawable;
        this.f1149o = false;
        m716a();
    }
}
