package com.google.android.material.datepicker;

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.GridView;
import android.widget.ListAdapter;
import p055P.AbstractC0521P;
import p077V.C0783h;

/* loaded from: classes.dex */
final class MaterialCalendarGridView extends GridView {

    /* renamed from: b */
    public final boolean f4177b;

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        AbstractC1213u.m2625c(null);
        if (C1203k.m2610V(getContext(), R.attr.windowFullscreen)) {
            setNextFocusLeftId(com.jarvis.assistant.R.id.cancel_button);
            setNextFocusRightId(com.jarvis.assistant.R.id.confirm_button);
        }
        this.f4177b = C1203k.m2610V(getContext(), com.jarvis.assistant.R.attr.nestedScrollable);
        AbstractC0521P.m1224l(this, new C0783h(3));
    }

    /* renamed from: a */
    public final C1206n m2601a() {
        return (C1206n) super.getAdapter();
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public final ListAdapter getAdapter() {
        return (C1206n) super.getAdapter();
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ((C1206n) super.getAdapter()).notifyDataSetChanged();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        C1206n c1206n = (C1206n) super.getAdapter();
        c1206n.getClass();
        int max = Math.max(c1206n.m2618a(), getFirstVisiblePosition());
        int min = Math.min(c1206n.m2620c(), getLastVisiblePosition());
        c1206n.getItem(max);
        c1206n.getItem(min);
        throw null;
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public final void onFocusChanged(boolean z2, int i, Rect rect) {
        if (!z2) {
            super.onFocusChanged(false, i, rect);
            return;
        }
        if (i == 33) {
            setSelection(((C1206n) super.getAdapter()).m2620c());
        } else if (i == 130) {
            setSelection(((C1206n) super.getAdapter()).m2618a());
        } else {
            super.onFocusChanged(true, i, rect);
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (!super.onKeyDown(i, keyEvent)) {
            return false;
        }
        if (getSelectedItemPosition() == -1 || getSelectedItemPosition() >= ((C1206n) super.getAdapter()).m2618a()) {
            return true;
        }
        if (19 != i) {
            return false;
        }
        setSelection(((C1206n) super.getAdapter()).m2618a());
        return true;
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public final void onMeasure(int i, int i3) {
        if (!this.f4177b) {
            super.onMeasure(i, i3);
            return;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(16777215, Integer.MIN_VALUE));
        getLayoutParams().height = getMeasuredHeight();
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public final void setSelection(int i) {
        if (i < ((C1206n) super.getAdapter()).m2618a()) {
            super.setSelection(((C1206n) super.getAdapter()).m2618a());
        } else {
            super.setSelection(i);
        }
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    /* renamed from: getAdapter, reason: avoid collision after fix types in other method */
    public final ListAdapter getAdapter2() {
        return (C1206n) super.getAdapter();
    }

    @Override // android.widget.AdapterView
    public final void setAdapter(ListAdapter listAdapter) {
        if (!(listAdapter instanceof C1206n)) {
            throw new IllegalArgumentException(String.format("%1$s must have its Adapter set to a %2$s", MaterialCalendarGridView.class.getCanonicalName(), C1206n.class.getCanonicalName()));
        }
        super.setAdapter(listAdapter);
    }
}
