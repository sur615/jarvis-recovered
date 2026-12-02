package p026G1;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.location.LocationManager;
import android.os.Build;
import android.text.Editable;
import android.text.Selection;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import androidx.lifecycle.AbstractC1023Y;
import androidx.lifecycle.AbstractC1032d0;
import androidx.lifecycle.C1028b0;
import androidx.lifecycle.C1040h0;
import androidx.lifecycle.C1057x;
import androidx.lifecycle.InterfaceC1036f0;
import com.google.crypto.tink.shaded.protobuf.C1231F;
import com.google.crypto.tink.shaded.protobuf.C1285r;
import com.jarvis.assistant.JarvisApp;
import com.jarvis.assistant.data.model.ChatTurn;
import java.io.ByteArrayInputStream;
import java.net.URLEncoder;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import kotlin.jvm.internal.AbstractC1547i;
import kotlin.jvm.internal.AbstractC1559u;
import kotlin.jvm.internal.AbstractC1561w;
import kotlin.jvm.internal.C1542d;
import p004B.C0040j;
import p010C1.AbstractC0087a;
import p011C2.C0132s;
import p011C2.C0133t;
import p011C2.C0136w;
import p011C2.C0137x;
import p019E2.C0197c;
import p020F.AbstractC0214q;
import p024G.AbstractC0229d;
import p024G.AbstractC0230e;
import p027G2.C0258j;
import p034I1.C0338g;
import p038J1.C0372a;
import p038J1.C0373b;
import p040K2.AbstractC0407d;
import p040K2.AbstractC0415l;
import p056P0.C0586e;
import p056P0.C0588g;
import p056P0.InterfaceC0583b;
import p070S2.AbstractC0730a;
import p075U0.C0752e;
import p085X1.C0906b;
import p088Y1.AbstractC0929i;
import p088Y1.AbstractC0930j;
import p088Y1.AbstractC0931k;
import p088Y1.C0938r;
import p089Z.C0946d;
import p089Z.C0958p;
import p089Z.C0959q;
import p089Z.C0962t;
import p089Z.C0965w;
import p089Z.C0966x;
import p089Z.InterfaceC0957o;
import p092a.AbstractC0979a;
import p093a0.C0980a;
import p094a1.AbstractC0983b;
import p094a1.AbstractC0995n;
import p094a1.AbstractC0997p;
import p094a1.C0987f;
import p094a1.C0989h;
import p094a1.C0992k;
import p094a1.C0993l;
import p094a1.InterfaceC0994m;
import p098b1.C1150i;
import p098b1.C1151j;
import p098b1.C1152k;
import p098b1.C1154m;
import p098b1.C1155n;
import p098b1.C1157p;
import p098b1.C1158q;
import p117g0.AbstractC1401b;
import p117g0.C1402c;
import p118g1.C1405c;
import p120h.C1418K;
import p121h0.C1450c;
import p122h1.C1458h;
import p122h1.C1459i;
import p122h1.C1464n;
import p122h1.C1465o;
import p125i1.C1473a;
import p125i1.C1476d;
import p125i1.C1477e;
import p125i1.C1482j;
import p125i1.C1483k;
import p132k1.C1515a;
import p135l0.C1606d;
import p136l1.InterfaceC1648a;
import p139m0.C1685d;
import p140m1.C1701N;
import p140m1.C1711Y;
import p140m1.C1724f0;
import p140m1.C1726g0;
import p140m1.EnumC1710X;
import p140m1.EnumC1712Z;
import p140m1.EnumC1748r0;
import p141n.C1793Q;
import p141n.C1856s;
import p143n1.AbstractC1888n;
import p143n1.C1883i;
import p147o1.C1907a;
import p160r2.AbstractC2005i;
import p160r2.C2010n;
import p160r2.InterfaceC2000d;
import p160r2.InterfaceC2003g;
import p163s2.AbstractC2049j;
import p163s2.C2043d;
import p163s2.C2044e;
import p163s2.C2047h;
import p164t.AbstractC2059a;
import p176w.C2240d;
import p176w.C2241e;
import p178w2.AbstractC2265r;
import p178w2.C2269v;
import p179x.C2272b;
import p187z.C2382f;

/* renamed from: G1.h */
/* loaded from: classes.dex */
public final class C0247h implements InterfaceC1648a {

    /* renamed from: e */
    public static C0247h f883e;

    /* renamed from: a */
    public final /* synthetic */ int f884a;

    /* renamed from: b */
    public Object f885b;

    /* renamed from: c */
    public Object f886c;

    /* renamed from: d */
    public Object f887d;

    public /* synthetic */ C0247h(int i) {
        this.f884a = i;
    }

    /* renamed from: i */
    public static boolean m587i(Editable editable, KeyEvent keyEvent, boolean z2) {
        C0966x[] c0966xArr;
        if (!KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            return false;
        }
        int selectionStart = Selection.getSelectionStart(editable);
        int selectionEnd = Selection.getSelectionEnd(editable);
        if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (c0966xArr = (C0966x[]) editable.getSpans(selectionStart, selectionEnd, C0966x.class)) != null && c0966xArr.length > 0) {
            for (C0966x c0966x : c0966xArr) {
                int spanStart = editable.getSpanStart(c0966x);
                int spanEnd = editable.getSpanEnd(c0966x);
                if ((z2 && spanStart == selectionStart) || ((!z2 && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                    editable.delete(spanStart, spanEnd);
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: j */
    public static final C0247h m588j(C1726g0 c1726g0) {
        if (c1726g0.m3896B() <= 0) {
            throw new GeneralSecurityException("empty keyset");
        }
        ArrayList arrayList = new ArrayList(c1726g0.m3896B());
        for (C1724f0 c1724f0 : c1726g0.m3897C()) {
            c1724f0.getClass();
            try {
                try {
                    AbstractC0983b m3426a = C1459i.f5383b.m3426a(C1465o.m3432c(c1724f0.m3885C().m3851D(), c1724f0.m3885C().m3852E(), c1724f0.m3885C().m3850C(), c1724f0.m3887E(), c1724f0.m3887E() == EnumC1748r0.RAW ? null : Integer.valueOf(c1724f0.m3886D())));
                    int ordinal = c1724f0.m3888F().ordinal();
                    if (ordinal != 1 && ordinal != 2 && ordinal != 3) {
                        throw new GeneralSecurityException("Unknown key status");
                    }
                    arrayList.add(new C0989h(m3426a));
                } catch (GeneralSecurityException unused) {
                    arrayList.add(null);
                }
            } catch (GeneralSecurityException e) {
                throw new C0906b("Creating a protokey serialization failed", e);
            }
        }
        return new C0247h(c1726g0, Collections.unmodifiableList(arrayList));
    }

    /* renamed from: t */
    public static C0247h m589t(Context context, AttributeSet attributeSet, int[] iArr, int i) {
        return new C0247h(context, context.obtainStyledAttributes(attributeSet, iArr, i, 0));
    }

    /* renamed from: v */
    public static final C0247h m590v(C0987f c0987f, C1405c c1405c) {
        byte[] bArr = new byte[0];
        ByteArrayInputStream byteArrayInputStream = (ByteArrayInputStream) c0987f.f3240b;
        try {
            C1701N m3818C = C1701N.m3818C(byteArrayInputStream, C1285r.m2953a());
            byteArrayInputStream.close();
            if (m3818C.m3821A().size() == 0) {
                throw new GeneralSecurityException("empty keyset");
            }
            try {
                C1726g0 m3892G = C1726g0.m3892G(c1405c.mo2066b(m3818C.m3821A().m2850j(), bArr), C1285r.m2953a());
                if (m3892G.m3896B() > 0) {
                    return m588j(m3892G);
                }
                throw new GeneralSecurityException("empty keyset");
            } catch (C1231F unused) {
                throw new GeneralSecurityException("invalid keyset, corrupted key material");
            }
        } catch (Throwable th) {
            byteArrayInputStream.close();
            throw th;
        }
    }

    /* renamed from: A */
    public void m591A(C2241e c2241e) {
        ArrayList arrayList = (ArrayList) this.f885b;
        arrayList.clear();
        int size = c2241e.f7440q0.size();
        for (int i = 0; i < size; i++) {
            C2240d c2240d = (C2240d) c2241e.f7440q0.get(i);
            int[] iArr = c2240d.f7417p0;
            if (iArr[0] == 3 || iArr[1] == 3) {
                arrayList.add(c2240d);
            }
        }
        c2241e.f7442s0.f7602b = true;
    }

    @Override // p136l1.InterfaceC1648a
    /* renamed from: a */
    public byte[] mo592a(int i, byte[] bArr) {
        byte[] m1573T;
        if (i > 16) {
            throw new InvalidAlgorithmParameterException("outputLength too large, max is 16 bytes");
        }
        if (!AbstractC0087a.m231d(1)) {
            throw new GeneralSecurityException("Can not use AES-CMAC in FIPS-mode.");
        }
        Cipher cipher = (Cipher) C1883i.f6511b.f6513a.m4143a("AES/ECB/NoPadding");
        cipher.init(1, (SecretKeySpec) this.f885b);
        int max = Math.max(1, (int) Math.ceil(bArr.length / 16.0d));
        if (max * 16 == bArr.length) {
            m1573T = AbstractC0730a.m1572S((max - 1) * 16, 0, 16, bArr, (byte[]) this.f886c);
        } else {
            byte[] copyOfRange = Arrays.copyOfRange(bArr, (max - 1) * 16, bArr.length);
            if (copyOfRange.length >= 16) {
                throw new IllegalArgumentException("x must be smaller than a block.");
            }
            byte[] copyOf = Arrays.copyOf(copyOfRange, 16);
            copyOf[copyOfRange.length] = Byte.MIN_VALUE;
            m1573T = AbstractC0730a.m1573T(copyOf, (byte[]) this.f887d);
        }
        byte[] bArr2 = new byte[16];
        for (int i3 = 0; i3 < max - 1; i3++) {
            bArr2 = cipher.doFinal(AbstractC0730a.m1572S(0, i3 * 16, 16, bArr2, bArr));
        }
        return Arrays.copyOf(cipher.doFinal(AbstractC0730a.m1573T(m1573T, bArr2)), i);
    }

    /* renamed from: b */
    public synchronized void m593b(String str, String str2) {
        AbstractC1547i.m3505e("userText", str);
        AbstractC1547i.m3505e("jarvisText", str2);
        String obj = AbstractC2049j.m4303h1(str).toString();
        String obj2 = AbstractC2049j.m4303h1(str2).toString();
        if (obj.length() == 0 && obj2.length() == 0) {
            return;
        }
        ArrayList m1914F0 = AbstractC0929i.m1914F0((Collection) ((C2269v) this.f886c).m4750f());
        if (!m1914F0.isEmpty()) {
            ChatTurn chatTurn = (ChatTurn) AbstractC0929i.m1924v0(m1914F0);
            if (AbstractC1547i.m3501a(chatTurn.getUserTranscript(), obj) && AbstractC1547i.m3501a(chatTurn.getJarvisResponse(), obj2)) {
                return;
            }
        }
        if (obj.length() == 0) {
            obj = "(Audio query)";
        }
        String str3 = obj;
        if (obj2.length() == 0) {
            obj2 = "(Audio response)";
        }
        m1914F0.add(new ChatTurn(null, str3, obj2, 0L, 9, null));
        if (m1914F0.size() > 100) {
            m1914F0.remove(0);
        }
        ((C2269v) this.f886c).m4751g(m1914F0);
        C0373b c0373b = (C0373b) this.f885b;
        c0373b.f1314a.edit().putString("key_chat_history", c0373b.f1316c.m4188d(m1914F0)).apply();
    }

    /* renamed from: c */
    public C1150i m594c() {
        C1606d c1606d;
        C1152k c1152k = (C1152k) this.f885b;
        if (c1152k == null || (c1606d = (C1606d) this.f886c) == null) {
            throw new GeneralSecurityException("Cannot build without parameters and/or key material");
        }
        if (c1152k.f3967b != ((C1907a) c1606d.f5726c).f6531a.length) {
            throw new GeneralSecurityException("Key size mismatch");
        }
        C1151j c1151j = C1151j.f3952e;
        C1151j c1151j2 = c1152k.f3970e;
        if (c1151j2 != c1151j && ((Integer) this.f887d) == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        }
        if (c1151j2 == c1151j && ((Integer) this.f887d) != null) {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
        if (c1151j2 == c1151j) {
            C1907a.m4156a(new byte[0]);
        } else if (c1151j2 == C1151j.f3951d) {
            C1907a.m4156a(ByteBuffer.allocate(5).put((byte) 0).putInt(((Integer) this.f887d).intValue()).array());
        } else {
            if (c1151j2 != C1151j.f3950c) {
                throw new IllegalStateException("Unknown AesEaxParameters.Variant: " + ((C1152k) this.f885b).f3970e);
            }
            C1907a.m4156a(ByteBuffer.allocate(5).put((byte) 1).putInt(((Integer) this.f887d).intValue()).array());
        }
        return new C1150i();
    }

    /* renamed from: d */
    public C1154m m595d() {
        C1606d c1606d;
        C1155n c1155n = (C1155n) this.f885b;
        if (c1155n == null || (c1606d = (C1606d) this.f886c) == null) {
            throw new GeneralSecurityException("Cannot build without parameters and/or key material");
        }
        if (c1155n.f3975b != ((C1907a) c1606d.f5726c).f6531a.length) {
            throw new GeneralSecurityException("Key size mismatch");
        }
        C1151j c1151j = C1151j.f3955h;
        C1151j c1151j2 = c1155n.f3978e;
        if (c1151j2 != c1151j && ((Integer) this.f887d) == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        }
        if (c1151j2 == c1151j && ((Integer) this.f887d) != null) {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
        if (c1151j2 == c1151j) {
            C1907a.m4156a(new byte[0]);
        } else if (c1151j2 == C1151j.f3954g) {
            C1907a.m4156a(ByteBuffer.allocate(5).put((byte) 0).putInt(((Integer) this.f887d).intValue()).array());
        } else {
            if (c1151j2 != C1151j.f3953f) {
                throw new IllegalStateException("Unknown AesGcmParameters.Variant: " + ((C1155n) this.f885b).f3978e);
            }
            C1907a.m4156a(ByteBuffer.allocate(5).put((byte) 1).putInt(((Integer) this.f887d).intValue()).array());
        }
        return new C1154m();
    }

    /* renamed from: e */
    public C1157p m596e() {
        C1606d c1606d;
        C1158q c1158q = (C1158q) this.f885b;
        if (c1158q == null || (c1606d = (C1606d) this.f886c) == null) {
            throw new GeneralSecurityException("Cannot build without parameters and/or key material");
        }
        if (c1158q.f3983b != ((C1907a) c1606d.f5726c).f6531a.length) {
            throw new GeneralSecurityException("Key size mismatch");
        }
        C1151j c1151j = C1151j.f3958k;
        C1151j c1151j2 = c1158q.f3984c;
        if (c1151j2 != c1151j && ((Integer) this.f887d) == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        }
        if (c1151j2 == c1151j && ((Integer) this.f887d) != null) {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
        if (c1151j2 == c1151j) {
            C1907a.m4156a(new byte[0]);
        } else if (c1151j2 == C1151j.f3957j) {
            C1907a.m4156a(ByteBuffer.allocate(5).put((byte) 0).putInt(((Integer) this.f887d).intValue()).array());
        } else {
            if (c1151j2 != C1151j.f3956i) {
                throw new IllegalStateException("Unknown AesGcmSivParameters.Variant: " + ((C1158q) this.f885b).f3984c);
            }
            C1907a.m4156a(ByteBuffer.allocate(5).put((byte) 1).putInt(((Integer) this.f887d).intValue()).array());
        }
        return new C1157p();
    }

    /* renamed from: f */
    public C1473a m597f() {
        C1606d c1606d;
        C1907a m4156a;
        C1477e c1477e = (C1477e) this.f885b;
        if (c1477e == null || (c1606d = (C1606d) this.f886c) == null) {
            throw new GeneralSecurityException("Cannot build without parameters and/or key material");
        }
        if (c1477e.f5432b != ((C1907a) c1606d.f5726c).f6531a.length) {
            throw new GeneralSecurityException("Key size mismatch");
        }
        C1476d c1476d = C1476d.f5420f;
        C1476d c1476d2 = c1477e.f5434d;
        if (c1476d2 != c1476d && ((Integer) this.f887d) == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        }
        if (c1476d2 == c1476d && ((Integer) this.f887d) != null) {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
        if (c1476d2 == c1476d) {
            m4156a = C1907a.m4156a(new byte[0]);
        } else if (c1476d2 == C1476d.f5419e || c1476d2 == C1476d.f5418d) {
            m4156a = C1907a.m4156a(ByteBuffer.allocate(5).put((byte) 0).putInt(((Integer) this.f887d).intValue()).array());
        } else {
            if (c1476d2 != C1476d.f5417c) {
                throw new IllegalStateException("Unknown AesCmacParametersParameters.Variant: " + ((C1477e) this.f885b).f5434d);
            }
            m4156a = C1907a.m4156a(ByteBuffer.allocate(5).put((byte) 1).putInt(((Integer) this.f887d).intValue()).array());
        }
        return new C1473a((C1477e) this.f885b, m4156a);
    }

    /* renamed from: g */
    public C1477e m598g() {
        Integer num = (Integer) this.f885b;
        if (num == null) {
            throw new GeneralSecurityException("key size not set");
        }
        if (((Integer) this.f886c) == null) {
            throw new GeneralSecurityException("tag size not set");
        }
        if (((C1476d) this.f887d) != null) {
            return new C1477e(num.intValue(), ((Integer) this.f886c).intValue(), (C1476d) this.f887d);
        }
        throw new GeneralSecurityException("variant not set");
    }

    /* renamed from: h */
    public C1482j m599h() {
        C1606d c1606d;
        C1907a m4156a;
        C1483k c1483k = (C1483k) this.f885b;
        if (c1483k == null || (c1606d = (C1606d) this.f886c) == null) {
            throw new GeneralSecurityException("Cannot build without parameters and/or key material");
        }
        if (c1483k.f5442b != ((C1907a) c1606d.f5726c).f6531a.length) {
            throw new GeneralSecurityException("Key size mismatch");
        }
        C1476d c1476d = C1476d.f5429o;
        C1476d c1476d2 = c1483k.f5444d;
        if (c1476d2 != c1476d && ((Integer) this.f887d) == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        }
        if (c1476d2 == c1476d && ((Integer) this.f887d) != null) {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
        if (c1476d2 == c1476d) {
            m4156a = C1907a.m4156a(new byte[0]);
        } else if (c1476d2 == C1476d.f5428n || c1476d2 == C1476d.f5427m) {
            m4156a = C1907a.m4156a(ByteBuffer.allocate(5).put((byte) 0).putInt(((Integer) this.f887d).intValue()).array());
        } else {
            if (c1476d2 != C1476d.f5426l) {
                throw new IllegalStateException("Unknown HmacParameters.Variant: " + ((C1483k) this.f885b).f5444d);
            }
            m4156a = C1907a.m4156a(ByteBuffer.allocate(5).put((byte) 1).putInt(((Integer) this.f887d).intValue()).array());
        }
        return new C1482j((C1483k) this.f885b, m4156a);
    }

    /* renamed from: k */
    public ColorStateList m600k(int i) {
        int resourceId;
        ColorStateList m961c0;
        TypedArray typedArray = (TypedArray) this.f886c;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (m961c0 = AbstractC0415l.m961c0((Context) this.f885b, resourceId)) == null) ? typedArray.getColorStateList(i) : m961c0;
    }

    /* renamed from: l */
    public Drawable m601l(int i) {
        int resourceId;
        TypedArray typedArray = (TypedArray) this.f886c;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0) ? typedArray.getDrawable(i) : AbstractC0415l.m962d0((Context) this.f885b, resourceId);
    }

    /* renamed from: m */
    public Drawable m602m(int i) {
        int resourceId;
        Drawable m4037d;
        if (!((TypedArray) this.f886c).hasValue(i) || (resourceId = ((TypedArray) this.f886c).getResourceId(i, 0)) == 0) {
            return null;
        }
        C1856s m4113a = C1856s.m4113a();
        Context context = (Context) this.f885b;
        synchronized (m4113a) {
            m4037d = m4113a.f6429a.m4037d(context, resourceId, true);
        }
        return m4037d;
    }

    /* renamed from: n */
    public Typeface m603n(int i, int i3, C1793Q c1793q) {
        int resourceId = ((TypedArray) this.f886c).getResourceId(i, 0);
        if (resourceId == 0) {
            return null;
        }
        if (((TypedValue) this.f887d) == null) {
            this.f887d = new TypedValue();
        }
        TypedValue typedValue = (TypedValue) this.f887d;
        ThreadLocal threadLocal = AbstractC0214q.f751a;
        Context context = (Context) this.f885b;
        if (context.isRestricted()) {
            return null;
        }
        return AbstractC0214q.m523b(context, resourceId, typedValue, i3, c1793q, true, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0151  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object m604o(Class cls) {
        Class cls2;
        Object obj;
        Object obj2;
        AtomicReference atomicReference = AbstractC0995n.f3253a;
        try {
            cls2 = C1458h.f5381b.m3424a(cls);
        } catch (GeneralSecurityException unused) {
            cls2 = null;
        }
        if (cls2 == null) {
            throw new GeneralSecurityException("No wrapper found for ".concat(cls.getName()));
        }
        int i = AbstractC0997p.f3258a;
        C1726g0 c1726g0 = (C1726g0) this.f885b;
        int m3898D = c1726g0.m3898D();
        Iterator it = c1726g0.m3897C().iterator();
        boolean z2 = true;
        int i3 = 0;
        boolean z3 = false;
        while (true) {
            boolean hasNext = it.hasNext();
            EnumC1712Z enumC1712Z = EnumC1712Z.ENABLED;
            if (!hasNext) {
                if (i3 == 0) {
                    throw new GeneralSecurityException("keyset must contain at least one ENABLED key");
                }
                if (!z3 && !z2) {
                    throw new GeneralSecurityException("keyset doesn't contain a valid primary key");
                }
                C0040j c0040j = new C0040j();
                c0040j.f118c = new ConcurrentHashMap();
                c0040j.f117b = cls2;
                c0040j.f120e = C1515a.f5520b;
                if (((ConcurrentHashMap) c0040j.f118c) == null) {
                    throw new IllegalStateException("setAnnotations cannot be called after build");
                }
                c0040j.f120e = (C1515a) this.f887d;
                for (int i4 = 0; i4 < c1726g0.m3896B(); i4++) {
                    C1724f0 m3895A = c1726g0.m3895A(i4);
                    if (m3895A.m3888F().equals(enumC1712Z)) {
                        try {
                            C1711Y m3885C = m3895A.m3885C();
                            AtomicReference atomicReference2 = AbstractC0995n.f3253a;
                            obj = AbstractC0995n.m2086c(m3885C.m3851D(), m3885C.m3852E(), cls2);
                        } catch (GeneralSecurityException e) {
                            if (!e.getMessage().contains("No key manager found for key type ") && !e.getMessage().contains(" not supported by key manager of type ")) {
                                throw e;
                            }
                            obj = null;
                        }
                        List list = (List) this.f886c;
                        if (list.get(i4) != null) {
                            try {
                                obj2 = AbstractC0995n.m2085b(((C0989h) list.get(i4)).f3242a, cls2);
                            } catch (GeneralSecurityException unused2) {
                            }
                            if (m3895A.m3886D() != c1726g0.m3898D()) {
                                c0040j.m138b(obj2, obj, m3895A, true);
                            } else {
                                c0040j.m138b(obj2, obj, m3895A, false);
                            }
                        }
                        obj2 = null;
                        if (m3895A.m3886D() != c1726g0.m3898D()) {
                        }
                    }
                }
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) c0040j.f118c;
                if (concurrentHashMap == null) {
                    throw new IllegalStateException("build cannot be called twice");
                }
                C0992k c0992k = (C0992k) c0040j.f119d;
                C1515a c1515a = (C1515a) c0040j.f120e;
                Class cls3 = (Class) c0040j.f117b;
                C0247h c0247h = new C0247h(concurrentHashMap, c0992k, c1515a, cls3);
                c0040j.f118c = null;
                AtomicReference atomicReference3 = AbstractC0995n.f3253a;
                HashMap hashMap = ((C1464n) C1458h.f5381b.f5382a.get()).f5392b;
                if (!hashMap.containsKey(cls)) {
                    throw new GeneralSecurityException("No wrapper found for " + cls);
                }
                InterfaceC0994m interfaceC0994m = (InterfaceC0994m) hashMap.get(cls);
                if (cls3.equals(interfaceC0994m.mo2081a()) && interfaceC0994m.mo2081a().equals(cls3)) {
                    return interfaceC0994m.mo2082b(c0247h);
                }
                throw new GeneralSecurityException("Input primitive type of the wrapper doesn't match the type of primitives in the provided PrimitiveSet");
            }
            C1724f0 c1724f0 = (C1724f0) it.next();
            if (c1724f0.m3888F() == enumC1712Z) {
                if (!c1724f0.m3889G()) {
                    throw new GeneralSecurityException(String.format("key %d has no key data", Integer.valueOf(c1724f0.m3886D())));
                }
                if (c1724f0.m3887E() == EnumC1748r0.UNKNOWN_PREFIX) {
                    throw new GeneralSecurityException(String.format("key %d has unknown prefix", Integer.valueOf(c1724f0.m3886D())));
                }
                if (c1724f0.m3888F() == EnumC1712Z.UNKNOWN_STATUS) {
                    throw new GeneralSecurityException(String.format("key %d has unknown status", Integer.valueOf(c1724f0.m3886D())));
                }
                if (c1724f0.m3886D() == m3898D) {
                    if (z3) {
                        throw new GeneralSecurityException("keyset contains multiple primary keys");
                    }
                    z3 = true;
                }
                if (c1724f0.m3885C().m3850C() != EnumC1710X.ASYMMETRIC_PUBLIC) {
                    z2 = false;
                }
                i3++;
            }
        }
    }

    /* renamed from: p */
    public List m605p(byte[] bArr) {
        List list = (List) ((ConcurrentHashMap) this.f885b).get(new C0993l(bArr));
        return list != null ? list : Collections.emptyList();
    }

    /* renamed from: q */
    public AbstractC1032d0 m606q(C1542d c1542d, String str) {
        boolean isInstance;
        AbstractC1032d0 mo2222a;
        AbstractC1547i.m3505e("key", str);
        C1040h0 c1040h0 = (C1040h0) this.f885b;
        c1040h0.getClass();
        LinkedHashMap linkedHashMap = c1040h0.f3656a;
        AbstractC1032d0 abstractC1032d0 = (AbstractC1032d0) linkedHashMap.get(str);
        Class cls = c1542d.f5530b;
        AbstractC1547i.m3505e("jClass", cls);
        Map map = C1542d.f5527c;
        AbstractC1547i.m3503c("null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.get, V of kotlin.collections.MapsKt__MapsKt.get>", map);
        Integer num = (Integer) map.get(cls);
        if (num != null) {
            isInstance = AbstractC1561w.m3514b(num.intValue(), abstractC1032d0);
        } else {
            if (cls.isPrimitive()) {
                cls = AbstractC0415l.m965g0(AbstractC1559u.m3511a(cls));
            }
            isInstance = cls.isInstance(abstractC1032d0);
        }
        InterfaceC1036f0 interfaceC1036f0 = (InterfaceC1036f0) this.f886c;
        if (isInstance) {
            if (interfaceC1036f0 instanceof C1028b0) {
                C1028b0 c1028b0 = (C1028b0) interfaceC1036f0;
                AbstractC1547i.m3502b(abstractC1032d0);
                C1057x c1057x = c1028b0.f3636d;
                if (c1057x != null) {
                    C1685d c1685d = c1028b0.f3637e;
                    AbstractC1547i.m3502b(c1685d);
                    AbstractC1023Y.m2211a(abstractC1032d0, c1685d, c1057x);
                }
            }
            AbstractC1547i.m3503c("null cannot be cast to non-null type T of androidx.lifecycle.viewmodel.ViewModelProviderImpl.getViewModel", abstractC1032d0);
            return abstractC1032d0;
        }
        C1402c c1402c = new C1402c((AbstractC1401b) this.f887d);
        ((LinkedHashMap) c1402c.f5130a).put(C1450c.f5369a, str);
        try {
            try {
                mo2222a = interfaceC1036f0.mo2232c(c1542d, c1402c);
            } catch (AbstractMethodError unused) {
                mo2222a = interfaceC1036f0.mo2210b(AbstractC0415l.m963f0(c1542d), c1402c);
            }
        } catch (AbstractMethodError unused2) {
            mo2222a = interfaceC1036f0.mo2222a(AbstractC0415l.m963f0(c1542d));
        }
        AbstractC1547i.m3505e("viewModel", mo2222a);
        AbstractC1032d0 abstractC1032d02 = (AbstractC1032d0) linkedHashMap.put(str, mo2222a);
        if (abstractC1032d02 != null) {
            abstractC1032d02.m2229b();
        }
        return mo2222a;
    }

    /* renamed from: r */
    public boolean m607r(CharSequence charSequence, int i, int i3, C0965w c0965w) {
        if ((c0965w.f3181c & 3) == 0) {
            C0946d c0946d = (C0946d) this.f887d;
            C0980a m1985c = c0965w.m1985c();
            int m1132a = m1985c.m1132a(8);
            if (m1132a != 0) {
                ((ByteBuffer) m1985c.f1907e).getShort(m1132a + m1985c.f1904b);
            }
            c0946d.getClass();
            ThreadLocal threadLocal = C0946d.f3130b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i < i3) {
                sb.append(charSequence.charAt(i));
                i++;
            }
            TextPaint textPaint = c0946d.f3131a;
            String sb2 = sb.toString();
            int i4 = AbstractC0230e.f825a;
            boolean m551a = AbstractC0229d.m551a(textPaint, sb2);
            int i5 = c0965w.f3181c & 4;
            c0965w.f3181c = m551a ? i5 | 2 : i5 | 1;
        }
        return (c0965w.f3181c & 3) == 2;
    }

    /* renamed from: s */
    public boolean m608s(int i, C2240d c2240d, C2382f c2382f) {
        int[] iArr = c2240d.f7417p0;
        int i3 = iArr[0];
        C2272b c2272b = (C2272b) this.f886c;
        c2272b.f7589a = i3;
        c2272b.f7590b = iArr[1];
        c2272b.f7591c = c2240d.m4696q();
        c2272b.f7592d = c2240d.m4692k();
        c2272b.f7597i = false;
        c2272b.f7598j = i;
        boolean z2 = c2272b.f7589a == 3;
        boolean z3 = c2272b.f7590b == 3;
        boolean z4 = z2 && c2240d.f7382W > 0.0f;
        boolean z5 = z3 && c2240d.f7382W > 0.0f;
        int[] iArr2 = c2240d.f7421t;
        if (z4 && iArr2[0] == 4) {
            c2272b.f7589a = 1;
        }
        if (z5 && iArr2[1] == 4) {
            c2272b.f7590b = 1;
        }
        c2382f.m4947b(c2240d, c2272b);
        c2240d.m4681O(c2272b.f7593e);
        c2240d.m4678L(c2272b.f7594f);
        c2240d.f7364E = c2272b.f7596h;
        c2240d.m4675I(c2272b.f7595g);
        c2272b.f7598j = 0;
        return c2272b.f7597i;
    }

    public String toString() {
        switch (this.f884a) {
            case 5:
                return AbstractC0997p.m2091a((C1726g0) this.f885b).toString();
            default:
                return super.toString();
        }
    }

    /* renamed from: u */
    public Object m609u(CharSequence charSequence, int i, int i3, int i4, boolean z2, InterfaceC0957o interfaceC0957o) {
        int i5;
        char c3;
        C0959q c0959q = new C0959q((C0962t) ((C0040j) this.f886c).f119d);
        int codePointAt = Character.codePointAt(charSequence, i);
        boolean z3 = true;
        int i6 = 0;
        int i7 = i;
        loop0: while (true) {
            i5 = i7;
            while (i7 < i3 && i6 < i4 && z3) {
                SparseArray sparseArray = c0959q.f3159c.f3172a;
                C0962t c0962t = sparseArray == null ? null : (C0962t) sparseArray.get(codePointAt);
                if (c0959q.f3157a == 2) {
                    if (c0962t != null) {
                        c0959q.f3159c = c0962t;
                        c0959q.f3162f++;
                    } else {
                        if (codePointAt == 65038) {
                            c0959q.m1973a();
                        } else if (codePointAt != 65039) {
                            C0962t c0962t2 = c0959q.f3159c;
                            if (c0962t2.f3173b != null) {
                                if (c0959q.f3162f != 1) {
                                    c0959q.f3160d = c0962t2;
                                    c0959q.m1973a();
                                } else if (c0959q.m1974b()) {
                                    c0959q.f3160d = c0959q.f3159c;
                                    c0959q.m1973a();
                                } else {
                                    c0959q.m1973a();
                                }
                                c3 = 3;
                            } else {
                                c0959q.m1973a();
                            }
                        }
                        c3 = 1;
                    }
                    c3 = 2;
                } else if (c0962t == null) {
                    c0959q.m1973a();
                    c3 = 1;
                } else {
                    c0959q.f3157a = 2;
                    c0959q.f3159c = c0962t;
                    c0959q.f3162f = 1;
                    c3 = 2;
                }
                c0959q.f3161e = codePointAt;
                if (c3 == 1) {
                    i7 = Character.charCount(Character.codePointAt(charSequence, i5)) + i5;
                    if (i7 < i3) {
                        codePointAt = Character.codePointAt(charSequence, i7);
                    }
                } else if (c3 == 2) {
                    int charCount = Character.charCount(codePointAt) + i7;
                    if (charCount < i3) {
                        codePointAt = Character.codePointAt(charSequence, charCount);
                    }
                    i7 = charCount;
                } else if (c3 == 3) {
                    if (z2 || !m607r(charSequence, i5, i7, c0959q.f3160d.f3173b)) {
                        z3 = interfaceC0957o.mo472b(charSequence, i5, i7, c0959q.f3160d.f3173b);
                        i6++;
                    }
                }
            }
        }
        if (c0959q.f3157a == 2 && c0959q.f3159c.f3173b != null && ((c0959q.f3162f > 1 || c0959q.m1974b()) && i6 < i4 && z3 && (z2 || !m607r(charSequence, i5, i7, c0959q.f3159c.f3173b)))) {
            interfaceC0957o.mo472b(charSequence, i5, i7, c0959q.f3159c.f3173b);
        }
        return interfaceC0957o.mo471a();
    }

    /* renamed from: w */
    public void m610w() {
        ((TypedArray) this.f886c).recycle();
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01dd A[SYNTHETIC] */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String m611x(String str) {
        C0136w m637e;
        List<String> list;
        int i;
        int i3;
        String str2;
        int i4;
        String str3 = null;
        try {
            String str4 = "https://www.youtube.com/results?search_query=" + URLEncoder.encode(str, "UTF-8");
            C0040j c0040j = new C0040j(3);
            c0040j.m136J(str4);
            c0040j.m154t("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36");
            c0040j.m154t("Accept-Language", "en-US,en;q=0.9");
            c0040j.m154t("Cookie", "CONSENT=YES+1; PREF=tz=UTC");
            C0338g m139c = c0040j.m139c();
            C0133t c0133t = (C0133t) this.f887d;
            c0133t.getClass();
            m637e = new C0258j(c0133t, m139c, false).m637e();
            try {
            } finally {
            }
        } catch (Exception e) {
            AbstractC2059a.m4319c("Error scraping YouTube: ", e.getMessage(), "YouTubeManager");
        }
        if (!m637e.m298b()) {
            AbstractC0730a.m1584l(m637e, null);
            return null;
        }
        C0137x c0137x = m637e.f577h;
        if (c0137x == null) {
            AbstractC0730a.m1584l(m637e, null);
            return null;
        }
        String m302f = c0137x.m302f();
        Pattern compile = Pattern.compile("\\s+");
        AbstractC1547i.m3504d("compile(...)", compile);
        AbstractC2049j.m4294Y0(0);
        Matcher matcher = compile.matcher(str);
        if (matcher.find()) {
            ArrayList arrayList = new ArrayList(10);
            int i5 = 0;
            while (true) {
                arrayList.add(str.subSequence(i5, matcher.start()).toString());
                i5 = matcher.end();
                if (!matcher.find()) {
                    break;
                }
                str3 = null;
            }
            arrayList.add(str.subSequence(i5, str.length()).toString());
            list = arrayList;
        } else {
            list = AbstractC0979a.m2020C(str.toString());
        }
        ArrayList arrayList2 = new ArrayList(AbstractC0931k.m1935k0(list));
        for (String str5 : list) {
            Locale locale = Locale.ROOT;
            AbstractC1547i.m3504d("ROOT", locale);
            String lowerCase = str5.toLowerCase(locale);
            AbstractC1547i.m3504d("toLowerCase(...)", lowerCase);
            arrayList2.add(lowerCase);
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList2.iterator();
        while (true) {
            i = 1;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            String str6 = (String) next;
            if (str6.length() > 1 && !AbstractC0930j.m1931g0("song", "video", "gana", "track", "music", "play", "part").contains(str6)) {
                arrayList3.add(next);
            }
        }
        InterfaceC2003g m4275a = C2047h.m4275a(new C2047h("\"videoRenderer\"\\s*:\\s*\\{\"videoId\"\\s*:\\s*\"([a-zA-Z0-9_-]{11})\".*?\"title\"\\s*:\\s*\\{\"runs\"\\s*:\\s*\\[\\{\"text\"\\s*:\\s*\"([^\"]+)\""), m302f);
        List<C2044e> m4232v0 = AbstractC2005i.m4232v0(m4275a instanceof InterfaceC2000d ? ((InterfaceC2000d) m4275a).mo4228b() : new C2010n(m4275a));
        int i6 = -1;
        String str7 = str3;
        for (C2044e c2044e : m4232v0) {
            String str8 = (String) ((C2043d) c2044e.m4274a()).get(i);
            String str9 = (String) ((C2043d) c2044e.m4274a()).get(2);
            Locale locale2 = Locale.ROOT;
            AbstractC1547i.m3504d("ROOT", locale2);
            String lowerCase2 = str9.toLowerCase(locale2);
            AbstractC1547i.m3504d("toLowerCase(...)", lowerCase2);
            if (arrayList3.isEmpty()) {
                str2 = str8;
                i3 = 0;
            } else {
                Iterator it2 = arrayList3.iterator();
                i3 = 0;
                while (it2.hasNext()) {
                    String str10 = str8;
                    if (AbstractC2049j.m4276G0(lowerCase2, (String) it2.next(), false) && (i3 = i3 + 1) < 0) {
                        AbstractC0930j.m1933i0();
                        throw null;
                    }
                    str8 = str10;
                }
                str2 = str8;
            }
            if (!AbstractC2049j.m4276G0(lowerCase2, "1 hour", false)) {
                if (!AbstractC2049j.m4276G0(lowerCase2, "jukebox", false)) {
                    if (AbstractC2049j.m4276G0(lowerCase2, "playlist", false)) {
                    }
                    i4 = i3;
                    if (i4 <= i6) {
                        i6 = i4;
                        str7 = str2;
                    }
                    i = 1;
                }
            }
            i3--;
            i4 = i3;
            if (i4 <= i6) {
            }
            i = 1;
        }
        if (i6 > 0 && str7 != null) {
            Log.i("YouTubeManager", "Smart scraper found best match vid=" + str7 + " with score=" + i6);
            AbstractC0730a.m1584l(m637e, null);
            return str7;
        }
        if (!m4232v0.isEmpty()) {
            String str11 = (String) ((C2043d) ((C2044e) m4232v0.get(0)).m4274a()).get(1);
            Log.i("YouTubeManager", "Smart scraper using top ranked search result vid=" + str11);
            AbstractC0730a.m1584l(m637e, null);
            return str11;
        }
        Pattern compile2 = Pattern.compile("\"videoRenderer\"\\s*:\\s*\\{[^}]*\"videoId\"\\s*:\\s*\"([a-zA-Z0-9_-]{11})\"");
        AbstractC1547i.m3504d("compile(...)", compile2);
        Matcher matcher2 = compile2.matcher(m302f);
        AbstractC1547i.m3504d("matcher(...)", matcher2);
        C2044e m2040c = AbstractC0979a.m2040c(matcher2, 0, m302f);
        if (m2040c != null) {
            String str12 = (String) ((C2043d) m2040c.m4274a()).get(1);
            Log.i("YouTubeManager", "Smart scraper matched generic videoRenderer vid=" + str12);
            AbstractC0730a.m1584l(m637e, null);
            return str12;
        }
        Log.w("YouTubeManager", "No videoRenderer found for '" + str + "'");
        AbstractC0730a.m1584l(m637e, null);
        return null;
    }

    /* renamed from: y */
    public void m612y(int i) {
        if (i != 16 && i != 32) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 128-bit and 256-bit AES keys are supported", Integer.valueOf(i * 8)));
        }
        this.f885b = Integer.valueOf(i);
    }

    /* renamed from: z */
    public void m613z(C2241e c2241e, int i, int i3, int i4) {
        int i5 = c2241e.f7389b0;
        int i6 = c2241e.f7391c0;
        c2241e.f7389b0 = 0;
        c2241e.f7391c0 = 0;
        c2241e.m4681O(i3);
        c2241e.m4678L(i4);
        if (i5 < 0) {
            c2241e.f7389b0 = 0;
        } else {
            c2241e.f7389b0 = i5;
        }
        if (i6 < 0) {
            c2241e.f7391c0 = 0;
        } else {
            c2241e.f7391c0 = i6;
        }
        C2241e c2241e2 = (C2241e) this.f887d;
        c2241e2.f7443t0 = i;
        c2241e2.m4710U();
    }

    public C0247h(C0373b c0373b) {
        this.f884a = 1;
        this.f885b = c0373b;
        Collection collection = C0938r.f3124b;
        C2269v m4744b = AbstractC2265r.m4744b(collection);
        this.f886c = m4744b;
        this.f887d = new C1606d(11, m4744b);
        String string = c0373b.f1314a.getString("key_chat_history", null);
        if (string != null) {
            try {
                Collection collection2 = (List) c0373b.f1316c.m4186b(string, new C0372a().f7514b);
                if (collection2 != null) {
                    collection = collection2;
                }
            } catch (Exception unused) {
            }
        }
        m4744b.m4751g(collection);
    }

    public C0247h(JarvisApp jarvisApp, C0197c c0197c) {
        this.f884a = 0;
        this.f885b = jarvisApp;
        this.f886c = c0197c;
        C0132s c0132s = new C0132s();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c0132s.m292a(10L, timeUnit);
        c0132s.m293b(10L, timeUnit);
        this.f887d = new C0133t(c0132s);
    }

    public C0247h(C1040h0 c1040h0, InterfaceC1036f0 interfaceC1036f0, AbstractC1401b abstractC1401b) {
        this.f884a = 10;
        AbstractC1547i.m3505e("store", c1040h0);
        AbstractC1547i.m3505e("extras", abstractC1401b);
        this.f885b = c1040h0;
        this.f886c = interfaceC1036f0;
        this.f887d = abstractC1401b;
    }

    public C0247h(InterfaceC0583b interfaceC0583b, View view) {
        Object c0586e;
        this.f884a = 3;
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            c0586e = new C0588g();
        } else {
            c0586e = i >= 33 ? new C0586e() : null;
        }
        this.f885b = c0586e;
        this.f886c = interfaceC0583b;
        this.f887d = view;
    }

    public C0247h(byte[] bArr) {
        this.f884a = 16;
        AbstractC1888n.m4145a(bArr.length);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        this.f885b = secretKeySpec;
        if (AbstractC0087a.m231d(1)) {
            Cipher cipher = (Cipher) C1883i.f6511b.f6513a.m4143a("AES/ECB/NoPadding");
            cipher.init(1, secretKeySpec);
            byte[] m892u = AbstractC0407d.m892u(cipher.doFinal(new byte[16]));
            this.f886c = m892u;
            this.f887d = AbstractC0407d.m892u(m892u);
            return;
        }
        throw new GeneralSecurityException("Can not use AES-CMAC in FIPS-mode.");
    }

    public C0247h(Runnable runnable) {
        this.f884a = 2;
        this.f886c = new CopyOnWriteArrayList();
        this.f887d = new HashMap();
        this.f885b = runnable;
    }

    public C0247h(Context context, TypedArray typedArray) {
        this.f884a = 15;
        this.f885b = context;
        this.f886c = typedArray;
    }

    public C0247h(Context context, LocationManager locationManager) {
        this.f884a = 11;
        this.f887d = new C1418K();
        this.f885b = context;
        this.f886c = locationManager;
    }

    public C0247h(C2241e c2241e) {
        this.f884a = 18;
        this.f885b = new ArrayList();
        this.f886c = new C2272b();
        this.f887d = c2241e;
    }

    public C0247h(C0040j c0040j, C0752e c0752e, C0946d c0946d, Set set) {
        this.f884a = 4;
        this.f885b = c0752e;
        this.f886c = c0040j;
        this.f887d = c0946d;
        if (set.isEmpty()) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            int[] iArr = (int[]) it.next();
            String str = new String(iArr, 0, iArr.length);
            m609u(str, 0, str.length(), 1, true, new C0958p(str, 0));
        }
    }

    public C0247h(ConcurrentHashMap concurrentHashMap, C0992k c0992k, C1515a c1515a, Class cls) {
        this.f884a = 6;
        this.f885b = concurrentHashMap;
        this.f886c = c0992k;
        this.f887d = c1515a;
    }

    public C0247h(C1726g0 c1726g0, List list) {
        this.f884a = 5;
        this.f885b = c1726g0;
        this.f886c = list;
        this.f887d = C1515a.f5520b;
    }
}
