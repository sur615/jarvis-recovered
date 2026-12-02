package p134l;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.SubMenu;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;
import p040K2.AbstractC0415l;
import p116g.AbstractC1399a;
import p138m.ActionProviderVisibilityListenerC1671p;
import p138m.MenuC1668m;
import p141n.AbstractC1843l0;

/* renamed from: l.h */
/* loaded from: classes.dex */
public final class C1569h extends MenuInflater {

    /* renamed from: e */
    public static final Class[] f5588e;

    /* renamed from: f */
    public static final Class[] f5589f;

    /* renamed from: a */
    public final Object[] f5590a;

    /* renamed from: b */
    public final Object[] f5591b;

    /* renamed from: c */
    public final Context f5592c;

    /* renamed from: d */
    public Object f5593d;

    static {
        Class[] clsArr = {Context.class};
        f5588e = clsArr;
        f5589f = clsArr;
    }

    public C1569h(Context context) {
        super(context);
        this.f5592c = context;
        Object[] objArr = {context};
        this.f5590a = objArr;
        this.f5591b = objArr;
    }

    /* renamed from: a */
    public static Object m3521a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? m3521a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v60 */
    /* renamed from: b */
    public final void m3522b(XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Menu menu) {
        ?? r4;
        int i;
        boolean z2;
        ColorStateList colorStateList;
        int resourceId;
        C1568g c1568g = new C1568g(this, menu);
        int eventType = xmlResourceParser.getEventType();
        while (true) {
            r4 = 1;
            i = 2;
            if (eventType == 2) {
                String name = xmlResourceParser.getName();
                if (!name.equals("menu")) {
                    throw new RuntimeException("Expecting menu, got ".concat(name));
                }
                eventType = xmlResourceParser.next();
            } else {
                eventType = xmlResourceParser.next();
                if (eventType == 1) {
                    break;
                }
            }
        }
        boolean z3 = false;
        boolean z4 = false;
        String str = null;
        while (!z3) {
            if (eventType == r4) {
                throw new RuntimeException("Unexpected end of document");
            }
            if (eventType != i) {
                if (eventType == 3) {
                    String name2 = xmlResourceParser.getName();
                    if (z4 && name2.equals(str)) {
                        z2 = r4;
                        z4 = false;
                        str = null;
                        eventType = xmlResourceParser.next();
                        r4 = z2;
                        i = 2;
                        z4 = z4;
                    } else if (name2.equals("group")) {
                        c1568g.f5563b = 0;
                        c1568g.f5564c = 0;
                        c1568g.f5565d = 0;
                        c1568g.f5566e = 0;
                        c1568g.f5567f = r4;
                        c1568g.f5568g = r4;
                    } else if (name2.equals("item")) {
                        if (!c1568g.f5569h) {
                            ActionProviderVisibilityListenerC1671p actionProviderVisibilityListenerC1671p = c1568g.f5587z;
                            if (actionProviderVisibilityListenerC1671p == null || !actionProviderVisibilityListenerC1671p.f6099b.hasSubMenu()) {
                                c1568g.f5569h = r4;
                                c1568g.m3520b(c1568g.f5562a.add(c1568g.f5563b, c1568g.f5570i, c1568g.f5571j, c1568g.f5572k));
                            } else {
                                c1568g.f5569h = r4;
                                c1568g.m3520b(c1568g.f5562a.addSubMenu(c1568g.f5563b, c1568g.f5570i, c1568g.f5571j, c1568g.f5572k).getItem());
                            }
                        }
                    } else if (name2.equals("menu")) {
                        z2 = r4;
                        z3 = z2;
                    }
                }
                z2 = r4;
            } else {
                if (!z4) {
                    String name3 = xmlResourceParser.getName();
                    boolean equals = name3.equals("group");
                    C1569h c1569h = c1568g.f5561E;
                    if (equals) {
                        TypedArray obtainStyledAttributes = c1569h.f5592c.obtainStyledAttributes(attributeSet, AbstractC1399a.f5118p);
                        c1568g.f5563b = obtainStyledAttributes.getResourceId(r4, 0);
                        c1568g.f5564c = obtainStyledAttributes.getInt(3, 0);
                        c1568g.f5565d = obtainStyledAttributes.getInt(4, 0);
                        c1568g.f5566e = obtainStyledAttributes.getInt(5, 0);
                        c1568g.f5567f = obtainStyledAttributes.getBoolean(2, r4);
                        c1568g.f5568g = obtainStyledAttributes.getBoolean(0, r4);
                        obtainStyledAttributes.recycle();
                    } else {
                        if (name3.equals("item")) {
                            Context context = c1569h.f5592c;
                            TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, AbstractC1399a.f5119q);
                            c1568g.f5570i = obtainStyledAttributes2.getResourceId(2, 0);
                            c1568g.f5571j = (obtainStyledAttributes2.getInt(5, c1568g.f5564c) & (-65536)) | (obtainStyledAttributes2.getInt(6, c1568g.f5565d) & 65535);
                            c1568g.f5572k = obtainStyledAttributes2.getText(7);
                            c1568g.f5573l = obtainStyledAttributes2.getText(8);
                            c1568g.f5574m = obtainStyledAttributes2.getResourceId(0, 0);
                            String string = obtainStyledAttributes2.getString(9);
                            c1568g.f5575n = string == null ? (char) 0 : string.charAt(0);
                            c1568g.f5576o = obtainStyledAttributes2.getInt(16, 4096);
                            String string2 = obtainStyledAttributes2.getString(10);
                            c1568g.f5577p = string2 == null ? (char) 0 : string2.charAt(0);
                            c1568g.f5578q = obtainStyledAttributes2.getInt(20, 4096);
                            if (obtainStyledAttributes2.hasValue(11)) {
                                c1568g.f5579r = obtainStyledAttributes2.getBoolean(11, false) ? 1 : 0;
                            } else {
                                c1568g.f5579r = c1568g.f5566e;
                            }
                            c1568g.f5580s = obtainStyledAttributes2.getBoolean(3, false);
                            c1568g.f5581t = obtainStyledAttributes2.getBoolean(4, c1568g.f5567f);
                            c1568g.f5582u = obtainStyledAttributes2.getBoolean(1, c1568g.f5568g);
                            c1568g.f5583v = obtainStyledAttributes2.getInt(21, -1);
                            c1568g.f5586y = obtainStyledAttributes2.getString(12);
                            c1568g.f5584w = obtainStyledAttributes2.getResourceId(13, 0);
                            c1568g.f5585x = obtainStyledAttributes2.getString(15);
                            String string3 = obtainStyledAttributes2.getString(14);
                            boolean z5 = string3 != null;
                            if (z5 && c1568g.f5584w == 0 && c1568g.f5585x == null) {
                                c1568g.f5587z = (ActionProviderVisibilityListenerC1671p) c1568g.m3519a(string3, f5589f, c1569h.f5591b);
                            } else {
                                if (z5) {
                                    Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                                }
                                c1568g.f5587z = null;
                            }
                            c1568g.f5557A = obtainStyledAttributes2.getText(17);
                            c1568g.f5558B = obtainStyledAttributes2.getText(22);
                            if (obtainStyledAttributes2.hasValue(19)) {
                                c1568g.f5560D = AbstractC1843l0.m4103c(obtainStyledAttributes2.getInt(19, -1), c1568g.f5560D);
                            } else {
                                c1568g.f5560D = null;
                            }
                            if (obtainStyledAttributes2.hasValue(18)) {
                                if (!obtainStyledAttributes2.hasValue(18) || (resourceId = obtainStyledAttributes2.getResourceId(18, 0)) == 0 || (colorStateList = AbstractC0415l.m961c0(context, resourceId)) == null) {
                                    colorStateList = obtainStyledAttributes2.getColorStateList(18);
                                }
                                c1568g.f5559C = colorStateList;
                            } else {
                                c1568g.f5559C = null;
                            }
                            obtainStyledAttributes2.recycle();
                            c1568g.f5569h = false;
                            z2 = true;
                        } else if (name3.equals("menu")) {
                            z2 = true;
                            c1568g.f5569h = true;
                            SubMenu addSubMenu = c1568g.f5562a.addSubMenu(c1568g.f5563b, c1568g.f5570i, c1568g.f5571j, c1568g.f5572k);
                            c1568g.m3520b(addSubMenu.getItem());
                            m3522b(xmlResourceParser, attributeSet, addSubMenu);
                        } else {
                            z2 = true;
                            str = name3;
                            z4 = true;
                        }
                        eventType = xmlResourceParser.next();
                        r4 = z2;
                        i = 2;
                        z4 = z4;
                    }
                }
                z2 = r4;
            }
            eventType = xmlResourceParser.next();
            r4 = z2;
            i = 2;
            z4 = z4;
        }
    }

    @Override // android.view.MenuInflater
    public final void inflate(int i, Menu menu) {
        if (!(menu instanceof MenuC1668m)) {
            super.inflate(i, menu);
            return;
        }
        XmlResourceParser xmlResourceParser = null;
        boolean z2 = false;
        try {
            try {
                xmlResourceParser = this.f5592c.getResources().getLayout(i);
                AttributeSet asAttributeSet = Xml.asAttributeSet(xmlResourceParser);
                if (menu instanceof MenuC1668m) {
                    MenuC1668m menuC1668m = (MenuC1668m) menu;
                    if (!menuC1668m.f6057p) {
                        menuC1668m.m3767w();
                        z2 = true;
                    }
                }
                m3522b(xmlResourceParser, asAttributeSet, menu);
                if (z2) {
                    ((MenuC1668m) menu).m3766v();
                }
                xmlResourceParser.close();
            } catch (IOException e) {
                throw new InflateException("Error inflating menu XML", e);
            } catch (XmlPullParserException e3) {
                throw new InflateException("Error inflating menu XML", e3);
            }
        } catch (Throwable th) {
            if (z2) {
                ((MenuC1668m) menu).m3766v();
            }
            if (xmlResourceParser != null) {
                xmlResourceParser.close();
            }
            throw th;
        }
    }
}
