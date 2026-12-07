.class public final Landroidx/compose/runtime/b1;
.super Ljava/lang/Object;
.source "Composition.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0010\u0008\u0001\u0018\u00002\u00020\u0001B%\u0012\n\u0008\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u000f\u0010\n\u001a\u0004\u0018\u00010\u0002\u00a2\u0006\u0004\u0008\n\u0010\u000bR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\n\u0010\u000c\u001a\u0004\u0008\r\u0010\u000b\"\u0004\u0008\u000e\u0010\u000fR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\r\u0010\u0010\u001a\u0004\u0008\u0011\u0010\u0012\"\u0004\u0008\u0013\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010\u0015\u00a8\u0006\u0016"
    }
    d2 = {
        "Landroidx/compose/runtime/b1;",
        "",
        "Landroidx/compose/runtime/tooling/s;",
        "observer",
        "",
        "root",
        "Landroidx/compose/runtime/m0;",
        "parent",
        "<init>",
        "(Landroidx/compose/runtime/tooling/s;ZLandroidx/compose/runtime/m0;)V",
        "a",
        "()Landroidx/compose/runtime/tooling/s;",
        "Landroidx/compose/runtime/tooling/s;",
        "b",
        "d",
        "(Landroidx/compose/runtime/tooling/s;)V",
        "Z",
        "c",
        "()Z",
        "e",
        "(Z)V",
        "Landroidx/compose/runtime/m0;",
        "runtime"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final d:I = 0x8


# instance fields
.field private a:Landroidx/compose/runtime/tooling/s;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private b:Z

.field private final c:Landroidx/compose/runtime/m0;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Landroidx/compose/runtime/tooling/s;ZLandroidx/compose/runtime/m0;)V
    .locals 0
    .param p1    # Landroidx/compose/runtime/tooling/s;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/runtime/m0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Landroidx/compose/runtime/b1;->a:Landroidx/compose/runtime/tooling/s;

    .line 3
    iput-boolean p2, p0, Landroidx/compose/runtime/b1;->b:Z

    .line 4
    iput-object p3, p0, Landroidx/compose/runtime/b1;->c:Landroidx/compose/runtime/m0;

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/compose/runtime/tooling/s;ZLandroidx/compose/runtime/m0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    and-int/lit8 p5, p4, 0x1

    if-eqz p5, :cond_0

    const/4 p1, 0x0

    :cond_0
    and-int/lit8 p4, p4, 0x2

    if-eqz p4, :cond_1

    const/4 p2, 0x0

    .line 5
    :cond_1
    invoke-direct {p0, p1, p2, p3}, Landroidx/compose/runtime/b1;-><init>(Landroidx/compose/runtime/tooling/s;ZLandroidx/compose/runtime/m0;)V

    return-void
.end method


# virtual methods
.method public final a()Landroidx/compose/runtime/tooling/s;
    .locals 2
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/runtime/b1;->b:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/compose/runtime/b1;->a:Landroidx/compose/runtime/tooling/s;

    .line 7
    return-object v0

    .line 8
    :cond_0
    iget-object v0, p0, Landroidx/compose/runtime/b1;->c:Landroidx/compose/runtime/m0;

    .line 10
    invoke-virtual {v0}, Landroidx/compose/runtime/m0;->l()Landroidx/compose/runtime/b1;

    .line 13
    move-result-object v0

    .line 14
    if-eqz v0, :cond_1

    .line 16
    iget-object v0, v0, Landroidx/compose/runtime/b1;->a:Landroidx/compose/runtime/tooling/s;

    .line 18
    goto :goto_0

    .line 19
    :cond_1
    const/4 v0, 0x0

    .line 20
    :goto_0
    iget-object v1, p0, Landroidx/compose/runtime/b1;->a:Landroidx/compose/runtime/tooling/s;

    .line 22
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 25
    move-result v1

    .line 26
    if-nez v1, :cond_2

    .line 28
    iput-object v0, p0, Landroidx/compose/runtime/b1;->a:Landroidx/compose/runtime/tooling/s;

    .line 30
    :cond_2
    return-object v0
.end method

.method public final b()Landroidx/compose/runtime/tooling/s;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/b1;->a:Landroidx/compose/runtime/tooling/s;

    .line 3
    return-object v0
.end method

.method public final c()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/runtime/b1;->b:Z

    .line 3
    return v0
.end method

.method public final d(Landroidx/compose/runtime/tooling/s;)V
    .locals 0
    .param p1    # Landroidx/compose/runtime/tooling/s;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/runtime/b1;->a:Landroidx/compose/runtime/tooling/s;

    .line 3
    return-void
.end method

.method public final e(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/runtime/b1;->b:Z

    .line 3
    return-void
.end method
