package p163s2;

import com.jarvis.assistant.data.model.GeminiConstants;
import p088Y1.AbstractC0923c;

/* renamed from: s2.d */
/* loaded from: classes.dex */
public final class C2043d extends AbstractC0923c {

    /* renamed from: b */
    public final /* synthetic */ C2044e f6864b;

    public C2043d(C2044e c2044e) {
        this.f6864b = c2044e;
    }

    @Override // p088Y1.AbstractC0923c, java.util.List, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof String) {
            return super.contains((String) obj);
        }
        return false;
    }

    @Override // p088Y1.AbstractC0923c
    /* renamed from: f */
    public final int mo1509f() {
        return this.f6864b.f6865a.groupCount() + 1;
    }

    @Override // java.util.List
    public final Object get(int i) {
        String group = this.f6864b.f6865a.group(i);
        return group == null ? GeminiConstants.RELEASE_API_KEY : group;
    }

    @Override // p088Y1.AbstractC0923c, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof String) {
            return super.indexOf((String) obj);
        }
        return -1;
    }

    @Override // p088Y1.AbstractC0923c, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof String) {
            return super.lastIndexOf((String) obj);
        }
        return -1;
    }
}
