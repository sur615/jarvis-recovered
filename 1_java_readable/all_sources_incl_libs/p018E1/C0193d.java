package p018E1;

import java.util.Iterator;
import java.util.List;
import p108d2.AbstractC1379c;

/* renamed from: E1.d */
/* loaded from: classes.dex */
public final class C0193d extends AbstractC1379c {

    /* renamed from: b */
    public C0194e f694b;

    /* renamed from: c */
    public List f695c;

    /* renamed from: d */
    public Iterator f696d;

    /* renamed from: e */
    public int f697e;

    /* renamed from: f */
    public int f698f;

    /* renamed from: g */
    public /* synthetic */ Object f699g;

    /* renamed from: h */
    public final /* synthetic */ C0194e f700h;

    /* renamed from: i */
    public int f701i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0193d(C0194e c0194e, AbstractC1379c abstractC1379c) {
        super(abstractC1379c);
        this.f700h = c0194e;
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        this.f699g = obj;
        this.f701i |= Integer.MIN_VALUE;
        return this.f700h.m447g(null, this);
    }
}
