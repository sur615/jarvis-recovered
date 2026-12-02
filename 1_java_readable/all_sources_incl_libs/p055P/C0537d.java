package p055P;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;
import android.view.View;
import com.jarvis.assistant.data.model.GeminiConstants;
import java.util.Iterator;
import java.util.List;
import p001A0.AbstractC0001a;
import p010C1.AbstractC0087a;
import p051O.AbstractC0485e;

/* renamed from: P.d */
/* loaded from: classes.dex */
public final class C0537d implements InterfaceC0535c, InterfaceC0539e {

    /* renamed from: b */
    public final /* synthetic */ int f1943b;

    /* renamed from: c */
    public Object f1944c;

    /* renamed from: d */
    public int f1945d;

    /* renamed from: e */
    public int f1946e;

    /* renamed from: f */
    public Object f1947f;

    /* renamed from: g */
    public Cloneable f1948g;

    public /* synthetic */ C0537d() {
        this.f1943b = 0;
    }

    /* renamed from: a */
    public void m1252a(C0574v0 c0574v0, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if ((((C0548i0) it.next()).f1973a.mo1262c() & 8) != 0) {
                ((View) this.f1947f).setTranslationY(AbstractC0001a.m2c(this.f1946e, 0, r3.f1973a.mo1261b()));
                return;
            }
        }
    }

    @Override // p055P.InterfaceC0539e
    /* renamed from: b */
    public ClipData mo87b() {
        return (ClipData) this.f1944c;
    }

    @Override // p055P.InterfaceC0535c
    /* renamed from: d */
    public C0541f mo89d() {
        return new C0541f(new C0537d(this));
    }

    @Override // p055P.InterfaceC0539e
    /* renamed from: g */
    public int mo92g() {
        return this.f1946e;
    }

    @Override // p055P.InterfaceC0539e
    /* renamed from: i */
    public ContentInfo mo94i() {
        return null;
    }

    @Override // p055P.InterfaceC0535c
    /* renamed from: j */
    public void mo95j(Uri uri) {
        this.f1947f = uri;
    }

    @Override // p055P.InterfaceC0539e
    /* renamed from: k */
    public int mo96k() {
        return this.f1945d;
    }

    @Override // p055P.InterfaceC0535c
    /* renamed from: m */
    public void mo98m(int i) {
        this.f1946e = i;
    }

    @Override // p055P.InterfaceC0535c
    public void setExtras(Bundle bundle) {
        this.f1948g = bundle;
    }

    public String toString() {
        String str;
        switch (this.f1943b) {
            case 1:
                StringBuilder sb = new StringBuilder("ContentInfoCompat{clip=");
                sb.append(((ClipData) this.f1944c).getDescription());
                sb.append(", source=");
                int i = this.f1945d;
                sb.append(i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? String.valueOf(i) : "SOURCE_PROCESS_TEXT" : "SOURCE_AUTOFILL" : "SOURCE_DRAG_AND_DROP" : "SOURCE_INPUT_METHOD" : "SOURCE_CLIPBOARD" : "SOURCE_APP");
                sb.append(", flags=");
                int i3 = this.f1946e;
                sb.append((i3 & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i3));
                String str2 = GeminiConstants.RELEASE_API_KEY;
                Uri uri = (Uri) this.f1947f;
                if (uri == null) {
                    str = GeminiConstants.RELEASE_API_KEY;
                } else {
                    str = ", hasLinkUri(" + uri.toString().length() + ")";
                }
                sb.append(str);
                if (((Bundle) this.f1948g) != null) {
                    str2 = ", hasExtras";
                }
                return AbstractC0087a.m243p(sb, str2, "}");
            default:
                return super.toString();
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [int[], java.lang.Cloneable] */
    public C0537d(View view) {
        this.f1943b = 2;
        this.f1948g = new int[2];
        this.f1947f = view;
    }

    public C0537d(C0537d c0537d) {
        this.f1943b = 1;
        ClipData clipData = (ClipData) c0537d.f1944c;
        clipData.getClass();
        this.f1944c = clipData;
        int i = c0537d.f1945d;
        AbstractC0485e.m1093b(i, 0, 5, "source");
        this.f1945d = i;
        int i3 = c0537d.f1946e;
        if ((i3 & 1) == i3) {
            this.f1946e = i3;
            this.f1947f = (Uri) c0537d.f1947f;
            this.f1948g = (Bundle) c0537d.f1948g;
        } else {
            throw new IllegalArgumentException("Requested flags 0x" + Integer.toHexString(i3) + ", but only 0x" + Integer.toHexString(1) + " are allowed");
        }
    }
}
