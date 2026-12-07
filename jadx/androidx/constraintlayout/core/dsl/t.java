package androidx.constraintlayout.core.dsl;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: Ref.java */
/* JADX INFO: loaded from: classes2.dex */
public class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f38745a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f38746b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f38747c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f38748d;

    t(String str) {
        this.f38746b = Float.NaN;
        this.f38747c = Float.NaN;
        this.f38748d = Float.NaN;
        this.f38745a = str;
    }

    public static void a(String str, ArrayList<t> arrayList) {
        Object obj;
        if (str == null || str.length() == 0) {
            return;
        }
        Object[] objArr = new Object[4];
        StringBuilder sb2 = new StringBuilder();
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < str.length(); i12++) {
            char cCharAt = str.charAt(i12);
            if (cCharAt != ' ' && cCharAt != '\'') {
                if (cCharAt == ',') {
                    if (i10 < 3) {
                        objArr[i10] = sb2.toString();
                        sb2.setLength(0);
                        i10++;
                    }
                    if (i11 == 1 && (obj = objArr[0]) != null) {
                        arrayList.add(new t(obj.toString()));
                        objArr[0] = null;
                        i10 = 0;
                    }
                } else if (cCharAt == '[') {
                    i11++;
                } else if (cCharAt != ']') {
                    sb2.append(cCharAt);
                } else if (i11 > 0) {
                    i11--;
                    objArr[i10] = sb2.toString();
                    sb2.setLength(0);
                    Object obj2 = objArr[0];
                    if (obj2 != null) {
                        arrayList.add(new t(obj2.toString(), f(objArr[1]), f(objArr[2]), f(objArr[3])));
                        Arrays.fill(objArr, (Object) null);
                        i10 = 0;
                    }
                }
            }
        }
    }

    public static float f(Object obj) {
        try {
            return Float.parseFloat(obj.toString());
        } catch (Exception unused) {
            return Float.NaN;
        }
    }

    public static t g(String str) {
        String[] strArrSplit = str.replaceAll("[\\[\\]\\']", "").split(",");
        if (strArrSplit.length == 0) {
            return null;
        }
        Object[] objArr = new Object[4];
        for (int i10 = 0; i10 < strArrSplit.length && i10 < 4; i10++) {
            objArr[i10] = strArrSplit[i10];
        }
        return new t(objArr[0].toString().replace("'", ""), f(objArr[1]), f(objArr[2]), f(objArr[3]));
    }

    public String b() {
        return this.f38745a;
    }

    public float c() {
        return this.f38748d;
    }

    public float d() {
        return this.f38747c;
    }

    public float e() {
        return this.f38746b;
    }

    public void h(String str) {
        this.f38745a = str;
    }

    public void i(float f10) {
        this.f38748d = f10;
    }

    public void j(float f10) {
        this.f38747c = f10;
    }

    public void k(float f10) {
        this.f38746b = f10;
    }

    public String toString() {
        String str = this.f38745a;
        if (str == null || str.length() == 0) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        boolean z10 = (Float.isNaN(this.f38746b) && Float.isNaN(this.f38747c) && Float.isNaN(this.f38748d)) ? false : true;
        if (z10) {
            sb2.append("[");
        }
        sb2.append("'");
        sb2.append(this.f38745a);
        sb2.append("'");
        if (!Float.isNaN(this.f38748d)) {
            sb2.append(",");
            sb2.append(!Float.isNaN(this.f38746b) ? this.f38746b : 0.0f);
            sb2.append(",");
            sb2.append(Float.isNaN(this.f38747c) ? 0.0f : this.f38747c);
            sb2.append(",");
            sb2.append(this.f38748d);
        } else if (!Float.isNaN(this.f38747c)) {
            sb2.append(",");
            sb2.append(Float.isNaN(this.f38746b) ? 0.0f : this.f38746b);
            sb2.append(",");
            sb2.append(this.f38747c);
        } else if (!Float.isNaN(this.f38746b)) {
            sb2.append(",");
            sb2.append(this.f38746b);
        }
        if (z10) {
            sb2.append("]");
        }
        sb2.append(",");
        return sb2.toString();
    }

    t(String str, float f10) {
        this.f38747c = Float.NaN;
        this.f38748d = Float.NaN;
        this.f38745a = str;
        this.f38746b = f10;
    }

    t(String str, float f10, float f11) {
        this.f38748d = Float.NaN;
        this.f38745a = str;
        this.f38746b = f10;
        this.f38747c = f11;
    }

    t(String str, float f10, float f11, float f12) {
        this.f38745a = str;
        this.f38746b = f10;
        this.f38747c = f11;
        this.f38748d = f12;
    }
}