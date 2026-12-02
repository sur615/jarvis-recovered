package p020F;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.graphics.drawable.Drawable;
import android.security.keystore.KeyGenParameterSpec;
import android.util.AttributeSet;
import android.util.Xml;
import android.widget.ImageView;
import com.sun.jna.Function;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.ProviderException;
import java.util.ArrayList;
import java.util.Arrays;
import javax.crypto.KeyGenerator;
import kotlin.jvm.internal.AbstractC1547i;
import org.xmlpull.v1.XmlPullParserException;
import p008C.AbstractC0078a;
import p011C2.C0121h;
import p011C2.EnumC0134u;
import p019E2.C0197c;
import p026G1.C0247h;
import p040K2.AbstractC0415l;
import p055P.AbstractC0521P;
import p077V.AbstractC0781f;
import p089Z.C0958p;
import p116g.AbstractC1399a;
import p141n.AbstractC1843l0;
import p141n.C1856s;
import p142n0.AbstractC1874c;
import p168u.AbstractC2179e;

/* renamed from: F.d */
/* loaded from: classes.dex */
public final class C0201d {

    /* renamed from: a */
    public final /* synthetic */ int f725a;

    /* renamed from: b */
    public int f726b;

    /* renamed from: c */
    public final Object f727c;

    /* renamed from: d */
    public Object f728d;

    public C0201d(EnumC0134u enumC0134u, int i, String str) {
        this.f725a = 1;
        this.f727c = enumC0134u;
        this.f726b = i;
        this.f728d = str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:111:0x01c8, code lost:
    
        throw new org.xmlpull.v1.XmlPullParserException(r3.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C0201d m510c(Resources resources, int i, Resources.Theme theme) {
        int next;
        float f3;
        int i3;
        float f4;
        float f5;
        float f6;
        float f7;
        int i4;
        Shader radialGradient;
        XmlResourceParser xml = resources.getXml(i);
        AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
        do {
            next = xml.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        String name = xml.getName();
        name.getClass();
        if (!name.equals("gradient")) {
            if (name.equals("selector")) {
                ColorStateList m509b = AbstractC0200c.m509b(resources, xml, asAttributeSet, theme);
                return new C0201d((Shader) null, m509b, m509b.getDefaultColor());
            }
            throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
        }
        String name2 = xml.getName();
        if (!name2.equals("gradient")) {
            throw new XmlPullParserException(xml.getPositionDescription() + ": invalid gradient color tag " + name2);
        }
        TypedArray m500f = AbstractC0199b.m500f(resources, theme, asAttributeSet, AbstractC0078a.f336d);
        float f8 = !AbstractC0199b.m497c(xml, "startX") ? 0.0f : m500f.getFloat(8, 0.0f);
        float f9 = !AbstractC0199b.m497c(xml, "startY") ? 0.0f : m500f.getFloat(9, 0.0f);
        float f10 = !AbstractC0199b.m497c(xml, "endX") ? 0.0f : m500f.getFloat(10, 0.0f);
        float f11 = !AbstractC0199b.m497c(xml, "endY") ? 0.0f : m500f.getFloat(11, 0.0f);
        float f12 = !AbstractC0199b.m497c(xml, "centerX") ? 0.0f : m500f.getFloat(3, 0.0f);
        float f13 = !AbstractC0199b.m497c(xml, "centerY") ? 0.0f : m500f.getFloat(4, 0.0f);
        int i5 = !AbstractC0199b.m497c(xml, "type") ? 0 : m500f.getInt(2, 0);
        int color = !AbstractC0199b.m497c(xml, "startColor") ? 0 : m500f.getColor(0, 0);
        boolean m497c = AbstractC0199b.m497c(xml, "centerColor");
        int color2 = !AbstractC0199b.m497c(xml, "centerColor") ? 0 : m500f.getColor(7, 0);
        int color3 = !AbstractC0199b.m497c(xml, "endColor") ? 0 : m500f.getColor(1, 0);
        if (AbstractC0199b.m497c(xml, "tileMode")) {
            f3 = f12;
            i3 = m500f.getInt(6, 0);
        } else {
            f3 = f12;
            i3 = 0;
        }
        if (AbstractC0199b.m497c(xml, "gradientRadius")) {
            f4 = f13;
            f5 = m500f.getFloat(5, 0.0f);
        } else {
            f4 = f13;
            f5 = 0.0f;
        }
        m500f.recycle();
        int depth = xml.getDepth() + 1;
        float f14 = f5;
        ArrayList arrayList = new ArrayList(20);
        float f15 = f11;
        ArrayList arrayList2 = new ArrayList(20);
        while (true) {
            int next2 = xml.next();
            f6 = f10;
            if (next2 == 1) {
                f7 = f9;
                break;
            }
            int depth2 = xml.getDepth();
            f7 = f9;
            if (depth2 < depth && next2 == 3) {
                break;
            }
            if (next2 == 2 && depth2 <= depth && xml.getName().equals("item")) {
                TypedArray m500f2 = AbstractC0199b.m500f(resources, theme, asAttributeSet, AbstractC0078a.f337e);
                boolean hasValue = m500f2.hasValue(0);
                boolean hasValue2 = m500f2.hasValue(1);
                if (!hasValue || !hasValue2) {
                    break;
                }
                int color4 = m500f2.getColor(0, 0);
                float f16 = m500f2.getFloat(1, 0.0f);
                m500f2.recycle();
                arrayList2.add(Integer.valueOf(color4));
                arrayList.add(Float.valueOf(f16));
            }
            f10 = f6;
            f9 = f7;
        }
        C0197c c0197c = arrayList2.size() > 0 ? new C0197c(arrayList2, arrayList) : null;
        if (c0197c == null) {
            c0197c = m497c ? new C0197c(color, color2, color3) : new C0197c(color, color3);
        }
        if (i5 == 1) {
            float f17 = f3;
            float f18 = f4;
            i4 = 0;
            if (f14 <= 0.0f) {
                throw new XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
            }
            radialGradient = new RadialGradient(f17, f18, f14, (int[]) c0197c.f709c, (float[]) c0197c.f710d, i3 != 1 ? i3 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR : Shader.TileMode.REPEAT);
        } else if (i5 != 2) {
            i4 = 0;
            radialGradient = new LinearGradient(f8, f7, f6, f15, (int[]) c0197c.f709c, (float[]) c0197c.f710d, i3 != 1 ? i3 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR : Shader.TileMode.REPEAT);
        } else {
            i4 = 0;
            radialGradient = new SweepGradient(f3, f4, (int[]) c0197c.f709c, (float[]) c0197c.f710d);
        }
        return new C0201d(radialGradient, (ColorStateList) null, i4);
    }

    /* renamed from: a */
    public void m511a() {
        C0121h c0121h;
        ImageView imageView = (ImageView) this.f727c;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            AbstractC1843l0.m4101a(drawable);
        }
        if (drawable == null || (c0121h = (C0121h) this.f728d) == null) {
            return;
        }
        C1856s.m4116e(drawable, c0121h, imageView.getDrawableState());
    }

    /* renamed from: b */
    public C0958p m512b() {
        int i = this.f726b;
        if (i == 0 && ((KeyGenParameterSpec) this.f728d) == null) {
            throw new IllegalArgumentException("build() called before setKeyGenParameterSpec or setKeyScheme.");
        }
        if (i == 1) {
            this.f728d = new KeyGenParameterSpec.Builder((String) this.f727c, 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setKeySize(Function.MAX_NARGS).build();
        }
        KeyGenParameterSpec keyGenParameterSpec = (KeyGenParameterSpec) this.f728d;
        if (keyGenParameterSpec == null) {
            throw new NullPointerException("KeyGenParameterSpec was null after build() check");
        }
        Object obj = AbstractC1874c.f6485a;
        if (keyGenParameterSpec.getKeySize() != 256) {
            throw new IllegalArgumentException("invalid key size, want 256 bits got " + keyGenParameterSpec.getKeySize() + " bits");
        }
        if (!Arrays.equals(keyGenParameterSpec.getBlockModes(), new String[]{"GCM"})) {
            throw new IllegalArgumentException("invalid block mode, want GCM got " + Arrays.toString(keyGenParameterSpec.getBlockModes()));
        }
        if (keyGenParameterSpec.getPurposes() != 3) {
            throw new IllegalArgumentException("invalid purposes mode, want PURPOSE_ENCRYPT | PURPOSE_DECRYPT got " + keyGenParameterSpec.getPurposes());
        }
        if (!Arrays.equals(keyGenParameterSpec.getEncryptionPaddings(), new String[]{"NoPadding"})) {
            throw new IllegalArgumentException("invalid padding mode, want NoPadding got " + Arrays.toString(keyGenParameterSpec.getEncryptionPaddings()));
        }
        if (keyGenParameterSpec.isUserAuthenticationRequired() && keyGenParameterSpec.getUserAuthenticationValidityDurationSeconds() < 1) {
            throw new IllegalArgumentException("per-operation authentication is not supported (UserAuthenticationValidityDurationSeconds must be >0)");
        }
        synchronized (AbstractC1874c.f6485a) {
            String keystoreAlias = keyGenParameterSpec.getKeystoreAlias();
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            if (!keyStore.containsAlias(keystoreAlias)) {
                try {
                    KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
                    keyGenerator.init(keyGenParameterSpec);
                    keyGenerator.generateKey();
                } catch (ProviderException e) {
                    throw new GeneralSecurityException(e.getMessage(), e);
                }
            }
        }
        return new C0958p(keyGenParameterSpec.getKeystoreAlias(), (KeyGenParameterSpec) this.f728d);
    }

    /* renamed from: d */
    public boolean m513d() {
        ColorStateList colorStateList;
        return ((Shader) this.f727c) == null && (colorStateList = (ColorStateList) this.f728d) != null && colorStateList.isStateful();
    }

    /* renamed from: e */
    public void m514e(AttributeSet attributeSet, int i) {
        int resourceId;
        ImageView imageView = (ImageView) this.f727c;
        Context context = imageView.getContext();
        int[] iArr = AbstractC1399a.f5108f;
        C0247h m589t = C0247h.m589t(context, attributeSet, iArr, i);
        AbstractC0521P.m1223k(imageView, imageView.getContext(), iArr, attributeSet, (TypedArray) m589t.f886c, i);
        try {
            Drawable drawable = imageView.getDrawable();
            TypedArray typedArray = (TypedArray) m589t.f886c;
            if (drawable == null && (resourceId = typedArray.getResourceId(1, -1)) != -1 && (drawable = AbstractC0415l.m962d0(imageView.getContext(), resourceId)) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                AbstractC1843l0.m4101a(drawable);
            }
            if (typedArray.hasValue(2)) {
                AbstractC0781f.m1678c(imageView, m589t.m600k(2));
            }
            if (typedArray.hasValue(3)) {
                AbstractC0781f.m1679d(imageView, AbstractC1843l0.m4103c(typedArray.getInt(3, -1), null));
            }
            m589t.m610w();
        } catch (Throwable th) {
            m589t.m610w();
            throw th;
        }
    }

    /* renamed from: f */
    public void m515f() {
        if (AbstractC2179e.m4564a(1) != 0) {
            throw new IllegalArgumentException("Unsupported scheme: ".concat("AES256_GCM"));
        }
        if (((KeyGenParameterSpec) this.f728d) != null) {
            throw new IllegalArgumentException("KeyScheme set after setting a KeyGenParamSpec");
        }
        this.f726b = 1;
    }

    public String toString() {
        switch (this.f725a) {
            case 1:
                StringBuilder sb = new StringBuilder();
                if (((EnumC0134u) this.f727c) == EnumC0134u.f550c) {
                    sb.append("HTTP/1.0");
                } else {
                    sb.append("HTTP/1.1");
                }
                sb.append(' ');
                sb.append(this.f726b);
                sb.append(' ');
                sb.append((String) this.f728d);
                String sb2 = sb.toString();
                AbstractC1547i.m3504d("StringBuilder().apply(builderAction).toString()", sb2);
                return sb2;
            default:
                return super.toString();
        }
    }

    public C0201d(ImageView imageView) {
        this.f725a = 2;
        this.f726b = 0;
        this.f727c = imageView;
    }

    public C0201d(Shader shader, ColorStateList colorStateList, int i) {
        this.f725a = 0;
        this.f727c = shader;
        this.f728d = colorStateList;
        this.f726b = i;
    }

    public C0201d(Context context) {
        this.f725a = 3;
        context.getApplicationContext();
        this.f727c = "_androidx_security_master_key_";
    }
}
