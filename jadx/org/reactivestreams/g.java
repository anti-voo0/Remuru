package org.reactivestreams;

import java.util.Objects;
import java.util.concurrent.Flow;

/* JADX INFO: compiled from: FlowAdapters.java */
/* JADX INFO: loaded from: classes7.dex */
public final class g {

    /* JADX INFO: compiled from: FlowAdapters.java */
    static final class a<T> implements Flow.Publisher<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final u<? extends T> f117943a;

        public a(u<? extends T> uVar) {
            this.f117943a = uVar;
        }

        @Override // java.util.concurrent.Flow.Publisher
        public void subscribe(Flow.Subscriber<? super T> subscriber) {
            this.f117943a.subscribe(subscriber == null ? null : new C1292g(subscriber));
        }
    }

    /* JADX INFO: compiled from: FlowAdapters.java */
    static final class b<T, U> implements Flow.Processor<T, U> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final t<? super T, ? extends U> f117944a;

        public b(t<? super T, ? extends U> tVar) {
            this.f117944a = tVar;
        }

        @Override // java.util.concurrent.Flow.Subscriber
        public void onComplete() {
            this.f117944a.onComplete();
        }

        @Override // java.util.concurrent.Flow.Subscriber
        public void onError(Throwable th) {
            this.f117944a.onError(th);
        }

        @Override // java.util.concurrent.Flow.Subscriber
        public void onNext(T t10) {
            this.f117944a.onNext(t10);
        }

        @Override // java.util.concurrent.Flow.Subscriber
        public void onSubscribe(Flow.Subscription subscription) {
            this.f117944a.onSubscribe(subscription == null ? null : new h(subscription));
        }

        @Override // java.util.concurrent.Flow.Publisher
        public void subscribe(Flow.Subscriber<? super U> subscriber) {
            this.f117944a.subscribe(subscriber == null ? null : new C1292g(subscriber));
        }
    }

    /* JADX INFO: compiled from: FlowAdapters.java */
    static final class c<T> implements Flow.Subscriber<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final v<? super T> f117945a;

        public c(v<? super T> vVar) {
            this.f117945a = vVar;
        }

        @Override // java.util.concurrent.Flow.Subscriber
        public void onComplete() {
            this.f117945a.onComplete();
        }

        @Override // java.util.concurrent.Flow.Subscriber
        public void onError(Throwable th) {
            this.f117945a.onError(th);
        }

        @Override // java.util.concurrent.Flow.Subscriber
        public void onNext(T t10) {
            this.f117945a.onNext(t10);
        }

        @Override // java.util.concurrent.Flow.Subscriber
        public void onSubscribe(Flow.Subscription subscription) {
            this.f117945a.onSubscribe(subscription == null ? null : new h(subscription));
        }
    }

    /* JADX INFO: compiled from: FlowAdapters.java */
    static final class d implements Flow.Subscription {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final w f117946a;

        public d(w wVar) {
            this.f117946a = wVar;
        }

        @Override // java.util.concurrent.Flow.Subscription
        public void cancel() {
            this.f117946a.cancel();
        }

        @Override // java.util.concurrent.Flow.Subscription
        public void request(long j10) {
            this.f117946a.request(j10);
        }
    }

    /* JADX INFO: compiled from: FlowAdapters.java */
    static final class e<T> implements u<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Flow.Publisher<? extends T> f117947a;

        public e(Flow.Publisher<? extends T> publisher) {
            this.f117947a = publisher;
        }

        @Override // org.reactivestreams.u
        public void subscribe(v<? super T> vVar) {
            this.f117947a.subscribe(vVar == null ? null : new c(vVar));
        }
    }

    /* JADX INFO: compiled from: FlowAdapters.java */
    static final class f<T, U> implements t<T, U> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Flow.Processor<? super T, ? extends U> f117948a;

        public f(Flow.Processor<? super T, ? extends U> processor) {
            this.f117948a = processor;
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            this.f117948a.onComplete();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            this.f117948a.onError(th);
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            this.f117948a.onNext(t10);
        }

        @Override // org.reactivestreams.v
        public void onSubscribe(w wVar) {
            this.f117948a.onSubscribe(wVar == null ? null : new d(wVar));
        }

        @Override // org.reactivestreams.u
        public void subscribe(v<? super U> vVar) {
            this.f117948a.subscribe(vVar == null ? null : new c(vVar));
        }
    }

    /* JADX INFO: renamed from: org.reactivestreams.g$g, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FlowAdapters.java */
    static final class C1292g<T> implements v<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Flow.Subscriber<? super T> f117949a;

        public C1292g(Flow.Subscriber<? super T> subscriber) {
            this.f117949a = subscriber;
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            this.f117949a.onComplete();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            this.f117949a.onError(th);
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            this.f117949a.onNext(t10);
        }

        @Override // org.reactivestreams.v
        public void onSubscribe(w wVar) {
            this.f117949a.onSubscribe(wVar == null ? null : new d(wVar));
        }
    }

    /* JADX INFO: compiled from: FlowAdapters.java */
    static final class h implements w {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Flow.Subscription f117950a;

        public h(Flow.Subscription subscription) {
            this.f117950a = subscription;
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            this.f117950a.cancel();
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            this.f117950a.request(j10);
        }
    }

    private g() {
        throw new IllegalStateException("No instances!");
    }

    public static <T, U> Flow.Processor<T, U> a(t<? super T, ? extends U> tVar) {
        Objects.requireNonNull(tVar, "reactiveStreamsProcessor");
        return tVar instanceof f ? ((f) tVar).f117948a : org.reactivestreams.e.a(tVar) ? org.reactivestreams.f.a(tVar) : new b(tVar);
    }

    public static <T> Flow.Publisher<T> b(u<? extends T> uVar) {
        Objects.requireNonNull(uVar, "reactiveStreamsPublisher");
        return uVar instanceof e ? ((e) uVar).f117947a : org.reactivestreams.a.a(uVar) ? org.reactivestreams.b.a(uVar) : new a(uVar);
    }

    public static <T> Flow.Subscriber<T> c(v<T> vVar) {
        Objects.requireNonNull(vVar, "reactiveStreamsSubscriber");
        return vVar instanceof C1292g ? ((C1292g) vVar).f117949a : org.reactivestreams.c.a(vVar) ? org.reactivestreams.d.a(vVar) : new c(vVar);
    }

    public static <T, U> t<T, U> d(Flow.Processor<? super T, ? extends U> processor) {
        Objects.requireNonNull(processor, "flowProcessor");
        return processor instanceof b ? ((b) processor).f117944a : processor instanceof t ? (t) processor : new f(processor);
    }

    public static <T> u<T> e(Flow.Publisher<? extends T> publisher) {
        Objects.requireNonNull(publisher, "flowPublisher");
        return publisher instanceof a ? ((a) publisher).f117943a : publisher instanceof u ? (u) publisher : new e(publisher);
    }

    public static <T> v<T> f(Flow.Subscriber<T> subscriber) {
        Objects.requireNonNull(subscriber, "flowSubscriber");
        return subscriber instanceof c ? ((c) subscriber).f117945a : subscriber instanceof v ? (v) subscriber : new C1292g(subscriber);
    }
}