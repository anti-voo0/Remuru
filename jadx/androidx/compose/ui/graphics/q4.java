package androidx.compose.ui.graphics;

import androidx.compose.ui.graphics.o4;
import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: PathSvg.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\b\u001a\u00020\u0001*\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t\u001a\u001f\u0010\r\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/compose/ui/graphics/d4;", "", "pathData", "", "a", "(Landroidx/compose/ui/graphics/d4;Ljava/lang/String;)V", "", "asDocument", "c", "(Landroidx/compose/ui/graphics/d4;Z)Ljava/lang/String;", "Landroidx/compose/ui/graphics/o4$a;", "type", "lastType", "b", "(Landroidx/compose/ui/graphics/o4$a;Landroidx/compose/ui/graphics/o4$a;)Ljava/lang/String;", "ui-graphics"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPathSvg.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PathSvg.kt\nandroidx/compose/ui/graphics/PathSvgKt\n+ 2 Rect.kt\nandroidx/compose/ui/geometry/Rect\n*L\n1#1,128:1\n57#2,6:129\n*S KotlinDebug\n*F\n+ 1 PathSvg.kt\nandroidx/compose/ui/graphics/PathSvgKt\n*L\n64#1:129,6\n*E\n"})
public final class q4 {

    /* JADX INFO: compiled from: PathSvg.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f32865a;

        static {
            int[] iArr = new int[o4.a.values().length];
            try {
                iArr[o4.a.Move.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[o4.a.Line.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[o4.a.Quadratic.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[o4.a.Conic.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[o4.a.Cubic.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[o4.a.Close.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[o4.a.Done.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f32865a = iArr;
        }
    }

    public static final void a(@qd.l d4 d4Var, @qd.l String str) {
        androidx.compose.ui.graphics.vector.j jVar = new androidx.compose.ui.graphics.vector.j();
        jVar.c(str);
        jVar.h(d4Var);
    }

    private static final String b(o4.a aVar, o4.a aVar2) {
        if (aVar == aVar2) {
            return " ";
        }
        int i10 = a.f32865a[aVar.ordinal()];
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 5 ? i10 != 6 ? "" : "Z" : "C" : "Q" : "L" : "M";
    }

    @qd.l
    public static final String c(@qd.l d4 d4Var, boolean z10) {
        StringBuilder sb2 = new StringBuilder();
        o0.j bounds = d4Var.getBounds();
        if (z10) {
            sb2.append("<svg xmlns=\"http://www.w3.org/2000/svg\" ");
            sb2.append("viewBox=\"" + bounds.t() + StringUtil.SPACE + bounds.B() + StringUtil.SPACE + (bounds.x() - bounds.t()) + StringUtil.SPACE + (bounds.j() - bounds.B()) + "\">");
            sb2.append('\n');
        }
        j4 it = d4Var.iterator();
        float[] fArr = new float[8];
        o4.a aVar = o4.a.Done;
        y0 y0Var = (y0) it;
        if (y0Var.hasNext()) {
            if (z10) {
                int iY = d4Var.y();
                f4.f32474b.getClass();
                if (iY == f4.a()) {
                    sb2.append("  <path fill-rule=\"evenodd\" d=\"");
                } else {
                    sb2.append("  <path d=\"");
                }
            }
            while (y0Var.hasNext()) {
                o4.a aVarV0 = j4.V0(it, fArr, 0, 2, null);
                switch (a.f32865a[aVarV0.ordinal()]) {
                    case 1:
                        sb2.append(b(o4.a.Move, aVar) + fArr[0] + StringUtil.SPACE + fArr[1]);
                        aVar = aVarV0;
                        break;
                    case 2:
                        sb2.append(b(o4.a.Line, aVar) + fArr[2] + StringUtil.SPACE + fArr[3]);
                        aVar = aVarV0;
                        break;
                    case 3:
                        sb2.append(b(o4.a.Quadratic, aVar));
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(fArr[2]);
                        sb3.append(StringUtil.SPACE);
                        sb3.append(fArr[3]);
                        sb3.append(StringUtil.SPACE);
                        sb3.append(fArr[4]);
                        sb3.append(StringUtil.SPACE);
                        sb3.append(fArr[5]);
                        sb2.append(sb3.toString());
                        aVar = aVarV0;
                        break;
                    case 4:
                    case 7:
                        break;
                    case 5:
                        sb2.append(b(o4.a.Cubic, aVar));
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append(fArr[2]);
                        sb4.append(StringUtil.SPACE);
                        sb4.append(fArr[3]);
                        sb4.append(StringUtil.SPACE);
                        sb2.append(sb4.toString());
                        StringBuilder sb5 = new StringBuilder();
                        sb5.append(fArr[4]);
                        sb5.append(StringUtil.SPACE);
                        sb5.append(fArr[5]);
                        sb5.append(StringUtil.SPACE);
                        sb2.append(sb5.toString());
                        StringBuilder sb6 = new StringBuilder();
                        sb6.append(fArr[6]);
                        sb6.append(StringUtil.SPACE);
                        sb6.append(fArr[7]);
                        sb2.append(sb6.toString());
                        aVar = aVarV0;
                        break;
                    case 6:
                        sb2.append(b(o4.a.Close, aVar));
                        aVar = aVarV0;
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
            }
            if (z10) {
                sb2.append("\"/>\n");
            }
        }
        if (z10) {
            sb2.append("</svg>\n");
        }
        return sb2.toString();
    }

    public static /* synthetic */ String d(d4 d4Var, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return c(d4Var, z10);
    }
}