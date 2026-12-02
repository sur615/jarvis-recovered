package com.google.android.material.datepicker;

import android.R;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.Scroller;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import java.util.ArrayList;
import p004B.C0031a;
import p017E0.C0184k;
import p017E0.ViewOnClickListenerC0183j;
import p045M.RunnableC0455a;
import p055P.AbstractC0521P;
import p077V.C0783h;
import p135l0.C1584J;
import p135l0.C1629o0;

/* renamed from: com.google.android.material.datepicker.j */
/* loaded from: classes.dex */
public final class C1202j<S> extends AbstractC1210r {

    /* renamed from: W */
    public int f4202W;

    /* renamed from: X */
    public C1194b f4203X;

    /* renamed from: Y */
    public C1205m f4204Y;

    /* renamed from: Z */
    public int f4205Z;

    /* renamed from: a0 */
    public C1195c f4206a0;

    /* renamed from: b0 */
    public RecyclerView f4207b0;

    /* renamed from: c0 */
    public RecyclerView f4208c0;

    /* renamed from: d0 */
    public View f4209d0;

    /* renamed from: e0 */
    public View f4210e0;

    /* renamed from: f0 */
    public View f4211f0;

    /* renamed from: g0 */
    public View f4212g0;

    @Override // p106d0.AbstractComponentCallbacksC1369t
    /* renamed from: D */
    public final void mo2605D(Bundle bundle) {
        bundle.putInt("THEME_RES_ID_KEY", this.f4202W);
        bundle.putParcelable("GRID_SELECTOR_KEY", null);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f4203X);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", null);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.f4204Y);
    }

    /* renamed from: Q */
    public final void m2606Q(C1205m c1205m) {
        C1209q c1209q = (C1209q) this.f4208c0.getAdapter();
        int m2617d = c1209q.f4255d.f4180b.m2617d(c1205m);
        int m2617d2 = m2617d - c1209q.f4255d.f4180b.m2617d(this.f4204Y);
        boolean z2 = Math.abs(m2617d2) > 3;
        boolean z3 = m2617d2 > 0;
        this.f4204Y = c1205m;
        if (z2 && z3) {
            this.f4208c0.m2369e0(m2617d - 3);
            this.f4208c0.post(new RunnableC0455a(m2617d, 2, this));
        } else if (!z2) {
            this.f4208c0.post(new RunnableC0455a(m2617d, 2, this));
        } else {
            this.f4208c0.m2369e0(m2617d + 3);
            this.f4208c0.post(new RunnableC0455a(m2617d, 2, this));
        }
    }

    /* renamed from: R */
    public final void m2607R(int i) {
        this.f4205Z = i;
        if (i == 2) {
            this.f4207b0.getLayoutManager().mo2327p0(this.f4204Y.f4241d - ((C1215w) this.f4207b0.getAdapter()).f4261d.f4203X.f4180b.f4241d);
            this.f4211f0.setVisibility(0);
            this.f4212g0.setVisibility(8);
            this.f4209d0.setVisibility(8);
            this.f4210e0.setVisibility(8);
            return;
        }
        if (i == 1) {
            this.f4211f0.setVisibility(8);
            this.f4212g0.setVisibility(0);
            this.f4209d0.setVisibility(0);
            this.f4210e0.setVisibility(0);
            m2606Q(this.f4204Y);
        }
    }

    @Override // p106d0.AbstractComponentCallbacksC1369t
    /* renamed from: v */
    public final void mo2608v(Bundle bundle) {
        super.mo2608v(bundle);
        if (bundle == null) {
            bundle = this.f5038g;
        }
        this.f4202W = bundle.getInt("THEME_RES_ID_KEY");
        if (bundle.getParcelable("GRID_SELECTOR_KEY") != null) {
            throw new ClassCastException();
        }
        this.f4203X = (C1194b) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        if (bundle.getParcelable("DAY_VIEW_DECORATOR_KEY") != null) {
            throw new ClassCastException();
        }
        this.f4204Y = (C1205m) bundle.getParcelable("CURRENT_MONTH_KEY");
    }

    @Override // p106d0.AbstractComponentCallbacksC1369t
    /* renamed from: w */
    public final View mo1378w(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i;
        int i3;
        C1584J c1584j;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(m3284i(), this.f4202W);
        this.f4206a0 = new C1195c(contextThemeWrapper);
        LayoutInflater cloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        C1205m c1205m = this.f4203X.f4180b;
        if (C1203k.m2610V(contextThemeWrapper, R.attr.windowFullscreen)) {
            i = com.jarvis.assistant.R.layout.mtrl_calendar_vertical;
            i3 = 1;
        } else {
            i = com.jarvis.assistant.R.layout.mtrl_calendar_horizontal;
            i3 = 0;
        }
        View inflate = cloneInContext.inflate(i, viewGroup, false);
        Resources resources = m3275K().getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(com.jarvis.assistant.R.dimen.mtrl_calendar_navigation_bottom_padding) + resources.getDimensionPixelOffset(com.jarvis.assistant.R.dimen.mtrl_calendar_navigation_top_padding) + resources.getDimensionPixelSize(com.jarvis.assistant.R.dimen.mtrl_calendar_navigation_height);
        int dimensionPixelSize = resources.getDimensionPixelSize(com.jarvis.assistant.R.dimen.mtrl_calendar_days_of_week_height);
        int i4 = C1206n.f4246d;
        inflate.setMinimumHeight(dimensionPixelOffset + dimensionPixelSize + (resources.getDimensionPixelOffset(com.jarvis.assistant.R.dimen.mtrl_calendar_month_vertical_padding) * (i4 - 1)) + (resources.getDimensionPixelSize(com.jarvis.assistant.R.dimen.mtrl_calendar_day_height) * i4) + resources.getDimensionPixelOffset(com.jarvis.assistant.R.dimen.mtrl_calendar_bottom_padding));
        GridView gridView = (GridView) inflate.findViewById(com.jarvis.assistant.R.id.mtrl_calendar_days_of_week);
        AbstractC0521P.m1224l(gridView, new C0783h(1));
        int i5 = this.f4203X.f4184f;
        gridView.setAdapter((ListAdapter) (i5 > 0 ? new C1197e(i5) : new C1197e()));
        gridView.setNumColumns(c1205m.f4242e);
        gridView.setEnabled(false);
        this.f4208c0 = (RecyclerView) inflate.findViewById(com.jarvis.assistant.R.id.mtrl_calendar_months);
        this.f4208c0.setLayoutManager(new C1199g(this, i3, i3));
        this.f4208c0.setTag("MONTHS_VIEW_GROUP_TAG");
        C1209q c1209q = new C1209q(contextThemeWrapper, this.f4203X, new C0031a(22, this));
        this.f4208c0.setAdapter(c1209q);
        int integer = contextThemeWrapper.getResources().getInteger(com.jarvis.assistant.R.integer.mtrl_calendar_year_selector_span);
        RecyclerView recyclerView3 = (RecyclerView) inflate.findViewById(com.jarvis.assistant.R.id.mtrl_calendar_year_selector_frame);
        this.f4207b0 = recyclerView3;
        if (recyclerView3 != null) {
            recyclerView3.setHasFixedSize(true);
            this.f4207b0.setLayoutManager(new GridLayoutManager(integer));
            this.f4207b0.setAdapter(new C1215w(this));
            this.f4207b0.m2374i(new C1200h(this));
        }
        if (inflate.findViewById(com.jarvis.assistant.R.id.month_navigation_fragment_toggle) != null) {
            MaterialButton materialButton = (MaterialButton) inflate.findViewById(com.jarvis.assistant.R.id.month_navigation_fragment_toggle);
            materialButton.setTag("SELECTOR_TOGGLE_TAG");
            AbstractC0521P.m1224l(materialButton, new C0184k(5, this));
            View findViewById = inflate.findViewById(com.jarvis.assistant.R.id.month_navigation_previous);
            this.f4209d0 = findViewById;
            findViewById.setTag("NAVIGATION_PREV_TAG");
            View findViewById2 = inflate.findViewById(com.jarvis.assistant.R.id.month_navigation_next);
            this.f4210e0 = findViewById2;
            findViewById2.setTag("NAVIGATION_NEXT_TAG");
            this.f4211f0 = inflate.findViewById(com.jarvis.assistant.R.id.mtrl_calendar_year_selector_frame);
            this.f4212g0 = inflate.findViewById(com.jarvis.assistant.R.id.mtrl_calendar_day_selector_frame);
            m2607R(1);
            materialButton.setText(this.f4204Y.m2616c());
            this.f4208c0.m2376j(new C1201i(this, c1209q, materialButton));
            int i6 = 1;
            materialButton.setOnClickListener(new ViewOnClickListenerC0183j(i6, this));
            this.f4210e0.setOnClickListener(new ViewOnClickListenerC1198f(this, c1209q, i6));
            this.f4209d0.setOnClickListener(new ViewOnClickListenerC1198f(this, c1209q, 0));
        }
        if (!C1203k.m2610V(contextThemeWrapper, R.attr.windowFullscreen) && (recyclerView2 = (c1584j = new C1584J()).f5656a) != (recyclerView = this.f4208c0)) {
            C1629o0 c1629o0 = c1584j.f5657b;
            if (recyclerView2 != null) {
                ArrayList arrayList = recyclerView2.f3758j0;
                if (arrayList != null) {
                    arrayList.remove(c1629o0);
                }
                c1584j.f5656a.setOnFlingListener(null);
            }
            c1584j.f5656a = recyclerView;
            if (recyclerView != null) {
                if (recyclerView.getOnFlingListener() != null) {
                    throw new IllegalStateException("An instance of OnFlingListener already set.");
                }
                c1584j.f5656a.m2376j(c1629o0);
                c1584j.f5656a.setOnFlingListener(c1584j);
                new Scroller(c1584j.f5656a.getContext(), new DecelerateInterpolator());
                c1584j.m3543f();
            }
        }
        this.f4208c0.m2369e0(c1209q.f4255d.f4180b.m2617d(this.f4204Y));
        AbstractC0521P.m1224l(this.f4208c0, new C0783h(2));
        return inflate;
    }
}
