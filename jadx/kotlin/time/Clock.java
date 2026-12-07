package kotlin.time;

import kotlin.Metadata;
import kotlin.SinceKotlin;
import qd.l;

/* JADX INFO: compiled from: Clock.kt */
/* JADX INFO: loaded from: classes7.dex */
@SinceKotlin(version = "2.1")
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bg\u0018\u0000 \u00032\u00020\u0001:\u0002\u0005\u0006J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lkotlin/time/Clock;", "", "Lkotlin/time/Instant;", "a", "()Lkotlin/time/Instant;", "System", "Companion", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
@ExperimentalTime
public interface Clock {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    public static final Companion f108848a = Companion.f108849a;

    /* JADX INFO: compiled from: Clock.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lkotlin/time/Clock$Companion;", "", "<init>", "()V", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f108849a = new Companion();

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: Clock.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lkotlin/time/Clock$System;", "Lkotlin/time/Clock;", "<init>", "()V", "Lkotlin/time/Instant;", "a", "()Lkotlin/time/Instant;", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class System implements Clock {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @l
        public static final System f108850b = new System();

        private System() {
        }

        @Override // kotlin.time.Clock
        @l
        public Instant a() {
            return InstantJvmKt.c();
        }
    }

    @l
    Instant a();
}