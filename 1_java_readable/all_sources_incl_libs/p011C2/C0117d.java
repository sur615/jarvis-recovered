package p011C2;

import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AbstractC1547i;
import kotlin.jvm.internal.AbstractC1548j;
import p070S2.AbstractC0730a;
import p088Y1.AbstractC0931k;
import p133k2.InterfaceC1517a;

/* renamed from: C2.d */
/* loaded from: classes.dex */
public final class C0117d extends AbstractC1548j implements InterfaceC1517a {

    /* renamed from: b */
    public final /* synthetic */ int f414b;

    /* renamed from: c */
    public final /* synthetic */ C0118e f415c;

    /* renamed from: d */
    public final /* synthetic */ Object f416d;

    /* renamed from: e */
    public final /* synthetic */ Object f417e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0117d(C0118e c0118e, Object obj, Object obj2, int i) {
        super(0);
        this.f414b = i;
        this.f415c = c0118e;
        this.f416d = obj;
        this.f417e = obj2;
    }

    @Override // p133k2.InterfaceC1517a
    public final Object invoke() {
        switch (this.f414b) {
            case 0:
                AbstractC0730a abstractC0730a = this.f415c.f420b;
                List<Certificate> list = (List) this.f416d;
                if (abstractC0730a != null) {
                    list = abstractC0730a.mo1035k((String) this.f417e, list);
                }
                ArrayList arrayList = new ArrayList(AbstractC0931k.m1935k0(list));
                for (Certificate certificate : list) {
                    AbstractC1547i.m3503c("null cannot be cast to non-null type java.security.cert.X509Certificate", certificate);
                    arrayList.add((X509Certificate) certificate);
                }
                return arrayList;
            default:
                AbstractC0730a abstractC0730a2 = this.f415c.f420b;
                AbstractC1547i.m3502b(abstractC0730a2);
                return abstractC0730a2.mo1035k(((C0114a) this.f417e).f394h.f484d, ((C0125l) this.f416d).m272a());
        }
    }
}
