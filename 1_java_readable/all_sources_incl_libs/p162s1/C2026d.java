package p162s1;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import p010C1.AbstractC0087a;
import p151p1.AbstractC1947p;
import p151p1.C1938g;
import p159r1.AbstractC1982h;
import p166t1.AbstractC2100a;
import p181x1.C2293a;
import p181x1.C2294b;

/* renamed from: s1.d */
/* loaded from: classes.dex */
public final class C2026d extends AbstractC1947p {

    /* renamed from: b */
    public static final C2023a f6781b = new C2023a(1);

    /* renamed from: a */
    public final ArrayList f6782a;

    public C2026d() {
        ArrayList arrayList = new ArrayList();
        this.f6782a = arrayList;
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(2, 2, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(2, 2));
        }
        if (AbstractC1982h.f6670a >= 9) {
            arrayList.add(new SimpleDateFormat("MMM d, yyyy h:mm:ss a", locale));
        }
    }

    @Override // p151p1.AbstractC1947p
    /* renamed from: a */
    public final Object mo4183a(C2293a c2293a) {
        Date m4400b;
        if (c2293a.m4796B() == 9) {
            c2293a.m4821x();
            return null;
        }
        String m4823z = c2293a.m4823z();
        synchronized (this.f6782a) {
            try {
                Iterator it = this.f6782a.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        try {
                            m4400b = AbstractC2100a.m4400b(m4823z, new ParsePosition(0));
                            break;
                        } catch (ParseException e) {
                            StringBuilder m246s = AbstractC0087a.m246s("Failed parsing '", m4823z, "' as Date; at path ");
                            m246s.append(c2293a.m4811n(true));
                            throw new C1938g(m246s.toString(), e);
                        }
                    }
                    try {
                        m4400b = ((DateFormat) it.next()).parse(m4823z);
                    } catch (ParseException unused) {
                    }
                }
            } finally {
            }
        }
        return m4400b;
    }

    @Override // p151p1.AbstractC1947p
    /* renamed from: b */
    public final void mo4184b(C2294b c2294b, Object obj) {
        String format;
        Date date = (Date) obj;
        if (date == null) {
            c2294b.m4832o();
            return;
        }
        DateFormat dateFormat = (DateFormat) this.f6782a.get(0);
        synchronized (this.f6782a) {
            format = dateFormat.format(date);
        }
        c2294b.m4838u(format);
    }
}
