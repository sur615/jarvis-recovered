package kotlin.jvm.internal;

/* renamed from: kotlin.jvm.internal.v */
/* loaded from: classes.dex */
public final class C1560v {
    /* renamed from: a */
    public static String m3512a(InterfaceC1544f interfaceC1544f) {
        String obj = interfaceC1544f.getClass().getGenericInterfaces()[0].toString();
        return obj.startsWith("kotlin.jvm.functions.") ? obj.substring(21) : obj;
    }
}
