.class public final Landroidx/constraintlayout/compose/j3;
.super Ljava/lang/Object;
.source "ConstraintLayoutBaseScope.kt"


# annotations
.annotation build Landroidx/compose/runtime/z2;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/constraintlayout/compose/j3$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\u0008\t\u0008\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\u0006B\u0011\u0008\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0006\u0010\u0007\u001a\u0004\u0008\u0008\u0010\t\u00a8\u0006\u000b"
    }
    d2 = {
        "Landroidx/constraintlayout/compose/j3;",
        "",
        "",
        "name",
        "<init>",
        "(Ljava/lang/String;)V",
        "a",
        "Ljava/lang/String;",
        "e",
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
.field public static final b:Landroidx/constraintlayout/compose/j3$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final c:I

.field private static final d:Landroidx/constraintlayout/compose/j3;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final e:Landroidx/constraintlayout/compose/j3;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final f:Landroidx/constraintlayout/compose/j3;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final g:Landroidx/constraintlayout/compose/j3;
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
    new-instance v0, Landroidx/constraintlayout/compose/j3$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/constraintlayout/compose/j3;->b:Landroidx/constraintlayout/compose/j3$a;

    .line 8
    new-instance v0, Landroidx/constraintlayout/compose/j3;

    .line 10
    const-string v1, "top"

    .line 12
    invoke-direct {v0, v1}, Landroidx/constraintlayout/compose/j3;-><init>(Ljava/lang/String;)V

    .line 15
    sput-object v0, Landroidx/constraintlayout/compose/j3;->d:Landroidx/constraintlayout/compose/j3;

    .line 17
    new-instance v0, Landroidx/constraintlayout/compose/j3;

    .line 19
    const-string v1, "bottom"

    .line 21
    invoke-direct {v0, v1}, Landroidx/constraintlayout/compose/j3;-><init>(Ljava/lang/String;)V

    .line 24
    sput-object v0, Landroidx/constraintlayout/compose/j3;->e:Landroidx/constraintlayout/compose/j3;

    .line 26
    new-instance v0, Landroidx/constraintlayout/compose/j3;

    .line 28
    const-string v1, "center"

    .line 30
    invoke-direct {v0, v1}, Landroidx/constraintlayout/compose/j3;-><init>(Ljava/lang/String;)V

    .line 33
    sput-object v0, Landroidx/constraintlayout/compose/j3;->f:Landroidx/constraintlayout/compose/j3;

    .line 35
    new-instance v0, Landroidx/constraintlayout/compose/j3;

    .line 37
    const-string v1, "baseline"

    .line 39
    invoke-direct {v0, v1}, Landroidx/constraintlayout/compose/j3;-><init>(Ljava/lang/String;)V

    .line 42
    sput-object v0, Landroidx/constraintlayout/compose/j3;->g:Landroidx/constraintlayout/compose/j3;

    .line 44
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
    iput-object p1, p0, Landroidx/constraintlayout/compose/j3;->a:Ljava/lang/String;

    .line 6
    return-void
.end method

.method public static final synthetic a()Landroidx/constraintlayout/compose/j3;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/constraintlayout/compose/j3;->g:Landroidx/constraintlayout/compose/j3;

    .line 3
    return-object v0
.end method

.method public static final synthetic b()Landroidx/constraintlayout/compose/j3;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/constraintlayout/compose/j3;->e:Landroidx/constraintlayout/compose/j3;

    .line 3
    return-object v0
.end method

.method public static final synthetic c()Landroidx/constraintlayout/compose/j3;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/constraintlayout/compose/j3;->f:Landroidx/constraintlayout/compose/j3;

    .line 3
    return-object v0
.end method

.method public static final synthetic d()Landroidx/constraintlayout/compose/j3;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/constraintlayout/compose/j3;->d:Landroidx/constraintlayout/compose/j3;

    .line 3
    return-object v0
.end method


# virtual methods
.method public final e()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/j3;->a:Ljava/lang/String;

    .line 3
    return-object v0
.end method
