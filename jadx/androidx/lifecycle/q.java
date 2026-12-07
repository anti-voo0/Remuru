package androidx.lifecycle;

import androidx.lifecycle.d0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DefaultLifecycleObserverAdapter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Landroidx/lifecycle/q;", "Landroidx/lifecycle/j0;", "Landroidx/lifecycle/p;", "defaultLifecycleObserver", "lifecycleEventObserver", "<init>", "(Landroidx/lifecycle/p;Landroidx/lifecycle/j0;)V", "Landroidx/lifecycle/o0;", "source", "Landroidx/lifecycle/d0$a;", "event", "", "k", "(Landroidx/lifecycle/o0;Landroidx/lifecycle/d0$a;)V", "a", "Landroidx/lifecycle/p;", "b", "Landroidx/lifecycle/j0;", "lifecycle-common"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class q implements j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final p f46897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private final j0 f46898b;

    /* JADX INFO: compiled from: DefaultLifecycleObserverAdapter.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f46899a;

        static {
            int[] iArr = new int[d0.a.values().length];
            try {
                iArr[d0.a.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[d0.a.ON_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[d0.a.ON_RESUME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[d0.a.ON_PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[d0.a.ON_STOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[d0.a.ON_DESTROY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[d0.a.ON_ANY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f46899a = iArr;
        }
    }

    public q(@qd.l p defaultLifecycleObserver, @qd.m j0 j0Var) {
        Intrinsics.p(defaultLifecycleObserver, "defaultLifecycleObserver");
        this.f46897a = defaultLifecycleObserver;
        this.f46898b = j0Var;
    }

    @Override // androidx.lifecycle.j0
    public void k(@qd.l o0 source, @qd.l d0.a event) {
        Intrinsics.p(source, "source");
        Intrinsics.p(event, "event");
        switch (a.f46899a[event.ordinal()]) {
            case 1:
                this.f46897a.Z(source);
                break;
            case 2:
                this.f46897a.onStart(source);
                break;
            case 3:
                this.f46897a.onResume(source);
                break;
            case 4:
                this.f46897a.onPause(source);
                break;
            case 5:
                this.f46897a.onStop(source);
                break;
            case 6:
                this.f46897a.onDestroy(source);
                break;
            case 7:
                throw new IllegalArgumentException("ON_ANY must not been send by anybody");
            default:
                throw new NoWhenBranchMatchedException();
        }
        j0 j0Var = this.f46898b;
        if (j0Var != null) {
            j0Var.k(source, event);
        }
    }
}