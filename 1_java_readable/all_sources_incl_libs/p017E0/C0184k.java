package p017E0;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.datepicker.C1202j;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.internal.NavigationMenuItemView;
import com.jarvis.assistant.R;
import p055P.C0533b;
import p059Q.C0619i;
import p081W0.AbstractC0844i;
import p081W0.C0845j;

/* renamed from: E0.k */
/* loaded from: classes.dex */
public final class C0184k extends C0533b {

    /* renamed from: d */
    public final /* synthetic */ int f669d;

    /* renamed from: e */
    public final /* synthetic */ Object f670e;

    public /* synthetic */ C0184k(int i, Object obj) {
        this.f669d = i;
        this.f670e = obj;
    }

    @Override // p055P.C0533b
    /* renamed from: c */
    public void mo428c(View view, AccessibilityEvent accessibilityEvent) {
        switch (this.f669d) {
            case 2:
                super.mo428c(view, accessibilityEvent);
                accessibilityEvent.setChecked(((CheckableImageButton) this.f670e).f4264e);
                break;
            default:
                super.mo428c(view, accessibilityEvent);
                break;
        }
    }

    @Override // p055P.C0533b
    /* renamed from: d */
    public final void mo429d(View view, C0619i c0619i) {
        int i;
        Object obj = this.f670e;
        View.AccessibilityDelegate accessibilityDelegate = this.f1933a;
        switch (this.f669d) {
            case 0:
                AccessibilityNodeInfo accessibilityNodeInfo = c0619i.f2147a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                if (((DialogC0188o) obj).f681k) {
                    c0619i.m1426a(1048576);
                    accessibilityNodeInfo.setDismissable(true);
                    break;
                } else {
                    accessibilityNodeInfo.setDismissable(false);
                    break;
                }
            case 1:
                AccessibilityNodeInfo accessibilityNodeInfo2 = c0619i.f2147a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo2);
                int i3 = MaterialButtonToggleGroup.f4135l;
                MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) obj;
                materialButtonToggleGroup.getClass();
                if (view instanceof MaterialButton) {
                    int i4 = 0;
                    for (int i5 = 0; i5 < materialButtonToggleGroup.getChildCount(); i5++) {
                        if (materialButtonToggleGroup.getChildAt(i5) == view) {
                            i = i4;
                            accessibilityNodeInfo2.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(0, 1, i, 1, false, ((MaterialButton) view).f4132p));
                            break;
                        } else {
                            if ((materialButtonToggleGroup.getChildAt(i5) instanceof MaterialButton) && materialButtonToggleGroup.m2583c(i5)) {
                                i4++;
                            }
                        }
                    }
                }
                i = -1;
                accessibilityNodeInfo2.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(0, 1, i, 1, false, ((MaterialButton) view).f4132p));
                break;
            case 2:
                AccessibilityNodeInfo accessibilityNodeInfo3 = c0619i.f2147a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo3);
                CheckableImageButton checkableImageButton = (CheckableImageButton) obj;
                accessibilityNodeInfo3.setCheckable(checkableImageButton.f4265f);
                accessibilityNodeInfo3.setChecked(checkableImageButton.f4264e);
                break;
            case 3:
                AccessibilityNodeInfo accessibilityNodeInfo4 = c0619i.f2147a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo4);
                accessibilityNodeInfo4.setCheckable(((NavigationMenuItemView) obj).f4277y);
                break;
            case 4:
                AccessibilityNodeInfo accessibilityNodeInfo5 = c0619i.f2147a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo5);
                c0619i.m1426a(1048576);
                accessibilityNodeInfo5.setDismissable(true);
                break;
            default:
                AccessibilityNodeInfo accessibilityNodeInfo6 = c0619i.f2147a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo6);
                C1202j c1202j = (C1202j) obj;
                accessibilityNodeInfo6.setHintText(c1202j.f4212g0.getVisibility() == 0 ? c1202j.m3287l().getString(R.string.mtrl_picker_toggle_to_year_selection) : c1202j.m3287l().getString(R.string.mtrl_picker_toggle_to_day_selection));
                break;
        }
    }

    @Override // p055P.C0533b
    /* renamed from: g */
    public boolean mo430g(View view, int i, Bundle bundle) {
        switch (this.f669d) {
            case 0:
                if (i == 1048576) {
                    DialogC0188o dialogC0188o = (DialogC0188o) this.f670e;
                    if (dialogC0188o.f681k) {
                        dialogC0188o.cancel();
                        break;
                    }
                }
                break;
            case 4:
                if (i != 1048576) {
                    break;
                } else {
                    ((C0845j) ((AbstractC0844i) this.f670e)).m1730a(3);
                    break;
                }
        }
        return super.mo430g(view, i, bundle);
    }
}
