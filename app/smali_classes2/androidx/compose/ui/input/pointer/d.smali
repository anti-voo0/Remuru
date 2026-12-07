.class public final Landroidx/compose/ui/input/pointer/d;
.super Ljava/lang/Object;
.source "PointerEvent.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation runtime Lkotlin/Deprecated;
    message = "Use PointerInputChange.isConsumed and PointerInputChange.consume() instead"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u000f\u0008\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0006B\u0011\u0008\u0010\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u0005\u0010\tR\u0018\u0010\u0008\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\n\u0010\u000bR0\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000c\u001a\u00020\u00028F@FX\u0087\u000e\u00a2\u0006\u0018\n\u0004\u0008\r\u0010\u000e\u0012\u0004\u0008\u0013\u0010\u0014\u001a\u0004\u0008\u000f\u0010\u0010\"\u0004\u0008\u0011\u0010\u0012R0\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u000c\u001a\u00020\u00028F@FX\u0087\u000e\u00a2\u0006\u0018\n\u0004\u0008\u000f\u0010\u000e\u0012\u0004\u0008\r\u0010\u0014\u001a\u0004\u0008\n\u0010\u0010\"\u0004\u0008\u0015\u0010\u0012\u00a8\u0006\u0016"
    }
    d2 = {
        "Landroidx/compose/ui/input/pointer/d;",
        "",
        "",
        "positionChange",
        "downChange",
        "<init>",
        "(ZZ)V",
        "Landroidx/compose/ui/input/pointer/f0;",
        "change",
        "(Landroidx/compose/ui/input/pointer/f0;)V",
        "a",
        "Landroidx/compose/ui/input/pointer/f0;",
        "value",
        "b",
        "Z",
        "c",
        "()Z",
        "f",
        "(Z)V",
        "d",
        "()V",
        "e",
        "ui"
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

.field private b:Z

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
    const/4 v0, 0x3

    const/4 v1, 0x0

    const/4 v2, 0x0

    invoke-direct {p0, v2, v2, v0, v1}, Landroidx/compose/ui/input/pointer/d;-><init>(ZZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroidx/compose/ui/input/pointer/f0;)V
    .locals 2
    .param p1    # Landroidx/compose/ui/input/pointer/f0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 6
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/f0;->y()Z

    move-result v0

    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/f0;->s()Z

    move-result v1

    invoke-direct {p0, v0, v1}, Landroidx/compose/ui/input/pointer/d;-><init>(ZZ)V

    .line 7
    iput-object p1, p0, Landroidx/compose/ui/input/pointer/d;->a:Landroidx/compose/ui/input/pointer/f0;

    return-void
.end method

.method public constructor <init>(ZZ)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-boolean p1, p0, Landroidx/compose/ui/input/pointer/d;->b:Z

    .line 4
    iput-boolean p2, p0, Landroidx/compose/ui/input/pointer/d;->c:Z

    return-void
.end method

.method public synthetic constructor <init>(ZZILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 1

    .prologue
    and-int/lit8 p4, p3, 0x1

    const/4 v0, 0x0

    if-eqz p4, :cond_0

    move p1, v0

    :cond_0
    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_1

    move p2, v0

    .line 5
    :cond_1
    invoke-direct {p0, p1, p2}, Landroidx/compose/ui/input/pointer/d;-><init>(ZZ)V

    return-void
.end method

.method public static synthetic b()V
    .locals 0
    .annotation runtime Lkotlin/Deprecated;
        message = "Partial consumption was deprecated. Use PointerEvent.isConsumed and PointerEvent.consume() instead."
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static synthetic d()V
    .locals 0
    .annotation runtime Lkotlin/Deprecated;
        message = "Partial consumption was deprecated. Use PointerEvent.isConsumed and PointerEvent.consume() instead."
    .end annotation

    .prologue
    .line 1
    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/input/pointer/d;->a:Landroidx/compose/ui/input/pointer/f0;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/ui/input/pointer/f0;->r()Landroidx/compose/ui/input/pointer/f0;

    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    invoke-virtual {v0}, Landroidx/compose/ui/input/pointer/f0;->s()Z

    .line 14
    move-result v0

    .line 15
    return v0

    .line 16
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/input/pointer/d;->a:Landroidx/compose/ui/input/pointer/f0;

    .line 18
    if-eqz v0, :cond_1

    .line 20
    invoke-virtual {v0}, Landroidx/compose/ui/input/pointer/f0;->s()Z

    .line 23
    move-result v0

    .line 24
    return v0

    .line 25
    :cond_1
    iget-boolean v0, p0, Landroidx/compose/ui/input/pointer/d;->c:Z

    .line 27
    return v0
.end method

.method public final c()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/input/pointer/d;->a:Landroidx/compose/ui/input/pointer/f0;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/ui/input/pointer/f0;->r()Landroidx/compose/ui/input/pointer/f0;

    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    invoke-virtual {v0}, Landroidx/compose/ui/input/pointer/f0;->y()Z

    .line 14
    move-result v0

    .line 15
    return v0

    .line 16
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/input/pointer/d;->a:Landroidx/compose/ui/input/pointer/f0;

    .line 18
    if-eqz v0, :cond_1

    .line 20
    invoke-virtual {v0}, Landroidx/compose/ui/input/pointer/f0;->y()Z

    .line 23
    move-result v0

    .line 24
    return v0

    .line 25
    :cond_1
    iget-boolean v0, p0, Landroidx/compose/ui/input/pointer/d;->b:Z

    .line 27
    return v0
.end method

.method public final e(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/input/pointer/d;->a:Landroidx/compose/ui/input/pointer/f0;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/ui/input/pointer/f0;->r()Landroidx/compose/ui/input/pointer/f0;

    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    invoke-virtual {v0, p1}, Landroidx/compose/ui/input/pointer/f0;->L(Z)V

    .line 14
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/input/pointer/d;->a:Landroidx/compose/ui/input/pointer/f0;

    .line 16
    if-eqz v0, :cond_1

    .line 18
    invoke-virtual {v0, p1}, Landroidx/compose/ui/input/pointer/f0;->L(Z)V

    .line 21
    :cond_1
    iput-boolean p1, p0, Landroidx/compose/ui/input/pointer/d;->c:Z

    .line 23
    return-void
.end method

.method public final f(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/input/pointer/d;->a:Landroidx/compose/ui/input/pointer/f0;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/ui/input/pointer/f0;->r()Landroidx/compose/ui/input/pointer/f0;

    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    invoke-virtual {v0, p1}, Landroidx/compose/ui/input/pointer/f0;->N(Z)V

    .line 14
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/input/pointer/d;->a:Landroidx/compose/ui/input/pointer/f0;

    .line 16
    if-eqz v0, :cond_1

    .line 18
    invoke-virtual {v0, p1}, Landroidx/compose/ui/input/pointer/f0;->N(Z)V

    .line 21
    :cond_1
    iput-boolean p1, p0, Landroidx/compose/ui/input/pointer/d;->b:Z

    .line 23
    return-void
.end method
