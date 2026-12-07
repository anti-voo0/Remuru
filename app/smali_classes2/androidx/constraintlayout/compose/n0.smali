.class public final Landroidx/constraintlayout/compose/n0;
.super Ljava/lang/Object;
.source "ConstraintLayout.kt"

# interfaces
.implements Landroidx/constraintlayout/compose/m0$a;
.implements Landroidx/constraintlayout/compose/m0$d;
.implements Landroidx/constraintlayout/compose/m0$c;
.implements Landroidx/constraintlayout/compose/m0;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0008\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u001d\u0008\u0002\u0012\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0004\u0008\t\u0010\nB\u0011\u0008\u0016\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\t\u0010\u000bB\u0011\u0008\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\t\u0010\u000cJ\u000f\u0010\u000e\u001a\u00020\rH\u0000\u00a2\u0006\u0004\u0008\u000e\u0010\u000fR\u0014\u0010\u0008\u001a\u00020\u00108\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010\u0012R\u001a\u0010\u0015\u001a\u00020\u00108\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0013\u0010\u0012\u001a\u0004\u0008\u0013\u0010\u0014R\u001a\u0010\u0017\u001a\u00020\u00108\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0016\u0010\u0012\u001a\u0004\u0008\u0011\u0010\u0014\u00a8\u0006\u0018"
    }
    d2 = {
        "Landroidx/constraintlayout/compose/n0;",
        "Landroidx/constraintlayout/compose/m0$a;",
        "Landroidx/constraintlayout/compose/m0$d;",
        "Landroidx/constraintlayout/compose/m0$c;",
        "Landroidx/constraintlayout/compose/m0;",
        "Landroidx/compose/ui/unit/i;",
        "value",
        "",
        "valueSymbol",
        "<init>",
        "(Landroidx/compose/ui/unit/i;Ljava/lang/String;)V",
        "(Ljava/lang/String;)V",
        "(FLkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "Landroidx/constraintlayout/core/parser/e;",
        "a",
        "()Landroidx/constraintlayout/core/parser/e;",
        "Landroidx/constraintlayout/compose/o0;",
        "b",
        "Landroidx/constraintlayout/compose/o0;",
        "c",
        "()Landroidx/constraintlayout/compose/o0;",
        "min",
        "d",
        "max",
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
.field public static final e:I = 0x8


# instance fields
.field private final b:Landroidx/constraintlayout/compose/o0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Landroidx/constraintlayout/compose/o0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Landroidx/constraintlayout/compose/o0;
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

.method private constructor <init>(F)V
    .locals 1

    .prologue
    .line 6
    invoke-static {p1}, Landroidx/compose/ui/unit/i;->d(F)Landroidx/compose/ui/unit/i;

    move-result-object p1

    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, Landroidx/constraintlayout/compose/n0;-><init>(Landroidx/compose/ui/unit/i;Ljava/lang/String;)V

    return-void
.end method

.method public synthetic constructor <init>(FLkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/constraintlayout/compose/n0;-><init>(F)V

    return-void
.end method

.method private constructor <init>(Landroidx/compose/ui/unit/i;Ljava/lang/String;)V
    .locals 3

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, Landroidx/constraintlayout/compose/o0;

    const-string v1, "base"

    const/4 v2, 0x0

    invoke-direct {v0, p1, p2, v1, v2}, Landroidx/constraintlayout/compose/o0;-><init>(Landroidx/compose/ui/unit/i;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    iput-object v0, p0, Landroidx/constraintlayout/compose/n0;->b:Landroidx/constraintlayout/compose/o0;

    .line 4
    new-instance p1, Landroidx/constraintlayout/compose/o0;

    const-string p2, "min"

    invoke-direct {p1, v2, v2, p2, v2}, Landroidx/constraintlayout/compose/o0;-><init>(Landroidx/compose/ui/unit/i;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    iput-object p1, p0, Landroidx/constraintlayout/compose/n0;->c:Landroidx/constraintlayout/compose/o0;

    .line 5
    new-instance p1, Landroidx/constraintlayout/compose/o0;

    const-string p2, "max"

    invoke-direct {p1, v2, v2, p2, v2}, Landroidx/constraintlayout/compose/o0;-><init>(Landroidx/compose/ui/unit/i;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    iput-object p1, p0, Landroidx/constraintlayout/compose/n0;->d:Landroidx/constraintlayout/compose/o0;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    const/4 v0, 0x0

    .line 7
    invoke-direct {p0, v0, p1}, Landroidx/constraintlayout/compose/n0;-><init>(Landroidx/compose/ui/unit/i;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final a()Landroidx/constraintlayout/core/parser/e;
    .locals 3
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/n0;->c:Landroidx/constraintlayout/compose/o0;

    .line 3
    invoke-virtual {v0}, Landroidx/constraintlayout/compose/o0;->b()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/constraintlayout/compose/n0;->d:Landroidx/constraintlayout/compose/o0;

    .line 11
    invoke-virtual {v0}, Landroidx/constraintlayout/compose/o0;->b()Z

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 17
    iget-object v0, p0, Landroidx/constraintlayout/compose/n0;->b:Landroidx/constraintlayout/compose/o0;

    .line 19
    invoke-virtual {v0}, Landroidx/constraintlayout/compose/o0;->a()Landroidx/constraintlayout/core/parser/e;

    .line 22
    move-result-object v0

    .line 23
    return-object v0

    .line 24
    :cond_0
    new-instance v0, Landroidx/constraintlayout/core/parser/h;

    .line 26
    const/4 v1, 0x0

    .line 27
    new-array v1, v1, [C

    .line 29
    invoke-direct {v0, v1}, Landroidx/constraintlayout/core/parser/c;-><init>([C)V

    .line 32
    iget-object v1, p0, Landroidx/constraintlayout/compose/n0;->c:Landroidx/constraintlayout/compose/o0;

    .line 34
    invoke-virtual {v1}, Landroidx/constraintlayout/compose/o0;->b()Z

    .line 37
    move-result v1

    .line 38
    if-nez v1, :cond_1

    .line 40
    iget-object v1, p0, Landroidx/constraintlayout/compose/n0;->c:Landroidx/constraintlayout/compose/o0;

    .line 42
    invoke-virtual {v1}, Landroidx/constraintlayout/compose/o0;->a()Landroidx/constraintlayout/core/parser/e;

    .line 45
    move-result-object v1

    .line 46
    const-string v2, "min"

    .line 48
    invoke-virtual {v0, v2, v1}, Landroidx/constraintlayout/core/parser/c;->x0(Ljava/lang/String;Landroidx/constraintlayout/core/parser/e;)V

    .line 51
    :cond_1
    iget-object v1, p0, Landroidx/constraintlayout/compose/n0;->d:Landroidx/constraintlayout/compose/o0;

    .line 53
    invoke-virtual {v1}, Landroidx/constraintlayout/compose/o0;->b()Z

    .line 56
    move-result v1

    .line 57
    if-nez v1, :cond_2

    .line 59
    iget-object v1, p0, Landroidx/constraintlayout/compose/n0;->d:Landroidx/constraintlayout/compose/o0;

    .line 61
    invoke-virtual {v1}, Landroidx/constraintlayout/compose/o0;->a()Landroidx/constraintlayout/core/parser/e;

    .line 64
    move-result-object v1

    .line 65
    const-string v2, "max"

    .line 67
    invoke-virtual {v0, v2, v1}, Landroidx/constraintlayout/core/parser/c;->x0(Ljava/lang/String;Landroidx/constraintlayout/core/parser/e;)V

    .line 70
    :cond_2
    iget-object v1, p0, Landroidx/constraintlayout/compose/n0;->b:Landroidx/constraintlayout/compose/o0;

    .line 72
    invoke-virtual {v1}, Landroidx/constraintlayout/compose/o0;->a()Landroidx/constraintlayout/core/parser/e;

    .line 75
    move-result-object v1

    .line 76
    const-string v2, "value"

    .line 78
    invoke-virtual {v0, v2, v1}, Landroidx/constraintlayout/core/parser/c;->x0(Ljava/lang/String;Landroidx/constraintlayout/core/parser/e;)V

    .line 81
    return-object v0
.end method

.method public final b()Landroidx/constraintlayout/compose/o0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/n0;->d:Landroidx/constraintlayout/compose/o0;

    .line 3
    return-object v0
.end method

.method public final c()Landroidx/constraintlayout/compose/o0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/n0;->c:Landroidx/constraintlayout/compose/o0;

    .line 3
    return-object v0
.end method
