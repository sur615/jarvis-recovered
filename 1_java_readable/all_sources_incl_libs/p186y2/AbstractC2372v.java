package p186y2;

import p070S2.AbstractC0730a;
import p085X1.AbstractC0910f;
import p092a.AbstractC0979a;
import p108d2.AbstractC1377a;

/* renamed from: y2.v */
/* loaded from: classes.dex */
public abstract class AbstractC2372v {

    /* renamed from: a */
    public static final /* synthetic */ int f7822a = 0;

    static {
        Object m1591s;
        Object m1591s2;
        Exception exc = new Exception();
        String simpleName = AbstractC0979a.class.getSimpleName();
        StackTraceElement stackTraceElement = exc.getStackTrace()[0];
        new StackTraceElement("_COROUTINE.".concat(simpleName), "_", stackTraceElement.getFileName(), stackTraceElement.getLineNumber());
        try {
            m1591s = AbstractC1377a.class.getCanonicalName();
        } catch (Throwable th) {
            m1591s = AbstractC0730a.m1591s(th);
        }
        if (AbstractC0910f.m1862a(m1591s) != null) {
            m1591s = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        try {
            m1591s2 = AbstractC2372v.class.getCanonicalName();
        } catch (Throwable th2) {
            m1591s2 = AbstractC0730a.m1591s(th2);
        }
        if (AbstractC0910f.m1862a(m1591s2) != null) {
            m1591s2 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
    }
}
