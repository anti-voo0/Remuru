.class public final Landroidx/constraintlayout/compose/o0;
.super Ljava/lang/Object;
.source "ConstraintLayout.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0005\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0000\u0018\u00002\u00020\u0001B#\u0012\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0002\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0015\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012\u00a2\u0006\u0004\u0008\u0013\u0010\u0014R\u001e\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010\u0015R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0010\u0010\u0016R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\r\u0010\u0016\u0082\u0002\u000b\n\u0005\u0008\u00a1\u001e0\u0001\n\u0002\u0008!\u00a8\u0006\u0017"
    }
    d2 = {
        "Landroidx/constraintlayout/compose/o0;",
        "",
        "Landroidx/compose/ui/unit/i;",
        "value",
        "",
        "symbol",
        "debugName",
        "<init>",
        "(Landroidx/compose/ui/unit/i;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "dp",
        "",
        "d",
        "(F)V",
        "c",
        "(Ljava/lang/String;)V",
        "",
        "b",
        "()Z",
        "Landroidx/constraintlayout/core/parser/e;",
        "a",
        "()Landroidx/constraintlayout/core/parser/e;",
        "Landroidx/compose/ui/unit/i;",
        "Ljava/lang/String;",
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
.field public static final d:I = 0x8


# instance fields
.field private a:Landroidx/compose/ui/unit/i;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private b:Ljava/lang/String;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final c:Ljava/lang/String;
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

.method private constructor <init>(Landroidx/compose/ui/unit/i;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Landroidx/constraintlayout/compose/o0;->a:Landroidx/compose/ui/unit/i;

    .line 4
    iput-object p2, p0, Landroidx/constraintlayout/compose/o0;->b:Ljava/lang/String;

    .line 5
    iput-object p3, p0, Landroidx/constraintlayout/compose/o0;->c:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/compose/ui/unit/i;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Landroidx/constraintlayout/compose/o0;-><init>(Landroidx/compose/ui/unit/i;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final a()Landroidx/constraintlayout/core/parser/e;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/o0;->a:Landroidx/compose/ui/unit/i;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/ui/unit/i;->u()F

    .line 8
    move-result v0

    .line 9
    new-instance v1, Landroidx/constraintlayout/core/parser/g;

    .line 11
    invoke-direct {v1, v0}, Landroidx/constraintlayout/core/parser/g;-><init>(F)V

    .line 14
    return-object v1

    .line 15
    :cond_0
    iget-object v0, p0, Landroidx/constraintlayout/compose/o0;->b:Ljava/lang/String;

    .line 17
    if-eqz v0, :cond_1

    .line 19
    invoke-static {v0}, Landroidx/constraintlayout/core/parser/j;->S(Ljava/lang/String;)Landroidx/constraintlayout/core/parser/j;

    .line 22
    move-result-object v0

    .line 23
    return-object v0

    .line 24
    :cond_1
    const-string v0, "wrap"

    .line 26
    invoke-static {v0}, Landroidx/constraintlayout/core/parser/j;->S(Ljava/lang/String;)Landroidx/constraintlayout/core/parser/j;

    .line 29
    move-result-object v0

    .line 30
    return-object v0
.end method

.method public final b()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/o0;->a:Landroidx/compose/ui/unit/i;

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/constraintlayout/compose/o0;->b:Ljava/lang/String;

    .line 7
    if-nez v0, :cond_0

    .line 9
    const/4 v0, 0x1

    .line 10
    return v0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    return v0
.end method

.method public final c(Ljava/lang/String;)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Landroidx/constraintlayout/compose/o0;->a:Landroidx/compose/ui/unit/i;

    .line 4
    iput-object p1, p0, Landroidx/constraintlayout/compose/o0;->b:Ljava/lang/String;

    .line 6
    return-void
.end method

.method public final d(F)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/compose/ui/unit/i;->d(F)Landroidx/compose/ui/unit/i;

    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Landroidx/constraintlayout/compose/o0;->a:Landroidx/compose/ui/unit/i;

    .line 7
    const/4 p1, 0x0

    .line 8
    iput-object p1, p0, Landroidx/constraintlayout/compose/o0;->b:Ljava/lang/String;

    .line 10
    return-void
.end method
