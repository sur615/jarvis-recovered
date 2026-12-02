package p012D;

import android.app.Notification;
import android.app.Person;

/* renamed from: D.p */
/* loaded from: classes.dex */
public abstract class AbstractC0155p {
    /* renamed from: a */
    public static Notification.Builder m351a(Notification.Builder builder, Person person) {
        return builder.addPerson(person);
    }

    /* renamed from: b */
    public static Notification.Action.Builder m352b(Notification.Action.Builder builder, int i) {
        return builder.setSemanticAction(i);
    }
}
