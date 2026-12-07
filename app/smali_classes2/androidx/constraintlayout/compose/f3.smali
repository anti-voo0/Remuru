.class public final Landroidx/constraintlayout/compose/f3;
.super Ljava/lang/Object;
.source "Transition.kt"

# interfaces
.implements Landroidx/constraintlayout/compose/d3;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation build Landroidx/constraintlayout/compose/s0;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/constraintlayout/compose/f3$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0004\u0008\u0001\u0018\u0000 \u000f2\u00020\u0001:\u0001\rB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u000b\u0010\nJ\u000f\u0010\r\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u000eJ\u001a\u0010\u0013\u001a\u00020\u00122\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0096\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\r\u0010\u0018\u00a8\u0006\u0019"
    }
    d2 = {
        "Landroidx/constraintlayout/compose/f3;",
        "Landroidx/constraintlayout/compose/d3;",
        "Landroidx/constraintlayout/core/parser/h;",
        "parsedTransition",
        "<init>",
        "(Landroidx/constraintlayout/core/parser/h;)V",
        "Landroidx/constraintlayout/core/state/t;",
        "transition",
        "",
        "d",
        "(Landroidx/constraintlayout/core/state/t;)V",
        "e",
        "",
        "a",
        "()Ljava/lang/String;",
        "b",
        "",
        "other",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "",
        "hashCode",
        "()I",
        "Landroidx/constraintlayout/core/parser/h;",
        "constraintlayout-compose_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final b:Landroidx/constraintlayout/compose/f3$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final c:I

.field private static final d:Landroidx/constraintlayout/compose/f3;
    .annotation build Lqd/l;
    .end annotation
.end field


# instance fields
.field private final a:Landroidx/constraintlayout/core/parser/h;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Landroidx/constraintlayout/compose/f3$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/constraintlayout/compose/f3;->b:Landroidx/constraintlayout/compose/f3$a;

    .line 8
    new-instance v0, Landroidx/constraintlayout/compose/f3;

    .line 10
    new-instance v1, Landroidx/constraintlayout/core/parser/h;

    .line 12
    const/4 v2, 0x0

    .line 13
    new-array v2, v2, [C

    .line 15
    invoke-direct {v1, v2}, Landroidx/constraintlayout/core/parser/c;-><init>([C)V

    .line 18
    invoke-direct {v0, v1}, Landroidx/constraintlayout/compose/f3;-><init>(Landroidx/constraintlayout/core/parser/h;)V

    .line 21
    sput-object v0, Landroidx/constraintlayout/compose/f3;->d:Landroidx/constraintlayout/compose/f3;

    .line 23
    return-void
.end method

.method public constructor <init>(Landroidx/constraintlayout/core/parser/h;)V
    .locals 0
    .param p1    # Landroidx/constraintlayout/core/parser/h;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/constraintlayout/compose/f3;->a:Landroidx/constraintlayout/core/parser/h;

    .line 6
    return-void
.end method

.method public static final synthetic c()Landroidx/constraintlayout/compose/f3;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/constraintlayout/compose/f3;->d:Landroidx/constraintlayout/compose/f3;

    .line 3
    return-object v0
.end method


# virtual methods
.method public a()Ljava/lang/String;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/f3;->a:Landroidx/constraintlayout/core/parser/h;

    .line 3
    const-string v1, "from"

    .line 5
    invoke-virtual {v0, v1}, Landroidx/constraintlayout/core/parser/c;->u0(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 11
    const-string v0, "start"

    .line 13
    :cond_0
    return-object v0
.end method

.method public b()Ljava/lang/String;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/f3;->a:Landroidx/constraintlayout/core/parser/h;

    .line 3
    const-string v1, "to"

    .line 5
    invoke-virtual {v0, v1}, Landroidx/constraintlayout/core/parser/c;->u0(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 11
    const-string v0, "end"

    .line 13
    :cond_0
    return-object v0
.end method

.method public final d(Landroidx/constraintlayout/core/state/t;)V
    .locals 1
    .param p1    # Landroidx/constraintlayout/core/state/t;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Landroidx/constraintlayout/compose/f3;->a:Landroidx/constraintlayout/core/parser/h;

    .line 3
    invoke-static {v0, p1}, Landroidx/constraintlayout/core/state/u;->c(Landroidx/constraintlayout/core/parser/h;Landroidx/constraintlayout/core/state/t;)V
    :try_end_0
    .catch Landroidx/constraintlayout/core/parser/CLParsingException; {:try_start_0 .. :try_end_0} :catch_0

    .line 6
    return-void

    .line 7
    :catch_0
    move-exception p1

    .line 8
    invoke-virtual {p1}, Landroidx/constraintlayout/core/parser/CLParsingException;->toString()Ljava/lang/String;

    .line 11
    return-void
.end method

.method public final e(Landroidx/constraintlayout/core/state/t;)V
    .locals 1
    .param p1    # Landroidx/constraintlayout/core/state/t;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Landroidx/constraintlayout/compose/f3;->a:Landroidx/constraintlayout/core/parser/h;

    .line 3
    invoke-static {v0, p1}, Landroidx/constraintlayout/core/state/u;->g(Landroidx/constraintlayout/core/parser/h;Landroidx/constraintlayout/core/state/t;)V
    :try_end_0
    .catch Landroidx/constraintlayout/core/parser/CLParsingException; {:try_start_0 .. :try_end_0} :catch_0

    .line 6
    return-void

    .line 7
    :catch_0
    move-exception p1

    .line 8
    invoke-virtual {p1}, Landroidx/constraintlayout/core/parser/CLParsingException;->toString()Ljava/lang/String;

    .line 11
    return-void
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 3
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    if-eqz p1, :cond_1

    .line 7
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    move-result-object v1

    .line 11
    goto :goto_0

    .line 12
    :cond_1
    const/4 v1, 0x0

    .line 13
    :goto_0
    const-class v2, Landroidx/constraintlayout/compose/f3;

    .line 15
    invoke-virtual {v2, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 18
    move-result v1

    .line 19
    const/4 v2, 0x0

    .line 20
    if-nez v1, :cond_2

    .line 22
    return v2

    .line 23
    :cond_2
    const-string v1, "null cannot be cast to non-null type androidx.constraintlayout.compose.TransitionImpl"

    .line 25
    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    check-cast p1, Landroidx/constraintlayout/compose/f3;

    .line 30
    iget-object v1, p0, Landroidx/constraintlayout/compose/f3;->a:Landroidx/constraintlayout/core/parser/h;

    .line 32
    iget-object p1, p1, Landroidx/constraintlayout/compose/f3;->a:Landroidx/constraintlayout/core/parser/h;

    .line 34
    invoke-static {v1, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 37
    move-result p1

    .line 38
    if-nez p1, :cond_3

    .line 40
    return v2

    .line 41
    :cond_3
    return v0
.end method

.method public hashCode()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/f3;->a:Landroidx/constraintlayout/core/parser/h;

    .line 3
    invoke-virtual {v0}, Landroidx/constraintlayout/core/parser/c;->hashCode()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method
