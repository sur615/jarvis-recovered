package p122h1;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import androidx.room.CoroutinesRoom;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.DBUtil;
import com.google.crypto.tink.shaded.protobuf.AbstractC1269j;
import com.jarvis.assistant.R;
import com.jarvis.assistant.data.memory.MemoryDatabase_Impl;
import com.jarvis.assistant.data.model.ChatTurn;
import com.jarvis.assistant.data.model.GeminiConstants;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.jvm.internal.AbstractC1547i;
import p006B1.C0044a;
import p010C1.AbstractC0087a;
import p024G.AbstractC0226a;
import p026G1.C0247h;
import p034I1.C0338g;
import p034I1.C0341j;
import p034I1.C0342k;
import p034I1.C0343l;
import p034I1.C0344m;
import p034I1.C0345n;
import p034I1.C0346o;
import p034I1.C0347p;
import p034I1.C0348q;
import p034I1.C0349r;
import p034I1.C0350s;
import p034I1.C0351t;
import p034I1.CallableC0333b;
import p038J1.C0373b;
import p040K2.AbstractC0415l;
import p070S2.AbstractC0730a;
import p088Y1.AbstractC0929i;
import p088Y1.C0938r;
import p103c2.EnumC1187a;
import p108d2.AbstractC1379c;
import p135l0.C1606d;
import p140m1.EnumC1710X;
import p140m1.EnumC1748r0;
import p141n.AbstractC1795R0;
import p141n.C1784L0;
import p141n.C1856s;
import p163s2.AbstractC2049j;
import p167t2.AbstractC2103C;
import p167t2.AbstractC2168v;
import p178w2.AbstractC2265r;
import p178w2.C2269v;
import p178w2.InterfaceC2261n;
import p186y2.C2355e;

/* renamed from: h1.o */
/* loaded from: classes.dex */
public final class C1465o {

    /* renamed from: a */
    public final Object f5393a;

    /* renamed from: b */
    public final Object f5394b;

    /* renamed from: c */
    public final Object f5395c;

    /* renamed from: d */
    public final Object f5396d;

    /* renamed from: e */
    public final Object f5397e;

    /* renamed from: f */
    public final Object f5398f;

    public /* synthetic */ C1465o(ViewGroup viewGroup, ImageButton imageButton, View view, View view2, View view3, View view4) {
        this.f5393a = viewGroup;
        this.f5394b = imageButton;
        this.f5395c = view;
        this.f5396d = view2;
        this.f5397e = view3;
        this.f5398f = view4;
    }

    /* renamed from: b */
    public static boolean m3431b(int[] iArr, int i) {
        for (int i3 : iArr) {
            if (i3 == i) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: c */
    public static C1465o m3432c(String str, AbstractC1269j abstractC1269j, EnumC1710X enumC1710X, EnumC1748r0 enumC1748r0, Integer num) {
        if (enumC1748r0 == EnumC1748r0.RAW) {
            if (num != null) {
                throw new GeneralSecurityException("Keys with output prefix type raw should not have an id requirement.");
            }
        } else if (num == null) {
            throw new GeneralSecurityException("Keys with output prefix type different from raw should have an id requirement.");
        }
        return new C1465o(str, abstractC1269j, enumC1710X, enumC1748r0, num);
    }

    /* renamed from: d */
    public static ColorStateList m3433d(Context context, int i) {
        int m4045c = AbstractC1795R0.m4045c(context, R.attr.colorControlHighlight);
        int m4044b = AbstractC1795R0.m4044b(context, R.attr.colorButtonNormal);
        int[] iArr = AbstractC1795R0.f6267b;
        int[] iArr2 = AbstractC1795R0.f6269d;
        int m543c = AbstractC0226a.m543c(m4045c, i);
        return new ColorStateList(new int[][]{iArr, iArr2, AbstractC1795R0.f6268c, AbstractC1795R0.f6271f}, new int[]{m4044b, m543c, AbstractC0226a.m543c(m4045c, i), i});
    }

    /* renamed from: g */
    public static LayerDrawable m3434g(C1784L0 c1784l0, Context context, int i) {
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        BitmapDrawable bitmapDrawable3;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i);
        Drawable m4036c = c1784l0.m4036c(context, R.drawable.abc_star_black_48dp);
        Drawable m4036c2 = c1784l0.m4036c(context, R.drawable.abc_star_half_black_48dp);
        if ((m4036c instanceof BitmapDrawable) && m4036c.getIntrinsicWidth() == dimensionPixelSize && m4036c.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable = (BitmapDrawable) m4036c;
            bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
        } else {
            Bitmap createBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            m4036c.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            m4036c.draw(canvas);
            bitmapDrawable = new BitmapDrawable(createBitmap);
            bitmapDrawable2 = new BitmapDrawable(createBitmap);
        }
        bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
        if ((m4036c2 instanceof BitmapDrawable) && m4036c2.getIntrinsicWidth() == dimensionPixelSize && m4036c2.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable3 = (BitmapDrawable) m4036c2;
        } else {
            Bitmap createBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(createBitmap2);
            m4036c2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            m4036c2.draw(canvas2);
            bitmapDrawable3 = new BitmapDrawable(createBitmap2);
        }
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
        layerDrawable.setId(0, android.R.id.background);
        layerDrawable.setId(1, android.R.id.secondaryProgress);
        layerDrawable.setId(2, android.R.id.progress);
        return layerDrawable;
    }

    /* renamed from: o */
    public static void m3435o(Drawable drawable, int i, PorterDuff.Mode mode) {
        Drawable mutate = drawable.mutate();
        if (mode == null) {
            mode = C1856s.f6427b;
        }
        mutate.setColorFilter(C1856s.m4114c(i, mode));
    }

    /* renamed from: a */
    public void m3436a(String str, String str2) {
        AbstractC1547i.m3505e("userText", str);
        AbstractC1547i.m3505e("jarvisText", str2);
        String obj = AbstractC2049j.m4303h1(str).toString();
        String obj2 = AbstractC2049j.m4303h1(str2).toString();
        if (obj.length() == 0 && obj2.length() == 0) {
            return;
        }
        C2269v c2269v = (C2269v) this.f5397e;
        ArrayList m1914F0 = AbstractC0929i.m1914F0((Collection) c2269v.m4750f());
        m1914F0.add(new ChatTurn(null, obj, obj2, 0L, 9, null));
        if (m1914F0.size() > 30) {
            ChatTurn chatTurn = (ChatTurn) m1914F0.remove(0);
            StringBuilder sb = (StringBuilder) this.f5398f;
            if (sb.length() < 800) {
                sb.append(chatTurn.getUserTranscript() + " -> " + chatTurn.getJarvisResponse() + "; ");
            }
        }
        c2269v.m4751g(m1914F0);
        m3443l(obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object m3437e(String str, AbstractC1379c abstractC1379c) {
        C0343l c0343l;
        Object obj;
        int i;
        String obj2;
        C1465o c1465o;
        String str2;
        String str3;
        if (abstractC1379c instanceof C0343l) {
            c0343l = (C0343l) abstractC1379c;
            int i3 = c0343l.f1189f;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c0343l.f1189f = i3 - Integer.MIN_VALUE;
                obj = c0343l.f1187d;
                EnumC1187a enumC1187a = EnumC1187a.f4024b;
                i = c0343l.f1189f;
                if (i != 0) {
                    AbstractC0730a.m1569P(obj);
                    Pattern compile = Pattern.compile("(?i)^(hey jarvis|jarvis|please)?\\s*(forget that|forget my|forget about|forget|bhool jao)\\s*");
                    AbstractC1547i.m3504d("compile(...)", compile);
                    AbstractC1547i.m3505e("input", str);
                    String replaceAll = compile.matcher(str).replaceAll(GeminiConstants.RELEASE_API_KEY);
                    AbstractC1547i.m3504d("replaceAll(...)", replaceAll);
                    obj2 = AbstractC2049j.m4303h1(replaceAll).toString();
                    if (AbstractC2049j.m4286Q0(obj2)) {
                        return "Please tell me what you would like me to forget, Sir.";
                    }
                    c0343l.f1185b = this;
                    c0343l.f1186c = obj2;
                    c0343l.f1189f = 1;
                    obj = ((C0351t) this.f5393a).m718a(obj2, c0343l);
                    if (obj == enumC1187a) {
                        return enumC1187a;
                    }
                    c1465o = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj2 = c0343l.f1186c;
                    c1465o = c0343l.f1185b;
                    AbstractC0730a.m1569P(obj);
                }
                if (((Number) obj).intValue() <= 0) {
                    str2 = "Sir, I have erased ";
                    str3 = " from my persistent memory.";
                } else {
                    str2 = "I couldn't find any memory matching '";
                    str3 = "'.";
                }
                String m241n = AbstractC0087a.m241n(str2, obj2, str3);
                ((C0247h) c1465o.f5395c).m593b(obj2, m241n);
                return m241n;
            }
        }
        c0343l = new C0343l(this, abstractC1379c);
        obj = c0343l.f1187d;
        EnumC1187a enumC1187a2 = EnumC1187a.f4024b;
        i = c0343l.f1189f;
        if (i != 0) {
        }
        if (((Number) obj).intValue() <= 0) {
        }
        String m241n2 = AbstractC0087a.m241n(str2, obj2, str3);
        ((C0247h) c1465o.f5395c).m593b(obj2, m241n2);
        return m241n2;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object m3438f(AbstractC1379c abstractC1379c) {
        C0344m c0344m;
        int i;
        C1465o c1465o;
        C0341j c0341j;
        if (abstractC1379c instanceof C0344m) {
            c0344m = (C0344m) abstractC1379c;
            int i3 = c0344m.f1193e;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c0344m.f1193e = i3 - Integer.MIN_VALUE;
                Object obj = c0344m.f1191c;
                EnumC1187a enumC1187a = EnumC1187a.f4024b;
                i = c0344m.f1193e;
                if (i != 0) {
                    AbstractC0730a.m1569P(obj);
                    SharedPreferences sharedPreferences = ((C0373b) this.f5394b).f1314a;
                    String str = GeminiConstants.RELEASE_API_KEY;
                    String string = sharedPreferences.getString("key_user_birthday", GeminiConstants.RELEASE_API_KEY);
                    if (string != null) {
                        str = string;
                    }
                    if (!AbstractC2049j.m4286Q0(str)) {
                        String m241n = AbstractC0087a.m241n("Sir, your birthday is ", str, ".");
                        ((C0247h) this.f5395c).m593b("When is my birthday?", m241n);
                        return m241n;
                    }
                    c0344m.f1190b = this;
                    c0344m.f1193e = 1;
                    C0338g c0338g = ((C0351t) this.f5393a).f1221a;
                    c0338g.getClass();
                    RoomSQLiteQuery acquire = RoomSQLiteQuery.acquire("SELECT * FROM memories WHERE rawText LIKE '%' || ? || '%' OR `key` LIKE '%' || ? || '%' OR `value` LIKE '%' || ? || '%' ORDER BY timestamp DESC", 3);
                    acquire.bindString(1, "birthday");
                    acquire.bindString(2, "birthday");
                    acquire.bindString(3, "birthday");
                    obj = CoroutinesRoom.execute((MemoryDatabase_Impl) c0338g.f1171c, false, DBUtil.createCancellationSignal(), new CallableC0333b(c0338g, acquire, 2), c0344m);
                    if (obj == enumC1187a) {
                        return enumC1187a;
                    }
                    c1465o = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c1465o = c0344m.f1190b;
                    AbstractC0730a.m1569P(obj);
                }
                c0341j = (C0341j) AbstractC0929i.m1919q0((List) obj);
                if (c0341j != null) {
                    ((C0247h) c1465o.f5395c).m593b("When is my birthday?", "Sir, you haven't told me your birthday yet. You can tell me 'My birthday is 15th August' and I will save it.");
                    return "Sir, you haven't told me your birthday yet. You can tell me 'My birthday is 15th August' and I will save it.";
                }
                C0373b c0373b = (C0373b) c1465o.f5394b;
                String str2 = c0341j.f1181d;
                AbstractC1547i.m3505e("value", str2);
                c0373b.f1314a.edit().putString("key_user_birthday", AbstractC2049j.m4303h1(str2).toString()).commit();
                String str3 = "Sir, your birthday is " + str2 + ".";
                ((C0247h) c1465o.f5395c).m593b("When is my birthday?", str3);
                return str3;
            }
        }
        c0344m = new C0344m(this, abstractC1379c);
        Object obj2 = c0344m.f1191c;
        EnumC1187a enumC1187a2 = EnumC1187a.f4024b;
        i = c0344m.f1193e;
        if (i != 0) {
        }
        c0341j = (C0341j) AbstractC0929i.m1919q0((List) obj2);
        if (c0341j != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object m3439h(AbstractC1379c abstractC1379c) {
        C0345n c0345n;
        int i;
        C1465o c1465o;
        ArrayList arrayList;
        if (abstractC1379c instanceof C0345n) {
            c0345n = (C0345n) abstractC1379c;
            int i3 = c0345n.f1197e;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c0345n.f1197e = i3 - Integer.MIN_VALUE;
                Object obj = c0345n.f1195c;
                EnumC1187a enumC1187a = EnumC1187a.f4024b;
                i = c0345n.f1197e;
                if (i != 0) {
                    AbstractC0730a.m1569P(obj);
                    c0345n.f1194b = this;
                    c0345n.f1197e = 1;
                    obj = ((C0351t) this.f5393a).m719b(c0345n);
                    if (obj == enumC1187a) {
                        return enumC1187a;
                    }
                    c1465o = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c1465o = c0345n.f1194b;
                    AbstractC0730a.m1569P(obj);
                }
                arrayList = new ArrayList();
                for (Object obj2 : (List) obj) {
                    if (AbstractC1547i.m3501a(((C0341j) obj2).f1179b, "Routines")) {
                        arrayList.add(obj2);
                    }
                }
                if (arrayList.isEmpty()) {
                    String m241n = AbstractC0087a.m241n("Sir, here is your recorded daily routine: ", AbstractC0929i.m1923u0(arrayList, "; ", null, null, new C0044a(4), 30), ".");
                    ((C0247h) c1465o.f5395c).m593b("What is my routine?", m241n);
                    return m241n;
                }
                boolean m4286Q0 = AbstractC2049j.m4286Q0(((C0373b) c1465o.f5394b).m782e());
                C0247h c0247h = (C0247h) c1465o.f5395c;
                if (m4286Q0) {
                    c0247h.m593b("What is my routine?", "Sir, you haven't recorded your routine yet. Tell me 'I wake up at 7 am' or 'I go to the gym at 6 pm' and I will save it.");
                    return "Sir, you haven't recorded your routine yet. Tell me 'I wake up at 7 am' or 'I go to the gym at 6 pm' and I will save it.";
                }
                String str = "Sir, your daily routine is: " + ((C0373b) c1465o.f5394b).m782e() + ".";
                c0247h.m593b("What is my routine?", str);
                return str;
            }
        }
        c0345n = new C0345n(this, abstractC1379c);
        Object obj3 = c0345n.f1195c;
        EnumC1187a enumC1187a2 = EnumC1187a.f4024b;
        i = c0345n.f1197e;
        if (i != 0) {
        }
        arrayList = new ArrayList();
        while (r10.hasNext()) {
        }
        if (arrayList.isEmpty()) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object m3440i(AbstractC1379c abstractC1379c) {
        C0346o c0346o;
        int i;
        C1465o c1465o;
        List list;
        C0373b c0373b;
        String m791n;
        String string;
        String string2;
        String string3;
        String string4;
        List<ChatTurn> m1910B0;
        if (abstractC1379c instanceof C0346o) {
            c0346o = (C0346o) abstractC1379c;
            int i3 = c0346o.f1201e;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c0346o.f1201e = i3 - Integer.MIN_VALUE;
                Object obj = c0346o.f1199c;
                EnumC1187a enumC1187a = EnumC1187a.f4024b;
                i = c0346o.f1201e;
                if (i != 0) {
                    AbstractC0730a.m1569P(obj);
                    c0346o.f1198b = this;
                    c0346o.f1201e = 1;
                    obj = ((C0351t) this.f5393a).m719b(c0346o);
                    if (obj == enumC1187a) {
                        return enumC1187a;
                    }
                    c1465o = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c1465o = c0346o.f1198b;
                    AbstractC0730a.m1569P(obj);
                }
                list = (List) obj;
                String m3445n = c1465o.m3445n("my favorite song");
                StringBuilder sb = new StringBuilder("\n[USER PERSONAL PROFILE & MEMORY CORE - PERMANENT STORAGE]:\n");
                c0373b = (C0373b) c1465o.f5394b;
                m791n = c0373b.m791n();
                if (AbstractC2049j.m4286Q0(m791n)) {
                    m791n = "Sir";
                }
                sb.append("- User's Preferred Name: " + ((Object) m791n) + "\n");
                SharedPreferences sharedPreferences = c0373b.f1314a;
                String str = GeminiConstants.RELEASE_API_KEY;
                string = sharedPreferences.getString("key_user_birthday", GeminiConstants.RELEASE_API_KEY);
                if (string == null) {
                    string = GeminiConstants.RELEASE_API_KEY;
                }
                if (AbstractC2049j.m4286Q0(string)) {
                    string = "Not specified yet";
                }
                sb.append("- User's Birthday: " + ((Object) string) + "\n");
                sb.append("- User's Known Favorite Song: " + m3445n + "\n");
                string2 = sharedPreferences.getString("key_favorite_app", GeminiConstants.RELEASE_API_KEY);
                if (string2 == null) {
                    string2 = GeminiConstants.RELEASE_API_KEY;
                }
                if (AbstractC2049j.m4286Q0(string2)) {
                    string2 = "YouTube";
                }
                sb.append("- User's Favorite App: " + ((Object) string2) + "\n");
                string3 = sharedPreferences.getString("key_user_location", GeminiConstants.RELEASE_API_KEY);
                if (string3 == null) {
                    string3 = GeminiConstants.RELEASE_API_KEY;
                }
                if (!AbstractC2049j.m4286Q0(string3)) {
                    String string5 = sharedPreferences.getString("key_user_location", GeminiConstants.RELEASE_API_KEY);
                    if (string5 == null) {
                        string5 = GeminiConstants.RELEASE_API_KEY;
                    }
                    sb.append("- User's Location: " + string5 + "\n");
                }
                string4 = sharedPreferences.getString("key_user_age", GeminiConstants.RELEASE_API_KEY);
                if (string4 == null) {
                    string4 = GeminiConstants.RELEASE_API_KEY;
                }
                if (!AbstractC2049j.m4286Q0(string4)) {
                    String string6 = sharedPreferences.getString("key_user_age", GeminiConstants.RELEASE_API_KEY);
                    if (string6 != null) {
                        str = string6;
                    }
                    sb.append("- User's Age: " + str + " years old\n");
                }
                if (!AbstractC2049j.m4286Q0(c0373b.m782e())) {
                    sb.append("- User's Daily Routine: " + c0373b.m782e() + "\n");
                }
                if (!list.isEmpty()) {
                    sb.append("\n[ALL PERMANENT MEMORIES FROM DATABASE]:\n");
                    for (C0341j c0341j : AbstractC0929i.m1909A0(list, 40)) {
                        StringBuilder m246s = AbstractC0087a.m246s("- [", c0341j.f1179b, "] ");
                        m246s.append(c0341j.f1182e);
                        m246s.append("\n");
                        sb.append(m246s.toString());
                    }
                }
                m1910B0 = AbstractC0929i.m1910B0((List) ((C2269v) ((InterfaceC2261n) ((C1606d) ((C0247h) c1465o.f5395c).f887d).f5726c)).m4750f(), 15);
                if (!m1910B0.isEmpty()) {
                    sb.append("\n[PERSISTENT DIALOGUE HISTORY ACROSS APP RESTARTS]:\nYou remember what was discussed in previous conversations with the user:\n");
                    for (ChatTurn chatTurn : m1910B0) {
                        String obj2 = AbstractC2049j.m4303h1(chatTurn.getUserTranscript()).toString();
                        String obj3 = AbstractC2049j.m4303h1(chatTurn.getJarvisResponse()).toString();
                        if (!AbstractC2049j.m4286Q0(obj2) && !AbstractC2049j.m4286Q0(obj3) && !obj2.equals("(Audio query)") && !obj3.equals("(Audio response)")) {
                            sb.append("User: \"" + obj2 + "\"\n");
                            sb.append("JARVIS: \"" + obj3 + "\"\n");
                        }
                    }
                }
                String sb2 = sb.toString();
                AbstractC1547i.m3504d("toString(...)", sb2);
                return sb2;
            }
        }
        c0346o = new C0346o(this, abstractC1379c);
        Object obj4 = c0346o.f1199c;
        EnumC1187a enumC1187a2 = EnumC1187a.f4024b;
        i = c0346o.f1201e;
        if (i != 0) {
        }
        list = (List) obj4;
        String m3445n2 = c1465o.m3445n("my favorite song");
        StringBuilder sb3 = new StringBuilder("\n[USER PERSONAL PROFILE & MEMORY CORE - PERMANENT STORAGE]:\n");
        c0373b = (C0373b) c1465o.f5394b;
        m791n = c0373b.m791n();
        if (AbstractC2049j.m4286Q0(m791n)) {
        }
        sb3.append("- User's Preferred Name: " + ((Object) m791n) + "\n");
        SharedPreferences sharedPreferences2 = c0373b.f1314a;
        String str2 = GeminiConstants.RELEASE_API_KEY;
        string = sharedPreferences2.getString("key_user_birthday", GeminiConstants.RELEASE_API_KEY);
        if (string == null) {
        }
        if (AbstractC2049j.m4286Q0(string)) {
        }
        sb3.append("- User's Birthday: " + ((Object) string) + "\n");
        sb3.append("- User's Known Favorite Song: " + m3445n2 + "\n");
        string2 = sharedPreferences2.getString("key_favorite_app", GeminiConstants.RELEASE_API_KEY);
        if (string2 == null) {
        }
        if (AbstractC2049j.m4286Q0(string2)) {
        }
        sb3.append("- User's Favorite App: " + ((Object) string2) + "\n");
        string3 = sharedPreferences2.getString("key_user_location", GeminiConstants.RELEASE_API_KEY);
        if (string3 == null) {
        }
        if (!AbstractC2049j.m4286Q0(string3)) {
        }
        string4 = sharedPreferences2.getString("key_user_age", GeminiConstants.RELEASE_API_KEY);
        if (string4 == null) {
        }
        if (!AbstractC2049j.m4286Q0(string4)) {
        }
        if (!AbstractC2049j.m4286Q0(c0373b.m782e())) {
        }
        if (!list.isEmpty()) {
        }
        m1910B0 = AbstractC0929i.m1910B0((List) ((C2269v) ((InterfaceC2261n) ((C1606d) ((C0247h) c1465o.f5395c).f887d).f5726c)).m4750f(), 15);
        if (!m1910B0.isEmpty()) {
        }
        String sb22 = sb3.toString();
        AbstractC1547i.m3504d("toString(...)", sb22);
        return sb22;
    }

    /* renamed from: j */
    public ColorStateList m3441j(Context context, int i) {
        if (i == R.drawable.abc_edit_text_material) {
            return AbstractC0415l.m961c0(context, R.color.abc_tint_edittext);
        }
        if (i == R.drawable.abc_switch_track_mtrl_alpha) {
            return AbstractC0415l.m961c0(context, R.color.abc_tint_switch_track);
        }
        if (i != R.drawable.abc_switch_thumb_material) {
            if (i == R.drawable.abc_btn_default_mtrl_shape) {
                return m3433d(context, AbstractC1795R0.m4045c(context, R.attr.colorButtonNormal));
            }
            if (i == R.drawable.abc_btn_borderless_material) {
                return m3433d(context, 0);
            }
            if (i == R.drawable.abc_btn_colored_material) {
                return m3433d(context, AbstractC1795R0.m4045c(context, R.attr.colorAccent));
            }
            if (i == R.drawable.abc_spinner_mtrl_am_alpha || i == R.drawable.abc_spinner_textfield_background_material) {
                return AbstractC0415l.m961c0(context, R.color.abc_tint_spinner);
            }
            if (m3431b((int[]) this.f5394b, i)) {
                return AbstractC1795R0.m4046d(context, R.attr.colorControlNormal);
            }
            if (m3431b((int[]) this.f5397e, i)) {
                return AbstractC0415l.m961c0(context, R.color.abc_tint_default);
            }
            if (m3431b((int[]) this.f5398f, i)) {
                return AbstractC0415l.m961c0(context, R.color.abc_tint_btn_checkable);
            }
            if (i == R.drawable.abc_seekbar_thumb_material) {
                return AbstractC0415l.m961c0(context, R.color.abc_tint_seek_thumb);
            }
            return null;
        }
        int[][] iArr = new int[3][];
        int[] iArr2 = new int[3];
        ColorStateList m4046d = AbstractC1795R0.m4046d(context, R.attr.colorSwitchThumbNormal);
        if (m4046d == null || !m4046d.isStateful()) {
            iArr[0] = AbstractC1795R0.f6267b;
            iArr2[0] = AbstractC1795R0.m4044b(context, R.attr.colorSwitchThumbNormal);
            iArr[1] = AbstractC1795R0.f6270e;
            iArr2[1] = AbstractC1795R0.m4045c(context, R.attr.colorControlActivated);
            iArr[2] = AbstractC1795R0.f6271f;
            iArr2[2] = AbstractC1795R0.m4045c(context, R.attr.colorSwitchThumbNormal);
        } else {
            int[] iArr3 = AbstractC1795R0.f6267b;
            iArr[0] = iArr3;
            iArr2[0] = m4046d.getColorForState(iArr3, 0);
            iArr[1] = AbstractC1795R0.f6270e;
            iArr2[1] = AbstractC1795R0.m4045c(context, R.attr.colorControlActivated);
            iArr[2] = AbstractC1795R0.f6271f;
            iArr2[2] = m4046d.getDefaultColor();
        }
        return new ColorStateList(iArr, iArr2);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object m3442k(AbstractC1379c abstractC1379c) {
        C0347p c0347p;
        int i;
        C1465o c1465o;
        List list;
        if (abstractC1379c instanceof C0347p) {
            c0347p = (C0347p) abstractC1379c;
            int i3 = c0347p.f1205e;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c0347p.f1205e = i3 - Integer.MIN_VALUE;
                Object obj = c0347p.f1203c;
                EnumC1187a enumC1187a = EnumC1187a.f4024b;
                i = c0347p.f1205e;
                if (i != 0) {
                    AbstractC0730a.m1569P(obj);
                    c0347p.f1202b = this;
                    c0347p.f1205e = 1;
                    obj = ((C0351t) this.f5393a).m719b(c0347p);
                    if (obj == enumC1187a) {
                        return enumC1187a;
                    }
                    c1465o = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c1465o = c0347p.f1202b;
                    AbstractC0730a.m1569P(obj);
                }
                list = (List) obj;
                if (!list.isEmpty()) {
                    return "My memory core is currently clear, Sir. Tell me anything about your life, habits, or preferences and I will never forget it.";
                }
                String str = "Sir, I remember " + list.size() + " key facts about you in my Memory Core, including: " + AbstractC0929i.m1923u0(AbstractC0929i.m1909A0(list, 6), ". ", null, null, new C0044a(5), 30) + ".";
                ((C0247h) c1465o.f5395c).m593b("What do you remember about me?", str);
                return str;
            }
        }
        c0347p = new C0347p(this, abstractC1379c);
        Object obj2 = c0347p.f1203c;
        EnumC1187a enumC1187a2 = EnumC1187a.f4024b;
        i = c0347p.f1205e;
        if (i != 0) {
        }
        list = (List) obj2;
        if (!list.isEmpty()) {
        }
    }

    /* renamed from: l */
    public void m3443l(String str) {
        AbstractC1547i.m3505e("userSpeech", str);
        String obj = AbstractC2049j.m4303h1(str).toString();
        if (AbstractC2049j.m4286Q0(obj) || obj.length() < 3) {
            return;
        }
        AbstractC2168v.m4514q((C2355e) this.f5396d, AbstractC2103C.f7001b, null, new C0348q(obj, this, null), 2);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object m3444m(String str, AbstractC1379c abstractC1379c) {
        C0349r c0349r;
        int i;
        C1465o c1465o;
        String str2;
        String str3;
        if (abstractC1379c instanceof C0349r) {
            c0349r = (C0349r) abstractC1379c;
            int i3 = c0349r.f1216g;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c0349r.f1216g = i3 - Integer.MIN_VALUE;
                C0349r c0349r2 = c0349r;
                Object obj = c0349r2.f1214e;
                EnumC1187a enumC1187a = EnumC1187a.f4024b;
                i = c0349r2.f1216g;
                if (i != 0) {
                    AbstractC0730a.m1569P(obj);
                    Pattern compile = Pattern.compile("(?i)^(hey jarvis|jarvis|please)?\\s*(remember that|remember to|remember|yaad rakhna ki|yaad rakhna)\\s*");
                    AbstractC1547i.m3504d("compile(...)", compile);
                    AbstractC1547i.m3505e("input", str);
                    String replaceAll = compile.matcher(str).replaceAll(GeminiConstants.RELEASE_API_KEY);
                    AbstractC1547i.m3504d("replaceAll(...)", replaceAll);
                    String obj2 = AbstractC2049j.m4303h1(replaceAll).toString();
                    if (AbstractC2049j.m4286Q0(obj2)) {
                        return "I didn't catch what you'd like me to remember, Sir.";
                    }
                    m3443l(obj2);
                    Locale locale = Locale.ROOT;
                    String m244q = AbstractC0087a.m244q(locale, "ROOT", obj2, locale, "toLowerCase(...)");
                    String str4 = (AbstractC2049j.m4276G0(m244q, "favorite", false) || AbstractC2049j.m4276G0(m244q, "prefer", false) || AbstractC2049j.m4276G0(m244q, "like", false) || AbstractC2049j.m4276G0(m244q, "song", false) || AbstractC2049j.m4276G0(m244q, "music", false) || AbstractC2049j.m4276G0(m244q, "app", false) || AbstractC2049j.m4276G0(m244q, "pasand", false)) ? "Preferences" : (AbstractC2049j.m4276G0(m244q, "routine", false) || AbstractC2049j.m4276G0(m244q, "gym", false) || AbstractC2049j.m4276G0(m244q, "work", false) || AbstractC2049j.m4276G0(m244q, "wake up", false) || AbstractC2049j.m4276G0(m244q, "sleep", false) || AbstractC2049j.m4276G0(m244q, "at ", false) || AbstractC2049j.m4276G0(m244q, "pm", false) || AbstractC2049j.m4276G0(m244q, "am", false)) ? "Routines" : (AbstractC2049j.m4276G0(m244q, "name", false) || AbstractC2049j.m4276G0(m244q, "birthday", false) || AbstractC2049j.m4276G0(m244q, "live in", false) || AbstractC2049j.m4276G0(m244q, "age", false) || AbstractC2049j.m4276G0(m244q, "i am", false) || AbstractC2049j.m4276G0(m244q, "my ", false) || AbstractC2049j.m4276G0(m244q, "mera", false) || AbstractC2049j.m4276G0(m244q, "meri", false)) ? "Personal" : (AbstractC2049j.m4276G0(m244q, "call", false) || AbstractC2049j.m4276G0(m244q, "contact", false) || AbstractC2049j.m4276G0(m244q, "phone", false) || AbstractC2049j.m4276G0(m244q, "number", false) || AbstractC2049j.m4276G0(m244q, "friend", false) || AbstractC2049j.m4276G0(m244q, "brother", false) || AbstractC2049j.m4276G0(m244q, "sister", false) || AbstractC2049j.m4276G0(m244q, "mom", false) || AbstractC2049j.m4276G0(m244q, "dad", false) || AbstractC2049j.m4276G0(m244q, "bhai", false) || AbstractC2049j.m4276G0(m244q, "dost", false)) ? "Contacts" : "Notes";
                    String obj3 = AbstractC2049j.m4303h1(AbstractC2049j.m4302g1(40, obj2)).toString();
                    c0349r2.f1211b = this;
                    c0349r2.f1212c = obj2;
                    c0349r2.f1213d = str4;
                    c0349r2.f1216g = 1;
                    if (((C0351t) this.f5393a).m720c(obj2, str4, obj3, obj2, c0349r2) == enumC1187a) {
                        return enumC1187a;
                    }
                    c1465o = this;
                    str2 = obj2;
                    str3 = str4;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str3 = c0349r2.f1213d;
                    str2 = c0349r2.f1212c;
                    c1465o = c0349r2.f1211b;
                    AbstractC0730a.m1569P(obj);
                }
                Log.i("MemoryManager", "Saved long-term memory in category '" + str3 + "': " + str2);
                String m241n = AbstractC0087a.m241n("Sir, I have permanently committed that to memory: ", str2, ".");
                ((C0247h) c1465o.f5395c).m593b(str2, m241n);
                return m241n;
            }
        }
        c0349r = new C0349r(this, abstractC1379c);
        C0349r c0349r22 = c0349r;
        Object obj4 = c0349r22.f1214e;
        EnumC1187a enumC1187a2 = EnumC1187a.f4024b;
        i = c0349r22.f1216g;
        if (i != 0) {
        }
        Log.i("MemoryManager", "Saved long-term memory in category '" + str3 + "': " + str2);
        String m241n2 = AbstractC0087a.m241n("Sir, I have permanently committed that to memory: ", str2, ".");
        ((C0247h) c1465o.f5395c).m593b(str2, m241n2);
        return m241n2;
    }

    /* renamed from: n */
    public String m3445n(String str) {
        Object next;
        AbstractC1547i.m3505e("rawQuery", str);
        Locale locale = Locale.ROOT;
        AbstractC1547i.m3504d("ROOT", locale);
        String lowerCase = str.toLowerCase(locale);
        AbstractC1547i.m3504d("toLowerCase(...)", lowerCase);
        String obj = AbstractC2049j.m4303h1(lowerCase).toString();
        if (!AbstractC1547i.m3501a(obj, "my favorite song") && !AbstractC1547i.m3501a(obj, "my favourite song") && !AbstractC1547i.m3501a(obj, "favorite song") && !AbstractC1547i.m3501a(obj, "favourite song") && !AbstractC1547i.m3501a(obj, "my song") && !AbstractC1547i.m3501a(obj, "my favorite") && !AbstractC1547i.m3501a(obj, "my favourite") && !AbstractC1547i.m3501a(obj, "something i like") && !AbstractC1547i.m3501a(obj, "a song i like") && !AbstractC1547i.m3501a(obj, "mera favorite gana") && !AbstractC1547i.m3501a(obj, "mera favourite gana") && !AbstractC1547i.m3501a(obj, "mera favorite song") && !AbstractC1547i.m3501a(obj, "mera favourite song") && !AbstractC1547i.m3501a(obj, "mera pasandida gana") && !AbstractC1547i.m3501a(obj, "pasandida gana")) {
            return str;
        }
        C0373b c0373b = (C0373b) this.f5394b;
        String m783f = c0373b.m783f();
        if (!AbstractC2049j.m4286Q0(m783f)) {
            return m783f;
        }
        Iterator it = c0373b.m787j().entrySet().iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                int intValue = ((Number) ((Map.Entry) next).getValue()).intValue();
                do {
                    Object next2 = it.next();
                    int intValue2 = ((Number) ((Map.Entry) next2).getValue()).intValue();
                    if (intValue < intValue2) {
                        next = next2;
                        intValue = intValue2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        Map.Entry entry = (Map.Entry) next;
        String str2 = entry != null ? (String) entry.getKey() : null;
        return (str2 == null || AbstractC2049j.m4286Q0(str2)) ? "Tadipaar" : str2;
    }

    /* renamed from: p */
    public void m3446p(String str) {
        Object next;
        String m783f;
        AbstractC1547i.m3505e("rawQuery", str);
        Pattern compile = Pattern.compile("(?i)\\s+(song|video|gana|track|music|audio)$");
        AbstractC1547i.m3504d("compile(...)", compile);
        String replaceAll = compile.matcher(str).replaceAll(GeminiConstants.RELEASE_API_KEY);
        AbstractC1547i.m3504d("replaceAll(...)", replaceAll);
        Pattern compile2 = Pattern.compile("(?i)^(play|chalao|bajao)\\s+");
        AbstractC1547i.m3504d("compile(...)", compile2);
        String replaceAll2 = compile2.matcher(replaceAll).replaceAll(GeminiConstants.RELEASE_API_KEY);
        AbstractC1547i.m3504d("replaceAll(...)", replaceAll2);
        String obj = AbstractC2049j.m4303h1(replaceAll2).toString();
        if (AbstractC2049j.m4286Q0(obj) || obj.equalsIgnoreCase("my favorite song") || obj.equalsIgnoreCase("favorite song")) {
            return;
        }
        C0373b c0373b = (C0373b) this.f5394b;
        String obj2 = AbstractC2049j.m4303h1(obj).toString();
        if (AbstractC2049j.m4286Q0(obj2)) {
            m783f = c0373b.m783f();
        } else {
            Map m787j = c0373b.m787j();
            Locale locale = Locale.ROOT;
            String lowerCase = obj2.toLowerCase(locale);
            AbstractC1547i.m3504d("toLowerCase(...)", lowerCase);
            int intValue = ((Number) m787j.getOrDefault(lowerCase, 0)).intValue() + 1;
            Integer valueOf = Integer.valueOf(intValue);
            String lowerCase2 = obj2.toLowerCase(locale);
            AbstractC1547i.m3504d("toLowerCase(...)", lowerCase2);
            m787j.put(lowerCase2, valueOf);
            SharedPreferences sharedPreferences = c0373b.f1314a;
            sharedPreferences.edit().putString("key_song_counts", c0373b.f1316c.m4188d(m787j)).apply();
            if (AbstractC2049j.m4286Q0(c0373b.m783f()) || intValue >= 2) {
                Iterator it = m787j.entrySet().iterator();
                if (it.hasNext()) {
                    next = it.next();
                    if (it.hasNext()) {
                        int intValue2 = ((Number) ((Map.Entry) next).getValue()).intValue();
                        do {
                            Object next2 = it.next();
                            int intValue3 = ((Number) ((Map.Entry) next2).getValue()).intValue();
                            if (intValue2 < intValue3) {
                                next = next2;
                                intValue2 = intValue3;
                            }
                        } while (it.hasNext());
                    }
                } else {
                    next = null;
                }
                Map.Entry entry = (Map.Entry) next;
                String str2 = entry != null ? (String) entry.getKey() : null;
                if (str2 != null && !AbstractC2049j.m4286Q0(str2)) {
                    sharedPreferences.edit().putString("key_favorite_song", AbstractC2049j.m4303h1(obj2).toString()).commit();
                }
            }
            m783f = c0373b.m783f();
        }
        Log.i("MemoryManager", AbstractC0087a.m225C("Tracked song play: '", obj, "'. Current top favorite: '", m783f, "'"));
        AbstractC2168v.m4514q((C2355e) this.f5396d, AbstractC2103C.f7001b, null, new C0350s(this, obj, m783f, null), 2);
    }

    public C1465o(C0351t c0351t, C0373b c0373b, C0247h c0247h, C2355e c2355e) {
        AbstractC1547i.m3505e("scope", c2355e);
        this.f5393a = c0351t;
        this.f5394b = c0373b;
        this.f5395c = c0247h;
        this.f5396d = c2355e;
        this.f5397e = AbstractC2265r.m4744b(C0938r.f3124b);
        this.f5398f = new StringBuilder();
        AbstractC2168v.m4514q(c2355e, AbstractC2103C.f7001b, null, new C0342k(this, null), 2);
    }

    public C1465o(String str, AbstractC1269j abstractC1269j, EnumC1710X enumC1710X, EnumC1748r0 enumC1748r0, Integer num) {
        this.f5393a = str;
        this.f5394b = AbstractC1470t.m3449b(str);
        this.f5395c = abstractC1269j;
        this.f5396d = enumC1710X;
        this.f5397e = enumC1748r0;
        this.f5398f = num;
    }

    public C1465o() {
        this.f5393a = new int[]{R.drawable.abc_textfield_search_default_mtrl_alpha, R.drawable.abc_textfield_default_mtrl_alpha, R.drawable.abc_ab_share_pack_mtrl_alpha};
        this.f5394b = new int[]{R.drawable.abc_ic_commit_search_api_mtrl_alpha, R.drawable.abc_seekbar_tick_mark_material, R.drawable.abc_ic_menu_share_mtrl_alpha, R.drawable.abc_ic_menu_copy_mtrl_am_alpha, R.drawable.abc_ic_menu_cut_mtrl_alpha, R.drawable.abc_ic_menu_selectall_mtrl_alpha, R.drawable.abc_ic_menu_paste_mtrl_am_alpha};
        this.f5395c = new int[]{R.drawable.abc_textfield_activated_mtrl_alpha, R.drawable.abc_textfield_search_activated_mtrl_alpha, R.drawable.abc_cab_background_top_mtrl_alpha, R.drawable.abc_text_cursor_material, R.drawable.abc_text_select_handle_left_mtrl, R.drawable.abc_text_select_handle_middle_mtrl, R.drawable.abc_text_select_handle_right_mtrl};
        this.f5396d = new int[]{R.drawable.abc_popup_background_mtrl_mult, R.drawable.abc_cab_background_internal_bg, R.drawable.abc_menu_hardkey_panel_mtrl_mult};
        this.f5397e = new int[]{R.drawable.abc_tab_indicator_material, R.drawable.abc_textfield_search_material};
        this.f5398f = new int[]{R.drawable.abc_btn_check_material, R.drawable.abc_btn_radio_material, R.drawable.abc_btn_check_material_anim, R.drawable.abc_btn_radio_material_anim};
    }
}
