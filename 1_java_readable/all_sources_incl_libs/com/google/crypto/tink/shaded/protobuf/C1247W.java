package com.google.crypto.tink.shaded.protobuf;

import androidx.room.RoomSQLiteQuery;
import com.jarvis.assistant.data.model.GeminiConstants;
import com.sun.jna.Function;
import com.sun.jna.Platform;
import com.sun.jna.win32.DLLCallback;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
import p010C1.AbstractC0087a;
import p040K2.AbstractC0415l;
import p102c1.AbstractC1184d;
import sun.misc.Unsafe;

/* renamed from: com.google.crypto.tink.shaded.protobuf.W */
/* loaded from: classes.dex */
public final class C1247W implements InterfaceC1262f0 {

    /* renamed from: o */
    public static final int[] f4470o = new int[0];

    /* renamed from: p */
    public static final Unsafe f4471p = AbstractC1286r0.m2966m();

    /* renamed from: a */
    public final int[] f4472a;

    /* renamed from: b */
    public final Object[] f4473b;

    /* renamed from: c */
    public final int f4474c;

    /* renamed from: d */
    public final int f4475d;

    /* renamed from: e */
    public final AbstractC1251a f4476e;

    /* renamed from: f */
    public final boolean f4477f;

    /* renamed from: g */
    public final boolean f4478g;

    /* renamed from: h */
    public final int[] f4479h;

    /* renamed from: i */
    public final int f4480i;

    /* renamed from: j */
    public final int f4481j;

    /* renamed from: k */
    public final C1249Y f4482k;

    /* renamed from: l */
    public final AbstractC1237L f4483l;

    /* renamed from: m */
    public final C1270j0 f4484m;

    /* renamed from: n */
    public final C1242Q f4485n;

    public C1247W(int[] iArr, Object[] objArr, int i, int i3, AbstractC1251a abstractC1251a, boolean z2, int[] iArr2, int i4, int i5, C1249Y c1249y, AbstractC1237L abstractC1237L, C1270j0 c1270j0, C1287s c1287s, C1242Q c1242q) {
        this.f4472a = iArr;
        this.f4473b = objArr;
        this.f4474c = i;
        this.f4475d = i3;
        this.f4477f = abstractC1251a instanceof AbstractC1297z;
        this.f4478g = z2;
        this.f4479h = iArr2;
        this.f4480i = i4;
        this.f4481j = i5;
        this.f4482k = c1249y;
        this.f4483l = abstractC1237L;
        this.f4484m = c1270j0;
        this.f4476e = abstractC1251a;
        this.f4485n = c1242q;
    }

    /* renamed from: C */
    public static C1247W m2725C(C1260e0 c1260e0, C1249Y c1249y, AbstractC1237L abstractC1237L, C1270j0 c1270j0, C1287s c1287s, C1242Q c1242q) {
        if (c1260e0 instanceof C1260e0) {
            return m2726D(c1260e0, c1249y, abstractC1237L, c1270j0, c1287s, c1242q);
        }
        c1260e0.getClass();
        throw new ClassCastException();
    }

    /* renamed from: D */
    public static C1247W m2726D(C1260e0 c1260e0, C1249Y c1249y, AbstractC1237L abstractC1237L, C1270j0 c1270j0, C1287s c1287s, C1242Q c1242q) {
        int i;
        int charAt;
        int charAt2;
        int charAt3;
        int i3;
        int i4;
        int i5;
        int[] iArr;
        int i6;
        char charAt4;
        int i7;
        char charAt5;
        int i8;
        char charAt6;
        int i9;
        char charAt7;
        int i10;
        char charAt8;
        int i11;
        char charAt9;
        int i12;
        char charAt10;
        int i13;
        char charAt11;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        Field m2730Q;
        char charAt12;
        int i25;
        int i26;
        int i27;
        Field m2730Q2;
        Field m2730Q3;
        int i28;
        char charAt13;
        int i29;
        char charAt14;
        int i30;
        char charAt15;
        int i31;
        char charAt16;
        int i32 = 0;
        boolean z2 = c1260e0.m2791d() == 2;
        String m2790c = c1260e0.m2790c();
        int length = m2790c.length();
        if (m2790c.charAt(0) >= 55296) {
            int i33 = 1;
            while (true) {
                i = i33 + 1;
                if (m2790c.charAt(i33) < 55296) {
                    break;
                }
                i33 = i;
            }
        } else {
            i = 1;
        }
        int i34 = i + 1;
        int charAt17 = m2790c.charAt(i);
        if (charAt17 >= 55296) {
            int i35 = charAt17 & 8191;
            int i36 = 13;
            while (true) {
                i31 = i34 + 1;
                charAt16 = m2790c.charAt(i34);
                if (charAt16 < 55296) {
                    break;
                }
                i35 |= (charAt16 & 8191) << i36;
                i36 += 13;
                i34 = i31;
            }
            charAt17 = i35 | (charAt16 << i36);
            i34 = i31;
        }
        if (charAt17 == 0) {
            i5 = 0;
            charAt = 0;
            charAt2 = 0;
            i3 = 0;
            charAt3 = 0;
            iArr = f4470o;
            i4 = 0;
        } else {
            int i37 = i34 + 1;
            int charAt18 = m2790c.charAt(i34);
            if (charAt18 >= 55296) {
                int i38 = charAt18 & 8191;
                int i39 = 13;
                while (true) {
                    i13 = i37 + 1;
                    charAt11 = m2790c.charAt(i37);
                    if (charAt11 < 55296) {
                        break;
                    }
                    i38 |= (charAt11 & 8191) << i39;
                    i39 += 13;
                    i37 = i13;
                }
                charAt18 = i38 | (charAt11 << i39);
                i37 = i13;
            }
            int i40 = i37 + 1;
            int charAt19 = m2790c.charAt(i37);
            if (charAt19 >= 55296) {
                int i41 = charAt19 & 8191;
                int i42 = 13;
                while (true) {
                    i12 = i40 + 1;
                    charAt10 = m2790c.charAt(i40);
                    if (charAt10 < 55296) {
                        break;
                    }
                    i41 |= (charAt10 & 8191) << i42;
                    i42 += 13;
                    i40 = i12;
                }
                charAt19 = i41 | (charAt10 << i42);
                i40 = i12;
            }
            int i43 = i40 + 1;
            int charAt20 = m2790c.charAt(i40);
            if (charAt20 >= 55296) {
                int i44 = charAt20 & 8191;
                int i45 = 13;
                while (true) {
                    i11 = i43 + 1;
                    charAt9 = m2790c.charAt(i43);
                    if (charAt9 < 55296) {
                        break;
                    }
                    i44 |= (charAt9 & 8191) << i45;
                    i45 += 13;
                    i43 = i11;
                }
                charAt20 = i44 | (charAt9 << i45);
                i43 = i11;
            }
            int i46 = i43 + 1;
            charAt = m2790c.charAt(i43);
            if (charAt >= 55296) {
                int i47 = charAt & 8191;
                int i48 = 13;
                while (true) {
                    i10 = i46 + 1;
                    charAt8 = m2790c.charAt(i46);
                    if (charAt8 < 55296) {
                        break;
                    }
                    i47 |= (charAt8 & 8191) << i48;
                    i48 += 13;
                    i46 = i10;
                }
                charAt = i47 | (charAt8 << i48);
                i46 = i10;
            }
            int i49 = i46 + 1;
            int charAt21 = m2790c.charAt(i46);
            if (charAt21 >= 55296) {
                int i50 = charAt21 & 8191;
                int i51 = 13;
                while (true) {
                    i9 = i49 + 1;
                    charAt7 = m2790c.charAt(i49);
                    if (charAt7 < 55296) {
                        break;
                    }
                    i50 |= (charAt7 & 8191) << i51;
                    i51 += 13;
                    i49 = i9;
                }
                charAt21 = i50 | (charAt7 << i51);
                i49 = i9;
            }
            int i52 = i49 + 1;
            charAt2 = m2790c.charAt(i49);
            if (charAt2 >= 55296) {
                int i53 = charAt2 & 8191;
                int i54 = 13;
                while (true) {
                    i8 = i52 + 1;
                    charAt6 = m2790c.charAt(i52);
                    if (charAt6 < 55296) {
                        break;
                    }
                    i53 |= (charAt6 & 8191) << i54;
                    i54 += 13;
                    i52 = i8;
                }
                charAt2 = i53 | (charAt6 << i54);
                i52 = i8;
            }
            int i55 = i52 + 1;
            int charAt22 = m2790c.charAt(i52);
            if (charAt22 >= 55296) {
                int i56 = charAt22 & 8191;
                int i57 = 13;
                while (true) {
                    i7 = i55 + 1;
                    charAt5 = m2790c.charAt(i55);
                    if (charAt5 < 55296) {
                        break;
                    }
                    i56 |= (charAt5 & 8191) << i57;
                    i57 += 13;
                    i55 = i7;
                }
                charAt22 = i56 | (charAt5 << i57);
                i55 = i7;
            }
            int i58 = i55 + 1;
            charAt3 = m2790c.charAt(i55);
            if (charAt3 >= 55296) {
                int i59 = charAt3 & 8191;
                int i60 = i58;
                int i61 = 13;
                while (true) {
                    i6 = i60 + 1;
                    charAt4 = m2790c.charAt(i60);
                    if (charAt4 < 55296) {
                        break;
                    }
                    i59 |= (charAt4 & 8191) << i61;
                    i61 += 13;
                    i60 = i6;
                }
                charAt3 = i59 | (charAt4 << i61);
                i58 = i6;
            }
            int[] iArr2 = new int[charAt3 + charAt2 + charAt22];
            i3 = (charAt18 * 2) + charAt19;
            i4 = charAt20;
            i5 = charAt21;
            iArr = iArr2;
            i32 = charAt18;
            i34 = i58;
        }
        Unsafe unsafe = f4471p;
        Object[] m2789b = c1260e0.m2789b();
        Class<?> cls = c1260e0.m2788a().getClass();
        int[] iArr3 = new int[i5 * 3];
        Object[] objArr = new Object[i5 * 2];
        int i62 = charAt2 + charAt3;
        int i63 = i62;
        int i64 = charAt3;
        int i65 = 0;
        int i66 = 0;
        while (i34 < length) {
            int i67 = i34 + 1;
            int charAt23 = m2790c.charAt(i34);
            if (charAt23 >= 55296) {
                int i68 = charAt23 & 8191;
                int i69 = i67;
                int i70 = 13;
                while (true) {
                    i30 = i69 + 1;
                    charAt15 = m2790c.charAt(i69);
                    i14 = length;
                    if (charAt15 < 55296) {
                        break;
                    }
                    i68 |= (charAt15 & 8191) << i70;
                    i70 += 13;
                    i69 = i30;
                    length = i14;
                }
                charAt23 = i68 | (charAt15 << i70);
                i15 = i30;
            } else {
                i14 = length;
                i15 = i67;
            }
            int i71 = i15 + 1;
            int charAt24 = m2790c.charAt(i15);
            if (charAt24 >= 55296) {
                int i72 = charAt24 & 8191;
                int i73 = i71;
                int i74 = 13;
                while (true) {
                    i29 = i73 + 1;
                    charAt14 = m2790c.charAt(i73);
                    i16 = i62;
                    if (charAt14 < 55296) {
                        break;
                    }
                    i72 |= (charAt14 & 8191) << i74;
                    i74 += 13;
                    i73 = i29;
                    i62 = i16;
                }
                charAt24 = i72 | (charAt14 << i74);
                i17 = i29;
            } else {
                i16 = i62;
                i17 = i71;
            }
            int i75 = charAt24 & 255;
            int i76 = charAt3;
            if ((charAt24 & 1024) != 0) {
                iArr[i65] = i66;
                i65++;
            }
            if (i75 >= 51) {
                int i77 = i17 + 1;
                int charAt25 = m2790c.charAt(i17);
                if (charAt25 >= 55296) {
                    int i78 = charAt25 & 8191;
                    int i79 = i77;
                    int i80 = 13;
                    while (true) {
                        i28 = i79 + 1;
                        charAt13 = m2790c.charAt(i79);
                        i18 = charAt;
                        if (charAt13 < 55296) {
                            break;
                        }
                        i78 |= (charAt13 & 8191) << i80;
                        i80 += 13;
                        i79 = i28;
                        charAt = i18;
                    }
                    charAt25 = i78 | (charAt13 << i80);
                    i26 = i28;
                } else {
                    i18 = charAt;
                    i26 = i77;
                }
                int i81 = i75 - 51;
                int i82 = i26;
                if (i81 == 9 || i81 == 17) {
                    i27 = 2;
                    objArr[((i66 / 3) * 2) + 1] = m2789b[i3];
                    i3++;
                } else {
                    if (i81 == 12 && !z2) {
                        objArr[((i66 / 3) * 2) + 1] = m2789b[i3];
                        i3++;
                    }
                    i27 = 2;
                }
                int i83 = charAt25 * i27;
                Object obj = m2789b[i83];
                if (obj instanceof Field) {
                    m2730Q2 = (Field) obj;
                } else {
                    m2730Q2 = m2730Q(cls, (String) obj);
                    m2789b[i83] = m2730Q2;
                }
                int i84 = i3;
                i23 = (int) unsafe.objectFieldOffset(m2730Q2);
                int i85 = i83 + 1;
                Object obj2 = m2789b[i85];
                if (obj2 instanceof Field) {
                    m2730Q3 = (Field) obj2;
                } else {
                    m2730Q3 = m2730Q(cls, (String) obj2);
                    m2789b[i85] = m2730Q3;
                }
                i20 = (int) unsafe.objectFieldOffset(m2730Q3);
                i22 = 0;
                i19 = i4;
                i24 = i84;
                i21 = i82;
            } else {
                i18 = charAt;
                int i86 = i3 + 1;
                Field m2730Q4 = m2730Q(cls, (String) m2789b[i3]);
                i19 = i4;
                if (i75 == 9 || i75 == 17) {
                    objArr[((i66 / 3) * 2) + 1] = m2730Q4.getType();
                } else {
                    if (i75 == 27 || i75 == 49) {
                        i25 = i3 + 2;
                        objArr[((i66 / 3) * 2) + 1] = m2789b[i86];
                    } else if (i75 == 12 || i75 == 30 || i75 == 44) {
                        if (!z2) {
                            i25 = i3 + 2;
                            objArr[((i66 / 3) * 2) + 1] = m2789b[i86];
                        }
                    } else if (i75 == 50) {
                        int i87 = i64 + 1;
                        iArr[i64] = i66;
                        int i88 = (i66 / 3) * 2;
                        int i89 = i3 + 2;
                        objArr[i88] = m2789b[i86];
                        if ((charAt24 & 2048) != 0) {
                            i86 = i3 + 3;
                            objArr[i88 + 1] = m2789b[i89];
                            i64 = i87;
                        } else {
                            i64 = i87;
                            i86 = i89;
                        }
                    }
                    i86 = i25;
                }
                int objectFieldOffset = (int) unsafe.objectFieldOffset(m2730Q4);
                if ((charAt24 & 4096) != 4096 || i75 > 17) {
                    i20 = 1048575;
                    i21 = i17;
                    i22 = 0;
                } else {
                    int i90 = i17 + 1;
                    int charAt26 = m2790c.charAt(i17);
                    if (charAt26 >= 55296) {
                        int i91 = charAt26 & 8191;
                        int i92 = 13;
                        while (true) {
                            i21 = i90 + 1;
                            charAt12 = m2790c.charAt(i90);
                            if (charAt12 < 55296) {
                                break;
                            }
                            i91 |= (charAt12 & 8191) << i92;
                            i92 += 13;
                            i90 = i21;
                        }
                        charAt26 = i91 | (charAt12 << i92);
                    } else {
                        i21 = i90;
                    }
                    int i93 = (charAt26 / 32) + (i32 * 2);
                    Object obj3 = m2789b[i93];
                    if (obj3 instanceof Field) {
                        m2730Q = (Field) obj3;
                    } else {
                        m2730Q = m2730Q(cls, (String) obj3);
                        m2789b[i93] = m2730Q;
                    }
                    i20 = (int) unsafe.objectFieldOffset(m2730Q);
                    i22 = charAt26 % 32;
                }
                if (i75 >= 18 && i75 <= 49) {
                    iArr[i63] = objectFieldOffset;
                    i63++;
                }
                int i94 = i86;
                i23 = objectFieldOffset;
                i24 = i94;
            }
            int i95 = i66 + 1;
            iArr3[i66] = charAt23;
            int i96 = i66 + 2;
            String str = m2790c;
            iArr3[i95] = ((charAt24 & 512) != 0 ? 536870912 : 0) | ((charAt24 & Function.MAX_NARGS) != 0 ? 268435456 : 0) | (i75 << 20) | i23;
            i66 += 3;
            iArr3[i96] = (i22 << 20) | i20;
            i3 = i24;
            charAt3 = i76;
            m2790c = str;
            i4 = i19;
            length = i14;
            i62 = i16;
            i34 = i21;
            charAt = i18;
        }
        return new C1247W(iArr3, objArr, i4, charAt, c1260e0.m2788a(), z2, iArr, charAt3, i62, c1249y, abstractC1237L, c1270j0, c1287s, c1242q);
    }

    /* renamed from: E */
    public static long m2727E(int i) {
        return i & 1048575;
    }

    /* renamed from: F */
    public static int m2728F(long j, Object obj) {
        return ((Integer) AbstractC1286r0.f4562c.m2948i(j, obj)).intValue();
    }

    /* renamed from: G */
    public static long m2729G(long j, Object obj) {
        return ((Long) AbstractC1286r0.f4562c.m2948i(j, obj)).longValue();
    }

    /* renamed from: Q */
    public static Field m2730Q(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            StringBuilder m246s = AbstractC0087a.m246s("Field ", str, " for ");
            m246s.append(cls.getName());
            m246s.append(" not found. Known fields are ");
            m246s.append(Arrays.toString(declaredFields));
            throw new RuntimeException(m246s.toString());
        }
    }

    /* renamed from: W */
    public static int m2731W(int i) {
        return (i & 267386880) >>> 20;
    }

    /* renamed from: Z */
    public static void m2732Z(int i, Object obj, C1240O c1240o) {
        if (!(obj instanceof String)) {
            c1240o.m2696b(i, (AbstractC1269j) obj);
            return;
        }
        String str = (String) obj;
        C1277n c1277n = (C1277n) c1240o.f4464a;
        c1277n.m2930y0(i, 2);
        int i3 = c1277n.f4554d;
        try {
            int m2918o0 = C1277n.m2918o0(str.length() * 3);
            int m2918o02 = C1277n.m2918o0(str.length());
            byte[] bArr = c1277n.f4552b;
            int i4 = c1277n.f4553c;
            if (m2918o02 == m2918o0) {
                int i5 = i3 + m2918o02;
                c1277n.f4554d = i5;
                int mo999X = AbstractC1292u0.f4575a.mo999X(str, bArr, i5, i4 - i5);
                c1277n.f4554d = i3;
                c1277n.m2931z0((mo999X - i3) - m2918o02);
                c1277n.f4554d = mo999X;
            } else {
                c1277n.m2931z0(AbstractC1292u0.m2979b(str));
                int i6 = c1277n.f4554d;
                c1277n.f4554d = AbstractC1292u0.f4575a.mo999X(str, bArr, i6, i4 - i6);
            }
        } catch (C1290t0 e) {
            c1277n.f4554d = i3;
            C1277n.f4549e.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e);
            byte[] bytes = str.getBytes(AbstractC1229D.f4444a);
            try {
                c1277n.m2931z0(bytes.length);
                c1277n.m2924s0(0, bytes.length, bytes);
            } catch (IndexOutOfBoundsException e3) {
                throw new C1279o(e3);
            }
        } catch (IndexOutOfBoundsException e4) {
            throw new C1279o(e4);
        }
    }

    /* renamed from: l */
    public static void m2733l(Object obj) {
        if (m2734t(obj)) {
            return;
        }
        throw new IllegalArgumentException("Mutating immutable message: " + obj);
    }

    /* renamed from: t */
    public static boolean m2734t(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof AbstractC1297z) {
            return ((AbstractC1297z) obj).m3001p();
        }
        return true;
    }

    /* renamed from: v */
    public static List m2735v(AbstractC1297z abstractC1297z, long j) {
        return (List) AbstractC1286r0.f4562c.m2948i(j, abstractC1297z);
    }

    /* renamed from: A */
    public final Object m2736A(int i, Object obj) {
        InterfaceC1262f0 m2768p = m2768p(i);
        long m2752X = m2752X(i) & 1048575;
        if (!m2771s(i, obj)) {
            return m2768p.mo2761h();
        }
        Object object = f4471p.getObject(obj, m2752X);
        if (m2734t(object)) {
            return object;
        }
        Object mo2761h = m2768p.mo2761h();
        if (object != null) {
            m2768p.mo2757d(mo2761h, object);
        }
        return mo2761h;
    }

    /* renamed from: B */
    public final Object m2737B(int i, int i3, Object obj) {
        InterfaceC1262f0 m2768p = m2768p(i3);
        if (!m2772u(i, i3, obj)) {
            return m2768p.mo2761h();
        }
        Object object = f4471p.getObject(obj, m2752X(i3) & 1048575);
        if (m2734t(object)) {
            return object;
        }
        Object mo2761h = m2768p.mo2761h();
        if (object != null) {
            m2768p.mo2757d(mo2761h, object);
        }
        return mo2761h;
    }

    /* renamed from: H */
    public final void m2738H(int i, long j, Object obj) {
        Unsafe unsafe = f4471p;
        Object m2767o = m2767o(i);
        Object object = unsafe.getObject(obj, j);
        this.f4485n.getClass();
        if (C1242Q.m2717c(object)) {
            C1241P m2719e = C1242Q.m2719e();
            C1242Q.m2718d(m2719e, object);
            unsafe.putObject(obj, j, m2719e);
        }
        C1242Q.m2715a(m2767o);
        throw null;
    }

    /* renamed from: I */
    public final int m2739I(Object obj, byte[] bArr, int i, int i3, int i4, int i5, int i6, int i7, int i8, long j, int i9, C1257d c1257d) {
        Unsafe unsafe = f4471p;
        long j3 = this.f4472a[i9 + 2] & 1048575;
        switch (i8) {
            case 51:
                if (i6 == 1) {
                    unsafe.putObject(obj, j, Double.valueOf(AbstractC0415l.m981r(i, bArr)));
                    int i10 = i + 8;
                    unsafe.putInt(obj, j3, i5);
                    return i10;
                }
                break;
            case 52:
                if (i6 == 5) {
                    unsafe.putObject(obj, j, Float.valueOf(AbstractC0415l.m989x(i, bArr)));
                    int i11 = i + 4;
                    unsafe.putInt(obj, j3, i5);
                    return i11;
                }
                break;
            case 53:
            case 54:
                if (i6 == 0) {
                    int m953V = AbstractC0415l.m953V(bArr, i, c1257d);
                    unsafe.putObject(obj, j, Long.valueOf(c1257d.f4498b));
                    unsafe.putInt(obj, j3, i5);
                    return m953V;
                }
                break;
            case 55:
            case 62:
                if (i6 == 0) {
                    int m951T = AbstractC0415l.m951T(bArr, i, c1257d);
                    unsafe.putObject(obj, j, Integer.valueOf(c1257d.f4497a));
                    unsafe.putInt(obj, j3, i5);
                    return m951T;
                }
                break;
            case 56:
            case 65:
                if (i6 == 1) {
                    unsafe.putObject(obj, j, Long.valueOf(AbstractC0415l.m987v(i, bArr)));
                    int i12 = i + 8;
                    unsafe.putInt(obj, j3, i5);
                    return i12;
                }
                break;
            case 57:
            case Function.THROW_LAST_ERROR /* 64 */:
                if (i6 == 5) {
                    unsafe.putObject(obj, j, Integer.valueOf(AbstractC0415l.m984t(i, bArr)));
                    int i13 = i + 4;
                    unsafe.putInt(obj, j3, i5);
                    return i13;
                }
                break;
            case 58:
                if (i6 == 0) {
                    int m953V2 = AbstractC0415l.m953V(bArr, i, c1257d);
                    unsafe.putObject(obj, j, Boolean.valueOf(c1257d.f4498b != 0));
                    unsafe.putInt(obj, j3, i5);
                    return m953V2;
                }
                break;
            case 59:
                if (i6 == 2) {
                    int m951T2 = AbstractC0415l.m951T(bArr, i, c1257d);
                    int i14 = c1257d.f4497a;
                    if (i14 == 0) {
                        unsafe.putObject(obj, j, GeminiConstants.RELEASE_API_KEY);
                    } else {
                        if ((i7 & 536870912) != 0 && !AbstractC1292u0.m2982e(m951T2, m951T2 + i14, bArr)) {
                            throw C1231F.m2677b();
                        }
                        unsafe.putObject(obj, j, new String(bArr, m951T2, i14, AbstractC1229D.f4444a));
                        m951T2 += i14;
                    }
                    unsafe.putInt(obj, j3, i5);
                    return m951T2;
                }
                break;
            case 60:
                if (i6 == 2) {
                    Object m2737B = m2737B(i5, i9, obj);
                    int m979p0 = AbstractC0415l.m979p0(m2737B, m2768p(i9), bArr, i, i3, c1257d);
                    m2751V(i5, i9, obj, m2737B);
                    return m979p0;
                }
                break;
            case 61:
                if (i6 == 2) {
                    int m978p = AbstractC0415l.m978p(bArr, i, c1257d);
                    unsafe.putObject(obj, j, c1257d.f4499c);
                    unsafe.putInt(obj, j3, i5);
                    return m978p;
                }
                break;
            case 63:
                if (i6 == 0) {
                    int m951T3 = AbstractC0415l.m951T(bArr, i, c1257d);
                    int i15 = c1257d.f4497a;
                    m2766n(i9);
                    unsafe.putObject(obj, j, Integer.valueOf(i15));
                    unsafe.putInt(obj, j3, i5);
                    return m951T3;
                }
                break;
            case 66:
                if (i6 == 0) {
                    int m951T4 = AbstractC0415l.m951T(bArr, i, c1257d);
                    unsafe.putObject(obj, j, Integer.valueOf(AbstractC1184d.m2514d(c1257d.f4497a)));
                    unsafe.putInt(obj, j3, i5);
                    return m951T4;
                }
                break;
            case 67:
                if (i6 == 0) {
                    int m953V3 = AbstractC0415l.m953V(bArr, i, c1257d);
                    unsafe.putObject(obj, j, Long.valueOf(AbstractC1184d.m2515e(c1257d.f4498b)));
                    unsafe.putInt(obj, j3, i5);
                    return m953V3;
                }
                break;
            case 68:
                if (i6 == 3) {
                    Object m2737B2 = m2737B(i5, i9, obj);
                    int m977o0 = AbstractC0415l.m977o0(m2737B2, m2768p(i9), bArr, i, i3, (i4 & (-8)) | 4, c1257d);
                    m2751V(i5, i9, obj, m2737B2);
                    return m977o0;
                }
                break;
        }
        return i;
    }

    /* renamed from: J */
    public final int m2740J(Object obj, byte[] bArr, int i, int i3, int i4, C1257d c1257d) {
        Unsafe unsafe;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int m953V;
        int i24;
        int i25;
        C1247W c1247w = this;
        byte[] bArr2 = bArr;
        int i26 = i3;
        int i27 = i4;
        C1257d c1257d2 = c1257d;
        m2733l(obj);
        Unsafe unsafe2 = f4471p;
        int i28 = i;
        int i29 = -1;
        int i30 = 0;
        int i31 = 0;
        int i32 = 0;
        int i33 = 1048575;
        while (true) {
            if (i28 < i26) {
                int i34 = i28 + 1;
                byte b3 = bArr2[i28];
                if (b3 < 0) {
                    i7 = AbstractC0415l.m950S(b3, bArr2, i34, c1257d2);
                    i6 = c1257d2.f4497a;
                } else {
                    i6 = b3;
                    i7 = i34;
                }
                int i35 = i6 >>> 3;
                int i36 = i6 & 7;
                int i37 = c1247w.f4475d;
                int i38 = i7;
                int i39 = c1247w.f4474c;
                int i40 = i6;
                if (i35 > i29) {
                    i10 = (i35 < i39 || i35 > i37) ? -1 : c1247w.m2749T(i35, i30 / 3);
                    i11 = -1;
                    i8 = 0;
                } else {
                    if (i35 < i39 || i35 > i37) {
                        i8 = 0;
                        i9 = -1;
                    } else {
                        i8 = 0;
                        i9 = c1247w.m2749T(i35, 0);
                    }
                    i10 = i9;
                    i11 = -1;
                }
                if (i10 == i11) {
                    i12 = i33;
                    i13 = i35;
                    i14 = i8;
                    unsafe = unsafe2;
                    i5 = i27;
                    i15 = i38;
                    i16 = i40;
                    i17 = i32;
                } else {
                    int[] iArr = c1247w.f4472a;
                    int i41 = iArr[i10 + 1];
                    int m2731W = m2731W(i41);
                    long j = i41 & 1048575;
                    if (m2731W <= 17) {
                        int i42 = iArr[i10 + 2];
                        int i43 = 1 << (i42 >>> 20);
                        int i44 = i42 & 1048575;
                        if (i44 != i33) {
                            if (i33 != 1048575) {
                                unsafe2.putInt(obj, i33, i32);
                            }
                            i19 = i44;
                            i18 = unsafe2.getInt(obj, i44);
                        } else {
                            i18 = i32;
                            i19 = i33;
                        }
                        switch (m2731W) {
                            case 0:
                                i13 = i35;
                                i20 = i38;
                                i21 = i40;
                                i22 = i19;
                                i23 = i10;
                                if (i36 == 1) {
                                    AbstractC1286r0.m2971r(obj, j, AbstractC0415l.m981r(i20, bArr2));
                                    i28 = i20 + 8;
                                    i32 = i18 | i43;
                                    i26 = i3;
                                    i30 = i23;
                                    i29 = i13;
                                    i31 = i21;
                                    i33 = i22;
                                    i27 = i4;
                                    break;
                                } else {
                                    i15 = i20;
                                    unsafe = unsafe2;
                                    i14 = i23;
                                    i16 = i21;
                                    i12 = i22;
                                    i5 = i4;
                                    i17 = i18;
                                    break;
                                }
                            case 1:
                                i13 = i35;
                                i20 = i38;
                                i21 = i40;
                                i22 = i19;
                                i23 = i10;
                                if (i36 == 5) {
                                    AbstractC1286r0.m2972s(obj, j, AbstractC0415l.m989x(i20, bArr2));
                                    i28 = i20 + 4;
                                    i32 = i18 | i43;
                                    i26 = i3;
                                    i30 = i23;
                                    i29 = i13;
                                    i31 = i21;
                                    i33 = i22;
                                    i27 = i4;
                                    break;
                                } else {
                                    i15 = i20;
                                    unsafe = unsafe2;
                                    i14 = i23;
                                    i16 = i21;
                                    i12 = i22;
                                    i5 = i4;
                                    i17 = i18;
                                    break;
                                }
                            case 2:
                            case 3:
                                i13 = i35;
                                i20 = i38;
                                i21 = i40;
                                i22 = i19;
                                i23 = i10;
                                if (i36 == 0) {
                                    m953V = AbstractC0415l.m953V(bArr2, i20, c1257d2);
                                    unsafe2.putLong(obj, j, c1257d2.f4498b);
                                    i32 = i18 | i43;
                                    i26 = i3;
                                    i28 = m953V;
                                    i30 = i23;
                                    i29 = i13;
                                    i31 = i21;
                                    i33 = i22;
                                    i27 = i4;
                                    break;
                                } else {
                                    i15 = i20;
                                    unsafe = unsafe2;
                                    i14 = i23;
                                    i16 = i21;
                                    i12 = i22;
                                    i5 = i4;
                                    i17 = i18;
                                    break;
                                }
                            case 4:
                            case Platform.NETBSD /* 11 */:
                                i13 = i35;
                                i20 = i38;
                                i21 = i40;
                                i22 = i19;
                                i23 = i10;
                                if (i36 == 0) {
                                    i28 = AbstractC0415l.m951T(bArr2, i20, c1257d2);
                                    unsafe2.putInt(obj, j, c1257d2.f4497a);
                                    i32 = i18 | i43;
                                    i26 = i3;
                                    i30 = i23;
                                    i29 = i13;
                                    i31 = i21;
                                    i33 = i22;
                                    i27 = i4;
                                    break;
                                } else {
                                    i15 = i20;
                                    unsafe = unsafe2;
                                    i14 = i23;
                                    i16 = i21;
                                    i12 = i22;
                                    i5 = i4;
                                    i17 = i18;
                                    break;
                                }
                            case 5:
                            case 14:
                                i13 = i35;
                                i24 = i38;
                                i21 = i40;
                                i22 = i19;
                                i23 = i10;
                                if (i36 == 1) {
                                    unsafe2.putLong(obj, j, AbstractC0415l.m987v(i24, bArr2));
                                    i28 = i24 + 8;
                                    i32 = i18 | i43;
                                    i26 = i3;
                                    i30 = i23;
                                    i29 = i13;
                                    i31 = i21;
                                    i33 = i22;
                                    i27 = i4;
                                    break;
                                } else {
                                    i20 = i24;
                                    i15 = i20;
                                    unsafe = unsafe2;
                                    i14 = i23;
                                    i16 = i21;
                                    i12 = i22;
                                    i5 = i4;
                                    i17 = i18;
                                    break;
                                }
                            case 6:
                            case 13:
                                i13 = i35;
                                i24 = i38;
                                i21 = i40;
                                i22 = i19;
                                i23 = i10;
                                if (i36 == 5) {
                                    unsafe2.putInt(obj, j, AbstractC0415l.m984t(i24, bArr2));
                                    i28 = i24 + 4;
                                    i32 = i18 | i43;
                                    i26 = i3;
                                    i30 = i23;
                                    i29 = i13;
                                    i31 = i21;
                                    i33 = i22;
                                    i27 = i4;
                                    break;
                                } else {
                                    i20 = i24;
                                    i15 = i20;
                                    unsafe = unsafe2;
                                    i14 = i23;
                                    i16 = i21;
                                    i12 = i22;
                                    i5 = i4;
                                    i17 = i18;
                                    break;
                                }
                            case Platform.AIX /* 7 */:
                                i13 = i35;
                                i24 = i38;
                                i21 = i40;
                                i22 = i19;
                                i23 = i10;
                                if (i36 == 0) {
                                    int m953V2 = AbstractC0415l.m953V(bArr2, i24, c1257d2);
                                    AbstractC1286r0.m2967n(obj, j, c1257d2.f4498b != 0);
                                    i32 = i18 | i43;
                                    i26 = i3;
                                    i28 = m953V2;
                                    i30 = i23;
                                    i29 = i13;
                                    i31 = i21;
                                    i33 = i22;
                                    i27 = i4;
                                    break;
                                } else {
                                    i20 = i24;
                                    i15 = i20;
                                    unsafe = unsafe2;
                                    i14 = i23;
                                    i16 = i21;
                                    i12 = i22;
                                    i5 = i4;
                                    i17 = i18;
                                    break;
                                }
                            case Platform.ANDROID /* 8 */:
                                i13 = i35;
                                i24 = i38;
                                i21 = i40;
                                i22 = i19;
                                i23 = i10;
                                if (i36 == 2) {
                                    i28 = (i41 & 536870912) == 0 ? AbstractC0415l.m945M(bArr2, i24, c1257d2) : AbstractC0415l.m948P(bArr2, i24, c1257d2);
                                    unsafe2.putObject(obj, j, c1257d2.f4499c);
                                    i32 = i18 | i43;
                                    i26 = i3;
                                    i30 = i23;
                                    i29 = i13;
                                    i31 = i21;
                                    i33 = i22;
                                    i27 = i4;
                                    break;
                                } else {
                                    i20 = i24;
                                    i15 = i20;
                                    unsafe = unsafe2;
                                    i14 = i23;
                                    i16 = i21;
                                    i12 = i22;
                                    i5 = i4;
                                    i17 = i18;
                                    break;
                                }
                            case Platform.GNU /* 9 */:
                                i13 = i35;
                                i24 = i38;
                                i21 = i40;
                                i22 = i19;
                                i23 = i10;
                                if (i36 == 2) {
                                    Object m2736A = c1247w.m2736A(i23, obj);
                                    i28 = AbstractC0415l.m979p0(m2736A, c1247w.m2768p(i23), bArr, i24, i3, c1257d);
                                    c1247w.m2750U(obj, i23, m2736A);
                                    i32 = i18 | i43;
                                    i26 = i3;
                                    i30 = i23;
                                    i29 = i13;
                                    i31 = i21;
                                    i33 = i22;
                                    i27 = i4;
                                    break;
                                } else {
                                    i20 = i24;
                                    i15 = i20;
                                    unsafe = unsafe2;
                                    i14 = i23;
                                    i16 = i21;
                                    i12 = i22;
                                    i5 = i4;
                                    i17 = i18;
                                    break;
                                }
                            case 10:
                                i13 = i35;
                                i24 = i38;
                                i21 = i40;
                                i22 = i19;
                                i23 = i10;
                                if (i36 == 2) {
                                    i28 = AbstractC0415l.m978p(bArr2, i24, c1257d2);
                                    unsafe2.putObject(obj, j, c1257d2.f4499c);
                                    i32 = i18 | i43;
                                    i26 = i3;
                                    i30 = i23;
                                    i29 = i13;
                                    i31 = i21;
                                    i33 = i22;
                                    i27 = i4;
                                    break;
                                } else {
                                    i20 = i24;
                                    i15 = i20;
                                    unsafe = unsafe2;
                                    i14 = i23;
                                    i16 = i21;
                                    i12 = i22;
                                    i5 = i4;
                                    i17 = i18;
                                    break;
                                }
                            case 12:
                                i13 = i35;
                                i24 = i38;
                                i21 = i40;
                                i22 = i19;
                                i23 = i10;
                                if (i36 == 0) {
                                    i28 = AbstractC0415l.m951T(bArr2, i24, c1257d2);
                                    int i45 = c1257d2.f4497a;
                                    c1247w.m2766n(i23);
                                    unsafe2.putInt(obj, j, i45);
                                    i32 = i18 | i43;
                                    i26 = i3;
                                    i30 = i23;
                                    i29 = i13;
                                    i31 = i21;
                                    i33 = i22;
                                    i27 = i4;
                                    break;
                                } else {
                                    i20 = i24;
                                    i15 = i20;
                                    unsafe = unsafe2;
                                    i14 = i23;
                                    i16 = i21;
                                    i12 = i22;
                                    i5 = i4;
                                    i17 = i18;
                                    break;
                                }
                            case RoomSQLiteQuery.POOL_LIMIT /* 15 */:
                                i13 = i35;
                                i24 = i38;
                                i21 = i40;
                                i22 = i19;
                                i23 = i10;
                                if (i36 == 0) {
                                    i28 = AbstractC0415l.m951T(bArr2, i24, c1257d2);
                                    unsafe2.putInt(obj, j, AbstractC1184d.m2514d(c1257d2.f4497a));
                                    i32 = i18 | i43;
                                    i26 = i3;
                                    i30 = i23;
                                    i29 = i13;
                                    i31 = i21;
                                    i33 = i22;
                                    i27 = i4;
                                    break;
                                } else {
                                    i20 = i24;
                                    i15 = i20;
                                    unsafe = unsafe2;
                                    i14 = i23;
                                    i16 = i21;
                                    i12 = i22;
                                    i5 = i4;
                                    i17 = i18;
                                    break;
                                }
                            case DLLCallback.DLL_FPTRS /* 16 */:
                                i13 = i35;
                                i24 = i38;
                                i21 = i40;
                                i22 = i19;
                                i23 = i10;
                                if (i36 == 0) {
                                    m953V = AbstractC0415l.m953V(bArr2, i24, c1257d2);
                                    unsafe2.putLong(obj, j, AbstractC1184d.m2515e(c1257d2.f4498b));
                                    i32 = i18 | i43;
                                    i26 = i3;
                                    i28 = m953V;
                                    i30 = i23;
                                    i29 = i13;
                                    i31 = i21;
                                    i33 = i22;
                                    i27 = i4;
                                    break;
                                } else {
                                    i20 = i24;
                                    i15 = i20;
                                    unsafe = unsafe2;
                                    i14 = i23;
                                    i16 = i21;
                                    i12 = i22;
                                    i5 = i4;
                                    i17 = i18;
                                    break;
                                }
                            case 17:
                                if (i36 == 3) {
                                    Object m2736A2 = c1247w.m2736A(i10, obj);
                                    i22 = i19;
                                    i21 = i40;
                                    i23 = i10;
                                    i13 = i35;
                                    i28 = AbstractC0415l.m977o0(m2736A2, c1247w.m2768p(i10), bArr, i38, i3, (i35 << 3) | 4, c1257d);
                                    c1247w.m2750U(obj, i23, m2736A2);
                                    i32 = i18 | i43;
                                    i26 = i3;
                                    i30 = i23;
                                    i29 = i13;
                                    i31 = i21;
                                    i33 = i22;
                                    i27 = i4;
                                    break;
                                } else {
                                    i13 = i35;
                                    i24 = i38;
                                    i21 = i40;
                                    i22 = i19;
                                    i23 = i10;
                                    i20 = i24;
                                    i15 = i20;
                                    unsafe = unsafe2;
                                    i14 = i23;
                                    i16 = i21;
                                    i12 = i22;
                                    i5 = i4;
                                    i17 = i18;
                                    break;
                                }
                            default:
                                i13 = i35;
                                i20 = i38;
                                i21 = i40;
                                i22 = i19;
                                i23 = i10;
                                i15 = i20;
                                unsafe = unsafe2;
                                i14 = i23;
                                i16 = i21;
                                i12 = i22;
                                i5 = i4;
                                i17 = i18;
                                break;
                        }
                    } else {
                        i13 = i35;
                        int i46 = i10;
                        if (m2731W != 27) {
                            i17 = i32;
                            i12 = i33;
                            if (m2731W <= 49) {
                                unsafe = unsafe2;
                                i14 = i46;
                                i28 = m2742L(obj, bArr, i38, i3, i40, i36, i46, i41, m2731W, j, c1257d);
                                if (i28 != i38) {
                                    c1247w = this;
                                    bArr2 = bArr;
                                    i26 = i3;
                                    i27 = i4;
                                    c1257d2 = c1257d;
                                    i29 = i13;
                                    i31 = i40;
                                    i32 = i17;
                                    i33 = i12;
                                    unsafe2 = unsafe;
                                    i30 = i14;
                                } else {
                                    i5 = i4;
                                    i15 = i28;
                                }
                            } else {
                                i25 = i38;
                                unsafe = unsafe2;
                                i14 = i46;
                                if (m2731W != 50) {
                                    i28 = m2739I(obj, bArr, i25, i3, i40, i13, i36, i41, m2731W, j, i14, c1257d);
                                    if (i28 != i25) {
                                        c1247w = this;
                                        bArr2 = bArr;
                                        i26 = i3;
                                        i27 = i4;
                                        c1257d2 = c1257d;
                                        i30 = i14;
                                        i29 = i13;
                                        i31 = i40;
                                        i32 = i17;
                                        i33 = i12;
                                        unsafe2 = unsafe;
                                    } else {
                                        i5 = i4;
                                        i15 = i28;
                                        i14 = i14;
                                    }
                                } else if (i36 == 2) {
                                    m2738H(i14, j, obj);
                                    throw null;
                                }
                            }
                            i16 = i40;
                        } else if (i36 == 2) {
                            AbstractC1253b abstractC1253b = (AbstractC1253b) ((InterfaceC1228C) unsafe2.getObject(obj, j));
                            boolean m2783g = abstractC1253b.m2783g();
                            InterfaceC1228C interfaceC1228C = abstractC1253b;
                            if (!m2783g) {
                                int size = abstractC1253b.size();
                                InterfaceC1228C mo2673c = abstractC1253b.mo2673c(size == 0 ? 10 : size * 2);
                                unsafe2.putObject(obj, j, mo2673c);
                                interfaceC1228C = mo2673c;
                            }
                            i28 = AbstractC0415l.m926A(c1247w.m2768p(i46), i40, bArr, i38, i3, interfaceC1228C, c1257d);
                            i26 = i3;
                            i30 = i46;
                            i29 = i13;
                            i31 = i40;
                            i32 = i32;
                            i33 = i33;
                            i27 = i4;
                        } else {
                            i17 = i32;
                            i12 = i33;
                            i25 = i38;
                            unsafe = unsafe2;
                            i14 = i46;
                        }
                        i5 = i4;
                        i15 = i25;
                        i16 = i40;
                    }
                }
                if (i16 != i5 || i5 == 0) {
                    AbstractC1297z abstractC1297z = (AbstractC1297z) obj;
                    C1268i0 c1268i0 = abstractC1297z.unknownFields;
                    if (c1268i0 == C1268i0.f4518f) {
                        c1268i0 = C1268i0.m2843c();
                        abstractC1297z.unknownFields = c1268i0;
                    }
                    i28 = AbstractC0415l.m949Q(i16, bArr, i15, i3, c1268i0, c1257d);
                    c1247w = this;
                    bArr2 = bArr;
                    i26 = i3;
                    c1257d2 = c1257d;
                    i27 = i5;
                    i31 = i16;
                    i29 = i13;
                    i32 = i17;
                    i33 = i12;
                    unsafe2 = unsafe;
                    i30 = i14;
                } else {
                    i28 = i15;
                    i31 = i16;
                    i32 = i17;
                    i33 = i12;
                }
            } else {
                unsafe = unsafe2;
                i5 = i27;
            }
        }
        if (i33 != 1048575) {
            unsafe.putInt(obj, i33, i32);
        }
        for (int i47 = this.f4480i; i47 < this.f4481j; i47++) {
            m2765m(obj, this.f4479h[i47], null);
        }
        if (i5 == 0) {
            if (i28 != i3) {
                throw C1231F.m2681f();
            }
        } else if (i28 > i3 || i31 != i5) {
            throw C1231F.m2681f();
        }
        return i28;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:25:0x009c. Please report as an issue. */
    /* renamed from: K */
    public final void m2741K(Object obj, byte[] bArr, int i, int i3, C1257d c1257d) {
        int i4;
        int i5;
        int m2749T;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        Unsafe unsafe;
        int i11;
        int i12;
        int i13;
        int i14;
        int m953V;
        int i15;
        C1247W c1247w = this;
        byte[] bArr2 = bArr;
        int i16 = i3;
        C1257d c1257d2 = c1257d;
        m2733l(obj);
        Unsafe unsafe2 = f4471p;
        int i17 = 0;
        int i18 = i;
        int i19 = 0;
        int i20 = 0;
        int i21 = -1;
        int i22 = 1048575;
        while (i18 < i16) {
            int i23 = i18 + 1;
            byte b3 = bArr2[i18];
            if (b3 < 0) {
                i5 = AbstractC0415l.m950S(b3, bArr2, i23, c1257d2);
                i4 = c1257d2.f4497a;
            } else {
                i4 = b3;
                i5 = i23;
            }
            int i24 = i4 >>> 3;
            int i25 = i4 & 7;
            int i26 = c1247w.f4475d;
            int i27 = c1247w.f4474c;
            if (i24 > i21) {
                int i28 = i19 / 3;
                if (i24 >= i27 && i24 <= i26) {
                    m2749T = c1247w.m2749T(i24, i28);
                }
                m2749T = -1;
            } else {
                if (i24 >= i27 && i24 <= i26) {
                    m2749T = c1247w.m2749T(i24, i17);
                }
                m2749T = -1;
            }
            int i29 = m2749T;
            if (i29 == -1) {
                i6 = i24;
                i7 = i5;
                i8 = i20;
                i9 = i17;
                i10 = i9;
                unsafe = unsafe2;
            } else {
                int[] iArr = c1247w.f4472a;
                int i30 = iArr[i29 + 1];
                int m2731W = m2731W(i30);
                i6 = i24;
                int i31 = i5;
                long j = i30 & 1048575;
                if (m2731W <= 17) {
                    int i32 = iArr[i29 + 2];
                    int i33 = 1 << (i32 >>> 20);
                    int i34 = i32 & 1048575;
                    if (i34 != i22) {
                        if (i22 != 1048575) {
                            unsafe2.putInt(obj, i22, i20);
                        }
                        if (i34 != 1048575) {
                            i20 = unsafe2.getInt(obj, i34);
                        }
                        i13 = i34;
                    } else {
                        i13 = i22;
                    }
                    int i35 = i20;
                    switch (m2731W) {
                        case 0:
                            i14 = i31;
                            if (i25 != 1) {
                                i8 = i35;
                                i22 = i13;
                                i10 = i29;
                                unsafe = unsafe2;
                                i7 = i14;
                                i9 = 0;
                                break;
                            } else {
                                AbstractC1286r0.m2971r(obj, j, AbstractC0415l.m981r(i14, bArr2));
                                i18 = i14 + 8;
                                i20 = i35 | i33;
                                i16 = i3;
                                i22 = i13;
                                i19 = i29;
                                i21 = i6;
                                i17 = 0;
                                break;
                            }
                        case 1:
                            i14 = i31;
                            if (i25 != 5) {
                                i8 = i35;
                                i22 = i13;
                                i10 = i29;
                                unsafe = unsafe2;
                                i7 = i14;
                                i9 = 0;
                                break;
                            } else {
                                AbstractC1286r0.m2972s(obj, j, AbstractC0415l.m989x(i14, bArr2));
                                i18 = i14 + 4;
                                i20 = i35 | i33;
                                i16 = i3;
                                i22 = i13;
                                i19 = i29;
                                i21 = i6;
                                i17 = 0;
                                break;
                            }
                        case 2:
                        case 3:
                            i14 = i31;
                            if (i25 != 0) {
                                i8 = i35;
                                i22 = i13;
                                i10 = i29;
                                unsafe = unsafe2;
                                i7 = i14;
                                i9 = 0;
                                break;
                            } else {
                                m953V = AbstractC0415l.m953V(bArr2, i14, c1257d2);
                                unsafe2.putLong(obj, j, c1257d2.f4498b);
                                i20 = i35 | i33;
                                i22 = i13;
                                i19 = i29;
                                i18 = m953V;
                                i21 = i6;
                                i17 = 0;
                                i16 = i3;
                                break;
                            }
                        case 4:
                        case Platform.NETBSD /* 11 */:
                            i14 = i31;
                            if (i25 != 0) {
                                i8 = i35;
                                i22 = i13;
                                i10 = i29;
                                unsafe = unsafe2;
                                i7 = i14;
                                i9 = 0;
                                break;
                            } else {
                                i18 = AbstractC0415l.m951T(bArr2, i14, c1257d2);
                                unsafe2.putInt(obj, j, c1257d2.f4497a);
                                i20 = i35 | i33;
                                i16 = i3;
                                i22 = i13;
                                i19 = i29;
                                i21 = i6;
                                i17 = 0;
                                break;
                            }
                        case 5:
                        case 14:
                            i15 = i31;
                            if (i25 != 1) {
                                i14 = i15;
                                i8 = i35;
                                i22 = i13;
                                i10 = i29;
                                unsafe = unsafe2;
                                i7 = i14;
                                i9 = 0;
                                break;
                            } else {
                                i14 = i15;
                                unsafe2.putLong(obj, j, AbstractC0415l.m987v(i15, bArr2));
                                i18 = i14 + 8;
                                i20 = i35 | i33;
                                i16 = i3;
                                i22 = i13;
                                i19 = i29;
                                i21 = i6;
                                i17 = 0;
                                break;
                            }
                        case 6:
                        case 13:
                            i15 = i31;
                            if (i25 != 5) {
                                i14 = i15;
                                i8 = i35;
                                i22 = i13;
                                i10 = i29;
                                unsafe = unsafe2;
                                i7 = i14;
                                i9 = 0;
                                break;
                            } else {
                                unsafe2.putInt(obj, j, AbstractC0415l.m984t(i15, bArr2));
                                i18 = i15 + 4;
                                i20 = i35 | i33;
                                i16 = i3;
                                i22 = i13;
                                i19 = i29;
                                i21 = i6;
                                i17 = 0;
                                break;
                            }
                        case Platform.AIX /* 7 */:
                            i15 = i31;
                            if (i25 != 0) {
                                i14 = i15;
                                i8 = i35;
                                i22 = i13;
                                i10 = i29;
                                unsafe = unsafe2;
                                i7 = i14;
                                i9 = 0;
                                break;
                            } else {
                                i18 = AbstractC0415l.m953V(bArr2, i15, c1257d2);
                                AbstractC1286r0.m2967n(obj, j, c1257d2.f4498b != 0);
                                i20 = i35 | i33;
                                i16 = i3;
                                i22 = i13;
                                i19 = i29;
                                i21 = i6;
                                i17 = 0;
                                break;
                            }
                        case Platform.ANDROID /* 8 */:
                            i15 = i31;
                            if (i25 != 2) {
                                i14 = i15;
                                i8 = i35;
                                i22 = i13;
                                i10 = i29;
                                unsafe = unsafe2;
                                i7 = i14;
                                i9 = 0;
                                break;
                            } else {
                                i18 = (536870912 & i30) == 0 ? AbstractC0415l.m945M(bArr2, i15, c1257d2) : AbstractC0415l.m948P(bArr2, i15, c1257d2);
                                unsafe2.putObject(obj, j, c1257d2.f4499c);
                                i20 = i35 | i33;
                                i16 = i3;
                                i22 = i13;
                                i19 = i29;
                                i21 = i6;
                                i17 = 0;
                                break;
                            }
                        case Platform.GNU /* 9 */:
                            i15 = i31;
                            if (i25 != 2) {
                                i14 = i15;
                                i8 = i35;
                                i22 = i13;
                                i10 = i29;
                                unsafe = unsafe2;
                                i7 = i14;
                                i9 = 0;
                                break;
                            } else {
                                Object m2736A = c1247w.m2736A(i29, obj);
                                i18 = AbstractC0415l.m979p0(m2736A, c1247w.m2768p(i29), bArr, i15, i3, c1257d);
                                c1247w.m2750U(obj, i29, m2736A);
                                i20 = i35 | i33;
                                i16 = i3;
                                i22 = i13;
                                i19 = i29;
                                i21 = i6;
                                i17 = 0;
                                break;
                            }
                        case 10:
                            i15 = i31;
                            if (i25 != 2) {
                                i14 = i15;
                                i8 = i35;
                                i22 = i13;
                                i10 = i29;
                                unsafe = unsafe2;
                                i7 = i14;
                                i9 = 0;
                                break;
                            } else {
                                i18 = AbstractC0415l.m978p(bArr2, i15, c1257d2);
                                unsafe2.putObject(obj, j, c1257d2.f4499c);
                                i20 = i35 | i33;
                                i16 = i3;
                                i22 = i13;
                                i19 = i29;
                                i21 = i6;
                                i17 = 0;
                                break;
                            }
                        case 12:
                            i15 = i31;
                            if (i25 != 0) {
                                i14 = i15;
                                i8 = i35;
                                i22 = i13;
                                i10 = i29;
                                unsafe = unsafe2;
                                i7 = i14;
                                i9 = 0;
                                break;
                            } else {
                                i18 = AbstractC0415l.m951T(bArr2, i15, c1257d2);
                                unsafe2.putInt(obj, j, c1257d2.f4497a);
                                i20 = i35 | i33;
                                i16 = i3;
                                i22 = i13;
                                i19 = i29;
                                i21 = i6;
                                i17 = 0;
                                break;
                            }
                        case RoomSQLiteQuery.POOL_LIMIT /* 15 */:
                            i15 = i31;
                            if (i25 != 0) {
                                i14 = i15;
                                i8 = i35;
                                i22 = i13;
                                i10 = i29;
                                unsafe = unsafe2;
                                i7 = i14;
                                i9 = 0;
                                break;
                            } else {
                                i18 = AbstractC0415l.m951T(bArr2, i15, c1257d2);
                                unsafe2.putInt(obj, j, AbstractC1184d.m2514d(c1257d2.f4497a));
                                i20 = i35 | i33;
                                i16 = i3;
                                i22 = i13;
                                i19 = i29;
                                i21 = i6;
                                i17 = 0;
                                break;
                            }
                        case DLLCallback.DLL_FPTRS /* 16 */:
                            if (i25 != 0) {
                                i14 = i31;
                                i8 = i35;
                                i22 = i13;
                                i10 = i29;
                                unsafe = unsafe2;
                                i7 = i14;
                                i9 = 0;
                                break;
                            } else {
                                m953V = AbstractC0415l.m953V(bArr2, i31, c1257d2);
                                unsafe2.putLong(obj, j, AbstractC1184d.m2515e(c1257d2.f4498b));
                                i20 = i35 | i33;
                                i22 = i13;
                                i19 = i29;
                                i18 = m953V;
                                i21 = i6;
                                i17 = 0;
                                i16 = i3;
                                break;
                            }
                        default:
                            i14 = i31;
                            i8 = i35;
                            i22 = i13;
                            i10 = i29;
                            unsafe = unsafe2;
                            i7 = i14;
                            i9 = 0;
                            break;
                    }
                } else {
                    if (m2731W != 27) {
                        int i36 = i22;
                        int i37 = i20;
                        if (m2731W <= 49) {
                            i11 = i36;
                            i8 = i37;
                            i10 = i29;
                            i9 = 0;
                            unsafe = unsafe2;
                            i18 = m2742L(obj, bArr, i31, i3, i4, i25, i29, i30, m2731W, j, c1257d);
                            if (i18 != i31) {
                                c1247w = this;
                                bArr2 = bArr;
                                i16 = i3;
                                c1257d2 = c1257d;
                                i17 = 0;
                                i21 = i6;
                                i22 = i11;
                                i20 = i8;
                                i19 = i10;
                            } else {
                                i7 = i18;
                            }
                        } else {
                            i11 = i36;
                            i8 = i37;
                            i12 = i31;
                            i10 = i29;
                            unsafe = unsafe2;
                            i9 = 0;
                            if (m2731W != 50) {
                                i18 = m2739I(obj, bArr, i12, i3, i4, i6, i25, i30, m2731W, j, i10, c1257d);
                                if (i18 != i12) {
                                    c1247w = this;
                                    bArr2 = bArr;
                                    i16 = i3;
                                    c1257d2 = c1257d;
                                    i17 = 0;
                                    i21 = i6;
                                    i19 = i10;
                                    i22 = i11;
                                    i20 = i8;
                                } else {
                                    i7 = i18;
                                    i10 = i10;
                                }
                            } else if (i25 == 2) {
                                m2738H(i10, j, obj);
                                throw null;
                            }
                        }
                        i22 = i11;
                    } else if (i25 == 2) {
                        AbstractC1253b abstractC1253b = (AbstractC1253b) ((InterfaceC1228C) unsafe2.getObject(obj, j));
                        boolean m2783g = abstractC1253b.m2783g();
                        InterfaceC1228C interfaceC1228C = abstractC1253b;
                        if (!m2783g) {
                            int size = abstractC1253b.size();
                            InterfaceC1228C mo2673c = abstractC1253b.mo2673c(size == 0 ? 10 : size * 2);
                            unsafe2.putObject(obj, j, mo2673c);
                            interfaceC1228C = mo2673c;
                        }
                        i18 = AbstractC0415l.m926A(c1247w.m2768p(i29), i4, bArr, i31, i3, interfaceC1228C, c1257d);
                        i20 = i20;
                        i19 = i29;
                        i22 = i22;
                        i21 = i6;
                        i17 = 0;
                        i16 = i3;
                    } else {
                        i8 = i20;
                        i12 = i31;
                        i10 = i29;
                        unsafe = unsafe2;
                        i11 = i22;
                        i9 = 0;
                    }
                    i7 = i12;
                    i22 = i11;
                }
                unsafe2 = unsafe;
            }
            AbstractC1297z abstractC1297z = (AbstractC1297z) obj;
            C1268i0 c1268i0 = abstractC1297z.unknownFields;
            if (c1268i0 == C1268i0.f4518f) {
                c1268i0 = C1268i0.m2843c();
                abstractC1297z.unknownFields = c1268i0;
            }
            i18 = AbstractC0415l.m949Q(i4, bArr, i7, i3, c1268i0, c1257d);
            c1247w = this;
            bArr2 = bArr;
            i16 = i3;
            c1257d2 = c1257d;
            i17 = i9;
            i21 = i6;
            i20 = i8;
            i19 = i10;
            unsafe2 = unsafe;
        }
        int i38 = i20;
        int i39 = i22;
        Unsafe unsafe3 = unsafe2;
        if (i39 != 1048575) {
            unsafe3.putInt(obj, i39, i38);
        }
        if (i18 != i3) {
            throw C1231F.m2681f();
        }
    }

    /* renamed from: L */
    public final int m2742L(Object obj, byte[] bArr, int i, int i3, int i4, int i5, int i6, long j, int i7, long j3, C1257d c1257d) {
        int m952U;
        Unsafe unsafe = f4471p;
        AbstractC1253b abstractC1253b = (AbstractC1253b) ((InterfaceC1228C) unsafe.getObject(obj, j3));
        boolean m2783g = abstractC1253b.m2783g();
        InterfaceC1228C interfaceC1228C = abstractC1253b;
        if (!m2783g) {
            int size = abstractC1253b.size();
            InterfaceC1228C mo2673c = abstractC1253b.mo2673c(size == 0 ? 10 : size * 2);
            unsafe.putObject(obj, j3, mo2673c);
            interfaceC1228C = mo2673c;
        }
        switch (i7) {
            case 18:
            case 35:
                if (i5 == 2) {
                    return AbstractC0415l.m929C(bArr, i, interfaceC1228C, c1257d);
                }
                if (i5 == 1) {
                    return AbstractC0415l.m982s(i4, bArr, i, i3, interfaceC1228C, c1257d);
                }
                break;
            case 19:
            case 36:
                if (i5 == 2) {
                    return AbstractC0415l.m934F(bArr, i, interfaceC1228C, c1257d);
                }
                if (i5 == 5) {
                    return AbstractC0415l.m991y(i4, bArr, i, i3, interfaceC1228C, c1257d);
                }
                break;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i5 == 2) {
                    return AbstractC0415l.m942J(bArr, i, interfaceC1228C, c1257d);
                }
                if (i5 == 0) {
                    return AbstractC0415l.m954W(i4, bArr, i, i3, interfaceC1228C, c1257d);
                }
                break;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i5 == 2) {
                    return AbstractC0415l.m940I(bArr, i, interfaceC1228C, c1257d);
                }
                if (i5 == 0) {
                    return AbstractC0415l.m952U(i4, bArr, i, i3, interfaceC1228C, c1257d);
                }
                break;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i5 == 2) {
                    return AbstractC0415l.m932E(bArr, i, interfaceC1228C, c1257d);
                }
                if (i5 == 1) {
                    return AbstractC0415l.m988w(i4, bArr, i, i3, interfaceC1228C, c1257d);
                }
                break;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i5 == 2) {
                    return AbstractC0415l.m931D(bArr, i, interfaceC1228C, c1257d);
                }
                if (i5 == 5) {
                    return AbstractC0415l.m985u(i4, bArr, i, i3, interfaceC1228C, c1257d);
                }
                break;
            case 25:
            case 42:
                if (i5 == 2) {
                    return AbstractC0415l.m928B(bArr, i, interfaceC1228C, c1257d);
                }
                if (i5 == 0) {
                    return AbstractC0415l.m976o(i4, bArr, i, i3, interfaceC1228C, c1257d);
                }
                break;
            case 26:
                if (i5 == 2) {
                    return (j & 536870912) == 0 ? AbstractC0415l.m946N(i4, bArr, i, i3, interfaceC1228C, c1257d) : AbstractC0415l.m947O(i4, bArr, i, i3, interfaceC1228C, c1257d);
                }
                break;
            case 27:
                if (i5 == 2) {
                    return AbstractC0415l.m926A(m2768p(i6), i4, bArr, i, i3, interfaceC1228C, c1257d);
                }
                break;
            case 28:
                if (i5 == 2) {
                    return AbstractC0415l.m980q(i4, bArr, i, i3, interfaceC1228C, c1257d);
                }
                break;
            case 30:
            case 44:
                if (i5 == 2) {
                    m952U = AbstractC0415l.m940I(bArr, i, interfaceC1228C, c1257d);
                } else if (i5 == 0) {
                    m952U = AbstractC0415l.m952U(i4, bArr, i, i3, interfaceC1228C, c1257d);
                }
                m2766n(i6);
                Class cls = AbstractC1264g0.f4511a;
                return m952U;
            case 33:
            case 47:
                if (i5 == 2) {
                    return AbstractC0415l.m936G(bArr, i, interfaceC1228C, c1257d);
                }
                if (i5 == 0) {
                    return AbstractC0415l.m943K(i4, bArr, i, i3, interfaceC1228C, c1257d);
                }
                break;
            case 34:
            case 48:
                if (i5 == 2) {
                    return AbstractC0415l.m938H(bArr, i, interfaceC1228C, c1257d);
                }
                if (i5 == 0) {
                    return AbstractC0415l.m944L(i4, bArr, i, i3, interfaceC1228C, c1257d);
                }
                break;
            case 49:
                if (i5 == 3) {
                    return AbstractC0415l.m993z(m2768p(i6), i4, bArr, i, i3, interfaceC1228C, c1257d);
                }
                break;
        }
        return i;
    }

    /* renamed from: M */
    public final void m2743M(Object obj, long j, C1275m c1275m, InterfaceC1262f0 interfaceC1262f0, C1285r c1285r) {
        int mo2518B;
        List mo2690c = this.f4483l.mo2690c(j, obj);
        int i = c1275m.f4544a;
        if ((i & 7) != 3) {
            throw C1231F.m2678c();
        }
        do {
            Object mo2761h = interfaceC1262f0.mo2761h();
            c1275m.m2877d(mo2761h, interfaceC1262f0, c1285r);
            interfaceC1262f0.mo2763j(mo2761h);
            mo2690c.add(mo2761h);
            AbstractC1184d abstractC1184d = (AbstractC1184d) c1275m.f4547d;
            if (abstractC1184d.mo2524g() || c1275m.f4546c != 0) {
                return;
            } else {
                mo2518B = abstractC1184d.mo2518B();
            }
        } while (mo2518B == i);
        c1275m.f4546c = mo2518B;
    }

    /* renamed from: N */
    public final void m2744N(Object obj, int i, C1275m c1275m, InterfaceC1262f0 interfaceC1262f0, C1285r c1285r) {
        int mo2518B;
        List mo2690c = this.f4483l.mo2690c(i & 1048575, obj);
        int i3 = c1275m.f4544a;
        if ((i3 & 7) != 2) {
            throw C1231F.m2678c();
        }
        do {
            Object mo2761h = interfaceC1262f0.mo2761h();
            c1275m.m2878e(mo2761h, interfaceC1262f0, c1285r);
            interfaceC1262f0.mo2763j(mo2761h);
            mo2690c.add(mo2761h);
            AbstractC1184d abstractC1184d = (AbstractC1184d) c1275m.f4547d;
            if (abstractC1184d.mo2524g() || c1275m.f4546c != 0) {
                return;
            } else {
                mo2518B = abstractC1184d.mo2518B();
            }
        } while (mo2518B == i3);
        c1275m.f4546c = mo2518B;
    }

    /* renamed from: O */
    public final void m2745O(Object obj, int i, C1275m c1275m) {
        if ((536870912 & i) != 0) {
            c1275m.m2897x(2);
            AbstractC1286r0.m2975v(i & 1048575, obj, ((AbstractC1184d) c1275m.f4547d).mo2517A());
        } else if (!this.f4477f) {
            AbstractC1286r0.m2975v(i & 1048575, obj, c1275m.m2880g());
        } else {
            c1275m.m2897x(2);
            AbstractC1286r0.m2975v(i & 1048575, obj, ((AbstractC1184d) c1275m.f4547d).mo2541z());
        }
    }

    /* renamed from: P */
    public final void m2746P(Object obj, int i, C1275m c1275m) {
        boolean z2 = (536870912 & i) != 0;
        AbstractC1237L abstractC1237L = this.f4483l;
        if (z2) {
            c1275m.m2893t(abstractC1237L.mo2690c(i & 1048575, obj), true);
        } else {
            c1275m.m2893t(abstractC1237L.mo2690c(i & 1048575, obj), false);
        }
    }

    /* renamed from: R */
    public final void m2747R(int i, Object obj) {
        int i3 = this.f4472a[i + 2];
        long j = 1048575 & i3;
        if (j == 1048575) {
            return;
        }
        AbstractC1286r0.m2973t((1 << (i3 >>> 20)) | AbstractC1286r0.f4562c.m2946g(j, obj), j, obj);
    }

    /* renamed from: S */
    public final void m2748S(int i, int i3, Object obj) {
        AbstractC1286r0.m2973t(i, this.f4472a[i3 + 2] & 1048575, obj);
    }

    /* renamed from: T */
    public final int m2749T(int i, int i3) {
        int[] iArr = this.f4472a;
        int length = (iArr.length / 3) - 1;
        while (i3 <= length) {
            int i4 = (length + i3) >>> 1;
            int i5 = i4 * 3;
            int i6 = iArr[i5];
            if (i == i6) {
                return i5;
            }
            if (i < i6) {
                length = i4 - 1;
            } else {
                i3 = i4 + 1;
            }
        }
        return -1;
    }

    /* renamed from: U */
    public final void m2750U(Object obj, int i, Object obj2) {
        f4471p.putObject(obj, m2752X(i) & 1048575, obj2);
        m2747R(i, obj);
    }

    /* renamed from: V */
    public final void m2751V(int i, int i3, Object obj, Object obj2) {
        f4471p.putObject(obj, m2752X(i3) & 1048575, obj2);
        m2748S(i, i3, obj);
    }

    /* renamed from: X */
    public final int m2752X(int i) {
        return this.f4472a[i + 1];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: Y */
    public final void m2753Y(Object obj, C1240O c1240o) {
        int i;
        boolean z2;
        int[] iArr = this.f4472a;
        int length = iArr.length;
        Unsafe unsafe = f4471p;
        int i3 = 1048575;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        while (i5 < length) {
            int m2752X = m2752X(i5);
            int i7 = iArr[i5];
            int m2731W = m2731W(m2752X);
            if (m2731W <= 17) {
                int i8 = iArr[i5 + 2];
                int i9 = i8 & i3;
                if (i9 != i4) {
                    i6 = unsafe.getInt(obj, i9);
                    i4 = i9;
                }
                i = 1 << (i8 >>> 20);
            } else {
                i = 0;
            }
            int i10 = i;
            long j = m2752X & i3;
            switch (m2731W) {
                case 0:
                    if ((i6 & i10) != 0) {
                        c1240o.m2697c(i7, AbstractC1286r0.f4562c.mo2935e(j, obj));
                    }
                    i5 += 3;
                    i3 = 1048575;
                case 1:
                    if ((i6 & i10) != 0) {
                        c1240o.m2701g(i7, AbstractC1286r0.f4562c.mo2936f(j, obj));
                    }
                    i5 += 3;
                    i3 = 1048575;
                case 2:
                    if ((i6 & i10) != 0) {
                        c1240o.m2704j(i7, unsafe.getLong(obj, j));
                    }
                    i5 += 3;
                    i3 = 1048575;
                case 3:
                    if ((i6 & i10) != 0) {
                        c1240o.m2711q(i7, unsafe.getLong(obj, j));
                    }
                    i5 += 3;
                    i3 = 1048575;
                case 4:
                    if ((i6 & i10) != 0) {
                        c1240o.m2703i(i7, unsafe.getInt(obj, j));
                    }
                    i5 += 3;
                    i3 = 1048575;
                case 5:
                    if ((i6 & i10) != 0) {
                        c1240o.m2700f(i7, unsafe.getLong(obj, j));
                    }
                    i5 += 3;
                    i3 = 1048575;
                case 6:
                    if ((i6 & i10) != 0) {
                        c1240o.m2699e(i7, unsafe.getInt(obj, j));
                    }
                    i5 += 3;
                    i3 = 1048575;
                case Platform.AIX /* 7 */:
                    if ((i6 & i10) != 0) {
                        c1240o.m2695a(i7, AbstractC1286r0.f4562c.mo2933c(j, obj));
                    }
                    i5 += 3;
                    i3 = 1048575;
                case Platform.ANDROID /* 8 */:
                    if ((i6 & i10) != 0) {
                        m2732Z(i7, unsafe.getObject(obj, j), c1240o);
                    }
                    i5 += 3;
                    i3 = 1048575;
                case Platform.GNU /* 9 */:
                    if ((i6 & i10) != 0) {
                        c1240o.m2705k(i7, unsafe.getObject(obj, j), m2768p(i5));
                    }
                    i5 += 3;
                    i3 = 1048575;
                case 10:
                    if ((i6 & i10) != 0) {
                        c1240o.m2696b(i7, (AbstractC1269j) unsafe.getObject(obj, j));
                    }
                    i5 += 3;
                    i3 = 1048575;
                case Platform.NETBSD /* 11 */:
                    if ((i6 & i10) != 0) {
                        c1240o.m2710p(i7, unsafe.getInt(obj, j));
                    }
                    i5 += 3;
                    i3 = 1048575;
                case 12:
                    if ((i6 & i10) != 0) {
                        c1240o.m2698d(i7, unsafe.getInt(obj, j));
                    }
                    i5 += 3;
                    i3 = 1048575;
                case 13:
                    if ((i6 & i10) != 0) {
                        c1240o.m2706l(i7, unsafe.getInt(obj, j));
                    }
                    i5 += 3;
                    i3 = 1048575;
                case 14:
                    if ((i6 & i10) != 0) {
                        c1240o.m2707m(i7, unsafe.getLong(obj, j));
                    }
                    i5 += 3;
                    i3 = 1048575;
                case RoomSQLiteQuery.POOL_LIMIT /* 15 */:
                    if ((i6 & i10) != 0) {
                        c1240o.m2708n(i7, unsafe.getInt(obj, j));
                    }
                    i5 += 3;
                    i3 = 1048575;
                case DLLCallback.DLL_FPTRS /* 16 */:
                    if ((i6 & i10) != 0) {
                        c1240o.m2709o(i7, unsafe.getLong(obj, j));
                    }
                    i5 += 3;
                    i3 = 1048575;
                case 17:
                    if ((i6 & i10) != 0) {
                        c1240o.m2702h(i7, unsafe.getObject(obj, j), m2768p(i5));
                    }
                    i5 += 3;
                    i3 = 1048575;
                case 18:
                    AbstractC1264g0.m2797F(iArr[i5], (List) unsafe.getObject(obj, j), c1240o, false);
                    i5 += 3;
                    i3 = 1048575;
                case 19:
                    AbstractC1264g0.m2801J(iArr[i5], (List) unsafe.getObject(obj, j), c1240o, false);
                    i5 += 3;
                    i3 = 1048575;
                case 20:
                    AbstractC1264g0.m2804M(iArr[i5], (List) unsafe.getObject(obj, j), c1240o, false);
                    i5 += 3;
                    i3 = 1048575;
                case 21:
                    AbstractC1264g0.m2812U(iArr[i5], (List) unsafe.getObject(obj, j), c1240o, false);
                    i5 += 3;
                    i3 = 1048575;
                case 22:
                    AbstractC1264g0.m2803L(iArr[i5], (List) unsafe.getObject(obj, j), c1240o, false);
                    i5 += 3;
                    i3 = 1048575;
                case 23:
                    AbstractC1264g0.m2800I(iArr[i5], (List) unsafe.getObject(obj, j), c1240o, false);
                    i5 += 3;
                    i3 = 1048575;
                case 24:
                    AbstractC1264g0.m2799H(iArr[i5], (List) unsafe.getObject(obj, j), c1240o, false);
                    i5 += 3;
                    i3 = 1048575;
                case 25:
                    AbstractC1264g0.m2795D(iArr[i5], (List) unsafe.getObject(obj, j), c1240o, false);
                    i5 += 3;
                    i3 = 1048575;
                case 26:
                    AbstractC1264g0.m2810S(iArr[i5], (List) unsafe.getObject(obj, j), c1240o);
                    i5 += 3;
                    i3 = 1048575;
                case 27:
                    AbstractC1264g0.m2805N(iArr[i5], (List) unsafe.getObject(obj, j), c1240o, m2768p(i5));
                    i5 += 3;
                    i3 = 1048575;
                case 28:
                    AbstractC1264g0.m2796E(iArr[i5], (List) unsafe.getObject(obj, j), c1240o);
                    i5 += 3;
                    i3 = 1048575;
                case 29:
                    z2 = false;
                    AbstractC1264g0.m2811T(iArr[i5], (List) unsafe.getObject(obj, j), c1240o, false);
                    i5 += 3;
                    i3 = 1048575;
                case 30:
                    z2 = false;
                    AbstractC1264g0.m2798G(iArr[i5], (List) unsafe.getObject(obj, j), c1240o, false);
                    i5 += 3;
                    i3 = 1048575;
                case 31:
                    z2 = false;
                    AbstractC1264g0.m2806O(iArr[i5], (List) unsafe.getObject(obj, j), c1240o, false);
                    i5 += 3;
                    i3 = 1048575;
                case 32:
                    z2 = false;
                    AbstractC1264g0.m2807P(iArr[i5], (List) unsafe.getObject(obj, j), c1240o, false);
                    i5 += 3;
                    i3 = 1048575;
                case 33:
                    z2 = false;
                    AbstractC1264g0.m2808Q(iArr[i5], (List) unsafe.getObject(obj, j), c1240o, false);
                    i5 += 3;
                    i3 = 1048575;
                case 34:
                    z2 = false;
                    AbstractC1264g0.m2809R(iArr[i5], (List) unsafe.getObject(obj, j), c1240o, false);
                    i5 += 3;
                    i3 = 1048575;
                case 35:
                    AbstractC1264g0.m2797F(iArr[i5], (List) unsafe.getObject(obj, j), c1240o, true);
                    i5 += 3;
                    i3 = 1048575;
                case 36:
                    AbstractC1264g0.m2801J(iArr[i5], (List) unsafe.getObject(obj, j), c1240o, true);
                    i5 += 3;
                    i3 = 1048575;
                case 37:
                    AbstractC1264g0.m2804M(iArr[i5], (List) unsafe.getObject(obj, j), c1240o, true);
                    i5 += 3;
                    i3 = 1048575;
                case 38:
                    AbstractC1264g0.m2812U(iArr[i5], (List) unsafe.getObject(obj, j), c1240o, true);
                    i5 += 3;
                    i3 = 1048575;
                case 39:
                    AbstractC1264g0.m2803L(iArr[i5], (List) unsafe.getObject(obj, j), c1240o, true);
                    i5 += 3;
                    i3 = 1048575;
                case 40:
                    AbstractC1264g0.m2800I(iArr[i5], (List) unsafe.getObject(obj, j), c1240o, true);
                    i5 += 3;
                    i3 = 1048575;
                case 41:
                    AbstractC1264g0.m2799H(iArr[i5], (List) unsafe.getObject(obj, j), c1240o, true);
                    i5 += 3;
                    i3 = 1048575;
                case 42:
                    AbstractC1264g0.m2795D(iArr[i5], (List) unsafe.getObject(obj, j), c1240o, true);
                    i5 += 3;
                    i3 = 1048575;
                case 43:
                    AbstractC1264g0.m2811T(iArr[i5], (List) unsafe.getObject(obj, j), c1240o, true);
                    i5 += 3;
                    i3 = 1048575;
                case 44:
                    AbstractC1264g0.m2798G(iArr[i5], (List) unsafe.getObject(obj, j), c1240o, true);
                    i5 += 3;
                    i3 = 1048575;
                case 45:
                    AbstractC1264g0.m2806O(iArr[i5], (List) unsafe.getObject(obj, j), c1240o, true);
                    i5 += 3;
                    i3 = 1048575;
                case 46:
                    AbstractC1264g0.m2807P(iArr[i5], (List) unsafe.getObject(obj, j), c1240o, true);
                    i5 += 3;
                    i3 = 1048575;
                case 47:
                    AbstractC1264g0.m2808Q(iArr[i5], (List) unsafe.getObject(obj, j), c1240o, true);
                    i5 += 3;
                    i3 = 1048575;
                case 48:
                    AbstractC1264g0.m2809R(iArr[i5], (List) unsafe.getObject(obj, j), c1240o, true);
                    i5 += 3;
                    i3 = 1048575;
                case 49:
                    AbstractC1264g0.m2802K(iArr[i5], (List) unsafe.getObject(obj, j), c1240o, m2768p(i5));
                    i5 += 3;
                    i3 = 1048575;
                case 50:
                    if (unsafe.getObject(obj, j) != null) {
                        Object m2767o = m2767o(i5);
                        this.f4485n.getClass();
                        AbstractC0087a.m253z(m2767o);
                        throw null;
                    }
                    i5 += 3;
                    i3 = 1048575;
                case 51:
                    if (m2772u(i7, i5, obj)) {
                        c1240o.m2697c(i7, ((Double) AbstractC1286r0.f4562c.m2948i(j, obj)).doubleValue());
                    }
                    i5 += 3;
                    i3 = 1048575;
                case 52:
                    if (m2772u(i7, i5, obj)) {
                        c1240o.m2701g(i7, ((Float) AbstractC1286r0.f4562c.m2948i(j, obj)).floatValue());
                    }
                    i5 += 3;
                    i3 = 1048575;
                case 53:
                    if (m2772u(i7, i5, obj)) {
                        c1240o.m2704j(i7, m2729G(j, obj));
                    }
                    i5 += 3;
                    i3 = 1048575;
                case 54:
                    if (m2772u(i7, i5, obj)) {
                        c1240o.m2711q(i7, m2729G(j, obj));
                    }
                    i5 += 3;
                    i3 = 1048575;
                case 55:
                    if (m2772u(i7, i5, obj)) {
                        c1240o.m2703i(i7, m2728F(j, obj));
                    }
                    i5 += 3;
                    i3 = 1048575;
                case 56:
                    if (m2772u(i7, i5, obj)) {
                        c1240o.m2700f(i7, m2729G(j, obj));
                    }
                    i5 += 3;
                    i3 = 1048575;
                case 57:
                    if (m2772u(i7, i5, obj)) {
                        c1240o.m2699e(i7, m2728F(j, obj));
                    }
                    i5 += 3;
                    i3 = 1048575;
                case 58:
                    if (m2772u(i7, i5, obj)) {
                        c1240o.m2695a(i7, ((Boolean) AbstractC1286r0.f4562c.m2948i(j, obj)).booleanValue());
                    }
                    i5 += 3;
                    i3 = 1048575;
                case 59:
                    if (m2772u(i7, i5, obj)) {
                        m2732Z(i7, unsafe.getObject(obj, j), c1240o);
                    }
                    i5 += 3;
                    i3 = 1048575;
                case 60:
                    if (m2772u(i7, i5, obj)) {
                        c1240o.m2705k(i7, unsafe.getObject(obj, j), m2768p(i5));
                    }
                    i5 += 3;
                    i3 = 1048575;
                case 61:
                    if (m2772u(i7, i5, obj)) {
                        c1240o.m2696b(i7, (AbstractC1269j) unsafe.getObject(obj, j));
                    }
                    i5 += 3;
                    i3 = 1048575;
                case 62:
                    if (m2772u(i7, i5, obj)) {
                        c1240o.m2710p(i7, m2728F(j, obj));
                    }
                    i5 += 3;
                    i3 = 1048575;
                case 63:
                    if (m2772u(i7, i5, obj)) {
                        c1240o.m2698d(i7, m2728F(j, obj));
                    }
                    i5 += 3;
                    i3 = 1048575;
                case Function.THROW_LAST_ERROR /* 64 */:
                    if (m2772u(i7, i5, obj)) {
                        c1240o.m2706l(i7, m2728F(j, obj));
                    }
                    i5 += 3;
                    i3 = 1048575;
                case 65:
                    if (m2772u(i7, i5, obj)) {
                        c1240o.m2707m(i7, m2729G(j, obj));
                    }
                    i5 += 3;
                    i3 = 1048575;
                case 66:
                    if (m2772u(i7, i5, obj)) {
                        c1240o.m2708n(i7, m2728F(j, obj));
                    }
                    i5 += 3;
                    i3 = 1048575;
                case 67:
                    if (m2772u(i7, i5, obj)) {
                        c1240o.m2709o(i7, m2729G(j, obj));
                    }
                    i5 += 3;
                    i3 = 1048575;
                case 68:
                    if (m2772u(i7, i5, obj)) {
                        c1240o.m2702h(i7, unsafe.getObject(obj, j), m2768p(i5));
                    }
                    i5 += 3;
                    i3 = 1048575;
                default:
                    i5 += 3;
                    i3 = 1048575;
            }
        }
        this.f4484m.getClass();
        ((AbstractC1297z) obj).unknownFields.m2847e(c1240o);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC1262f0
    /* renamed from: a */
    public final int mo2754a(AbstractC1297z abstractC1297z) {
        return this.f4478g ? m2770r(abstractC1297z) : m2769q(abstractC1297z);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC1262f0
    /* renamed from: b */
    public final boolean mo2755b(Object obj) {
        int i = 1048575;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            boolean z2 = true;
            if (i3 >= this.f4480i) {
                return true;
            }
            int i5 = this.f4479h[i3];
            int[] iArr = this.f4472a;
            int i6 = iArr[i5];
            int m2752X = m2752X(i5);
            int i7 = iArr[i5 + 2];
            int i8 = i7 & 1048575;
            int i9 = 1 << (i7 >>> 20);
            if (i8 != i) {
                if (i8 != 1048575) {
                    i4 = f4471p.getInt(obj, i8);
                }
                i = i8;
            }
            if ((268435456 & m2752X) != 0) {
                if (!(i == 1048575 ? m2771s(i5, obj) : (i4 & i9) != 0)) {
                    return false;
                }
            }
            int m2731W = m2731W(m2752X);
            if (m2731W == 9 || m2731W == 17) {
                if (i == 1048575) {
                    z2 = m2771s(i5, obj);
                } else if ((i9 & i4) == 0) {
                    z2 = false;
                }
                if (z2) {
                    if (!m2768p(i5).mo2755b(AbstractC1286r0.f4562c.m2948i(m2752X & 1048575, obj))) {
                        return false;
                    }
                } else {
                    continue;
                }
            } else {
                if (m2731W != 27) {
                    if (m2731W == 60 || m2731W == 68) {
                        if (m2772u(i6, i5, obj)) {
                            if (!m2768p(i5).mo2755b(AbstractC1286r0.f4562c.m2948i(m2752X & 1048575, obj))) {
                                return false;
                            }
                        } else {
                            continue;
                        }
                    } else if (m2731W != 49) {
                        if (m2731W != 50) {
                            continue;
                        } else {
                            Object m2948i = AbstractC1286r0.f4562c.m2948i(m2752X & 1048575, obj);
                            this.f4485n.getClass();
                            if (!((C1241P) m2948i).isEmpty()) {
                                AbstractC0087a.m253z(m2767o(i5));
                                throw null;
                            }
                        }
                    }
                }
                List list = (List) AbstractC1286r0.f4562c.m2948i(m2752X & 1048575, obj);
                if (list.isEmpty()) {
                    continue;
                } else {
                    InterfaceC1262f0 m2768p = m2768p(i5);
                    for (int i10 = 0; i10 < list.size(); i10++) {
                        if (!m2768p.mo2755b(list.get(i10))) {
                            return false;
                        }
                    }
                }
            }
            i3++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC1262f0
    /* renamed from: c */
    public final void mo2756c(Object obj, C1275m c1275m, C1285r c1285r) {
        c1285r.getClass();
        m2733l(obj);
        m2773w(this.f4484m, obj, c1275m, c1285r);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC1262f0
    /* renamed from: d */
    public final void mo2757d(Object obj, Object obj2) {
        m2733l(obj);
        obj2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.f4472a;
            if (i >= iArr.length) {
                AbstractC1264g0.m2793B(this.f4484m, obj, obj2);
                return;
            }
            int m2752X = m2752X(i);
            long j = 1048575 & m2752X;
            int i3 = iArr[i];
            switch (m2731W(m2752X)) {
                case 0:
                    if (!m2771s(i, obj2)) {
                        break;
                    } else {
                        AbstractC1286r0.m2971r(obj, j, AbstractC1286r0.f4562c.mo2935e(j, obj2));
                        m2747R(i, obj);
                        break;
                    }
                case 1:
                    if (!m2771s(i, obj2)) {
                        break;
                    } else {
                        AbstractC1286r0.m2972s(obj, j, AbstractC1286r0.f4562c.mo2936f(j, obj2));
                        m2747R(i, obj);
                        break;
                    }
                case 2:
                    if (!m2771s(i, obj2)) {
                        break;
                    } else {
                        AbstractC1286r0.m2974u(obj, j, AbstractC1286r0.f4562c.m2947h(j, obj2));
                        m2747R(i, obj);
                        break;
                    }
                case 3:
                    if (!m2771s(i, obj2)) {
                        break;
                    } else {
                        AbstractC1286r0.m2974u(obj, j, AbstractC1286r0.f4562c.m2947h(j, obj2));
                        m2747R(i, obj);
                        break;
                    }
                case 4:
                    if (!m2771s(i, obj2)) {
                        break;
                    } else {
                        AbstractC1286r0.m2973t(AbstractC1286r0.f4562c.m2946g(j, obj2), j, obj);
                        m2747R(i, obj);
                        break;
                    }
                case 5:
                    if (!m2771s(i, obj2)) {
                        break;
                    } else {
                        AbstractC1286r0.m2974u(obj, j, AbstractC1286r0.f4562c.m2947h(j, obj2));
                        m2747R(i, obj);
                        break;
                    }
                case 6:
                    if (!m2771s(i, obj2)) {
                        break;
                    } else {
                        AbstractC1286r0.m2973t(AbstractC1286r0.f4562c.m2946g(j, obj2), j, obj);
                        m2747R(i, obj);
                        break;
                    }
                case Platform.AIX /* 7 */:
                    if (!m2771s(i, obj2)) {
                        break;
                    } else {
                        AbstractC1286r0.m2967n(obj, j, AbstractC1286r0.f4562c.mo2933c(j, obj2));
                        m2747R(i, obj);
                        break;
                    }
                case Platform.ANDROID /* 8 */:
                    if (!m2771s(i, obj2)) {
                        break;
                    } else {
                        AbstractC1286r0.m2975v(j, obj, AbstractC1286r0.f4562c.m2948i(j, obj2));
                        m2747R(i, obj);
                        break;
                    }
                case Platform.GNU /* 9 */:
                    m2775y(obj, i, obj2);
                    break;
                case 10:
                    if (!m2771s(i, obj2)) {
                        break;
                    } else {
                        AbstractC1286r0.m2975v(j, obj, AbstractC1286r0.f4562c.m2948i(j, obj2));
                        m2747R(i, obj);
                        break;
                    }
                case Platform.NETBSD /* 11 */:
                    if (!m2771s(i, obj2)) {
                        break;
                    } else {
                        AbstractC1286r0.m2973t(AbstractC1286r0.f4562c.m2946g(j, obj2), j, obj);
                        m2747R(i, obj);
                        break;
                    }
                case 12:
                    if (!m2771s(i, obj2)) {
                        break;
                    } else {
                        AbstractC1286r0.m2973t(AbstractC1286r0.f4562c.m2946g(j, obj2), j, obj);
                        m2747R(i, obj);
                        break;
                    }
                case 13:
                    if (!m2771s(i, obj2)) {
                        break;
                    } else {
                        AbstractC1286r0.m2973t(AbstractC1286r0.f4562c.m2946g(j, obj2), j, obj);
                        m2747R(i, obj);
                        break;
                    }
                case 14:
                    if (!m2771s(i, obj2)) {
                        break;
                    } else {
                        AbstractC1286r0.m2974u(obj, j, AbstractC1286r0.f4562c.m2947h(j, obj2));
                        m2747R(i, obj);
                        break;
                    }
                case RoomSQLiteQuery.POOL_LIMIT /* 15 */:
                    if (!m2771s(i, obj2)) {
                        break;
                    } else {
                        AbstractC1286r0.m2973t(AbstractC1286r0.f4562c.m2946g(j, obj2), j, obj);
                        m2747R(i, obj);
                        break;
                    }
                case DLLCallback.DLL_FPTRS /* 16 */:
                    if (!m2771s(i, obj2)) {
                        break;
                    } else {
                        AbstractC1286r0.m2974u(obj, j, AbstractC1286r0.f4562c.m2947h(j, obj2));
                        m2747R(i, obj);
                        break;
                    }
                case 17:
                    m2775y(obj, i, obj2);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    this.f4483l.mo2689b(j, obj, obj2);
                    break;
                case 50:
                    Class cls = AbstractC1264g0.f4511a;
                    AbstractC1284q0 abstractC1284q0 = AbstractC1286r0.f4562c;
                    Object m2948i = abstractC1284q0.m2948i(j, obj);
                    Object m2948i2 = abstractC1284q0.m2948i(j, obj2);
                    this.f4485n.getClass();
                    AbstractC1286r0.m2975v(j, obj, C1242Q.m2718d(m2948i, m2948i2));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (!m2772u(i3, i, obj2)) {
                        break;
                    } else {
                        AbstractC1286r0.m2975v(j, obj, AbstractC1286r0.f4562c.m2948i(j, obj2));
                        m2748S(i3, i, obj);
                        break;
                    }
                case 60:
                    m2776z(obj, i, obj2);
                    break;
                case 61:
                case 62:
                case 63:
                case Function.THROW_LAST_ERROR /* 64 */:
                case 65:
                case 66:
                case 67:
                    if (!m2772u(i3, i, obj2)) {
                        break;
                    } else {
                        AbstractC1286r0.m2975v(j, obj, AbstractC1286r0.f4562c.m2948i(j, obj2));
                        m2748S(i3, i, obj);
                        break;
                    }
                case 68:
                    m2776z(obj, i, obj2);
                    break;
            }
            i += 3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0074, code lost:
    
        if (com.google.crypto.tink.shaded.protobuf.AbstractC1264g0.m2794C(r5.m2948i(r7, r12), r5.m2948i(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x008a, code lost:
    
        if (r5.m2947h(r7, r12) == r5.m2947h(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x009e, code lost:
    
        if (r5.m2946g(r7, r12) == r5.m2946g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00b4, code lost:
    
        if (r5.m2947h(r7, r12) == r5.m2947h(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00c8, code lost:
    
        if (r5.m2946g(r7, r12) == r5.m2946g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00dc, code lost:
    
        if (r5.m2946g(r7, r12) == r5.m2946g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00f0, code lost:
    
        if (r5.m2946g(r7, r12) == r5.m2946g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0108, code lost:
    
        if (com.google.crypto.tink.shaded.protobuf.AbstractC1264g0.m2794C(r5.m2948i(r7, r12), r5.m2948i(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0120, code lost:
    
        if (com.google.crypto.tink.shaded.protobuf.AbstractC1264g0.m2794C(r5.m2948i(r7, r12), r5.m2948i(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0138, code lost:
    
        if (com.google.crypto.tink.shaded.protobuf.AbstractC1264g0.m2794C(r5.m2948i(r7, r12), r5.m2948i(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x014c, code lost:
    
        if (r5.mo2933c(r7, r12) == r5.mo2933c(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0160, code lost:
    
        if (r5.m2946g(r7, r12) == r5.m2946g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0176, code lost:
    
        if (r5.m2947h(r7, r12) == r5.m2947h(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x018a, code lost:
    
        if (r5.m2946g(r7, r12) == r5.m2946g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x019f, code lost:
    
        if (r5.m2947h(r7, r12) == r5.m2947h(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01b4, code lost:
    
        if (r5.m2947h(r7, r12) == r5.m2947h(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01cf, code lost:
    
        if (java.lang.Float.floatToIntBits(r5.mo2936f(r7, r12)) == java.lang.Float.floatToIntBits(r5.mo2936f(r7, r13))) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01ec, code lost:
    
        if (java.lang.Double.doubleToLongBits(r5.mo2935e(r7, r12)) == java.lang.Double.doubleToLongBits(r5.mo2935e(r7, r13))) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0039, code lost:
    
        if (com.google.crypto.tink.shaded.protobuf.AbstractC1264g0.m2794C(r9.m2948i(r7, r12), r9.m2948i(r7, r13)) != false) goto L105;
     */
    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC1262f0
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean mo2758e(AbstractC1297z abstractC1297z, Object obj) {
        int[] iArr = this.f4472a;
        int length = iArr.length;
        int i = 0;
        while (true) {
            boolean z2 = true;
            if (i >= length) {
                this.f4484m.getClass();
                return abstractC1297z.unknownFields.equals(((AbstractC1297z) obj).unknownFields);
            }
            int m2752X = m2752X(i);
            long j = m2752X & 1048575;
            switch (m2731W(m2752X)) {
                case 0:
                    if (m2764k(abstractC1297z, obj, i)) {
                        AbstractC1284q0 abstractC1284q0 = AbstractC1286r0.f4562c;
                        break;
                    }
                    z2 = false;
                    break;
                case 1:
                    if (m2764k(abstractC1297z, obj, i)) {
                        AbstractC1284q0 abstractC1284q02 = AbstractC1286r0.f4562c;
                        break;
                    }
                    z2 = false;
                    break;
                case 2:
                    if (m2764k(abstractC1297z, obj, i)) {
                        AbstractC1284q0 abstractC1284q03 = AbstractC1286r0.f4562c;
                        break;
                    }
                    z2 = false;
                    break;
                case 3:
                    if (m2764k(abstractC1297z, obj, i)) {
                        AbstractC1284q0 abstractC1284q04 = AbstractC1286r0.f4562c;
                        break;
                    }
                    z2 = false;
                    break;
                case 4:
                    if (m2764k(abstractC1297z, obj, i)) {
                        AbstractC1284q0 abstractC1284q05 = AbstractC1286r0.f4562c;
                        break;
                    }
                    z2 = false;
                    break;
                case 5:
                    if (m2764k(abstractC1297z, obj, i)) {
                        AbstractC1284q0 abstractC1284q06 = AbstractC1286r0.f4562c;
                        break;
                    }
                    z2 = false;
                    break;
                case 6:
                    if (m2764k(abstractC1297z, obj, i)) {
                        AbstractC1284q0 abstractC1284q07 = AbstractC1286r0.f4562c;
                        break;
                    }
                    z2 = false;
                    break;
                case Platform.AIX /* 7 */:
                    if (m2764k(abstractC1297z, obj, i)) {
                        AbstractC1284q0 abstractC1284q08 = AbstractC1286r0.f4562c;
                        break;
                    }
                    z2 = false;
                    break;
                case Platform.ANDROID /* 8 */:
                    if (m2764k(abstractC1297z, obj, i)) {
                        AbstractC1284q0 abstractC1284q09 = AbstractC1286r0.f4562c;
                        break;
                    }
                    z2 = false;
                    break;
                case Platform.GNU /* 9 */:
                    if (m2764k(abstractC1297z, obj, i)) {
                        AbstractC1284q0 abstractC1284q010 = AbstractC1286r0.f4562c;
                        break;
                    }
                    z2 = false;
                    break;
                case 10:
                    if (m2764k(abstractC1297z, obj, i)) {
                        AbstractC1284q0 abstractC1284q011 = AbstractC1286r0.f4562c;
                        break;
                    }
                    z2 = false;
                    break;
                case Platform.NETBSD /* 11 */:
                    if (m2764k(abstractC1297z, obj, i)) {
                        AbstractC1284q0 abstractC1284q012 = AbstractC1286r0.f4562c;
                        break;
                    }
                    z2 = false;
                    break;
                case 12:
                    if (m2764k(abstractC1297z, obj, i)) {
                        AbstractC1284q0 abstractC1284q013 = AbstractC1286r0.f4562c;
                        break;
                    }
                    z2 = false;
                    break;
                case 13:
                    if (m2764k(abstractC1297z, obj, i)) {
                        AbstractC1284q0 abstractC1284q014 = AbstractC1286r0.f4562c;
                        break;
                    }
                    z2 = false;
                    break;
                case 14:
                    if (m2764k(abstractC1297z, obj, i)) {
                        AbstractC1284q0 abstractC1284q015 = AbstractC1286r0.f4562c;
                        break;
                    }
                    z2 = false;
                    break;
                case RoomSQLiteQuery.POOL_LIMIT /* 15 */:
                    if (m2764k(abstractC1297z, obj, i)) {
                        AbstractC1284q0 abstractC1284q016 = AbstractC1286r0.f4562c;
                        break;
                    }
                    z2 = false;
                    break;
                case DLLCallback.DLL_FPTRS /* 16 */:
                    if (m2764k(abstractC1297z, obj, i)) {
                        AbstractC1284q0 abstractC1284q017 = AbstractC1286r0.f4562c;
                        break;
                    }
                    z2 = false;
                    break;
                case 17:
                    if (m2764k(abstractC1297z, obj, i)) {
                        AbstractC1284q0 abstractC1284q018 = AbstractC1286r0.f4562c;
                        break;
                    }
                    z2 = false;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    AbstractC1284q0 abstractC1284q019 = AbstractC1286r0.f4562c;
                    z2 = AbstractC1264g0.m2794C(abstractC1284q019.m2948i(j, abstractC1297z), abstractC1284q019.m2948i(j, obj));
                    break;
                case 50:
                    AbstractC1284q0 abstractC1284q020 = AbstractC1286r0.f4562c;
                    z2 = AbstractC1264g0.m2794C(abstractC1284q020.m2948i(j, abstractC1297z), abstractC1284q020.m2948i(j, obj));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                case 60:
                case 61:
                case 62:
                case 63:
                case Function.THROW_LAST_ERROR /* 64 */:
                case 65:
                case 66:
                case 67:
                case 68:
                    long j3 = iArr[i + 2] & 1048575;
                    AbstractC1284q0 abstractC1284q021 = AbstractC1286r0.f4562c;
                    if (abstractC1284q021.m2946g(j3, abstractC1297z) == abstractC1284q021.m2946g(j3, obj)) {
                        break;
                    }
                    z2 = false;
                    break;
            }
            if (!z2) {
                return false;
            }
            i += 3;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC1262f0
    /* renamed from: f */
    public final void mo2759f(Object obj, byte[] bArr, int i, int i3, C1257d c1257d) {
        if (this.f4478g) {
            m2741K(obj, bArr, i, i3, c1257d);
        } else {
            m2740J(obj, bArr, i, i3, 0, c1257d);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC1262f0
    /* renamed from: g */
    public final void mo2760g(Object obj, C1240O c1240o) {
        c1240o.getClass();
        if (!this.f4478g) {
            m2753Y(obj, c1240o);
            return;
        }
        int[] iArr = this.f4472a;
        int length = iArr.length;
        for (int i = 0; i < length; i += 3) {
            int m2752X = m2752X(i);
            int i3 = iArr[i];
            switch (m2731W(m2752X)) {
                case 0:
                    if (m2771s(i, obj)) {
                        c1240o.m2697c(i3, AbstractC1286r0.f4562c.mo2935e(m2752X & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (m2771s(i, obj)) {
                        c1240o.m2701g(i3, AbstractC1286r0.f4562c.mo2936f(m2752X & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (m2771s(i, obj)) {
                        c1240o.m2704j(i3, AbstractC1286r0.f4562c.m2947h(m2752X & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (m2771s(i, obj)) {
                        c1240o.m2711q(i3, AbstractC1286r0.f4562c.m2947h(m2752X & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (m2771s(i, obj)) {
                        c1240o.m2703i(i3, AbstractC1286r0.f4562c.m2946g(m2752X & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (m2771s(i, obj)) {
                        c1240o.m2700f(i3, AbstractC1286r0.f4562c.m2947h(m2752X & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (m2771s(i, obj)) {
                        c1240o.m2699e(i3, AbstractC1286r0.f4562c.m2946g(m2752X & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case Platform.AIX /* 7 */:
                    if (m2771s(i, obj)) {
                        c1240o.m2695a(i3, AbstractC1286r0.f4562c.mo2933c(m2752X & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case Platform.ANDROID /* 8 */:
                    if (m2771s(i, obj)) {
                        m2732Z(i3, AbstractC1286r0.f4562c.m2948i(m2752X & 1048575, obj), c1240o);
                        break;
                    } else {
                        break;
                    }
                case Platform.GNU /* 9 */:
                    if (m2771s(i, obj)) {
                        c1240o.m2705k(i3, AbstractC1286r0.f4562c.m2948i(m2752X & 1048575, obj), m2768p(i));
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if (m2771s(i, obj)) {
                        c1240o.m2696b(i3, (AbstractC1269j) AbstractC1286r0.f4562c.m2948i(m2752X & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case Platform.NETBSD /* 11 */:
                    if (m2771s(i, obj)) {
                        c1240o.m2710p(i3, AbstractC1286r0.f4562c.m2946g(m2752X & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (m2771s(i, obj)) {
                        c1240o.m2698d(i3, AbstractC1286r0.f4562c.m2946g(m2752X & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (m2771s(i, obj)) {
                        c1240o.m2706l(i3, AbstractC1286r0.f4562c.m2946g(m2752X & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (m2771s(i, obj)) {
                        c1240o.m2707m(i3, AbstractC1286r0.f4562c.m2947h(m2752X & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case RoomSQLiteQuery.POOL_LIMIT /* 15 */:
                    if (m2771s(i, obj)) {
                        c1240o.m2708n(i3, AbstractC1286r0.f4562c.m2946g(m2752X & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case DLLCallback.DLL_FPTRS /* 16 */:
                    if (m2771s(i, obj)) {
                        c1240o.m2709o(i3, AbstractC1286r0.f4562c.m2947h(m2752X & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case 17:
                    if (m2771s(i, obj)) {
                        c1240o.m2702h(i3, AbstractC1286r0.f4562c.m2948i(m2752X & 1048575, obj), m2768p(i));
                        break;
                    } else {
                        break;
                    }
                case 18:
                    AbstractC1264g0.m2797F(iArr[i], (List) AbstractC1286r0.f4562c.m2948i(m2752X & 1048575, obj), c1240o, false);
                    break;
                case 19:
                    AbstractC1264g0.m2801J(iArr[i], (List) AbstractC1286r0.f4562c.m2948i(m2752X & 1048575, obj), c1240o, false);
                    break;
                case 20:
                    AbstractC1264g0.m2804M(iArr[i], (List) AbstractC1286r0.f4562c.m2948i(m2752X & 1048575, obj), c1240o, false);
                    break;
                case 21:
                    AbstractC1264g0.m2812U(iArr[i], (List) AbstractC1286r0.f4562c.m2948i(m2752X & 1048575, obj), c1240o, false);
                    break;
                case 22:
                    AbstractC1264g0.m2803L(iArr[i], (List) AbstractC1286r0.f4562c.m2948i(m2752X & 1048575, obj), c1240o, false);
                    break;
                case 23:
                    AbstractC1264g0.m2800I(iArr[i], (List) AbstractC1286r0.f4562c.m2948i(m2752X & 1048575, obj), c1240o, false);
                    break;
                case 24:
                    AbstractC1264g0.m2799H(iArr[i], (List) AbstractC1286r0.f4562c.m2948i(m2752X & 1048575, obj), c1240o, false);
                    break;
                case 25:
                    AbstractC1264g0.m2795D(iArr[i], (List) AbstractC1286r0.f4562c.m2948i(m2752X & 1048575, obj), c1240o, false);
                    break;
                case 26:
                    AbstractC1264g0.m2810S(iArr[i], (List) AbstractC1286r0.f4562c.m2948i(m2752X & 1048575, obj), c1240o);
                    break;
                case 27:
                    AbstractC1264g0.m2805N(iArr[i], (List) AbstractC1286r0.f4562c.m2948i(m2752X & 1048575, obj), c1240o, m2768p(i));
                    break;
                case 28:
                    AbstractC1264g0.m2796E(iArr[i], (List) AbstractC1286r0.f4562c.m2948i(m2752X & 1048575, obj), c1240o);
                    break;
                case 29:
                    AbstractC1264g0.m2811T(iArr[i], (List) AbstractC1286r0.f4562c.m2948i(m2752X & 1048575, obj), c1240o, false);
                    break;
                case 30:
                    AbstractC1264g0.m2798G(iArr[i], (List) AbstractC1286r0.f4562c.m2948i(m2752X & 1048575, obj), c1240o, false);
                    break;
                case 31:
                    AbstractC1264g0.m2806O(iArr[i], (List) AbstractC1286r0.f4562c.m2948i(m2752X & 1048575, obj), c1240o, false);
                    break;
                case 32:
                    AbstractC1264g0.m2807P(iArr[i], (List) AbstractC1286r0.f4562c.m2948i(m2752X & 1048575, obj), c1240o, false);
                    break;
                case 33:
                    AbstractC1264g0.m2808Q(iArr[i], (List) AbstractC1286r0.f4562c.m2948i(m2752X & 1048575, obj), c1240o, false);
                    break;
                case 34:
                    AbstractC1264g0.m2809R(iArr[i], (List) AbstractC1286r0.f4562c.m2948i(m2752X & 1048575, obj), c1240o, false);
                    break;
                case 35:
                    AbstractC1264g0.m2797F(iArr[i], (List) AbstractC1286r0.f4562c.m2948i(m2752X & 1048575, obj), c1240o, true);
                    break;
                case 36:
                    AbstractC1264g0.m2801J(iArr[i], (List) AbstractC1286r0.f4562c.m2948i(m2752X & 1048575, obj), c1240o, true);
                    break;
                case 37:
                    AbstractC1264g0.m2804M(iArr[i], (List) AbstractC1286r0.f4562c.m2948i(m2752X & 1048575, obj), c1240o, true);
                    break;
                case 38:
                    AbstractC1264g0.m2812U(iArr[i], (List) AbstractC1286r0.f4562c.m2948i(m2752X & 1048575, obj), c1240o, true);
                    break;
                case 39:
                    AbstractC1264g0.m2803L(iArr[i], (List) AbstractC1286r0.f4562c.m2948i(m2752X & 1048575, obj), c1240o, true);
                    break;
                case 40:
                    AbstractC1264g0.m2800I(iArr[i], (List) AbstractC1286r0.f4562c.m2948i(m2752X & 1048575, obj), c1240o, true);
                    break;
                case 41:
                    AbstractC1264g0.m2799H(iArr[i], (List) AbstractC1286r0.f4562c.m2948i(m2752X & 1048575, obj), c1240o, true);
                    break;
                case 42:
                    AbstractC1264g0.m2795D(iArr[i], (List) AbstractC1286r0.f4562c.m2948i(m2752X & 1048575, obj), c1240o, true);
                    break;
                case 43:
                    AbstractC1264g0.m2811T(iArr[i], (List) AbstractC1286r0.f4562c.m2948i(m2752X & 1048575, obj), c1240o, true);
                    break;
                case 44:
                    AbstractC1264g0.m2798G(iArr[i], (List) AbstractC1286r0.f4562c.m2948i(m2752X & 1048575, obj), c1240o, true);
                    break;
                case 45:
                    AbstractC1264g0.m2806O(iArr[i], (List) AbstractC1286r0.f4562c.m2948i(m2752X & 1048575, obj), c1240o, true);
                    break;
                case 46:
                    AbstractC1264g0.m2807P(iArr[i], (List) AbstractC1286r0.f4562c.m2948i(m2752X & 1048575, obj), c1240o, true);
                    break;
                case 47:
                    AbstractC1264g0.m2808Q(iArr[i], (List) AbstractC1286r0.f4562c.m2948i(m2752X & 1048575, obj), c1240o, true);
                    break;
                case 48:
                    AbstractC1264g0.m2809R(iArr[i], (List) AbstractC1286r0.f4562c.m2948i(m2752X & 1048575, obj), c1240o, true);
                    break;
                case 49:
                    AbstractC1264g0.m2802K(iArr[i], (List) AbstractC1286r0.f4562c.m2948i(m2752X & 1048575, obj), c1240o, m2768p(i));
                    break;
                case 50:
                    if (AbstractC1286r0.f4562c.m2948i(m2752X & 1048575, obj) != null) {
                        Object m2767o = m2767o(i);
                        this.f4485n.getClass();
                        AbstractC0087a.m253z(m2767o);
                        throw null;
                    }
                    break;
                case 51:
                    if (m2772u(i3, i, obj)) {
                        c1240o.m2697c(i3, ((Double) AbstractC1286r0.f4562c.m2948i(m2752X & 1048575, obj)).doubleValue());
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (m2772u(i3, i, obj)) {
                        c1240o.m2701g(i3, ((Float) AbstractC1286r0.f4562c.m2948i(m2752X & 1048575, obj)).floatValue());
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (m2772u(i3, i, obj)) {
                        c1240o.m2704j(i3, m2729G(m2752X & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (m2772u(i3, i, obj)) {
                        c1240o.m2711q(i3, m2729G(m2752X & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (m2772u(i3, i, obj)) {
                        c1240o.m2703i(i3, m2728F(m2752X & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (m2772u(i3, i, obj)) {
                        c1240o.m2700f(i3, m2729G(m2752X & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (m2772u(i3, i, obj)) {
                        c1240o.m2699e(i3, m2728F(m2752X & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (m2772u(i3, i, obj)) {
                        c1240o.m2695a(i3, ((Boolean) AbstractC1286r0.f4562c.m2948i(m2752X & 1048575, obj)).booleanValue());
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (m2772u(i3, i, obj)) {
                        m2732Z(i3, AbstractC1286r0.f4562c.m2948i(m2752X & 1048575, obj), c1240o);
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (m2772u(i3, i, obj)) {
                        c1240o.m2705k(i3, AbstractC1286r0.f4562c.m2948i(m2752X & 1048575, obj), m2768p(i));
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (m2772u(i3, i, obj)) {
                        c1240o.m2696b(i3, (AbstractC1269j) AbstractC1286r0.f4562c.m2948i(m2752X & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (m2772u(i3, i, obj)) {
                        c1240o.m2710p(i3, m2728F(m2752X & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (m2772u(i3, i, obj)) {
                        c1240o.m2698d(i3, m2728F(m2752X & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case Function.THROW_LAST_ERROR /* 64 */:
                    if (m2772u(i3, i, obj)) {
                        c1240o.m2706l(i3, m2728F(m2752X & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (m2772u(i3, i, obj)) {
                        c1240o.m2707m(i3, m2729G(m2752X & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (m2772u(i3, i, obj)) {
                        c1240o.m2708n(i3, m2728F(m2752X & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (m2772u(i3, i, obj)) {
                        c1240o.m2709o(i3, m2729G(m2752X & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (m2772u(i3, i, obj)) {
                        c1240o.m2702h(i3, AbstractC1286r0.f4562c.m2948i(m2752X & 1048575, obj), m2768p(i));
                        break;
                    } else {
                        break;
                    }
            }
        }
        this.f4484m.getClass();
        ((AbstractC1297z) obj).unknownFields.m2847e(c1240o);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC1262f0
    /* renamed from: h */
    public final Object mo2761h() {
        this.f4482k.getClass();
        return ((AbstractC1297z) this.f4476e).m3004s();
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x0216, code lost:
    
        if (r4 != false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00df, code lost:
    
        if (r4 != false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00e1, code lost:
    
        r8 = 1231;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00e2, code lost:
    
        r3 = r8 + r3;
     */
    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC1262f0
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int mo2762i(AbstractC1297z abstractC1297z) {
        int i;
        int m2675b;
        int i3;
        int[] iArr = this.f4472a;
        int length = iArr.length;
        int i4 = 0;
        for (int i5 = 0; i5 < length; i5 += 3) {
            int m2752X = m2752X(i5);
            int i6 = iArr[i5];
            long j = 1048575 & m2752X;
            int i7 = 1237;
            int i8 = 37;
            switch (m2731W(m2752X)) {
                case 0:
                    i = i4 * 53;
                    m2675b = AbstractC1229D.m2675b(Double.doubleToLongBits(AbstractC1286r0.f4562c.mo2935e(j, abstractC1297z)));
                    i4 = m2675b + i;
                    break;
                case 1:
                    i = i4 * 53;
                    m2675b = Float.floatToIntBits(AbstractC1286r0.f4562c.mo2936f(j, abstractC1297z));
                    i4 = m2675b + i;
                    break;
                case 2:
                    i = i4 * 53;
                    m2675b = AbstractC1229D.m2675b(AbstractC1286r0.f4562c.m2947h(j, abstractC1297z));
                    i4 = m2675b + i;
                    break;
                case 3:
                    i = i4 * 53;
                    m2675b = AbstractC1229D.m2675b(AbstractC1286r0.f4562c.m2947h(j, abstractC1297z));
                    i4 = m2675b + i;
                    break;
                case 4:
                    i = i4 * 53;
                    m2675b = AbstractC1286r0.f4562c.m2946g(j, abstractC1297z);
                    i4 = m2675b + i;
                    break;
                case 5:
                    i = i4 * 53;
                    m2675b = AbstractC1229D.m2675b(AbstractC1286r0.f4562c.m2947h(j, abstractC1297z));
                    i4 = m2675b + i;
                    break;
                case 6:
                    i = i4 * 53;
                    m2675b = AbstractC1286r0.f4562c.m2946g(j, abstractC1297z);
                    i4 = m2675b + i;
                    break;
                case Platform.AIX /* 7 */:
                    i3 = i4 * 53;
                    boolean mo2933c = AbstractC1286r0.f4562c.mo2933c(j, abstractC1297z);
                    Charset charset = AbstractC1229D.f4444a;
                    break;
                case Platform.ANDROID /* 8 */:
                    i = i4 * 53;
                    m2675b = ((String) AbstractC1286r0.f4562c.m2948i(j, abstractC1297z)).hashCode();
                    i4 = m2675b + i;
                    break;
                case Platform.GNU /* 9 */:
                    Object m2948i = AbstractC1286r0.f4562c.m2948i(j, abstractC1297z);
                    if (m2948i != null) {
                        i8 = m2948i.hashCode();
                    }
                    i4 = (i4 * 53) + i8;
                    break;
                case 10:
                    i = i4 * 53;
                    m2675b = AbstractC1286r0.f4562c.m2948i(j, abstractC1297z).hashCode();
                    i4 = m2675b + i;
                    break;
                case Platform.NETBSD /* 11 */:
                    i = i4 * 53;
                    m2675b = AbstractC1286r0.f4562c.m2946g(j, abstractC1297z);
                    i4 = m2675b + i;
                    break;
                case 12:
                    i = i4 * 53;
                    m2675b = AbstractC1286r0.f4562c.m2946g(j, abstractC1297z);
                    i4 = m2675b + i;
                    break;
                case 13:
                    i = i4 * 53;
                    m2675b = AbstractC1286r0.f4562c.m2946g(j, abstractC1297z);
                    i4 = m2675b + i;
                    break;
                case 14:
                    i = i4 * 53;
                    m2675b = AbstractC1229D.m2675b(AbstractC1286r0.f4562c.m2947h(j, abstractC1297z));
                    i4 = m2675b + i;
                    break;
                case RoomSQLiteQuery.POOL_LIMIT /* 15 */:
                    i = i4 * 53;
                    m2675b = AbstractC1286r0.f4562c.m2946g(j, abstractC1297z);
                    i4 = m2675b + i;
                    break;
                case DLLCallback.DLL_FPTRS /* 16 */:
                    i = i4 * 53;
                    m2675b = AbstractC1229D.m2675b(AbstractC1286r0.f4562c.m2947h(j, abstractC1297z));
                    i4 = m2675b + i;
                    break;
                case 17:
                    Object m2948i2 = AbstractC1286r0.f4562c.m2948i(j, abstractC1297z);
                    if (m2948i2 != null) {
                        i8 = m2948i2.hashCode();
                    }
                    i4 = (i4 * 53) + i8;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i = i4 * 53;
                    m2675b = AbstractC1286r0.f4562c.m2948i(j, abstractC1297z).hashCode();
                    i4 = m2675b + i;
                    break;
                case 50:
                    i = i4 * 53;
                    m2675b = AbstractC1286r0.f4562c.m2948i(j, abstractC1297z).hashCode();
                    i4 = m2675b + i;
                    break;
                case 51:
                    if (m2772u(i6, i5, abstractC1297z)) {
                        i = i4 * 53;
                        m2675b = AbstractC1229D.m2675b(Double.doubleToLongBits(((Double) AbstractC1286r0.f4562c.m2948i(j, abstractC1297z)).doubleValue()));
                        i4 = m2675b + i;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (m2772u(i6, i5, abstractC1297z)) {
                        i = i4 * 53;
                        m2675b = Float.floatToIntBits(((Float) AbstractC1286r0.f4562c.m2948i(j, abstractC1297z)).floatValue());
                        i4 = m2675b + i;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (m2772u(i6, i5, abstractC1297z)) {
                        i = i4 * 53;
                        m2675b = AbstractC1229D.m2675b(m2729G(j, abstractC1297z));
                        i4 = m2675b + i;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (m2772u(i6, i5, abstractC1297z)) {
                        i = i4 * 53;
                        m2675b = AbstractC1229D.m2675b(m2729G(j, abstractC1297z));
                        i4 = m2675b + i;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (m2772u(i6, i5, abstractC1297z)) {
                        i = i4 * 53;
                        m2675b = m2728F(j, abstractC1297z);
                        i4 = m2675b + i;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (m2772u(i6, i5, abstractC1297z)) {
                        i = i4 * 53;
                        m2675b = AbstractC1229D.m2675b(m2729G(j, abstractC1297z));
                        i4 = m2675b + i;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (m2772u(i6, i5, abstractC1297z)) {
                        i = i4 * 53;
                        m2675b = m2728F(j, abstractC1297z);
                        i4 = m2675b + i;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (m2772u(i6, i5, abstractC1297z)) {
                        i3 = i4 * 53;
                        boolean booleanValue = ((Boolean) AbstractC1286r0.f4562c.m2948i(j, abstractC1297z)).booleanValue();
                        Charset charset2 = AbstractC1229D.f4444a;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (m2772u(i6, i5, abstractC1297z)) {
                        i = i4 * 53;
                        m2675b = ((String) AbstractC1286r0.f4562c.m2948i(j, abstractC1297z)).hashCode();
                        i4 = m2675b + i;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (m2772u(i6, i5, abstractC1297z)) {
                        i = i4 * 53;
                        m2675b = AbstractC1286r0.f4562c.m2948i(j, abstractC1297z).hashCode();
                        i4 = m2675b + i;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (m2772u(i6, i5, abstractC1297z)) {
                        i = i4 * 53;
                        m2675b = AbstractC1286r0.f4562c.m2948i(j, abstractC1297z).hashCode();
                        i4 = m2675b + i;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (m2772u(i6, i5, abstractC1297z)) {
                        i = i4 * 53;
                        m2675b = m2728F(j, abstractC1297z);
                        i4 = m2675b + i;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (m2772u(i6, i5, abstractC1297z)) {
                        i = i4 * 53;
                        m2675b = m2728F(j, abstractC1297z);
                        i4 = m2675b + i;
                        break;
                    } else {
                        break;
                    }
                case Function.THROW_LAST_ERROR /* 64 */:
                    if (m2772u(i6, i5, abstractC1297z)) {
                        i = i4 * 53;
                        m2675b = m2728F(j, abstractC1297z);
                        i4 = m2675b + i;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (m2772u(i6, i5, abstractC1297z)) {
                        i = i4 * 53;
                        m2675b = AbstractC1229D.m2675b(m2729G(j, abstractC1297z));
                        i4 = m2675b + i;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (m2772u(i6, i5, abstractC1297z)) {
                        i = i4 * 53;
                        m2675b = m2728F(j, abstractC1297z);
                        i4 = m2675b + i;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (m2772u(i6, i5, abstractC1297z)) {
                        i = i4 * 53;
                        m2675b = AbstractC1229D.m2675b(m2729G(j, abstractC1297z));
                        i4 = m2675b + i;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (m2772u(i6, i5, abstractC1297z)) {
                        i = i4 * 53;
                        m2675b = AbstractC1286r0.f4562c.m2948i(j, abstractC1297z).hashCode();
                        i4 = m2675b + i;
                        break;
                    } else {
                        break;
                    }
            }
        }
        this.f4484m.getClass();
        return abstractC1297z.unknownFields.hashCode() + (i4 * 53);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC1262f0
    /* renamed from: j */
    public final void mo2763j(Object obj) {
        if (m2734t(obj)) {
            if (obj instanceof AbstractC1297z) {
                AbstractC1297z abstractC1297z = (AbstractC1297z) obj;
                abstractC1297z.m2997i();
                abstractC1297z.m2996h();
                abstractC1297z.m3002q();
            }
            int length = this.f4472a.length;
            for (int i = 0; i < length; i += 3) {
                int m2752X = m2752X(i);
                long j = 1048575 & m2752X;
                int m2731W = m2731W(m2752X);
                if (m2731W != 9) {
                    switch (m2731W) {
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                        case 40:
                        case 41:
                        case 42:
                        case 43:
                        case 44:
                        case 45:
                        case 46:
                        case 47:
                        case 48:
                        case 49:
                            this.f4483l.mo2688a(j, obj);
                            break;
                        case 50:
                            Unsafe unsafe = f4471p;
                            Object object = unsafe.getObject(obj, j);
                            if (object != null) {
                                this.f4485n.getClass();
                                C1242Q.m2720f(object);
                                unsafe.putObject(obj, j, object);
                                break;
                            } else {
                                break;
                            }
                    }
                }
                if (m2771s(i, obj)) {
                    m2768p(i).mo2763j(f4471p.getObject(obj, j));
                }
            }
            this.f4484m.getClass();
            C1270j0.m2852b(obj);
        }
    }

    /* renamed from: k */
    public final boolean m2764k(AbstractC1297z abstractC1297z, Object obj, int i) {
        return m2771s(i, abstractC1297z) == m2771s(i, obj);
    }

    /* renamed from: m */
    public final void m2765m(Object obj, int i, Object obj2) {
        int i3 = this.f4472a[i];
        if (AbstractC1286r0.f4562c.m2948i(m2752X(i) & 1048575, obj) == null) {
            return;
        }
        m2766n(i);
    }

    /* renamed from: n */
    public final void m2766n(int i) {
        if (this.f4473b[((i / 3) * 2) + 1] != null) {
            throw new ClassCastException();
        }
    }

    /* renamed from: o */
    public final Object m2767o(int i) {
        return this.f4473b[(i / 3) * 2];
    }

    /* renamed from: p */
    public final InterfaceC1262f0 m2768p(int i) {
        int i3 = (i / 3) * 2;
        Object[] objArr = this.f4473b;
        InterfaceC1262f0 interfaceC1262f0 = (InterfaceC1262f0) objArr[i3];
        if (interfaceC1262f0 != null) {
            return interfaceC1262f0;
        }
        InterfaceC1262f0 m2785a = C1256c0.f4494c.m2785a((Class) objArr[i3 + 1]);
        objArr[i3] = m2785a;
        return m2785a;
    }

    /* renamed from: q */
    public final int m2769q(AbstractC1297z abstractC1297z) {
        int i;
        int m2901X;
        int m2899V;
        Unsafe unsafe = f4471p;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (true) {
            int[] iArr = this.f4472a;
            if (i3 >= iArr.length) {
                this.f4484m.getClass();
                return abstractC1297z.unknownFields.m2845b() + i4;
            }
            int m2752X = m2752X(i3);
            int i7 = iArr[i3];
            int m2731W = m2731W(m2752X);
            if (m2731W <= 17) {
                int i8 = iArr[i3 + 2];
                int i9 = i8 & 1048575;
                i = 1 << (i8 >>> 20);
                if (i9 != i6) {
                    i5 = unsafe.getInt(abstractC1297z, i9);
                    i6 = i9;
                }
            } else {
                i = 0;
            }
            long j = m2752X & 1048575;
            switch (m2731W) {
                case 0:
                    if ((i & i5) == 0) {
                        break;
                    } else {
                        m2901X = C1277n.m2901X(i7);
                        i4 += m2901X;
                        break;
                    }
                case 1:
                    if ((i & i5) == 0) {
                        break;
                    } else {
                        m2901X = C1277n.m2905b0(i7);
                        i4 += m2901X;
                        break;
                    }
                case 2:
                    if ((i & i5) == 0) {
                        break;
                    } else {
                        m2901X = C1277n.m2909f0(i7, unsafe.getLong(abstractC1297z, j));
                        i4 += m2901X;
                        break;
                    }
                case 3:
                    if ((i & i5) == 0) {
                        break;
                    } else {
                        m2901X = C1277n.m2919p0(i7, unsafe.getLong(abstractC1297z, j));
                        i4 += m2901X;
                        break;
                    }
                case 4:
                    if ((i & i5) == 0) {
                        break;
                    } else {
                        m2901X = C1277n.m2907d0(i7, unsafe.getInt(abstractC1297z, j));
                        i4 += m2901X;
                        break;
                    }
                case 5:
                    if ((i & i5) == 0) {
                        break;
                    } else {
                        m2901X = C1277n.m2904a0(i7);
                        i4 += m2901X;
                        break;
                    }
                case 6:
                    if ((i & i5) == 0) {
                        break;
                    } else {
                        m2901X = C1277n.m2903Z(i7);
                        i4 += m2901X;
                        break;
                    }
                case Platform.AIX /* 7 */:
                    if ((i & i5) == 0) {
                        break;
                    } else {
                        m2901X = C1277n.m2898U(i7);
                        i4 += m2901X;
                        break;
                    }
                case Platform.ANDROID /* 8 */:
                    if ((i & i5) == 0) {
                        break;
                    } else {
                        Object object = unsafe.getObject(abstractC1297z, j);
                        m2899V = object instanceof AbstractC1269j ? C1277n.m2899V(i7, (AbstractC1269j) object) : C1277n.m2914k0(i7, (String) object);
                        i4 = m2899V + i4;
                        break;
                    }
                case Platform.GNU /* 9 */:
                    if ((i & i5) == 0) {
                        break;
                    } else {
                        m2901X = AbstractC1264g0.m2827o(i7, unsafe.getObject(abstractC1297z, j), m2768p(i3));
                        i4 += m2901X;
                        break;
                    }
                case 10:
                    if ((i & i5) == 0) {
                        break;
                    } else {
                        m2901X = C1277n.m2899V(i7, (AbstractC1269j) unsafe.getObject(abstractC1297z, j));
                        i4 += m2901X;
                        break;
                    }
                case Platform.NETBSD /* 11 */:
                    if ((i & i5) == 0) {
                        break;
                    } else {
                        m2901X = C1277n.m2917n0(i7, unsafe.getInt(abstractC1297z, j));
                        i4 += m2901X;
                        break;
                    }
                case 12:
                    if ((i & i5) == 0) {
                        break;
                    } else {
                        m2901X = C1277n.m2902Y(i7, unsafe.getInt(abstractC1297z, j));
                        i4 += m2901X;
                        break;
                    }
                case 13:
                    if ((i & i5) == 0) {
                        break;
                    } else {
                        m2901X = C1277n.m2910g0(i7);
                        i4 += m2901X;
                        break;
                    }
                case 14:
                    if ((i & i5) == 0) {
                        break;
                    } else {
                        m2901X = C1277n.m2911h0(i7);
                        i4 += m2901X;
                        break;
                    }
                case RoomSQLiteQuery.POOL_LIMIT /* 15 */:
                    if ((i & i5) == 0) {
                        break;
                    } else {
                        m2901X = C1277n.m2912i0(i7, unsafe.getInt(abstractC1297z, j));
                        i4 += m2901X;
                        break;
                    }
                case DLLCallback.DLL_FPTRS /* 16 */:
                    if ((i & i5) == 0) {
                        break;
                    } else {
                        m2901X = C1277n.m2913j0(i7, unsafe.getLong(abstractC1297z, j));
                        i4 += m2901X;
                        break;
                    }
                case 17:
                    if ((i & i5) == 0) {
                        break;
                    } else {
                        m2901X = C1277n.m2906c0(i7, (AbstractC1251a) unsafe.getObject(abstractC1297z, j), m2768p(i3));
                        i4 += m2901X;
                        break;
                    }
                case 18:
                    m2901X = AbstractC1264g0.m2820h((List) unsafe.getObject(abstractC1297z, j), i7);
                    i4 += m2901X;
                    break;
                case 19:
                    m2901X = AbstractC1264g0.m2818f((List) unsafe.getObject(abstractC1297z, j), i7);
                    i4 += m2901X;
                    break;
                case 20:
                    m2901X = AbstractC1264g0.m2825m((List) unsafe.getObject(abstractC1297z, j), i7);
                    i4 += m2901X;
                    break;
                case 21:
                    m2901X = AbstractC1264g0.m2836x((List) unsafe.getObject(abstractC1297z, j), i7);
                    i4 += m2901X;
                    break;
                case 22:
                    m2901X = AbstractC1264g0.m2823k((List) unsafe.getObject(abstractC1297z, j), i7);
                    i4 += m2901X;
                    break;
                case 23:
                    m2901X = AbstractC1264g0.m2820h((List) unsafe.getObject(abstractC1297z, j), i7);
                    i4 += m2901X;
                    break;
                case 24:
                    m2901X = AbstractC1264g0.m2818f((List) unsafe.getObject(abstractC1297z, j), i7);
                    i4 += m2901X;
                    break;
                case 25:
                    m2901X = AbstractC1264g0.m2813a((List) unsafe.getObject(abstractC1297z, j), i7);
                    i4 += m2901X;
                    break;
                case 26:
                    m2901X = AbstractC1264g0.m2833u((List) unsafe.getObject(abstractC1297z, j), i7);
                    i4 += m2901X;
                    break;
                case 27:
                    m2901X = AbstractC1264g0.m2828p(i7, (List) unsafe.getObject(abstractC1297z, j), m2768p(i3));
                    i4 += m2901X;
                    break;
                case 28:
                    m2901X = AbstractC1264g0.m2815c((List) unsafe.getObject(abstractC1297z, j), i7);
                    i4 += m2901X;
                    break;
                case 29:
                    m2901X = AbstractC1264g0.m2834v((List) unsafe.getObject(abstractC1297z, j), i7);
                    i4 += m2901X;
                    break;
                case 30:
                    m2901X = AbstractC1264g0.m2816d((List) unsafe.getObject(abstractC1297z, j), i7);
                    i4 += m2901X;
                    break;
                case 31:
                    m2901X = AbstractC1264g0.m2818f((List) unsafe.getObject(abstractC1297z, j), i7);
                    i4 += m2901X;
                    break;
                case 32:
                    m2901X = AbstractC1264g0.m2820h((List) unsafe.getObject(abstractC1297z, j), i7);
                    i4 += m2901X;
                    break;
                case 33:
                    m2901X = AbstractC1264g0.m2829q((List) unsafe.getObject(abstractC1297z, j), i7);
                    i4 += m2901X;
                    break;
                case 34:
                    m2901X = AbstractC1264g0.m2831s((List) unsafe.getObject(abstractC1297z, j), i7);
                    i4 += m2901X;
                    break;
                case 35:
                    int m2821i = AbstractC1264g0.m2821i((List) unsafe.getObject(abstractC1297z, j));
                    if (m2821i <= 0) {
                        break;
                    } else {
                        i4 = AbstractC0087a.m233f(m2821i, C1277n.m2916m0(i7), m2821i, i4);
                        break;
                    }
                case 36:
                    int m2819g = AbstractC1264g0.m2819g((List) unsafe.getObject(abstractC1297z, j));
                    if (m2819g <= 0) {
                        break;
                    } else {
                        i4 = AbstractC0087a.m233f(m2819g, C1277n.m2916m0(i7), m2819g, i4);
                        break;
                    }
                case 37:
                    int m2826n = AbstractC1264g0.m2826n((List) unsafe.getObject(abstractC1297z, j));
                    if (m2826n <= 0) {
                        break;
                    } else {
                        i4 = AbstractC0087a.m233f(m2826n, C1277n.m2916m0(i7), m2826n, i4);
                        break;
                    }
                case 38:
                    int m2837y = AbstractC1264g0.m2837y((List) unsafe.getObject(abstractC1297z, j));
                    if (m2837y <= 0) {
                        break;
                    } else {
                        i4 = AbstractC0087a.m233f(m2837y, C1277n.m2916m0(i7), m2837y, i4);
                        break;
                    }
                case 39:
                    int m2824l = AbstractC1264g0.m2824l((List) unsafe.getObject(abstractC1297z, j));
                    if (m2824l <= 0) {
                        break;
                    } else {
                        i4 = AbstractC0087a.m233f(m2824l, C1277n.m2916m0(i7), m2824l, i4);
                        break;
                    }
                case 40:
                    int m2821i2 = AbstractC1264g0.m2821i((List) unsafe.getObject(abstractC1297z, j));
                    if (m2821i2 <= 0) {
                        break;
                    } else {
                        i4 = AbstractC0087a.m233f(m2821i2, C1277n.m2916m0(i7), m2821i2, i4);
                        break;
                    }
                case 41:
                    int m2819g2 = AbstractC1264g0.m2819g((List) unsafe.getObject(abstractC1297z, j));
                    if (m2819g2 <= 0) {
                        break;
                    } else {
                        i4 = AbstractC0087a.m233f(m2819g2, C1277n.m2916m0(i7), m2819g2, i4);
                        break;
                    }
                case 42:
                    int m2814b = AbstractC1264g0.m2814b((List) unsafe.getObject(abstractC1297z, j));
                    if (m2814b <= 0) {
                        break;
                    } else {
                        i4 = AbstractC0087a.m233f(m2814b, C1277n.m2916m0(i7), m2814b, i4);
                        break;
                    }
                case 43:
                    int m2835w = AbstractC1264g0.m2835w((List) unsafe.getObject(abstractC1297z, j));
                    if (m2835w <= 0) {
                        break;
                    } else {
                        i4 = AbstractC0087a.m233f(m2835w, C1277n.m2916m0(i7), m2835w, i4);
                        break;
                    }
                case 44:
                    int m2817e = AbstractC1264g0.m2817e((List) unsafe.getObject(abstractC1297z, j));
                    if (m2817e <= 0) {
                        break;
                    } else {
                        i4 = AbstractC0087a.m233f(m2817e, C1277n.m2916m0(i7), m2817e, i4);
                        break;
                    }
                case 45:
                    int m2819g3 = AbstractC1264g0.m2819g((List) unsafe.getObject(abstractC1297z, j));
                    if (m2819g3 <= 0) {
                        break;
                    } else {
                        i4 = AbstractC0087a.m233f(m2819g3, C1277n.m2916m0(i7), m2819g3, i4);
                        break;
                    }
                case 46:
                    int m2821i3 = AbstractC1264g0.m2821i((List) unsafe.getObject(abstractC1297z, j));
                    if (m2821i3 <= 0) {
                        break;
                    } else {
                        i4 = AbstractC0087a.m233f(m2821i3, C1277n.m2916m0(i7), m2821i3, i4);
                        break;
                    }
                case 47:
                    int m2830r = AbstractC1264g0.m2830r((List) unsafe.getObject(abstractC1297z, j));
                    if (m2830r <= 0) {
                        break;
                    } else {
                        i4 = AbstractC0087a.m233f(m2830r, C1277n.m2916m0(i7), m2830r, i4);
                        break;
                    }
                case 48:
                    int m2832t = AbstractC1264g0.m2832t((List) unsafe.getObject(abstractC1297z, j));
                    if (m2832t <= 0) {
                        break;
                    } else {
                        i4 = AbstractC0087a.m233f(m2832t, C1277n.m2916m0(i7), m2832t, i4);
                        break;
                    }
                case 49:
                    m2901X = AbstractC1264g0.m2822j(i7, (List) unsafe.getObject(abstractC1297z, j), m2768p(i3));
                    i4 += m2901X;
                    break;
                case 50:
                    Object object2 = unsafe.getObject(abstractC1297z, j);
                    Object m2767o = m2767o(i3);
                    this.f4485n.getClass();
                    C1242Q.m2716b(object2, m2767o);
                    break;
                case 51:
                    if (!m2772u(i7, i3, abstractC1297z)) {
                        break;
                    } else {
                        m2901X = C1277n.m2901X(i7);
                        i4 += m2901X;
                        break;
                    }
                case 52:
                    if (!m2772u(i7, i3, abstractC1297z)) {
                        break;
                    } else {
                        m2901X = C1277n.m2905b0(i7);
                        i4 += m2901X;
                        break;
                    }
                case 53:
                    if (!m2772u(i7, i3, abstractC1297z)) {
                        break;
                    } else {
                        m2901X = C1277n.m2909f0(i7, m2729G(j, abstractC1297z));
                        i4 += m2901X;
                        break;
                    }
                case 54:
                    if (!m2772u(i7, i3, abstractC1297z)) {
                        break;
                    } else {
                        m2901X = C1277n.m2919p0(i7, m2729G(j, abstractC1297z));
                        i4 += m2901X;
                        break;
                    }
                case 55:
                    if (!m2772u(i7, i3, abstractC1297z)) {
                        break;
                    } else {
                        m2901X = C1277n.m2907d0(i7, m2728F(j, abstractC1297z));
                        i4 += m2901X;
                        break;
                    }
                case 56:
                    if (!m2772u(i7, i3, abstractC1297z)) {
                        break;
                    } else {
                        m2901X = C1277n.m2904a0(i7);
                        i4 += m2901X;
                        break;
                    }
                case 57:
                    if (!m2772u(i7, i3, abstractC1297z)) {
                        break;
                    } else {
                        m2901X = C1277n.m2903Z(i7);
                        i4 += m2901X;
                        break;
                    }
                case 58:
                    if (!m2772u(i7, i3, abstractC1297z)) {
                        break;
                    } else {
                        m2901X = C1277n.m2898U(i7);
                        i4 += m2901X;
                        break;
                    }
                case 59:
                    if (!m2772u(i7, i3, abstractC1297z)) {
                        break;
                    } else {
                        Object object3 = unsafe.getObject(abstractC1297z, j);
                        m2899V = object3 instanceof AbstractC1269j ? C1277n.m2899V(i7, (AbstractC1269j) object3) : C1277n.m2914k0(i7, (String) object3);
                        i4 = m2899V + i4;
                        break;
                    }
                case 60:
                    if (!m2772u(i7, i3, abstractC1297z)) {
                        break;
                    } else {
                        m2901X = AbstractC1264g0.m2827o(i7, unsafe.getObject(abstractC1297z, j), m2768p(i3));
                        i4 += m2901X;
                        break;
                    }
                case 61:
                    if (!m2772u(i7, i3, abstractC1297z)) {
                        break;
                    } else {
                        m2901X = C1277n.m2899V(i7, (AbstractC1269j) unsafe.getObject(abstractC1297z, j));
                        i4 += m2901X;
                        break;
                    }
                case 62:
                    if (!m2772u(i7, i3, abstractC1297z)) {
                        break;
                    } else {
                        m2901X = C1277n.m2917n0(i7, m2728F(j, abstractC1297z));
                        i4 += m2901X;
                        break;
                    }
                case 63:
                    if (!m2772u(i7, i3, abstractC1297z)) {
                        break;
                    } else {
                        m2901X = C1277n.m2902Y(i7, m2728F(j, abstractC1297z));
                        i4 += m2901X;
                        break;
                    }
                case Function.THROW_LAST_ERROR /* 64 */:
                    if (!m2772u(i7, i3, abstractC1297z)) {
                        break;
                    } else {
                        m2901X = C1277n.m2910g0(i7);
                        i4 += m2901X;
                        break;
                    }
                case 65:
                    if (!m2772u(i7, i3, abstractC1297z)) {
                        break;
                    } else {
                        m2901X = C1277n.m2911h0(i7);
                        i4 += m2901X;
                        break;
                    }
                case 66:
                    if (!m2772u(i7, i3, abstractC1297z)) {
                        break;
                    } else {
                        m2901X = C1277n.m2912i0(i7, m2728F(j, abstractC1297z));
                        i4 += m2901X;
                        break;
                    }
                case 67:
                    if (!m2772u(i7, i3, abstractC1297z)) {
                        break;
                    } else {
                        m2901X = C1277n.m2913j0(i7, m2729G(j, abstractC1297z));
                        i4 += m2901X;
                        break;
                    }
                case 68:
                    if (!m2772u(i7, i3, abstractC1297z)) {
                        break;
                    } else {
                        m2901X = C1277n.m2906c0(i7, (AbstractC1251a) unsafe.getObject(abstractC1297z, j), m2768p(i3));
                        i4 += m2901X;
                        break;
                    }
            }
            i3 += 3;
        }
    }

    /* renamed from: r */
    public final int m2770r(AbstractC1297z abstractC1297z) {
        int m2901X;
        Unsafe unsafe = f4471p;
        int i = 0;
        int i3 = 0;
        while (true) {
            int[] iArr = this.f4472a;
            if (i >= iArr.length) {
                this.f4484m.getClass();
                return abstractC1297z.unknownFields.m2845b() + i3;
            }
            int m2752X = m2752X(i);
            int m2731W = m2731W(m2752X);
            int i4 = iArr[i];
            long j = m2752X & 1048575;
            if (m2731W >= EnumC1291u.f4570c.m2977a() && m2731W <= EnumC1291u.f4571d.m2977a()) {
                int i5 = iArr[i + 2];
            }
            switch (m2731W) {
                case 0:
                    if (!m2771s(i, abstractC1297z)) {
                        break;
                    } else {
                        m2901X = C1277n.m2901X(i4);
                        break;
                    }
                case 1:
                    if (!m2771s(i, abstractC1297z)) {
                        break;
                    } else {
                        m2901X = C1277n.m2905b0(i4);
                        break;
                    }
                case 2:
                    if (!m2771s(i, abstractC1297z)) {
                        break;
                    } else {
                        m2901X = C1277n.m2909f0(i4, AbstractC1286r0.m2964k(abstractC1297z, j));
                        break;
                    }
                case 3:
                    if (!m2771s(i, abstractC1297z)) {
                        break;
                    } else {
                        m2901X = C1277n.m2919p0(i4, AbstractC1286r0.m2964k(abstractC1297z, j));
                        break;
                    }
                case 4:
                    if (!m2771s(i, abstractC1297z)) {
                        break;
                    } else {
                        m2901X = C1277n.m2907d0(i4, AbstractC1286r0.m2963j(abstractC1297z, j));
                        break;
                    }
                case 5:
                    if (!m2771s(i, abstractC1297z)) {
                        break;
                    } else {
                        m2901X = C1277n.m2904a0(i4);
                        break;
                    }
                case 6:
                    if (!m2771s(i, abstractC1297z)) {
                        break;
                    } else {
                        m2901X = C1277n.m2903Z(i4);
                        break;
                    }
                case Platform.AIX /* 7 */:
                    if (!m2771s(i, abstractC1297z)) {
                        break;
                    } else {
                        m2901X = C1277n.m2898U(i4);
                        break;
                    }
                case Platform.ANDROID /* 8 */:
                    if (!m2771s(i, abstractC1297z)) {
                        break;
                    } else {
                        Object m2965l = AbstractC1286r0.m2965l(abstractC1297z, j);
                        if (!(m2965l instanceof AbstractC1269j)) {
                            m2901X = C1277n.m2914k0(i4, (String) m2965l);
                            break;
                        } else {
                            m2901X = C1277n.m2899V(i4, (AbstractC1269j) m2965l);
                            break;
                        }
                    }
                case Platform.GNU /* 9 */:
                    if (!m2771s(i, abstractC1297z)) {
                        break;
                    } else {
                        m2901X = AbstractC1264g0.m2827o(i4, AbstractC1286r0.m2965l(abstractC1297z, j), m2768p(i));
                        break;
                    }
                case 10:
                    if (!m2771s(i, abstractC1297z)) {
                        break;
                    } else {
                        m2901X = C1277n.m2899V(i4, (AbstractC1269j) AbstractC1286r0.m2965l(abstractC1297z, j));
                        break;
                    }
                case Platform.NETBSD /* 11 */:
                    if (!m2771s(i, abstractC1297z)) {
                        break;
                    } else {
                        m2901X = C1277n.m2917n0(i4, AbstractC1286r0.m2963j(abstractC1297z, j));
                        break;
                    }
                case 12:
                    if (!m2771s(i, abstractC1297z)) {
                        break;
                    } else {
                        m2901X = C1277n.m2902Y(i4, AbstractC1286r0.m2963j(abstractC1297z, j));
                        break;
                    }
                case 13:
                    if (!m2771s(i, abstractC1297z)) {
                        break;
                    } else {
                        m2901X = C1277n.m2910g0(i4);
                        break;
                    }
                case 14:
                    if (!m2771s(i, abstractC1297z)) {
                        break;
                    } else {
                        m2901X = C1277n.m2911h0(i4);
                        break;
                    }
                case RoomSQLiteQuery.POOL_LIMIT /* 15 */:
                    if (!m2771s(i, abstractC1297z)) {
                        break;
                    } else {
                        m2901X = C1277n.m2912i0(i4, AbstractC1286r0.m2963j(abstractC1297z, j));
                        break;
                    }
                case DLLCallback.DLL_FPTRS /* 16 */:
                    if (!m2771s(i, abstractC1297z)) {
                        break;
                    } else {
                        m2901X = C1277n.m2913j0(i4, AbstractC1286r0.m2964k(abstractC1297z, j));
                        break;
                    }
                case 17:
                    if (!m2771s(i, abstractC1297z)) {
                        break;
                    } else {
                        m2901X = C1277n.m2906c0(i4, (AbstractC1251a) AbstractC1286r0.m2965l(abstractC1297z, j), m2768p(i));
                        break;
                    }
                case 18:
                    m2901X = AbstractC1264g0.m2820h(m2735v(abstractC1297z, j), i4);
                    break;
                case 19:
                    m2901X = AbstractC1264g0.m2818f(m2735v(abstractC1297z, j), i4);
                    break;
                case 20:
                    m2901X = AbstractC1264g0.m2825m(m2735v(abstractC1297z, j), i4);
                    break;
                case 21:
                    m2901X = AbstractC1264g0.m2836x(m2735v(abstractC1297z, j), i4);
                    break;
                case 22:
                    m2901X = AbstractC1264g0.m2823k(m2735v(abstractC1297z, j), i4);
                    break;
                case 23:
                    m2901X = AbstractC1264g0.m2820h(m2735v(abstractC1297z, j), i4);
                    break;
                case 24:
                    m2901X = AbstractC1264g0.m2818f(m2735v(abstractC1297z, j), i4);
                    break;
                case 25:
                    m2901X = AbstractC1264g0.m2813a(m2735v(abstractC1297z, j), i4);
                    break;
                case 26:
                    m2901X = AbstractC1264g0.m2833u(m2735v(abstractC1297z, j), i4);
                    break;
                case 27:
                    m2901X = AbstractC1264g0.m2828p(i4, m2735v(abstractC1297z, j), m2768p(i));
                    break;
                case 28:
                    m2901X = AbstractC1264g0.m2815c(m2735v(abstractC1297z, j), i4);
                    break;
                case 29:
                    m2901X = AbstractC1264g0.m2834v(m2735v(abstractC1297z, j), i4);
                    break;
                case 30:
                    m2901X = AbstractC1264g0.m2816d(m2735v(abstractC1297z, j), i4);
                    break;
                case 31:
                    m2901X = AbstractC1264g0.m2818f(m2735v(abstractC1297z, j), i4);
                    break;
                case 32:
                    m2901X = AbstractC1264g0.m2820h(m2735v(abstractC1297z, j), i4);
                    break;
                case 33:
                    m2901X = AbstractC1264g0.m2829q(m2735v(abstractC1297z, j), i4);
                    break;
                case 34:
                    m2901X = AbstractC1264g0.m2831s(m2735v(abstractC1297z, j), i4);
                    break;
                case 35:
                    int m2821i = AbstractC1264g0.m2821i((List) unsafe.getObject(abstractC1297z, j));
                    if (m2821i > 0) {
                        i3 = AbstractC0087a.m233f(m2821i, C1277n.m2916m0(i4), m2821i, i3);
                        break;
                    } else {
                        continue;
                    }
                case 36:
                    int m2819g = AbstractC1264g0.m2819g((List) unsafe.getObject(abstractC1297z, j));
                    if (m2819g > 0) {
                        i3 = AbstractC0087a.m233f(m2819g, C1277n.m2916m0(i4), m2819g, i3);
                        break;
                    } else {
                        continue;
                    }
                case 37:
                    int m2826n = AbstractC1264g0.m2826n((List) unsafe.getObject(abstractC1297z, j));
                    if (m2826n > 0) {
                        i3 = AbstractC0087a.m233f(m2826n, C1277n.m2916m0(i4), m2826n, i3);
                        break;
                    } else {
                        continue;
                    }
                case 38:
                    int m2837y = AbstractC1264g0.m2837y((List) unsafe.getObject(abstractC1297z, j));
                    if (m2837y > 0) {
                        i3 = AbstractC0087a.m233f(m2837y, C1277n.m2916m0(i4), m2837y, i3);
                        break;
                    } else {
                        continue;
                    }
                case 39:
                    int m2824l = AbstractC1264g0.m2824l((List) unsafe.getObject(abstractC1297z, j));
                    if (m2824l > 0) {
                        i3 = AbstractC0087a.m233f(m2824l, C1277n.m2916m0(i4), m2824l, i3);
                        break;
                    } else {
                        continue;
                    }
                case 40:
                    int m2821i2 = AbstractC1264g0.m2821i((List) unsafe.getObject(abstractC1297z, j));
                    if (m2821i2 > 0) {
                        i3 = AbstractC0087a.m233f(m2821i2, C1277n.m2916m0(i4), m2821i2, i3);
                        break;
                    } else {
                        continue;
                    }
                case 41:
                    int m2819g2 = AbstractC1264g0.m2819g((List) unsafe.getObject(abstractC1297z, j));
                    if (m2819g2 > 0) {
                        i3 = AbstractC0087a.m233f(m2819g2, C1277n.m2916m0(i4), m2819g2, i3);
                        break;
                    } else {
                        continue;
                    }
                case 42:
                    int m2814b = AbstractC1264g0.m2814b((List) unsafe.getObject(abstractC1297z, j));
                    if (m2814b > 0) {
                        i3 = AbstractC0087a.m233f(m2814b, C1277n.m2916m0(i4), m2814b, i3);
                        break;
                    } else {
                        continue;
                    }
                case 43:
                    int m2835w = AbstractC1264g0.m2835w((List) unsafe.getObject(abstractC1297z, j));
                    if (m2835w > 0) {
                        i3 = AbstractC0087a.m233f(m2835w, C1277n.m2916m0(i4), m2835w, i3);
                        break;
                    } else {
                        continue;
                    }
                case 44:
                    int m2817e = AbstractC1264g0.m2817e((List) unsafe.getObject(abstractC1297z, j));
                    if (m2817e > 0) {
                        i3 = AbstractC0087a.m233f(m2817e, C1277n.m2916m0(i4), m2817e, i3);
                        break;
                    } else {
                        continue;
                    }
                case 45:
                    int m2819g3 = AbstractC1264g0.m2819g((List) unsafe.getObject(abstractC1297z, j));
                    if (m2819g3 > 0) {
                        i3 = AbstractC0087a.m233f(m2819g3, C1277n.m2916m0(i4), m2819g3, i3);
                        break;
                    } else {
                        continue;
                    }
                case 46:
                    int m2821i3 = AbstractC1264g0.m2821i((List) unsafe.getObject(abstractC1297z, j));
                    if (m2821i3 > 0) {
                        i3 = AbstractC0087a.m233f(m2821i3, C1277n.m2916m0(i4), m2821i3, i3);
                        break;
                    } else {
                        continue;
                    }
                case 47:
                    int m2830r = AbstractC1264g0.m2830r((List) unsafe.getObject(abstractC1297z, j));
                    if (m2830r > 0) {
                        i3 = AbstractC0087a.m233f(m2830r, C1277n.m2916m0(i4), m2830r, i3);
                        break;
                    } else {
                        continue;
                    }
                case 48:
                    int m2832t = AbstractC1264g0.m2832t((List) unsafe.getObject(abstractC1297z, j));
                    if (m2832t > 0) {
                        i3 = AbstractC0087a.m233f(m2832t, C1277n.m2916m0(i4), m2832t, i3);
                        break;
                    } else {
                        continue;
                    }
                case 49:
                    m2901X = AbstractC1264g0.m2822j(i4, m2735v(abstractC1297z, j), m2768p(i));
                    break;
                case 50:
                    Object m2965l2 = AbstractC1286r0.m2965l(abstractC1297z, j);
                    Object m2767o = m2767o(i);
                    this.f4485n.getClass();
                    C1242Q.m2716b(m2965l2, m2767o);
                    continue;
                case 51:
                    if (!m2772u(i4, i, abstractC1297z)) {
                        break;
                    } else {
                        m2901X = C1277n.m2901X(i4);
                        break;
                    }
                case 52:
                    if (!m2772u(i4, i, abstractC1297z)) {
                        break;
                    } else {
                        m2901X = C1277n.m2905b0(i4);
                        break;
                    }
                case 53:
                    if (!m2772u(i4, i, abstractC1297z)) {
                        break;
                    } else {
                        m2901X = C1277n.m2909f0(i4, m2729G(j, abstractC1297z));
                        break;
                    }
                case 54:
                    if (!m2772u(i4, i, abstractC1297z)) {
                        break;
                    } else {
                        m2901X = C1277n.m2919p0(i4, m2729G(j, abstractC1297z));
                        break;
                    }
                case 55:
                    if (!m2772u(i4, i, abstractC1297z)) {
                        break;
                    } else {
                        m2901X = C1277n.m2907d0(i4, m2728F(j, abstractC1297z));
                        break;
                    }
                case 56:
                    if (!m2772u(i4, i, abstractC1297z)) {
                        break;
                    } else {
                        m2901X = C1277n.m2904a0(i4);
                        break;
                    }
                case 57:
                    if (!m2772u(i4, i, abstractC1297z)) {
                        break;
                    } else {
                        m2901X = C1277n.m2903Z(i4);
                        break;
                    }
                case 58:
                    if (!m2772u(i4, i, abstractC1297z)) {
                        break;
                    } else {
                        m2901X = C1277n.m2898U(i4);
                        break;
                    }
                case 59:
                    if (!m2772u(i4, i, abstractC1297z)) {
                        break;
                    } else {
                        Object m2965l3 = AbstractC1286r0.m2965l(abstractC1297z, j);
                        if (!(m2965l3 instanceof AbstractC1269j)) {
                            m2901X = C1277n.m2914k0(i4, (String) m2965l3);
                            break;
                        } else {
                            m2901X = C1277n.m2899V(i4, (AbstractC1269j) m2965l3);
                            break;
                        }
                    }
                case 60:
                    if (!m2772u(i4, i, abstractC1297z)) {
                        break;
                    } else {
                        m2901X = AbstractC1264g0.m2827o(i4, AbstractC1286r0.m2965l(abstractC1297z, j), m2768p(i));
                        break;
                    }
                case 61:
                    if (!m2772u(i4, i, abstractC1297z)) {
                        break;
                    } else {
                        m2901X = C1277n.m2899V(i4, (AbstractC1269j) AbstractC1286r0.m2965l(abstractC1297z, j));
                        break;
                    }
                case 62:
                    if (!m2772u(i4, i, abstractC1297z)) {
                        break;
                    } else {
                        m2901X = C1277n.m2917n0(i4, m2728F(j, abstractC1297z));
                        break;
                    }
                case 63:
                    if (!m2772u(i4, i, abstractC1297z)) {
                        break;
                    } else {
                        m2901X = C1277n.m2902Y(i4, m2728F(j, abstractC1297z));
                        break;
                    }
                case Function.THROW_LAST_ERROR /* 64 */:
                    if (!m2772u(i4, i, abstractC1297z)) {
                        break;
                    } else {
                        m2901X = C1277n.m2910g0(i4);
                        break;
                    }
                case 65:
                    if (!m2772u(i4, i, abstractC1297z)) {
                        break;
                    } else {
                        m2901X = C1277n.m2911h0(i4);
                        break;
                    }
                case 66:
                    if (!m2772u(i4, i, abstractC1297z)) {
                        break;
                    } else {
                        m2901X = C1277n.m2912i0(i4, m2728F(j, abstractC1297z));
                        break;
                    }
                case 67:
                    if (!m2772u(i4, i, abstractC1297z)) {
                        break;
                    } else {
                        m2901X = C1277n.m2913j0(i4, m2729G(j, abstractC1297z));
                        break;
                    }
                case 68:
                    if (!m2772u(i4, i, abstractC1297z)) {
                        break;
                    } else {
                        m2901X = C1277n.m2906c0(i4, (AbstractC1251a) AbstractC1286r0.m2965l(abstractC1297z, j), m2768p(i));
                        break;
                    }
            }
            i3 = m2901X + i3;
            i += 3;
        }
    }

    /* renamed from: s */
    public final boolean m2771s(int i, Object obj) {
        int i3 = this.f4472a[i + 2];
        long j = i3 & 1048575;
        if (j != 1048575) {
            return ((1 << (i3 >>> 20)) & AbstractC1286r0.f4562c.m2946g(j, obj)) != 0;
        }
        int m2752X = m2752X(i);
        long j3 = m2752X & 1048575;
        switch (m2731W(m2752X)) {
            case 0:
                return Double.doubleToRawLongBits(AbstractC1286r0.f4562c.mo2935e(j3, obj)) != 0;
            case 1:
                return Float.floatToRawIntBits(AbstractC1286r0.f4562c.mo2936f(j3, obj)) != 0;
            case 2:
                return AbstractC1286r0.f4562c.m2947h(j3, obj) != 0;
            case 3:
                return AbstractC1286r0.f4562c.m2947h(j3, obj) != 0;
            case 4:
                return AbstractC1286r0.f4562c.m2946g(j3, obj) != 0;
            case 5:
                return AbstractC1286r0.f4562c.m2947h(j3, obj) != 0;
            case 6:
                return AbstractC1286r0.f4562c.m2946g(j3, obj) != 0;
            case Platform.AIX /* 7 */:
                return AbstractC1286r0.f4562c.mo2933c(j3, obj);
            case Platform.ANDROID /* 8 */:
                Object m2948i = AbstractC1286r0.f4562c.m2948i(j3, obj);
                if (m2948i instanceof String) {
                    return !((String) m2948i).isEmpty();
                }
                if (m2948i instanceof AbstractC1269j) {
                    return !AbstractC1269j.f4524c.equals(m2948i);
                }
                throw new IllegalArgumentException();
            case Platform.GNU /* 9 */:
                return AbstractC1286r0.f4562c.m2948i(j3, obj) != null;
            case 10:
                return !AbstractC1269j.f4524c.equals(AbstractC1286r0.f4562c.m2948i(j3, obj));
            case Platform.NETBSD /* 11 */:
                return AbstractC1286r0.f4562c.m2946g(j3, obj) != 0;
            case 12:
                return AbstractC1286r0.f4562c.m2946g(j3, obj) != 0;
            case 13:
                return AbstractC1286r0.f4562c.m2946g(j3, obj) != 0;
            case 14:
                return AbstractC1286r0.f4562c.m2947h(j3, obj) != 0;
            case RoomSQLiteQuery.POOL_LIMIT /* 15 */:
                return AbstractC1286r0.f4562c.m2946g(j3, obj) != 0;
            case DLLCallback.DLL_FPTRS /* 16 */:
                return AbstractC1286r0.f4562c.m2947h(j3, obj) != 0;
            case 17:
                return AbstractC1286r0.f4562c.m2948i(j3, obj) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    /* renamed from: u */
    public final boolean m2772u(int i, int i3, Object obj) {
        return AbstractC1286r0.f4562c.m2946g((long) (this.f4472a[i3 + 2] & 1048575), obj) == i;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x05dd A[Catch: all -> 0x0023, TryCatch #0 {all -> 0x0023, blocks: (B:3:0x0011, B:5:0x001a, B:7:0x001e, B:237:0x0043, B:239:0x0048, B:240:0x004c, B:10:0x0065, B:12:0x0069, B:184:0x0079, B:185:0x0085, B:198:0x00a0, B:200:0x00b7, B:202:0x00ce, B:204:0x00e5, B:206:0x00fc, B:208:0x0113, B:210:0x012d, B:212:0x0145, B:214:0x0155, B:216:0x016b, B:218:0x0173, B:220:0x018b, B:222:0x01a3, B:224:0x01bb, B:226:0x01d3, B:228:0x01eb, B:230:0x0203, B:232:0x021b, B:16:0x0233, B:18:0x023c, B:21:0x05d8, B:23:0x05dd, B:24:0x05e2, B:129:0x0458, B:132:0x046d, B:135:0x0483, B:138:0x0499, B:141:0x04af, B:144:0x04c5, B:147:0x04de, B:150:0x04f4, B:153:0x0506, B:156:0x051e, B:159:0x0528, B:162:0x053e, B:165:0x0554, B:168:0x056a, B:171:0x0580, B:174:0x0596, B:177:0x05ac, B:180:0x05c2), top: B:2:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x05e8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0011 A[SYNTHETIC] */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m2773w(C1270j0 c1270j0, Object obj, C1275m c1275m, C1285r c1285r) {
        C1268i0 c1268i0;
        int[] iArr = this.f4479h;
        int i = this.f4481j;
        int i3 = this.f4480i;
        C1268i0 c1268i02 = null;
        while (true) {
            try {
                int m2876c = c1275m.m2876c();
                int m2749T = (m2876c < this.f4474c || m2876c > this.f4475d) ? -1 : m2749T(m2876c, 0);
                if (m2749T >= 0) {
                    int m2752X = m2752X(m2749T);
                    try {
                        int m2731W = m2731W(m2752X);
                        AbstractC1184d abstractC1184d = (AbstractC1184d) c1275m.f4547d;
                        AbstractC1237L abstractC1237L = this.f4483l;
                        switch (m2731W) {
                            case 0:
                                long m2727E = m2727E(m2752X);
                                c1275m.m2897x(1);
                                AbstractC1286r0.m2971r(obj, m2727E, abstractC1184d.mo2530o());
                                m2747R(m2749T, obj);
                                break;
                            case 1:
                                long m2727E2 = m2727E(m2752X);
                                c1275m.m2897x(5);
                                AbstractC1286r0.m2972s(obj, m2727E2, abstractC1184d.mo2534s());
                                m2747R(m2749T, obj);
                                break;
                            case 2:
                                long m2727E3 = m2727E(m2752X);
                                c1275m.m2897x(0);
                                AbstractC1286r0.m2974u(obj, m2727E3, abstractC1184d.mo2536u());
                                m2747R(m2749T, obj);
                                break;
                            case 3:
                                long m2727E4 = m2727E(m2752X);
                                c1275m.m2897x(0);
                                AbstractC1286r0.m2974u(obj, m2727E4, abstractC1184d.mo2520D());
                                m2747R(m2749T, obj);
                                break;
                            case 4:
                                long m2727E5 = m2727E(m2752X);
                                c1275m.m2897x(0);
                                AbstractC1286r0.m2973t(abstractC1184d.mo2535t(), m2727E5, obj);
                                m2747R(m2749T, obj);
                                break;
                            case 5:
                                long m2727E6 = m2727E(m2752X);
                                c1275m.m2897x(1);
                                AbstractC1286r0.m2974u(obj, m2727E6, abstractC1184d.mo2533r());
                                m2747R(m2749T, obj);
                                break;
                            case 6:
                                long m2727E7 = m2727E(m2752X);
                                c1275m.m2897x(5);
                                AbstractC1286r0.m2973t(abstractC1184d.mo2532q(), m2727E7, obj);
                                m2747R(m2749T, obj);
                                break;
                            case Platform.AIX /* 7 */:
                                long m2727E8 = m2727E(m2752X);
                                c1275m.m2897x(0);
                                AbstractC1286r0.m2967n(obj, m2727E8, abstractC1184d.mo2528m());
                                m2747R(m2749T, obj);
                                break;
                            case Platform.ANDROID /* 8 */:
                                m2745O(obj, m2752X, c1275m);
                                m2747R(m2749T, obj);
                                break;
                            case Platform.GNU /* 9 */:
                                Object obj2 = (AbstractC1251a) m2736A(m2749T, obj);
                                InterfaceC1262f0 m2768p = m2768p(m2749T);
                                c1275m.m2897x(2);
                                c1275m.m2878e(obj2, m2768p, c1285r);
                                m2750U(obj, m2749T, obj2);
                                break;
                            case 10:
                                AbstractC1286r0.m2975v(m2727E(m2752X), obj, c1275m.m2880g());
                                m2747R(m2749T, obj);
                                break;
                            case Platform.NETBSD /* 11 */:
                                long m2727E9 = m2727E(m2752X);
                                c1275m.m2897x(0);
                                AbstractC1286r0.m2973t(abstractC1184d.mo2519C(), m2727E9, obj);
                                m2747R(m2749T, obj);
                                break;
                            case 12:
                                c1275m.m2897x(0);
                                int mo2531p = abstractC1184d.mo2531p();
                                m2766n(m2749T);
                                AbstractC1286r0.m2973t(mo2531p, m2727E(m2752X), obj);
                                m2747R(m2749T, obj);
                                break;
                            case 13:
                                long m2727E10 = m2727E(m2752X);
                                c1275m.m2897x(5);
                                AbstractC1286r0.m2973t(abstractC1184d.mo2537v(), m2727E10, obj);
                                m2747R(m2749T, obj);
                                break;
                            case 14:
                                long m2727E11 = m2727E(m2752X);
                                c1275m.m2897x(1);
                                AbstractC1286r0.m2974u(obj, m2727E11, abstractC1184d.mo2538w());
                                m2747R(m2749T, obj);
                                break;
                            case RoomSQLiteQuery.POOL_LIMIT /* 15 */:
                                long m2727E12 = m2727E(m2752X);
                                c1275m.m2897x(0);
                                AbstractC1286r0.m2973t(abstractC1184d.mo2539x(), m2727E12, obj);
                                m2747R(m2749T, obj);
                                break;
                            case DLLCallback.DLL_FPTRS /* 16 */:
                                long m2727E13 = m2727E(m2752X);
                                c1275m.m2897x(0);
                                AbstractC1286r0.m2974u(obj, m2727E13, abstractC1184d.mo2540y());
                                m2747R(m2749T, obj);
                                break;
                            case 17:
                                try {
                                    Object obj3 = (AbstractC1251a) m2736A(m2749T, obj);
                                    InterfaceC1262f0 m2768p2 = m2768p(m2749T);
                                    c1275m.m2897x(3);
                                    c1275m.m2877d(obj3, m2768p2, c1285r);
                                    m2750U(obj, m2749T, obj3);
                                } catch (C1230E unused) {
                                    c1270j0.getClass();
                                    if (c1268i02 == null) {
                                        c1268i02 = C1270j0.m2851a(obj);
                                    }
                                    if (C1270j0.m2853c(c1268i02, c1275m)) {
                                        while (i3 < i) {
                                            m2765m(obj, iArr[i3], c1268i02);
                                            i3++;
                                        }
                                        if (c1268i02 != null) {
                                            ((AbstractC1297z) obj).unknownFields = c1268i02;
                                            return;
                                        }
                                        return;
                                    }
                                }
                            case 18:
                                c1268i0 = c1268i02;
                                c1275m.m2882i(abstractC1237L.mo2690c(m2727E(m2752X), obj));
                                c1268i02 = c1268i0;
                                break;
                            case 19:
                                c1268i0 = c1268i02;
                                c1275m.m2886m(abstractC1237L.mo2690c(m2727E(m2752X), obj));
                                c1268i02 = c1268i0;
                                break;
                            case 20:
                                c1268i0 = c1268i02;
                                c1275m.m2888o(abstractC1237L.mo2690c(m2727E(m2752X), obj));
                                c1268i02 = c1268i0;
                                break;
                            case 21:
                                c1268i0 = c1268i02;
                                c1275m.m2895v(abstractC1237L.mo2690c(m2727E(m2752X), obj));
                                c1268i02 = c1268i0;
                                break;
                            case 22:
                                c1268i0 = c1268i02;
                                c1275m.m2887n(abstractC1237L.mo2690c(m2727E(m2752X), obj));
                                c1268i02 = c1268i0;
                                break;
                            case 23:
                                c1268i0 = c1268i02;
                                c1275m.m2885l(abstractC1237L.mo2690c(m2727E(m2752X), obj));
                                c1268i02 = c1268i0;
                                break;
                            case 24:
                                c1268i0 = c1268i02;
                                c1275m.m2884k(abstractC1237L.mo2690c(m2727E(m2752X), obj));
                                c1268i02 = c1268i0;
                                break;
                            case 25:
                                c1268i0 = c1268i02;
                                c1275m.m2879f(abstractC1237L.mo2690c(m2727E(m2752X), obj));
                                c1268i02 = c1268i0;
                                break;
                            case 26:
                                c1268i0 = c1268i02;
                                m2746P(obj, m2752X, c1275m);
                                c1268i02 = c1268i0;
                                break;
                            case 27:
                                c1268i0 = c1268i02;
                                m2744N(obj, m2752X, c1275m, m2768p(m2749T), c1285r);
                                c1268i02 = c1268i0;
                                break;
                            case 28:
                                c1268i0 = c1268i02;
                                c1275m.m2881h(abstractC1237L.mo2690c(m2727E(m2752X), obj));
                                c1268i02 = c1268i0;
                                break;
                            case 29:
                                c1268i0 = c1268i02;
                                c1275m.m2894u(abstractC1237L.mo2690c(m2727E(m2752X), obj));
                                c1268i02 = c1268i0;
                                break;
                            case 30:
                                c1268i0 = c1268i02;
                                List mo2690c = abstractC1237L.mo2690c(m2727E(m2752X), obj);
                                c1275m.m2883j(mo2690c);
                                m2766n(m2749T);
                                AbstractC1264g0.m2838z(obj, m2876c, mo2690c, c1268i0, c1270j0);
                                c1268i02 = c1268i0;
                                break;
                            case 31:
                                c1268i0 = c1268i02;
                                c1275m.m2889p(abstractC1237L.mo2690c(m2727E(m2752X), obj));
                                c1268i02 = c1268i0;
                                break;
                            case 32:
                                c1268i0 = c1268i02;
                                c1275m.m2890q(abstractC1237L.mo2690c(m2727E(m2752X), obj));
                                c1268i02 = c1268i0;
                                break;
                            case 33:
                                c1268i0 = c1268i02;
                                c1275m.m2891r(abstractC1237L.mo2690c(m2727E(m2752X), obj));
                                c1268i02 = c1268i0;
                                break;
                            case 34:
                                c1268i0 = c1268i02;
                                c1275m.m2892s(abstractC1237L.mo2690c(m2727E(m2752X), obj));
                                c1268i02 = c1268i0;
                                break;
                            case 35:
                                c1268i0 = c1268i02;
                                c1275m.m2882i(abstractC1237L.mo2690c(m2727E(m2752X), obj));
                                c1268i02 = c1268i0;
                                break;
                            case 36:
                                c1268i0 = c1268i02;
                                c1275m.m2886m(abstractC1237L.mo2690c(m2727E(m2752X), obj));
                                c1268i02 = c1268i0;
                                break;
                            case 37:
                                c1268i0 = c1268i02;
                                c1275m.m2888o(abstractC1237L.mo2690c(m2727E(m2752X), obj));
                                c1268i02 = c1268i0;
                                break;
                            case 38:
                                c1268i0 = c1268i02;
                                c1275m.m2895v(abstractC1237L.mo2690c(m2727E(m2752X), obj));
                                c1268i02 = c1268i0;
                                break;
                            case 39:
                                c1268i0 = c1268i02;
                                c1275m.m2887n(abstractC1237L.mo2690c(m2727E(m2752X), obj));
                                c1268i02 = c1268i0;
                                break;
                            case 40:
                                c1268i0 = c1268i02;
                                c1275m.m2885l(abstractC1237L.mo2690c(m2727E(m2752X), obj));
                                c1268i02 = c1268i0;
                                break;
                            case 41:
                                c1268i0 = c1268i02;
                                c1275m.m2884k(abstractC1237L.mo2690c(m2727E(m2752X), obj));
                                c1268i02 = c1268i0;
                                break;
                            case 42:
                                c1268i0 = c1268i02;
                                c1275m.m2879f(abstractC1237L.mo2690c(m2727E(m2752X), obj));
                                c1268i02 = c1268i0;
                                break;
                            case 43:
                                c1268i0 = c1268i02;
                                c1275m.m2894u(abstractC1237L.mo2690c(m2727E(m2752X), obj));
                                c1268i02 = c1268i0;
                                break;
                            case 44:
                                c1268i0 = c1268i02;
                                List mo2690c2 = abstractC1237L.mo2690c(m2727E(m2752X), obj);
                                c1275m.m2883j(mo2690c2);
                                m2766n(m2749T);
                                AbstractC1264g0.m2838z(obj, m2876c, mo2690c2, c1268i0, c1270j0);
                                c1268i02 = c1268i0;
                                break;
                            case 45:
                                c1268i0 = c1268i02;
                                c1275m.m2889p(abstractC1237L.mo2690c(m2727E(m2752X), obj));
                                c1268i02 = c1268i0;
                                break;
                            case 46:
                                c1268i0 = c1268i02;
                                c1275m.m2890q(abstractC1237L.mo2690c(m2727E(m2752X), obj));
                                c1268i02 = c1268i0;
                                break;
                            case 47:
                                c1268i0 = c1268i02;
                                c1275m.m2891r(abstractC1237L.mo2690c(m2727E(m2752X), obj));
                                c1268i02 = c1268i0;
                                break;
                            case 48:
                                c1268i0 = c1268i02;
                                c1275m.m2892s(abstractC1237L.mo2690c(m2727E(m2752X), obj));
                                c1268i02 = c1268i0;
                                break;
                            case 49:
                                try {
                                    c1268i0 = c1268i02;
                                } catch (C1230E unused2) {
                                } catch (Throwable th) {
                                    th = th;
                                }
                                try {
                                    m2743M(obj, m2727E(m2752X), c1275m, m2768p(m2749T), c1285r);
                                    c1268i02 = c1268i0;
                                    break;
                                } catch (C1230E unused3) {
                                    c1268i02 = c1268i0;
                                    c1270j0.getClass();
                                    if (c1268i02 == null) {
                                    }
                                    if (C1270j0.m2853c(c1268i02, c1275m)) {
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    c1268i02 = c1268i0;
                                    while (i3 < i) {
                                        m2765m(obj, iArr[i3], c1268i02);
                                        i3++;
                                    }
                                    if (c1268i02 != null) {
                                        c1270j0.getClass();
                                        ((AbstractC1297z) obj).unknownFields = c1268i02;
                                    }
                                    throw th;
                                }
                                break;
                            case 50:
                                m2774x(obj, m2749T, m2767o(m2749T));
                                throw null;
                                break;
                            case 51:
                                long m2727E14 = m2727E(m2752X);
                                c1275m.m2897x(1);
                                AbstractC1286r0.m2975v(m2727E14, obj, Double.valueOf(abstractC1184d.mo2530o()));
                                m2748S(m2876c, m2749T, obj);
                                break;
                            case 52:
                                long m2727E15 = m2727E(m2752X);
                                c1275m.m2897x(5);
                                AbstractC1286r0.m2975v(m2727E15, obj, Float.valueOf(abstractC1184d.mo2534s()));
                                m2748S(m2876c, m2749T, obj);
                                break;
                            case 53:
                                long m2727E16 = m2727E(m2752X);
                                c1275m.m2897x(0);
                                AbstractC1286r0.m2975v(m2727E16, obj, Long.valueOf(abstractC1184d.mo2536u()));
                                m2748S(m2876c, m2749T, obj);
                                break;
                            case 54:
                                long m2727E17 = m2727E(m2752X);
                                c1275m.m2897x(0);
                                AbstractC1286r0.m2975v(m2727E17, obj, Long.valueOf(abstractC1184d.mo2520D()));
                                m2748S(m2876c, m2749T, obj);
                                break;
                            case 55:
                                long m2727E18 = m2727E(m2752X);
                                c1275m.m2897x(0);
                                AbstractC1286r0.m2975v(m2727E18, obj, Integer.valueOf(abstractC1184d.mo2535t()));
                                m2748S(m2876c, m2749T, obj);
                                break;
                            case 56:
                                long m2727E19 = m2727E(m2752X);
                                c1275m.m2897x(1);
                                AbstractC1286r0.m2975v(m2727E19, obj, Long.valueOf(abstractC1184d.mo2533r()));
                                m2748S(m2876c, m2749T, obj);
                                break;
                            case 57:
                                long m2727E20 = m2727E(m2752X);
                                c1275m.m2897x(5);
                                AbstractC1286r0.m2975v(m2727E20, obj, Integer.valueOf(abstractC1184d.mo2532q()));
                                m2748S(m2876c, m2749T, obj);
                                break;
                            case 58:
                                long m2727E21 = m2727E(m2752X);
                                c1275m.m2897x(0);
                                AbstractC1286r0.m2975v(m2727E21, obj, Boolean.valueOf(abstractC1184d.mo2528m()));
                                m2748S(m2876c, m2749T, obj);
                                break;
                            case 59:
                                m2745O(obj, m2752X, c1275m);
                                m2748S(m2876c, m2749T, obj);
                                break;
                            case 60:
                                Object obj4 = (AbstractC1251a) m2737B(m2876c, m2749T, obj);
                                InterfaceC1262f0 m2768p3 = m2768p(m2749T);
                                c1275m.m2897x(2);
                                c1275m.m2878e(obj4, m2768p3, c1285r);
                                m2751V(m2876c, m2749T, obj, obj4);
                                break;
                            case 61:
                                AbstractC1286r0.m2975v(m2727E(m2752X), obj, c1275m.m2880g());
                                m2748S(m2876c, m2749T, obj);
                                break;
                            case 62:
                                long m2727E22 = m2727E(m2752X);
                                c1275m.m2897x(0);
                                AbstractC1286r0.m2975v(m2727E22, obj, Integer.valueOf(abstractC1184d.mo2519C()));
                                m2748S(m2876c, m2749T, obj);
                                break;
                            case 63:
                                c1275m.m2897x(0);
                                int mo2531p2 = abstractC1184d.mo2531p();
                                m2766n(m2749T);
                                AbstractC1286r0.m2975v(m2727E(m2752X), obj, Integer.valueOf(mo2531p2));
                                m2748S(m2876c, m2749T, obj);
                                break;
                            case Function.THROW_LAST_ERROR /* 64 */:
                                long m2727E23 = m2727E(m2752X);
                                c1275m.m2897x(5);
                                AbstractC1286r0.m2975v(m2727E23, obj, Integer.valueOf(abstractC1184d.mo2537v()));
                                m2748S(m2876c, m2749T, obj);
                                break;
                            case 65:
                                long m2727E24 = m2727E(m2752X);
                                c1275m.m2897x(1);
                                AbstractC1286r0.m2975v(m2727E24, obj, Long.valueOf(abstractC1184d.mo2538w()));
                                m2748S(m2876c, m2749T, obj);
                                break;
                            case 66:
                                long m2727E25 = m2727E(m2752X);
                                c1275m.m2897x(0);
                                AbstractC1286r0.m2975v(m2727E25, obj, Integer.valueOf(abstractC1184d.mo2539x()));
                                m2748S(m2876c, m2749T, obj);
                                break;
                            case 67:
                                long m2727E26 = m2727E(m2752X);
                                c1275m.m2897x(0);
                                AbstractC1286r0.m2975v(m2727E26, obj, Long.valueOf(abstractC1184d.mo2540y()));
                                m2748S(m2876c, m2749T, obj);
                                break;
                            case 68:
                                Object obj5 = (AbstractC1251a) m2737B(m2876c, m2749T, obj);
                                InterfaceC1262f0 m2768p4 = m2768p(m2749T);
                                c1275m.m2897x(3);
                                c1275m.m2877d(obj5, m2768p4, c1285r);
                                m2751V(m2876c, m2749T, obj, obj5);
                                break;
                            default:
                                if (c1268i02 == null) {
                                    c1270j0.getClass();
                                    c1268i02 = C1270j0.m2851a(obj);
                                }
                                c1270j0.getClass();
                                if (!C1270j0.m2853c(c1268i02, c1275m)) {
                                    while (i3 < i) {
                                        m2765m(obj, iArr[i3], c1268i02);
                                        i3++;
                                    }
                                    if (c1268i02 != null) {
                                        ((AbstractC1297z) obj).unknownFields = c1268i02;
                                        return;
                                    }
                                    return;
                                }
                                break;
                        }
                    } catch (C1230E unused4) {
                    }
                } else {
                    if (m2876c == Integer.MAX_VALUE) {
                        while (i3 < i) {
                            m2765m(obj, iArr[i3], c1268i02);
                            i3++;
                        }
                        if (c1268i02 != null) {
                            c1270j0.getClass();
                            ((AbstractC1297z) obj).unknownFields = c1268i02;
                            return;
                        }
                        return;
                    }
                    c1270j0.getClass();
                    if (c1268i02 == null) {
                        c1268i02 = C1270j0.m2851a(obj);
                    }
                    if (!C1270j0.m2853c(c1268i02, c1275m)) {
                        while (i3 < i) {
                            m2765m(obj, iArr[i3], c1268i02);
                            i3++;
                        }
                        if (c1268i02 != null) {
                            ((AbstractC1297z) obj).unknownFields = c1268i02;
                            return;
                        }
                        return;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    /* renamed from: x */
    public final void m2774x(Object obj, int i, Object obj2) {
        long m2752X = m2752X(i) & 1048575;
        Object m2948i = AbstractC1286r0.f4562c.m2948i(m2752X, obj);
        C1242Q c1242q = this.f4485n;
        if (m2948i != null) {
            c1242q.getClass();
            if (C1242Q.m2717c(m2948i)) {
                C1241P m2714c = C1241P.f4465c.m2714c();
                C1242Q.m2718d(m2714c, m2948i);
                AbstractC1286r0.m2975v(m2752X, obj, m2714c);
                m2948i = m2714c;
            }
        } else {
            c1242q.getClass();
            m2948i = C1241P.f4465c.m2714c();
            AbstractC1286r0.m2975v(m2752X, obj, m2948i);
        }
        c1242q.getClass();
        AbstractC0087a.m253z(obj2);
        throw null;
    }

    /* renamed from: y */
    public final void m2775y(Object obj, int i, Object obj2) {
        if (m2771s(i, obj2)) {
            long m2752X = m2752X(i) & 1048575;
            Unsafe unsafe = f4471p;
            Object object = unsafe.getObject(obj2, m2752X);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.f4472a[i] + " is present but null: " + obj2);
            }
            InterfaceC1262f0 m2768p = m2768p(i);
            if (!m2771s(i, obj)) {
                if (m2734t(object)) {
                    Object mo2761h = m2768p.mo2761h();
                    m2768p.mo2757d(mo2761h, object);
                    unsafe.putObject(obj, m2752X, mo2761h);
                } else {
                    unsafe.putObject(obj, m2752X, object);
                }
                m2747R(i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, m2752X);
            if (!m2734t(object2)) {
                Object mo2761h2 = m2768p.mo2761h();
                m2768p.mo2757d(mo2761h2, object2);
                unsafe.putObject(obj, m2752X, mo2761h2);
                object2 = mo2761h2;
            }
            m2768p.mo2757d(object2, object);
        }
    }

    /* renamed from: z */
    public final void m2776z(Object obj, int i, Object obj2) {
        int[] iArr = this.f4472a;
        int i3 = iArr[i];
        if (m2772u(i3, i, obj2)) {
            long m2752X = m2752X(i) & 1048575;
            Unsafe unsafe = f4471p;
            Object object = unsafe.getObject(obj2, m2752X);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i] + " is present but null: " + obj2);
            }
            InterfaceC1262f0 m2768p = m2768p(i);
            if (!m2772u(i3, i, obj)) {
                if (m2734t(object)) {
                    Object mo2761h = m2768p.mo2761h();
                    m2768p.mo2757d(mo2761h, object);
                    unsafe.putObject(obj, m2752X, mo2761h);
                } else {
                    unsafe.putObject(obj, m2752X, object);
                }
                m2748S(i3, i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, m2752X);
            if (!m2734t(object2)) {
                Object mo2761h2 = m2768p.mo2761h();
                m2768p.mo2757d(mo2761h2, object2);
                unsafe.putObject(obj, m2752X, mo2761h2);
                object2 = mo2761h2;
            }
            m2768p.mo2757d(object2, object);
        }
    }
}
