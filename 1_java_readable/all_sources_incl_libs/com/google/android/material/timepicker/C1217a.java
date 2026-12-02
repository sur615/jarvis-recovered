package com.google.android.material.timepicker;

import android.text.Editable;
import android.text.TextUtils;
import com.google.android.material.chip.Chip;
import p052O0.AbstractC0495j;

/* renamed from: com.google.android.material.timepicker.a */
/* loaded from: classes.dex */
public final class C1217a extends AbstractC0495j {

    /* renamed from: b */
    public final /* synthetic */ ChipTextInputComboView f4434b;

    public C1217a(ChipTextInputComboView chipTextInputComboView) {
        this.f4434b = chipTextInputComboView;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        boolean isEmpty = TextUtils.isEmpty(editable);
        ChipTextInputComboView chipTextInputComboView = this.f4434b;
        if (isEmpty) {
            chipTextInputComboView.f4402b.setText(ChipTextInputComboView.m2665a(chipTextInputComboView, "00"));
            return;
        }
        String m2665a = ChipTextInputComboView.m2665a(chipTextInputComboView, editable);
        Chip chip = chipTextInputComboView.f4402b;
        if (TextUtils.isEmpty(m2665a)) {
            m2665a = ChipTextInputComboView.m2665a(chipTextInputComboView, "00");
        }
        chip.setText(m2665a);
    }
}
