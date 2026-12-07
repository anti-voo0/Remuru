.class public final Landroidx/compose/animation/q1;
.super Ljava/lang/Object;
.source "SharedTransitionScope.kt"

# interfaces
.implements Landroidx/compose/animation/b2$c;


# annotations
.annotation build Landroidx/compose/runtime/z2;
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000b\u0008\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0008\u0010\t\u001a\u0004\u0008\u0008\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000b\u0010\u000c\u001a\u0004\u0008\r\u0010\u000e\u00a8\u0006\u000f"
    }
    d2 = {
        "Landroidx/compose/animation/q1;",
        "Landroidx/compose/animation/b2$c;",
        "Landroidx/compose/ui/layout/n;",
        "contentScale",
        "Landroidx/compose/ui/e;",
        "alignment",
        "<init>",
        "(Landroidx/compose/ui/layout/n;Landroidx/compose/ui/e;)V",
        "b",
        "Landroidx/compose/ui/layout/n;",
        "()Landroidx/compose/ui/layout/n;",
        "c",
        "Landroidx/compose/ui/e;",
        "a",
        "()Landroidx/compose/ui/e;",
        "animation"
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
.field public static final d:I


# instance fields
.field private final b:Landroidx/compose/ui/layout/n;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Landroidx/compose/ui/e;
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

.method public constructor <init>(Landroidx/compose/ui/layout/n;Landroidx/compose/ui/e;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/layout/n;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/e;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/animation/q1;->b:Landroidx/compose/ui/layout/n;

    .line 6
    iput-object p2, p0, Landroidx/compose/animation/q1;->c:Landroidx/compose/ui/e;

    .line 8
    return-void
.end method


# virtual methods
.method public final a()Landroidx/compose/ui/e;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/q1;->c:Landroidx/compose/ui/e;

    .line 3
    return-object v0
.end method

.method public final b()Landroidx/compose/ui/layout/n;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/q1;->b:Landroidx/compose/ui/layout/n;

    .line 3
    return-object v0
.end method
