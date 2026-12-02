package p024G;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p020F.C0204g;
import p020F.C0205h;
import p040K2.AbstractC0415l;
import p045M.C0462h;
import p070S2.AbstractC0730a;

/* renamed from: G.h */
/* loaded from: classes.dex */
public class C0233h extends AbstractC0415l {

    /* renamed from: j */
    public static Class f830j;

    /* renamed from: k */
    public static Constructor f831k;

    /* renamed from: l */
    public static Method f832l;

    /* renamed from: m */
    public static Method f833m;

    /* renamed from: n */
    public static boolean f834n;

    /* renamed from: c */
    public final Class f835c;

    /* renamed from: d */
    public final Constructor f836d;

    /* renamed from: e */
    public final Method f837e;

    /* renamed from: f */
    public final Method f838f;

    /* renamed from: g */
    public final Method f839g;

    /* renamed from: h */
    public final Method f840h;

    /* renamed from: i */
    public final Method f841i;

    public C0233h() {
        Method method;
        Constructor<?> constructor;
        Method method2;
        Method method3;
        Method method4;
        Method method5;
        Class<?> cls = null;
        try {
            Class<?> cls2 = Class.forName("android.graphics.FontFamily");
            constructor = cls2.getConstructor(null);
            method2 = m558S0(cls2);
            Class cls3 = Integer.TYPE;
            method3 = cls2.getMethod("addFontFromBuffer", ByteBuffer.class, cls3, FontVariationAxis[].class, cls3, cls3);
            method4 = cls2.getMethod("freeze", null);
            method5 = cls2.getMethod("abortCreation", null);
            method = mo565T0(cls2);
            cls = cls2;
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            Log.e("TypefaceCompatApi26Impl", "Unable to collect necessary methods for class ".concat(e.getClass().getName()), e);
            method = null;
            constructor = null;
            method2 = null;
            method3 = null;
            method4 = null;
            method5 = null;
        }
        this.f835c = cls;
        this.f836d = constructor;
        this.f837e = method2;
        this.f838f = method3;
        this.f839g = method4;
        this.f840h = method5;
        this.f841i = method;
    }

    /* renamed from: M0 */
    public static boolean m556M0(Object obj, String str, int i, boolean z2) {
        m557P0();
        try {
            return ((Boolean) f832l.invoke(obj, str, Integer.valueOf(i), Boolean.valueOf(z2))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: P0 */
    public static void m557P0() {
        Method method;
        Class<?> cls;
        Method method2;
        if (f834n) {
            return;
        }
        f834n = true;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            method2 = cls.getMethod("addFontWeightStyle", String.class, Integer.TYPE, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            Log.e("TypefaceCompatApi21Impl", e.getClass().getName(), e);
            method = null;
            cls = null;
            method2 = null;
        }
        f831k = constructor;
        f830j = cls;
        f832l = method2;
        f833m = method;
    }

    /* renamed from: S0 */
    public static Method m558S0(Class cls) {
        Class cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, cls2, Boolean.TYPE, cls2, cls2, cls2, FontVariationAxis[].class);
    }

    /* renamed from: K0 */
    public final void m559K0(Object obj) {
        try {
            this.f840h.invoke(obj, null);
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }

    /* renamed from: L0 */
    public final boolean m560L0(Context context, Object obj, String str, int i, int i3, int i4, FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.f837e.invoke(obj, context.getAssets(), str, 0, Boolean.FALSE, Integer.valueOf(i), Integer.valueOf(i3), Integer.valueOf(i4), fontVariationAxisArr)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* renamed from: N0 */
    public Typeface mo561N0(Object obj) {
        try {
            Object newInstance = Array.newInstance((Class<?>) this.f835c, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) this.f841i.invoke(null, newInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    /* renamed from: O0 */
    public final boolean m562O0(Object obj) {
        try {
            return ((Boolean) this.f839g.invoke(obj, null)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* renamed from: Q0 */
    public final boolean m563Q0() {
        Method method = this.f837e;
        if (method == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        return method != null;
    }

    /* renamed from: R0 */
    public final Object m564R0() {
        try {
            return this.f836d.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    /* renamed from: T0 */
    public Method mo565T0(Class cls) {
        Class<?> cls2 = Array.newInstance((Class<?>) cls, 1).getClass();
        Class cls3 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", cls2, cls3, cls3);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }

    @Override // p040K2.AbstractC0415l
    /* renamed from: k */
    public final Typeface mo566k(Context context, C0204g c0204g, Resources resources, int i) {
        if (m563Q0()) {
            Object m564R0 = m564R0();
            if (m564R0 == null) {
                return null;
            }
            for (C0205h c0205h : c0204g.f729a) {
                if (!m560L0(context, m564R0, c0205h.f730a, c0205h.f734e, c0205h.f731b, c0205h.f732c ? 1 : 0, FontVariationAxis.fromFontVariationSettings(c0205h.f733d))) {
                    m559K0(m564R0);
                    return null;
                }
            }
            if (m562O0(m564R0)) {
                return mo561N0(m564R0);
            }
            return null;
        }
        m557P0();
        try {
            Object newInstance = f831k.newInstance(null);
            for (C0205h c0205h2 : c0204g.f729a) {
                File m1554A = AbstractC0730a.m1554A(context);
                if (m1554A == null) {
                    return null;
                }
                try {
                    if (AbstractC0730a.m1588p(m1554A, resources, c0205h2.f735f) && m556M0(newInstance, m1554A.getPath(), c0205h2.f731b, c0205h2.f732c)) {
                        m1554A.delete();
                    }
                } catch (RuntimeException unused) {
                } catch (Throwable th) {
                    m1554A.delete();
                    throw th;
                }
                m1554A.delete();
                return null;
            }
            m557P0();
            try {
                Object newInstance2 = Array.newInstance((Class<?>) f830j, 1);
                Array.set(newInstance2, 0, newInstance);
                return (Typeface) f833m.invoke(null, newInstance2);
            } catch (IllegalAccessException | InvocationTargetException e) {
                throw new RuntimeException(e);
            }
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // p040K2.AbstractC0415l
    /* renamed from: l */
    public final Typeface mo567l(Context context, C0462h[] c0462hArr, int i) {
        Typeface mo561N0;
        boolean z2;
        if (c0462hArr.length < 1) {
            return null;
        }
        if (!m563Q0()) {
            C0462h mo571Z = mo571Z(i, c0462hArr);
            try {
                ParcelFileDescriptor openFileDescriptor = context.getContentResolver().openFileDescriptor(mo571Z.f1718a, "r", null);
                if (openFileDescriptor == null) {
                    if (openFileDescriptor != null) {
                        openFileDescriptor.close();
                    }
                    return null;
                }
                try {
                    Typeface build = new Typeface.Builder(openFileDescriptor.getFileDescriptor()).setWeight(mo571Z.f1720c).setItalic(mo571Z.f1721d).build();
                    openFileDescriptor.close();
                    return build;
                } finally {
                }
            } catch (IOException unused) {
                return null;
            }
        }
        HashMap hashMap = new HashMap();
        for (C0462h c0462h : c0462hArr) {
            if (c0462h.f1722e == 0) {
                Uri uri = c0462h.f1718a;
                if (!hashMap.containsKey(uri)) {
                    hashMap.put(uri, AbstractC0730a.m1562I(context, uri));
                }
            }
        }
        Map unmodifiableMap = Collections.unmodifiableMap(hashMap);
        Object m564R0 = m564R0();
        if (m564R0 == null) {
            return null;
        }
        int length = c0462hArr.length;
        int i3 = 0;
        boolean z3 = false;
        while (i3 < length) {
            C0462h c0462h2 = c0462hArr[i3];
            ByteBuffer byteBuffer = (ByteBuffer) unmodifiableMap.get(c0462h2.f1718a);
            if (byteBuffer != null) {
                try {
                    z2 = ((Boolean) this.f838f.invoke(m564R0, byteBuffer, Integer.valueOf(c0462h2.f1719b), null, Integer.valueOf(c0462h2.f1720c), Integer.valueOf(c0462h2.f1721d ? 1 : 0))).booleanValue();
                } catch (IllegalAccessException | InvocationTargetException unused2) {
                    z2 = false;
                }
                if (!z2) {
                    m559K0(m564R0);
                    return null;
                }
                z3 = true;
            }
            i3++;
            z3 = z3;
        }
        if (!z3) {
            m559K0(m564R0);
            return null;
        }
        if (m562O0(m564R0) && (mo561N0 = mo561N0(m564R0)) != null) {
            return Typeface.create(mo561N0, i);
        }
        return null;
    }

    @Override // p040K2.AbstractC0415l
    /* renamed from: m */
    public final Typeface mo568m(Context context, Resources resources, int i, String str, int i3) {
        if (!m563Q0()) {
            return super.mo568m(context, resources, i, str, i3);
        }
        Object m564R0 = m564R0();
        if (m564R0 == null) {
            return null;
        }
        if (!m560L0(context, m564R0, str, 0, -1, -1, null)) {
            m559K0(m564R0);
            return null;
        }
        if (m562O0(m564R0)) {
            return mo561N0(m564R0);
        }
        return null;
    }
}
