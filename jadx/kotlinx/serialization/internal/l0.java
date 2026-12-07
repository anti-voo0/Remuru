package kotlinx.serialization.internal;

import java.lang.annotation.Annotation;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Enums.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001b\n\u0002\b\b\u001a;\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001aa\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00042\u0014\u0010\u000b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00040\u0004H\u0001¢\u0006\u0004\b\f\u0010\r\u001aq\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00042\u0014\u0010\u000e\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00040\u00042\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0004H\u0001¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"", "T", "", "serialName", "", "values", "Lkotlinx/serialization/j;", "c", "(Ljava/lang/String;[Ljava/lang/Enum;)Lkotlinx/serialization/j;", "names", "", "annotations", "b", "(Ljava/lang/String;[Ljava/lang/Enum;[Ljava/lang/String;[[Ljava/lang/annotation/Annotation;)Lkotlinx/serialization/j;", "entryAnnotations", "classAnnotations", "a", "(Ljava/lang/String;[Ljava/lang/Enum;[Ljava/lang/String;[[Ljava/lang/annotation/Annotation;[Ljava/lang/annotation/Annotation;)Lkotlinx/serialization/j;", "kotlinx-serialization-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEnums.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Enums.kt\nkotlinx/serialization/internal/EnumsKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,148:1\n13474#2,2:149\n13409#2,2:151\n13476#2:153\n13409#2,2:154\n13474#2,2:156\n13409#2,2:158\n13476#2:160\n*S KotlinDebug\n*F\n+ 1 Enums.kt\nkotlinx/serialization/internal/EnumsKt\n*L\n68#1:149,2\n71#1:151,2\n68#1:153\n88#1:154,2\n91#1:156,2\n94#1:158,2\n91#1:160\n*E\n"})
public final class l0 {
    @qd.l
    @PublishedApi
    public static final <T extends Enum<T>> kotlinx.serialization.j<T> a(@qd.l String serialName, @qd.l T[] values, @qd.l String[] names, @qd.l Annotation[][] entryAnnotations, @qd.m Annotation[] annotationArr) {
        Intrinsics.p(serialName, "serialName");
        Intrinsics.p(values, "values");
        Intrinsics.p(names, "names");
        Intrinsics.p(entryAnnotations, "entryAnnotations");
        i0 i0Var = new i0(serialName, values.length);
        if (annotationArr != null) {
            for (Annotation annotation : annotationArr) {
                i0Var.w(annotation);
            }
        }
        int length = values.length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            T t10 = values[i10];
            int i12 = i11 + 1;
            String strName = (String) ArraysKt.hf(names, i11);
            if (strName == null) {
                strName = t10.name();
            }
            l2.p(i0Var, strName, false, 2, null);
            Annotation[] annotationArr2 = (Annotation[]) ArraysKt.hf(entryAnnotations, i11);
            if (annotationArr2 != null) {
                for (Annotation annotation2 : annotationArr2) {
                    i0Var.v(annotation2);
                }
            }
            i10++;
            i11 = i12;
        }
        return new k0(serialName, values, i0Var);
    }

    @qd.l
    @PublishedApi
    public static final <T extends Enum<T>> kotlinx.serialization.j<T> b(@qd.l String serialName, @qd.l T[] values, @qd.l String[] names, @qd.l Annotation[][] annotations) {
        Intrinsics.p(serialName, "serialName");
        Intrinsics.p(values, "values");
        Intrinsics.p(names, "names");
        Intrinsics.p(annotations, "annotations");
        i0 i0Var = new i0(serialName, values.length);
        int length = values.length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            T t10 = values[i10];
            int i12 = i11 + 1;
            String strName = (String) ArraysKt.hf(names, i11);
            if (strName == null) {
                strName = t10.name();
            }
            l2.p(i0Var, strName, false, 2, null);
            Annotation[] annotationArr = (Annotation[]) ArraysKt.hf(annotations, i11);
            if (annotationArr != null) {
                for (Annotation annotation : annotationArr) {
                    i0Var.v(annotation);
                }
            }
            i10++;
            i11 = i12;
        }
        return new k0(serialName, values, i0Var);
    }

    @qd.l
    @PublishedApi
    public static final <T extends Enum<T>> kotlinx.serialization.j<T> c(@qd.l String serialName, @qd.l T[] values) {
        Intrinsics.p(serialName, "serialName");
        Intrinsics.p(values, "values");
        return new k0(serialName, values);
    }
}