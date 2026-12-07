package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.util.Xml;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: KeyFrames.java */
/* JADX INFO: loaded from: classes2.dex */
public class i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f40422b = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static HashMap<String, Constructor<? extends f>> f40425e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private HashMap<Integer, ArrayList<f>> f40427a = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f40423c = "CustomMethod";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f40424d = "CustomAttribute";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f40426f = "KeyFrames";

    static {
        HashMap<String, Constructor<? extends f>> map = new HashMap<>();
        f40425e = map;
        try {
            map.put("KeyAttribute", g.class.getConstructor(null));
            f40425e.put("KeyPosition", j.class.getConstructor(null));
            f40425e.put("KeyCycle", h.class.getConstructor(null));
            f40425e.put("KeyTimeCycle", l.class.getConstructor(null));
            f40425e.put("KeyTrigger", m.class.getConstructor(null));
        } catch (NoSuchMethodException unused) {
        }
    }

    public i() {
    }

    static String f(int i10, Context context) {
        return context.getResources().getResourceEntryName(i10);
    }

    public void a(o oVar) {
        ArrayList<f> arrayList = this.f40427a.get(-1);
        if (arrayList != null) {
            oVar.b(arrayList);
        }
    }

    public void b(o oVar) {
        ArrayList<f> arrayList = this.f40427a.get(Integer.valueOf(oVar.f40543c));
        if (arrayList != null) {
            oVar.b(arrayList);
        }
        ArrayList<f> arrayList2 = this.f40427a.get(-1);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            int i10 = 0;
            while (i10 < size) {
                f fVar = arrayList2.get(i10);
                i10++;
                f fVar2 = fVar;
                if (fVar2.g(((ConstraintLayout.LayoutParams) oVar.f40542b.getLayoutParams()).f40928c0)) {
                    oVar.a(fVar2);
                }
            }
        }
    }

    public void c(f fVar) {
        if (!this.f40427a.containsKey(Integer.valueOf(fVar.f40366b))) {
            this.f40427a.put(Integer.valueOf(fVar.f40366b), new ArrayList<>());
        }
        ArrayList<f> arrayList = this.f40427a.get(Integer.valueOf(fVar.f40366b));
        if (arrayList != null) {
            arrayList.add(fVar);
        }
    }

    public ArrayList<f> d(int i10) {
        return this.f40427a.get(Integer.valueOf(i10));
    }

    public Set<Integer> e() {
        return this.f40427a.keySet();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public i(Context context, XmlPullParser xmlPullParser) {
        HashMap map;
        HashMap map2;
        byte b10;
        f gVar;
        try {
            int eventType = xmlPullParser.getEventType();
            f fVar = null;
            while (eventType != 1) {
                if (eventType != 2) {
                    if (eventType == 3 && "KeyFrameSet".equals(xmlPullParser.getName())) {
                        return;
                    }
                } else {
                    String name = xmlPullParser.getName();
                    if (f40425e.containsKey(name)) {
                        switch (name.hashCode()) {
                            case -300573030:
                                b10 = !name.equals("KeyTimeCycle") ? (byte) -1 : (byte) 3;
                                break;
                            case -298435811:
                                if (name.equals("KeyAttribute")) {
                                    b10 = 0;
                                    break;
                                }
                                break;
                            case 540053991:
                                if (name.equals("KeyCycle")) {
                                    b10 = 2;
                                    break;
                                }
                                break;
                            case 1153397896:
                                if (name.equals("KeyPosition")) {
                                    b10 = 1;
                                    break;
                                }
                                break;
                            case 1308496505:
                                if (name.equals("KeyTrigger")) {
                                    b10 = 4;
                                    break;
                                }
                                break;
                            default:
                                break;
                        }
                        if (b10 == 0) {
                            gVar = new g();
                        } else if (b10 == 1) {
                            gVar = new j();
                        } else if (b10 == 2) {
                            gVar = new h();
                        } else if (b10 == 3) {
                            gVar = new l();
                        } else if (b10 == 4) {
                            gVar = new m();
                        } else {
                            throw new NullPointerException("Key " + name + " not found");
                        }
                        gVar.f(context, Xml.asAttributeSet(xmlPullParser));
                        c(gVar);
                        fVar = gVar;
                    } else if (name.equalsIgnoreCase("CustomAttribute")) {
                        if (fVar != null && (map2 = fVar.f40369e) != null) {
                            androidx.constraintlayout.widget.a.q(context, xmlPullParser, map2);
                        }
                    } else if (name.equalsIgnoreCase("CustomMethod") && fVar != null && (map = fVar.f40369e) != null) {
                        androidx.constraintlayout.widget.a.q(context, xmlPullParser, map);
                    }
                }
                eventType = xmlPullParser.next();
            }
        } catch (IOException | XmlPullParserException unused) {
        }
    }
}