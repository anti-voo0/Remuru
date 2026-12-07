.class final Landroidx/compose/runtime/retain/e0;
.super Ljava/lang/Object;
.source "RetainedValuesStoreRegistry.kt"

# interfaces
.implements Landroidx/compose/runtime/retain/p;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0002\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0003J\u000f\u0010\u0008\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0008\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\t\u0010\u0003R\u0017\u0010\u000e\u001a\u00020\n8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0006\u0010\u000b\u001a\u0004\u0008\u000c\u0010\r\u00a8\u0006\u000f"
    }
    d2 = {
        "Landroidx/compose/runtime/retain/e0;",
        "Landroidx/compose/runtime/retain/p;",
        "<init>",
        "()V",
        "",
        "c",
        "a",
        "d",
        "b",
        "e",
        "Landroidx/compose/runtime/retain/b0;",
        "Landroidx/compose/runtime/retain/b0;",
        "f",
        "()Landroidx/compose/runtime/retain/b0;",
        "retainedValuesStoreRegistry",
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


# instance fields
.field private final a:Landroidx/compose/runtime/retain/b0;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Landroidx/compose/runtime/retain/b0;

    .line 6
    invoke-direct {v0}, Landroidx/compose/runtime/retain/b0;-><init>()V

    .line 9
    iput-object v0, p0, Landroidx/compose/runtime/retain/e0;->a:Landroidx/compose/runtime/retain/b0;

    .line 11
    return-void
.end method


# virtual methods
.method public a()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public b()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/retain/e0;->a:Landroidx/compose/runtime/retain/b0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/retain/b0;->g()V

    .line 6
    return-void
.end method

.method public c()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public d()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public e()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/retain/e0;->a:Landroidx/compose/runtime/retain/b0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/retain/b0;->g()V

    .line 6
    return-void
.end method

.method public final f()Landroidx/compose/runtime/retain/b0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/retain/e0;->a:Landroidx/compose/runtime/retain/b0;

    .line 3
    return-object v0
.end method
