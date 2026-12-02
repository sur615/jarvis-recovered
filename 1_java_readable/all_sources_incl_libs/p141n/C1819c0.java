package p141n;

import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.widget.TextView;

/* renamed from: n.c0 */
/* loaded from: classes.dex */
public final class C1819c0 extends C1816b0 {
    @Override // p141n.C1816b0, p141n.AbstractC1822d0
    /* renamed from: a */
    public void mo4078a(StaticLayout.Builder builder, TextView textView) {
        TextDirectionHeuristic textDirectionHeuristic;
        textDirectionHeuristic = textView.getTextDirectionHeuristic();
        builder.setTextDirection(textDirectionHeuristic);
    }

    @Override // p141n.AbstractC1822d0
    /* renamed from: b */
    public boolean mo4079b(TextView textView) {
        boolean isHorizontallyScrollable;
        isHorizontallyScrollable = textView.isHorizontallyScrollable();
        return isHorizontallyScrollable;
    }
}
