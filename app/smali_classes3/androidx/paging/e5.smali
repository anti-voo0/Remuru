.class public final Landroidx/paging/e5;
.super Landroidx/paging/r2;
.source "SnapshotPagedList.jvmAndAndroid.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Landroidx/paging/r2<",
        "TT;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0005\n\u0002\u0010\u000b\n\u0002\u0008\u000c\u0008\u0000\u0018\u0000*\u0008\u0008\u0000\u0010\u0002*\u00020\u00012\u0008\u0012\u0004\u0012\u00028\u00000\u0003B\u0015\u0012\u000c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u000f\u0010\u0008\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\u0008\u0010\tJ)\u0010\u000e\u001a\u00020\u00072\u0018\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000c\u0012\u0004\u0012\u00020\u00070\nH\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010\u0015R\u001a\u0010\u001b\u001a\u00020\u00168\u0016X\u0096D\u00a2\u0006\u000c\n\u0004\u0008\u0017\u0010\u0018\u001a\u0004\u0008\u0019\u0010\u001aR\u001a\u0010\u001e\u001a\u00020\u00168\u0016X\u0096D\u00a2\u0006\u000c\n\u0004\u0008\u001c\u0010\u0018\u001a\u0004\u0008\u001d\u0010\u001aR\u0016\u0010!\u001a\u0004\u0018\u00010\u00018VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u001f\u0010 \u00a8\u0006\""
    }
    d2 = {
        "Landroidx/paging/e5;",
        "",
        "T",
        "Landroidx/paging/r2;",
        "pagedList",
        "<init>",
        "(Landroidx/paging/r2;)V",
        "",
        "F",
        "()V",
        "Lkotlin/Function2;",
        "Landroidx/paging/r1;",
        "Landroidx/paging/o1;",
        "callback",
        "G",
        "(Lkotlin/jvm/functions/Function2;)V",
        "",
        "index",
        "n0",
        "(I)V",
        "k",
        "Landroidx/paging/r2;",
        "",
        "l",
        "Z",
        "j0",
        "()Z",
        "isImmutable",
        "m",
        "i0",
        "isDetached",
        "S",
        "()Ljava/lang/Object;",
        "lastKey",
        "paging-common"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final k:Landroidx/paging/r2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/r2<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final l:Z

.field private final m:Z


# direct methods
.method public constructor <init>(Landroidx/paging/r2;)V
    .locals 7
    .param p1    # Landroidx/paging/r2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/r2<",
            "TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "pagedList"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p1}, Landroidx/paging/r2;->X()Landroidx/paging/w3;

    .line 9
    move-result-object v2

    .line 10
    invoke-virtual {p1}, Landroidx/paging/r2;->M()Lkotlinx/coroutines/r0;

    .line 13
    move-result-object v3

    .line 14
    invoke-virtual {p1}, Landroidx/paging/r2;->U()Lkotlinx/coroutines/m0;

    .line 17
    move-result-object v4

    .line 18
    invoke-virtual {p1}, Landroidx/paging/r2;->h0()Landroidx/paging/a3;

    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, Landroidx/paging/a3;->S()Landroidx/paging/a3;

    .line 25
    move-result-object v5

    .line 26
    invoke-virtual {p1}, Landroidx/paging/r2;->J()Landroidx/paging/r2$e;

    .line 29
    move-result-object v6

    .line 30
    move-object v1, p0

    .line 31
    invoke-direct/range {v1 .. v6}, Landroidx/paging/r2;-><init>(Landroidx/paging/w3;Lkotlinx/coroutines/r0;Lkotlinx/coroutines/m0;Landroidx/paging/a3;Landroidx/paging/r2$e;)V

    .line 34
    iput-object p1, v1, Landroidx/paging/e5;->k:Landroidx/paging/r2;

    .line 36
    const/4 p1, 0x1

    .line 37
    iput-boolean p1, v1, Landroidx/paging/e5;->l:Z

    .line 39
    iput-boolean p1, v1, Landroidx/paging/e5;->m:Z

    .line 41
    return-void
.end method


# virtual methods
.method public F()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public G(Lkotlin/jvm/functions/Function2;)V
    .locals 1
    .param p1    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/paging/r1;",
            "-",
            "Landroidx/paging/o1;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "callback"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    return-void
.end method

.method public S()Ljava/lang/Object;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/e5;->k:Landroidx/paging/r2;

    .line 3
    invoke-virtual {v0}, Landroidx/paging/r2;->S()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public i0()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/paging/e5;->m:Z

    .line 3
    return v0
.end method

.method public j0()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/paging/e5;->l:Z

    .line 3
    return v0
.end method

.method public n0(I)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method
