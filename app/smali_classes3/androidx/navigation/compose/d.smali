.class public final Landroidx/navigation/compose/d;
.super Landroidx/navigation/q2;
.source "ComposeNavGraphNavigator.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation runtime Landroidx/navigation/t3$b;
    value = "navigation"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/navigation/compose/d$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0001\u0018\u00002\u00020\u0001:\u0001\tB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\n"
    }
    d2 = {
        "Landroidx/navigation/compose/d;",
        "Landroidx/navigation/q2;",
        "Landroidx/navigation/u3;",
        "navigatorProvider",
        "<init>",
        "(Landroidx/navigation/u3;)V",
        "Landroidx/navigation/g2;",
        "r",
        "()Landroidx/navigation/g2;",
        "a",
        "navigation-compose_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final g:I = 0x8


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Landroidx/navigation/u3;)V
    .locals 0
    .param p1    # Landroidx/navigation/u3;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/navigation/q2;-><init>(Landroidx/navigation/u3;)V

    .line 4
    return-void
.end method


# virtual methods
.method public c()Landroidx/navigation/a2;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/navigation/compose/d$a;

    .line 3
    invoke-direct {v0, p0}, Landroidx/navigation/g2;-><init>(Landroidx/navigation/t3;)V

    .line 6
    return-object v0
.end method

.method public r()Landroidx/navigation/g2;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/navigation/compose/d$a;

    .line 3
    invoke-direct {v0, p0}, Landroidx/navigation/g2;-><init>(Landroidx/navigation/t3;)V

    .line 6
    return-object v0
.end method
