package p163s2;

import java.nio.charset.Charset;
import kotlin.jvm.internal.AbstractC1547i;

/* renamed from: s2.a */
/* loaded from: classes.dex */
public abstract class AbstractC2040a {

    /* renamed from: a */
    public static final Charset f6851a;

    /* renamed from: b */
    public static volatile Charset f6852b;

    /* renamed from: c */
    public static volatile Charset f6853c;

    static {
        Charset forName = Charset.forName("UTF-8");
        AbstractC1547i.m3504d("forName(...)", forName);
        f6851a = forName;
        AbstractC1547i.m3504d("forName(...)", Charset.forName("UTF-16"));
        AbstractC1547i.m3504d("forName(...)", Charset.forName("UTF-16BE"));
        AbstractC1547i.m3504d("forName(...)", Charset.forName("UTF-16LE"));
        AbstractC1547i.m3504d("forName(...)", Charset.forName("US-ASCII"));
        AbstractC1547i.m3504d("forName(...)", Charset.forName("ISO-8859-1"));
    }
}
