.class public final Landroidx/compose/foundation/relocation/h;
.super Landroidx/compose/ui/g0$d;
.source "BringIntoViewRequester.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nBringIntoViewRequester.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BringIntoViewRequester.kt\nandroidx/compose/foundation/relocation/BringIntoViewRequesterNode\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,161:1\n643#2,2:162\n648#2,2:164\n*S KotlinDebug\n*F\n+ 1 BringIntoViewRequester.kt\nandroidx/compose/foundation/relocation/BringIntoViewRequesterNode\n*L\n146#1:162,2\n153#1:164,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0007\n\u0002\u0010\u000b\n\u0002\u0008\u0006\u0008\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u000f\u0010\t\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\t\u0010\u0008J\u0015\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\n\u0010\u0005J\u000f\u0010\u000b\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u0008R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010\rR\u001a\u0010\u0013\u001a\u00020\u000e8\u0016X\u0096D\u00a2\u0006\u000c\n\u0004\u0008\u000f\u0010\u0010\u001a\u0004\u0008\u0011\u0010\u0012\u00a8\u0006\u0014"
    }
    d2 = {
        "Landroidx/compose/foundation/relocation/h;",
        "Landroidx/compose/ui/g0$d;",
        "Landroidx/compose/foundation/relocation/a;",
        "requester",
        "<init>",
        "(Landroidx/compose/foundation/relocation/a;)V",
        "",
        "gc",
        "()V",
        "Pb",
        "hc",
        "Qb",
        "p",
        "Landroidx/compose/foundation/relocation/a;",
        "",
        "q",
        "Z",
        "Ib",
        "()Z",
        "shouldAutoInvalidate",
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
        "SMAP\nBringIntoViewRequester.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BringIntoViewRequester.kt\nandroidx/compose/foundation/relocation/BringIntoViewRequesterNode\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,161:1\n643#2,2:162\n648#2,2:164\n*S KotlinDebug\n*F\n+ 1 BringIntoViewRequester.kt\nandroidx/compose/foundation/relocation/BringIntoViewRequesterNode\n*L\n146#1:162,2\n153#1:164,2\n*E\n"
    }
.end annotation


# static fields
.field public static final r:I = 0x8


# instance fields
.field private p:Landroidx/compose/foundation/relocation/a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final q:Z


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Landroidx/compose/foundation/relocation/a;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/relocation/a;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/g0$d;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/relocation/h;->p:Landroidx/compose/foundation/relocation/a;

    .line 6
    return-void
.end method

.method private final gc()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/relocation/h;->p:Landroidx/compose/foundation/relocation/a;

    .line 3
    instance-of v1, v0, Landroidx/compose/foundation/relocation/d;

    .line 5
    if-eqz v1, :cond_0

    .line 7
    const-string v1, "null cannot be cast to non-null type androidx.compose.foundation.relocation.BringIntoViewRequesterImpl"

    .line 9
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    check-cast v0, Landroidx/compose/foundation/relocation/d;

    .line 14
    invoke-virtual {v0}, Landroidx/compose/foundation/relocation/d;->e()Landroidx/compose/runtime/collection/d;

    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0, p0}, Landroidx/compose/runtime/collection/d;->remove(Ljava/lang/Object;)Z

    .line 21
    :cond_0
    return-void
.end method


# virtual methods
.method public Ib()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/relocation/h;->q:Z

    .line 3
    return v0
.end method

.method public Pb()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/relocation/h;->p:Landroidx/compose/foundation/relocation/a;

    .line 3
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/relocation/h;->hc(Landroidx/compose/foundation/relocation/a;)V

    .line 6
    return-void
.end method

.method public Qb()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/relocation/h;->gc()V

    .line 4
    return-void
.end method

.method public final hc(Landroidx/compose/foundation/relocation/a;)V
    .locals 1
    .param p1    # Landroidx/compose/foundation/relocation/a;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/relocation/h;->gc()V

    .line 4
    instance-of v0, p1, Landroidx/compose/foundation/relocation/d;

    .line 6
    if-eqz v0, :cond_0

    .line 8
    move-object v0, p1

    .line 9
    check-cast v0, Landroidx/compose/foundation/relocation/d;

    .line 11
    invoke-virtual {v0}, Landroidx/compose/foundation/relocation/d;->e()Landroidx/compose/runtime/collection/d;

    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p0}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 18
    :cond_0
    iput-object p1, p0, Landroidx/compose/foundation/relocation/h;->p:Landroidx/compose/foundation/relocation/a;

    .line 20
    return-void
.end method
