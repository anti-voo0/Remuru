.class public final Landroidx/compose/foundation/text/input/internal/y6;
.super Landroidx/compose/ui/node/g1;
.source "TextFieldTextLayoutModifier.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/compose/ui/node/g1<",
        "Landroidx/compose/foundation/text/input/internal/a7;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u000c\u0008\u0001\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001Bg\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u00126\u0010\u0014\u001a2\u0012\u0004\u0012\u00020\u000c\u0012\u001b\u0012\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r\u00a2\u0006\u000c\u0008\u000f\u0012\u0008\u0008\u0010\u0012\u0004\u0008\u0008(\u0011\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u000b\u00a2\u0006\u0002\u0008\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u0013\u0010\u001f\u001a\u00020\u0012*\u00020\u001eH\u0016\u00a2\u0006\u0004\u0008\u001f\u0010 J\u001a\u0010#\u001a\u00020\t2\u0008\u0010\"\u001a\u0004\u0018\u00010!H\u0096\u0002\u00a2\u0006\u0004\u0008#\u0010$J\u000f\u0010&\u001a\u00020%H\u0016\u00a2\u0006\u0004\u0008&\u0010\'R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001f\u0010(R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008)\u0010*R\u0014\u0010\u0008\u001a\u00020\u00078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0019\u0010+R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001c\u0010,RD\u0010\u0014\u001a2\u0012\u0004\u0012\u00020\u000c\u0012\u001b\u0012\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r\u00a2\u0006\u000c\u0008\u000f\u0012\u0008\u0008\u0010\u0012\u0004\u0008\u0008(\u0011\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u000b\u00a2\u0006\u0002\u0008\u00138\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008-\u0010.R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008/\u00100\u00a8\u00061"
    }
    d2 = {
        "Landroidx/compose/foundation/text/input/internal/y6;",
        "Landroidx/compose/ui/node/g1;",
        "Landroidx/compose/foundation/text/input/internal/a7;",
        "Landroidx/compose/foundation/text/input/internal/d7;",
        "textLayoutState",
        "Landroidx/compose/foundation/text/input/internal/n7;",
        "textFieldState",
        "Landroidx/compose/ui/text/v4;",
        "textStyle",
        "",
        "singleLine",
        "Lkotlin/Function2;",
        "Landroidx/compose/ui/unit/e;",
        "Lkotlin/Function0;",
        "Landroidx/compose/ui/text/m4;",
        "Lkotlin/ParameterName;",
        "name",
        "getResult",
        "",
        "Lkotlin/ExtensionFunctionType;",
        "onTextLayout",
        "Landroidx/compose/foundation/text/m5;",
        "keyboardOptions",
        "<init>",
        "(Landroidx/compose/foundation/text/input/internal/d7;Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/ui/text/v4;ZLkotlin/jvm/functions/Function2;Landroidx/compose/foundation/text/m5;)V",
        "e",
        "()Landroidx/compose/foundation/text/input/internal/a7;",
        "node",
        "f",
        "(Landroidx/compose/foundation/text/input/internal/a7;)V",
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
        "Landroidx/compose/foundation/text/input/internal/d7;",
        "d",
        "Landroidx/compose/foundation/text/input/internal/n7;",
        "Landroidx/compose/ui/text/v4;",
        "Z",
        "g",
        "Lkotlin/jvm/functions/Function2;",
        "h",
        "Landroidx/compose/foundation/text/m5;",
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
.field public static final i:I


# instance fields
.field private final c:Landroidx/compose/foundation/text/input/internal/d7;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Landroidx/compose/foundation/text/input/internal/n7;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final e:Landroidx/compose/ui/text/v4;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final f:Z

.field private final g:Lkotlin/jvm/functions/Function2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function2<",
            "Landroidx/compose/ui/unit/e;",
            "Lkotlin/jvm/functions/Function0<",
            "Landroidx/compose/ui/text/m4;",
            ">;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private final h:Landroidx/compose/foundation/text/m5;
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

.method public constructor <init>(Landroidx/compose/foundation/text/input/internal/d7;Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/ui/text/v4;ZLkotlin/jvm/functions/Function2;Landroidx/compose/foundation/text/m5;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/text/input/internal/d7;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/text/input/internal/n7;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/text/v4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/foundation/text/m5;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/text/input/internal/d7;",
            "Landroidx/compose/foundation/text/input/internal/n7;",
            "Landroidx/compose/ui/text/v4;",
            "Z",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/ui/unit/e;",
            "-",
            "Lkotlin/jvm/functions/Function0<",
            "Landroidx/compose/ui/text/m4;",
            ">;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/foundation/text/m5;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/node/g1;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/y6;->c:Landroidx/compose/foundation/text/input/internal/d7;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/text/input/internal/y6;->d:Landroidx/compose/foundation/text/input/internal/n7;

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/text/input/internal/y6;->e:Landroidx/compose/ui/text/v4;

    .line 10
    iput-boolean p4, p0, Landroidx/compose/foundation/text/input/internal/y6;->f:Z

    .line 12
    iput-object p5, p0, Landroidx/compose/foundation/text/input/internal/y6;->g:Lkotlin/jvm/functions/Function2;

    .line 14
    iput-object p6, p0, Landroidx/compose/foundation/text/input/internal/y6;->h:Landroidx/compose/foundation/text/m5;

    .line 16
    return-void
.end method


# virtual methods
.method public bridge synthetic a()Landroidx/compose/ui/g0$d;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/internal/y6;->e()Landroidx/compose/foundation/text/input/internal/a7;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public c(Landroidx/compose/ui/platform/n2;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/platform/n2;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    return-void
.end method

.method public bridge synthetic d(Landroidx/compose/ui/g0$d;)V
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/foundation/text/input/internal/a7;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/y6;->f(Landroidx/compose/foundation/text/input/internal/a7;)V

    .line 6
    return-void
.end method

.method public e()Landroidx/compose/foundation/text/input/internal/a7;
    .locals 7
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/text/input/internal/a7;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/y6;->c:Landroidx/compose/foundation/text/input/internal/d7;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/text/input/internal/y6;->d:Landroidx/compose/foundation/text/input/internal/n7;

    .line 7
    iget-object v3, p0, Landroidx/compose/foundation/text/input/internal/y6;->e:Landroidx/compose/ui/text/v4;

    .line 9
    iget-boolean v4, p0, Landroidx/compose/foundation/text/input/internal/y6;->f:Z

    .line 11
    iget-object v5, p0, Landroidx/compose/foundation/text/input/internal/y6;->g:Lkotlin/jvm/functions/Function2;

    .line 13
    iget-object v6, p0, Landroidx/compose/foundation/text/input/internal/y6;->h:Landroidx/compose/foundation/text/m5;

    .line 15
    invoke-direct/range {v0 .. v6}, Landroidx/compose/foundation/text/input/internal/a7;-><init>(Landroidx/compose/foundation/text/input/internal/d7;Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/ui/text/v4;ZLkotlin/jvm/functions/Function2;Landroidx/compose/foundation/text/m5;)V

    .line 18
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
    instance-of v1, p1, Landroidx/compose/foundation/text/input/internal/y6;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 10
    return v2

    .line 11
    :cond_1
    iget-boolean v1, p0, Landroidx/compose/foundation/text/input/internal/y6;->f:Z

    .line 13
    check-cast p1, Landroidx/compose/foundation/text/input/internal/y6;

    .line 15
    iget-boolean v3, p1, Landroidx/compose/foundation/text/input/internal/y6;->f:Z

    .line 17
    if-eq v1, v3, :cond_2

    .line 19
    return v2

    .line 20
    :cond_2
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/y6;->c:Landroidx/compose/foundation/text/input/internal/d7;

    .line 22
    iget-object v3, p1, Landroidx/compose/foundation/text/input/internal/y6;->c:Landroidx/compose/foundation/text/input/internal/d7;

    .line 24
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 27
    move-result v1

    .line 28
    if-nez v1, :cond_3

    .line 30
    return v2

    .line 31
    :cond_3
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/y6;->d:Landroidx/compose/foundation/text/input/internal/n7;

    .line 33
    iget-object v3, p1, Landroidx/compose/foundation/text/input/internal/y6;->d:Landroidx/compose/foundation/text/input/internal/n7;

    .line 35
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 38
    move-result v1

    .line 39
    if-nez v1, :cond_4

    .line 41
    return v2

    .line 42
    :cond_4
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/y6;->e:Landroidx/compose/ui/text/v4;

    .line 44
    iget-object v3, p1, Landroidx/compose/foundation/text/input/internal/y6;->e:Landroidx/compose/ui/text/v4;

    .line 46
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 49
    move-result v1

    .line 50
    if-nez v1, :cond_5

    .line 52
    return v2

    .line 53
    :cond_5
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/y6;->g:Lkotlin/jvm/functions/Function2;

    .line 55
    iget-object v3, p1, Landroidx/compose/foundation/text/input/internal/y6;->g:Lkotlin/jvm/functions/Function2;

    .line 57
    if-eq v1, v3, :cond_6

    .line 59
    return v2

    .line 60
    :cond_6
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/y6;->h:Landroidx/compose/foundation/text/m5;

    .line 62
    iget-object p1, p1, Landroidx/compose/foundation/text/input/internal/y6;->h:Landroidx/compose/foundation/text/m5;

    .line 64
    invoke-static {v1, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 67
    move-result p1

    .line 68
    if-nez p1, :cond_7

    .line 70
    return v2

    .line 71
    :cond_7
    return v0
.end method

.method public f(Landroidx/compose/foundation/text/input/internal/a7;)V
    .locals 7
    .param p1    # Landroidx/compose/foundation/text/input/internal/a7;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/y6;->c:Landroidx/compose/foundation/text/input/internal/d7;

    .line 3
    iget-object v2, p0, Landroidx/compose/foundation/text/input/internal/y6;->d:Landroidx/compose/foundation/text/input/internal/n7;

    .line 5
    iget-object v3, p0, Landroidx/compose/foundation/text/input/internal/y6;->e:Landroidx/compose/ui/text/v4;

    .line 7
    iget-boolean v4, p0, Landroidx/compose/foundation/text/input/internal/y6;->f:Z

    .line 9
    iget-object v5, p0, Landroidx/compose/foundation/text/input/internal/y6;->g:Lkotlin/jvm/functions/Function2;

    .line 11
    iget-object v6, p0, Landroidx/compose/foundation/text/input/internal/y6;->h:Landroidx/compose/foundation/text/m5;

    .line 13
    move-object v0, p1

    .line 14
    invoke-virtual/range {v0 .. v6}, Landroidx/compose/foundation/text/input/internal/a7;->uc(Landroidx/compose/foundation/text/input/internal/d7;Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/ui/text/v4;ZLkotlin/jvm/functions/Function2;Landroidx/compose/foundation/text/m5;)V

    .line 17
    return-void
.end method

.method public hashCode()I
    .locals 3

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/text/input/internal/y6;->f:Z

    .line 3
    invoke-static {v0}, Ljava/lang/Boolean;->hashCode(Z)I

    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x1f

    .line 9
    mul-int/2addr v0, v1

    .line 10
    iget-object v2, p0, Landroidx/compose/foundation/text/input/internal/y6;->c:Landroidx/compose/foundation/text/input/internal/d7;

    .line 12
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 15
    move-result v2

    .line 16
    add-int/2addr v2, v0

    .line 17
    mul-int/2addr v2, v1

    .line 18
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/y6;->d:Landroidx/compose/foundation/text/input/internal/n7;

    .line 20
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/n7;->hashCode()I

    .line 23
    move-result v0

    .line 24
    add-int/2addr v0, v2

    .line 25
    mul-int/2addr v0, v1

    .line 26
    iget-object v2, p0, Landroidx/compose/foundation/text/input/internal/y6;->e:Landroidx/compose/ui/text/v4;

    .line 28
    invoke-static {v2, v0, v1}, Landroidx/compose/foundation/text/input/internal/x6;->a(Landroidx/compose/ui/text/v4;II)I

    .line 31
    move-result v0

    .line 32
    iget-object v2, p0, Landroidx/compose/foundation/text/input/internal/y6;->g:Lkotlin/jvm/functions/Function2;

    .line 34
    if-eqz v2, :cond_0

    .line 36
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 39
    move-result v2

    .line 40
    goto :goto_0

    .line 41
    :cond_0
    const/4 v2, 0x0

    .line 42
    :goto_0
    add-int/2addr v0, v2

    .line 43
    mul-int/2addr v0, v1

    .line 44
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/y6;->h:Landroidx/compose/foundation/text/m5;

    .line 46
    invoke-virtual {v1}, Landroidx/compose/foundation/text/m5;->hashCode()I

    .line 49
    move-result v1

    .line 50
    add-int/2addr v1, v0

    .line 51
    return v1
.end method
