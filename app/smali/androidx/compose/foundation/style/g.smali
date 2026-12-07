.class public final Landroidx/compose/foundation/style/g;
.super Landroidx/compose/foundation/style/d0;
.source "StyleState.kt"

# interfaces
.implements Landroidx/compose/foundation/style/f;


# annotations
.annotation build Landroidx/compose/foundation/style/c;
.end annotation

.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/foundation/style/g$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/compose/foundation/style/d0<",
        "Lx0/a;",
        ">;",
        "Landroidx/compose/foundation/style/f;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0002\n\u0002\u0008\u0003\u0008\u00c1\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0017\u0010\u0008\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0010\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u001f\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0010\u00a2\u0006\u0004\u0008\u000c\u0010\r\u00a8\u0006\u000e"
    }
    d2 = {
        "Landroidx/compose/foundation/style/g;",
        "Landroidx/compose/foundation/style/d0;",
        "Lx0/a;",
        "Landroidx/compose/foundation/style/f;",
        "<init>",
        "()V",
        "Landroidx/compose/foundation/style/e;",
        "state",
        "l",
        "(Landroidx/compose/foundation/style/e;)Lx0/a;",
        "value",
        "",
        "m",
        "(Lx0/a;Landroidx/compose/foundation/style/e;)V",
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
.field public static final i:Landroidx/compose/foundation/style/g;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final j:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/style/g;

    .line 3
    invoke-direct {v0}, Landroidx/compose/foundation/style/g;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/foundation/style/g;->i:Landroidx/compose/foundation/style/g;

    .line 8
    const/16 v0, 0x8

    .line 10
    sput v0, Landroidx/compose/foundation/style/g;->j:I

    .line 12
    return-void
.end method

.method private constructor <init>()V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lx0/a;->Off:Lx0/a;

    .line 3
    invoke-direct {p0, v0}, Landroidx/compose/foundation/style/d0;-><init>(Ljava/lang/Object;)V

    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic g(Landroidx/compose/foundation/style/e;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/style/g;->l(Landroidx/compose/foundation/style/e;)Lx0/a;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic k(Ljava/lang/Object;Landroidx/compose/foundation/style/e;)V
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lx0/a;

    .line 3
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/style/g;->m(Lx0/a;Landroidx/compose/foundation/style/e;)V

    .line 6
    return-void
.end method

.method public l(Landroidx/compose/foundation/style/e;)Lx0/a;
    .locals 1
    .param p1    # Landroidx/compose/foundation/style/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/foundation/style/e;->m()I

    .line 4
    move-result p1

    .line 5
    and-int/lit8 p1, p1, 0x60

    .line 7
    if-eqz p1, :cond_1

    .line 9
    const/16 v0, 0x20

    .line 11
    if-eq p1, v0, :cond_0

    .line 13
    sget-object p1, Lx0/a;->Indeterminate:Lx0/a;

    .line 15
    return-object p1

    .line 16
    :cond_0
    sget-object p1, Lx0/a;->On:Lx0/a;

    .line 18
    return-object p1

    .line 19
    :cond_1
    sget-object p1, Lx0/a;->Off:Lx0/a;

    .line 21
    return-object p1
.end method

.method public m(Lx0/a;Landroidx/compose/foundation/style/e;)V
    .locals 2
    .param p1    # Lx0/a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/style/e;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p2}, Landroidx/compose/foundation/style/e;->m()I

    .line 4
    move-result v0

    .line 5
    and-int/lit8 v0, v0, -0x61

    .line 7
    sget-object v1, Landroidx/compose/foundation/style/g$a;->a:[I

    .line 9
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 12
    move-result p1

    .line 13
    aget p1, v1, p1

    .line 15
    const/4 v1, 0x1

    .line 16
    if-eq p1, v1, :cond_1

    .line 18
    const/4 v1, 0x2

    .line 19
    if-eq p1, v1, :cond_0

    .line 21
    const/16 p1, 0x40

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 p1, 0x0

    .line 25
    goto :goto_0

    .line 26
    :cond_1
    const/16 p1, 0x20

    .line 28
    :goto_0
    or-int/2addr p1, v0

    .line 29
    invoke-virtual {p2, p1}, Landroidx/compose/foundation/style/e;->v(I)V

    .line 32
    return-void
.end method
