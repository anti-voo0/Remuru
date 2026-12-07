package androidx.paging;

import androidx.annotation.c1;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PagingLogger.kt */
/* JADX INFO: loaded from: classes3.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP})
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\u001a7\u0010\b\u001a\u00020\u00072\b\b\u0001\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0086\bø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\"\u0014\u0010\u000b\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\n\"\u0014\u0010\u000e\u001a\u00020\u00008\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\r\"\u0014\u0010\u0010\u001a\u00020\u00008\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\r\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0011"}, d2 = {"", "level", "", "tr", "Lkotlin/Function0;", "", "block", "", "a", "(ILjava/lang/Throwable;Lkotlin/jvm/functions/Function0;)V", "Ljava/lang/String;", "LOG_TAG", "b", "I", "VERBOSE", "c", "DEBUG", "paging-common"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class u3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final String f60779a = "Paging";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f60780b = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f60781c = 3;

    public static final void a(@androidx.annotation.g0(from = 2, to = 3) int i10, @qd.m Throwable th, @qd.l Function0<String> block) {
        Intrinsics.p(block, "block");
        t3 t3Var = t3.f60761a;
        if (t3Var.a(i10)) {
            t3Var.b(i10, block.invoke(), th);
        }
    }

    public static /* synthetic */ void b(int i10, Throwable th, Function0 block, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            th = null;
        }
        Intrinsics.p(block, "block");
        t3 t3Var = t3.f60761a;
        if (t3Var.a(i10)) {
            t3Var.b(i10, (String) block.invoke(), th);
        }
    }
}