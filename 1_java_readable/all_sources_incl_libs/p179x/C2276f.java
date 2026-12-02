package p179x;

import com.sun.jna.Platform;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: x.f */
/* loaded from: classes.dex */
public class C2276f implements InterfaceC2274d {

    /* renamed from: d */
    public final AbstractC2285o f7612d;

    /* renamed from: f */
    public int f7614f;

    /* renamed from: g */
    public int f7615g;

    /* renamed from: a */
    public AbstractC2285o f7609a = null;

    /* renamed from: b */
    public boolean f7610b = false;

    /* renamed from: c */
    public boolean f7611c = false;

    /* renamed from: e */
    public int f7613e = 1;

    /* renamed from: h */
    public int f7616h = 1;

    /* renamed from: i */
    public C2277g f7617i = null;

    /* renamed from: j */
    public boolean f7618j = false;

    /* renamed from: k */
    public final ArrayList f7619k = new ArrayList();

    /* renamed from: l */
    public final ArrayList f7620l = new ArrayList();

    public C2276f(AbstractC2285o abstractC2285o) {
        this.f7612d = abstractC2285o;
    }

    @Override // p179x.InterfaceC2274d
    /* renamed from: a */
    public final void mo4752a(InterfaceC2274d interfaceC2274d) {
        ArrayList arrayList = this.f7620l;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (!((C2276f) it.next()).f7618j) {
                return;
            }
        }
        this.f7611c = true;
        AbstractC2285o abstractC2285o = this.f7609a;
        if (abstractC2285o != null) {
            abstractC2285o.mo4752a(this);
        }
        if (this.f7610b) {
            this.f7612d.mo4752a(this);
            return;
        }
        Iterator it2 = arrayList.iterator();
        C2276f c2276f = null;
        int i = 0;
        while (it2.hasNext()) {
            C2276f c2276f2 = (C2276f) it2.next();
            if (!(c2276f2 instanceof C2277g)) {
                i++;
                c2276f = c2276f2;
            }
        }
        if (c2276f != null && i == 1 && c2276f.f7618j) {
            C2277g c2277g = this.f7617i;
            if (c2277g != null) {
                if (!c2277g.f7618j) {
                    return;
                } else {
                    this.f7614f = this.f7616h * c2277g.f7615g;
                }
            }
            mo4769d(c2276f.f7615g + this.f7614f);
        }
        AbstractC2285o abstractC2285o2 = this.f7609a;
        if (abstractC2285o2 != null) {
            abstractC2285o2.mo4752a(this);
        }
    }

    /* renamed from: b */
    public final void m4767b(AbstractC2285o abstractC2285o) {
        this.f7619k.add(abstractC2285o);
        if (this.f7618j) {
            abstractC2285o.mo4752a(abstractC2285o);
        }
    }

    /* renamed from: c */
    public final void m4768c() {
        this.f7620l.clear();
        this.f7619k.clear();
        this.f7618j = false;
        this.f7615g = 0;
        this.f7611c = false;
        this.f7610b = false;
    }

    /* renamed from: d */
    public void mo4769d(int i) {
        if (this.f7618j) {
            return;
        }
        this.f7618j = true;
        this.f7615g = i;
        Iterator it = this.f7619k.iterator();
        while (it.hasNext()) {
            InterfaceC2274d interfaceC2274d = (InterfaceC2274d) it.next();
            interfaceC2274d.mo4752a(interfaceC2274d);
        }
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(this.f7612d.f7635b.f7401h0);
        sb.append(":");
        switch (this.f7613e) {
            case 1:
                str = "UNKNOWN";
                break;
            case 2:
                str = "HORIZONTAL_DIMENSION";
                break;
            case 3:
                str = "VERTICAL_DIMENSION";
                break;
            case 4:
                str = "LEFT";
                break;
            case 5:
                str = "RIGHT";
                break;
            case 6:
                str = "TOP";
                break;
            case Platform.AIX /* 7 */:
                str = "BOTTOM";
                break;
            case Platform.ANDROID /* 8 */:
                str = "BASELINE";
                break;
            default:
                str = "null";
                break;
        }
        sb.append(str);
        sb.append("(");
        sb.append(this.f7618j ? Integer.valueOf(this.f7615g) : "unresolved");
        sb.append(") <t=");
        sb.append(this.f7620l.size());
        sb.append(":d=");
        sb.append(this.f7619k.size());
        sb.append(">");
        return sb.toString();
    }
}
