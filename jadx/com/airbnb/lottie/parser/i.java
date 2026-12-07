package com.airbnb.lottie.parser;

import android.graphics.PointF;
import com.airbnb.lottie.model.b;
import com.airbnb.lottie.parser.moshi.c;
import java.io.IOException;

/* JADX INFO: compiled from: DocumentDataParser.java */
/* JADX INFO: loaded from: classes3.dex */
public class i implements n0<com.airbnb.lottie.model.b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f70637a = new i();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c.a f70638b = c.a.a("t", "f", "s", "j", "tr", "lh", "ls", "fc", "sc", "sw", "of", "ps", "sz");

    private i() {
    }

    @Override // com.airbnb.lottie.parser.n0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.airbnb.lottie.model.b a(com.airbnb.lottie.parser.moshi.c cVar, float f10) throws IOException {
        b.a aVar = b.a.CENTER;
        cVar.c();
        b.a aVar2 = aVar;
        String strO = null;
        String strO2 = null;
        PointF pointF = null;
        PointF pointF2 = null;
        float fH = 0.0f;
        float fH2 = 0.0f;
        float fH3 = 0.0f;
        float fH4 = 0.0f;
        int i10 = 0;
        int iD = 0;
        int iD2 = 0;
        boolean zG = true;
        while (cVar.f()) {
            switch (cVar.u(f70638b)) {
                case 0:
                    strO = cVar.o();
                    break;
                case 1:
                    strO2 = cVar.o();
                    break;
                case 2:
                    fH = (float) cVar.h();
                    break;
                case 3:
                    int i11 = cVar.i();
                    aVar2 = b.a.CENTER;
                    if (i11 <= aVar2.ordinal() && i11 >= 0) {
                        aVar2 = b.a.values()[i11];
                    }
                    break;
                case 4:
                    i10 = cVar.i();
                    break;
                case 5:
                    fH2 = (float) cVar.h();
                    break;
                case 6:
                    fH3 = (float) cVar.h();
                    break;
                case 7:
                    iD = s.d(cVar);
                    break;
                case 8:
                    iD2 = s.d(cVar);
                    break;
                case 9:
                    fH4 = (float) cVar.h();
                    break;
                case 10:
                    zG = cVar.g();
                    break;
                case 11:
                    cVar.b();
                    PointF pointF3 = new PointF(((float) cVar.h()) * f10, ((float) cVar.h()) * f10);
                    cVar.d();
                    pointF = pointF3;
                    break;
                case 12:
                    cVar.b();
                    PointF pointF4 = new PointF(((float) cVar.h()) * f10, ((float) cVar.h()) * f10);
                    cVar.d();
                    pointF2 = pointF4;
                    break;
                default:
                    cVar.v();
                    cVar.x();
                    break;
            }
        }
        cVar.e();
        return new com.airbnb.lottie.model.b(strO, strO2, fH, aVar2, i10, fH2, fH3, iD, iD2, fH4, zG, pointF, pointF2);
    }
}