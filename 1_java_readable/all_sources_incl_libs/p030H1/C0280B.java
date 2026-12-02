package p030H1;

import com.jarvis.assistant.background.JarvisConversationService;
import org.json.JSONObject;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1532p;
import p167t2.InterfaceC2164t;

/* renamed from: H1.B */
/* loaded from: classes.dex */
public final class C0280B extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public Object f998b;

    /* renamed from: c */
    public Object f999c;

    /* renamed from: d */
    public Object f1000d;

    /* renamed from: e */
    public String f1001e;

    /* renamed from: f */
    public String f1002f;

    /* renamed from: g */
    public JSONObject f1003g;

    /* renamed from: h */
    public int f1004h;

    /* renamed from: i */
    public /* synthetic */ Object f1005i;

    /* renamed from: j */
    public final /* synthetic */ JarvisConversationService f1006j;

    /* renamed from: k */
    public final /* synthetic */ String f1007k;

    /* renamed from: l */
    public final /* synthetic */ String f1008l;

    /* renamed from: m */
    public final /* synthetic */ JSONObject f1009m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0280B(JarvisConversationService jarvisConversationService, String str, String str2, JSONObject jSONObject, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f1006j = jarvisConversationService;
        this.f1007k = str;
        this.f1008l = str2;
        this.f1009m = jSONObject;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        C0280B c0280b = new C0280B(this.f1006j, this.f1007k, this.f1008l, this.f1009m, interfaceC1170d);
        c0280b.f1005i = obj;
        return c0280b;
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0280B) create((InterfaceC2164t) obj, (InterfaceC1170d) obj2)).invokeSuspend(C0914j.f3069a);
    }

    /*  JADX ERROR: Types fix failed
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "changeArg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:439)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:232)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:212)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:183)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:112)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:83)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:56)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:183)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:242)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:221)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:91)
        */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Not initialized variable reg: 13, insn: 0x01bd: CHECK_CAST (r13 I:B2.d) = (B2.d) (r13 I:??[OBJECT, ARRAY]), block:B:77:0x01bd */
    /* JADX WARN: Not initialized variable reg: 14, insn: 0x00f0: MOVE (r7 I:??[OBJECT, ARRAY]) = (r14 I:??[OBJECT, ARRAY]), block:B:76:0x00f0 */
    @Override // p108d2.AbstractC1377a
    public final java.lang.Object invokeSuspend(java.lang.Object r24) {
        /*
            Method dump skipped, instructions count: 462
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p030H1.C0280B.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
