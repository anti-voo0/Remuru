.class final Landroidx/compose/runtime/retain/k;
.super Ljava/lang/Object;
.source "LocalRetainedValuesStore.kt"

# interfaces
.implements Landroidx/compose/runtime/f7;


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLocalRetainedValuesStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocalRetainedValuesStore.kt\nandroidx/compose/runtime/retain/RetainContentPresenceIndicator\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,128:1\n85#2:129\n117#2,2:130\n*S KotlinDebug\n*F\n+ 1 LocalRetainedValuesStore.kt\nandroidx/compose/runtime/retain/RetainContentPresenceIndicator\n*L\n99#1:129\n99#1:130,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u000c\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\nJ\u000f\u0010\u000c\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\r\u0010\u000eR+\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00048F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008\u0010\u0010\u0011\u001a\u0004\u0008\u0010\u0010\u0012\"\u0004\u0008\u0013\u0010\u0014R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0016\u0010\u0017R(\u0010\u001e\u001a\u0004\u0018\u00010\u00192\u0008\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0002@BX\u0082\u000e\u00a2\u0006\u000c\n\u0004\u0008\u0013\u0010\u001b\"\u0004\u0008\u001c\u0010\u001d\u00a8\u0006\u001f"
    }
    d2 = {
        "Landroidx/compose/runtime/retain/k;",
        "Landroidx/compose/runtime/f7;",
        "Landroidx/compose/runtime/retain/z;",
        "store",
        "Landroidx/compose/runtime/h0;",
        "composer",
        "<init>",
        "(Landroidx/compose/runtime/retain/z;Landroidx/compose/runtime/h0;)V",
        "",
        "j",
        "()V",
        "w",
        "q",
        "a",
        "Landroidx/compose/runtime/retain/z;",
        "<set-?>",
        "b",
        "Landroidx/compose/runtime/e5;",
        "()Landroidx/compose/runtime/h0;",
        "d",
        "(Landroidx/compose/runtime/h0;)V",
        "",
        "c",
        "Z",
        "didEnterComposition",
        "Landroidx/compose/runtime/m;",
        "value",
        "Landroidx/compose/runtime/m;",
        "e",
        "(Landroidx/compose/runtime/m;)V",
        "enterCompositionCancellationHandle",
        "runtime-retain"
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
        "SMAP\nLocalRetainedValuesStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocalRetainedValuesStore.kt\nandroidx/compose/runtime/retain/RetainContentPresenceIndicator\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,128:1\n85#2:129\n117#2,2:130\n*S KotlinDebug\n*F\n+ 1 LocalRetainedValuesStore.kt\nandroidx/compose/runtime/retain/RetainContentPresenceIndicator\n*L\n99#1:129\n99#1:130,2\n*E\n"
    }
.end annotation


# instance fields
.field private final a:Landroidx/compose/runtime/retain/z;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private c:Z

.field private d:Landroidx/compose/runtime/m;
    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/compose/runtime/retain/z;Landroidx/compose/runtime/h0;)V
    .locals 1
    .param p1    # Landroidx/compose/runtime/retain/z;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/runtime/retain/k;->a:Landroidx/compose/runtime/retain/z;

    .line 6
    const/4 p1, 0x0

    .line 7
    const/4 v0, 0x2

    .line 8
    invoke-static {p2, p1, v0, p1}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 11
    move-result-object p1

    .line 12
    iput-object p1, p0, Landroidx/compose/runtime/retain/k;->b:Landroidx/compose/runtime/e5;

    .line 14
    return-void
.end method

.method public static synthetic a(Landroidx/compose/runtime/retain/k;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/runtime/retain/k;->c(Landroidx/compose/runtime/retain/k;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final c(Landroidx/compose/runtime/retain/k;)Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/compose/runtime/retain/k;->c:Z

    .line 4
    iget-object p0, p0, Landroidx/compose/runtime/retain/k;->a:Landroidx/compose/runtime/retain/z;

    .line 6
    invoke-interface {p0}, Landroidx/compose/runtime/retain/z;->b()V

    .line 9
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    return-object p0
.end method

.method private final e(Landroidx/compose/runtime/m;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/retain/k;->d:Landroidx/compose/runtime/m;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0}, Landroidx/compose/runtime/m;->cancel()V

    .line 8
    :cond_0
    iput-object p1, p0, Landroidx/compose/runtime/retain/k;->d:Landroidx/compose/runtime/m;

    .line 10
    return-void
.end method


# virtual methods
.method public final b()Landroidx/compose/runtime/h0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/retain/k;->b:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/runtime/h0;

    .line 9
    return-object v0
.end method

.method public final d(Landroidx/compose/runtime/h0;)V
    .locals 1
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/retain/k;->b:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method public j()V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/runtime/retain/k;->b()Landroidx/compose/runtime/h0;

    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Landroidx/compose/runtime/retain/j;

    .line 7
    invoke-direct {v1, p0}, Landroidx/compose/runtime/retain/j;-><init>(Landroidx/compose/runtime/retain/k;)V

    .line 10
    invoke-interface {v0, v1}, Landroidx/compose/runtime/h0;->j(Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/m;

    .line 13
    move-result-object v0

    .line 14
    invoke-direct {p0, v0}, Landroidx/compose/runtime/retain/k;->e(Landroidx/compose/runtime/m;)V

    .line 17
    return-void
.end method

.method public q()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/retain/k;->d:Landroidx/compose/runtime/m;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0}, Landroidx/compose/runtime/m;->cancel()V

    .line 8
    :cond_0
    return-void
.end method

.method public w()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/retain/k;->d:Landroidx/compose/runtime/m;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0}, Landroidx/compose/runtime/m;->cancel()V

    .line 8
    :cond_0
    iget-boolean v0, p0, Landroidx/compose/runtime/retain/k;->c:Z

    .line 10
    if-eqz v0, :cond_1

    .line 12
    iget-object v0, p0, Landroidx/compose/runtime/retain/k;->a:Landroidx/compose/runtime/retain/z;

    .line 14
    invoke-interface {v0}, Landroidx/compose/runtime/retain/z;->a()V

    .line 17
    const/4 v0, 0x0

    .line 18
    iput-boolean v0, p0, Landroidx/compose/runtime/retain/k;->c:Z

    .line 20
    :cond_1
    return-void
.end method
