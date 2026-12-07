package androidx.compose.ui.graphics;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Vertices.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\r\n\u0002\u0010\u0017\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0004\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0004¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u000f\u001a\u00020\u000e2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\u00020\u00122\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001c\u0010\u001aR\u0017\u0010\t\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u001fR\u0017\u0010\u000b\u001a\u00020 8\u0006¢\u0006\f\n\u0004\b\u0019\u0010!\u001a\u0004\b\u001d\u0010\"¨\u0006#"}, d2 = {"Landroidx/compose/ui/graphics/w5;", "", "Landroidx/compose/ui/graphics/v5;", "vertexMode", "", "Lo0/g;", "positions", "textureCoordinates", "Landroidx/compose/ui/graphics/h2;", "colors", "", "indices", "<init>", "(ILjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "a", "(Ljava/util/List;)[I", "points", "", "b", "(Ljava/util/List;)[F", "I", "g", "()I", "[F", "e", "()[F", "c", "f", "d", "[I", "()[I", "", "[S", "()[S", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nVertices.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Vertices.kt\nandroidx/compose/ui/graphics/Vertices\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,68:1\n103#2:69\n35#2,5:70\n104#2:75\n65#3:76\n69#3:79\n60#4:77\n70#4:80\n23#5:78\n23#5:81\n*S KotlinDebug\n*F\n+ 1 Vertices.kt\nandroidx/compose/ui/graphics/Vertices\n*L\n41#1:69\n41#1:70,5\n41#1:75\n61#1:76\n63#1:79\n61#1:77\n63#1:80\n61#1:78\n63#1:81\n*E\n"})
public final class w5 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f33453f = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f33454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final float[] f33455b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final float[] f33456c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final int[] f33457d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final short[] f33458e;

    public /* synthetic */ w5(int i10, List list, List list2, List list3, List list4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, list, list2, list3, list4);
    }

    private final int[] a(List<h2> list) {
        int size = list.size();
        int[] iArr = new int[size];
        for (int i10 = 0; i10 < size; i10++) {
            iArr[i10] = j2.t(list.get(i10).M());
        }
        return iArr;
    }

    private final float[] b(List<o0.g> list) {
        int size = list.size() * 2;
        float[] fArr = new float[size];
        for (int i10 = 0; i10 < size; i10++) {
            long jB = list.get(i10 / 2).B();
            fArr[i10] = i10 % 2 == 0 ? Float.intBitsToFloat((int) (jB >> 32)) : Float.intBitsToFloat((int) (jB & 4294967295L));
        }
        return fArr;
    }

    @qd.l
    public final int[] c() {
        return this.f33457d;
    }

    @qd.l
    public final short[] d() {
        return this.f33458e;
    }

    @qd.l
    public final float[] e() {
        return this.f33455b;
    }

    @qd.l
    public final float[] f() {
        return this.f33456c;
    }

    public final int g() {
        return this.f33454a;
    }

    private w5(int i10, List<o0.g> list, List<o0.g> list2, List<h2> list3, List<Integer> list4) {
        this.f33454a = i10;
        if (list2.size() != list.size()) {
            o3.b("positions and textureCoordinates lengths must match.");
        }
        if (list3.size() != list.size()) {
            o3.b("positions and colors lengths must match.");
        }
        int size = list4.size();
        for (int i11 = 0; i11 < size; i11++) {
            int iIntValue = list4.get(i11).intValue();
            if (iIntValue < 0 || iIntValue >= list.size()) {
                o3.b("indices values must be valid indices in the positions list.");
                break;
            }
        }
        this.f33455b = b(list);
        this.f33456c = b(list2);
        this.f33457d = a(list3);
        int size2 = list4.size();
        short[] sArr = new short[size2];
        for (int i12 = 0; i12 < size2; i12++) {
            sArr[i12] = (short) list4.get(i12).intValue();
        }
        this.f33458e = sArr;
    }
}