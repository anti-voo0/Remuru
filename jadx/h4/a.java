package h4;

import android.content.Context;
import androidx.annotation.c1;
import androidx.core.util.e;
import androidx.window.c;
import androidx.window.layout.m;
import androidx.window.layout.v;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import qd.l;

/* JADX INFO: compiled from: WindowBackend.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\b`\u0018\u00002\u00020\u0001J-\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H&¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\f\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H&¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0017¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0011\u0010\u0012R \u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138gX§\u0004¢\u0006\f\u0012\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001aÀ\u0006\u0001"}, d2 = {"Lh4/a;", "", "Landroid/content/Context;", "context", "Ljava/util/concurrent/Executor;", "executor", "Landroidx/core/util/e;", "Landroidx/window/layout/v;", "callback", "", "f", "(Landroid/content/Context;Ljava/util/concurrent/Executor;Landroidx/core/util/e;)V", "e", "(Landroidx/core/util/e;)V", "", "d", "()Z", "b", "(Landroid/content/Context;)Landroidx/window/layout/v;", "", "Landroidx/window/layout/m;", "c", "()Ljava/util/List;", "a", "()V", "supportedPostures", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface a {
    @c(version = 6)
    static /* synthetic */ void a() {
    }

    @c(version = 9)
    @l
    v b(@l Context context);

    @c(version = 6)
    @l
    List<m> c();

    @c1({c1.a.LIBRARY})
    default boolean d() {
        return false;
    }

    void e(@l e<v> eVar);

    void f(@l Context context, @l Executor executor, @l e<v> eVar);
}