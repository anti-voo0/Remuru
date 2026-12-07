package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.jvm.JvmField;

/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\u001a\u0017\u0010\u0001\u001a\u0004\u0018\u00010\u0000*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0017\u0010\u0003\u001a\u0004\u0018\u00010\u0000*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0002\"\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006\"\u0014\u0010\t\u001a\u00020\u00048\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0006\"\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0006\"\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0006\"\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010\"\u0014\u0010\u0013\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010\"\u0014\u0010\u0014\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0001\u0010\u0010\"\u0014\u0010\u0015\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0006\"\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018\"\u0014\u0010\u001b\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018\"\u0014\u0010\u001d\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\u0010\"\u0014\u0010\u001f\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001e\u0010\u0010\"\u0014\u0010!\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b \u0010\u0010¨\u0006\""}, d2 = {"", "g", "(Ljava/lang/Object;)Ljava/lang/Object;", "h", "Lkotlinx/coroutines/internal/x0;", "a", "Lkotlinx/coroutines/internal/x0;", "COMPLETING_ALREADY", "b", "COMPLETING_WAITING_CHILDREN", "c", "COMPLETING_RETRY", "d", "TOO_LATE_TO_CANCEL", "", "e", "I", "RETRY", "f", "FALSE", "TRUE", "SEALED", "Lkotlinx/coroutines/p1;", "i", "Lkotlinx/coroutines/p1;", "EMPTY_NEW", "j", "EMPTY_ACTIVE", "k", "LIST_ON_COMPLETION_PERMISSION", "l", "LIST_CHILD_PERMISSION", "m", "LIST_CANCELLATION_PERMISSION", "kotlinx-coroutines-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class t2 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f110794e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f110795f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f110796g = 1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f110800k = 1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f110801l = 2;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f110802m = 4;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final kotlinx.coroutines.internal.x0 f110790a = new kotlinx.coroutines.internal.x0("COMPLETING_ALREADY");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final kotlinx.coroutines.internal.x0 f110791b = new kotlinx.coroutines.internal.x0("COMPLETING_WAITING_CHILDREN");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final kotlinx.coroutines.internal.x0 f110792c = new kotlinx.coroutines.internal.x0("COMPLETING_RETRY");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final kotlinx.coroutines.internal.x0 f110793d = new kotlinx.coroutines.internal.x0("TOO_LATE_TO_CANCEL");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private static final kotlinx.coroutines.internal.x0 f110797h = new kotlinx.coroutines.internal.x0("SEALED");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private static final p1 f110798i = new p1(false);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private static final p1 f110799j = new p1(true);

    @qd.m
    public static final Object g(@qd.m Object obj) {
        return obj instanceof f2 ? new g2((f2) obj) : obj;
    }

    @qd.m
    public static final Object h(@qd.m Object obj) {
        f2 f2Var;
        g2 g2Var = obj instanceof g2 ? (g2) obj : null;
        return (g2Var == null || (f2Var = g2Var.f110388a) == null) ? obj : f2Var;
    }
}