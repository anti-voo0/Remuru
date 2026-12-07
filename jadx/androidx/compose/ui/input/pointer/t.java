package androidx.compose.ui.input.pointer;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: PointerEvent.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0003\u001a\u0011\u0010\u0007\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0007\u0010\u0003\u001a\u0011\u0010\b\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\b\u0010\u0003\u001a\u0011\u0010\n\u001a\u00020\t*\u00020\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u0011\u0010\f\u001a\u00020\t*\u00020\u0000¢\u0006\u0004\b\f\u0010\u000b\u001a\u001d\u0010\u000e\u001a\u00020\t*\u00020\u00002\b\b\u0002\u0010\r\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0013\u0010\u0010\u001a\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0010\u0010\u0003\u001a\u0013\u0010\u0011\u001a\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0011\u0010\u0003\u001a\u0013\u0010\u0013\u001a\u00020\u0012*\u00020\u0000H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0013\u0010\u0015\u001a\u00020\u0012*\u00020\u0000H\u0007¢\u0006\u0004\b\u0015\u0010\u0014\u001a\u0013\u0010\u0016\u001a\u00020\u0012*\u00020\u0000H\u0007¢\u0006\u0004\b\u0016\u0010\u0014\u001a\u001b\u0010\u0019\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a!\u0010\u001d\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0014\u0010 \u001a\u00020\u001f*\u00020\u0001H\u0082\b¢\u0006\u0004\b \u0010!¨\u0006\""}, d2 = {"Landroidx/compose/ui/input/pointer/f0;", "", "b", "(Landroidx/compose/ui/input/pointer/f0;)Z", "c", "d", "e", "p", "q", "Lo0/g;", "k", "(Landroidx/compose/ui/input/pointer/f0;)J", "m", "ignoreConsumed", "n", "(Landroidx/compose/ui/input/pointer/f0;Z)J", "l", "a", "", "g", "(Landroidx/compose/ui/input/pointer/f0;)V", "h", "f", "Landroidx/compose/ui/unit/v;", "size", "i", "(Landroidx/compose/ui/input/pointer/f0;J)Z", "Lo0/n;", "extendedTouchPadding", "j", "(Landroidx/compose/ui/input/pointer/f0;JJ)Z", "", "r", "(Z)I", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPointerEvent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PointerEvent.kt\nandroidx/compose/ui/input/pointer/PointerEventKt\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 6 Size.kt\nandroidx/compose/ui/geometry/Size\n*L\n1#1,1252:1\n1251#1:1263\n65#2:1253\n69#2:1256\n65#2:1264\n69#2:1267\n60#3:1254\n70#3:1257\n85#3:1260\n90#3:1262\n60#3:1265\n70#3:1268\n60#3:1271\n85#3:1274\n70#3:1276\n90#3:1279\n23#4:1255\n23#4:1258\n23#4:1266\n23#4:1269\n23#4:1272\n23#4:1277\n54#5:1259\n59#5:1261\n54#5:1273\n59#5:1278\n57#6:1270\n61#6:1275\n*S KotlinDebug\n*F\n+ 1 PointerEvent.kt\nandroidx/compose/ui/input/pointer/PointerEventKt\n*L\n1233#1:1263\n1215#1:1253\n1216#1:1256\n1236#1:1264\n1237#1:1267\n1215#1:1254\n1216#1:1257\n1217#1:1260\n1218#1:1262\n1236#1:1265\n1237#1:1268\n1240#1:1271\n1241#1:1274\n1244#1:1276\n1245#1:1279\n1215#1:1255\n1216#1:1258\n1236#1:1266\n1237#1:1269\n1240#1:1272\n1244#1:1277\n1217#1:1259\n1218#1:1261\n1241#1:1273\n1245#1:1278\n1240#1:1270\n1244#1:1275\n*E\n"})
public final class t {
    @Deprecated(message = "Partial consumption has been deprecated. Use isConsumed instead", replaceWith = @ReplaceWith(expression = "isConsumed", imports = {}))
    public static final boolean a(@qd.l f0 f0Var) {
        return f0Var.J();
    }

    public static final boolean b(@qd.l f0 f0Var) {
        return (f0Var.J() || f0Var.C() || !f0Var.z()) ? false : true;
    }

    public static final boolean c(@qd.l f0 f0Var) {
        return !f0Var.C() && f0Var.z();
    }

    public static final boolean d(@qd.l f0 f0Var) {
        return (f0Var.J() || !f0Var.C() || f0Var.z()) ? false : true;
    }

    public static final boolean e(@qd.l f0 f0Var) {
        return f0Var.C() && !f0Var.z();
    }

    @Deprecated(message = "Use consume() instead", replaceWith = @ReplaceWith(expression = "consume()", imports = {}))
    public static final void f(@qd.l f0 f0Var) {
        f0Var.a();
    }

    @Deprecated(message = "Partial consumption has been deprecated. Use consume() instead.", replaceWith = @ReplaceWith(expression = "if (pressed != previousPressed) consume()", imports = {}))
    public static final void g(@qd.l f0 f0Var) {
        if (f0Var.z() != f0Var.C()) {
            f0Var.a();
        }
    }

    @Deprecated(message = "Partial consumption has been deprecated. Use consume() instead.", replaceWith = @ReplaceWith(expression = "if (positionChange() != Offset.Zero) consume()", imports = {}))
    public static final void h(@qd.l f0 f0Var) {
        long jN = n(f0Var, false);
        o0.g.f114490b.getClass();
        if (o0.g.l(jN, o0.g.f114491c)) {
            return;
        }
        f0Var.a();
    }

    @Deprecated(message = "Use isOutOfBounds() that supports minimum touch target", replaceWith = @ReplaceWith(expression = "this.isOutOfBounds(size, extendedTouchPadding)", imports = {}))
    public static final boolean i(@qd.l f0 f0Var, long j10) {
        long jX = f0Var.x();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jX >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jX & 4294967295L));
        int i10 = (int) (j10 >> 32);
        int i11 = (int) (j10 & 4294967295L);
        return (fIntBitsToFloat > ((float) i10)) | (fIntBitsToFloat < 0.0f) | (fIntBitsToFloat2 < 0.0f) | (fIntBitsToFloat2 > ((float) i11));
    }

    public static final boolean j(@qd.l f0 f0Var, long j10, long j11) {
        int iG = f0Var.G();
        t0.f33964b.getClass();
        int i10 = iG == t0.f33966d ? 1 : 0;
        long jX = f0Var.x();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jX >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jX & 4294967295L));
        float f10 = i10;
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j11 >> 32)) * f10;
        float f11 = ((int) (j10 >> 32)) + fIntBitsToFloat3;
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (j11 & 4294967295L)) * f10;
        return (fIntBitsToFloat > f11) | (fIntBitsToFloat < (-fIntBitsToFloat3)) | (fIntBitsToFloat2 < (-fIntBitsToFloat4)) | (fIntBitsToFloat2 > ((int) (j10 & 4294967295L)) + fIntBitsToFloat4);
    }

    public static final long k(@qd.l f0 f0Var) {
        return n(f0Var, false);
    }

    @Deprecated(message = "Partial consumption has been deprecated. Use isConsumed instead", replaceWith = @ReplaceWith(expression = "isConsumed", imports = {}))
    public static final boolean l(@qd.l f0 f0Var) {
        return f0Var.J();
    }

    public static final long m(@qd.l f0 f0Var) {
        return n(f0Var, true);
    }

    private static final long n(f0 f0Var, boolean z10) {
        long jV = o0.g.v(f0Var.x(), f0Var.B());
        if (z10 || !f0Var.J()) {
            return jV;
        }
        o0.g.f114490b.getClass();
        return o0.g.f114491c;
    }

    static /* synthetic */ long o(f0 f0Var, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return n(f0Var, z10);
    }

    public static final boolean p(@qd.l f0 f0Var) {
        long jN = n(f0Var, false);
        o0.g.f114490b.getClass();
        return !o0.g.l(jN, o0.g.f114491c);
    }

    public static final boolean q(@qd.l f0 f0Var) {
        long jN = n(f0Var, true);
        o0.g.f114490b.getClass();
        return !o0.g.l(jN, o0.g.f114491c);
    }

    private static final int r(boolean z10) {
        return z10 ? 1 : 0;
    }
}