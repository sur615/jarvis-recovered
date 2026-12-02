package p079V1;

import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.LauncherActivityInfo;
import android.content.pm.LauncherApps;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Process;
import android.os.UserHandle;
import android.os.UserManager;
import android.provider.Settings;
import android.util.Log;
import androidx.room.RoomDatabase;
import com.jarvis.assistant.data.model.GeminiConstants;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import kotlin.jvm.internal.AbstractC1547i;
import p006B1.C0044a;
import p040K2.AbstractC0415l;
import p085X1.C0908d;
import p088Y1.AbstractC0929i;
import p088Y1.AbstractC0930j;
import p088Y1.AbstractC0942v;
import p088Y1.C0938r;
import p092a.AbstractC0979a;
import p133k2.InterfaceC1528l;
import p163s2.AbstractC2049j;
import p163s2.AbstractC2057r;

/* renamed from: V1.g */
/* loaded from: classes.dex */
public abstract class AbstractC0815g {

    /* renamed from: a */
    public static final Object f2644a = AbstractC0942v.m1939v0(new C0908d("google pay", AbstractC0930j.m1931g0("gpay", "google pay")), new C0908d("gpay", AbstractC0930j.m1931g0("gpay", "google pay")), new C0908d("phone pay", AbstractC0979a.m2020C("phonepe")), new C0908d("phonepay", AbstractC0979a.m2020C("phonepe")), new C0908d("pubg", AbstractC0930j.m1931g0("bgmi", "pubg mobile", "pubg")), new C0908d("pubg mobile", AbstractC0930j.m1931g0("bgmi", "pubg mobile", "pubg")), new C0908d("free fire", AbstractC0930j.m1931g0("free fire max", "free fire")), new C0908d("ff", AbstractC0930j.m1931g0("free fire max", "free fire")), new C0908d("insta", AbstractC0979a.m2020C("instagram")), new C0908d("whats app", AbstractC0979a.m2020C("whatsapp")), new C0908d("snap chat", AbstractC0979a.m2020C("snapchat")), new C0908d("snap", AbstractC0979a.m2020C("snapchat")), new C0908d("fb", AbstractC0979a.m2020C("facebook")), new C0908d("yt", AbstractC0979a.m2020C("youtube")), new C0908d("photos", AbstractC0930j.m1931g0("photos", "google photos")), new C0908d("google photos", AbstractC0930j.m1931g0("photos", "google photos")), new C0908d("google photo", AbstractC0930j.m1931g0("photos", "google photos")), new C0908d("photo", AbstractC0930j.m1931g0("photos", "google photos")), new C0908d("chatgpt", AbstractC0930j.m1931g0("chatgpt", "chat gpt")), new C0908d("chat gpt", AbstractC0930j.m1931g0("chatgpt", "chat gpt")), new C0908d("gemini", AbstractC0930j.m1931g0("gemini", "google gemini")), new C0908d("google gemini", AbstractC0930j.m1931g0("gemini", "google gemini")), new C0908d("bard", AbstractC0930j.m1931g0("gemini", "google gemini")));

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.Map] */
    /* renamed from: a */
    public static List m1714a(Context context, String str) {
        List<ResolveInfo> list;
        String str2;
        String lowerCase = AbstractC2049j.m4303h1(str).toString().toLowerCase(Locale.ROOT);
        AbstractC1547i.m3504d("toLowerCase(...)", lowerCase);
        int length = lowerCase.length();
        C0938r c0938r = C0938r.f3124b;
        if (length == 0) {
            return c0938r;
        }
        Pattern compile = Pattern.compile("\\b(1|2|first|second|1st|2nd|dual|clone)\\b");
        AbstractC1547i.m3504d("compile(...)", compile);
        String replaceAll = compile.matcher(lowerCase).replaceAll(GeminiConstants.RELEASE_API_KEY);
        AbstractC1547i.m3504d("replaceAll(...)", replaceAll);
        String obj = AbstractC2049j.m4303h1(replaceAll).toString();
        if (obj.length() == 0) {
            obj = lowerCase;
        }
        ArrayList arrayList = new ArrayList();
        PackageManager packageManager = context.getPackageManager();
        Object systemService = context.getSystemService("launcherapps");
        LauncherApps launcherApps = systemService instanceof LauncherApps ? (LauncherApps) systemService : null;
        Object systemService2 = context.getSystemService("user");
        UserManager userManager = systemService2 instanceof UserManager ? (UserManager) systemService2 : null;
        if (launcherApps != null && userManager != null) {
            try {
                List<UserHandle> userProfiles = userManager.getUserProfiles();
                if (userProfiles == null) {
                    userProfiles = AbstractC0979a.m2020C(Process.myUserHandle());
                }
                UserHandle myUserHandle = Process.myUserHandle();
                for (UserHandle userHandle : userProfiles) {
                    boolean z2 = !AbstractC1547i.m3501a(userHandle, myUserHandle);
                    for (LauncherActivityInfo launcherActivityInfo : launcherApps.getActivityList(null, userHandle)) {
                        String str3 = launcherActivityInfo.getApplicationInfo().packageName;
                        String obj2 = launcherActivityInfo.getLabel().toString();
                        AbstractC1547i.m3502b(str3);
                        arrayList.add(new C0810b(obj2, str3, userHandle, launcherActivityInfo.getComponentName(), z2));
                    }
                }
            } catch (Exception e) {
                Log.e("AppLauncher", "LauncherApps query failed", e);
            }
        }
        if (arrayList.isEmpty()) {
            Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
            intent.addCategory("android.intent.category.LAUNCHER");
            try {
                list = packageManager.queryIntentActivities(intent, 131072);
            } catch (Exception e3) {
                Log.e("AppLauncher", "queryIntentActivities failed", e3);
                list = c0938r;
            }
            for (ResolveInfo resolveInfo : list) {
                ActivityInfo activityInfo = resolveInfo.activityInfo;
                if (activityInfo != null && (str2 = activityInfo.packageName) != null && activityInfo.enabled && packageManager.getLaunchIntentForPackage(str2) != null) {
                    arrayList.add(new C0810b(resolveInfo.loadLabel(packageManager).toString(), str2, null, new ComponentName(str2, resolveInfo.activityInfo.name), false));
                }
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            C0810b c0810b = (C0810b) next;
            if (hashSet.add(new C0908d(c0810b.f2635b, c0810b.f2636c))) {
                arrayList2.add(next);
            }
        }
        final InterfaceC1528l[] interfaceC1528lArr = {new C0044a(8), new C0044a(9)};
        List m1928z0 = AbstractC0929i.m1928z0(arrayList2, new Comparator() { // from class: a2.a
            @Override // java.util.Comparator
            public final int compare(Object obj3, Object obj4) {
                for (InterfaceC1528l interfaceC1528l : interfaceC1528lArr) {
                    int m2051n = AbstractC0979a.m2051n((Comparable) interfaceC1528l.invoke(obj3), (Comparable) interfaceC1528l.invoke(obj4));
                    if (m2051n != 0) {
                        return m2051n;
                    }
                }
                return 0;
            }
        });
        List<String> list2 = (List) f2644a.get(obj);
        if (list2 != null) {
            for (String str4 : list2) {
                ArrayList arrayList3 = new ArrayList();
                for (Object obj3 : m1928z0) {
                    String lowerCase2 = ((C0810b) obj3).f2634a.toLowerCase(Locale.ROOT);
                    AbstractC1547i.m3504d("toLowerCase(...)", lowerCase2);
                    if (lowerCase2.equals(str4)) {
                        arrayList3.add(obj3);
                    }
                }
                if (!arrayList3.isEmpty()) {
                    return arrayList3;
                }
            }
            for (String str5 : list2) {
                ArrayList arrayList4 = new ArrayList();
                for (Object obj4 : m1928z0) {
                    String lowerCase3 = ((C0810b) obj4).f2634a.toLowerCase(Locale.ROOT);
                    AbstractC1547i.m3504d("toLowerCase(...)", lowerCase3);
                    if (AbstractC2049j.m4276G0(lowerCase3, str5, false)) {
                        arrayList4.add(obj4);
                    }
                }
                if (!arrayList4.isEmpty()) {
                    return arrayList4;
                }
            }
        }
        ArrayList arrayList5 = new ArrayList();
        for (Object obj5 : m1928z0) {
            String lowerCase4 = ((C0810b) obj5).f2634a.toLowerCase(Locale.ROOT);
            AbstractC1547i.m3504d("toLowerCase(...)", lowerCase4);
            if (lowerCase4.equals(obj)) {
                arrayList5.add(obj5);
            }
        }
        if (!arrayList5.isEmpty()) {
            return arrayList5;
        }
        ArrayList arrayList6 = new ArrayList();
        for (Object obj6 : m1928z0) {
            String lowerCase5 = ((C0810b) obj6).f2634a.toLowerCase(Locale.ROOT);
            AbstractC1547i.m3504d("toLowerCase(...)", lowerCase5);
            if (AbstractC2057r.m4312D0(lowerCase5, obj, false)) {
                arrayList6.add(obj6);
            }
        }
        if (!arrayList6.isEmpty()) {
            return arrayList6;
        }
        ArrayList arrayList7 = new ArrayList();
        for (Object obj7 : m1928z0) {
            String lowerCase6 = ((C0810b) obj7).f2634a.toLowerCase(Locale.ROOT);
            AbstractC1547i.m3504d("toLowerCase(...)", lowerCase6);
            if (AbstractC2049j.m4276G0(lowerCase6, obj, false)) {
                arrayList7.add(obj7);
            }
        }
        if (!arrayList7.isEmpty()) {
            return arrayList7;
        }
        ArrayList arrayList8 = new ArrayList();
        for (Object obj8 : m1928z0) {
            String lowerCase7 = ((C0810b) obj8).f2635b.toLowerCase(Locale.ROOT);
            AbstractC1547i.m3504d("toLowerCase(...)", lowerCase7);
            if (AbstractC2049j.m4276G0(lowerCase7, AbstractC2057r.m4311C0(obj, " ", GeminiConstants.RELEASE_API_KEY), false)) {
                arrayList8.add(obj8);
            }
        }
        if (!arrayList8.isEmpty()) {
            return arrayList8;
        }
        if (!obj.equals(lowerCase)) {
            ArrayList arrayList9 = new ArrayList();
            for (Object obj9 : m1928z0) {
                String lowerCase8 = ((C0810b) obj9).f2634a.toLowerCase(Locale.ROOT);
                AbstractC1547i.m3504d("toLowerCase(...)", lowerCase8);
                if (lowerCase8.equals(lowerCase)) {
                    arrayList9.add(obj9);
                }
            }
            if (!arrayList9.isEmpty()) {
                return arrayList9;
            }
            ArrayList arrayList10 = new ArrayList();
            for (Object obj10 : m1928z0) {
                String lowerCase9 = ((C0810b) obj10).f2634a.toLowerCase(Locale.ROOT);
                AbstractC1547i.m3504d("toLowerCase(...)", lowerCase9);
                if (AbstractC2049j.m4276G0(lowerCase9, lowerCase, false)) {
                    arrayList10.add(obj10);
                }
            }
            if (!arrayList10.isEmpty()) {
                return arrayList10;
            }
        }
        return c0938r;
    }

    /* renamed from: b */
    public static boolean m1715b(Context context, String str) {
        if (AbstractC2049j.m4286Q0(str)) {
            return false;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        AbstractC1547i.m3504d("toLowerCase(...)", lowerCase);
        try {
            ContentResolver contentResolver = context.getContentResolver();
            for (String str2 : AbstractC0930j.m1931g0("double_app_start_list", "clone_app_list", "app_clone_list", "multi_app_installed_list", "dual_app_official_list", "clone_apps")) {
                String string = Settings.Secure.getString(contentResolver, str2);
                if (string != null && string.length() != 0) {
                    String lowerCase2 = string.toLowerCase(Locale.ROOT);
                    AbstractC1547i.m3504d("toLowerCase(...)", lowerCase2);
                    if (AbstractC2049j.m4276G0(lowerCase2, lowerCase, false)) {
                        return true;
                    }
                }
                String string2 = Settings.System.getString(contentResolver, str2);
                if (string2 != null && string2.length() != 0) {
                    String lowerCase3 = string2.toLowerCase(Locale.ROOT);
                    AbstractC1547i.m3504d("toLowerCase(...)", lowerCase3);
                    if (AbstractC2049j.m4276G0(lowerCase3, lowerCase, false)) {
                        return true;
                    }
                }
                String string3 = Settings.Global.getString(contentResolver, str2);
                if (string3 != null && string3.length() != 0) {
                    String lowerCase4 = string3.toLowerCase(Locale.ROOT);
                    AbstractC1547i.m3504d("toLowerCase(...)", lowerCase4);
                    if (AbstractC2049j.m4276G0(lowerCase4, lowerCase, false)) {
                        return true;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    /* renamed from: c */
    public static boolean m1716c(Context context, C0810b c0810b, int i) {
        String str;
        boolean z2;
        LauncherApps launcherApps;
        Object obj;
        UserHandle userHandle;
        ComponentName componentName;
        AbstractC1547i.m3505e("app", c0810b);
        UserHandle userHandle2 = c0810b.f2636c;
        String str2 = c0810b.f2635b;
        try {
            Object systemService = context.getSystemService("launcherapps");
            launcherApps = systemService instanceof LauncherApps ? (LauncherApps) systemService : null;
            Object systemService2 = context.getSystemService("user");
            UserManager userManager = systemService2 instanceof UserManager ? (UserManager) systemService2 : null;
            List<UserHandle> list = C0938r.f3124b;
            if (userManager != null) {
                try {
                    List<UserHandle> userProfiles = userManager.getUserProfiles();
                    if (userProfiles != null) {
                        list = userProfiles;
                    }
                } catch (Exception unused) {
                }
            }
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (!AbstractC1547i.m3501a((UserHandle) obj, Process.myUserHandle())) {
                    break;
                }
            }
            userHandle = (UserHandle) obj;
            componentName = c0810b.f2637d;
        } catch (Exception e) {
            e = e;
            str = str2;
            z2 = false;
        }
        if (i == 2 && launcherApps != null && userHandle != null && componentName != null) {
            launcherApps.startMainActivity(componentName, userHandle, null, null);
            return true;
        }
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(str2);
        if (launchIntentForPackage == null) {
            return false;
        }
        launchIntentForPackage.addFlags(335544320);
        str = str2;
        if (i == 2) {
            try {
                launchIntentForPackage.putExtra("multi_user_id", RoomDatabase.MAX_BIND_PARAMETER_CNT);
                launchIntentForPackage.putExtra("userId", RoomDatabase.MAX_BIND_PARAMETER_CNT);
                launchIntentForPackage.putExtra("clone_id", 1);
                launchIntentForPackage.putExtra("is_clone_app", true);
                launchIntentForPackage.putExtra("is_clone", true);
                launchIntentForPackage.putExtra("clone_app", true);
                launchIntentForPackage.putExtra("vivo_clone_id", 1);
                launchIntentForPackage.putExtra("android.intent.extra.USER_HANDLE", 95);
                z2 = false;
            } catch (Exception e3) {
                e = e3;
                z2 = false;
                Log.e("AppLauncher", "Failed to launch " + str + " (" + userHandle2 + ")", e);
                return z2;
            }
        } else {
            z2 = false;
            try {
                launchIntentForPackage.putExtra("multi_user_id", 0);
                launchIntentForPackage.putExtra("userId", 0);
                launchIntentForPackage.putExtra("clone_id", 0);
                launchIntentForPackage.putExtra("is_clone_app", false);
                launchIntentForPackage.putExtra("is_clone", false);
                launchIntentForPackage.putExtra("clone_app", false);
                launchIntentForPackage.putExtra("vivo_clone_id", 0);
                launchIntentForPackage.putExtra("android.intent.extra.USER_HANDLE", 0);
            } catch (Exception e4) {
                e = e4;
                Log.e("AppLauncher", "Failed to launch " + str + " (" + userHandle2 + ")", e);
                return z2;
            }
        }
        if (AbstractC0415l.m937G0(context, launchIntentForPackage)) {
            return true;
        }
        if (launcherApps != null && userHandle2 != null && componentName != null) {
            if (i == 2 && userHandle != null) {
                userHandle2 = userHandle;
            }
            try {
                launcherApps.startMainActivity(componentName, userHandle2, null, null);
                return true;
            } catch (Exception unused2) {
            }
        }
        return z2;
    }
}
