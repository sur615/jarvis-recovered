package com.google.crypto.tink.shaded.protobuf;

import com.jarvis.assistant.data.model.GeminiConstants;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import p092a.AbstractC0979a;

/* renamed from: com.google.crypto.tink.shaded.protobuf.V */
/* loaded from: classes.dex */
public abstract class AbstractC1246V {

    /* renamed from: a */
    public static final char[] f4469a;

    static {
        char[] cArr = new char[80];
        f4469a = cArr;
        Arrays.fill(cArr, ' ');
    }

    /* renamed from: a */
    public static void m2722a(StringBuilder sb, int i) {
        while (i > 0) {
            int i3 = 80;
            if (i <= 80) {
                i3 = i;
            }
            sb.append(f4469a, 0, i3);
            i -= i3;
        }
    }

    /* renamed from: b */
    public static void m2723b(StringBuilder sb, int i, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                m2723b(sb, i, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                m2723b(sb, i, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb.append('\n');
        m2722a(sb, i);
        if (!str.isEmpty()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(Character.toLowerCase(str.charAt(0)));
            for (int i3 = 1; i3 < str.length(); i3++) {
                char charAt = str.charAt(i3);
                if (Character.isUpperCase(charAt)) {
                    sb2.append("_");
                }
                sb2.append(Character.toLowerCase(charAt));
            }
            str = sb2.toString();
        }
        sb.append(str);
        if (obj instanceof String) {
            sb.append(": \"");
            C1267i c1267i = AbstractC1269j.f4524c;
            sb.append(AbstractC0979a.m2058u(new C1267i(((String) obj).getBytes(AbstractC1229D.f4444a))));
            sb.append('\"');
            return;
        }
        if (obj instanceof AbstractC1269j) {
            sb.append(": \"");
            sb.append(AbstractC0979a.m2058u((AbstractC1269j) obj));
            sb.append('\"');
            return;
        }
        if (obj instanceof AbstractC1297z) {
            sb.append(" {");
            m2724c((AbstractC1297z) obj, sb, i + 2);
            sb.append("\n");
            m2722a(sb, i);
            sb.append("}");
            return;
        }
        if (!(obj instanceof Map.Entry)) {
            sb.append(": ");
            sb.append(obj);
            return;
        }
        sb.append(" {");
        Map.Entry entry = (Map.Entry) obj;
        int i4 = i + 2;
        m2723b(sb, i4, "key", entry.getKey());
        m2723b(sb, i4, "value", entry.getValue());
        sb.append("\n");
        m2722a(sb, i);
        sb.append("}");
    }

    /* JADX WARN: Code restructure failed: missing block: B:84:0x0195, code lost:
    
        if (((java.lang.Integer) r7).intValue() == 0) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0197, code lost:
    
        r13 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01a8, code lost:
    
        if (java.lang.Float.floatToRawIntBits(((java.lang.Float) r7).floatValue()) == 0) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01be, code lost:
    
        if (java.lang.Double.doubleToRawLongBits(((java.lang.Double) r7).doubleValue()) == 0) goto L74;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m2724c(AbstractC1297z abstractC1297z, StringBuilder sb, int i) {
        int i3;
        boolean booleanValue;
        boolean equals;
        Method method;
        Method method2;
        HashSet hashSet = new HashSet();
        HashMap hashMap = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = abstractC1297z.getClass().getDeclaredMethods();
        int length = declaredMethods.length;
        int i4 = 0;
        while (true) {
            i3 = 3;
            if (i4 >= length) {
                break;
            }
            Method method3 = declaredMethods[i4];
            if (!Modifier.isStatic(method3.getModifiers()) && method3.getName().length() >= 3) {
                if (method3.getName().startsWith("set")) {
                    hashSet.add(method3.getName());
                } else if (Modifier.isPublic(method3.getModifiers()) && method3.getParameterTypes().length == 0) {
                    if (method3.getName().startsWith("has")) {
                        hashMap.put(method3.getName(), method3);
                    } else if (method3.getName().startsWith("get")) {
                        treeMap.put(method3.getName(), method3);
                    }
                }
            }
            i4++;
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            String substring = ((String) entry.getKey()).substring(i3);
            if (substring.endsWith("List") && !substring.endsWith("OrBuilderList") && !substring.equals("List") && (method2 = (Method) entry.getValue()) != null && method2.getReturnType().equals(List.class)) {
                m2723b(sb, i, substring.substring(0, substring.length() - 4), AbstractC1297z.m2991n(method2, abstractC1297z, new Object[0]));
            } else if (substring.endsWith("Map") && !substring.equals("Map") && (method = (Method) entry.getValue()) != null && method.getReturnType().equals(Map.class) && !method.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method.getModifiers())) {
                m2723b(sb, i, substring.substring(0, substring.length() - 3), AbstractC1297z.m2991n(method, abstractC1297z, new Object[0]));
            } else if (hashSet.contains("set".concat(substring))) {
                if (substring.endsWith("Bytes")) {
                    if (treeMap.containsKey("get" + substring.substring(0, substring.length() - 5))) {
                    }
                }
                Method method4 = (Method) entry.getValue();
                Method method5 = (Method) hashMap.get("has".concat(substring));
                if (method4 != null) {
                    Object m2991n = AbstractC1297z.m2991n(method4, abstractC1297z, new Object[0]);
                    if (method5 == null) {
                        booleanValue = true;
                        if (m2991n instanceof Boolean) {
                            equals = !((Boolean) m2991n).booleanValue();
                        } else if (!(m2991n instanceof Integer)) {
                            if (!(m2991n instanceof Float)) {
                                if (!(m2991n instanceof Double)) {
                                    equals = m2991n instanceof String ? m2991n.equals(GeminiConstants.RELEASE_API_KEY) : m2991n instanceof AbstractC1269j ? m2991n.equals(AbstractC1269j.f4524c) : !(m2991n instanceof AbstractC1251a) ? false : false;
                                }
                            }
                        }
                        if (equals) {
                            booleanValue = false;
                        }
                    } else {
                        booleanValue = ((Boolean) AbstractC1297z.m2991n(method5, abstractC1297z, new Object[0])).booleanValue();
                    }
                    if (booleanValue) {
                        m2723b(sb, i, substring, m2991n);
                    }
                }
            }
            i3 = 3;
        }
        C1268i0 c1268i0 = abstractC1297z.unknownFields;
        if (c1268i0 != null) {
            for (int i5 = 0; i5 < c1268i0.f4519a; i5++) {
                m2723b(sb, i, String.valueOf(c1268i0.f4520b[i5] >>> 3), c1268i0.f4521c[i5]);
            }
        }
    }
}
