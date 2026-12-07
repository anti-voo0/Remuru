package androidx.constraintlayout.compose;

import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: ConstraintLayout.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JP\u0010\f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u000429\u0010\u000b\u001a5\u0012\u0004\u0012\u00020\u0004\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0007j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004`\b\u0012\u0004\u0012\u00020\t0\u0006¢\u0006\u0002\b\n¢\u0006\u0004\b\f\u0010\rR¥\u0001\u0010\u0013\u001a\u0084\u0001\u0012\u0004\u0012\u00020\u0004\u00127\u00125\u0012\u0004\u0012\u00020\u0004\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0007j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004`\b\u0012\u0004\u0012\u00020\t0\u0006¢\u0006\u0002\b\n0\u0007jA\u0012\u0004\u0012\u00020\u0004\u00127\u00125\u0012\u0004\u0012\u00020\u0004\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0007j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004`\b\u0012\u0004\u0012\u00020\t0\u0006¢\u0006\u0002\b\n`\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Landroidx/constraintlayout/compose/k0;", "", "<init>", "()V", "", "name", "Lkotlin/Function2;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "", "Landroidx/compose/runtime/q;", "function", "a", "(Ljava/lang/String;Lkotlin/jvm/functions/Function4;)V", "b", "Ljava/util/HashMap;", "()Ljava/util/HashMap;", "c", "(Ljava/util/HashMap;)V", "map", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final k0 f38105a = new k0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static HashMap<String, Function4<String, HashMap<String, String>, androidx.compose.runtime.h0, Integer, Unit>> f38106b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f38107c = 8;

    private k0() {
    }

    @androidx.compose.runtime.r(scheme = "[0[0]]")
    public final void a(@qd.l String str, @qd.l Function4<? super String, ? super HashMap<String, String>, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function4) {
        f38106b.put(str, function4);
    }

    @qd.l
    public final HashMap<String, Function4<String, HashMap<String, String>, androidx.compose.runtime.h0, Integer, Unit>> b() {
        return f38106b;
    }

    public final void c(@qd.l HashMap<String, Function4<String, HashMap<String, String>, androidx.compose.runtime.h0, Integer, Unit>> map) {
        f38106b = map;
    }
}