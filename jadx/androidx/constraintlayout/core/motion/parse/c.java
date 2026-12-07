package androidx.constraintlayout.core.motion.parse;

import androidx.constraintlayout.core.motion.utils.u;
import androidx.constraintlayout.core.parser.CLParsingException;
import androidx.constraintlayout.core.parser.e;
import androidx.constraintlayout.core.parser.f;
import androidx.constraintlayout.core.parser.h;
import androidx.constraintlayout.core.parser.i;
import java.util.Arrays;

/* JADX INFO: compiled from: KeyParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class c {

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: KeyParser.java */
    interface a {
        int get(int i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: KeyParser.java */
    interface b {
        int get(String str);
    }

    public static void a(String[] strArr) {
        c("{frame:22,\ntarget:'widget1',\neasing:'easeIn',\ncurveFit:'spline',\nprogress:0.3,\nalpha:0.2,\nelevation:0.7,\nrotationZ:23,\nrotationX:25.0,\nrotationY:27.0,\npivotX:15,\npivotY:17,\npivotTarget:'32',\npathRotate:23,\nscaleX:0.5,\nscaleY:0.7,\ntranslationX:5,\ntranslationY:7,\ntranslationZ:11,\n}");
    }

    private static u b(String str, b bVar, a aVar) {
        u uVar = new u();
        try {
            h hVarD = i.d(str);
            int size = hVarD.size();
            for (int i10 = 0; i10 < size; i10++) {
                f fVar = (f) hVarD.U(i10);
                String strE = fVar.e();
                e eVarD0 = fVar.D0();
                int i11 = bVar.get(strE);
                if (i11 == -1) {
                    System.err.println("unknown type " + strE);
                } else {
                    int i12 = aVar.get(i11);
                    if (i12 == 1) {
                        uVar.d(i11, hVarD.getBoolean(i10));
                    } else if (i12 == 2) {
                        uVar.b(i11, eVarD0.m());
                        System.out.println("parse " + strE + " INT_MASK > " + eVarD0.m());
                    } else if (i12 == 4) {
                        uVar.a(i11, eVarD0.l());
                        System.out.println("parse " + strE + " FLOAT_MASK > " + eVarD0.l());
                    } else if (i12 == 8) {
                        uVar.c(i11, eVarD0.e());
                        System.out.println("parse " + strE + " STRING_MASK > " + eVarD0.e());
                    }
                }
            }
        } catch (CLParsingException e10) {
            System.err.println(e10.toString() + "\n" + Arrays.toString(e10.getStackTrace()).replace("[", "   at ").replace(",", "\n   at").replace("]", ""));
        }
        return uVar;
    }

    public static u c(String str) {
        return b(str, new androidx.constraintlayout.core.motion.parse.a(), new androidx.constraintlayout.core.motion.parse.b());
    }
}