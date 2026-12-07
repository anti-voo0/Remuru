.class public Landroidx/compose/runtime/y3;
.super Ljava/lang/Object;
.source "LinkComposer.kt"

# interfaces
.implements Landroidx/compose/runtime/g7;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000e\u0008\u0011\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0008\u0010\t\u001a\u0004\u0008\u0008\u0010\n\"\u0004\u0008\u000b\u0010\u000cR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u000b\u0010\r\u001a\u0004\u0008\u000e\u0010\u000f\"\u0004\u0008\u0010\u0010\u0011\u00a8\u0006\u0012"
    }
    d2 = {
        "Landroidx/compose/runtime/y3;",
        "Landroidx/compose/runtime/g7;",
        "Landroidx/compose/runtime/f7;",
        "wrapped",
        "Landroidx/compose/runtime/composer/linkbuffer/k;",
        "after",
        "<init>",
        "(Landroidx/compose/runtime/f7;Landroidx/compose/runtime/composer/linkbuffer/k;)V",
        "a",
        "Landroidx/compose/runtime/f7;",
        "()Landroidx/compose/runtime/f7;",
        "b",
        "(Landroidx/compose/runtime/f7;)V",
        "Landroidx/compose/runtime/composer/linkbuffer/k;",
        "c",
        "()Landroidx/compose/runtime/composer/linkbuffer/k;",
        "d",
        "(Landroidx/compose/runtime/composer/linkbuffer/k;)V",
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
.field public static final c:I = 0x8


# instance fields
.field private a:Landroidx/compose/runtime/f7;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private b:Landroidx/compose/runtime/composer/linkbuffer/k;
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
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/runtime/y3;->a:Landroidx/compose/runtime/f7;

    .line 6
    iput-object p2, p0, Landroidx/compose/runtime/y3;->b:Landroidx/compose/runtime/composer/linkbuffer/k;

    .line 8
    return-void
.end method


# virtual methods
.method public a()Landroidx/compose/runtime/f7;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/y3;->a:Landroidx/compose/runtime/f7;

    .line 3
    return-object v0
.end method

.method public b(Landroidx/compose/runtime/f7;)V
    .locals 0
    .param p1    # Landroidx/compose/runtime/f7;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/runtime/y3;->a:Landroidx/compose/runtime/f7;

    .line 3
    return-void
.end method

.method public final c()Landroidx/compose/runtime/composer/linkbuffer/k;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/y3;->b:Landroidx/compose/runtime/composer/linkbuffer/k;

    .line 3
    return-object v0
.end method

.method public final d(Landroidx/compose/runtime/composer/linkbuffer/k;)V
    .locals 0
    .param p1    # Landroidx/compose/runtime/composer/linkbuffer/k;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/runtime/y3;->b:Landroidx/compose/runtime/composer/linkbuffer/k;

    .line 3
    return-void
.end method
