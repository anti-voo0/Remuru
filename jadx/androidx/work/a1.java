package androidx.work;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.content.Context;
import com.google.common.util.concurrent.t1;
import java.util.List;
import java.util.UUID;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u0000 \u00172\u00020\u0001:\u0002\u0017\u0019B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\tH&¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0011\u001a\u00020\u000e2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\r0\tH&¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\r¢\u0006\u0004\b\u0017\u0010\u0018J-\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\r0\tH&¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ-\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\r0\tH&¢\u0006\u0004\b\u001d\u0010\u001eJ'\u0010\"\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u0005\u001a\u00020!H&¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020\u00062\u0006\u0010%\u001a\u00020$H&¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u0013H&¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b+\u0010*J\u000f\u0010,\u001a\u00020\u0006H&¢\u0006\u0004\b,\u0010-J\u0017\u0010/\u001a\u00020.2\u0006\u0010%\u001a\u00020$H&¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u0006H&¢\u0006\u0004\b1\u0010-J\u0015\u00104\u001a\b\u0012\u0004\u0012\u00020302H&¢\u0006\u0004\b4\u00105J\u0015\u00107\u001a\b\u0012\u0004\u0012\u00020306H&¢\u0006\u0004\b7\u00108J\u001f\u0010:\u001a\n\u0012\u0006\u0012\u0004\u0018\u000109022\u0006\u0010%\u001a\u00020$H&¢\u0006\u0004\b:\u0010;J\u001f\u0010=\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001090<2\u0006\u0010%\u001a\u00020$H&¢\u0006\u0004\b=\u0010>J\u001f\u0010?\u001a\n\u0012\u0006\u0012\u0004\u0018\u000109062\u0006\u0010%\u001a\u00020$H&¢\u0006\u0004\b?\u0010@J#\u0010A\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002090\t022\u0006\u0010(\u001a\u00020\u0013H&¢\u0006\u0004\bA\u0010BJ#\u0010C\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002090\t0<2\u0006\u0010(\u001a\u00020\u0013H&¢\u0006\u0004\bC\u0010DJ#\u0010E\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002090\t062\u0006\u0010(\u001a\u00020\u0013H&¢\u0006\u0004\bE\u0010FJ#\u0010G\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002090\t022\u0006\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\bG\u0010BJ#\u0010H\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002090\t0<2\u0006\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\bH\u0010DJ#\u0010I\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002090\t062\u0006\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\bI\u0010FJ#\u0010L\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002090\t022\u0006\u0010K\u001a\u00020JH&¢\u0006\u0004\bL\u0010MJ#\u0010N\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002090\t0<2\u0006\u0010K\u001a\u00020JH&¢\u0006\u0004\bN\u0010OJ#\u0010P\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002090\t062\u0006\u0010K\u001a\u00020JH&¢\u0006\u0004\bP\u0010QJ\u001d\u0010S\u001a\b\u0012\u0004\u0012\u00020R062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\bS\u0010TR\u0014\u0010X\u001a\u00020U8&X¦\u0004¢\u0006\u0006\u001a\u0004\bV\u0010W¨\u0006Y"}, d2 = {"Landroidx/work/a1;", "", "<init>", "()V", "Landroidx/work/c1;", "request", "Landroidx/work/j0;", "j", "(Landroidx/work/c1;)Landroidx/work/j0;", "", "requests", "k", "(Ljava/util/List;)Landroidx/work/j0;", "Landroidx/work/h0;", "Landroidx/work/y0;", "c", "(Landroidx/work/h0;)Landroidx/work/y0;", "d", "(Ljava/util/List;)Landroidx/work/y0;", "", "uniqueWorkName", "Landroidx/work/o;", "existingWorkPolicy", "a", "(Ljava/lang/String;Landroidx/work/o;Landroidx/work/h0;)Landroidx/work/y0;", "b", "(Ljava/lang/String;Landroidx/work/o;Ljava/util/List;)Landroidx/work/y0;", "m", "(Ljava/lang/String;Landroidx/work/o;Landroidx/work/h0;)Landroidx/work/j0;", "n", "(Ljava/lang/String;Landroidx/work/o;Ljava/util/List;)Landroidx/work/j0;", "Landroidx/work/n;", "existingPeriodicWorkPolicy", "Landroidx/work/p0;", "l", "(Ljava/lang/String;Landroidx/work/n;Landroidx/work/p0;)Landroidx/work/j0;", "Ljava/util/UUID;", "id", "h", "(Ljava/util/UUID;)Landroidx/work/j0;", "tag", "f", "(Ljava/lang/String;)Landroidx/work/j0;", "g", "e", "()Landroidx/work/j0;", "Landroid/app/PendingIntent;", "i", "(Ljava/util/UUID;)Landroid/app/PendingIntent;", "H", "Landroidx/lifecycle/v0;", "", "s", "()Landroidx/lifecycle/v0;", "Lcom/google/common/util/concurrent/t1;", "r", "()Lcom/google/common/util/concurrent/t1;", "Landroidx/work/z0;", "v", "(Ljava/util/UUID;)Landroidx/lifecycle/v0;", "Lkotlinx/coroutines/flow/i;", "u", "(Ljava/util/UUID;)Lkotlinx/coroutines/flow/i;", "t", "(Ljava/util/UUID;)Lcom/google/common/util/concurrent/t1;", "z", "(Ljava/lang/String;)Landroidx/lifecycle/v0;", "y", "(Ljava/lang/String;)Lkotlinx/coroutines/flow/i;", "x", "(Ljava/lang/String;)Lcom/google/common/util/concurrent/t1;", "D", "C", "B", "Landroidx/work/b1;", "workQuery", "E", "(Landroidx/work/b1;)Landroidx/lifecycle/v0;", "A", "(Landroidx/work/b1;)Lkotlinx/coroutines/flow/i;", "w", "(Landroidx/work/b1;)Lcom/google/common/util/concurrent/t1;", "Landroidx/work/a1$b;", "I", "(Landroidx/work/c1;)Lcom/google/common/util/concurrent/t1;", "Landroidx/work/c;", "o", "()Landroidx/work/c;", "configuration", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SuppressLint({"AddedAbstractMethod"})
public abstract class a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final a f64895a = new a();

    /* JADX INFO: compiled from: WorkManager.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0017¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0017¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0017¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Landroidx/work/a1$a;", "", "<init>", "()V", "Landroidx/work/a1;", "a", "()Landroidx/work/a1;", "Landroid/content/Context;", "context", "b", "(Landroid/content/Context;)Landroidx/work/a1;", "Landroidx/work/c;", "configuration", "", "c", "(Landroid/content/Context;Landroidx/work/c;)V", "", "d", "()Z", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @Deprecated(message = "Use the overload receiving Context", replaceWith = @ReplaceWith(expression = "WorkManager.getContext(context)", imports = {}))
        @JvmStatic
        @qd.l
        public a1 a() {
            androidx.work.impl.c1 c1VarN = androidx.work.impl.c1.N();
            if (c1VarN != null) {
                return c1VarN;
            }
            throw new IllegalStateException("WorkManager is not initialized properly.  The most likely cause is that you disabled WorkManagerInitializer in your manifest but forgot to call WorkManager#initialize in your Application#onCreate or a ContentProvider.");
        }

        @JvmStatic
        @qd.l
        public a1 b(@qd.l Context context) {
            Intrinsics.p(context, "context");
            androidx.work.impl.c1 c1VarO = androidx.work.impl.c1.O(context);
            Intrinsics.o(c1VarO, "getInstance(context)");
            return c1VarO;
        }

        @JvmStatic
        public void c(@qd.l Context context, @qd.l c configuration) {
            Intrinsics.p(context, "context");
            Intrinsics.p(configuration, "configuration");
            androidx.work.impl.c1.F(context, configuration);
        }

        @JvmStatic
        public boolean d() {
            return androidx.work.impl.c1.G();
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: WorkManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Landroidx/work/a1$b;", "", "<init>", "(Ljava/lang/String;I)V", "NOT_APPLIED", "APPLIED_IMMEDIATELY", "APPLIED_FOR_NEXT_RUN", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public enum b {
        NOT_APPLIED,
        APPLIED_IMMEDIATELY,
        APPLIED_FOR_NEXT_RUN
    }

    @JvmStatic
    public static void F(@qd.l Context context, @qd.l c cVar) {
        f64895a.c(context, cVar);
    }

    @JvmStatic
    public static boolean G() {
        f64895a.getClass();
        return androidx.work.impl.c1.G();
    }

    @Deprecated(message = "Use the overload receiving Context", replaceWith = @ReplaceWith(expression = "WorkManager.getContext(context)", imports = {}))
    @JvmStatic
    @qd.l
    public static a1 p() {
        return f64895a.a();
    }

    @JvmStatic
    @qd.l
    public static a1 q(@qd.l Context context) {
        return f64895a.b(context);
    }

    @qd.l
    public abstract kotlinx.coroutines.flow.i<List<z0>> A(@qd.l b1 b1Var);

    @qd.l
    public abstract t1<List<z0>> B(@qd.l String str);

    @qd.l
    public abstract kotlinx.coroutines.flow.i<List<z0>> C(@qd.l String str);

    @qd.l
    public abstract androidx.lifecycle.v0<List<z0>> D(@qd.l String str);

    @qd.l
    public abstract androidx.lifecycle.v0<List<z0>> E(@qd.l b1 b1Var);

    @qd.l
    public abstract j0 H();

    @qd.l
    public abstract t1<b> I(@qd.l c1 c1Var);

    @qd.l
    public final y0 a(@qd.l String uniqueWorkName, @qd.l o existingWorkPolicy, @qd.l h0 request) {
        Intrinsics.p(uniqueWorkName, "uniqueWorkName");
        Intrinsics.p(existingWorkPolicy, "existingWorkPolicy");
        Intrinsics.p(request, "request");
        return b(uniqueWorkName, existingWorkPolicy, CollectionsKt.l(request));
    }

    @qd.l
    public abstract y0 b(@qd.l String str, @qd.l o oVar, @qd.l List<h0> list);

    @qd.l
    public final y0 c(@qd.l h0 request) {
        Intrinsics.p(request, "request");
        return d(CollectionsKt.l(request));
    }

    @qd.l
    public abstract y0 d(@qd.l List<h0> list);

    @qd.l
    public abstract j0 e();

    @qd.l
    public abstract j0 f(@qd.l String str);

    @qd.l
    public abstract j0 g(@qd.l String str);

    @qd.l
    public abstract j0 h(@qd.l UUID uuid);

    @qd.l
    public abstract PendingIntent i(@qd.l UUID uuid);

    @qd.l
    public final j0 j(@qd.l c1 request) {
        Intrinsics.p(request, "request");
        return k(CollectionsKt.l(request));
    }

    @qd.l
    public abstract j0 k(@qd.l List<? extends c1> list);

    @qd.l
    public abstract j0 l(@qd.l String str, @qd.l n nVar, @qd.l p0 p0Var);

    @qd.l
    public j0 m(@qd.l String uniqueWorkName, @qd.l o existingWorkPolicy, @qd.l h0 request) {
        Intrinsics.p(uniqueWorkName, "uniqueWorkName");
        Intrinsics.p(existingWorkPolicy, "existingWorkPolicy");
        Intrinsics.p(request, "request");
        return n(uniqueWorkName, existingWorkPolicy, CollectionsKt.l(request));
    }

    @qd.l
    public abstract j0 n(@qd.l String str, @qd.l o oVar, @qd.l List<h0> list);

    @qd.l
    public abstract c o();

    @qd.l
    public abstract t1<Long> r();

    @qd.l
    public abstract androidx.lifecycle.v0<Long> s();

    @qd.l
    public abstract t1<z0> t(@qd.l UUID uuid);

    @qd.l
    public abstract kotlinx.coroutines.flow.i<z0> u(@qd.l UUID uuid);

    @qd.l
    public abstract androidx.lifecycle.v0<z0> v(@qd.l UUID uuid);

    @qd.l
    public abstract t1<List<z0>> w(@qd.l b1 b1Var);

    @qd.l
    public abstract t1<List<z0>> x(@qd.l String str);

    @qd.l
    public abstract kotlinx.coroutines.flow.i<List<z0>> y(@qd.l String str);

    @qd.l
    public abstract androidx.lifecycle.v0<List<z0>> z(@qd.l String str);
}