package p151p1;

import java.io.IOException;
import java.io.StringWriter;
import p162s1.AbstractC2039q;
import p162s1.C2029g;
import p162s1.C2037o;
import p181x1.C2294b;

/* renamed from: p1.f */
/* loaded from: classes.dex */
public abstract class AbstractC1937f {
    public final String toString() {
        try {
            StringWriter stringWriter = new StringWriter();
            C2294b c2294b = new C2294b(stringWriter);
            c2294b.f7673f = true;
            C2037o c2037o = AbstractC2039q.f6825a;
            C2029g.m4264d(c2294b, this);
            return stringWriter.toString();
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }
}
