.class public interface abstract Landroidx/compose/runtime/v5;
.super Ljava/lang/Object;
.source "PausableComposition.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0000\u0008v\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u000f\u0010\u0008\u001a\u00020\u0007H&\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H&\u00a2\u0006\u0004\u0008\n\u0010\tR\u0014\u0010\r\u001a\u00020\u00048&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u000b\u0010\u000cR\u0014\u0010\u000f\u001a\u00020\u00048&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u000e\u0010\u000cR\u0014\u0010\u0010\u001a\u00020\u00048&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0010\u0010\u000c\u0082\u0001\u0001\u0011\u00f8\u0001\u0000\u0082\u0002\u0006\n\u0004\u0008!0\u0001\u00a8\u0006\u0012\u00c0\u0006\u0001"
    }
    d2 = {
        "Landroidx/compose/runtime/v5;",
        "",
        "Landroidx/compose/runtime/p7;",
        "shouldPause",
        "",
        "c",
        "(Landroidx/compose/runtime/p7;)Z",
        "",
        "apply",
        "()V",
        "cancel",
        "b",
        "()Z",
        "isComplete",
        "d",
        "isApplied",
        "isCancelled",
        "Landroidx/compose/runtime/w5;",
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


# virtual methods
.method public abstract apply()V
.end method

.method public abstract b()Z
.end method

.method public abstract c(Landroidx/compose/runtime/p7;)Z
    .param p1    # Landroidx/compose/runtime/p7;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method

.method public abstract cancel()V
.end method

.method public abstract d()Z
.end method

.method public abstract isCancelled()Z
.end method
