package p077V;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ScrollView;
import androidx.core.widget.NestedScrollView;
import p055P.C0533b;
import p059Q.C0614d;
import p059Q.C0619i;

/* renamed from: V.h */
/* loaded from: classes.dex */
public final class C0783h extends C0533b {

    /* renamed from: d */
    public final /* synthetic */ int f2597d;

    public /* synthetic */ C0783h(int i) {
        this.f2597d = i;
    }

    @Override // p055P.C0533b
    /* renamed from: c */
    public void mo428c(View view, AccessibilityEvent accessibilityEvent) {
        switch (this.f2597d) {
            case 0:
                super.mo428c(view, accessibilityEvent);
                NestedScrollView nestedScrollView = (NestedScrollView) view;
                accessibilityEvent.setClassName(ScrollView.class.getName());
                accessibilityEvent.setScrollable(nestedScrollView.getScrollRange() > 0);
                accessibilityEvent.setScrollX(nestedScrollView.getScrollX());
                accessibilityEvent.setScrollY(nestedScrollView.getScrollY());
                accessibilityEvent.setMaxScrollX(nestedScrollView.getScrollX());
                accessibilityEvent.setMaxScrollY(nestedScrollView.getScrollRange());
                break;
            default:
                super.mo428c(view, accessibilityEvent);
                break;
        }
    }

    @Override // p055P.C0533b
    /* renamed from: d */
    public final void mo429d(View view, C0619i c0619i) {
        int scrollRange;
        switch (this.f2597d) {
            case 0:
                View.AccessibilityDelegate accessibilityDelegate = this.f1933a;
                AccessibilityNodeInfo accessibilityNodeInfo = c0619i.f2147a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                NestedScrollView nestedScrollView = (NestedScrollView) view;
                c0619i.m1432h(ScrollView.class.getName());
                if (nestedScrollView.isEnabled() && (scrollRange = nestedScrollView.getScrollRange()) > 0) {
                    accessibilityNodeInfo.setScrollable(true);
                    if (nestedScrollView.getScrollY() > 0) {
                        c0619i.m1427b(C0614d.f2137g);
                        c0619i.m1427b(C0614d.f2141k);
                    }
                    if (nestedScrollView.getScrollY() < scrollRange) {
                        c0619i.m1427b(C0614d.f2136f);
                        c0619i.m1427b(C0614d.f2142l);
                        break;
                    }
                }
                break;
            case 1:
                View.AccessibilityDelegate accessibilityDelegate2 = this.f1933a;
                AccessibilityNodeInfo accessibilityNodeInfo2 = c0619i.f2147a;
                accessibilityDelegate2.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo2);
                accessibilityNodeInfo2.setCollectionInfo(null);
                break;
            case 2:
                View.AccessibilityDelegate accessibilityDelegate3 = this.f1933a;
                AccessibilityNodeInfo accessibilityNodeInfo3 = c0619i.f2147a;
                accessibilityDelegate3.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo3);
                accessibilityNodeInfo3.setScrollable(false);
                break;
            default:
                View.AccessibilityDelegate accessibilityDelegate4 = this.f1933a;
                AccessibilityNodeInfo accessibilityNodeInfo4 = c0619i.f2147a;
                accessibilityDelegate4.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo4);
                accessibilityNodeInfo4.setCollectionInfo(null);
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x004c, code lost:
    
        if (r6 != 16908346) goto L11;
     */
    @Override // p055P.C0533b
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean mo430g(View view, int i, Bundle bundle) {
        switch (this.f2597d) {
            case 0:
                if (super.mo430g(view, i, bundle)) {
                    return true;
                }
                NestedScrollView nestedScrollView = (NestedScrollView) view;
                if (nestedScrollView.isEnabled()) {
                    int height = nestedScrollView.getHeight();
                    Rect rect = new Rect();
                    if (nestedScrollView.getMatrix().isIdentity() && nestedScrollView.getGlobalVisibleRect(rect)) {
                        height = rect.height();
                    }
                    if (i != 4096) {
                        if (i != 8192 && i != 16908344) {
                            break;
                        } else {
                            int max = Math.max(nestedScrollView.getScrollY() - ((height - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), 0);
                            if (max != nestedScrollView.getScrollY()) {
                                nestedScrollView.m2188u(0 - nestedScrollView.getScrollX(), max - nestedScrollView.getScrollY(), true);
                                return true;
                            }
                        }
                    }
                    int min = Math.min(nestedScrollView.getScrollY() + ((height - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), nestedScrollView.getScrollRange());
                    if (min != nestedScrollView.getScrollY()) {
                        nestedScrollView.m2188u(0 - nestedScrollView.getScrollX(), min - nestedScrollView.getScrollY(), true);
                        return true;
                    }
                }
                return false;
            default:
                return super.mo430g(view, i, bundle);
        }
    }
}
