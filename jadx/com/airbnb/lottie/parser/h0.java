package com.airbnb.lottie.parser;

import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.c;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: ShapeDataParser.java */
/* JADX INFO: loaded from: classes3.dex */
public class h0 implements n0<com.airbnb.lottie.model.content.n> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h0 f70635a = new h0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c.a f70636b = c.a.a("c", "v", "i", "o");

    private h0() {
    }

    @Override // com.airbnb.lottie.parser.n0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.airbnb.lottie.model.content.n a(com.airbnb.lottie.parser.moshi.c cVar, float f10) throws IOException {
        if (cVar.r() == c.b.BEGIN_ARRAY) {
            cVar.b();
        }
        cVar.c();
        List<PointF> listF = null;
        List<PointF> listF2 = null;
        List<PointF> listF3 = null;
        boolean zG = false;
        while (cVar.f()) {
            int iU = cVar.u(f70636b);
            if (iU == 0) {
                zG = cVar.g();
            } else if (iU == 1) {
                listF = s.f(cVar, f10);
            } else if (iU == 2) {
                listF2 = s.f(cVar, f10);
            } else if (iU != 3) {
                cVar.v();
                cVar.x();
            } else {
                listF3 = s.f(cVar, f10);
            }
        }
        cVar.e();
        if (cVar.r() == c.b.END_ARRAY) {
            cVar.d();
        }
        if (listF == null || listF2 == null || listF3 == null) {
            throw new IllegalArgumentException("Shape data was missing information.");
        }
        if (listF.isEmpty()) {
            return new com.airbnb.lottie.model.content.n(new PointF(), false, Collections.EMPTY_LIST);
        }
        int size = listF.size();
        PointF pointF = listF.get(0);
        ArrayList arrayList = new ArrayList(size);
        for (int i10 = 1; i10 < size; i10++) {
            PointF pointF2 = listF.get(i10);
            int i11 = i10 - 1;
            arrayList.add(new com.airbnb.lottie.model.a(com.airbnb.lottie.utils.i.a(listF.get(i11), listF3.get(i11)), com.airbnb.lottie.utils.i.a(pointF2, listF2.get(i10)), pointF2));
        }
        if (zG) {
            PointF pointF3 = listF.get(0);
            int i12 = size - 1;
            arrayList.add(new com.airbnb.lottie.model.a(com.airbnb.lottie.utils.i.a(listF.get(i12), listF3.get(i12)), com.airbnb.lottie.utils.i.a(pointF3, listF2.get(0)), pointF3));
        }
        return new com.airbnb.lottie.model.content.n(pointF, zG, arrayList);
    }
}