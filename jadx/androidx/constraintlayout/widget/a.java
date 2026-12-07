package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.util.Xml;
import android.view.View;
import androidx.camera.camera2.internal.q2;
import androidx.constraintlayout.widget.h;
import androidx.core.view.y1;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: compiled from: ConstraintAttribute.java */
/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f41036i = "TransitionLayout";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final boolean f41037j = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f41038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f41039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private EnumC0322a f41040c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f41041d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f41042e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f41043f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    boolean f41044g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f41045h;

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ConstraintAttribute.java */
    public enum EnumC0322a {
        INT_TYPE,
        FLOAT_TYPE,
        COLOR_TYPE,
        COLOR_DRAWABLE_TYPE,
        STRING_TYPE,
        BOOLEAN_TYPE,
        DIMENSION_TYPE,
        REFERENCE_TYPE
    }

    public a(String str, EnumC0322a enumC0322a) {
        this.f41038a = false;
        this.f41039b = str;
        this.f41040c = enumC0322a;
    }

    private static int b(int i10) {
        int i11 = (i10 & (~(i10 >> 31))) - 255;
        return (i11 & (i11 >> 31)) + 255;
    }

    public static HashMap<String, a> d(HashMap<String, a> map, View view) {
        HashMap<String, a> map2 = new HashMap<>();
        Class<?> cls = view.getClass();
        for (String str : map.keySet()) {
            a aVar = map.get(str);
            try {
                if (str.equals("BackgroundColor")) {
                    map2.put(str, new a(aVar, Integer.valueOf(((ColorDrawable) view.getBackground()).getColor())));
                } else {
                    map2.put(str, new a(aVar, cls.getMethod("getMap" + str, null).invoke(view, null)));
                }
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            }
        }
        return map2;
    }

    public static void q(Context context, XmlPullParser xmlPullParser, HashMap<String, a> map) {
        EnumC0322a enumC0322a;
        Object objValueOf;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), h.c.A8);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        String string = null;
        Object objValueOf2 = null;
        EnumC0322a enumC0322a2 = null;
        boolean z10 = false;
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i10);
            if (index == h.c.B8) {
                string = typedArrayObtainStyledAttributes.getString(index);
                if (string != null && string.length() > 0) {
                    string = Character.toUpperCase(string.charAt(0)) + string.substring(1);
                }
            } else if (index == h.c.L8) {
                string = typedArrayObtainStyledAttributes.getString(index);
                z10 = true;
            } else if (index == h.c.C8) {
                objValueOf2 = Boolean.valueOf(typedArrayObtainStyledAttributes.getBoolean(index, false));
                enumC0322a2 = EnumC0322a.BOOLEAN_TYPE;
            } else {
                if (index == h.c.E8) {
                    enumC0322a = EnumC0322a.COLOR_TYPE;
                    objValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(index, 0));
                } else if (index == h.c.D8) {
                    enumC0322a = EnumC0322a.COLOR_DRAWABLE_TYPE;
                    objValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(index, 0));
                } else if (index == h.c.I8) {
                    enumC0322a = EnumC0322a.DIMENSION_TYPE;
                    objValueOf = Float.valueOf(TypedValue.applyDimension(1, typedArrayObtainStyledAttributes.getDimension(index, 0.0f), context.getResources().getDisplayMetrics()));
                } else if (index == h.c.F8) {
                    enumC0322a = EnumC0322a.DIMENSION_TYPE;
                    objValueOf = Float.valueOf(typedArrayObtainStyledAttributes.getDimension(index, 0.0f));
                } else if (index == h.c.G8) {
                    enumC0322a = EnumC0322a.FLOAT_TYPE;
                    objValueOf = Float.valueOf(typedArrayObtainStyledAttributes.getFloat(index, Float.NaN));
                } else if (index == h.c.H8) {
                    enumC0322a = EnumC0322a.INT_TYPE;
                    objValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getInteger(index, -1));
                } else if (index == h.c.K8) {
                    enumC0322a = EnumC0322a.STRING_TYPE;
                    objValueOf = typedArrayObtainStyledAttributes.getString(index);
                } else if (index == h.c.J8) {
                    enumC0322a = EnumC0322a.REFERENCE_TYPE;
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                    if (resourceId == -1) {
                        resourceId = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    objValueOf = Integer.valueOf(resourceId);
                }
                Object obj = objValueOf;
                enumC0322a2 = enumC0322a;
                objValueOf2 = obj;
            }
        }
        if (string != null && objValueOf2 != null) {
            map.put(string, new a(string, enumC0322a2, objValueOf2, z10));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public static void r(View view, HashMap<String, a> map) {
        Class<?> cls = view.getClass();
        Iterator<String> it = map.keySet().iterator();
        while (it.hasNext()) {
            String next = it.next();
            a aVar = map.get(next);
            if (!aVar.f41038a) {
                next = q2.a("set", next);
            }
            try {
                int iOrdinal = aVar.f41040c.ordinal();
                Class cls2 = Float.TYPE;
                Class cls3 = Integer.TYPE;
                switch (iOrdinal) {
                    case 0:
                        cls.getMethod(next, cls3).invoke(view, Integer.valueOf(aVar.f41041d));
                        break;
                    case 1:
                        cls.getMethod(next, cls2).invoke(view, Float.valueOf(aVar.f41042e));
                        break;
                    case 2:
                        cls.getMethod(next, cls3).invoke(view, Integer.valueOf(aVar.f41045h));
                        break;
                    case 3:
                        Method method = cls.getMethod(next, Drawable.class);
                        ColorDrawable colorDrawable = new ColorDrawable();
                        colorDrawable.setColor(aVar.f41045h);
                        method.invoke(view, colorDrawable);
                        break;
                    case 4:
                        cls.getMethod(next, CharSequence.class).invoke(view, aVar.f41043f);
                        break;
                    case 5:
                        cls.getMethod(next, Boolean.TYPE).invoke(view, Boolean.valueOf(aVar.f41044g));
                        break;
                    case 6:
                        cls.getMethod(next, cls2).invoke(view, Float.valueOf(aVar.f41042e));
                        break;
                    case 7:
                        cls.getMethod(next, cls3).invoke(view, Integer.valueOf(aVar.f41041d));
                        break;
                }
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            }
        }
    }

    public void a(View view) {
        Class<?> cls = view.getClass();
        String strA = this.f41039b;
        if (!this.f41038a) {
            strA = q2.a("set", strA);
        }
        try {
            int iOrdinal = this.f41040c.ordinal();
            Class cls2 = Integer.TYPE;
            Class cls3 = Float.TYPE;
            switch (iOrdinal) {
                case 0:
                case 7:
                    cls.getMethod(strA, cls2).invoke(view, Integer.valueOf(this.f41041d));
                    break;
                case 1:
                    cls.getMethod(strA, cls3).invoke(view, Float.valueOf(this.f41042e));
                    break;
                case 2:
                    cls.getMethod(strA, cls2).invoke(view, Integer.valueOf(this.f41045h));
                    break;
                case 3:
                    Method method = cls.getMethod(strA, Drawable.class);
                    ColorDrawable colorDrawable = new ColorDrawable();
                    colorDrawable.setColor(this.f41045h);
                    method.invoke(view, colorDrawable);
                    break;
                case 4:
                    cls.getMethod(strA, CharSequence.class).invoke(view, this.f41043f);
                    break;
                case 5:
                    cls.getMethod(strA, Boolean.TYPE).invoke(view, Boolean.valueOf(this.f41044g));
                    break;
                case 6:
                    cls.getMethod(strA, cls3).invoke(view, Float.valueOf(this.f41042e));
                    break;
            }
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
        }
    }

    public boolean c(a aVar) {
        EnumC0322a enumC0322a;
        if (aVar != null && (enumC0322a = this.f41040c) == aVar.f41040c) {
            switch (enumC0322a) {
                case INT_TYPE:
                case REFERENCE_TYPE:
                    if (this.f41041d == aVar.f41041d) {
                        return true;
                    }
                    break;
                case FLOAT_TYPE:
                    return this.f41042e == aVar.f41042e;
                case COLOR_TYPE:
                case COLOR_DRAWABLE_TYPE:
                    return this.f41045h == aVar.f41045h;
                case STRING_TYPE:
                    return this.f41041d == aVar.f41041d;
                case BOOLEAN_TYPE:
                    return this.f41044g == aVar.f41044g;
                case DIMENSION_TYPE:
                    return this.f41042e == aVar.f41042e;
                default:
                    return false;
            }
        }
        return false;
    }

    public int e() {
        return this.f41045h;
    }

    public float f() {
        return this.f41042e;
    }

    public int g() {
        return this.f41041d;
    }

    public String h() {
        return this.f41039b;
    }

    public String i() {
        return this.f41043f;
    }

    public EnumC0322a j() {
        return this.f41040c;
    }

    public float k() {
        switch (this.f41040c) {
            case INT_TYPE:
                return this.f41041d;
            case FLOAT_TYPE:
            case DIMENSION_TYPE:
                return this.f41042e;
            case COLOR_TYPE:
            case COLOR_DRAWABLE_TYPE:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case STRING_TYPE:
                throw new RuntimeException("Cannot interpolate String");
            case BOOLEAN_TYPE:
                return this.f41044g ? 1.0f : 0.0f;
            default:
                return Float.NaN;
        }
    }

    public void l(float[] fArr) {
        switch (this.f41040c) {
            case INT_TYPE:
                fArr[0] = this.f41041d;
                return;
            case FLOAT_TYPE:
                fArr[0] = this.f41042e;
                return;
            case COLOR_TYPE:
            case COLOR_DRAWABLE_TYPE:
                int i10 = (this.f41045h >> 24) & 255;
                float fPow = (float) Math.pow(((r0 >> 16) & 255) / 255.0f, 2.2d);
                float fPow2 = (float) Math.pow(((r0 >> 8) & 255) / 255.0f, 2.2d);
                float fPow3 = (float) Math.pow((r0 & 255) / 255.0f, 2.2d);
                fArr[0] = fPow;
                fArr[1] = fPow2;
                fArr[2] = fPow3;
                fArr[3] = i10 / 255.0f;
                return;
            case STRING_TYPE:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case BOOLEAN_TYPE:
                fArr[0] = this.f41044g ? 1.0f : 0.0f;
                return;
            case DIMENSION_TYPE:
                fArr[0] = this.f41042e;
                return;
            default:
                return;
        }
    }

    public boolean m() {
        return this.f41044g;
    }

    public boolean n() {
        int iOrdinal = this.f41040c.ordinal();
        return (iOrdinal == 4 || iOrdinal == 5 || iOrdinal == 7) ? false : true;
    }

    public boolean o() {
        return this.f41038a;
    }

    public int p() {
        int iOrdinal = this.f41040c.ordinal();
        return (iOrdinal == 2 || iOrdinal == 3) ? 4 : 1;
    }

    public void s(int i10) {
        this.f41045h = i10;
    }

    public void t(float f10) {
        this.f41042e = f10;
    }

    public void u(int i10) {
        this.f41041d = i10;
    }

    public void v(String str) {
        this.f41043f = str;
    }

    public void w(Object obj) {
        switch (this.f41040c) {
            case INT_TYPE:
            case REFERENCE_TYPE:
                this.f41041d = ((Integer) obj).intValue();
                break;
            case FLOAT_TYPE:
                this.f41042e = ((Float) obj).floatValue();
                break;
            case COLOR_TYPE:
            case COLOR_DRAWABLE_TYPE:
                this.f41045h = ((Integer) obj).intValue();
                break;
            case STRING_TYPE:
                this.f41043f = (String) obj;
                break;
            case BOOLEAN_TYPE:
                this.f41044g = ((Boolean) obj).booleanValue();
                break;
            case DIMENSION_TYPE:
                this.f41042e = ((Float) obj).floatValue();
                break;
        }
    }

    public void x(float[] fArr) {
        switch (this.f41040c) {
            case INT_TYPE:
            case REFERENCE_TYPE:
                this.f41041d = (int) fArr[0];
                return;
            case FLOAT_TYPE:
                this.f41042e = fArr[0];
                return;
            case COLOR_TYPE:
            case COLOR_DRAWABLE_TYPE:
                int iHSVToColor = Color.HSVToColor(fArr);
                this.f41045h = iHSVToColor;
                this.f41045h = (b((int) (fArr[3] * 255.0f)) << 24) | (iHSVToColor & y1.f44346x);
                return;
            case STRING_TYPE:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case BOOLEAN_TYPE:
                this.f41044g = ((double) fArr[0]) > 0.5d;
                return;
            case DIMENSION_TYPE:
                this.f41042e = fArr[0];
                return;
            default:
                return;
        }
    }

    public a(String str, EnumC0322a enumC0322a, Object obj, boolean z10) {
        this.f41039b = str;
        this.f41040c = enumC0322a;
        this.f41038a = z10;
        w(obj);
    }

    public a(a aVar, Object obj) {
        this.f41038a = false;
        this.f41039b = aVar.f41039b;
        this.f41040c = aVar.f41040c;
        w(obj);
    }
}