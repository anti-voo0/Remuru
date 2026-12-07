package kotlinx.coroutines.selects;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.selects.l;

/* JADX INFO: compiled from: SelectUnbiased.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0011\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ2\u0010\u000f\u001a\u00020\u0007*\u00020\n2\u001c\u0010\u000e\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\u000bH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010JD\u0010\u0013\u001a\u00020\u0007\"\u0004\b\u0001\u0010\b*\b\u0012\u0004\u0012\u00028\u00010\u00112\"\u0010\u000e\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0012H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014JX\u0010\u0018\u001a\u00020\u0007\"\u0004\b\u0001\u0010\u0015\"\u0004\b\u0002\u0010\b*\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00162\u0006\u0010\u0017\u001a\u00028\u00012\"\u0010\u000e\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0012H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00028\u0000H\u0091@¢\u0006\u0004\b\u001a\u0010\u001bR$\u0010 \u001a\u0012\u0012\u000e\u0012\f0\u001dR\b\u0012\u0004\u0012\u00028\u00000\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lkotlinx/coroutines/selects/t;", "R", "Lkotlinx/coroutines/selects/l;", "Lkotlin/coroutines/CoroutineContext;", "context", "<init>", "(Lkotlin/coroutines/CoroutineContext;)V", "", "Q", "()V", "Lkotlinx/coroutines/selects/e;", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "block", "a", "(Lkotlinx/coroutines/selects/e;Lkotlin/jvm/functions/Function1;)V", "Lkotlinx/coroutines/selects/g;", "Lkotlin/Function2;", "j", "(Lkotlinx/coroutines/selects/g;Lkotlin/jvm/functions/Function2;)V", "P", "Lkotlinx/coroutines/selects/i;", "param", "c", "(Lkotlinx/coroutines/selects/i;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "w", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Lkotlinx/coroutines/selects/l$a;", "g", "Ljava/util/List;", "clausesToRegister", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@PublishedApi
@SourceDebugExtension({"SMAP\nSelectUnbiased.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectUnbiased.kt\nkotlinx/coroutines/selects/UnbiasedSelectImplementation\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,65:1\n1863#2,2:66\n*S KotlinDebug\n*F\n+ 1 SelectUnbiased.kt\nkotlinx/coroutines/selects/UnbiasedSelectImplementation\n*L\n60#1:66,2\n*E\n"})
public class t<R> extends l<R> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final List<l<R>.a> f110725g;

    public t(@qd.l CoroutineContext coroutineContext) {
        super(coroutineContext);
        this.f110725g = new ArrayList();
    }

    @PublishedApi
    static <R> Object P(t<R> tVar, Continuation<? super R> continuation) {
        tVar.Q();
        return l.x(tVar, continuation);
    }

    private final void Q() {
        try {
            Collections.shuffle(this.f110725g);
            Iterator<T> it = this.f110725g.iterator();
            while (it.hasNext()) {
                l.I(this, (l.a) it.next(), false, 1, null);
            }
        } finally {
            this.f110725g.clear();
        }
    }

    @Override // kotlinx.coroutines.selects.l, kotlinx.coroutines.selects.c
    public void a(@qd.l e eVar, @qd.l Function1<? super Continuation<? super R>, ? extends Object> function1) {
        this.f110725g.add(new l.a(eVar.d(), eVar.c(), eVar.b(), o.l(), function1, eVar.a()));
    }

    @Override // kotlinx.coroutines.selects.l, kotlinx.coroutines.selects.c
    public <P, Q> void c(@qd.l i<? super P, ? extends Q> iVar, P p10, @qd.l Function2<? super Q, ? super Continuation<? super R>, ? extends Object> function2) {
        this.f110725g.add(new l.a(iVar.d(), iVar.c(), iVar.b(), p10, function2, iVar.a()));
    }

    @Override // kotlinx.coroutines.selects.l, kotlinx.coroutines.selects.c
    public <Q> void j(@qd.l g<? extends Q> gVar, @qd.l Function2<? super Q, ? super Continuation<? super R>, ? extends Object> function2) {
        this.f110725g.add(new l.a(gVar.d(), gVar.c(), gVar.b(), null, function2, gVar.a()));
    }

    @Override // kotlinx.coroutines.selects.l
    @qd.m
    @PublishedApi
    public Object w(@qd.l Continuation<? super R> continuation) {
        Q();
        return l.x(this, continuation);
    }
}