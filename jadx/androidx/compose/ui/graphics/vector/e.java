package androidx.compose.ui.graphics.vector;

import androidx.compose.runtime.l2;
import androidx.compose.ui.graphics.vector.d;
import androidx.compose.ui.graphics.x1;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ImageVector.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\u001a\u0095\u0001\u0010\u0016\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\u0017\u0010\u0015\u001a\u0013\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011¢\u0006\u0002\b\u0014H\u0086\b¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u008d\u0001\u0010#\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0018\u001a\u00020\u00052\b\b\u0002\u0010\u0019\u001a\u00020\u00052\b\b\u0002\u0010\u001a\u001a\u00020\u00052\b\b\u0002\u0010\u001b\u001a\u00020\u00052\b\b\u0002\u0010\u001c\u001a\u00020\u00052\b\b\u0002\u0010\u001d\u001a\u00020\u00052\b\b\u0002\u0010\u001e\u001a\u00020\u00052\u000e\b\u0002\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0017\u0010\"\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00130\u0011¢\u0006\u0002\b\u0014H\u0086\b¢\u0006\u0004\b#\u0010$\u001a1\u0010*\u001a\u00020)\"\u0004\b\u0000\u0010%*\u0012\u0012\u0004\u0012\u00028\u00000&j\b\u0012\u0004\u0012\u00028\u0000`'2\u0006\u0010(\u001a\u00028\u0000H\u0002¢\u0006\u0004\b*\u0010+\u001a)\u0010,\u001a\u00028\u0000\"\u0004\b\u0000\u0010%*\u0012\u0012\u0004\u0012\u00028\u00000&j\b\u0012\u0004\u0012\u00028\u0000`'H\u0002¢\u0006\u0004\b,\u0010-\u001a)\u0010.\u001a\u00028\u0000\"\u0004\b\u0000\u0010%*\u0012\u0012\u0004\u0012\u00028\u00000&j\b\u0012\u0004\u0012\u00028\u0000`'H\u0002¢\u0006\u0004\b.\u0010-¨\u0006/"}, d2 = {"Landroidx/compose/ui/graphics/vector/d$a;", "", "name", "Landroidx/compose/ui/graphics/x1;", "fill", "", "fillAlpha", "stroke", "strokeAlpha", "strokeLineWidth", "Landroidx/compose/ui/graphics/n5;", "strokeLineCap", "Landroidx/compose/ui/graphics/o5;", "strokeLineJoin", "strokeLineMiter", "Landroidx/compose/ui/graphics/f4;", "pathFillType", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/vector/f;", "", "Lkotlin/ExtensionFunctionType;", "pathBuilder", "f", "(Landroidx/compose/ui/graphics/vector/d$a;Ljava/lang/String;Landroidx/compose/ui/graphics/x1;FLandroidx/compose/ui/graphics/x1;FFIIFILkotlin/jvm/functions/Function1;)Landroidx/compose/ui/graphics/vector/d$a;", "rotate", "pivotX", "pivotY", "scaleX", "scaleY", "translationX", "translationY", "", "Landroidx/compose/ui/graphics/vector/h;", "clipPathData", "block", "d", "(Landroidx/compose/ui/graphics/vector/d$a;Ljava/lang/String;FFFFFFFLjava/util/List;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/graphics/vector/d$a;", "T", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "value", "", "j", "(Ljava/util/ArrayList;Ljava/lang/Object;)Z", "i", "(Ljava/util/ArrayList;)Ljava/lang/Object;", "h", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nImageVector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageVector.kt\nandroidx/compose/ui/graphics/vector/ImageVectorKt\n+ 2 Vector.kt\nandroidx/compose/ui/graphics/vector/VectorKt\n*L\n1#1,705:1\n73#2,4:706\n*S KotlinDebug\n*F\n+ 1 ImageVector.kt\nandroidx/compose/ui/graphics/vector/ImageVectorKt\n*L\n654#1:706,4\n*E\n"})
public final class e {
    public static final boolean c(ArrayList arrayList, Object obj) {
        return arrayList.add(obj);
    }

    @qd.l
    public static final d.a d(@qd.l d.a aVar, @qd.l String str, float f10, float f11, float f12, float f13, float f14, float f15, float f16, @qd.l List<? extends h> list, @qd.l Function1<? super d.a, Unit> function1) {
        aVar.a(str, f10, f11, f12, f13, f14, f15, f16, list);
        function1.invoke(aVar);
        aVar.g();
        return aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ d.a e(d.a aVar, String str, float f10, float f11, float f12, float f13, float f14, float f15, float f16, List list, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = "";
        }
        String str2 = str;
        if ((i10 & 2) != 0) {
            f10 = 0.0f;
        }
        aVar.a(str2, f10, (i10 & 4) != 0 ? 0.0f : f11, (i10 & 8) != 0 ? 0.0f : f12, (i10 & 16) != 0 ? 1.0f : f13, (i10 & 32) != 0 ? 1.0f : f14, (i10 & 64) != 0 ? 0.0f : f15, (i10 & 128) != 0 ? 0.0f : f16, (i10 & 256) != 0 ? s.h() : list);
        function1.invoke(aVar);
        aVar.g();
        return aVar;
    }

    @qd.l
    public static final d.a f(@qd.l d.a aVar, @qd.l String str, @qd.m x1 x1Var, float f10, @qd.m x1 x1Var2, float f11, float f12, int i10, int i11, float f13, int i12, @qd.l Function1<? super f, Unit> function1) {
        f fVar = new f();
        function1.invoke(fVar);
        d.a.d(aVar, fVar.f(), i12, str, x1Var, f10, x1Var2, f11, f12, i10, i11, f13, 0.0f, 0.0f, 0.0f, 14336, null);
        return aVar;
    }

    public static /* synthetic */ d.a g(d.a aVar, String str, x1 x1Var, float f10, x1 x1Var2, float f11, float f12, int i10, int i11, float f13, int i12, Function1 function1, int i13, Object obj) {
        String str2 = (i13 & 1) != 0 ? "" : str;
        x1 x1Var3 = (i13 & 2) != 0 ? null : x1Var;
        float f14 = (i13 & 4) != 0 ? 1.0f : f10;
        x1 x1Var4 = (i13 & 8) != 0 ? null : x1Var2;
        float f15 = (i13 & 16) != 0 ? 1.0f : f11;
        float f16 = (i13 & 32) != 0 ? 0.0f : f12;
        int iD = (i13 & 64) != 0 ? s.d() : i10;
        int iE = (i13 & 128) != 0 ? s.e() : i11;
        float f17 = (i13 & 256) != 0 ? 4.0f : f13;
        int iC = (i13 & 512) != 0 ? s.c() : i12;
        f fVar = new f();
        function1.invoke(fVar);
        d.a.d(aVar, fVar.f(), iC, str2, x1Var3, f14, x1Var4, f15, f16, iD, iE, f17, 0.0f, 0.0f, 0.0f, 14336, null);
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> T h(ArrayList<T> arrayList) {
        return (T) l2.a(arrayList, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> T i(ArrayList<T> arrayList) {
        return arrayList.remove(arrayList.size() - 1);
    }

    private static final <T> boolean j(ArrayList<T> arrayList, T t10) {
        return arrayList.add(t10);
    }
}