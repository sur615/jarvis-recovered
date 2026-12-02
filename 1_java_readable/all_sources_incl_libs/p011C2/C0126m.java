package p011C2;

import android.content.ContextWrapper;
import android.net.Uri;
import android.util.Log;
import android.webkit.WebResourceResponse;
import com.jarvis.assistant.data.model.GeminiConstants;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.zip.GZIPInputStream;
import kotlin.jvm.internal.AbstractC1547i;
import p135l0.C1606d;
import p163s2.AbstractC2049j;
import p180x0.C2289d;
import p180x0.C2290e;

/* renamed from: C2.m */
/* loaded from: classes.dex */
public final class C0126m {

    /* renamed from: a */
    public final ArrayList f470a;

    public C0126m() {
        this.f470a = new ArrayList(20);
    }

    /* renamed from: a */
    public void m273a(String str, String str2) {
        AbstractC1547i.m3505e("name", str);
        AbstractC1547i.m3505e("value", str2);
        ArrayList arrayList = this.f470a;
        arrayList.add(str);
        arrayList.add(AbstractC2049j.m4303h1(str2).toString());
    }

    /* renamed from: b */
    public C0127n m274b() {
        return new C0127n((String[]) this.f470a.toArray(new String[0]));
    }

    /* renamed from: c */
    public void m275c(String str) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f470a;
            if (i >= arrayList.size()) {
                return;
            }
            if (str.equalsIgnoreCase((String) arrayList.get(i))) {
                arrayList.remove(i);
                arrayList.remove(i);
                i -= 2;
            }
            i += 2;
        }
    }

    /* renamed from: d */
    public WebResourceResponse m276d(Uri uri) {
        Iterator it = this.f470a.iterator();
        while (it.hasNext()) {
            C2290e c2290e = (C2290e) it.next();
            c2290e.getClass();
            boolean equals = uri.getScheme().equals("http");
            String str = c2290e.f7648b;
            C2289d c2289d = (!equals && (uri.getScheme().equals("http") || uri.getScheme().equals("https")) && uri.getAuthority().equals(c2290e.f7647a) && uri.getPath().startsWith(str)) ? c2290e.f7649c : null;
            if (c2289d != null) {
                String replaceFirst = uri.getPath().replaceFirst(str, GeminiConstants.RELEASE_API_KEY);
                try {
                    C1606d c1606d = c2289d.f7646a;
                    String substring = (replaceFirst.length() <= 1 || replaceFirst.charAt(0) != '/') ? replaceFirst : replaceFirst.substring(1);
                    InputStream open = ((ContextWrapper) c1606d.f5726c).getAssets().open(substring, 2);
                    if (substring.endsWith(".svgz")) {
                        open = new GZIPInputStream(open);
                    }
                    return new WebResourceResponse(C1606d.m3638r(replaceFirst), null, open);
                } catch (IOException e) {
                    Log.e("WebViewAssetLoader", "Error opening asset path: " + replaceFirst, e);
                    return new WebResourceResponse(null, null, null);
                }
            }
        }
        return null;
    }

    public C0126m(ArrayList arrayList) {
        this.f470a = arrayList;
    }
}
