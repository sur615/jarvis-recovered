package p120h;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import com.jarvis.assistant.data.model.GeminiConstants;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p010C1.AbstractC0087a;

/* renamed from: h.F */
/* loaded from: classes.dex */
public final class ViewOnClickListenerC1413F implements View.OnClickListener {

    /* renamed from: b */
    public final View f5216b;

    /* renamed from: c */
    public final String f5217c;

    /* renamed from: d */
    public Method f5218d;

    /* renamed from: e */
    public Context f5219e;

    public ViewOnClickListenerC1413F(View view, String str) {
        this.f5216b = view;
        this.f5217c = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        Method method;
        if (this.f5218d == null) {
            View view2 = this.f5216b;
            Context context = view2.getContext();
            while (true) {
                String str2 = this.f5217c;
                if (context == null) {
                    int id = view2.getId();
                    if (id == -1) {
                        str = GeminiConstants.RELEASE_API_KEY;
                    } else {
                        str = " with id '" + view2.getContext().getResources().getResourceEntryName(id) + "'";
                    }
                    StringBuilder m246s = AbstractC0087a.m246s("Could not find method ", str2, "(View) in a parent or ancestor Context for android:onClick attribute defined on view ");
                    m246s.append(view2.getClass());
                    m246s.append(str);
                    throw new IllegalStateException(m246s.toString());
                }
                try {
                    if (!context.isRestricted() && (method = context.getClass().getMethod(str2, View.class)) != null) {
                        this.f5218d = method;
                        this.f5219e = context;
                    }
                } catch (NoSuchMethodException unused) {
                }
                context = context instanceof ContextWrapper ? ((ContextWrapper) context).getBaseContext() : null;
            }
        }
        try {
            this.f5218d.invoke(this.f5219e, view);
        } catch (IllegalAccessException e) {
            throw new IllegalStateException("Could not execute non-public method for android:onClick", e);
        } catch (InvocationTargetException e3) {
            throw new IllegalStateException("Could not execute method for android:onClick", e3);
        }
    }
}
