package com.hivemq.client.internal.rx;

import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import io.reactivex.c;
import io.reactivex.f;
import io.reactivex.k0;
import io.reactivex.n0;
import io.reactivex.s;
import io.reactivex.v;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.BiConsumer;

/* JADX INFO: loaded from: classes5.dex */
public final class RxFutureConverter {
    private static final int INITIAL = 0;
    private static final int SUBSCRIBED_AND_COMPLETE_OR_CANCELLED = 2;
    private static final int SUBSCRIBED_OR_COMPLETE = 1;

    private static class FutureCompletable extends c implements io.reactivex.disposables.c, BiConsumer<Object, Throwable> {
        static final /* synthetic */ boolean $assertionsDisabled = false;

        @NotNull
        private final AtomicInteger done = new AtomicInteger(0);

        @NotNull
        private final CompletableFuture<?> future;

        @Nullable
        private volatile f observer;

        @Nullable
        private volatile Throwable throwable;

        FutureCompletable(@NotNull CompletableFuture<?> completableFuture) {
            this.future = completableFuture;
            completableFuture.whenComplete((BiConsumer<? super Object, ? super Throwable>) this);
        }

        private static void complete(@NotNull f fVar, @Nullable Throwable th) {
            if (th == null) {
                fVar.onComplete();
            } else {
                fVar.onError(th);
            }
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            RxFutureConverter.dispose(this.done, this.future);
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return RxFutureConverter.isDisposed(this.done);
        }

        @Override // io.reactivex.c
        protected void subscribeActual(@NotNull f fVar) {
            this.observer = fVar;
            fVar.onSubscribe(this);
            if (RxFutureConverter.checkComplete(this.done)) {
                complete(fVar, this.throwable);
            }
        }

        @Override // java.util.function.BiConsumer
        public void accept(@Nullable Object obj, @Nullable Throwable th) {
            this.throwable = th;
            if (RxFutureConverter.checkComplete(this.done)) {
                complete(this.observer, th);
            }
        }
    }

    private static class FutureMaybe<T> extends s<T> implements io.reactivex.disposables.c, BiConsumer<Optional<T>, Throwable> {
        static final /* synthetic */ boolean $assertionsDisabled = false;

        @NotNull
        private final AtomicInteger done = new AtomicInteger(0);

        @NotNull
        private final CompletableFuture<Optional<T>> future;

        @Nullable
        private volatile v<? super T> observer;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        @Nullable
        private volatile T f91415t;

        @Nullable
        private volatile Throwable throwable;

        FutureMaybe(@NotNull CompletableFuture<Optional<T>> completableFuture) {
            this.future = completableFuture;
            completableFuture.whenComplete((BiConsumer<? super Optional<T>, ? super Throwable>) this);
        }

        /* JADX WARN: Multi-variable type inference failed */
        private static <T> void complete(@NotNull v<? super T> vVar, @Nullable T t10, @Nullable Throwable th) {
            if (th != null) {
                vVar.onError(th);
            } else if (t10 != 0) {
                vVar.onSuccess(t10);
            } else {
                vVar.onComplete();
            }
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            RxFutureConverter.dispose(this.done, this.future);
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return RxFutureConverter.isDisposed(this.done);
        }

        @Override // io.reactivex.s
        protected void subscribeActual(@NotNull v<? super T> vVar) {
            this.observer = vVar;
            vVar.onSubscribe(this);
            if (RxFutureConverter.checkComplete(this.done)) {
                complete(vVar, this.f91415t, this.throwable);
            }
        }

        @Override // java.util.function.BiConsumer
        public void accept(@Nullable Optional<T> optional, @Nullable Throwable th) {
            T tOrElse = null;
            if (th == null) {
                if (optional == null) {
                    th = new NullPointerException();
                } else {
                    th = null;
                    tOrElse = optional.orElse(null);
                }
            }
            this.f91415t = tOrElse;
            this.throwable = th;
            if (RxFutureConverter.checkComplete(this.done)) {
                complete(this.observer, tOrElse, th);
            }
        }
    }

    private static class FutureSingle<T> extends k0<T> implements io.reactivex.disposables.c, BiConsumer<T, Throwable> {
        static final /* synthetic */ boolean $assertionsDisabled = false;

        @NotNull
        private final AtomicInteger done = new AtomicInteger(0);

        @NotNull
        private final CompletableFuture<T> future;

        @Nullable
        private volatile n0<? super T> observer;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        @Nullable
        private volatile T f91416t;

        @Nullable
        private volatile Throwable throwable;

        FutureSingle(@NotNull CompletableFuture<T> completableFuture) {
            this.future = completableFuture;
            completableFuture.whenComplete((BiConsumer) this);
        }

        /* JADX WARN: Multi-variable type inference failed */
        private static <T> void complete(@NotNull n0<? super T> n0Var, @Nullable T t10, @Nullable Throwable th) {
            if (t10 != 0) {
                n0Var.onSuccess(t10);
                return;
            }
            if (th == null) {
                th = new NullPointerException();
            }
            n0Var.onError(th);
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            RxFutureConverter.dispose(this.done, this.future);
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return RxFutureConverter.isDisposed(this.done);
        }

        @Override // io.reactivex.k0
        protected void subscribeActual(@NotNull n0<? super T> n0Var) {
            this.observer = n0Var;
            n0Var.onSubscribe(this);
            if (RxFutureConverter.checkComplete(this.done)) {
                complete(n0Var, this.f91416t, this.throwable);
            }
        }

        @Override // java.util.function.BiConsumer
        public void accept(@Nullable T t10, @Nullable Throwable th) {
            this.f91416t = t10;
            this.throwable = th;
            if (RxFutureConverter.checkComplete(this.done)) {
                complete(this.observer, t10, th);
            }
        }
    }

    private static class RxCompletableFuture extends RxFuture<Void> implements f {
        RxCompletableFuture(@NotNull c cVar) {
            super();
            cVar.subscribe(this);
        }

        @Override // io.reactivex.f
        public void onComplete() {
            if (this.cancelled) {
                return;
            }
            complete(null);
        }
    }

    private static abstract class RxFuture<T> extends CompletableFuture<T> {
        volatile boolean cancelled;

        @Nullable
        volatile io.reactivex.disposables.c disposable;

        private RxFuture() {
        }

        @Override // java.util.concurrent.CompletableFuture, java.util.concurrent.Future
        public boolean cancel(boolean z10) {
            this.cancelled = true;
            io.reactivex.disposables.c cVar = this.disposable;
            if (cVar != null) {
                cVar.dispose();
            }
            return super.cancel(z10);
        }

        public void onError(@NotNull Throwable th) {
            if (this.cancelled) {
                return;
            }
            completeExceptionally(th);
        }

        public void onSubscribe(@NotNull io.reactivex.disposables.c cVar) {
            this.disposable = cVar;
            if (this.cancelled) {
                cVar.dispose();
            }
        }
    }

    private static class RxMaybeFuture<T> extends RxFuture<Optional<T>> implements v<T> {
        RxMaybeFuture(@NotNull s<T> sVar) {
            super();
            sVar.subscribe(this);
        }

        @Override // io.reactivex.v
        public void onComplete() {
            if (this.cancelled) {
                return;
            }
            complete(Optional.empty());
        }

        @Override // io.reactivex.v
        public void onSuccess(@NotNull T t10) {
            if (this.cancelled) {
                return;
            }
            complete(Optional.of(t10));
        }
    }

    private static class RxSingleFuture<T> extends RxFuture<T> implements n0<T> {
        RxSingleFuture(@NotNull k0<T> k0Var) {
            super();
            k0Var.subscribe(this);
        }

        @Override // io.reactivex.n0
        public void onSuccess(@NotNull T t10) {
            if (this.cancelled) {
                return;
            }
            complete(t10);
        }
    }

    private RxFutureConverter() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean checkComplete(@NotNull AtomicInteger atomicInteger) {
        return !atomicInteger.compareAndSet(0, 1) && atomicInteger.compareAndSet(1, 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void dispose(@NotNull AtomicInteger atomicInteger, @NotNull CompletableFuture<?> completableFuture) {
        atomicInteger.set(2);
        completableFuture.cancel(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isDisposed(@NotNull AtomicInteger atomicInteger) {
        return atomicInteger.get() == 2;
    }

    @NotNull
    public static c toCompletable(@NotNull CompletableFuture<?> completableFuture) {
        return new FutureCompletable(completableFuture);
    }

    @NotNull
    public static CompletableFuture<Void> toFuture(@NotNull c cVar) {
        return new RxCompletableFuture(cVar);
    }

    @NotNull
    public static <T> s<T> toMaybe(@NotNull CompletableFuture<Optional<T>> completableFuture) {
        return new FutureMaybe(completableFuture);
    }

    @NotNull
    public static <T> k0<T> toSingle(@NotNull CompletableFuture<T> completableFuture) {
        return new FutureSingle(completableFuture);
    }

    @NotNull
    public static <T> CompletableFuture<Optional<T>> toFuture(@NotNull s<T> sVar) {
        return new RxMaybeFuture(sVar);
    }

    @NotNull
    public static <T> CompletableFuture<T> toFuture(@NotNull k0<T> k0Var) {
        return new RxSingleFuture(k0Var);
    }
}