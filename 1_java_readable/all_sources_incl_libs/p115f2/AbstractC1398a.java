package p115f2;

import java.lang.reflect.Method;
import kotlin.jvm.internal.AbstractC1547i;

/* renamed from: f2.a */
/* loaded from: classes.dex */
public abstract class AbstractC1398a {

    /* renamed from: a */
    public static final Method f5101a;

    static {
        Method method;
        Method[] methods = Throwable.class.getMethods();
        AbstractC1547i.m3502b(methods);
        int length = methods.length;
        int i = 0;
        while (true) {
            method = null;
            if (i >= length) {
                break;
            }
            Method method2 = methods[i];
            if (AbstractC1547i.m3501a(method2.getName(), "addSuppressed")) {
                Class<?>[] parameterTypes = method2.getParameterTypes();
                AbstractC1547i.m3504d("getParameterTypes(...)", parameterTypes);
                if (AbstractC1547i.m3501a(parameterTypes.length == 1 ? parameterTypes[0] : null, Throwable.class)) {
                    method = method2;
                    break;
                }
            }
            i++;
        }
        f5101a = method;
        int length2 = methods.length;
        for (int i3 = 0; i3 < length2 && !AbstractC1547i.m3501a(methods[i3].getName(), "getSuppressed"); i3++) {
        }
    }
}
