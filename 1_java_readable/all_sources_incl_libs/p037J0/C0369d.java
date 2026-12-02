package p037J0;

import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.android.material.chip.Chip;
import com.jarvis.assistant.R;
import com.jarvis.assistant.data.model.GeminiConstants;
import java.util.ArrayList;
import p059Q.C0614d;
import p059Q.C0619i;
import p086Y.AbstractC0916b;

/* renamed from: J0.d */
/* loaded from: classes.dex */
public final class C0369d extends AbstractC0916b {

    /* renamed from: q */
    public final /* synthetic */ Chip f1251q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0369d(Chip chip, Chip chip2) {
        super(chip2);
        this.f1251q = chip;
    }

    @Override // p086Y.AbstractC0916b
    /* renamed from: l */
    public final void mo742l(ArrayList arrayList) {
        boolean z2 = false;
        arrayList.add(0);
        Rect rect = Chip.f4156x;
        Chip chip = this.f1251q;
        if (chip.m2595c()) {
            C0371f c0371f = chip.f4159f;
            if (c0371f != null && c0371f.f1271L) {
                z2 = true;
            }
            if (!z2 || chip.f4162i == null) {
                return;
            }
            arrayList.add(1);
        }
    }

    @Override // p086Y.AbstractC0916b
    /* renamed from: o */
    public final void mo743o(int i, C0619i c0619i) {
        Rect closeIconTouchBoundsInt;
        AccessibilityNodeInfo accessibilityNodeInfo = c0619i.f2147a;
        CharSequence charSequence = GeminiConstants.RELEASE_API_KEY;
        if (i != 1) {
            accessibilityNodeInfo.setContentDescription(GeminiConstants.RELEASE_API_KEY);
            accessibilityNodeInfo.setBoundsInParent(Chip.f4156x);
            return;
        }
        Chip chip = this.f1251q;
        CharSequence closeIconContentDescription = chip.getCloseIconContentDescription();
        if (closeIconContentDescription != null) {
            accessibilityNodeInfo.setContentDescription(closeIconContentDescription);
        } else {
            CharSequence text = chip.getText();
            Context context = chip.getContext();
            if (!TextUtils.isEmpty(text)) {
                charSequence = text;
            }
            accessibilityNodeInfo.setContentDescription(context.getString(R.string.mtrl_chip_close_icon_content_description, charSequence).trim());
        }
        closeIconTouchBoundsInt = chip.getCloseIconTouchBoundsInt();
        accessibilityNodeInfo.setBoundsInParent(closeIconTouchBoundsInt);
        c0619i.m1427b(C0614d.f2135e);
        accessibilityNodeInfo.setEnabled(chip.isEnabled());
    }
}
