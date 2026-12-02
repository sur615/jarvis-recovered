package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.CheckedTextView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.WeakHashMap;
import p017E0.C0184k;
import p020F.AbstractC0207j;
import p020F.AbstractC0214q;
import p028H.AbstractC0265a;
import p052O0.AbstractC0489d;
import p055P.AbstractC0521P;
import p138m.C1670o;
import p138m.InterfaceC1681z;
import p141n.AbstractC1823d1;
import p141n.C1863v0;

/* loaded from: classes.dex */
public class NavigationMenuItemView extends AbstractC0489d implements InterfaceC1681z {

    /* renamed from: H */
    public static final int[] f4267H = {R.attr.state_checked};

    /* renamed from: A */
    public final CheckedTextView f4268A;

    /* renamed from: B */
    public FrameLayout f4269B;

    /* renamed from: C */
    public C1670o f4270C;

    /* renamed from: D */
    public ColorStateList f4271D;

    /* renamed from: E */
    public boolean f4272E;

    /* renamed from: F */
    public Drawable f4273F;

    /* renamed from: G */
    public final C0184k f4274G;

    /* renamed from: w */
    public int f4275w;

    /* renamed from: x */
    public boolean f4276x;

    /* renamed from: y */
    public boolean f4277y;

    /* renamed from: z */
    public final boolean f4278z;

    public NavigationMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4278z = true;
        C0184k c0184k = new C0184k(3, this);
        this.f4274G = c0184k;
        setOrientation(0);
        LayoutInflater.from(context).inflate(com.jarvis.assistant.R.layout.design_navigation_menu_item, (ViewGroup) this, true);
        setIconSize(context.getResources().getDimensionPixelSize(com.jarvis.assistant.R.dimen.design_navigation_icon_size));
        CheckedTextView checkedTextView = (CheckedTextView) findViewById(com.jarvis.assistant.R.id.design_menu_item_text);
        this.f4268A = checkedTextView;
        checkedTextView.setDuplicateParentStateEnabled(true);
        AbstractC0521P.m1224l(checkedTextView, c0184k);
    }

    private void setActionView(View view) {
        if (view != null) {
            if (this.f4269B == null) {
                this.f4269B = (FrameLayout) ((ViewStub) findViewById(com.jarvis.assistant.R.id.design_menu_item_action_area_stub)).inflate();
            }
            if (view.getParent() != null) {
                ((ViewGroup) view.getParent()).removeView(view);
            }
            this.f4269B.removeAllViews();
            this.f4269B.addView(view);
        }
    }

    @Override // p138m.InterfaceC1681z
    /* renamed from: b */
    public final void mo2093b(C1670o c1670o) {
        StateListDrawable stateListDrawable;
        this.f4270C = c1670o;
        int i = c1670o.f6072a;
        if (i > 0) {
            setId(i);
        }
        setVisibility(c1670o.isVisible() ? 0 : 8);
        if (getBackground() == null) {
            TypedValue typedValue = new TypedValue();
            if (getContext().getTheme().resolveAttribute(com.jarvis.assistant.R.attr.colorControlHighlight, typedValue, true)) {
                stateListDrawable = new StateListDrawable();
                stateListDrawable.addState(f4267H, new ColorDrawable(typedValue.data));
                stateListDrawable.addState(ViewGroup.EMPTY_STATE_SET, new ColorDrawable(0));
            } else {
                stateListDrawable = null;
            }
            WeakHashMap weakHashMap = AbstractC0521P.f1916a;
            setBackground(stateListDrawable);
        }
        setCheckable(c1670o.isCheckable());
        setChecked(c1670o.isChecked());
        setEnabled(c1670o.isEnabled());
        setTitle(c1670o.f6076e);
        setIcon(c1670o.getIcon());
        setActionView(c1670o.getActionView());
        setContentDescription(c1670o.f6088q);
        AbstractC1823d1.m4083a(this, c1670o.f6089r);
        C1670o c1670o2 = this.f4270C;
        CharSequence charSequence = c1670o2.f6076e;
        CheckedTextView checkedTextView = this.f4268A;
        if (charSequence == null && c1670o2.getIcon() == null && this.f4270C.getActionView() != null) {
            checkedTextView.setVisibility(8);
            FrameLayout frameLayout = this.f4269B;
            if (frameLayout != null) {
                C1863v0 c1863v0 = (C1863v0) frameLayout.getLayoutParams();
                ((LinearLayout.LayoutParams) c1863v0).width = -1;
                this.f4269B.setLayoutParams(c1863v0);
                return;
            }
            return;
        }
        checkedTextView.setVisibility(0);
        FrameLayout frameLayout2 = this.f4269B;
        if (frameLayout2 != null) {
            C1863v0 c1863v02 = (C1863v0) frameLayout2.getLayoutParams();
            ((LinearLayout.LayoutParams) c1863v02).width = -2;
            this.f4269B.setLayoutParams(c1863v02);
        }
    }

    @Override // p138m.InterfaceC1681z
    public C1670o getItemData() {
        return this.f4270C;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 1);
        C1670o c1670o = this.f4270C;
        if (c1670o != null && c1670o.isCheckable() && this.f4270C.isChecked()) {
            View.mergeDrawableStates(onCreateDrawableState, f4267H);
        }
        return onCreateDrawableState;
    }

    public void setCheckable(boolean z2) {
        refreshDrawableState();
        if (this.f4277y != z2) {
            this.f4277y = z2;
            this.f4274G.mo1250h(this.f4268A, 2048);
        }
    }

    public void setChecked(boolean z2) {
        refreshDrawableState();
        CheckedTextView checkedTextView = this.f4268A;
        checkedTextView.setChecked(z2);
        checkedTextView.setTypeface(checkedTextView.getTypeface(), (z2 && this.f4278z) ? 1 : 0);
    }

    public void setHorizontalPadding(int i) {
        setPadding(i, getPaddingTop(), i, getPaddingBottom());
    }

    public void setIcon(Drawable drawable) {
        if (drawable != null) {
            if (this.f4272E) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                drawable = drawable.mutate();
                AbstractC0265a.m675h(drawable, this.f4271D);
            }
            int i = this.f4275w;
            drawable.setBounds(0, 0, i, i);
        } else if (this.f4276x) {
            if (this.f4273F == null) {
                Resources resources = getResources();
                Resources.Theme theme = getContext().getTheme();
                ThreadLocal threadLocal = AbstractC0214q.f751a;
                Drawable m517a = AbstractC0207j.m517a(resources, com.jarvis.assistant.R.drawable.navigation_empty_icon, theme);
                this.f4273F = m517a;
                if (m517a != null) {
                    int i3 = this.f4275w;
                    m517a.setBounds(0, 0, i3, i3);
                }
            }
            drawable = this.f4273F;
        }
        this.f4268A.setCompoundDrawablesRelative(drawable, null, null, null);
    }

    public void setIconPadding(int i) {
        this.f4268A.setCompoundDrawablePadding(i);
    }

    public void setIconSize(int i) {
        this.f4275w = i;
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.f4271D = colorStateList;
        this.f4272E = colorStateList != null;
        C1670o c1670o = this.f4270C;
        if (c1670o != null) {
            setIcon(c1670o.getIcon());
        }
    }

    public void setMaxLines(int i) {
        this.f4268A.setMaxLines(i);
    }

    public void setNeedsEmptyIcon(boolean z2) {
        this.f4276x = z2;
    }

    public void setTextAppearance(int i) {
        this.f4268A.setTextAppearance(i);
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.f4268A.setTextColor(colorStateList);
    }

    public void setTitle(CharSequence charSequence) {
        this.f4268A.setText(charSequence);
    }
}
