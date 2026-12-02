package p174v1;

import java.sql.Time;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import p010C1.AbstractC0087a;
import p151p1.AbstractC1947p;
import p151p1.C1938g;
import p162s1.C2023a;
import p181x1.C2293a;
import p181x1.C2294b;

/* renamed from: v1.a */
/* loaded from: classes.dex */
public final class C2210a extends AbstractC1947p {

    /* renamed from: c */
    public static final C2023a f7262c = new C2023a(4);

    /* renamed from: d */
    public static final C2023a f7263d = new C2023a(5);

    /* renamed from: e */
    public static final C2023a f7264e = new C2023a(6);

    /* renamed from: a */
    public final /* synthetic */ int f7265a;

    /* renamed from: b */
    public final Object f7266b;

    public C2210a(int i) {
        this.f7265a = i;
        switch (i) {
            case 1:
                this.f7266b = new SimpleDateFormat("hh:mm:ss a");
                break;
            default:
                this.f7266b = new SimpleDateFormat("MMM d, yyyy");
                break;
        }
    }

    @Override // p151p1.AbstractC1947p
    /* renamed from: a */
    public final Object mo4183a(C2293a c2293a) {
        Date parse;
        Time time;
        switch (this.f7265a) {
            case 0:
                if (c2293a.m4796B() == 9) {
                    c2293a.m4821x();
                    return null;
                }
                String m4823z = c2293a.m4823z();
                try {
                    synchronized (this) {
                        parse = ((SimpleDateFormat) this.f7266b).parse(m4823z);
                    }
                    return new java.sql.Date(parse.getTime());
                } catch (ParseException e) {
                    StringBuilder m246s = AbstractC0087a.m246s("Failed parsing '", m4823z, "' as SQL Date; at path ");
                    m246s.append(c2293a.m4811n(true));
                    throw new C1938g(m246s.toString(), e);
                }
            case 1:
                if (c2293a.m4796B() == 9) {
                    c2293a.m4821x();
                    return null;
                }
                String m4823z2 = c2293a.m4823z();
                try {
                    synchronized (this) {
                        time = new Time(((SimpleDateFormat) this.f7266b).parse(m4823z2).getTime());
                    }
                    return time;
                } catch (ParseException e3) {
                    StringBuilder m246s2 = AbstractC0087a.m246s("Failed parsing '", m4823z2, "' as SQL Time; at path ");
                    m246s2.append(c2293a.m4811n(true));
                    throw new C1938g(m246s2.toString(), e3);
                }
            default:
                Date date = (Date) ((AbstractC1947p) this.f7266b).mo4183a(c2293a);
                if (date != null) {
                    return new Timestamp(date.getTime());
                }
                return null;
        }
    }

    @Override // p151p1.AbstractC1947p
    /* renamed from: b */
    public final void mo4184b(C2294b c2294b, Object obj) {
        String format;
        String format2;
        switch (this.f7265a) {
            case 0:
                java.sql.Date date = (java.sql.Date) obj;
                if (date == null) {
                    c2294b.m4832o();
                    return;
                }
                synchronized (this) {
                    format = ((SimpleDateFormat) this.f7266b).format((Date) date);
                }
                c2294b.m4838u(format);
                return;
            case 1:
                Time time = (Time) obj;
                if (time == null) {
                    c2294b.m4832o();
                    return;
                }
                synchronized (this) {
                    format2 = ((SimpleDateFormat) this.f7266b).format((Date) time);
                }
                c2294b.m4838u(format2);
                return;
            default:
                ((AbstractC1947p) this.f7266b).mo4184b(c2294b, (Timestamp) obj);
                return;
        }
    }

    public C2210a(AbstractC1947p abstractC1947p) {
        this.f7265a = 2;
        this.f7266b = abstractC1947p;
    }
}
