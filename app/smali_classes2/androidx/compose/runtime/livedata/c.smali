.class public final Landroidx/compose/runtime/livedata/c;
.super Ljava/lang/Object;
.source "LiveDataAdapter.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLiveDataAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LiveDataAdapter.kt\nandroidx/compose/runtime/livedata/LiveDataAdapterKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,70:1\n75#2:71\n1047#3,6:72\n1047#3,6:78\n68#4,5:84\n*S KotlinDebug\n*F\n+ 1 LiveDataAdapter.kt\nandroidx/compose/runtime/livedata/LiveDataAdapterKt\n*L\n58#1:71\n59#1:72,6\n63#1:78,6\n66#1:84,5\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u001a\'\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0002\"\u0004\u0008\u0000\u0010\u0000*\u0008\u0012\u0004\u0012\u00028\u00000\u0001H\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u001a7\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\u0008\u0000\u0010\u0005\"\u0008\u0008\u0001\u0010\u0000*\u00028\u0000*\u0008\u0012\u0004\u0012\u00028\u00010\u00012\u0006\u0010\u0006\u001a\u00028\u0000H\u0007\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "T",
        "Landroidx/lifecycle/v0;",
        "Landroidx/compose/runtime/d9;",
        "c",
        "(Landroidx/lifecycle/v0;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;",
        "R",
        "initial",
        "d",
        "(Landroidx/lifecycle/v0;Ljava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;",
        "runtime-livedata"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nLiveDataAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LiveDataAdapter.kt\nandroidx/compose/runtime/livedata/LiveDataAdapterKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,70:1\n75#2:71\n1047#3,6:72\n1047#3,6:78\n68#4,5:84\n*S KotlinDebug\n*F\n+ 1 LiveDataAdapter.kt\nandroidx/compose/runtime/livedata/LiveDataAdapterKt\n*L\n58#1:71\n59#1:72,6\n63#1:78,6\n66#1:84,5\n*E\n"
    }
.end annotation


# direct methods
.method public static a(Landroidx/compose/runtime/e5;Ljava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 4
    return-void
.end method

.method public static synthetic b(Landroidx/lifecycle/v0;Landroidx/lifecycle/o0;Landroidx/compose/runtime/e5;Landroidx/compose/runtime/s1;)Landroidx/compose/runtime/r1;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/runtime/livedata/c;->e(Landroidx/lifecycle/v0;Landroidx/lifecycle/o0;Landroidx/compose/runtime/e5;Landroidx/compose/runtime/s1;)Landroidx/compose/runtime/r1;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final c(Landroidx/lifecycle/v0;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;
    .locals 3
    .param p0    # Landroidx/lifecycle/v0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x672
        key = -0x78d4b600
        startOffset = 0x62b
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/lifecycle/v0<",
            "TT;>;",
            "Landroidx/compose/runtime/h0;",
            "I)",
            "Landroidx/compose/runtime/d9<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 v0, -0x1

    .line 8
    const-string v1, "androidx.compose.runtime.livedata.observeAsState (LiveDataAdapter.kt:39)"

    .line 10
    const v2, -0x78d4b600

    .line 13
    invoke-static {v2, p2, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    invoke-virtual {p0}, Landroidx/lifecycle/v0;->f()Ljava/lang/Object;

    .line 19
    move-result-object v0

    .line 20
    and-int/lit8 p2, p2, 0xe

    .line 22
    invoke-static {p0, v0, p1, p2}, Landroidx/compose/runtime/livedata/c;->d(Landroidx/lifecycle/v0;Ljava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;

    .line 25
    move-result-object p0

    .line 26
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 29
    move-result p1

    .line 30
    if-eqz p1, :cond_1

    .line 32
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 35
    :cond_1
    return-object p0
.end method

.method public static final d(Landroidx/lifecycle/v0;Ljava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;
    .locals 4
    .param p0    # Landroidx/lifecycle/v0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0xb70
        key = 0x1882153c
        startOffset = 0x965
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            "T::TR;>(",
            "Landroidx/lifecycle/v0<",
            "TT;>;TR;",
            "Landroidx/compose/runtime/h0;",
            "I)",
            "Landroidx/compose/runtime/d9<",
            "TR;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const-string v0, "androidx.compose.runtime.livedata.observeAsState (LiveDataAdapter.kt:56)"

    .line 9
    const v1, 0x1882153c

    .line 12
    const/4 v2, -0x1

    .line 13
    invoke-static {v1, p3, v2, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    invoke-static {}, Landroidx/lifecycle/compose/d0;->c()Landroidx/compose/runtime/g6;

    .line 19
    move-result-object v0

    .line 20
    invoke-interface {p2, v0}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Landroidx/lifecycle/o0;

    .line 26
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 29
    move-result-object v1

    .line 30
    sget-object v2, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 32
    invoke-virtual {v2}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 35
    move-result-object v3

    .line 36
    if-ne v1, v3, :cond_2

    .line 38
    invoke-virtual {p0}, Landroidx/lifecycle/v0;->j()Z

    .line 41
    move-result v1

    .line 42
    if-eqz v1, :cond_1

    .line 44
    invoke-virtual {p0}, Landroidx/lifecycle/v0;->f()Ljava/lang/Object;

    .line 47
    move-result-object p1

    .line 48
    :cond_1
    const/4 v1, 0x2

    .line 49
    const/4 v3, 0x0

    .line 50
    invoke-static {p1, v3, v1, v3}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 53
    move-result-object v1

    .line 54
    invoke-interface {p2, v1}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 57
    :cond_2
    check-cast v1, Landroidx/compose/runtime/e5;

    .line 59
    invoke-interface {p2, p0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 62
    move-result p1

    .line 63
    invoke-interface {p2, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 66
    move-result v3

    .line 67
    or-int/2addr p1, v3

    .line 68
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 71
    move-result-object v3

    .line 72
    if-nez p1, :cond_3

    .line 74
    invoke-virtual {v2}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 77
    move-result-object p1

    .line 78
    if-ne v3, p1, :cond_4

    .line 80
    :cond_3
    new-instance v3, Landroidx/compose/runtime/livedata/b;

    .line 82
    invoke-direct {v3, p0, v0, v1}, Landroidx/compose/runtime/livedata/b;-><init>(Landroidx/lifecycle/v0;Landroidx/lifecycle/o0;Landroidx/compose/runtime/e5;)V

    .line 85
    invoke-interface {p2, v3}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 88
    :cond_4
    check-cast v3, Lkotlin/jvm/functions/Function1;

    .line 90
    and-int/lit8 p1, p3, 0xe

    .line 92
    invoke-static {p0, v0, v3, p2, p1}, Landroidx/compose/runtime/y1;->c(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)V

    .line 95
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 98
    move-result p0

    .line 99
    if-eqz p0, :cond_5

    .line 101
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 104
    :cond_5
    return-object v1
.end method

.method private static final e(Landroidx/lifecycle/v0;Landroidx/lifecycle/o0;Landroidx/compose/runtime/e5;Landroidx/compose/runtime/s1;)Landroidx/compose/runtime/r1;
    .locals 0

    .prologue
    .line 1
    new-instance p3, Landroidx/compose/runtime/livedata/a;

    .line 3
    invoke-direct {p3, p2}, Landroidx/compose/runtime/livedata/a;-><init>(Landroidx/compose/runtime/e5;)V

    .line 6
    invoke-virtual {p0, p1, p3}, Landroidx/lifecycle/v0;->k(Landroidx/lifecycle/o0;Landroidx/lifecycle/c1;)V

    .line 9
    new-instance p1, Landroidx/compose/runtime/livedata/c$a;

    .line 11
    invoke-direct {p1, p0, p3}, Landroidx/compose/runtime/livedata/c$a;-><init>(Landroidx/lifecycle/v0;Landroidx/lifecycle/c1;)V

    .line 14
    return-object p1
.end method

.method private static final f(Landroidx/compose/runtime/e5;Ljava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 4
    return-void
.end method
