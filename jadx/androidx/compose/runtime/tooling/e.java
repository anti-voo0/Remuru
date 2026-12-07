package androidx.compose.runtime.tooling;

import androidx.compose.runtime.t4;
import java.util.ArrayList;
import java.util.List;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ComposeStackTrace.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\u001a#\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\u000e\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a#\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\u000e\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u001f\u0010\f\u001a\u00020\u000b*\u00060\tj\u0002`\n2\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u001f\u0010\u000e\u001a\u00020\u000b*\u00060\tj\u0002`\n2\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u000e\u0010\r\u001a\u0019\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f*\u00020\u0002H\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001f\u0010\u0013\u001a\u00020\u000b*\u00060\tj\u0002`\n2\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0013\u0010\r\"\u0014\u0010\u0016\u001a\u00020\u00148\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0015\"\u0014\u0010\u0018\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0017¨\u0006\u0019"}, d2 = {"", "Lkotlin/Function0;", "Landroidx/compose/runtime/tooling/a;", "trace", "", "f", "(Ljava/lang/Throwable;Lkotlin/jvm/functions/Function0;)Z", "d", "(Ljava/lang/Throwable;Lkotlin/jvm/functions/Function0;)Ljava/lang/Throwable;", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "", "c", "(Ljava/lang/StringBuilder;Landroidx/compose/runtime/tooling/a;)V", "b", "", "Landroidx/compose/runtime/tooling/d;", "e", "(Landroidx/compose/runtime/tooling/a;)Ljava/util/List;", "a", "", "Ljava/lang/String;", "RuntimePackageHash", "Z", "IncludeDebugInfo", "runtime"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nComposeStackTrace.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComposeStackTrace.kt\nandroidx/compose/runtime/tooling/ComposeStackTraceKt\n+ 2 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,290:1\n114#2:291\n35#2,5:292\n115#2:297\n106#2:298\n35#2,5:299\n107#2:304\n35#2,3:305\n39#2:309\n35#2,5:310\n35#2,5:315\n1#3:308\n*S KotlinDebug\n*F\n+ 1 ComposeStackTrace.kt\nandroidx/compose/runtime/tooling/ComposeStackTraceKt\n*L\n127#1:291\n127#1:292,5\n127#1:297\n134#1:298\n134#1:299,5\n134#1:304\n168#1:305,3\n168#1:309\n233#1:310,5\n278#1:315,5\n*E\n"})
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final String f31386a = "9igjgp";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final boolean f31387b = false;

    public static final void a(@qd.l StringBuilder sb2, @qd.l a aVar) {
        List<d> listE = e(aVar);
        int size = listE.size();
        for (int i10 = 0; i10 < size; i10++) {
            d dVar = (d) ((ArrayList) listE).get(i10);
            sb2.append("\tat $$compose.m$");
            sb2.append(dVar.f());
            sb2.append("(SourceFile:1)");
            sb2.append('\n');
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003a A[PHI: r9
      0x003a: PHI (r9v1 java.lang.String) = (r9v0 java.lang.String), (r9v13 java.lang.String) binds: [B:7:0x0027, B:12:0x0033] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(@qd.l StringBuilder sb2, @qd.l a aVar) {
        String strF;
        String str;
        List listJ = CollectionsKt.j();
        List listC1 = CollectionsKt.c1(aVar.a());
        int size = listC1.size();
        String str2 = null;
        String str3 = null;
        for (int i10 = 0; i10 < size; i10++) {
            d dVar = (d) listC1.get(i10);
            h0 h0VarH = dVar.h();
            if (h0VarH != null) {
                String strA = h0VarH.a();
                if (strA != null) {
                    str2 = strA;
                    strF = h0VarH.f();
                    if (strF == null) {
                        str3 = strF;
                    } else if (str3 == null) {
                        str3 = "<unknown file>";
                    }
                    List<z> listB = h0VarH.b();
                    str = str2 + '(' + str3 + ':' + ((dVar.g() != null || dVar.g().intValue() >= listB.size()) ? "<unknown line>" : String.valueOf(listB.get(dVar.g().intValue()).b())) + ')';
                    if (!h0VarH.g()) {
                    }
                    if (Intrinsics.g(h0VarH.a(), "rememberCompositionContext") || !Intrinsics.g(h0VarH.c(), "9igjgp")) {
                        ((ListBuilder) listJ).add(str);
                    }
                } else {
                    strA = h0VarH.g() ? "<lambda>" : null;
                    if (strA == null) {
                        if (str2 == null) {
                            str2 = "<unknown function>";
                        }
                    }
                    strF = h0VarH.f();
                    if (strF == null) {
                    }
                    List<z> listB2 = h0VarH.b();
                    if (dVar.g() != null) {
                        str = str2 + '(' + str3 + ':' + ((dVar.g() != null || dVar.g().intValue() >= listB2.size()) ? "<unknown line>" : String.valueOf(listB2.get(dVar.g().intValue()).b())) + ')';
                        if (!h0VarH.g()) {
                        }
                        if (Intrinsics.g(h0VarH.a(), "rememberCompositionContext")) {
                            ((ListBuilder) listJ).add(str);
                        }
                    }
                }
            }
        }
        List listC12 = CollectionsKt.c1(CollectionsKt.b(listJ));
        int size2 = listC12.size();
        for (int i11 = 0; i11 < size2; i11++) {
            String str4 = (String) listC12.get(i11);
            sb2.append("\tat ");
            sb2.append(str4);
            sb2.append('\n');
        }
    }

    public static final void c(@qd.l StringBuilder sb2, @qd.l a aVar) {
        if (aVar.b()) {
            b(sb2, aVar);
        } else {
            a(sb2, aVar);
        }
    }

    @qd.l
    public static final Throwable d(@qd.l Throwable th, @qd.l Function0<a> function0) {
        f(th, function0);
        return th;
    }

    @qd.l
    public static final List<d> e(@qd.l a aVar) {
        int[] iArr = {201, 202, 204, 206, 207, 125, androidx.compose.runtime.j0.f30785c, t4.f31363a, 200};
        int size = aVar.a().size();
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        while (i10 < size) {
            int i11 = i10 + 1;
            d dVar = aVar.a().get(i10);
            if (!ArraysKt.z8(iArr, dVar.f())) {
                if (dVar.f() == 100) {
                    int i12 = i10 + 2;
                    if (i12 < size && aVar.a().get(i12).f() == 1000) {
                        break;
                    }
                    CollectionsKt.R0(arrayList);
                } else {
                    arrayList.add(dVar);
                }
            }
            i10 = i11;
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean f(@qd.l Throwable th, @qd.l Function0<a> function0) {
        DiagnosticComposeException diagnosticComposeException;
        a aVarInvoke;
        List<Throwable> listD = ExceptionsKt.d(th);
        int size = listD.size();
        boolean z10 = false;
        for (int i10 = 0; i10 < size; i10++) {
            if (listD.get(i10) instanceof DiagnosticComposeException) {
                return false;
            }
        }
        try {
            aVarInvoke = function0.invoke();
        } catch (Throwable th2) {
            diagnosticComposeException = th2;
        }
        if (aVarInvoke != null) {
            if (!aVarInvoke.b()) {
                if (!aVarInvoke.a().isEmpty()) {
                    z10 = true;
                    break;
                }
                z10 = true;
                break;
            }
            List<d> listA = aVarInvoke.a();
            int size2 = listA.size();
            for (int i11 = 0; i11 < size2; i11++) {
                if (listA.get(i11).h() != null) {
                    z10 = true;
                    break;
                }
            }
            if (diagnosticComposeException != null) {
                ExceptionsKt.a(th, diagnosticComposeException);
            }
            return z10;
        }
        if (z10) {
            Intrinsics.m(aVarInvoke);
            diagnosticComposeException = new DiagnosticComposeException(aVarInvoke);
        } else {
            diagnosticComposeException = null;
        }
        if (diagnosticComposeException != null) {
        }
        return z10;
    }
}