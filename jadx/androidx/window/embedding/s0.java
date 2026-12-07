package androidx.window.embedding;

import android.app.Activity;
import android.os.Bundle;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: EmbeddingInterfaceCompat.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b`\u0018\u00002\u00020\u0001:\u0001>J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H'¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0011H'¢\u0006\u0004\b\u0017\u0010\u0018J#\u0010\u001d\u001a\u00020\u00052\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u0019H'¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0005H'¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010%\u001a\u00020!2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#H'¢\u0006\u0004\b%\u0010&J\u001f\u0010)\u001a\u00020!2\u0006\u0010\"\u001a\u00020!2\u0006\u0010(\u001a\u00020'H'¢\u0006\u0004\b)\u0010*J\u001d\u0010,\u001a\u00020\u00052\f\u0010+\u001a\b\u0012\u0004\u0012\u00020#0\u0002H'¢\u0006\u0004\b,\u0010\u0007J\u0017\u0010/\u001a\u00020\u00052\u0006\u0010.\u001a\u00020-H'¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u0005H'¢\u0006\u0004\b1\u0010 J\u001f\u00105\u001a\u00020\u00052\u0006\u00103\u001a\u0002022\u0006\u00104\u001a\u00020\u001bH'¢\u0006\u0004\b5\u00106J#\u00109\u001a\u00020\u00052\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u0002080\u0019H'¢\u0006\u0004\b9\u0010\u001eJ\u000f\u0010:\u001a\u00020\u0005H'¢\u0006\u0004\b:\u0010 J\u001f\u0010>\u001a\u00020\u00052\u0006\u0010<\u001a\u00020;2\u0006\u0010=\u001a\u000208H'¢\u0006\u0004\b>\u0010?J-\u0010E\u001a\u00020\u00052\u0006\u0010<\u001a\u00020;2\u0006\u0010A\u001a\u00020@2\f\u0010D\u001a\b\u0012\u0004\u0012\u00020C0BH'¢\u0006\u0004\bE\u0010FJ\u001d\u0010G\u001a\u00020\u00052\f\u0010D\u001a\b\u0012\u0004\u0012\u00020C0BH'¢\u0006\u0004\bG\u0010HJ%\u0010K\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\f\u0010J\u001a\b\u0012\u0004\u0012\u00020I0BH'¢\u0006\u0004\bK\u0010LJ\u001d\u0010M\u001a\u00020\u00052\f\u0010J\u001a\b\u0012\u0004\u0012\u00020I0BH'¢\u0006\u0004\bM\u0010Hø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006NÀ\u0006\u0001"}, d2 = {"Landroidx/window/embedding/s0;", "", "", "Landroidx/window/embedding/t0;", "rules", "", "h", "(Ljava/util/Set;)V", "Landroidx/window/embedding/s0$a;", "embeddingCallback", "t", "(Landroidx/window/embedding/s0$a;)V", "Landroid/app/Activity;", "activity", "", "m", "(Landroid/app/Activity;)Z", "", "taskId", "Landroidx/window/embedding/i4;", "splitPinRule", "q", "(ILandroidx/window/embedding/i4;)Z", "c", "(I)V", "Lkotlin/Function1;", "Landroidx/window/embedding/b4;", "Landroidx/window/embedding/z3;", "calculator", "f", "(Lkotlin/jvm/functions/Function1;)V", "p", "()V", "Landroid/os/Bundle;", "options", "Landroidx/window/embedding/h;", "activityStack", "j", "(Landroid/os/Bundle;Landroidx/window/embedding/h;)Landroid/os/Bundle;", "Landroidx/window/embedding/i1;", "overlayCreateParams", "n", "(Landroid/os/Bundle;Landroidx/window/embedding/i1;)Landroid/os/Bundle;", "activityStacks", "d", "Landroidx/window/embedding/r0;", "embeddingConfig", "l", "(Landroidx/window/embedding/r0;)V", "g", "Landroidx/window/embedding/f4;", "splitInfo", "splitAttributes", "i", "(Landroidx/window/embedding/f4;Landroidx/window/embedding/z3;)V", "Landroidx/window/embedding/z0;", "Landroidx/window/embedding/y0;", "b", "o", "", "overlayTag", "overlayAttributes", "a", "(Ljava/lang/String;Landroidx/window/embedding/y0;)V", "Ljava/util/concurrent/Executor;", "executor", "Landroidx/core/util/e;", "Landroidx/window/embedding/j1;", "overlayInfoCallback", "k", "(Ljava/lang/String;Ljava/util/concurrent/Executor;Landroidx/core/util/e;)V", "e", "(Landroidx/core/util/e;)V", "Landroidx/window/embedding/m;", "callback", "s", "(Landroid/app/Activity;Landroidx/core/util/e;)V", "r", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface s0 {

    /* JADX INFO: compiled from: EmbeddingInterfaceCompat.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\n\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0002H&¢\u0006\u0004\b\n\u0010\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Landroidx/window/embedding/s0$a;", "", "", "Landroidx/window/embedding/f4;", "splitInfo", "", "a", "(Ljava/util/List;)V", "Landroidx/window/embedding/h;", "activityStacks", "b", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface a {
        void a(@qd.l List<f4> list);

        void b(@qd.l List<h> list);
    }

    @androidx.window.c(version = 8)
    void a(@qd.l String str, @qd.l y0 y0Var);

    @androidx.window.c(version = 8)
    void b(@qd.l Function1<? super z0, y0> function1);

    @androidx.window.c(version = 5)
    void c(int i10);

    @androidx.window.c(version = 5)
    void d(@qd.l Set<h> set);

    @androidx.window.c(version = 8)
    void e(@qd.l androidx.core.util.e<j1> eVar);

    @androidx.window.c(version = 2)
    void f(@qd.l Function1<? super b4, z3> function1);

    @androidx.window.c(version = 3)
    void g();

    void h(@qd.l Set<? extends t0> set);

    @androidx.window.c(version = 3)
    void i(@qd.l f4 f4Var, @qd.l z3 z3Var);

    @androidx.window.c(version = 5)
    @qd.l
    Bundle j(@qd.l Bundle bundle, @qd.l h hVar);

    @androidx.window.c(version = 8)
    void k(@qd.l String str, @qd.l Executor executor, @qd.l androidx.core.util.e<j1> eVar);

    @androidx.window.c(version = 5)
    void l(@qd.l r0 r0Var);

    boolean m(@qd.l Activity activity);

    @androidx.window.c(version = 8)
    @qd.l
    Bundle n(@qd.l Bundle bundle, @qd.l i1 i1Var);

    @androidx.window.c(version = 8)
    void o();

    @androidx.window.c(version = 2)
    void p();

    @androidx.window.c(version = 5)
    boolean q(int i10, @qd.l i4 i4Var);

    @androidx.window.c(version = 6)
    void r(@qd.l androidx.core.util.e<m> eVar);

    @androidx.window.c(version = 6)
    void s(@qd.l Activity activity, @qd.l androidx.core.util.e<m> eVar);

    void t(@qd.l a aVar);
}