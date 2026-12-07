.class public final Landroidx/compose/foundation/lazy/layout/k3;
.super Ljava/lang/Object;
.source "PrefetchScheduler.android.kt"


# annotations
.annotation build Landroidx/compose/foundation/w2;
.end annotation

.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/foundation/lazy/layout/k3$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000c\u0008\u0001\u0018\u0000 \n2\u00020\u0001:\u0001\u0008B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0008\u0010\t\u001a\u0004\u0008\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000c\u0010\r\u001a\u0004\u0008\u000e\u0010\u000f\u00a8\u0006\u0010"
    }
    d2 = {
        "Landroidx/compose/foundation/lazy/layout/k3;",
        "",
        "",
        "priority",
        "Landroidx/compose/foundation/lazy/layout/f3;",
        "request",
        "<init>",
        "(ILandroidx/compose/foundation/lazy/layout/f3;)V",
        "a",
        "I",
        "c",
        "()I",
        "b",
        "Landroidx/compose/foundation/lazy/layout/f3;",
        "d",
        "()Landroidx/compose/foundation/lazy/layout/f3;",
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


# static fields
.field public static final c:Landroidx/compose/foundation/lazy/layout/k3$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final d:I = 0x8

.field private static final e:I = 0x0

.field private static final f:I = 0x1


# instance fields
.field private final a:I

.field private final b:Landroidx/compose/foundation/lazy/layout/f3;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/lazy/layout/k3$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/foundation/lazy/layout/k3;->c:Landroidx/compose/foundation/lazy/layout/k3$a;

    .line 8
    return-void
.end method

.method public constructor <init>(ILandroidx/compose/foundation/lazy/layout/f3;)V
    .locals 0
    .param p2    # Landroidx/compose/foundation/lazy/layout/f3;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Landroidx/compose/foundation/lazy/layout/k3;->a:I

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/lazy/layout/k3;->b:Landroidx/compose/foundation/lazy/layout/f3;

    .line 8
    return-void
.end method

.method public static final synthetic a()I
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/foundation/lazy/layout/k3;->f:I

    .line 3
    return v0
.end method

.method public static final synthetic b()I
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/foundation/lazy/layout/k3;->e:I

    .line 3
    return v0
.end method


# virtual methods
.method public final c()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/lazy/layout/k3;->a:I

    .line 3
    return v0
.end method

.method public final d()Landroidx/compose/foundation/lazy/layout/f3;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/k3;->b:Landroidx/compose/foundation/lazy/layout/f3;

    .line 3
    return-object v0
.end method
