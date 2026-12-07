package io.reactivex.processors;

import io.reactivex.l;
import io.reactivex.q;
import org.reactivestreams.t;

/* JADX INFO: compiled from: FlowableProcessor.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class c<T> extends l<T> implements t<T, T>, q<T> {
    @pb.g
    public abstract Throwable d();

    public abstract boolean e();

    public abstract boolean f();

    public abstract boolean g();

    @pb.f
    @pb.d
    public final c<T> h() {
        return this instanceof g ? this : new g(this);
    }
}