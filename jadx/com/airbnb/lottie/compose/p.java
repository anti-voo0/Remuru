package com.airbnb.lottie.compose;

import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: LottieDynamicProperties.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002BB\b\u0000\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012'\u0010\u000b\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\f\u0010\rB!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u000e\u001a\u00028\u0000¢\u0006\u0004\b\f\u0010\u000fR\u001a\u0010\u0003\u001a\u00028\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R;\u0010\u000b\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00028\u00000\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0017\u001a\u0004\b\u0010\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/airbnb/lottie/compose/p;", "T", "", "property", "Lcom/airbnb/lottie/model/e;", "keyPath", "Lkotlin/Function1;", "Lcom/airbnb/lottie/value/b;", "Lkotlin/ParameterName;", "name", "frameInfo", "callback", "<init>", "(Ljava/lang/Object;Lcom/airbnb/lottie/model/e;Lkotlin/jvm/functions/Function1;)V", "value", "(Ljava/lang/Object;Lcom/airbnb/lottie/model/e;Ljava/lang/Object;)V", "a", "Ljava/lang/Object;", "c", "()Ljava/lang/Object;", "b", "Lcom/airbnb/lottie/model/e;", "()Lcom/airbnb/lottie/model/e;", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "lottie-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@y0(parameters = 0)
public final class p<T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f70196d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T f70197a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final com.airbnb.lottie.model.e f70198b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final Function1<com.airbnb.lottie.value.b<T>, T> f70199c;

    /* JADX INFO: compiled from: LottieDynamicProperties.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lcom/airbnb/lottie/value/b;", "it", "d", "(Lcom/airbnb/lottie/value/b;)Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0})
    static final class a extends Lambda implements Function1<com.airbnb.lottie.value.b<T>, T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ T f70200b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(T t10) {
            super(1);
            this.f70200b = t10;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final T invoke(@qd.l com.airbnb.lottie.value.b<T> it) {
            Intrinsics.p(it, "it");
            return this.f70200b;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public p(T t10, @qd.l com.airbnb.lottie.model.e keyPath, @qd.l Function1<? super com.airbnb.lottie.value.b<T>, ? extends T> callback) {
        Intrinsics.p(keyPath, "keyPath");
        Intrinsics.p(callback, "callback");
        this.f70197a = t10;
        this.f70198b = keyPath;
        this.f70199c = callback;
    }

    @qd.l
    public final Function1<com.airbnb.lottie.value.b<T>, T> a() {
        return this.f70199c;
    }

    @qd.l
    public final com.airbnb.lottie.model.e b() {
        return this.f70198b;
    }

    public final T c() {
        return this.f70197a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public p(T t10, @qd.l com.airbnb.lottie.model.e keyPath, T t11) {
        this((Object) t10, keyPath, (Function1) new a(t11));
        Intrinsics.p(keyPath, "keyPath");
    }
}