package p148o2;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import kotlin.jvm.internal.AbstractC1547i;
import p144n2.AbstractC1889a;

/* renamed from: o2.a */
/* loaded from: classes.dex */
public final class C1908a extends AbstractC1889a {
    @Override // p144n2.AbstractC1889a
    /* renamed from: a */
    public final Random mo4148a() {
        ThreadLocalRandom current = ThreadLocalRandom.current();
        AbstractC1547i.m3504d("current(...)", current);
        return current;
    }
}
