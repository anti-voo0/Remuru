.class public final Landroidx/compose/foundation/gestures/a3$a$a;
.super Landroidx/compose/foundation/gestures/a3$a;
.source "IndirectPointerInputDragCycleDetector.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/compose/foundation/gestures/a3$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/foundation/gestures/a3$a$a$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u000e\u0008\u0007\u0018\u00002\u00020\u0001:\u0001\nB\u001b\u0012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0008\u0010\t\u001a\u0004\u0008\n\u0010\u000b\"\u0004\u0008\u000c\u0010\rR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u000c\u0010\u000e\u001a\u0004\u0008\u0008\u0010\u000f\"\u0004\u0008\u0010\u0010\u0011\u00a8\u0006\u0012"
    }
    d2 = {
        "Landroidx/compose/foundation/gestures/a3$a$a;",
        "Landroidx/compose/foundation/gestures/a3$a;",
        "Landroidx/compose/foundation/gestures/a3$a$a$a;",
        "awaitTouchSlop",
        "",
        "consumedOnInitial",
        "<init>",
        "(Landroidx/compose/foundation/gestures/a3$a$a$a;Z)V",
        "b",
        "Landroidx/compose/foundation/gestures/a3$a$a$a;",
        "a",
        "()Landroidx/compose/foundation/gestures/a3$a$a$a;",
        "c",
        "(Landroidx/compose/foundation/gestures/a3$a$a$a;)V",
        "Z",
        "()Z",
        "d",
        "(Z)V",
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
.field public static final d:I = 0x8


# instance fields
.field private b:Landroidx/compose/foundation/gestures/a3$a$a$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private c:Z


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x0

    const/4 v1, 0x3

    const/4 v2, 0x0

    invoke-direct {p0, v2, v0, v1, v2}, Landroidx/compose/foundation/gestures/a3$a$a;-><init>(Landroidx/compose/foundation/gestures/a3$a$a$a;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroidx/compose/foundation/gestures/a3$a$a$a;Z)V
    .locals 1
    .param p1    # Landroidx/compose/foundation/gestures/a3$a$a$a;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Landroidx/compose/foundation/gestures/a3$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 3
    iput-object p1, p0, Landroidx/compose/foundation/gestures/a3$a$a;->b:Landroidx/compose/foundation/gestures/a3$a$a$a;

    .line 4
    iput-boolean p2, p0, Landroidx/compose/foundation/gestures/a3$a$a;->c:Z

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/compose/foundation/gestures/a3$a$a$a;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    and-int/lit8 p4, p3, 0x1

    if-eqz p4, :cond_0

    .line 5
    sget-object p1, Landroidx/compose/foundation/gestures/a3$a$a$a;->NotInitialized:Landroidx/compose/foundation/gestures/a3$a$a$a;

    :cond_0
    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_1

    const/4 p2, 0x0

    .line 6
    :cond_1
    invoke-direct {p0, p1, p2}, Landroidx/compose/foundation/gestures/a3$a$a;-><init>(Landroidx/compose/foundation/gestures/a3$a$a$a;Z)V

    return-void
.end method


# virtual methods
.method public final a()Landroidx/compose/foundation/gestures/a3$a$a$a;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/a3$a$a;->b:Landroidx/compose/foundation/gestures/a3$a$a$a;

    .line 3
    return-object v0
.end method

.method public final b()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/gestures/a3$a$a;->c:Z

    .line 3
    return v0
.end method

.method public final c(Landroidx/compose/foundation/gestures/a3$a$a$a;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/gestures/a3$a$a$a;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/gestures/a3$a$a;->b:Landroidx/compose/foundation/gestures/a3$a$a$a;

    .line 3
    return-void
.end method

.method public final d(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/foundation/gestures/a3$a$a;->c:Z

    .line 3
    return-void
.end method
