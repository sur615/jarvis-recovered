package com.google.android.material.appbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.Menu;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import com.jarvis.assistant.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.WeakHashMap;
import p004B.C0039i;
import p028H.AbstractC0265a;
import p040K2.AbstractC0407d;
import p040K2.AbstractC0415l;
import p052O0.AbstractC0496k;
import p055P.AbstractC0510E;
import p055P.AbstractC0521P;
import p075U0.C0754g;
import p090Z0.AbstractC0969a;
import p138m.MenuC1668m;
import p188z0.AbstractC2397a;

/* loaded from: classes.dex */
public class MaterialToolbar extends Toolbar {

    /* renamed from: a0 */
    public static final ImageView.ScaleType[] f4040a0 = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};

    /* renamed from: S */
    public Integer f4041S;

    /* renamed from: T */
    public boolean f4042T;

    /* renamed from: U */
    public boolean f4043U;

    /* renamed from: V */
    public ImageView.ScaleType f4044V;

    /* renamed from: W */
    public Boolean f4045W;

    public MaterialToolbar(Context context, AttributeSet attributeSet) {
        super(AbstractC0969a.m1987a(context, attributeSet, R.attr.toolbarStyle, R.style.Widget_MaterialComponents_Toolbar), attributeSet, 0);
        Context context2 = getContext();
        TypedArray m1120f = AbstractC0496k.m1120f(context2, attributeSet, AbstractC2397a.f8092w, R.attr.toolbarStyle, R.style.Widget_MaterialComponents_Toolbar, new int[0]);
        if (m1120f.hasValue(2)) {
            setNavigationIconTint(m1120f.getColor(2, -1));
        }
        this.f4042T = m1120f.getBoolean(4, false);
        this.f4043U = m1120f.getBoolean(3, false);
        int i = m1120f.getInt(1, -1);
        if (i >= 0) {
            ImageView.ScaleType[] scaleTypeArr = f4040a0;
            if (i < scaleTypeArr.length) {
                this.f4044V = scaleTypeArr[i];
            }
        }
        if (m1120f.hasValue(0)) {
            this.f4045W = Boolean.valueOf(m1120f.getBoolean(0, false));
        }
        m1120f.recycle();
        Drawable background = getBackground();
        ColorStateList valueOf = background == null ? ColorStateList.valueOf(0) : AbstractC0407d.m860C(background);
        if (valueOf != null) {
            C0754g c0754g = new C0754g();
            c0754g.m1646l(valueOf);
            c0754g.m1643i(context2);
            WeakHashMap weakHashMap = AbstractC0521P.f1916a;
            c0754g.m1645k(AbstractC0510E.m1150i(this));
            setBackground(c0754g);
        }
    }

    public ImageView.ScaleType getLogoScaleType() {
        return this.f4044V;
    }

    public Integer getNavigationIconTint() {
        return this.f4041S;
    }

    @Override // androidx.appcompat.widget.Toolbar
    /* renamed from: m */
    public final void mo2137m(int i) {
        Menu menu = getMenu();
        boolean z2 = menu instanceof MenuC1668m;
        if (z2) {
            ((MenuC1668m) menu).m3767w();
        }
        super.mo2137m(i);
        if (z2) {
            ((MenuC1668m) menu).m3766v();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable background = getBackground();
        if (background instanceof C0754g) {
            AbstractC0415l.m935F0(this, (C0754g) background);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z2, int i, int i3, int i4, int i5) {
        ImageView imageView;
        Drawable drawable;
        super.onLayout(z2, i, i3, i4, i5);
        int i6 = 0;
        ImageView imageView2 = null;
        if (this.f4042T || this.f4043U) {
            ArrayList m1118d = AbstractC0496k.m1118d(this, getTitle());
            boolean isEmpty = m1118d.isEmpty();
            C0039i c0039i = AbstractC0496k.f1868c;
            TextView textView = isEmpty ? null : (TextView) Collections.min(m1118d, c0039i);
            ArrayList m1118d2 = AbstractC0496k.m1118d(this, getSubtitle());
            TextView textView2 = m1118d2.isEmpty() ? null : (TextView) Collections.max(m1118d2, c0039i);
            if (textView != null || textView2 != null) {
                int measuredWidth = getMeasuredWidth();
                int i7 = measuredWidth / 2;
                int paddingLeft = getPaddingLeft();
                int paddingRight = measuredWidth - getPaddingRight();
                for (int i8 = 0; i8 < getChildCount(); i8++) {
                    View childAt = getChildAt(i8);
                    if (childAt.getVisibility() != 8 && childAt != textView && childAt != textView2) {
                        if (childAt.getRight() < i7 && childAt.getRight() > paddingLeft) {
                            paddingLeft = childAt.getRight();
                        }
                        if (childAt.getLeft() > i7 && childAt.getLeft() < paddingRight) {
                            paddingRight = childAt.getLeft();
                        }
                    }
                }
                Pair pair = new Pair(Integer.valueOf(paddingLeft), Integer.valueOf(paddingRight));
                if (this.f4042T && textView != null) {
                    m2554v(textView, pair);
                }
                if (this.f4043U && textView2 != null) {
                    m2554v(textView2, pair);
                }
            }
        }
        Drawable logo = getLogo();
        if (logo != null) {
            while (true) {
                if (i6 >= getChildCount()) {
                    break;
                }
                View childAt2 = getChildAt(i6);
                if ((childAt2 instanceof ImageView) && (drawable = (imageView = (ImageView) childAt2).getDrawable()) != null && drawable.getConstantState() != null && drawable.getConstantState().equals(logo.getConstantState())) {
                    imageView2 = imageView;
                    break;
                }
                i6++;
            }
        }
        if (imageView2 != null) {
            Boolean bool = this.f4045W;
            if (bool != null) {
                imageView2.setAdjustViewBounds(bool.booleanValue());
            }
            ImageView.ScaleType scaleType = this.f4044V;
            if (scaleType != null) {
                imageView2.setScaleType(scaleType);
            }
        }
    }

    @Override // android.view.View
    public void setElevation(float f3) {
        super.setElevation(f3);
        Drawable background = getBackground();
        if (background instanceof C0754g) {
            ((C0754g) background).m1645k(f3);
        }
    }

    public void setLogoAdjustViewBounds(boolean z2) {
        Boolean bool = this.f4045W;
        if (bool == null || bool.booleanValue() != z2) {
            this.f4045W = Boolean.valueOf(z2);
            requestLayout();
        }
    }

    public void setLogoScaleType(ImageView.ScaleType scaleType) {
        if (this.f4044V != scaleType) {
            this.f4044V = scaleType;
            requestLayout();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null && this.f4041S != null) {
            drawable = drawable.mutate();
            AbstractC0265a.m674g(drawable, this.f4041S.intValue());
        }
        super.setNavigationIcon(drawable);
    }

    public void setNavigationIconTint(int i) {
        this.f4041S = Integer.valueOf(i);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }

    public void setSubtitleCentered(boolean z2) {
        if (this.f4043U != z2) {
            this.f4043U = z2;
            requestLayout();
        }
    }

    public void setTitleCentered(boolean z2) {
        if (this.f4042T != z2) {
            this.f4042T = z2;
            requestLayout();
        }
    }

    /* renamed from: v */
    public final void m2554v(TextView textView, Pair pair) {
        int measuredWidth = getMeasuredWidth();
        int measuredWidth2 = textView.getMeasuredWidth();
        int i = (measuredWidth / 2) - (measuredWidth2 / 2);
        int i3 = measuredWidth2 + i;
        int max = Math.max(Math.max(((Integer) pair.first).intValue() - i, 0), Math.max(i3 - ((Integer) pair.second).intValue(), 0));
        if (max > 0) {
            i += max;
            i3 -= max;
            textView.measure(View.MeasureSpec.makeMeasureSpec(i3 - i, 1073741824), textView.getMeasuredHeightAndState());
        }
        textView.layout(i, textView.getTop(), i3, textView.getBottom());
    }
}
