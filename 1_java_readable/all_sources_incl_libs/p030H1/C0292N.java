package p030H1;

import com.jarvis.assistant.background.JarvisConversationService;
import kotlin.jvm.internal.C1558t;
import p082W1.C0848A;
import p108d2.AbstractC1379c;

/* renamed from: H1.N */
/* loaded from: classes.dex */
public final class C0292N extends AbstractC1379c {

    /* renamed from: b */
    public C0848A f1035b;

    /* renamed from: c */
    public String f1036c;

    /* renamed from: d */
    public C1558t f1037d;

    /* renamed from: e */
    public C1558t f1038e;

    /* renamed from: f */
    public int f1039f;

    /* renamed from: g */
    public int f1040g;

    /* renamed from: h */
    public int f1041h;

    /* renamed from: i */
    public /* synthetic */ Object f1042i;

    /* renamed from: j */
    public final /* synthetic */ JarvisConversationService f1043j;

    /* renamed from: k */
    public int f1044k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0292N(JarvisConversationService jarvisConversationService, AbstractC1379c abstractC1379c) {
        super(abstractC1379c);
        this.f1043j = jarvisConversationService;
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        this.f1042i = obj;
        this.f1044k |= Integer.MIN_VALUE;
        return JarvisConversationService.m3071I(this.f1043j, null, null, this);
    }
}
