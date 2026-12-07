package androidx.work.impl.workers;

import androidx.compose.foundation.layout.bc;
import androidx.work.d0;
import androidx.work.impl.model.f0;
import androidx.work.impl.model.m;
import androidx.work.impl.model.r;
import androidx.work.impl.model.x;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import qd.l;

/* JADX INFO: compiled from: DiagnosticsWorker.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\u001a5\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a1\u0010\u0011\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0010\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\u0012\"\u0014\u0010\u0015\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Landroidx/work/impl/model/r;", "workNameDao", "Landroidx/work/impl/model/f0;", "workTagDao", "Landroidx/work/impl/model/m;", "systemIdInfoDao", "", "Landroidx/work/impl/model/x;", "workSpecs", "", "d", "(Landroidx/work/impl/model/r;Landroidx/work/impl/model/f0;Landroidx/work/impl/model/m;Ljava/util/List;)Ljava/lang/String;", "workSpec", "name", "", "systemId", "tags", "c", "(Landroidx/work/impl/model/x;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Ljava/lang/String;", "a", "Ljava/lang/String;", "TAG", "work-runtime_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDiagnosticsWorker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DiagnosticsWorker.kt\nandroidx/work/impl/workers/DiagnosticsWorkerKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,86:1\n1855#2,2:87\n*S KotlinDebug\n*F\n+ 1 DiagnosticsWorker.kt\nandroidx/work/impl/workers/DiagnosticsWorkerKt\n*L\n75#1:87,2\n*E\n"})
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private static final String f65900a;

    static {
        String strI = d0.i("DiagnosticsWrkr");
        Intrinsics.o(strI, "tagWithPrefix(\"DiagnosticsWrkr\")");
        f65900a = strI;
    }

    private static final String c(x xVar, String str, Integer num, String str2) {
        StringBuilder sb2 = new StringBuilder("\n");
        sb2.append(xVar.f65617a);
        sb2.append("\t ");
        sb2.append(xVar.f65619c);
        sb2.append("\t ");
        sb2.append(num);
        sb2.append("\t ");
        sb2.append(xVar.f65618b.name());
        sb2.append("\t ");
        sb2.append(str);
        sb2.append("\t ");
        return bc.a(sb2, str2, '\t');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String d(r rVar, f0 f0Var, m mVar, List<x> list) {
        StringBuilder sb2 = new StringBuilder("\n Id \t Class Name\t Job Id\t State\t Unique Name\t Tags\t");
        for (x xVar : list) {
            androidx.work.impl.model.l lVarE = mVar.e(androidx.work.impl.model.d0.a(xVar));
            sb2.append(c(xVar, CollectionsKt.r3(rVar.b(xVar.f65617a), ",", null, null, 0, null, null, 62, null), lVarE != null ? Integer.valueOf(lVarE.f65591c) : null, CollectionsKt.r3(f0Var.d(xVar.f65617a), ",", null, null, 0, null, null, 62, null)));
        }
        String string = sb2.toString();
        Intrinsics.o(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}