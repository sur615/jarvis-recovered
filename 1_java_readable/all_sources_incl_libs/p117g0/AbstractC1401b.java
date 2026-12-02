package p117g0;

import com.google.crypto.tink.shaded.protobuf.AbstractC1251a;
import com.google.crypto.tink.shaded.protobuf.AbstractC1269j;
import java.io.Serializable;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: g0.b */
/* loaded from: classes.dex */
public abstract class AbstractC1401b {

    /* renamed from: a */
    public final Serializable f5130a;

    public AbstractC1401b() {
        this.f5130a = new LinkedHashMap();
    }

    /* renamed from: a */
    public abstract AbstractC1251a mo2491a(AbstractC1251a abstractC1251a);

    /* renamed from: b */
    public Map mo2492b() {
        return Collections.emptyMap();
    }

    /* renamed from: c */
    public abstract AbstractC1251a mo2493c(AbstractC1269j abstractC1269j);

    /* renamed from: d */
    public abstract void mo2494d(AbstractC1251a abstractC1251a);

    public AbstractC1401b(Class cls) {
        this.f5130a = cls;
    }
}
