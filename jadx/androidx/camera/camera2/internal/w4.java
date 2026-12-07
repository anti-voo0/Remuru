package androidx.camera.camera2.internal;

import androidx.camera.core.impl.h3;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: GuaranteedConfigurationsUtil.java */
/* JADX INFO: loaded from: classes.dex */
public final class w4 {
    private w4() {
    }

    @androidx.annotation.o0
    public static List<androidx.camera.core.impl.g3> a(int i10, boolean z10, boolean z11) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(f());
        if (i10 == 0 || i10 == 1 || i10 == 3) {
            arrayList.addAll(h());
        }
        if (i10 == 1 || i10 == 3) {
            arrayList.addAll(e());
        }
        if (z10) {
            arrayList.addAll(j());
        }
        if (z11 && i10 == 0) {
            arrayList.addAll(c());
        }
        if (i10 == 3) {
            arrayList.addAll(g());
        }
        return arrayList;
    }

    @androidx.annotation.o0
    public static List<androidx.camera.core.impl.g3> b() {
        ArrayList arrayList = new ArrayList();
        androidx.camera.core.impl.g3 g3Var = new androidx.camera.core.impl.g3();
        h3.b bVar = h3.b.PRIV;
        h3.a aVar = h3.a.MAXIMUM;
        androidx.camera.core.impl.g3 g3VarA = t4.a(bVar, aVar, g3Var, arrayList, g3Var);
        h3.b bVar2 = h3.b.YUV;
        androidx.camera.core.impl.g3 g3VarA2 = t4.a(bVar2, aVar, g3VarA, arrayList, g3VarA);
        h3.a aVar2 = h3.a.PREVIEW;
        g3VarA2.a(androidx.camera.core.impl.h3.a(bVar, aVar2));
        h3.b bVar3 = h3.b.JPEG;
        androidx.camera.core.impl.g3 g3VarA3 = t4.a(bVar3, aVar, g3VarA2, arrayList, g3VarA2);
        v4.a(bVar, aVar2, g3VarA3, bVar2, aVar);
        androidx.camera.core.impl.g3 g3VarA4 = u4.a(arrayList, g3VarA3);
        v4.a(bVar2, aVar2, g3VarA4, bVar2, aVar);
        androidx.camera.core.impl.g3 g3VarA5 = u4.a(arrayList, g3VarA4);
        g3VarA5.a(androidx.camera.core.impl.h3.a(bVar, aVar2));
        h3.a aVar3 = h3.a.RECORD;
        androidx.camera.core.impl.g3 g3VarA6 = t4.a(bVar, aVar3, g3VarA5, arrayList, g3VarA5);
        v4.a(bVar, aVar2, g3VarA6, bVar, aVar3);
        androidx.camera.core.impl.g3 g3VarA7 = t4.a(bVar2, aVar3, g3VarA6, arrayList, g3VarA6);
        v4.a(bVar, aVar2, g3VarA7, bVar, aVar3);
        g3VarA7.a(androidx.camera.core.impl.h3.a(bVar3, aVar3));
        arrayList.add(g3VarA7);
        return arrayList;
    }

    @androidx.annotation.o0
    public static List<androidx.camera.core.impl.g3> c() {
        ArrayList arrayList = new ArrayList();
        androidx.camera.core.impl.g3 g3Var = new androidx.camera.core.impl.g3();
        h3.b bVar = h3.b.PRIV;
        h3.a aVar = h3.a.PREVIEW;
        g3Var.a(androidx.camera.core.impl.h3.a(bVar, aVar));
        h3.a aVar2 = h3.a.MAXIMUM;
        androidx.camera.core.impl.g3 g3VarA = t4.a(bVar, aVar2, g3Var, arrayList, g3Var);
        g3VarA.a(androidx.camera.core.impl.h3.a(bVar, aVar));
        h3.b bVar2 = h3.b.YUV;
        androidx.camera.core.impl.g3 g3VarA2 = t4.a(bVar2, aVar2, g3VarA, arrayList, g3VarA);
        v4.a(bVar2, aVar, g3VarA2, bVar2, aVar2);
        arrayList.add(g3VarA2);
        return arrayList;
    }

    @androidx.annotation.o0
    public static List<androidx.camera.core.impl.g3> d() {
        ArrayList arrayList = new ArrayList();
        androidx.camera.core.impl.g3 g3Var = new androidx.camera.core.impl.g3();
        h3.b bVar = h3.b.YUV;
        h3.a aVar = h3.a.s1440p;
        androidx.camera.core.impl.g3 g3VarA = t4.a(bVar, aVar, g3Var, arrayList, g3Var);
        h3.b bVar2 = h3.b.PRIV;
        androidx.camera.core.impl.g3 g3VarA2 = t4.a(bVar2, aVar, g3VarA, arrayList, g3VarA);
        h3.b bVar3 = h3.b.JPEG;
        androidx.camera.core.impl.g3 g3VarA3 = t4.a(bVar3, aVar, g3VarA2, arrayList, g3VarA2);
        h3.a aVar2 = h3.a.s720p;
        v4.a(bVar, aVar2, g3VarA3, bVar3, aVar);
        androidx.camera.core.impl.g3 g3VarA4 = u4.a(arrayList, g3VarA3);
        v4.a(bVar2, aVar2, g3VarA4, bVar3, aVar);
        androidx.camera.core.impl.g3 g3VarA5 = u4.a(arrayList, g3VarA4);
        v4.a(bVar, aVar2, g3VarA5, bVar, aVar);
        androidx.camera.core.impl.g3 g3VarA6 = u4.a(arrayList, g3VarA5);
        v4.a(bVar, aVar2, g3VarA6, bVar2, aVar);
        androidx.camera.core.impl.g3 g3VarA7 = u4.a(arrayList, g3VarA6);
        v4.a(bVar2, aVar2, g3VarA7, bVar, aVar);
        androidx.camera.core.impl.g3 g3VarA8 = u4.a(arrayList, g3VarA7);
        v4.a(bVar2, aVar2, g3VarA8, bVar2, aVar);
        arrayList.add(g3VarA8);
        return arrayList;
    }

    @androidx.annotation.o0
    public static List<androidx.camera.core.impl.g3> e() {
        ArrayList arrayList = new ArrayList();
        androidx.camera.core.impl.g3 g3Var = new androidx.camera.core.impl.g3();
        h3.b bVar = h3.b.PRIV;
        h3.a aVar = h3.a.PREVIEW;
        g3Var.a(androidx.camera.core.impl.h3.a(bVar, aVar));
        h3.a aVar2 = h3.a.MAXIMUM;
        androidx.camera.core.impl.g3 g3VarA = t4.a(bVar, aVar2, g3Var, arrayList, g3Var);
        g3VarA.a(androidx.camera.core.impl.h3.a(bVar, aVar));
        h3.b bVar2 = h3.b.YUV;
        androidx.camera.core.impl.g3 g3VarA2 = t4.a(bVar2, aVar2, g3VarA, arrayList, g3VarA);
        v4.a(bVar2, aVar, g3VarA2, bVar2, aVar2);
        androidx.camera.core.impl.g3 g3VarA3 = u4.a(arrayList, g3VarA2);
        v4.a(bVar, aVar, g3VarA3, bVar, aVar);
        androidx.camera.core.impl.g3 g3VarA4 = t4.a(h3.b.JPEG, aVar2, g3VarA3, arrayList, g3VarA3);
        h3.a aVar3 = h3.a.VGA;
        v4.a(bVar2, aVar3, g3VarA4, bVar, aVar);
        androidx.camera.core.impl.g3 g3VarA5 = t4.a(bVar2, aVar2, g3VarA4, arrayList, g3VarA4);
        v4.a(bVar2, aVar3, g3VarA5, bVar2, aVar);
        g3VarA5.a(androidx.camera.core.impl.h3.a(bVar2, aVar2));
        arrayList.add(g3VarA5);
        return arrayList;
    }

    @androidx.annotation.o0
    public static List<androidx.camera.core.impl.g3> f() {
        ArrayList arrayList = new ArrayList();
        androidx.camera.core.impl.g3 g3Var = new androidx.camera.core.impl.g3();
        h3.b bVar = h3.b.PRIV;
        h3.a aVar = h3.a.MAXIMUM;
        androidx.camera.core.impl.g3 g3VarA = t4.a(bVar, aVar, g3Var, arrayList, g3Var);
        h3.b bVar2 = h3.b.JPEG;
        androidx.camera.core.impl.g3 g3VarA2 = t4.a(bVar2, aVar, g3VarA, arrayList, g3VarA);
        h3.b bVar3 = h3.b.YUV;
        androidx.camera.core.impl.g3 g3VarA3 = t4.a(bVar3, aVar, g3VarA2, arrayList, g3VarA2);
        h3.a aVar2 = h3.a.PREVIEW;
        v4.a(bVar, aVar2, g3VarA3, bVar2, aVar);
        androidx.camera.core.impl.g3 g3VarA4 = u4.a(arrayList, g3VarA3);
        v4.a(bVar3, aVar2, g3VarA4, bVar2, aVar);
        androidx.camera.core.impl.g3 g3VarA5 = u4.a(arrayList, g3VarA4);
        v4.a(bVar, aVar2, g3VarA5, bVar, aVar2);
        androidx.camera.core.impl.g3 g3VarA6 = u4.a(arrayList, g3VarA5);
        v4.a(bVar, aVar2, g3VarA6, bVar3, aVar2);
        androidx.camera.core.impl.g3 g3VarA7 = u4.a(arrayList, g3VarA6);
        v4.a(bVar, aVar2, g3VarA7, bVar3, aVar2);
        g3VarA7.a(androidx.camera.core.impl.h3.a(bVar2, aVar));
        arrayList.add(g3VarA7);
        return arrayList;
    }

    @androidx.annotation.o0
    public static List<androidx.camera.core.impl.g3> g() {
        ArrayList arrayList = new ArrayList();
        androidx.camera.core.impl.g3 g3Var = new androidx.camera.core.impl.g3();
        h3.b bVar = h3.b.PRIV;
        h3.a aVar = h3.a.PREVIEW;
        g3Var.a(androidx.camera.core.impl.h3.a(bVar, aVar));
        h3.a aVar2 = h3.a.VGA;
        g3Var.a(androidx.camera.core.impl.h3.a(bVar, aVar2));
        h3.b bVar2 = h3.b.YUV;
        h3.a aVar3 = h3.a.MAXIMUM;
        g3Var.a(androidx.camera.core.impl.h3.a(bVar2, aVar3));
        h3.b bVar3 = h3.b.RAW;
        androidx.camera.core.impl.g3 g3VarA = t4.a(bVar3, aVar3, g3Var, arrayList, g3Var);
        v4.a(bVar, aVar, g3VarA, bVar, aVar2);
        v4.a(h3.b.JPEG, aVar3, g3VarA, bVar3, aVar3);
        arrayList.add(g3VarA);
        return arrayList;
    }

    @androidx.annotation.o0
    public static List<androidx.camera.core.impl.g3> h() {
        ArrayList arrayList = new ArrayList();
        androidx.camera.core.impl.g3 g3Var = new androidx.camera.core.impl.g3();
        h3.b bVar = h3.b.PRIV;
        h3.a aVar = h3.a.PREVIEW;
        g3Var.a(androidx.camera.core.impl.h3.a(bVar, aVar));
        h3.a aVar2 = h3.a.RECORD;
        androidx.camera.core.impl.g3 g3VarA = t4.a(bVar, aVar2, g3Var, arrayList, g3Var);
        g3VarA.a(androidx.camera.core.impl.h3.a(bVar, aVar));
        h3.b bVar2 = h3.b.YUV;
        androidx.camera.core.impl.g3 g3VarA2 = t4.a(bVar2, aVar2, g3VarA, arrayList, g3VarA);
        v4.a(bVar2, aVar, g3VarA2, bVar2, aVar2);
        androidx.camera.core.impl.g3 g3VarA3 = u4.a(arrayList, g3VarA2);
        v4.a(bVar, aVar, g3VarA3, bVar, aVar2);
        h3.b bVar3 = h3.b.JPEG;
        androidx.camera.core.impl.g3 g3VarA4 = t4.a(bVar3, aVar2, g3VarA3, arrayList, g3VarA3);
        v4.a(bVar, aVar, g3VarA4, bVar2, aVar2);
        androidx.camera.core.impl.g3 g3VarA5 = t4.a(bVar3, aVar2, g3VarA4, arrayList, g3VarA4);
        v4.a(bVar2, aVar, g3VarA5, bVar2, aVar);
        g3VarA5.a(androidx.camera.core.impl.h3.a(bVar3, h3.a.MAXIMUM));
        arrayList.add(g3VarA5);
        return arrayList;
    }

    @androidx.annotation.o0
    @androidx.annotation.x0(api = 33)
    public static List<androidx.camera.core.impl.g3> i() {
        ArrayList arrayList = new ArrayList();
        androidx.camera.core.impl.g3 g3Var = new androidx.camera.core.impl.g3();
        h3.b bVar = h3.b.PRIV;
        h3.a aVar = h3.a.s1440p;
        androidx.camera.core.impl.g3 g3VarA = t4.a(bVar, aVar, g3Var, arrayList, g3Var);
        h3.b bVar2 = h3.b.YUV;
        androidx.camera.core.impl.g3 g3VarA2 = t4.a(bVar2, aVar, g3VarA, arrayList, g3VarA);
        g3VarA2.a(androidx.camera.core.impl.h3.a(bVar, aVar));
        h3.b bVar3 = h3.b.JPEG;
        h3.a aVar2 = h3.a.MAXIMUM;
        androidx.camera.core.impl.g3 g3VarA3 = t4.a(bVar3, aVar2, g3VarA2, arrayList, g3VarA2);
        v4.a(bVar2, aVar, g3VarA3, bVar3, aVar2);
        androidx.camera.core.impl.g3 g3VarA4 = u4.a(arrayList, g3VarA3);
        v4.a(bVar, aVar, g3VarA4, bVar2, aVar2);
        androidx.camera.core.impl.g3 g3VarA5 = u4.a(arrayList, g3VarA4);
        v4.a(bVar2, aVar, g3VarA5, bVar2, aVar2);
        androidx.camera.core.impl.g3 g3VarA6 = u4.a(arrayList, g3VarA5);
        h3.a aVar3 = h3.a.PREVIEW;
        v4.a(bVar, aVar3, g3VarA6, bVar, aVar);
        androidx.camera.core.impl.g3 g3VarA7 = u4.a(arrayList, g3VarA6);
        v4.a(bVar2, aVar3, g3VarA7, bVar, aVar);
        androidx.camera.core.impl.g3 g3VarA8 = u4.a(arrayList, g3VarA7);
        v4.a(bVar, aVar3, g3VarA8, bVar2, aVar);
        androidx.camera.core.impl.g3 g3VarA9 = u4.a(arrayList, g3VarA8);
        v4.a(bVar2, aVar3, g3VarA9, bVar2, aVar);
        arrayList.add(g3VarA9);
        return arrayList;
    }

    @androidx.annotation.o0
    public static List<androidx.camera.core.impl.g3> j() {
        ArrayList arrayList = new ArrayList();
        androidx.camera.core.impl.g3 g3Var = new androidx.camera.core.impl.g3();
        h3.b bVar = h3.b.RAW;
        h3.a aVar = h3.a.MAXIMUM;
        androidx.camera.core.impl.g3 g3VarA = t4.a(bVar, aVar, g3Var, arrayList, g3Var);
        h3.b bVar2 = h3.b.PRIV;
        h3.a aVar2 = h3.a.PREVIEW;
        v4.a(bVar2, aVar2, g3VarA, bVar, aVar);
        androidx.camera.core.impl.g3 g3VarA2 = u4.a(arrayList, g3VarA);
        h3.b bVar3 = h3.b.YUV;
        v4.a(bVar3, aVar2, g3VarA2, bVar, aVar);
        androidx.camera.core.impl.g3 g3VarA3 = u4.a(arrayList, g3VarA2);
        v4.a(bVar2, aVar2, g3VarA3, bVar2, aVar2);
        androidx.camera.core.impl.g3 g3VarA4 = t4.a(bVar, aVar, g3VarA3, arrayList, g3VarA3);
        v4.a(bVar2, aVar2, g3VarA4, bVar3, aVar2);
        androidx.camera.core.impl.g3 g3VarA5 = t4.a(bVar, aVar, g3VarA4, arrayList, g3VarA4);
        v4.a(bVar3, aVar2, g3VarA5, bVar3, aVar2);
        androidx.camera.core.impl.g3 g3VarA6 = t4.a(bVar, aVar, g3VarA5, arrayList, g3VarA5);
        g3VarA6.a(androidx.camera.core.impl.h3.a(bVar2, aVar2));
        h3.b bVar4 = h3.b.JPEG;
        v4.a(bVar4, aVar, g3VarA6, bVar, aVar);
        androidx.camera.core.impl.g3 g3VarA7 = u4.a(arrayList, g3VarA6);
        v4.a(bVar3, aVar2, g3VarA7, bVar4, aVar);
        g3VarA7.a(androidx.camera.core.impl.h3.a(bVar, aVar));
        arrayList.add(g3VarA7);
        return arrayList;
    }

    @androidx.annotation.o0
    @androidx.annotation.x0(api = 33)
    public static List<androidx.camera.core.impl.g3> k() {
        ArrayList arrayList = new ArrayList();
        androidx.camera.core.impl.g3 g3Var = new androidx.camera.core.impl.g3();
        h3.b bVar = h3.b.PRIV;
        h3.a aVar = h3.a.s1440p;
        g3Var.a(androidx.camera.core.impl.h3.b(bVar, aVar, 4L));
        arrayList.add(g3Var);
        androidx.camera.core.impl.g3 g3Var2 = new androidx.camera.core.impl.g3();
        h3.b bVar2 = h3.b.YUV;
        g3Var2.a(androidx.camera.core.impl.h3.b(bVar2, aVar, 4L));
        arrayList.add(g3Var2);
        androidx.camera.core.impl.g3 g3Var3 = new androidx.camera.core.impl.g3();
        h3.a aVar2 = h3.a.RECORD;
        g3Var3.a(androidx.camera.core.impl.h3.b(bVar, aVar2, 3L));
        arrayList.add(g3Var3);
        androidx.camera.core.impl.g3 g3Var4 = new androidx.camera.core.impl.g3();
        g3Var4.a(androidx.camera.core.impl.h3.b(bVar2, aVar2, 3L));
        arrayList.add(g3Var4);
        androidx.camera.core.impl.g3 g3Var5 = new androidx.camera.core.impl.g3();
        h3.b bVar3 = h3.b.JPEG;
        h3.a aVar3 = h3.a.MAXIMUM;
        g3Var5.a(androidx.camera.core.impl.h3.b(bVar3, aVar3, 2L));
        arrayList.add(g3Var5);
        androidx.camera.core.impl.g3 g3Var6 = new androidx.camera.core.impl.g3();
        g3Var6.a(androidx.camera.core.impl.h3.b(bVar2, aVar3, 2L));
        arrayList.add(g3Var6);
        androidx.camera.core.impl.g3 g3Var7 = new androidx.camera.core.impl.g3();
        h3.a aVar4 = h3.a.PREVIEW;
        g3Var7.a(androidx.camera.core.impl.h3.b(bVar, aVar4, 1L));
        g3Var7.a(androidx.camera.core.impl.h3.b(bVar3, aVar3, 2L));
        arrayList.add(g3Var7);
        androidx.camera.core.impl.g3 g3Var8 = new androidx.camera.core.impl.g3();
        g3Var8.a(androidx.camera.core.impl.h3.b(bVar, aVar4, 1L));
        g3Var8.a(androidx.camera.core.impl.h3.b(bVar2, aVar3, 2L));
        arrayList.add(g3Var8);
        androidx.camera.core.impl.g3 g3Var9 = new androidx.camera.core.impl.g3();
        g3Var9.a(androidx.camera.core.impl.h3.b(bVar, aVar4, 1L));
        g3Var9.a(androidx.camera.core.impl.h3.b(bVar, aVar2, 3L));
        arrayList.add(g3Var9);
        androidx.camera.core.impl.g3 g3Var10 = new androidx.camera.core.impl.g3();
        g3Var10.a(androidx.camera.core.impl.h3.b(bVar, aVar4, 1L));
        g3Var10.a(androidx.camera.core.impl.h3.b(bVar2, aVar2, 3L));
        arrayList.add(g3Var10);
        androidx.camera.core.impl.g3 g3Var11 = new androidx.camera.core.impl.g3();
        g3Var11.a(androidx.camera.core.impl.h3.b(bVar, aVar4, 1L));
        g3Var11.a(androidx.camera.core.impl.h3.b(bVar2, aVar4, 1L));
        arrayList.add(g3Var11);
        androidx.camera.core.impl.g3 g3Var12 = new androidx.camera.core.impl.g3();
        g3Var12.a(androidx.camera.core.impl.h3.b(bVar, aVar4, 1L));
        g3Var12.a(androidx.camera.core.impl.h3.b(bVar, aVar2, 3L));
        g3Var12.a(androidx.camera.core.impl.h3.b(bVar3, aVar2, 2L));
        arrayList.add(g3Var12);
        androidx.camera.core.impl.g3 g3Var13 = new androidx.camera.core.impl.g3();
        g3Var13.a(androidx.camera.core.impl.h3.b(bVar, aVar4, 1L));
        g3Var13.a(androidx.camera.core.impl.h3.b(bVar2, aVar2, 3L));
        g3Var13.a(androidx.camera.core.impl.h3.b(bVar3, aVar2, 2L));
        arrayList.add(g3Var13);
        androidx.camera.core.impl.g3 g3Var14 = new androidx.camera.core.impl.g3();
        g3Var14.a(androidx.camera.core.impl.h3.b(bVar, aVar4, 1L));
        g3Var14.a(androidx.camera.core.impl.h3.b(bVar2, aVar4, 1L));
        g3Var14.a(androidx.camera.core.impl.h3.b(bVar3, aVar3, 2L));
        arrayList.add(g3Var14);
        return arrayList;
    }

    @androidx.annotation.o0
    public static List<androidx.camera.core.impl.g3> l() {
        ArrayList arrayList = new ArrayList();
        androidx.camera.core.impl.g3 g3Var = new androidx.camera.core.impl.g3();
        h3.b bVar = h3.b.JPEG_R;
        h3.a aVar = h3.a.MAXIMUM;
        androidx.camera.core.impl.g3 g3VarA = t4.a(bVar, aVar, g3Var, arrayList, g3Var);
        v4.a(h3.b.PRIV, h3.a.PREVIEW, g3VarA, bVar, aVar);
        arrayList.add(g3VarA);
        return arrayList;
    }

    @androidx.annotation.o0
    public static List<androidx.camera.core.impl.g3> m() {
        ArrayList arrayList = new ArrayList();
        androidx.camera.core.impl.g3 g3Var = new androidx.camera.core.impl.g3();
        h3.b bVar = h3.b.YUV;
        h3.a aVar = h3.a.ULTRA_MAXIMUM;
        g3Var.a(androidx.camera.core.impl.h3.a(bVar, aVar));
        h3.b bVar2 = h3.b.PRIV;
        h3.a aVar2 = h3.a.PREVIEW;
        g3Var.a(androidx.camera.core.impl.h3.a(bVar2, aVar2));
        h3.a aVar3 = h3.a.RECORD;
        androidx.camera.core.impl.g3 g3VarA = t4.a(bVar2, aVar3, g3Var, arrayList, g3Var);
        h3.b bVar3 = h3.b.JPEG;
        v4.a(bVar3, aVar, g3VarA, bVar2, aVar2);
        androidx.camera.core.impl.g3 g3VarA2 = t4.a(bVar2, aVar3, g3VarA, arrayList, g3VarA);
        h3.b bVar4 = h3.b.RAW;
        v4.a(bVar4, aVar, g3VarA2, bVar2, aVar2);
        androidx.camera.core.impl.g3 g3VarA3 = t4.a(bVar2, aVar3, g3VarA2, arrayList, g3VarA2);
        v4.a(bVar, aVar, g3VarA3, bVar2, aVar2);
        h3.a aVar4 = h3.a.MAXIMUM;
        androidx.camera.core.impl.g3 g3VarA4 = t4.a(bVar3, aVar4, g3VarA3, arrayList, g3VarA3);
        v4.a(bVar3, aVar, g3VarA4, bVar2, aVar2);
        androidx.camera.core.impl.g3 g3VarA5 = t4.a(bVar3, aVar4, g3VarA4, arrayList, g3VarA4);
        v4.a(bVar4, aVar, g3VarA5, bVar2, aVar2);
        androidx.camera.core.impl.g3 g3VarA6 = t4.a(bVar3, aVar4, g3VarA5, arrayList, g3VarA5);
        v4.a(bVar, aVar, g3VarA6, bVar2, aVar2);
        androidx.camera.core.impl.g3 g3VarA7 = t4.a(bVar, aVar4, g3VarA6, arrayList, g3VarA6);
        v4.a(bVar3, aVar, g3VarA7, bVar2, aVar2);
        androidx.camera.core.impl.g3 g3VarA8 = t4.a(bVar, aVar4, g3VarA7, arrayList, g3VarA7);
        v4.a(bVar4, aVar, g3VarA8, bVar2, aVar2);
        androidx.camera.core.impl.g3 g3VarA9 = t4.a(bVar, aVar4, g3VarA8, arrayList, g3VarA8);
        v4.a(bVar, aVar, g3VarA9, bVar2, aVar2);
        androidx.camera.core.impl.g3 g3VarA10 = t4.a(bVar4, aVar4, g3VarA9, arrayList, g3VarA9);
        v4.a(bVar3, aVar, g3VarA10, bVar2, aVar2);
        androidx.camera.core.impl.g3 g3VarA11 = t4.a(bVar4, aVar4, g3VarA10, arrayList, g3VarA10);
        v4.a(bVar4, aVar, g3VarA11, bVar2, aVar2);
        g3VarA11.a(androidx.camera.core.impl.h3.a(bVar4, aVar4));
        arrayList.add(g3VarA11);
        return arrayList;
    }
}