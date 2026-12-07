package androidx.core.os;

import android.os.Handler;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: Handler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a8\u0010\t\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u000e\b\u0004\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0086\b¢\u0006\u0004\b\t\u0010\n\u001a8\u0010\f\u001a\u00020\b*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u000e\b\u0004\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0086\b¢\u0006\u0004\b\f\u0010\n¨\u0006\r"}, d2 = {"Landroid/os/Handler;", "", "delayInMillis", "", "token", "Lkotlin/Function0;", "", "action", "Ljava/lang/Runnable;", "c", "(Landroid/os/Handler;JLjava/lang/Object;Lkotlin/jvm/functions/Function0;)Ljava/lang/Runnable;", "uptimeMillis", "a", "core-ktx_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class l {

    /* JADX INFO: compiled from: Handler.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 8, 0}, xi = 176)
    public static final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f43230a;

        public a(Function0<Unit> function0) {
            this.f43230a = function0;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f43230a.invoke();
        }
    }

    /* JADX INFO: compiled from: Handler.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 8, 0}, xi = 176)
    public static final class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f43231a;

        public b(Function0<Unit> function0) {
            this.f43231a = function0;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f43231a.invoke();
        }
    }

    @qd.l
    public static final Runnable a(@qd.l Handler handler, long j10, @qd.m Object obj, @qd.l Function0<Unit> function0) {
        a aVar = new a(function0);
        handler.postAtTime(aVar, obj, j10);
        return aVar;
    }

    public static /* synthetic */ Runnable b(Handler handler, long j10, Object obj, Function0 function0, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            obj = null;
        }
        a aVar = new a(function0);
        handler.postAtTime(aVar, obj, j10);
        return aVar;
    }

    @qd.l
    public static final Runnable c(@qd.l Handler handler, long j10, @qd.m Object obj, @qd.l Function0<Unit> function0) {
        b bVar = new b(function0);
        if (obj == null) {
            handler.postDelayed(bVar, j10);
            return bVar;
        }
        k.d(handler, bVar, obj, j10);
        return bVar;
    }

    public static /* synthetic */ Runnable d(Handler handler, long j10, Object obj, Function0 function0, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            obj = null;
        }
        b bVar = new b(function0);
        if (obj == null) {
            handler.postDelayed(bVar, j10);
            return bVar;
        }
        k.d(handler, bVar, obj, j10);
        return bVar;
    }
}