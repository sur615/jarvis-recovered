package p040K2;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.AbstractC1547i;

/* renamed from: K2.i */
/* loaded from: classes.dex */
public final class C0412i implements InvocationHandler {

    /* renamed from: a */
    public final ArrayList f1474a;

    /* renamed from: b */
    public boolean f1475b;

    /* renamed from: c */
    public String f1476c;

    public C0412i(ArrayList arrayList) {
        this.f1474a = arrayList;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        AbstractC1547i.m3505e("proxy", obj);
        AbstractC1547i.m3505e("method", method);
        if (objArr == null) {
            objArr = new Object[0];
        }
        String name = method.getName();
        Class<?> returnType = method.getReturnType();
        if (AbstractC1547i.m3501a(name, "supports") && AbstractC1547i.m3501a(Boolean.TYPE, returnType)) {
            return Boolean.TRUE;
        }
        if (AbstractC1547i.m3501a(name, "unsupported") && AbstractC1547i.m3501a(Void.TYPE, returnType)) {
            this.f1475b = true;
            return null;
        }
        boolean m3501a = AbstractC1547i.m3501a(name, "protocols");
        ArrayList arrayList = this.f1474a;
        if (m3501a && objArr.length == 0) {
            return arrayList;
        }
        if ((AbstractC1547i.m3501a(name, "selectProtocol") || AbstractC1547i.m3501a(name, "select")) && String.class.equals(returnType) && objArr.length == 1) {
            Object obj2 = objArr[0];
            if (obj2 instanceof List) {
                AbstractC1547i.m3503c("null cannot be cast to non-null type kotlin.collections.List<*>", obj2);
                List list = (List) obj2;
                int size = list.size();
                if (size >= 0) {
                    int i = 0;
                    while (true) {
                        Object obj3 = list.get(i);
                        AbstractC1547i.m3503c("null cannot be cast to non-null type kotlin.String", obj3);
                        String str = (String) obj3;
                        if (!arrayList.contains(str)) {
                            if (i == size) {
                                break;
                            }
                            i++;
                        } else {
                            this.f1476c = str;
                            return str;
                        }
                    }
                }
                String str2 = (String) arrayList.get(0);
                this.f1476c = str2;
                return str2;
            }
        }
        if ((!AbstractC1547i.m3501a(name, "protocolSelected") && !AbstractC1547i.m3501a(name, "selected")) || objArr.length != 1) {
            return method.invoke(this, Arrays.copyOf(objArr, objArr.length));
        }
        Object obj4 = objArr[0];
        AbstractC1547i.m3503c("null cannot be cast to non-null type kotlin.String", obj4);
        this.f1476c = (String) obj4;
        return null;
    }
}
