package p163s2;

import java.util.Iterator;
import kotlin.jvm.internal.AbstractC1547i;
import kotlin.jvm.internal.AbstractC1548j;
import p133k2.InterfaceC1532p;
import p160r2.InterfaceC2003g;

/* renamed from: s2.c */
/* loaded from: classes.dex */
public final class C2042c implements InterfaceC2003g {

    /* renamed from: a */
    public final String f6860a;

    /* renamed from: b */
    public final int f6861b;

    /* renamed from: c */
    public final int f6862c;

    /* renamed from: d */
    public final AbstractC1548j f6863d;

    /* JADX WARN: Multi-variable type inference failed */
    public C2042c(String str, int i, int i3, InterfaceC1532p interfaceC1532p) {
        AbstractC1547i.m3505e("input", str);
        this.f6860a = str;
        this.f6861b = i;
        this.f6862c = i3;
        this.f6863d = (AbstractC1548j) interfaceC1532p;
    }

    @Override // p160r2.InterfaceC2003g
    public final Iterator iterator() {
        return new C2041b(this);
    }
}
