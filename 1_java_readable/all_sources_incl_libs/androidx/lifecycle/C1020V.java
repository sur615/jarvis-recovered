package androidx.lifecycle;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.AbstractC1547i;
import p041L.AbstractC0418a;
import p085X1.C0908d;
import p088Y1.AbstractC0942v;
import p088Y1.C0939s;
import p139m0.InterfaceC1684c;
import p178w2.C2269v;
import p178w2.InterfaceC2261n;

/* renamed from: androidx.lifecycle.V */
/* loaded from: classes.dex */
public final class C1020V {

    /* renamed from: f */
    public static final Class[] f3612f = {Boolean.TYPE, boolean[].class, Double.TYPE, double[].class, Integer.TYPE, int[].class, Long.TYPE, long[].class, String.class, String[].class, Binder.class, Bundle.class, Byte.TYPE, byte[].class, Character.TYPE, char[].class, CharSequence.class, CharSequence[].class, ArrayList.class, Float.TYPE, float[].class, Parcelable.class, Parcelable[].class, Serializable.class, Short.TYPE, short[].class, SparseArray.class, Size.class, SizeF.class};

    /* renamed from: a */
    public final LinkedHashMap f3613a;

    /* renamed from: b */
    public final LinkedHashMap f3614b;

    /* renamed from: c */
    public final LinkedHashMap f3615c;

    /* renamed from: d */
    public final LinkedHashMap f3616d;

    /* renamed from: e */
    public final InterfaceC1684c f3617e;

    public C1020V(HashMap hashMap) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f3613a = linkedHashMap;
        this.f3614b = new LinkedHashMap();
        this.f3615c = new LinkedHashMap();
        this.f3616d = new LinkedHashMap();
        this.f3617e = new C1019U(0, this);
        linkedHashMap.putAll(hashMap);
    }

    /* renamed from: a */
    public static Bundle m2208a(C1020V c1020v) {
        AbstractC1547i.m3505e("this$0", c1020v);
        LinkedHashMap linkedHashMap = c1020v.f3614b;
        AbstractC1547i.m3505e("<this>", linkedHashMap);
        int size = linkedHashMap.size();
        Iterator it = (size != 0 ? size != 1 ? new LinkedHashMap(linkedHashMap) : AbstractC0942v.m1941x0(linkedHashMap) : C0939s.f3125b).entrySet().iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            LinkedHashMap linkedHashMap2 = c1020v.f3613a;
            int i = 0;
            if (!hasNext) {
                Set<String> keySet = linkedHashMap2.keySet();
                ArrayList arrayList = new ArrayList(keySet.size());
                ArrayList arrayList2 = new ArrayList(arrayList.size());
                for (String str : keySet) {
                    arrayList.add(str);
                    arrayList2.add(linkedHashMap2.get(str));
                }
                C0908d[] c0908dArr = {new C0908d("keys", arrayList), new C0908d("values", arrayList2)};
                Bundle bundle = new Bundle(2);
                while (i < 2) {
                    C0908d c0908d = c0908dArr[i];
                    String str2 = (String) c0908d.f3059b;
                    Object obj = c0908d.f3060c;
                    if (obj == null) {
                        bundle.putString(str2, null);
                    } else if (obj instanceof Boolean) {
                        bundle.putBoolean(str2, ((Boolean) obj).booleanValue());
                    } else if (obj instanceof Byte) {
                        bundle.putByte(str2, ((Number) obj).byteValue());
                    } else if (obj instanceof Character) {
                        bundle.putChar(str2, ((Character) obj).charValue());
                    } else if (obj instanceof Double) {
                        bundle.putDouble(str2, ((Number) obj).doubleValue());
                    } else if (obj instanceof Float) {
                        bundle.putFloat(str2, ((Number) obj).floatValue());
                    } else if (obj instanceof Integer) {
                        bundle.putInt(str2, ((Number) obj).intValue());
                    } else if (obj instanceof Long) {
                        bundle.putLong(str2, ((Number) obj).longValue());
                    } else if (obj instanceof Short) {
                        bundle.putShort(str2, ((Number) obj).shortValue());
                    } else if (obj instanceof Bundle) {
                        bundle.putBundle(str2, (Bundle) obj);
                    } else if (obj instanceof CharSequence) {
                        bundle.putCharSequence(str2, (CharSequence) obj);
                    } else if (obj instanceof Parcelable) {
                        bundle.putParcelable(str2, (Parcelable) obj);
                    } else if (obj instanceof boolean[]) {
                        bundle.putBooleanArray(str2, (boolean[]) obj);
                    } else if (obj instanceof byte[]) {
                        bundle.putByteArray(str2, (byte[]) obj);
                    } else if (obj instanceof char[]) {
                        bundle.putCharArray(str2, (char[]) obj);
                    } else if (obj instanceof double[]) {
                        bundle.putDoubleArray(str2, (double[]) obj);
                    } else if (obj instanceof float[]) {
                        bundle.putFloatArray(str2, (float[]) obj);
                    } else if (obj instanceof int[]) {
                        bundle.putIntArray(str2, (int[]) obj);
                    } else if (obj instanceof long[]) {
                        bundle.putLongArray(str2, (long[]) obj);
                    } else if (obj instanceof short[]) {
                        bundle.putShortArray(str2, (short[]) obj);
                    } else if (obj instanceof Object[]) {
                        Class<?> componentType = obj.getClass().getComponentType();
                        AbstractC1547i.m3502b(componentType);
                        if (Parcelable.class.isAssignableFrom(componentType)) {
                            bundle.putParcelableArray(str2, (Parcelable[]) obj);
                        } else if (String.class.isAssignableFrom(componentType)) {
                            bundle.putStringArray(str2, (String[]) obj);
                        } else if (CharSequence.class.isAssignableFrom(componentType)) {
                            bundle.putCharSequenceArray(str2, (CharSequence[]) obj);
                        } else {
                            if (!Serializable.class.isAssignableFrom(componentType)) {
                                throw new IllegalArgumentException("Illegal value array type " + componentType.getCanonicalName() + " for key \"" + str2 + '\"');
                            }
                            bundle.putSerializable(str2, (Serializable) obj);
                        }
                    } else if (obj instanceof Serializable) {
                        bundle.putSerializable(str2, (Serializable) obj);
                    } else if (obj instanceof IBinder) {
                        bundle.putBinder(str2, (IBinder) obj);
                    } else if (obj instanceof Size) {
                        AbstractC0418a.m1009a(bundle, str2, (Size) obj);
                    } else {
                        if (!(obj instanceof SizeF)) {
                            throw new IllegalArgumentException("Illegal value type " + obj.getClass().getCanonicalName() + " for key \"" + str2 + '\"');
                        }
                        AbstractC0418a.m1010b(bundle, str2, (SizeF) obj);
                    }
                    i++;
                }
                return bundle;
            }
            Map.Entry entry = (Map.Entry) it.next();
            String str3 = (String) entry.getKey();
            Bundle mo2207a = ((InterfaceC1684c) entry.getValue()).mo2207a();
            AbstractC1547i.m3505e("key", str3);
            if (mo2207a != null) {
                Class[] clsArr = f3612f;
                while (i < 29) {
                    Class cls = clsArr[i];
                    AbstractC1547i.m3502b(cls);
                    if (!cls.isInstance(mo2207a)) {
                        i++;
                    }
                }
                throw new IllegalArgumentException("Can't put value with type " + mo2207a.getClass() + " into saved state");
            }
            Object obj2 = c1020v.f3615c.get(str3);
            C1004E c1004e = obj2 instanceof C1004E ? (C1004E) obj2 : null;
            if (c1004e != null) {
                c1004e.setValue(mo2207a);
            } else {
                linkedHashMap2.put(str3, mo2207a);
            }
            InterfaceC2261n interfaceC2261n = (InterfaceC2261n) c1020v.f3616d.get(str3);
            if (interfaceC2261n != null) {
                ((C2269v) interfaceC2261n).m4751g(mo2207a);
            }
        }
    }

    public C1020V() {
        this.f3613a = new LinkedHashMap();
        this.f3614b = new LinkedHashMap();
        this.f3615c = new LinkedHashMap();
        this.f3616d = new LinkedHashMap();
        this.f3617e = new C1019U(0, this);
    }
}
