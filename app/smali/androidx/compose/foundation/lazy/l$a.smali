.class public final Landroidx/compose/foundation/lazy/l$a;
.super Ljava/lang/Object;
.source "LazyLayoutSemanticState.kt"

# interfaces
.implements Landroidx/compose/foundation/lazy/layout/b2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/lazy/l;->a(Landroidx/compose/foundation/lazy/o1;Z)Landroidx/compose/foundation/lazy/layout/b2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLazyLayoutSemanticState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutSemanticState.kt\nandroidx/compose/foundation/lazy/LazyLayoutSemanticStateKt$LazyLayoutSemanticState$1\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,73:1\n85#2:74\n59#3:75\n54#3:77\n90#4:76\n85#4:78\n*S KotlinDebug\n*F\n+ 1 LazyLayoutSemanticState.kt\nandroidx/compose/foundation/lazy/LazyLayoutSemanticStateKt$LazyLayoutSemanticState$1\n*L\n34#1:74\n65#1:75\n67#1:77\n65#1:76\n67#1:78\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010\u0007\n\u0002\u0008\t*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096@\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u000f\u0010\u0008\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\u0008\u0010\tR\u001b\u0010\u000e\u001a\u00020\u00028BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\n\u0010\u000b\u001a\u0004\u0008\u000c\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000f8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u000f8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0013\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00028VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0015\u0010\rR\u0014\u0010\u0017\u001a\u00020\u00028VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\n\u0010\r\u00a8\u0006\u0018"
    }
    d2 = {
        "androidx/compose/foundation/lazy/l$a",
        "Landroidx/compose/foundation/lazy/layout/b2;",
        "",
        "index",
        "",
        "c",
        "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Landroidx/compose/ui/semantics/d;",
        "e",
        "()Landroidx/compose/ui/semantics/d;",
        "a",
        "Landroidx/compose/runtime/d9;",
        "h",
        "()I",
        "totalItemsCount",
        "",
        "b",
        "()F",
        "scrollOffset",
        "d",
        "maxScrollOffset",
        "f",
        "viewport",
        "contentPadding",
        "foundation"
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
        "SMAP\nLazyLayoutSemanticState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutSemanticState.kt\nandroidx/compose/foundation/lazy/LazyLayoutSemanticStateKt$LazyLayoutSemanticState$1\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,73:1\n85#2:74\n59#3:75\n54#3:77\n90#4:76\n85#4:78\n*S KotlinDebug\n*F\n+ 1 LazyLayoutSemanticState.kt\nandroidx/compose/foundation/lazy/LazyLayoutSemanticStateKt$LazyLayoutSemanticState$1\n*L\n34#1:74\n65#1:75\n67#1:77\n65#1:76\n67#1:78\n*E\n"
    }
.end annotation


# instance fields
.field private final a:Landroidx/compose/runtime/d9;

.field final synthetic b:Landroidx/compose/foundation/lazy/o1;

.field final synthetic c:Z


# direct methods
.method constructor <init>(Landroidx/compose/foundation/lazy/o1;Z)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/lazy/l$a;->b:Landroidx/compose/foundation/lazy/o1;

    .line 3
    iput-boolean p2, p0, Landroidx/compose/foundation/lazy/l$a;->c:Z

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    new-instance p2, Landroidx/compose/foundation/lazy/k;

    .line 10
    invoke-direct {p2, p1}, Landroidx/compose/foundation/lazy/k;-><init>(Landroidx/compose/foundation/lazy/o1;)V

    .line 13
    invoke-static {p2}, Landroidx/compose/runtime/t8;->e(Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/d9;

    .line 16
    move-result-object p1

    .line 17
    iput-object p1, p0, Landroidx/compose/foundation/lazy/l$a;->a:Landroidx/compose/runtime/d9;

    .line 19
    return-void
.end method

.method public static synthetic g(Landroidx/compose/foundation/lazy/o1;)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/lazy/l$a;->i(Landroidx/compose/foundation/lazy/o1;)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private final h()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/l$a;->a:Landroidx/compose/runtime/d9;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Number;

    .line 9
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method private static final i(Landroidx/compose/foundation/lazy/o1;)I
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/o1;->O()Landroidx/compose/foundation/lazy/i0;

    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, Landroidx/compose/foundation/lazy/i0;->d()I

    .line 8
    move-result p0

    .line 9
    return p0
.end method


# virtual methods
.method public a()I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/l$a;->b:Landroidx/compose/foundation/lazy/o1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/o1;->O()Landroidx/compose/foundation/lazy/i0;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Landroidx/compose/foundation/lazy/i0;->g()I

    .line 10
    move-result v0

    .line 11
    iget-object v1, p0, Landroidx/compose/foundation/lazy/l$a;->b:Landroidx/compose/foundation/lazy/o1;

    .line 13
    invoke-virtual {v1}, Landroidx/compose/foundation/lazy/o1;->O()Landroidx/compose/foundation/lazy/i0;

    .line 16
    move-result-object v1

    .line 17
    invoke-interface {v1}, Landroidx/compose/foundation/lazy/i0;->c()I

    .line 20
    move-result v1

    .line 21
    add-int/2addr v1, v0

    .line 22
    return v1
.end method

.method public b()F
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/l$a;->b:Landroidx/compose/foundation/lazy/o1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/o1;->I()I

    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Landroidx/compose/foundation/lazy/l$a;->b:Landroidx/compose/foundation/lazy/o1;

    .line 9
    invoke-virtual {v1}, Landroidx/compose/foundation/lazy/o1;->J()I

    .line 12
    move-result v1

    .line 13
    invoke-static {v0, v1}, Landroidx/compose/foundation/lazy/layout/c2;->b(II)F

    .line 16
    move-result v0

    .line 17
    return v0
.end method

.method public c(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/l$a;->b:Landroidx/compose/foundation/lazy/o1;

    .line 3
    const/4 v4, 0x2

    .line 4
    const/4 v5, 0x0

    .line 5
    const/4 v2, 0x0

    .line 6
    move v1, p1

    .line 7
    move-object v3, p2

    .line 8
    invoke-static/range {v0 .. v5}, Landroidx/compose/foundation/lazy/o1;->k0(Landroidx/compose/foundation/lazy/o1;IILkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 11
    move-result-object p1

    .line 12
    sget-object p2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 14
    if-ne p1, p2, :cond_0

    .line 16
    return-object p1

    .line 17
    :cond_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 19
    return-object p1
.end method

.method public d()F
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/l$a;->b:Landroidx/compose/foundation/lazy/o1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/o1;->I()I

    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Landroidx/compose/foundation/lazy/l$a;->b:Landroidx/compose/foundation/lazy/o1;

    .line 9
    invoke-virtual {v1}, Landroidx/compose/foundation/lazy/o1;->J()I

    .line 12
    move-result v1

    .line 13
    iget-object v2, p0, Landroidx/compose/foundation/lazy/l$a;->b:Landroidx/compose/foundation/lazy/o1;

    .line 15
    invoke-virtual {v2}, Landroidx/compose/foundation/lazy/o1;->g()Z

    .line 18
    move-result v2

    .line 19
    invoke-static {v0, v1, v2}, Landroidx/compose/foundation/lazy/layout/c2;->a(IIZ)F

    .line 22
    move-result v0

    .line 23
    return v0
.end method

.method public e()Landroidx/compose/ui/semantics/d;
    .locals 3

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/lazy/l$a;->c:Z

    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_0

    .line 6
    new-instance v0, Landroidx/compose/ui/semantics/d;

    .line 8
    invoke-direct {p0}, Landroidx/compose/foundation/lazy/l$a;->h()I

    .line 11
    move-result v2

    .line 12
    invoke-direct {v0, v2, v1}, Landroidx/compose/ui/semantics/d;-><init>(II)V

    .line 15
    return-object v0

    .line 16
    :cond_0
    new-instance v0, Landroidx/compose/ui/semantics/d;

    .line 18
    invoke-direct {p0}, Landroidx/compose/foundation/lazy/l$a;->h()I

    .line 21
    move-result v2

    .line 22
    invoke-direct {v0, v1, v2}, Landroidx/compose/ui/semantics/d;-><init>(II)V

    .line 25
    return-object v0
.end method

.method public f()I
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/l$a;->b:Landroidx/compose/foundation/lazy/o1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/o1;->O()Landroidx/compose/foundation/lazy/i0;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Landroidx/compose/foundation/lazy/i0;->a()Landroidx/compose/foundation/gestures/u3;

    .line 10
    move-result-object v0

    .line 11
    sget-object v1, Landroidx/compose/foundation/gestures/u3;->Vertical:Landroidx/compose/foundation/gestures/u3;

    .line 13
    if-ne v0, v1, :cond_0

    .line 15
    iget-object v0, p0, Landroidx/compose/foundation/lazy/l$a;->b:Landroidx/compose/foundation/lazy/o1;

    .line 17
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/o1;->O()Landroidx/compose/foundation/lazy/i0;

    .line 20
    move-result-object v0

    .line 21
    invoke-interface {v0}, Landroidx/compose/foundation/lazy/i0;->b()J

    .line 24
    move-result-wide v0

    .line 25
    const-wide v2, 0xffffffffL

    .line 30
    and-long/2addr v0, v2

    .line 31
    :goto_0
    long-to-int v0, v0

    .line 32
    return v0

    .line 33
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/lazy/l$a;->b:Landroidx/compose/foundation/lazy/o1;

    .line 35
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/o1;->O()Landroidx/compose/foundation/lazy/i0;

    .line 38
    move-result-object v0

    .line 39
    invoke-interface {v0}, Landroidx/compose/foundation/lazy/i0;->b()J

    .line 42
    move-result-wide v0

    .line 43
    const/16 v2, 0x20

    .line 45
    shr-long/2addr v0, v2

    .line 46
    goto :goto_0
.end method
