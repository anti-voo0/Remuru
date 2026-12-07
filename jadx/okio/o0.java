package okio;

import java.io.Closeable;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Okio.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u000f\u0010\b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\t\u001aC\u0010\u0010\u001a\u00028\u0001\"\u0010\b\u0000\u0010\f*\n\u0018\u00010\nj\u0004\u0018\u0001`\u000b\"\u0004\b\u0001\u0010\r*\u00028\u00002\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000eH\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0012"}, d2 = {"Lokio/c1;", "Lokio/n;", "c", "(Lokio/c1;)Lokio/n;", "Lokio/a1;", "Lokio/m;", "b", "(Lokio/a1;)Lokio/m;", "a", "()Lokio/a1;", "Ljava/io/Closeable;", "Lokio/Closeable;", "T", "R", "Lkotlin/Function1;", "block", "d", "(Ljava/io/Closeable;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "okio"}, k = 5, mv = {1, 9, 0}, xi = 48, xs = "okio/Okio")
final /* synthetic */ class o0 {
    @qd.l
    @JvmName(name = "blackhole")
    public static final a1 a() {
        return new k();
    }

    @qd.l
    public static final m b(@qd.l a1 a1Var) {
        Intrinsics.p(a1Var, "<this>");
        return new v0(a1Var);
    }

    @qd.l
    public static final n c(@qd.l c1 c1Var) {
        Intrinsics.p(c1Var, "<this>");
        return new w0(c1Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r3v4 */
    public static final <T extends Closeable, R> R d(T t10, @qd.l Function1<? super T, ? extends R> block) {
        Intrinsics.p(block, "block");
        R r10 = null;
        try {
            Object objInvoke = block.invoke(t10);
            if (t10 != null) {
                try {
                    t10.close();
                } catch (Throwable 
                /*  JADX ERROR: Method code generation error
                    java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getCodeVar()" because "ssaVar" is null
                    */
                /*
                    java.lang.String r0 = "block"
                    kotlin.jvm.internal.Intrinsics.p(r3, r0)
                    r0 = 0
                    java.lang.Object r3 = r3.invoke(r2)     // Catch: java.lang.Throwable -> L15
                    if (r2 == 0) goto L11
                    r2.close()     // Catch: java.lang.Throwable -> L10
                    goto L11
                L10:
                    r0 = move-exception
                L11:
                    r1 = r0
                    r0 = r3
                    r3 = r1
                    goto L20
                L15:
                    r3 = move-exception
                    if (r2 == 0) goto L20
                    r2.close()     // Catch: java.lang.Throwable -> L1c
                    goto L20
                L1c:
                    r2 = move-exception
                    kotlin.ExceptionsKt.a(r3, r2)
                L20:
                    if (r3 != 0) goto L23
                    return r0
                L23:
                    throw r3
                */
                throw new UnsupportedOperationException("Method not decompiled: okio.o0.d(java.io.Closeable, kotlin.jvm.functions.Function1):java.lang.Object");
            }
        }