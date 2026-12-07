package com.airbnb.lottie.parser;

import com.airbnb.lottie.model.content.h;
import java.io.IOException;

/* JADX INFO: compiled from: MaskParser.java */
/* JADX INFO: loaded from: classes3.dex */
class x {
    private x() {
    }

    static com.airbnb.lottie.model.content.h a(com.airbnb.lottie.parser.moshi.c cVar, com.airbnb.lottie.k kVar) throws IOException {
        String strK;
        cVar.c();
        h.a aVar = null;
        com.airbnb.lottie.model.animatable.h hVarK = null;
        com.airbnb.lottie.model.animatable.d dVarH = null;
        boolean zG = false;
        while (cVar.f()) {
            strK = cVar.k();
            strK.getClass();
            switch (strK) {
                case "o":
                    dVarH = d.h(cVar, kVar);
                    break;
                case "pt":
                    hVarK = d.k(cVar, kVar);
                    break;
                case "inv":
                    zG = cVar.g();
                    break;
                case "mode":
                    String strO = cVar.o();
                    strO.getClass();
                    switch (strO) {
                        case "a":
                            aVar = h.a.MASK_MODE_ADD;
                            break;
                        case "i":
                            kVar.a("Animation contains intersect masks. They are not supported but will be treated like add masks.");
                            aVar = h.a.MASK_MODE_INTERSECT;
                            break;
                        case "n":
                            aVar = h.a.MASK_MODE_NONE;
                            break;
                        case "s":
                            aVar = h.a.MASK_MODE_SUBTRACT;
                            break;
                        default:
                            com.airbnb.lottie.utils.d.e("Unknown mask mode " + strK + ". Defaulting to Add.");
                            aVar = h.a.MASK_MODE_ADD;
                            break;
                    }
                    break;
                default:
                    cVar.x();
                    break;
            }
        }
        cVar.e();
        return new com.airbnb.lottie.model.content.h(aVar, hVarK, dVarH, zG);
    }
}