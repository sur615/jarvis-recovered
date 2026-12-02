package p061Q1;

import com.jarvis.assistant.data.model.ConversationState;
import p070S2.AbstractC0730a;
import p085X1.C0912h;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1534r;

/* renamed from: Q1.B */
/* loaded from: classes.dex */
public final class C0631B extends AbstractC1384h implements InterfaceC1534r {

    /* renamed from: b */
    public /* synthetic */ boolean f2155b;

    /* renamed from: c */
    public /* synthetic */ ConversationState f2156c;

    /* renamed from: d */
    public /* synthetic */ boolean f2157d;

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        AbstractC0730a.m1569P(obj);
        boolean z2 = this.f2155b;
        return new C0912h(Boolean.valueOf(z2), this.f2156c, Boolean.valueOf(this.f2157d));
    }
}
