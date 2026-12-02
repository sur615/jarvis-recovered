package p146o0;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import java.util.List;
import kotlin.jvm.internal.AbstractC1547i;

/* renamed from: o0.a */
/* loaded from: classes.dex */
public abstract class AbstractC1897a {
    /* renamed from: a */
    public static final List m4153a(Cursor cursor) {
        AbstractC1547i.m3505e("cursor", cursor);
        List<Uri> notificationUris = cursor.getNotificationUris();
        AbstractC1547i.m3502b(notificationUris);
        return notificationUris;
    }

    /* renamed from: b */
    public static final void m4154b(Cursor cursor, ContentResolver contentResolver, List list) {
        AbstractC1547i.m3505e("cursor", cursor);
        AbstractC1547i.m3505e("cr", contentResolver);
        AbstractC1547i.m3505e("uris", list);
        cursor.setNotificationUris(contentResolver, list);
    }
}
