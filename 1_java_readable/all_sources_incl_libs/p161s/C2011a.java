package p161s;

import java.util.Map;
import p122h1.AbstractC1454d;

/* renamed from: s.a */
/* loaded from: classes.dex */
public final class C2011a extends AbstractC1454d {

    /* renamed from: d */
    public final /* synthetic */ int f6725d;

    /* renamed from: e */
    public final /* synthetic */ Object f6726e;

    public /* synthetic */ C2011a(int i, Object obj) {
        this.f6725d = i;
        this.f6726e = obj;
    }

    @Override // p122h1.AbstractC1454d
    /* renamed from: a */
    public final void mo3413a() {
        switch (this.f6725d) {
            case 0:
                ((C2012b) this.f6726e).clear();
                break;
            default:
                ((C2013c) this.f6726e).clear();
                break;
        }
    }

    @Override // p122h1.AbstractC1454d
    /* renamed from: b */
    public final Object mo3414b(int i, int i3) {
        switch (this.f6725d) {
            case 0:
                return ((C2012b) this.f6726e).f6768c[(i << 1) + i3];
            default:
                return ((C2013c) this.f6726e).f6735c[i];
        }
    }

    @Override // p122h1.AbstractC1454d
    /* renamed from: c */
    public final Map mo3415c() {
        switch (this.f6725d) {
            case 0:
                return (C2012b) this.f6726e;
            default:
                throw new UnsupportedOperationException("not a map");
        }
    }

    @Override // p122h1.AbstractC1454d
    /* renamed from: d */
    public final int mo3416d() {
        switch (this.f6725d) {
            case 0:
                return ((C2012b) this.f6726e).f6769d;
            default:
                return ((C2013c) this.f6726e).f6736d;
        }
    }

    @Override // p122h1.AbstractC1454d
    /* renamed from: e */
    public final int mo3417e(Object obj) {
        switch (this.f6725d) {
            case 0:
                return ((C2012b) this.f6726e).m4253e(obj);
            default:
                return ((C2013c) this.f6726e).indexOf(obj);
        }
    }

    @Override // p122h1.AbstractC1454d
    /* renamed from: f */
    public final int mo3418f(Object obj) {
        switch (this.f6725d) {
            case 0:
                return ((C2012b) this.f6726e).m4255g(obj);
            default:
                return ((C2013c) this.f6726e).indexOf(obj);
        }
    }

    @Override // p122h1.AbstractC1454d
    /* renamed from: g */
    public final void mo3419g(Object obj, Object obj2) {
        switch (this.f6725d) {
            case 0:
                ((C2012b) this.f6726e).put(obj, obj2);
                break;
            default:
                ((C2013c) this.f6726e).add(obj);
                break;
        }
    }

    @Override // p122h1.AbstractC1454d
    /* renamed from: h */
    public final void mo3420h(int i) {
        switch (this.f6725d) {
            case 0:
                ((C2012b) this.f6726e).m4257i(i);
                break;
            default:
                ((C2013c) this.f6726e).m4237j(i);
                break;
        }
    }

    @Override // p122h1.AbstractC1454d
    /* renamed from: i */
    public final Object mo3421i(int i, Object obj) {
        switch (this.f6725d) {
            case 0:
                int i3 = (i << 1) + 1;
                Object[] objArr = ((C2012b) this.f6726e).f6768c;
                Object obj2 = objArr[i3];
                objArr[i3] = obj;
                return obj2;
            default:
                throw new UnsupportedOperationException("not a map");
        }
    }
}
