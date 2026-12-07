package androidx.compose.runtime.tooling;

import androidx.compose.material3.ob;
import androidx.compose.runtime.internal.y0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DiagnosticComposeException.jvmAndAndroid.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0001\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006JB\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00010\f\"\u0004\b\u0000\u0010\u0007\"\u0006\b\u0001\u0010\b\u0018\u0001*\b\u0012\u0004\u0012\u00028\u00000\t2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\nH\u0082\b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0012R\u0016\u0010\u0016\u001a\u0004\u0018\u00010\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Landroidx/compose/runtime/tooling/DiagnosticComposeException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "Landroidx/compose/runtime/tooling/a;", "trace", "<init>", "(Landroidx/compose/runtime/tooling/a;)V", "T", "R", "", "Lkotlin/Function1;", "map", "", "a", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)[Ljava/lang/Object;", "", "fillInStackTrace", "()Ljava/lang/Throwable;", "Landroidx/compose/runtime/tooling/a;", "", "getMessage", "()Ljava/lang/String;", "message", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nDiagnosticComposeException.jvmAndAndroid.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DiagnosticComposeException.jvmAndAndroid.kt\nandroidx/compose/runtime/tooling/DiagnosticComposeException\n*L\n1#1,54:1\n52#1:55\n*S KotlinDebug\n*F\n+ 1 DiagnosticComposeException.jvmAndAndroid.kt\nandroidx/compose/runtime/tooling/DiagnosticComposeException\n*L\n29#1:55\n*E\n"})
public final class DiagnosticComposeException extends RuntimeException {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f31367b = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final a f31368a;

    public DiagnosticComposeException(@qd.l a aVar) {
        this.f31368a = aVar;
        if (aVar.b()) {
            return;
        }
        ArrayList arrayList = (ArrayList) e.e(aVar);
        int size = arrayList.size();
        StackTraceElement[] stackTraceElementArr = new StackTraceElement[size];
        for (int i10 = 0; i10 < size; i10++) {
            stackTraceElementArr[i10] = new StackTraceElement("$$compose", "m$" + ((d) arrayList.get(i10)).f(), "SourceFile", 1);
        }
        setStackTrace(stackTraceElementArr);
    }

    private final <T, R> R[] a(List<? extends T> list, Function1<? super T, ? extends R> function1) {
        list.size();
        Intrinsics.P();
        throw null;
    }

    @Override // java.lang.Throwable
    @qd.l
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override // java.lang.Throwable
    @qd.m
    public String getMessage() {
        if (!this.f31368a.b()) {
            return "Composition stack when thrown:";
        }
        StringBuilder sbA = ob.a("Composition stack when thrown:\n");
        e.b(sbA, this.f31368a);
        return sbA.toString();
    }
}