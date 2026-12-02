package com.google.android.material.timepicker;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.chip.Chip;
import com.jarvis.assistant.R;

/* loaded from: classes.dex */
class TimePickerView extends ConstraintLayout {

    /* renamed from: u */
    public static final /* synthetic */ int f4432u = 0;

    /* renamed from: t */
    public final Chip f4433t;

    public TimePickerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        ViewOnClickListenerC1223g viewOnClickListenerC1223g = new ViewOnClickListenerC1223g(this);
        LayoutInflater.from(context).inflate(R.layout.material_timepicker, this);
        MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) findViewById(R.id.material_clock_period_toggle);
        materialButtonToggleGroup.f4138d.add(new C1222f(this));
        Chip chip = (Chip) findViewById(R.id.material_minute_tv);
        Chip chip2 = (Chip) findViewById(R.id.material_hour_tv);
        this.f4433t = chip2;
        ViewOnTouchListenerC1225i viewOnTouchListenerC1225i = new ViewOnTouchListenerC1225i(new GestureDetector(getContext(), new C1224h(this)));
        chip.setOnTouchListener(viewOnTouchListenerC1225i);
        chip2.setOnTouchListener(viewOnTouchListenerC1225i);
        chip.setTag(R.id.selection_type, 12);
        chip2.setTag(R.id.selection_type, 10);
        chip.setOnClickListener(viewOnClickListenerC1223g);
        chip2.setOnClickListener(viewOnClickListenerC1223g);
        chip.setAccessibilityClassName("android.view.View");
        chip2.setAccessibilityClassName("android.view.View");
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (view == this && i == 0) {
            this.f4433t.sendAccessibilityEvent(8);
        }
    }
}
