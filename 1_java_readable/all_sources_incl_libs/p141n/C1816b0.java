package p141n;

import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.widget.TextView;

/* renamed from: n.b0 */
/* loaded from: classes.dex */
public class C1816b0 extends AbstractC1822d0 {
    @Override // p141n.AbstractC1822d0
    /* renamed from: a */
    public void mo4078a(StaticLayout.Builder builder, TextView textView) {
        builder.setTextDirection((TextDirectionHeuristic) C1825e0.m4086e(textView, "getTextDirectionHeuristic", TextDirectionHeuristics.FIRSTSTRONG_LTR));
    }
}
