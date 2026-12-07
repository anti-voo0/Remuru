.class public final Landroidx/lifecycle/viewmodel/compose/k;
.super Ljava/lang/Object;
.source "SavedStateHandleSaver.android.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSavedStateHandleSaver.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SavedStateHandleSaver.android.kt\nandroidx/lifecycle/viewmodel/compose/SavedStateHandleSaverKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,183:1\n1#2:184\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u001aK\u0010\t\u001a\u00028\u0000\"\u0008\u0008\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0016\u0008\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0008\u0001\u0012\u00020\u00000\u00052\u000c\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0007H\u0007\u00a2\u0006\u0004\u0008\t\u0010\n\u001aQ\u0010\r\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u000c\"\u0004\u0008\u0000\u0010\u0001*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0008\u0001\u0012\u00020\u00000\u00052\u0012\u0010\u0008\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000\u000c0\u0007H\u0007\u00a2\u0006\u0004\u0008\r\u0010\u000e\u001a_\u0010\u0011\u001a\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0012\u0012\u0012\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0012\u0004\u0012\u00028\u00000\u00100\u000f\"\u0008\u0008\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\u0016\u0008\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0008\u0001\u0012\u00020\u00000\u00052\u000c\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0007H\u0007\u00a2\u0006\u0004\u0008\u0011\u0010\u0012\u001ak\u0010\u0015\u001a\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0012\u0012\u0012\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0012\u0004\u0012\u00028\u00000\u00140\u000f\"\u0004\u0008\u0000\u0010\u0001\"\u000e\u0008\u0001\u0010\u0013*\u0008\u0012\u0004\u0012\u00028\u00000\u000c*\u00020\u00022\u0016\u0008\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0008\u0001\u0012\u00020\u00000\u00052\u000c\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00028\u00010\u0007H\u0007\u00a2\u0006\u0004\u0008\u0015\u0010\u0012\u001aE\u0010\u0017\u001a\u001c\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000\u000c\u0012\u000c\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u000c0\u0005\"\u0004\u0008\u0000\u0010\u00012\u0014\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0008\u0001\u0012\u00020\u00000\u0005H\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0018\u00a8\u0006\u0019"
    }
    d2 = {
        "",
        "T",
        "Landroidx/lifecycle/m1;",
        "",
        "key",
        "Landroidx/compose/runtime/saveable/d0;",
        "saver",
        "Lkotlin/Function0;",
        "init",
        "i",
        "(Landroidx/lifecycle/m1;Ljava/lang/String;Landroidx/compose/runtime/saveable/d0;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;",
        "stateSaver",
        "Landroidx/compose/runtime/e5;",
        "h",
        "(Landroidx/lifecycle/m1;Ljava/lang/String;Landroidx/compose/runtime/saveable/d0;Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/e5;",
        "Lkotlin/properties/PropertyDelegateProvider;",
        "Lkotlin/properties/ReadOnlyProperty;",
        "j",
        "(Landroidx/lifecycle/m1;Landroidx/compose/runtime/saveable/d0;Lkotlin/jvm/functions/Function0;)Lkotlin/properties/PropertyDelegateProvider;",
        "M",
        "Lkotlin/properties/ReadWriteProperty;",
        "q",
        "inner",
        "f",
        "(Landroidx/compose/runtime/saveable/d0;)Landroidx/compose/runtime/saveable/d0;",
        "lifecycle-viewmodel-compose_release"
    }
    k = 0x2
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/JvmName;
    name = "SavedStateHandleSaverKt"
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nSavedStateHandleSaver.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SavedStateHandleSaver.android.kt\nandroidx/lifecycle/viewmodel/compose/SavedStateHandleSaverKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,183:1\n1#2:184\n*E\n"
    }
.end annotation


# direct methods
.method public static synthetic a(Landroidx/compose/runtime/saveable/d0;Ljava/lang/Object;)Landroid/os/Bundle;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/lifecycle/viewmodel/compose/k;->m(Landroidx/compose/runtime/saveable/d0;Ljava/lang/Object;)Landroid/os/Bundle;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Landroidx/compose/runtime/saveable/d0;Landroidx/compose/runtime/saveable/h0;Landroidx/compose/runtime/e5;)Landroidx/compose/runtime/e5;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/lifecycle/viewmodel/compose/k;->g(Landroidx/compose/runtime/saveable/d0;Landroidx/compose/runtime/saveable/h0;Landroidx/compose/runtime/e5;)Landroidx/compose/runtime/e5;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Landroidx/lifecycle/m1;Landroidx/compose/runtime/saveable/d0;Lkotlin/jvm/functions/Function0;Ljava/lang/Object;Lkotlin/reflect/KProperty;)Lkotlin/properties/ReadOnlyProperty;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/lifecycle/viewmodel/compose/k;->n(Landroidx/lifecycle/m1;Landroidx/compose/runtime/saveable/d0;Lkotlin/jvm/functions/Function0;Ljava/lang/Object;Lkotlin/reflect/KProperty;)Lkotlin/properties/ReadOnlyProperty;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic d(Landroidx/lifecycle/m1;Landroidx/compose/runtime/saveable/d0;Lkotlin/jvm/functions/Function0;Ljava/lang/Object;Lkotlin/reflect/KProperty;)Lkotlin/properties/ReadWriteProperty;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/lifecycle/viewmodel/compose/k;->p(Landroidx/lifecycle/m1;Landroidx/compose/runtime/saveable/d0;Lkotlin/jvm/functions/Function0;Ljava/lang/Object;Lkotlin/reflect/KProperty;)Lkotlin/properties/ReadWriteProperty;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static e(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/reflect/KProperty;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    return-object p0
.end method

.method private static final f(Landroidx/compose/runtime/saveable/d0;)Landroidx/compose/runtime/saveable/d0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/compose/runtime/saveable/d0<",
            "TT;+",
            "Ljava/lang/Object;",
            ">;)",
            "Landroidx/compose/runtime/saveable/d0<",
            "Landroidx/compose/runtime/e5<",
            "TT;>;",
            "Landroidx/compose/runtime/e5<",
            "Ljava/lang/Object;",
            ">;>;"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "null cannot be cast to non-null type androidx.compose.runtime.saveable.Saver<T of androidx.lifecycle.viewmodel.compose.SavedStateHandleSaverKt.mutableStateSaver, kotlin.Any>"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance v0, Landroidx/lifecycle/viewmodel/compose/f;

    .line 8
    invoke-direct {v0, p0}, Landroidx/lifecycle/viewmodel/compose/f;-><init>(Landroidx/compose/runtime/saveable/d0;)V

    .line 11
    new-instance v1, Landroidx/lifecycle/viewmodel/compose/k$a;

    .line 13
    invoke-direct {v1, p0}, Landroidx/lifecycle/viewmodel/compose/k$a;-><init>(Landroidx/compose/runtime/saveable/d0;)V

    .line 16
    invoke-static {v0, v1}, Landroidx/compose/runtime/saveable/g0;->e(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/saveable/d0;

    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method

.method private static final g(Landroidx/compose/runtime/saveable/d0;Landroidx/compose/runtime/saveable/h0;Landroidx/compose/runtime/e5;)Landroidx/compose/runtime/e5;
    .locals 1

    .prologue
    .line 1
    instance-of v0, p2, Landroidx/compose/runtime/snapshots/f0;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p2, Landroidx/compose/runtime/snapshots/f0;

    .line 7
    invoke-interface {p2}, Landroidx/compose/runtime/e5;->getValue()Ljava/lang/Object;

    .line 10
    move-result-object v0

    .line 11
    invoke-interface {p0, p1, v0}, Landroidx/compose/runtime/saveable/d0;->a(Landroidx/compose/runtime/saveable/h0;Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    move-result-object p0

    .line 15
    invoke-interface {p2}, Landroidx/compose/runtime/snapshots/f0;->g()Landroidx/compose/runtime/r8;

    .line 18
    move-result-object p1

    .line 19
    const-string p2, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<kotlin.Any?>"

    .line 21
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    invoke-static {p0, p1}, Landroidx/compose/runtime/t8;->k(Ljava/lang/Object;Landroidx/compose/runtime/r8;)Landroidx/compose/runtime/e5;

    .line 27
    move-result-object p0

    .line 28
    return-object p0

    .line 29
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 31
    const-string p1, "If you use a custom MutableState implementation you have to write a custom Saver and pass it as a saver param to rememberSaveable()"

    .line 33
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 36
    throw p0
.end method

.method public static final h(Landroidx/lifecycle/m1;Ljava/lang/String;Landroidx/compose/runtime/saveable/d0;Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/e5;
    .locals 0
    .param p0    # Landroidx/lifecycle/m1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/saveable/d0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/lifecycle/viewmodel/compose/e;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/lifecycle/m1;",
            "Ljava/lang/String;",
            "Landroidx/compose/runtime/saveable/d0<",
            "TT;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/jvm/functions/Function0<",
            "+",
            "Landroidx/compose/runtime/e5<",
            "TT;>;>;)",
            "Landroidx/compose/runtime/e5<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {p2}, Landroidx/lifecycle/viewmodel/compose/k;->f(Landroidx/compose/runtime/saveable/d0;)Landroidx/compose/runtime/saveable/d0;

    .line 4
    move-result-object p2

    .line 5
    invoke-static {p0, p1, p2, p3}, Landroidx/lifecycle/viewmodel/compose/k;->i(Landroidx/lifecycle/m1;Ljava/lang/String;Landroidx/compose/runtime/saveable/d0;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;

    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Landroidx/compose/runtime/e5;

    .line 11
    return-object p0
.end method

.method public static final i(Landroidx/lifecycle/m1;Ljava/lang/String;Landroidx/compose/runtime/saveable/d0;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;
    .locals 2
    .param p0    # Landroidx/lifecycle/m1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/saveable/d0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/lifecycle/viewmodel/compose/e;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/lifecycle/m1;",
            "Ljava/lang/String;",
            "Landroidx/compose/runtime/saveable/d0<",
            "TT;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/jvm/functions/Function0<",
            "+TT;>;)TT;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "null cannot be cast to non-null type androidx.compose.runtime.saveable.Saver<T of androidx.lifecycle.viewmodel.compose.SavedStateHandleSaverKt.saveable, kotlin.Any>"

    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p0, p1}, Landroidx/lifecycle/m1;->e(Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Landroid/os/Bundle;

    .line 12
    if-eqz v0, :cond_0

    .line 14
    const-string v1, "value"

    .line 16
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 19
    move-result-object v0

    .line 20
    if-eqz v0, :cond_0

    .line 22
    invoke-interface {p2, v0}, Landroidx/compose/runtime/saveable/d0;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    move-result-object v0

    .line 26
    if-nez v0, :cond_1

    .line 28
    :cond_0
    invoke-interface {p3}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 31
    move-result-object v0

    .line 32
    :cond_1
    new-instance p3, Landroidx/lifecycle/viewmodel/compose/h;

    .line 34
    invoke-direct {p3, p2, v0}, Landroidx/lifecycle/viewmodel/compose/h;-><init>(Landroidx/compose/runtime/saveable/d0;Ljava/lang/Object;)V

    .line 37
    invoke-virtual {p0, p1, p3}, Landroidx/lifecycle/m1;->o(Ljava/lang/String;Landroidx/savedstate/j$b;)V

    .line 40
    return-object v0
.end method

.method public static final j(Landroidx/lifecycle/m1;Landroidx/compose/runtime/saveable/d0;Lkotlin/jvm/functions/Function0;)Lkotlin/properties/PropertyDelegateProvider;
    .locals 1
    .param p0    # Landroidx/lifecycle/m1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/runtime/saveable/d0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/lifecycle/viewmodel/compose/e;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/lifecycle/m1;",
            "Landroidx/compose/runtime/saveable/d0<",
            "TT;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/jvm/functions/Function0<",
            "+TT;>;)",
            "Lkotlin/properties/PropertyDelegateProvider<",
            "Ljava/lang/Object;",
            "Lkotlin/properties/ReadOnlyProperty<",
            "Ljava/lang/Object;",
            "TT;>;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/lifecycle/viewmodel/compose/g;

    .line 3
    invoke-direct {v0, p0, p1, p2}, Landroidx/lifecycle/viewmodel/compose/g;-><init>(Landroidx/lifecycle/m1;Landroidx/compose/runtime/saveable/d0;Lkotlin/jvm/functions/Function0;)V

    .line 6
    return-object v0
.end method

.method public static synthetic k(Landroidx/lifecycle/m1;Ljava/lang/String;Landroidx/compose/runtime/saveable/d0;Lkotlin/jvm/functions/Function0;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p4, p4, 0x2

    .line 3
    if-eqz p4, :cond_0

    .line 5
    invoke-static {}, Landroidx/compose/runtime/saveable/g0;->f()Landroidx/compose/runtime/saveable/d0;

    .line 8
    move-result-object p2

    .line 9
    :cond_0
    invoke-static {p0, p1, p2, p3}, Landroidx/lifecycle/viewmodel/compose/k;->i(Landroidx/lifecycle/m1;Ljava/lang/String;Landroidx/compose/runtime/saveable/d0;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;

    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static l(Landroidx/lifecycle/m1;Landroidx/compose/runtime/saveable/d0;Lkotlin/jvm/functions/Function0;ILjava/lang/Object;)Lkotlin/properties/PropertyDelegateProvider;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p3, p3, 0x1

    .line 3
    if-eqz p3, :cond_0

    .line 5
    invoke-static {}, Landroidx/compose/runtime/saveable/g0;->f()Landroidx/compose/runtime/saveable/d0;

    .line 8
    move-result-object p1

    .line 9
    :cond_0
    new-instance p3, Landroidx/lifecycle/viewmodel/compose/g;

    .line 11
    invoke-direct {p3, p0, p1, p2}, Landroidx/lifecycle/viewmodel/compose/g;-><init>(Landroidx/lifecycle/m1;Landroidx/compose/runtime/saveable/d0;Lkotlin/jvm/functions/Function0;)V

    .line 14
    return-object p3
.end method

.method private static final m(Landroidx/compose/runtime/saveable/d0;Ljava/lang/Object;)Landroid/os/Bundle;
    .locals 2

    .prologue
    .line 1
    sget-object v0, Landroidx/lifecycle/m1;->c:Landroidx/lifecycle/m1$a;

    .line 3
    new-instance v1, Landroidx/lifecycle/viewmodel/compose/k$b;

    .line 5
    invoke-direct {v1, v0}, Landroidx/lifecycle/viewmodel/compose/k$b;-><init>(Landroidx/lifecycle/m1$a;)V

    .line 8
    invoke-interface {p0, v1, p1}, Landroidx/compose/runtime/saveable/d0;->a(Landroidx/compose/runtime/saveable/h0;Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    move-result-object p0

    .line 12
    new-instance p1, Lkotlin/Pair;

    .line 14
    const-string v0, "value"

    .line 16
    invoke-direct {p1, v0, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 19
    filled-new-array {p1}, [Lkotlin/Pair;

    .line 22
    move-result-object p0

    .line 23
    invoke-static {p0}, Landroidx/core/os/e;->b([Lkotlin/Pair;)Landroid/os/Bundle;

    .line 26
    move-result-object p0

    .line 27
    return-object p0
.end method

.method private static final n(Landroidx/lifecycle/m1;Landroidx/compose/runtime/saveable/d0;Lkotlin/jvm/functions/Function0;Ljava/lang/Object;Lkotlin/reflect/KProperty;)Lkotlin/properties/ReadOnlyProperty;
    .locals 1

    .prologue
    .line 1
    if-eqz p3, :cond_0

    .line 3
    new-instance v0, Ljava/lang/StringBuilder;

    .line 5
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    move-result-object p3

    .line 12
    invoke-static {p3}, Lkotlin/jvm/internal/Reflection;->d(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 15
    move-result-object p3

    .line 16
    check-cast p3, Lkotlin/jvm/internal/ClassReference;

    .line 18
    invoke-virtual {p3}, Lkotlin/jvm/internal/ClassReference;->l()Ljava/lang/String;

    .line 21
    move-result-object p3

    .line 22
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    const/16 p3, 0x2e

    .line 27
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 30
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    move-result-object p3

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    const-string p3, ""

    .line 37
    :goto_0
    invoke-static {p3}, Landroidx/compose/material3/ob;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    move-result-object p3

    .line 41
    invoke-interface {p4}, Lkotlin/reflect/KCallable;->getName()Ljava/lang/String;

    .line 44
    move-result-object p4

    .line 45
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    move-result-object p3

    .line 52
    invoke-static {p0, p3, p1, p2}, Landroidx/lifecycle/viewmodel/compose/k;->i(Landroidx/lifecycle/m1;Ljava/lang/String;Landroidx/compose/runtime/saveable/d0;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;

    .line 55
    move-result-object p0

    .line 56
    new-instance p1, Landroidx/lifecycle/viewmodel/compose/j;

    .line 58
    invoke-direct {p1, p0}, Landroidx/lifecycle/viewmodel/compose/j;-><init>(Ljava/lang/Object;)V

    .line 61
    return-object p1
.end method

.method private static final o(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/reflect/KProperty;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    return-object p0
.end method

.method private static final p(Landroidx/lifecycle/m1;Landroidx/compose/runtime/saveable/d0;Lkotlin/jvm/functions/Function0;Ljava/lang/Object;Lkotlin/reflect/KProperty;)Lkotlin/properties/ReadWriteProperty;
    .locals 1

    .prologue
    .line 1
    if-eqz p3, :cond_0

    .line 3
    new-instance v0, Ljava/lang/StringBuilder;

    .line 5
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    move-result-object p3

    .line 12
    invoke-static {p3}, Lkotlin/jvm/internal/Reflection;->d(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 15
    move-result-object p3

    .line 16
    check-cast p3, Lkotlin/jvm/internal/ClassReference;

    .line 18
    invoke-virtual {p3}, Lkotlin/jvm/internal/ClassReference;->l()Ljava/lang/String;

    .line 21
    move-result-object p3

    .line 22
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    const/16 p3, 0x2e

    .line 27
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 30
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    move-result-object p3

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    const-string p3, ""

    .line 37
    :goto_0
    invoke-static {p3}, Landroidx/compose/material3/ob;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    move-result-object p3

    .line 41
    invoke-interface {p4}, Lkotlin/reflect/KCallable;->getName()Ljava/lang/String;

    .line 44
    move-result-object p4

    .line 45
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    move-result-object p3

    .line 52
    invoke-static {p0, p3, p1, p2}, Landroidx/lifecycle/viewmodel/compose/k;->h(Landroidx/lifecycle/m1;Ljava/lang/String;Landroidx/compose/runtime/saveable/d0;Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/e5;

    .line 55
    move-result-object p0

    .line 56
    new-instance p1, Landroidx/lifecycle/viewmodel/compose/k$c;

    .line 58
    invoke-direct {p1, p0}, Landroidx/lifecycle/viewmodel/compose/k$c;-><init>(Landroidx/compose/runtime/e5;)V

    .line 61
    return-object p1
.end method

.method public static final q(Landroidx/lifecycle/m1;Landroidx/compose/runtime/saveable/d0;Lkotlin/jvm/functions/Function0;)Lkotlin/properties/PropertyDelegateProvider;
    .locals 1
    .param p0    # Landroidx/lifecycle/m1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/runtime/saveable/d0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/lifecycle/viewmodel/compose/e;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "M::",
            "Landroidx/compose/runtime/e5<",
            "TT;>;>(",
            "Landroidx/lifecycle/m1;",
            "Landroidx/compose/runtime/saveable/d0<",
            "TT;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/jvm/functions/Function0<",
            "+TM;>;)",
            "Lkotlin/properties/PropertyDelegateProvider<",
            "Ljava/lang/Object;",
            "Lkotlin/properties/ReadWriteProperty<",
            "Ljava/lang/Object;",
            "TT;>;>;"
        }
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "saveableMutableState"
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/lifecycle/viewmodel/compose/i;

    .line 3
    invoke-direct {v0, p0, p1, p2}, Landroidx/lifecycle/viewmodel/compose/i;-><init>(Landroidx/lifecycle/m1;Landroidx/compose/runtime/saveable/d0;Lkotlin/jvm/functions/Function0;)V

    .line 6
    return-object v0
.end method

.method public static r(Landroidx/lifecycle/m1;Landroidx/compose/runtime/saveable/d0;Lkotlin/jvm/functions/Function0;ILjava/lang/Object;)Lkotlin/properties/PropertyDelegateProvider;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p3, p3, 0x1

    .line 3
    if-eqz p3, :cond_0

    .line 5
    invoke-static {}, Landroidx/compose/runtime/saveable/g0;->f()Landroidx/compose/runtime/saveable/d0;

    .line 8
    move-result-object p1

    .line 9
    :cond_0
    new-instance p3, Landroidx/lifecycle/viewmodel/compose/i;

    .line 11
    invoke-direct {p3, p0, p1, p2}, Landroidx/lifecycle/viewmodel/compose/i;-><init>(Landroidx/lifecycle/m1;Landroidx/compose/runtime/saveable/d0;Lkotlin/jvm/functions/Function0;)V

    .line 14
    return-object p3
.end method
