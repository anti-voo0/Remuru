.class public final Landroidx/constraintlayout/compose/r2;
.super Ljava/lang/Object;
.source "TransitionScope.kt"

# interfaces
.implements Landroidx/constraintlayout/compose/n2;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation build Landroidx/constraintlayout/compose/s0;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/constraintlayout/compose/r2$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\t\u0008\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\u0006B\u0011\u0008\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0006\u0010\u0007\u001a\u0004\u0008\u0008\u0010\t\u00a8\u0006\u000b"
    }
    d2 = {
        "Landroidx/constraintlayout/compose/r2;",
        "Landroidx/constraintlayout/compose/n2;",
        "",
        "name",
        "<init>",
        "(Ljava/lang/String;)V",
        "a",
        "Ljava/lang/String;",
        "getName",
        "()Ljava/lang/String;",
        "b",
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
.field public static final b:Landroidx/constraintlayout/compose/r2$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final c:I

.field private static final d:Landroidx/constraintlayout/compose/r2;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final e:Landroidx/constraintlayout/compose/r2;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final f:Landroidx/constraintlayout/compose/r2;
    .annotation build Lqd/l;
    .end annotation
.end field


# instance fields
.field private final a:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/constraintlayout/compose/r2$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/constraintlayout/compose/r2;->b:Landroidx/constraintlayout/compose/r2$a;

    .line 8
    new-instance v0, Landroidx/constraintlayout/compose/r2;

    .line 10
    const-string v1, "deltaRelative"

    .line 12
    invoke-direct {v0, v1}, Landroidx/constraintlayout/compose/r2;-><init>(Ljava/lang/String;)V

    .line 15
    sput-object v0, Landroidx/constraintlayout/compose/r2;->d:Landroidx/constraintlayout/compose/r2;

    .line 17
    new-instance v0, Landroidx/constraintlayout/compose/r2;

    .line 19
    const-string v1, "pathRelative"

    .line 21
    invoke-direct {v0, v1}, Landroidx/constraintlayout/compose/r2;-><init>(Ljava/lang/String;)V

    .line 24
    sput-object v0, Landroidx/constraintlayout/compose/r2;->e:Landroidx/constraintlayout/compose/r2;

    .line 26
    new-instance v0, Landroidx/constraintlayout/compose/r2;

    .line 28
    const-string v1, "parentRelative"

    .line 30
    invoke-direct {v0, v1}, Landroidx/constraintlayout/compose/r2;-><init>(Ljava/lang/String;)V

    .line 33
    sput-object v0, Landroidx/constraintlayout/compose/r2;->f:Landroidx/constraintlayout/compose/r2;

    .line 35
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/constraintlayout/compose/r2;->a:Ljava/lang/String;

    .line 6
    return-void
.end method

.method public static final synthetic a()Landroidx/constraintlayout/compose/r2;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/constraintlayout/compose/r2;->d:Landroidx/constraintlayout/compose/r2;

    .line 3
    return-object v0
.end method

.method public static final synthetic b()Landroidx/constraintlayout/compose/r2;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/constraintlayout/compose/r2;->f:Landroidx/constraintlayout/compose/r2;

    .line 3
    return-object v0
.end method

.method public static final synthetic c()Landroidx/constraintlayout/compose/r2;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/constraintlayout/compose/r2;->e:Landroidx/constraintlayout/compose/r2;

    .line 3
    return-object v0
.end method


# virtual methods
.method public getName()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/r2;->a:Ljava/lang/String;

    .line 3
    return-object v0
.end method
