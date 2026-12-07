.class public final Landroidx/compose/foundation/gestures/c1$b;
.super Landroidx/compose/foundation/gestures/c1;
.source "Draggable.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/compose/foundation/gestures/c1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0013\u0008\u0007\u0018\u00002\u00020\u0001B)\u0012\n\u0008\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\u0008\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\n\u0010\u000b\u001a\u0004\u0008\n\u0010\u000c\"\u0004\u0008\r\u0010\u000eR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u000f\u0010\u0010\u001a\u0004\u0008\u000f\u0010\u0011\"\u0004\u0008\u0012\u0010\u0013R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0014\u0010\u0015\u001a\u0004\u0008\u0014\u0010\u0016\"\u0004\u0008\u0017\u0010\u0018\u00a8\u0006\u0019"
    }
    d2 = {
        "Landroidx/compose/foundation/gestures/c1$b;",
        "Landroidx/compose/foundation/gestures/c1;",
        "Landroidx/compose/ui/input/pointer/f0;",
        "initialDown",
        "Landroidx/compose/ui/input/pointer/e0;",
        "pointerId",
        "Landroidx/compose/foundation/gestures/o5;",
        "touchSlopDetector",
        "<init>",
        "(Landroidx/compose/ui/input/pointer/f0;JLandroidx/compose/foundation/gestures/o5;Lkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "a",
        "Landroidx/compose/ui/input/pointer/f0;",
        "()Landroidx/compose/ui/input/pointer/f0;",
        "d",
        "(Landroidx/compose/ui/input/pointer/f0;)V",
        "b",
        "J",
        "()J",
        "e",
        "(J)V",
        "c",
        "Landroidx/compose/foundation/gestures/o5;",
        "()Landroidx/compose/foundation/gestures/o5;",
        "f",
        "(Landroidx/compose/foundation/gestures/o5;)V",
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
.field private a:Landroidx/compose/ui/input/pointer/f0;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private b:J

.field private c:Landroidx/compose/foundation/gestures/o5;
    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private constructor <init>(Landroidx/compose/ui/input/pointer/f0;JLandroidx/compose/foundation/gestures/o5;)V
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 3
    invoke-direct {p0, v0}, Landroidx/compose/foundation/gestures/c1;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/gestures/c1$b;->a:Landroidx/compose/ui/input/pointer/f0;

    .line 5
    iput-wide p2, p0, Landroidx/compose/foundation/gestures/c1$b;->b:J

    .line 6
    iput-object p4, p0, Landroidx/compose/foundation/gestures/c1$b;->c:Landroidx/compose/foundation/gestures/o5;

    return-void
.end method

.method public constructor <init>(Landroidx/compose/ui/input/pointer/f0;JLandroidx/compose/foundation/gestures/o5;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 1

    .prologue
    and-int/lit8 p6, p5, 0x1

    const/4 v0, 0x0

    if-eqz p6, :cond_0

    move-object p1, v0

    :cond_0
    and-int/lit8 p6, p5, 0x2

    if-eqz p6, :cond_1

    const-wide p2, 0x7fffffffffffffffL

    :cond_1
    and-int/lit8 p5, p5, 0x4

    if-eqz p5, :cond_2

    move-object p4, v0

    .line 1
    :cond_2
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/compose/foundation/gestures/c1$b;-><init>(Landroidx/compose/ui/input/pointer/f0;JLandroidx/compose/foundation/gestures/o5;)V

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/compose/ui/input/pointer/f0;JLandroidx/compose/foundation/gestures/o5;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/compose/foundation/gestures/c1$b;-><init>(Landroidx/compose/ui/input/pointer/f0;JLandroidx/compose/foundation/gestures/o5;)V

    return-void
.end method


# virtual methods
.method public final a()Landroidx/compose/ui/input/pointer/f0;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/c1$b;->a:Landroidx/compose/ui/input/pointer/f0;

    .line 3
    return-object v0
.end method

.method public final b()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/foundation/gestures/c1$b;->b:J

    .line 3
    return-wide v0
.end method

.method public final c()Landroidx/compose/foundation/gestures/o5;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/c1$b;->c:Landroidx/compose/foundation/gestures/o5;

    .line 3
    return-object v0
.end method

.method public final d(Landroidx/compose/ui/input/pointer/f0;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/input/pointer/f0;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/gestures/c1$b;->a:Landroidx/compose/ui/input/pointer/f0;

    .line 3
    return-void
.end method

.method public final e(J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/compose/foundation/gestures/c1$b;->b:J

    .line 3
    return-void
.end method

.method public final f(Landroidx/compose/foundation/gestures/o5;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/gestures/o5;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/gestures/c1$b;->c:Landroidx/compose/foundation/gestures/o5;

    .line 3
    return-void
.end method
