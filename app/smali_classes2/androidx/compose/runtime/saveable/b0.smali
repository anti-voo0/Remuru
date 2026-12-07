.class public final Landroidx/compose/runtime/saveable/b0;
.super Ljava/lang/Object;
.source "SaveableStateRegistryWrapper.kt"

# interfaces
.implements Landroidx/compose/runtime/saveable/w;
.implements Landroidx/savedstate/m;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSaveableStateRegistryWrapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SaveableStateRegistryWrapper.kt\nandroidx/compose/runtime/saveable/SaveableStateRegistryWrapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 SavedState.android.kt\nandroidx/savedstate/SavedStateKt__SavedState_androidKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 6 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n+ 7 SavedState.android.kt\nandroidx/savedstate/SavedStateKt__SavedState_androidKt$savedState$1\n*L\n1#1,109:1\n1#2:110\n1#2:130\n27#3:111\n46#3:112\n32#3,4:113\n31#3,7:123\n126#4:117\n153#4,3:118\n37#5,2:121\n106#6:131\n90#6:133\n46#7:132\n*S KotlinDebug\n*F\n+ 1 SaveableStateRegistryWrapper.kt\nandroidx/compose/runtime/saveable/SaveableStateRegistryWrapper\n*L\n96#1:130\n96#1:111\n96#1:112\n96#1:113,4\n96#1:123,7\n96#1:117\n96#1:118,3\n96#1:121,2\n96#1:131\n98#1:133\n96#1:132\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010$\n\u0002\u0010 \n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0001\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u001f\u0010\r\u001a\u00020\u000c2\u000e\u0010\u000b\u001a\n\u0018\u00010\tj\u0004\u0018\u0001`\nH\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0096\u0001\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J(\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u000f2\u000e\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0014H\u0096\u0001\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0018\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0011H\u0096\u0001\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ$\u0010\u001f\u001a\u0016\u0012\u0004\u0012\u00020\u000f\u0012\u000c\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u001e0\u001dH\u0096\u0001\u00a2\u0006\u0004\u0008\u001f\u0010 R\u0018\u0010\"\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0017\u0010!R\u0018\u0010$\u001a\u0004\u0018\u00010\u000c8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001f\u0010#R\u0014\u0010\'\u001a\u00020\u000c8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008%\u0010&R\u0014\u0010)\u001a\u00020\u00068VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008(\u0010\u0008R\u0014\u0010-\u001a\u00020*8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008+\u0010,\u00a8\u0006."
    }
    d2 = {
        "Landroidx/compose/runtime/saveable/b0;",
        "Landroidx/compose/runtime/saveable/w;",
        "Landroidx/savedstate/m;",
        "base",
        "<init>",
        "(Landroidx/compose/runtime/saveable/w;)V",
        "Landroidx/lifecycle/q0;",
        "i",
        "()Landroidx/lifecycle/q0;",
        "Landroid/os/Bundle;",
        "Landroidx/savedstate/SavedState;",
        "savedState",
        "Landroidx/savedstate/l;",
        "h",
        "(Landroid/os/Bundle;)Landroidx/savedstate/l;",
        "",
        "key",
        "",
        "f",
        "(Ljava/lang/String;)Ljava/lang/Object;",
        "Lkotlin/Function0;",
        "valueProvider",
        "Landroidx/compose/runtime/saveable/w$a;",
        "b",
        "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/saveable/w$a;",
        "value",
        "",
        "a",
        "(Ljava/lang/Object;)Z",
        "",
        "",
        "c",
        "()Ljava/util/Map;",
        "Landroidx/lifecycle/q0;",
        "_lifecycle",
        "Landroidx/savedstate/l;",
        "_controller",
        "g",
        "()Landroidx/savedstate/l;",
        "controller",
        "getLifecycle",
        "lifecycle",
        "Landroidx/savedstate/j;",
        "getSavedStateRegistry",
        "()Landroidx/savedstate/j;",
        "savedStateRegistry",
        "runtime-saveable"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nSaveableStateRegistryWrapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SaveableStateRegistryWrapper.kt\nandroidx/compose/runtime/saveable/SaveableStateRegistryWrapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 SavedState.android.kt\nandroidx/savedstate/SavedStateKt__SavedState_androidKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 6 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n+ 7 SavedState.android.kt\nandroidx/savedstate/SavedStateKt__SavedState_androidKt$savedState$1\n*L\n1#1,109:1\n1#2:110\n1#2:130\n27#3:111\n46#3:112\n32#3,4:113\n31#3,7:123\n126#4:117\n153#4,3:118\n37#5,2:121\n106#6:131\n90#6:133\n46#7:132\n*S KotlinDebug\n*F\n+ 1 SaveableStateRegistryWrapper.kt\nandroidx/compose/runtime/saveable/SaveableStateRegistryWrapper\n*L\n96#1:130\n96#1:111\n96#1:112\n96#1:113,4\n96#1:123,7\n96#1:117\n96#1:118,3\n96#1:121,2\n96#1:131\n98#1:133\n96#1:132\n*E\n"
    }
.end annotation


# static fields
.field public static final d:I = 0x8


# instance fields
.field private final synthetic a:Landroidx/compose/runtime/saveable/w;

.field private b:Landroidx/lifecycle/q0;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private c:Landroidx/savedstate/l;
    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Landroidx/compose/runtime/saveable/w;)V
    .locals 2
    .param p1    # Landroidx/compose/runtime/saveable/w;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/runtime/saveable/b0;->a:Landroidx/compose/runtime/saveable/w;

    .line 6
    const-string v0, "androidx.savedstate.SavedStateRegistry"

    .line 8
    invoke-interface {p1, v0}, Landroidx/compose/runtime/saveable/w;->f(Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    move-result-object p1

    .line 12
    instance-of v1, p1, Landroid/os/Bundle;

    .line 14
    if-eqz v1, :cond_0

    .line 16
    check-cast p1, Landroid/os/Bundle;

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 p1, 0x0

    .line 20
    :goto_0
    if-eqz p1, :cond_1

    .line 22
    invoke-direct {p0, p1}, Landroidx/compose/runtime/saveable/b0;->h(Landroid/os/Bundle;)Landroidx/savedstate/l;

    .line 25
    :cond_1
    new-instance p1, Landroidx/compose/runtime/saveable/a0;

    .line 27
    invoke-direct {p1, p0}, Landroidx/compose/runtime/saveable/a0;-><init>(Landroidx/compose/runtime/saveable/b0;)V

    .line 30
    invoke-virtual {p0, v0, p1}, Landroidx/compose/runtime/saveable/b0;->b(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/saveable/w$a;

    .line 33
    return-void
.end method

.method public static synthetic d(Landroidx/compose/runtime/saveable/b0;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/runtime/saveable/b0;->e(Landroidx/compose/runtime/saveable/b0;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final e(Landroidx/compose/runtime/saveable/b0;)Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/runtime/saveable/b0;->c:Landroidx/savedstate/l;

    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p0, :cond_1

    .line 6
    invoke-static {}, Lkotlin/collections/MapsKt;->z()Ljava/util/Map;

    .line 9
    const/4 v1, 0x0

    .line 10
    new-array v1, v1, [Lkotlin/Pair;

    .line 12
    array-length v2, v1

    .line 13
    invoke-static {v1, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 16
    move-result-object v1

    .line 17
    check-cast v1, [Lkotlin/Pair;

    .line 19
    invoke-static {v1}, Landroidx/core/os/e;->b([Lkotlin/Pair;)Landroid/os/Bundle;

    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {p0, v1}, Landroidx/savedstate/l;->e(Landroid/os/Bundle;)V

    .line 26
    invoke-virtual {v1}, Landroid/os/BaseBundle;->isEmpty()Z

    .line 29
    move-result p0

    .line 30
    if-eqz p0, :cond_0

    .line 32
    return-object v0

    .line 33
    :cond_0
    return-object v1

    .line 34
    :cond_1
    return-object v0
.end method

.method private final g()Landroidx/savedstate/l;
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Landroidx/compose/runtime/saveable/b0;->h(Landroid/os/Bundle;)Landroidx/savedstate/l;

    .line 5
    move-result-object v0

    .line 6
    return-object v0
.end method

.method private final h(Landroid/os/Bundle;)Landroidx/savedstate/l;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/saveable/b0;->c:Landroidx/savedstate/l;

    .line 3
    if-nez v0, :cond_0

    .line 5
    sget-object v0, Landroidx/savedstate/l;->c:Landroidx/savedstate/l$a;

    .line 7
    invoke-virtual {v0, p0}, Landroidx/savedstate/l$a;->b(Landroidx/savedstate/m;)Landroidx/savedstate/l;

    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Landroidx/compose/runtime/saveable/b0;->c:Landroidx/savedstate/l;

    .line 13
    invoke-virtual {v0, p1}, Landroidx/savedstate/l;->d(Landroid/os/Bundle;)V

    .line 16
    :cond_0
    return-object v0
.end method

.method private final i()Landroidx/lifecycle/q0;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/saveable/b0;->b:Landroidx/lifecycle/q0;

    .line 3
    if-nez v0, :cond_0

    .line 5
    sget-object v0, Landroidx/lifecycle/q0;->k:Landroidx/lifecycle/q0$a;

    .line 7
    invoke-virtual {v0, p0}, Landroidx/lifecycle/q0$a;->a(Landroidx/lifecycle/o0;)Landroidx/lifecycle/q0;

    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Landroidx/compose/runtime/saveable/b0;->b:Landroidx/lifecycle/q0;

    .line 13
    :cond_0
    return-object v0
.end method


# virtual methods
.method public a(Ljava/lang/Object;)Z
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/saveable/b0;->a:Landroidx/compose/runtime/saveable/w;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/saveable/w;->a(Ljava/lang/Object;)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public b(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/saveable/w$a;
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lkotlin/jvm/functions/Function0<",
            "+",
            "Ljava/lang/Object;",
            ">;)",
            "Landroidx/compose/runtime/saveable/w$a;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/saveable/b0;->a:Landroidx/compose/runtime/saveable/w;

    .line 3
    invoke-interface {v0, p1, p2}, Landroidx/compose/runtime/saveable/w;->b(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/saveable/w$a;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public c()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/saveable/b0;->a:Landroidx/compose/runtime/saveable/w;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/saveable/w;->c()Ljava/util/Map;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public f(Ljava/lang/String;)Ljava/lang/Object;
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/saveable/b0;->a:Landroidx/compose/runtime/saveable/w;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/saveable/w;->f(Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public getLifecycle()Landroidx/lifecycle/d0;
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/runtime/saveable/b0;->i()Landroidx/lifecycle/q0;

    move-result-object v0

    return-object v0
.end method

.method public getLifecycle()Landroidx/lifecycle/q0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Landroidx/compose/runtime/saveable/b0;->i()Landroidx/lifecycle/q0;

    move-result-object v0

    return-object v0
.end method

.method public getSavedStateRegistry()Landroidx/savedstate/j;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Landroidx/compose/runtime/saveable/b0;->h(Landroid/os/Bundle;)Landroidx/savedstate/l;

    .line 5
    move-result-object v0

    .line 6
    invoke-virtual {v0}, Landroidx/savedstate/l;->b()Landroidx/savedstate/j;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method
