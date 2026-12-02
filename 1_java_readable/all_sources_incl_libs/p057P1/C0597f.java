package p057P1;

import com.jarvis.assistant.data.model.ChatTurn;
import kotlin.jvm.internal.AbstractC1547i;
import p034I1.C0341j;
import p135l0.AbstractC1604c;

/* renamed from: P1.f */
/* loaded from: classes.dex */
public final class C0597f extends AbstractC1604c {

    /* renamed from: d */
    public final /* synthetic */ int f2056d;

    @Override // p135l0.AbstractC1604c
    /* renamed from: a */
    public final boolean mo1380a(Object obj, Object obj2) {
        switch (this.f2056d) {
            case 0:
                return ((ChatTurn) obj).equals((ChatTurn) obj2);
            default:
                return ((C0341j) obj).equals((C0341j) obj2);
        }
    }

    @Override // p135l0.AbstractC1604c
    /* renamed from: b */
    public final boolean mo1381b(Object obj, Object obj2) {
        switch (this.f2056d) {
            case 0:
                return AbstractC1547i.m3501a(((ChatTurn) obj).getId(), ((ChatTurn) obj2).getId());
            default:
                return ((C0341j) obj).f1178a == ((C0341j) obj2).f1178a;
        }
    }
}
