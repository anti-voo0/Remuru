package com.airbnb.lottie.parser;

import androidx.annotation.q0;
import com.airbnb.lottie.parser.moshi.c;
import java.io.IOException;

/* JADX INFO: compiled from: DropShadowEffectParser.java */
/* JADX INFO: loaded from: classes3.dex */
public class k {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final c.a f70646f = c.a.a("ef");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final c.a f70647g = c.a.a("nm", "v");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.airbnb.lottie.model.animatable.a f70648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.airbnb.lottie.model.animatable.b f70649b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.airbnb.lottie.model.animatable.b f70650c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.airbnb.lottie.model.animatable.b f70651d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.airbnb.lottie.model.animatable.b f70652e;

    private void a(com.airbnb.lottie.parser.moshi.c cVar, com.airbnb.lottie.k kVar) throws IOException {
        cVar.c();
        String strO = "";
        while (cVar.f()) {
            int iU = cVar.u(f70647g);
            if (iU == 0) {
                strO = cVar.o();
            } else if (iU == 1) {
                strO.getClass();
                switch (strO) {
                    case "Distance":
                        this.f70651d = d.f(cVar, kVar, true);
                        break;
                    case "Opacity":
                        this.f70649b = d.f(cVar, kVar, false);
                        break;
                    case "Direction":
                        this.f70650c = d.f(cVar, kVar, false);
                        break;
                    case "Shadow Color":
                        this.f70648a = d.c(cVar, kVar);
                        break;
                    case "Softness":
                        this.f70652e = d.f(cVar, kVar, true);
                        break;
                    default:
                        cVar.x();
                        break;
                }
            } else {
                cVar.v();
                cVar.x();
            }
        }
        cVar.e();
    }

    @q0
    j b(com.airbnb.lottie.parser.moshi.c cVar, com.airbnb.lottie.k kVar) throws IOException {
        com.airbnb.lottie.model.animatable.b bVar;
        com.airbnb.lottie.model.animatable.b bVar2;
        com.airbnb.lottie.model.animatable.b bVar3;
        com.airbnb.lottie.model.animatable.b bVar4;
        while (cVar.f()) {
            if (cVar.u(f70646f) != 0) {
                cVar.v();
                cVar.x();
            } else {
                cVar.b();
                while (cVar.f()) {
                    a(cVar, kVar);
                }
                cVar.d();
            }
        }
        com.airbnb.lottie.model.animatable.a aVar = this.f70648a;
        if (aVar == null || (bVar = this.f70649b) == null || (bVar2 = this.f70650c) == null || (bVar3 = this.f70651d) == null || (bVar4 = this.f70652e) == null) {
            return null;
        }
        return new j(aVar, bVar, bVar2, bVar3, bVar4);
    }
}