package androidx.core.content.pm;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.content.res.XmlResourceParser;
import android.os.Bundle;
import androidx.annotation.c1;
import androidx.annotation.m1;
import androidx.annotation.n1;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: ShortcutXmlParser.java */
/* JADX INFO: loaded from: classes2.dex */
@c1({c1.a.LIBRARY_GROUP})
public class r {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile ArrayList<String> f42800e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f42796a = "ShortcutXmlParser";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f42797b = "android.app.shortcuts";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f42798c = "shortcut";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f42799d = "shortcutId";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Object f42801f = new Object();

    private r() {
    }

    private static String a(XmlPullParser xmlPullParser, String str) {
        String attributeValue = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str);
        return attributeValue == null ? xmlPullParser.getAttributeValue(null, str) : attributeValue;
    }

    @n1
    public static List<String> b(Context context) {
        if (f42800e == null) {
            synchronized (f42801f) {
                try {
                    if (f42800e == null) {
                        f42800e = new ArrayList<>();
                        f42800e.addAll(e(context));
                    }
                } finally {
                }
            }
        }
        return f42800e;
    }

    private static XmlResourceParser c(Context context, ActivityInfo activityInfo) {
        XmlResourceParser xmlResourceParserLoadXmlMetaData = activityInfo.loadXmlMetaData(context.getPackageManager(), "android.app.shortcuts");
        if (xmlResourceParserLoadXmlMetaData != null) {
            return xmlResourceParserLoadXmlMetaData;
        }
        throw new IllegalArgumentException("Failed to open android.app.shortcuts meta-data resource of " + activityInfo.name);
    }

    @m1
    public static List<String> d(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String strA;
        ArrayList arrayList = new ArrayList(1);
        while (true) {
            int next = xmlPullParser.next();
            if (next == 1 || (next == 3 && xmlPullParser.getDepth() <= 0)) {
                break;
            }
            int depth = xmlPullParser.getDepth();
            String name = xmlPullParser.getName();
            if (next == 2 && depth == 2 && "shortcut".equals(name) && (strA = a(xmlPullParser, "shortcutId")) != null) {
                arrayList.add(strA);
            }
        }
        return arrayList;
    }

    private static Set<String> e(Context context) {
        HashSet hashSet = new HashSet();
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.LAUNCHER");
        intent.setPackage(context.getPackageName());
        List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 128);
        if (listQueryIntentActivities != null && listQueryIntentActivities.size() != 0) {
            try {
                Iterator<ResolveInfo> it = listQueryIntentActivities.iterator();
                while (it.hasNext()) {
                    ActivityInfo activityInfo = it.next().activityInfo;
                    Bundle bundle = activityInfo.metaData;
                    if (bundle != null && bundle.containsKey("android.app.shortcuts")) {
                        XmlResourceParser xmlResourceParserC = c(context, activityInfo);
                        try {
                            hashSet.addAll(d(xmlResourceParserC));
                            xmlResourceParserC.close();
                        } finally {
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
        return hashSet;
    }
}