.class final Landroidx/compose/foundation/e2;
.super Landroidx/compose/ui/node/g1;
.source "Clickable.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/compose/ui/node/g1<",
        "Landroidx/compose/foundation/g2;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0011\u0008\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\u007f\u0012\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0008\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0008\u0010\r\u001a\u0004\u0018\u00010\u000c\u0012\u000c\u0010\u0010\u001a\u0008\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0008\u0010\u0011\u001a\u0004\u0018\u00010\n\u0012\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\u0006\u0010\u0014\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u0013\u0010\u001d\u001a\u00020\u000f*\u00020\u001cH\u0016\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020\u00072\u0008\u0010 \u001a\u0004\u0018\u00010\u001fH\u0096\u0002\u00a2\u0006\u0004\u0008!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0016\u00a2\u0006\u0004\u0008$\u0010%R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001d\u0010&R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\'\u0010(R\u0014\u0010\u0008\u001a\u00020\u00078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0017\u0010)R\u0014\u0010\t\u001a\u00020\u00078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001a\u0010)R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008*\u0010+R\u0016\u0010\r\u001a\u0004\u0018\u00010\u000c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008,\u0010-R\u001a\u0010\u0010\u001a\u0008\u0012\u0004\u0012\u00020\u000f0\u000e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008.\u0010/R\u0016\u0010\u0011\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00080\u0010+R\u001c\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00081\u0010/R\u001c\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00082\u0010/R\u0014\u0010\u0014\u001a\u00020\u00078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00083\u0010)\u00a8\u00064"
    }
    d2 = {
        "Landroidx/compose/foundation/e2;",
        "Landroidx/compose/ui/node/g1;",
        "Landroidx/compose/foundation/g2;",
        "Landroidx/compose/foundation/interaction/j;",
        "interactionSource",
        "Landroidx/compose/foundation/e4;",
        "indicationNodeFactory",
        "",
        "useLocalIndication",
        "enabled",
        "",
        "onClickLabel",
        "Landroidx/compose/ui/semantics/n;",
        "role",
        "Lkotlin/Function0;",
        "",
        "onClick",
        "onLongClickLabel",
        "onLongClick",
        "onDoubleClick",
        "hapticFeedbackEnabled",
        "<init>",
        "(Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/e4;ZZLjava/lang/String;Landroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "e",
        "()Landroidx/compose/foundation/g2;",
        "node",
        "f",
        "(Landroidx/compose/foundation/g2;)V",
        "Landroidx/compose/ui/platform/n2;",
        "c",
        "(Landroidx/compose/ui/platform/n2;)V",
        "",
        "other",
        "equals",
        "(Ljava/lang/Object;)Z",
        "",
        "hashCode",
        "()I",
        "Landroidx/compose/foundation/interaction/j;",
        "d",
        "Landroidx/compose/foundation/e4;",
        "Z",
        "g",
        "Ljava/lang/String;",
        "h",
        "Landroidx/compose/ui/semantics/n;",
        "i",
        "Lkotlin/jvm/functions/Function0;",
        "j",
        "k",
        "l",
        "m",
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


# instance fields
.field private final c:Landroidx/compose/foundation/interaction/j;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final d:Landroidx/compose/foundation/e4;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final e:Z

.field private final f:Z

.field private final g:Ljava/lang/String;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final h:Landroidx/compose/ui/semantics/n;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final i:Lkotlin/jvm/functions/Function0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final j:Ljava/lang/String;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final k:Lkotlin/jvm/functions/Function0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private final l:Lkotlin/jvm/functions/Function0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private final m:Z


# direct methods
.method private constructor <init>(Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/e4;ZZLjava/lang/String;Landroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/interaction/j;",
            "Landroidx/compose/foundation/e4;",
            "ZZ",
            "Ljava/lang/String;",
            "Landroidx/compose/ui/semantics/n;",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;",
            "Ljava/lang/String;",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;Z)V"
        }
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Landroidx/compose/ui/node/g1;-><init>()V

    .line 3
    iput-object p1, p0, Landroidx/compose/foundation/e2;->c:Landroidx/compose/foundation/interaction/j;

    .line 4
    iput-object p2, p0, Landroidx/compose/foundation/e2;->d:Landroidx/compose/foundation/e4;

    .line 5
    iput-boolean p3, p0, Landroidx/compose/foundation/e2;->e:Z

    .line 6
    iput-boolean p4, p0, Landroidx/compose/foundation/e2;->f:Z

    .line 7
    iput-object p5, p0, Landroidx/compose/foundation/e2;->g:Ljava/lang/String;

    .line 8
    iput-object p6, p0, Landroidx/compose/foundation/e2;->h:Landroidx/compose/ui/semantics/n;

    .line 9
    iput-object p7, p0, Landroidx/compose/foundation/e2;->i:Lkotlin/jvm/functions/Function0;

    .line 10
    iput-object p8, p0, Landroidx/compose/foundation/e2;->j:Ljava/lang/String;

    .line 11
    iput-object p9, p0, Landroidx/compose/foundation/e2;->k:Lkotlin/jvm/functions/Function0;

    .line 12
    iput-object p10, p0, Landroidx/compose/foundation/e2;->l:Lkotlin/jvm/functions/Function0;

    .line 13
    iput-boolean p11, p0, Landroidx/compose/foundation/e2;->m:Z

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/e4;ZZLjava/lang/String;Landroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p11}, Landroidx/compose/foundation/e2;-><init>(Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/e4;ZZLjava/lang/String;Landroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Z)V

    return-void
.end method


# virtual methods
.method public bridge synthetic a()Landroidx/compose/ui/g0$d;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/e2;->e()Landroidx/compose/foundation/g2;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public c(Landroidx/compose/ui/platform/n2;)V
    .locals 3
    .param p1    # Landroidx/compose/ui/platform/n2;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "combinedClickable"

    .line 3
    invoke-virtual {p1, v0}, Landroidx/compose/ui/platform/n2;->d(Ljava/lang/String;)V

    .line 6
    invoke-virtual {p1}, Landroidx/compose/ui/platform/n2;->b()Landroidx/compose/ui/platform/g5;

    .line 9
    move-result-object v0

    .line 10
    const-string v1, "indicationNodeFactory"

    .line 12
    iget-object v2, p0, Landroidx/compose/foundation/e2;->d:Landroidx/compose/foundation/e4;

    .line 14
    invoke-virtual {v0, v1, v2}, Landroidx/compose/ui/platform/g5;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 17
    invoke-virtual {p1}, Landroidx/compose/ui/platform/n2;->b()Landroidx/compose/ui/platform/g5;

    .line 20
    move-result-object v0

    .line 21
    const-string v1, "interactionSource"

    .line 23
    iget-object v2, p0, Landroidx/compose/foundation/e2;->c:Landroidx/compose/foundation/interaction/j;

    .line 25
    invoke-virtual {v0, v1, v2}, Landroidx/compose/ui/platform/g5;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 28
    invoke-virtual {p1}, Landroidx/compose/ui/platform/n2;->b()Landroidx/compose/ui/platform/g5;

    .line 31
    move-result-object v0

    .line 32
    iget-boolean v1, p0, Landroidx/compose/foundation/e2;->f:Z

    .line 34
    const-string v2, "enabled"

    .line 36
    invoke-static {v1, v0, v2, p1}, Landroidx/compose/foundation/s1;->a(ZLandroidx/compose/ui/platform/g5;Ljava/lang/String;Landroidx/compose/ui/platform/n2;)Landroidx/compose/ui/platform/g5;

    .line 39
    move-result-object v0

    .line 40
    const-string v1, "onClickLabel"

    .line 42
    iget-object v2, p0, Landroidx/compose/foundation/e2;->g:Ljava/lang/String;

    .line 44
    invoke-virtual {v0, v1, v2}, Landroidx/compose/ui/platform/g5;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 47
    invoke-virtual {p1}, Landroidx/compose/ui/platform/n2;->b()Landroidx/compose/ui/platform/g5;

    .line 50
    move-result-object v0

    .line 51
    const-string v1, "role"

    .line 53
    iget-object v2, p0, Landroidx/compose/foundation/e2;->h:Landroidx/compose/ui/semantics/n;

    .line 55
    invoke-virtual {v0, v1, v2}, Landroidx/compose/ui/platform/g5;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 58
    invoke-virtual {p1}, Landroidx/compose/ui/platform/n2;->b()Landroidx/compose/ui/platform/g5;

    .line 61
    move-result-object v0

    .line 62
    const-string v1, "onClick"

    .line 64
    iget-object v2, p0, Landroidx/compose/foundation/e2;->i:Lkotlin/jvm/functions/Function0;

    .line 66
    invoke-virtual {v0, v1, v2}, Landroidx/compose/ui/platform/g5;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 69
    invoke-virtual {p1}, Landroidx/compose/ui/platform/n2;->b()Landroidx/compose/ui/platform/g5;

    .line 72
    move-result-object v0

    .line 73
    const-string v1, "onDoubleClick"

    .line 75
    iget-object v2, p0, Landroidx/compose/foundation/e2;->l:Lkotlin/jvm/functions/Function0;

    .line 77
    invoke-virtual {v0, v1, v2}, Landroidx/compose/ui/platform/g5;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 80
    invoke-virtual {p1}, Landroidx/compose/ui/platform/n2;->b()Landroidx/compose/ui/platform/g5;

    .line 83
    move-result-object v0

    .line 84
    const-string v1, "onLongClick"

    .line 86
    iget-object v2, p0, Landroidx/compose/foundation/e2;->k:Lkotlin/jvm/functions/Function0;

    .line 88
    invoke-virtual {v0, v1, v2}, Landroidx/compose/ui/platform/g5;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 91
    invoke-virtual {p1}, Landroidx/compose/ui/platform/n2;->b()Landroidx/compose/ui/platform/g5;

    .line 94
    move-result-object v0

    .line 95
    const-string v1, "onLongClickLabel"

    .line 97
    iget-object v2, p0, Landroidx/compose/foundation/e2;->j:Ljava/lang/String;

    .line 99
    invoke-virtual {v0, v1, v2}, Landroidx/compose/ui/platform/g5;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 102
    invoke-virtual {p1}, Landroidx/compose/ui/platform/n2;->b()Landroidx/compose/ui/platform/g5;

    .line 105
    move-result-object p1

    .line 106
    iget-boolean v0, p0, Landroidx/compose/foundation/e2;->m:Z

    .line 108
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 111
    move-result-object v0

    .line 112
    const-string v1, "hapticFeedbackEnabled"

    .line 114
    invoke-virtual {p1, v1, v0}, Landroidx/compose/ui/platform/g5;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 117
    return-void
.end method

.method public bridge synthetic d(Landroidx/compose/ui/g0$d;)V
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/foundation/g2;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/e2;->f(Landroidx/compose/foundation/g2;)V

    .line 6
    return-void
.end method

.method public e()Landroidx/compose/foundation/g2;
    .locals 13
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/g2;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/e2;->i:Lkotlin/jvm/functions/Function0;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/e2;->j:Ljava/lang/String;

    .line 7
    iget-object v3, p0, Landroidx/compose/foundation/e2;->k:Lkotlin/jvm/functions/Function0;

    .line 9
    iget-object v4, p0, Landroidx/compose/foundation/e2;->l:Lkotlin/jvm/functions/Function0;

    .line 11
    iget-boolean v5, p0, Landroidx/compose/foundation/e2;->m:Z

    .line 13
    iget-object v6, p0, Landroidx/compose/foundation/e2;->c:Landroidx/compose/foundation/interaction/j;

    .line 15
    iget-object v7, p0, Landroidx/compose/foundation/e2;->d:Landroidx/compose/foundation/e4;

    .line 17
    iget-boolean v8, p0, Landroidx/compose/foundation/e2;->e:Z

    .line 19
    iget-boolean v9, p0, Landroidx/compose/foundation/e2;->f:Z

    .line 21
    iget-object v10, p0, Landroidx/compose/foundation/e2;->g:Ljava/lang/String;

    .line 23
    iget-object v11, p0, Landroidx/compose/foundation/e2;->h:Landroidx/compose/ui/semantics/n;

    .line 25
    const/4 v12, 0x0

    .line 26
    invoke-direct/range {v0 .. v12}, Landroidx/compose/foundation/g2;-><init>(Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/e4;ZZLjava/lang/String;Landroidx/compose/ui/semantics/n;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 29
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4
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
    const/4 v1, 0x0

    .line 6
    if-nez p1, :cond_1

    .line 8
    return v1

    .line 9
    :cond_1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    move-result-object v2

    .line 13
    const-class v3, Landroidx/compose/foundation/e2;

    .line 15
    if-eq v3, v2, :cond_2

    .line 17
    return v1

    .line 18
    :cond_2
    check-cast p1, Landroidx/compose/foundation/e2;

    .line 20
    iget-object v2, p0, Landroidx/compose/foundation/e2;->c:Landroidx/compose/foundation/interaction/j;

    .line 22
    iget-object v3, p1, Landroidx/compose/foundation/e2;->c:Landroidx/compose/foundation/interaction/j;

    .line 24
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 27
    move-result v2

    .line 28
    if-nez v2, :cond_3

    .line 30
    return v1

    .line 31
    :cond_3
    iget-object v2, p0, Landroidx/compose/foundation/e2;->d:Landroidx/compose/foundation/e4;

    .line 33
    iget-object v3, p1, Landroidx/compose/foundation/e2;->d:Landroidx/compose/foundation/e4;

    .line 35
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 38
    move-result v2

    .line 39
    if-nez v2, :cond_4

    .line 41
    return v1

    .line 42
    :cond_4
    iget-boolean v2, p0, Landroidx/compose/foundation/e2;->e:Z

    .line 44
    iget-boolean v3, p1, Landroidx/compose/foundation/e2;->e:Z

    .line 46
    if-eq v2, v3, :cond_5

    .line 48
    return v1

    .line 49
    :cond_5
    iget-boolean v2, p0, Landroidx/compose/foundation/e2;->f:Z

    .line 51
    iget-boolean v3, p1, Landroidx/compose/foundation/e2;->f:Z

    .line 53
    if-eq v2, v3, :cond_6

    .line 55
    return v1

    .line 56
    :cond_6
    iget-object v2, p0, Landroidx/compose/foundation/e2;->g:Ljava/lang/String;

    .line 58
    iget-object v3, p1, Landroidx/compose/foundation/e2;->g:Ljava/lang/String;

    .line 60
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 63
    move-result v2

    .line 64
    if-nez v2, :cond_7

    .line 66
    return v1

    .line 67
    :cond_7
    iget-object v2, p0, Landroidx/compose/foundation/e2;->h:Landroidx/compose/ui/semantics/n;

    .line 69
    iget-object v3, p1, Landroidx/compose/foundation/e2;->h:Landroidx/compose/ui/semantics/n;

    .line 71
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 74
    move-result v2

    .line 75
    if-nez v2, :cond_8

    .line 77
    return v1

    .line 78
    :cond_8
    iget-object v2, p0, Landroidx/compose/foundation/e2;->i:Lkotlin/jvm/functions/Function0;

    .line 80
    iget-object v3, p1, Landroidx/compose/foundation/e2;->i:Lkotlin/jvm/functions/Function0;

    .line 82
    if-eq v2, v3, :cond_9

    .line 84
    return v1

    .line 85
    :cond_9
    iget-object v2, p0, Landroidx/compose/foundation/e2;->j:Ljava/lang/String;

    .line 87
    iget-object v3, p1, Landroidx/compose/foundation/e2;->j:Ljava/lang/String;

    .line 89
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 92
    move-result v2

    .line 93
    if-nez v2, :cond_a

    .line 95
    return v1

    .line 96
    :cond_a
    iget-object v2, p0, Landroidx/compose/foundation/e2;->k:Lkotlin/jvm/functions/Function0;

    .line 98
    iget-object v3, p1, Landroidx/compose/foundation/e2;->k:Lkotlin/jvm/functions/Function0;

    .line 100
    if-eq v2, v3, :cond_b

    .line 102
    return v1

    .line 103
    :cond_b
    iget-object v2, p0, Landroidx/compose/foundation/e2;->l:Lkotlin/jvm/functions/Function0;

    .line 105
    iget-object v3, p1, Landroidx/compose/foundation/e2;->l:Lkotlin/jvm/functions/Function0;

    .line 107
    if-eq v2, v3, :cond_c

    .line 109
    return v1

    .line 110
    :cond_c
    iget-boolean v2, p0, Landroidx/compose/foundation/e2;->m:Z

    .line 112
    iget-boolean p1, p1, Landroidx/compose/foundation/e2;->m:Z

    .line 114
    if-eq v2, p1, :cond_d

    .line 116
    return v1

    .line 117
    :cond_d
    return v0
.end method

.method public f(Landroidx/compose/foundation/g2;)V
    .locals 12
    .param p1    # Landroidx/compose/foundation/g2;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/e2;->m:Z

    .line 3
    invoke-virtual {p1, v0}, Landroidx/compose/foundation/g2;->Hd(Z)V

    .line 6
    iget-object v2, p0, Landroidx/compose/foundation/e2;->i:Lkotlin/jvm/functions/Function0;

    .line 8
    iget-object v3, p0, Landroidx/compose/foundation/e2;->j:Ljava/lang/String;

    .line 10
    iget-object v4, p0, Landroidx/compose/foundation/e2;->k:Lkotlin/jvm/functions/Function0;

    .line 12
    iget-object v5, p0, Landroidx/compose/foundation/e2;->l:Lkotlin/jvm/functions/Function0;

    .line 14
    iget-object v6, p0, Landroidx/compose/foundation/e2;->c:Landroidx/compose/foundation/interaction/j;

    .line 16
    iget-object v7, p0, Landroidx/compose/foundation/e2;->d:Landroidx/compose/foundation/e4;

    .line 18
    iget-boolean v8, p0, Landroidx/compose/foundation/e2;->e:Z

    .line 20
    iget-boolean v9, p0, Landroidx/compose/foundation/e2;->f:Z

    .line 22
    iget-object v10, p0, Landroidx/compose/foundation/e2;->g:Ljava/lang/String;

    .line 24
    iget-object v11, p0, Landroidx/compose/foundation/e2;->h:Landroidx/compose/ui/semantics/n;

    .line 26
    move-object v1, p1

    .line 27
    invoke-virtual/range {v1 .. v11}, Landroidx/compose/foundation/g2;->Id(Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/e4;ZZLjava/lang/String;Landroidx/compose/ui/semantics/n;)V

    .line 30
    return-void
.end method

.method public hashCode()I
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/e2;->c:Landroidx/compose/foundation/interaction/j;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 6
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 9
    move-result v0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move v0, v1

    .line 12
    :goto_0
    const/16 v2, 0x1f

    .line 14
    mul-int/2addr v0, v2

    .line 15
    iget-object v3, p0, Landroidx/compose/foundation/e2;->d:Landroidx/compose/foundation/e4;

    .line 17
    if-eqz v3, :cond_1

    .line 19
    invoke-interface {v3}, Landroidx/compose/foundation/e4;->hashCode()I

    .line 22
    move-result v3

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    move v3, v1

    .line 25
    :goto_1
    add-int/2addr v0, v3

    .line 26
    mul-int/2addr v0, v2

    .line 27
    iget-boolean v3, p0, Landroidx/compose/foundation/e2;->e:Z

    .line 29
    invoke-static {v3, v0, v2}, Landroidx/compose/animation/y2;->a(ZII)I

    .line 32
    move-result v0

    .line 33
    iget-boolean v3, p0, Landroidx/compose/foundation/e2;->f:Z

    .line 35
    invoke-static {v3, v0, v2}, Landroidx/compose/animation/y2;->a(ZII)I

    .line 38
    move-result v0

    .line 39
    iget-object v3, p0, Landroidx/compose/foundation/e2;->g:Ljava/lang/String;

    .line 41
    if-eqz v3, :cond_2

    .line 43
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 46
    move-result v3

    .line 47
    goto :goto_2

    .line 48
    :cond_2
    move v3, v1

    .line 49
    :goto_2
    add-int/2addr v0, v3

    .line 50
    mul-int/2addr v0, v2

    .line 51
    iget-object v3, p0, Landroidx/compose/foundation/e2;->h:Landroidx/compose/ui/semantics/n;

    .line 53
    if-eqz v3, :cond_3

    .line 55
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/n;->p()I

    .line 58
    move-result v3

    .line 59
    invoke-static {v3}, Ljava/lang/Integer;->hashCode(I)I

    .line 62
    move-result v3

    .line 63
    goto :goto_3

    .line 64
    :cond_3
    move v3, v1

    .line 65
    :goto_3
    add-int/2addr v0, v3

    .line 66
    mul-int/2addr v0, v2

    .line 67
    iget-object v3, p0, Landroidx/compose/foundation/e2;->i:Lkotlin/jvm/functions/Function0;

    .line 69
    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    .line 72
    move-result v3

    .line 73
    add-int/2addr v3, v0

    .line 74
    mul-int/2addr v3, v2

    .line 75
    iget-object v0, p0, Landroidx/compose/foundation/e2;->j:Ljava/lang/String;

    .line 77
    if-eqz v0, :cond_4

    .line 79
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 82
    move-result v0

    .line 83
    goto :goto_4

    .line 84
    :cond_4
    move v0, v1

    .line 85
    :goto_4
    add-int/2addr v3, v0

    .line 86
    mul-int/2addr v3, v2

    .line 87
    iget-object v0, p0, Landroidx/compose/foundation/e2;->k:Lkotlin/jvm/functions/Function0;

    .line 89
    if-eqz v0, :cond_5

    .line 91
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 94
    move-result v0

    .line 95
    goto :goto_5

    .line 96
    :cond_5
    move v0, v1

    .line 97
    :goto_5
    add-int/2addr v3, v0

    .line 98
    mul-int/2addr v3, v2

    .line 99
    iget-object v0, p0, Landroidx/compose/foundation/e2;->l:Lkotlin/jvm/functions/Function0;

    .line 101
    if-eqz v0, :cond_6

    .line 103
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 106
    move-result v1

    .line 107
    :cond_6
    add-int/2addr v3, v1

    .line 108
    mul-int/2addr v3, v2

    .line 109
    iget-boolean v0, p0, Landroidx/compose/foundation/e2;->m:Z

    .line 111
    invoke-static {v0}, Ljava/lang/Boolean;->hashCode(Z)I

    .line 114
    move-result v0

    .line 115
    add-int/2addr v0, v3

    .line 116
    return v0
.end method
