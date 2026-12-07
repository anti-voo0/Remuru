package kotlin;

import java.io.PrintStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.List;
import kotlin.internal.HidesMembers;
import kotlin.internal.InlineOnly;
import kotlin.internal.PlatformImplementationsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: Exceptions.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0005\u001a\u0014\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0087\b¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001c\u0010\u0006\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0087\b¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001c\u0010\n\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0087\b¢\u0006\u0004\b\n\u0010\u000b\u001a\u0013\u0010\r\u001a\u00020\f*\u00020\u0000H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a\u001b\u0010\u0010\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0010\u0010\u0011\"!\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012*\u00020\u00008F¢\u0006\f\u0012\u0004\b\u0016\u0010\u0003\u001a\u0004\b\u0014\u0010\u0015\"$\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00000\u0018*\u00020\u00008FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u001b\u0010\u0003\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, d2 = {"", "", "f", "(Ljava/lang/Throwable;)V", "Ljava/io/PrintWriter;", "writer", "h", "(Ljava/lang/Throwable;Ljava/io/PrintWriter;)V", "Ljava/io/PrintStream;", "stream", "g", "(Ljava/lang/Throwable;Ljava/io/PrintStream;)V", "", "i", "(Ljava/lang/Throwable;)Ljava/lang/String;", "exception", "a", "(Ljava/lang/Throwable;Ljava/lang/Throwable;)V", "", "Ljava/lang/StackTraceElement;", "b", "(Ljava/lang/Throwable;)[Ljava/lang/StackTraceElement;", "c", "stackTrace", "", "d", "(Ljava/lang/Throwable;)Ljava/util/List;", "e", "suppressedExceptions", "kotlin-stdlib"}, k = 5, mv = {2, 2, 0}, xi = 49, xs = "kotlin/ExceptionsKt")
public class c {
    @SinceKotlin(version = "1.1")
    @HidesMembers
    public static void a(@qd.l Throwable th, @qd.l Throwable exception) {
        Intrinsics.p(th, "<this>");
        Intrinsics.p(exception, "exception");
        if (th != exception) {
            PlatformImplementationsKt.f108073a.a(th, exception);
        }
    }

    @qd.l
    public static final StackTraceElement[] b(@qd.l Throwable th) {
        Intrinsics.p(th, "<this>");
        StackTraceElement[] stackTrace = th.getStackTrace();
        Intrinsics.m(stackTrace);
        return stackTrace;
    }

    public static /* synthetic */ void c(Throwable th) {
    }

    @qd.l
    public static List<Throwable> d(@qd.l Throwable th) {
        Intrinsics.p(th, "<this>");
        return PlatformImplementationsKt.f108073a.d(th);
    }

    @SinceKotlin(version = "1.4")
    public static /* synthetic */ void e(Throwable th) {
    }

    @InlineOnly
    private static final void f(Throwable th) {
        Intrinsics.p(th, "<this>");
        th.printStackTrace();
    }

    @InlineOnly
    private static final void g(Throwable th, PrintStream stream) {
        Intrinsics.p(th, "<this>");
        Intrinsics.p(stream, "stream");
        th.printStackTrace(stream);
    }

    @InlineOnly
    private static final void h(Throwable th, PrintWriter writer) {
        Intrinsics.p(th, "<this>");
        Intrinsics.p(writer, "writer");
        th.printStackTrace(writer);
    }

    @SinceKotlin(version = "1.4")
    @qd.l
    public static String i(@qd.l Throwable th) {
        Intrinsics.p(th, "<this>");
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th.printStackTrace(printWriter);
        printWriter.flush();
        String string = stringWriter.toString();
        Intrinsics.o(string, "toString(...)");
        return string;
    }
}