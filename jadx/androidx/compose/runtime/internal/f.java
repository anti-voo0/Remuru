package androidx.compose.runtime.internal;

import androidx.collection.n2;
import androidx.compose.runtime.internal.f.a;
import androidx.compose.runtime.q5;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AwaiterQueue.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0001\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003:\u0001\u0016B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00028\u00002\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\b2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b0\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0018\u001a\u00060\u0003j\u0002`\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001c\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010 R\u001c\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010 R\u0011\u0010&\u001a\u00020#8F¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006'"}, d2 = {"Landroidx/compose/runtime/internal/f;", "Landroidx/compose/runtime/internal/f$a;", "A", "", "<init>", "()V", "awaiter", "Lkotlin/Function0;", "", "onFirstAwaiter", "Landroidx/compose/runtime/m;", "b", "(Landroidx/compose/runtime/internal/f$a;Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/m;", "Lkotlin/Function1;", "resume", "e", "(Lkotlin/jvm/functions/Function1;)V", "", "cause", "d", "(Ljava/lang/Throwable;)V", "Landroidx/compose/runtime/platform/SynchronizedObject;", "a", "Ljava/lang/Object;", "lock", "Ljava/lang/Throwable;", "failureCause", "Landroidx/compose/runtime/internal/a;", "c", "Landroidx/compose/runtime/internal/c;", "pendingAwaitersCountUnlocked", "Landroidx/collection/n2;", "Landroidx/collection/n2;", "awaiters", "spareList", "", "f", "()Z", "hasAwaiters", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nAwaiterQueue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AwaiterQueue.kt\nandroidx/compose/runtime/internal/AwaiterQueue\n+ 2 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n+ 3 ObjectList.kt\nandroidx/collection/ObjectListKt\n+ 4 AwaiterQueue.kt\nandroidx/compose/runtime/internal/AtomicAwaitersCount\n+ 5 ObjectList.kt\nandroidx/collection/ObjectList\n*L\n1#1,191:1\n26#2,4:192\n33#2:200\n33#2:221\n33#2:232\n1516#3:196\n1516#3:197\n134#4:198\n179#4:199\n143#4,17:201\n179#4:218\n145#4:219\n176#4:220\n137#4:222\n153#4,5:223\n176#4:228\n158#4,2:229\n138#4:231\n137#4:239\n153#4,5:240\n176#4:245\n158#4,2:246\n138#4:248\n149#4,9:249\n176#4:258\n158#4,2:259\n150#4:261\n287#5,6:233\n*S KotlinDebug\n*F\n+ 1 AwaiterQueue.kt\nandroidx/compose/runtime/internal/AwaiterQueue\n*L\n35#1:192,4\n51#1:200\n79#1:221\n96#1:232\n38#1:196\n39#1:197\n46#1:198\n46#1:199\n58#1:201,17\n58#1:218\n58#1:219\n58#1:220\n86#1:222\n86#1:223,5\n86#1:228\n86#1:229,2\n86#1:231\n101#1:239\n101#1:240,5\n101#1:245\n101#1:246,2\n101#1:248\n74#1:249,9\n74#1:258\n74#1:259,2\n74#1:261\n99#1:233,6\n*E\n"})
public final class f<A extends a> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f30522f = 8;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private Throwable f30524b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Object f30523a = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final c f30525c = androidx.compose.runtime.internal.a.c();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private n2<A> f30526d = new n2<>(0, 1, null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private n2<A> f30527e = new n2<>(0, 1, null);

    /* JADX INFO: compiled from: AwaiterQueue.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/compose/runtime/internal/f$a;", "", "<init>", "()V", "", "a", "", "exception", "b", "(Ljava/lang/Throwable;)V", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    public static abstract class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final int f30528a = 0;

        public abstract void a();

        public abstract void b(@qd.l Throwable th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(a aVar, f fVar, Ref.IntRef intRef) {
        int i10;
        aVar.a();
        c cVar = fVar.f30525c;
        int i11 = intRef.f108334a;
        do {
            i10 = cVar.get();
        } while (!cVar.compareAndSet(i10, ((i10 >>> 27) & 15) == i11 ? i10 - 1 : i10));
        return Unit.f107790a;
    }

    @qd.l
    public final androidx.compose.runtime.m b(@qd.l final A a10, @qd.m Function0<Unit> function0) {
        int i10;
        int i11;
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.f108334a = -1;
        synchronized (this.f30523a) {
            Throwable th = this.f30524b;
            if (th != null) {
                a10.b(th);
                return androidx.compose.runtime.m.f30864a.c();
            }
            c cVar = this.f30525c;
            do {
                i10 = cVar.get();
                i11 = i10 + 1;
            } while (!cVar.compareAndSet(i10, i11));
            boolean z10 = true;
            if ((134217727 & i11) != 1) {
                z10 = false;
            }
            intRef.f108334a = (i11 >>> 27) & 15;
            this.f30526d.a0(a10);
            if (z10 && function0 != null) {
                try {
                    function0.invoke();
                } catch (Throwable th2) {
                    d(th2);
                }
            }
            return new q5(new Function0() { // from class: androidx.compose.runtime.internal.e
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return f.c(a10, this, intRef);
                }
            });
        }
    }

    public final void d(@qd.l Throwable th) {
        int i10;
        synchronized (this.f30523a) {
            try {
                if (this.f30524b != null) {
                    return;
                }
                this.f30524b = th;
                n2<A> n2Var = this.f30526d;
                Object[] objArr = n2Var.f6297a;
                int i11 = n2Var.f6298b;
                for (int i12 = 0; i12 < i11; i12++) {
                    ((a) objArr[i12]).b(th);
                }
                this.f30526d.l0();
                c cVar = this.f30525c;
                do {
                    i10 = cVar.get();
                } while (!cVar.compareAndSet(i10, androidx.compose.runtime.internal.a.a(cVar, ((i10 >>> 27) & 15) + 1, 0)));
                Unit unit = Unit.f107790a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void e(@qd.l Function1<? super A, Unit> function1) {
        int i10;
        int i11;
        synchronized (this.f30523a) {
            try {
                n2<A> n2Var = this.f30526d;
                this.f30526d = this.f30527e;
                this.f30527e = n2Var;
                c cVar = this.f30525c;
                do {
                    i10 = cVar.get();
                } while (!cVar.compareAndSet(i10, androidx.compose.runtime.internal.a.a(cVar, ((i10 >>> 27) & 15) + 1, 0)));
                int i12 = n2Var.f6298b;
                for (i11 = 0; i11 < i12; i11++) {
                    function1.invoke((Object) n2Var.y(i11));
                }
                n2Var.l0();
                Unit unit = Unit.f107790a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean f() {
        return (this.f30525c.get() & 134217727) > 0;
    }
}