.class public final Landroidx/compose/runtime/l7;
.super Landroidx/compose/runtime/y3;
.source "LinkComposer.kt"

# interfaces
.implements Landroidx/compose/runtime/m7;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "Landroidx/compose/runtime/l7;",
        "Landroidx/compose/runtime/y3;",
        "Landroidx/compose/runtime/m7;",
        "Landroidx/compose/runtime/f7;",
        "wrapped",
        "Landroidx/compose/runtime/composer/linkbuffer/k;",
        "after",
        "<init>",
        "(Landroidx/compose/runtime/f7;Landroidx/compose/runtime/composer/linkbuffer/k;)V",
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


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Landroidx/compose/runtime/f7;Landroidx/compose/runtime/composer/linkbuffer/k;)V
    .locals 0
    .param p1    # Landroidx/compose/runtime/f7;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/composer/linkbuffer/k;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/compose/runtime/y3;-><init>(Landroidx/compose/runtime/f7;Landroidx/compose/runtime/composer/linkbuffer/k;)V

    .line 4
    return-void
.end method
