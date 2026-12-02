package androidx.room;

import androidx.room.AmbiguousColumnResolver;
import java.util.List;
import kotlin.jvm.internal.AbstractC1547i;
import kotlin.jvm.internal.AbstractC1548j;
import kotlin.jvm.internal.C1558t;
import p085X1.C0914j;
import p133k2.InterfaceC1528l;

/* loaded from: classes.dex */
public final class AmbiguousColumnResolver$resolve$4 extends AbstractC1548j implements InterfaceC1528l {
    final /* synthetic */ C1558t $bestSolution;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AmbiguousColumnResolver$resolve$4(C1558t c1558t) {
        super(1);
        this.$bestSolution = c1558t;
    }

    @Override // p133k2.InterfaceC1528l
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((List<AmbiguousColumnResolver.Match>) obj);
        return C0914j.f3069a;
    }

    public final void invoke(List<AmbiguousColumnResolver.Match> list) {
        AbstractC1547i.m3505e("it", list);
        AmbiguousColumnResolver.Solution build = AmbiguousColumnResolver.Solution.Companion.build(list);
        if (build.compareTo((AmbiguousColumnResolver.Solution) this.$bestSolution.f5536b) < 0) {
            this.$bestSolution.f5536b = build;
        }
    }
}
