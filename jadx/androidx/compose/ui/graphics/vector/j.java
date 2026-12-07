package androidx.compose.ui.graphics.vector;

import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.graphics.c1;
import androidx.compose.ui.graphics.d4;
import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: PathParser.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0014\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0082\b¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\u0003J\u0015\u0010\f\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ?\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u000f0\u000ej\b\u0012\u0004\u0012\u00020\u000f`\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0018\b\u0002\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u000f0\u000ej\b\u0012\u0004\u0012\u00020\u000f`\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0015\u001a\u00020\u00002\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cR*\u0010\u0011\u001a\u0016\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000ej\n\u0012\u0004\u0012\u00020\u000f\u0018\u0001`\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u001dR\u0016\u0010 \u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u001f¨\u0006!"}, d2 = {"Landroidx/compose/ui/graphics/vector/j;", "", "<init>", "()V", "", "dataCount", "", "f", "(I)V", "b", "", "pathData", "c", "(Ljava/lang/String;)Landroidx/compose/ui/graphics/vector/j;", "Ljava/util/ArrayList;", "Landroidx/compose/ui/graphics/vector/h;", "Lkotlin/collections/ArrayList;", "nodes", "d", "(Ljava/lang/String;Ljava/util/ArrayList;)Ljava/util/ArrayList;", "", "a", "(Ljava/util/List;)Landroidx/compose/ui/graphics/vector/j;", "g", "()Ljava/util/List;", "Landroidx/compose/ui/graphics/d4;", "target", "h", "(Landroidx/compose/ui/graphics/d4;)Landroidx/compose/ui/graphics/d4;", "Ljava/util/ArrayList;", "", "[F", "nodeData", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nPathParser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PathParser.kt\nandroidx/compose/ui/graphics/vector/PathParser\n+ 2 FastFloatParser.kt\nandroidx/compose/ui/graphics/vector/FastFloatParserKt\n+ 3 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,573:1\n179#1,6:577\n41#2:574\n43#2:575\n23#3:576\n*S KotlinDebug\n*F\n+ 1 PathParser.kt\nandroidx/compose/ui/graphics/vector/PathParser\n*L\n153#1:577,6\n147#1:574\n148#1:575\n148#1:576\n*E\n"})
public final class j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f33266c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private ArrayList<h> f33267a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private float[] f33268b = new float[64];

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ArrayList e(j jVar, String str, ArrayList arrayList, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            arrayList = new ArrayList();
        }
        jVar.d(str, arrayList);
        return arrayList;
    }

    private final void f(int i10) {
        float[] fArr = this.f33268b;
        if (i10 >= fArr.length) {
            float[] fArr2 = new float[i10 * 2];
            this.f33268b = fArr2;
            ArraysKt.y0(fArr, fArr2, 0, 0, fArr.length);
        }
    }

    public static /* synthetic */ d4 i(j jVar, d4 d4Var, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            d4Var = c1.a();
        }
        return jVar.h(d4Var);
    }

    @qd.l
    public final j a(@qd.l List<? extends h> list) {
        ArrayList<h> arrayList = this.f33267a;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.f33267a = arrayList;
        }
        arrayList.addAll(list);
        return this;
    }

    public final void b() {
        ArrayList<h> arrayList = this.f33267a;
        if (arrayList != null) {
            arrayList.clear();
        }
    }

    @qd.l
    public final j c(@qd.l String str) {
        ArrayList<h> arrayList = this.f33267a;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.f33267a = arrayList;
        } else {
            arrayList.clear();
        }
        d(str, arrayList);
        return this;
    }

    @qd.l
    public final ArrayList<h> d(@qd.l String str, @qd.l ArrayList<h> arrayList) {
        int i10;
        char cCharAt;
        float fIntBitsToFloat;
        int length = str.length();
        int i11 = 0;
        while (i11 < length && Intrinsics.t(str.charAt(i11), 32) <= 0) {
            i11++;
        }
        while (length > i11 && Intrinsics.t(str.charAt(length - 1), 32) <= 0) {
            length--;
        }
        int i12 = 0;
        while (i11 < length) {
            while (true) {
                i10 = i11 + 1;
                cCharAt = str.charAt(i11);
                int i13 = cCharAt | StringUtil.SPACE;
                if ((i13 - 122) * (i13 - 97) <= 0 && i13 != 101) {
                    break;
                }
                if (i10 >= length) {
                    cCharAt = 0;
                    break;
                }
                i11 = i10;
            }
            if (cCharAt != 0) {
                int i14 = cCharAt | StringUtil.SPACE;
                if (i14 != 122) {
                    while (i10 < length && Intrinsics.t(str.charAt(i10), 32) <= 0) {
                        i10++;
                    }
                    boolean z10 = i14 == 97;
                    int i15 = 0;
                    do {
                        long jI = (!z10 || 3 > i15 || i15 >= 5) ? b.i(str, i10, length) : b.i(str, i10, Math.min(i10 + 1, length));
                        i10 = (int) (jI >>> 32);
                        fIntBitsToFloat = Float.intBitsToFloat((int) (jI & 4294967295L));
                        if (!Float.isNaN(fIntBitsToFloat)) {
                            float[] fArr = this.f33268b;
                            int i16 = i15 + 1;
                            fArr[i15] = fIntBitsToFloat;
                            if (i16 >= fArr.length) {
                                float[] fArr2 = new float[i16 * 2];
                                this.f33268b = fArr2;
                                ArraysKt.y0(fArr, fArr2, 0, 0, fArr.length);
                            }
                            i15 = i16;
                        }
                        while (i10 < length && (Intrinsics.t(str.charAt(i10), 32) <= 0 || str.charAt(i10) == ',')) {
                            i10++;
                        }
                        if (i10 >= length) {
                            break;
                        }
                    } while (!Float.isNaN(fIntBitsToFloat));
                    i12 = i15;
                }
                i.a(cCharAt, arrayList, this.f33268b, i12);
            }
            i11 = i10;
        }
        return arrayList;
    }

    @qd.l
    public final List<h> g() {
        ArrayList<h> arrayList = this.f33267a;
        return arrayList != null ? arrayList : EmptyList.f107855a;
    }

    @qd.l
    public final d4 h(@qd.l d4 d4Var) {
        ArrayList<h> arrayList = this.f33267a;
        if (arrayList == null) {
            return c1.a();
        }
        k.d(arrayList, d4Var);
        return d4Var;
    }
}