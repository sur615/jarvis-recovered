package p105d;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import p040K2.AbstractC0407d;
import p096b.C1118m;

/* renamed from: d.h */
/* loaded from: classes.dex */
public final class C1327h extends AbstractC1322c {

    /* renamed from: a */
    public final /* synthetic */ int f4803a;

    /* renamed from: b */
    public final /* synthetic */ C1118m f4804b;

    /* renamed from: c */
    public final /* synthetic */ String f4805c;

    /* renamed from: d */
    public final /* synthetic */ AbstractC0407d f4806d;

    public /* synthetic */ C1327h(C1118m c1118m, String str, AbstractC0407d abstractC0407d, int i) {
        this.f4803a = i;
        this.f4804b = c1118m;
        this.f4805c = str;
        this.f4806d = abstractC0407d;
    }

    @Override // p105d.AbstractC1322c
    /* renamed from: a */
    public final void mo3160a(Object obj) {
        switch (this.f4803a) {
            case 0:
                C1118m c1118m = this.f4804b;
                LinkedHashMap linkedHashMap = c1118m.f3860b;
                String str = this.f4805c;
                Object obj2 = linkedHashMap.get(str);
                AbstractC0407d abstractC0407d = this.f4806d;
                if (obj2 == null) {
                    throw new IllegalStateException(("Attempting to launch an unregistered ActivityResultLauncher with contract " + abstractC0407d + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().").toString());
                }
                int intValue = ((Number) obj2).intValue();
                ArrayList arrayList = c1118m.f3862d;
                arrayList.add(str);
                try {
                    c1118m.m2463b(intValue, abstractC0407d, obj);
                    return;
                } catch (Exception e) {
                    arrayList.remove(str);
                    throw e;
                }
            default:
                C1118m c1118m2 = this.f4804b;
                LinkedHashMap linkedHashMap2 = c1118m2.f3860b;
                String str2 = this.f4805c;
                Object obj3 = linkedHashMap2.get(str2);
                AbstractC0407d abstractC0407d2 = this.f4806d;
                if (obj3 == null) {
                    throw new IllegalStateException(("Attempting to launch an unregistered ActivityResultLauncher with contract " + abstractC0407d2 + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().").toString());
                }
                int intValue2 = ((Number) obj3).intValue();
                ArrayList arrayList2 = c1118m2.f3862d;
                arrayList2.add(str2);
                try {
                    c1118m2.m2463b(intValue2, abstractC0407d2, obj);
                    return;
                } catch (Exception e3) {
                    arrayList2.remove(str2);
                    throw e3;
                }
        }
    }

    /* renamed from: b */
    public void m3161b() {
        this.f4804b.m2467f(this.f4805c);
    }
}
