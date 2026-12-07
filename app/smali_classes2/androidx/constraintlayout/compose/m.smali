.class public final Landroidx/constraintlayout/compose/m;
.super Ljava/lang/Object;
.source "ConstraintLayoutBaseScope.kt"


# annotations
.annotation build Landroidx/compose/runtime/z2;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/constraintlayout/compose/m$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\u0008\r\u0008\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0008B\u001d\u0008\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0008\u0010\t\u001a\u0004\u0008\n\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u000c\u0010\r\u001a\u0004\u0008\u000e\u0010\u000f\u00a8\u0006\u0011"
    }
    d2 = {
        "Landroidx/constraintlayout/compose/m;",
        "",
        "",
        "name",
        "",
        "bias",
        "<init>",
        "(Ljava/lang/String;Ljava/lang/Float;)V",
        "a",
        "Ljava/lang/String;",
        "e",
        "()Ljava/lang/String;",
        "b",
        "Ljava/lang/Float;",
        "d",
        "()Ljava/lang/Float;",
        "c",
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
.field public static final c:Landroidx/constraintlayout/compose/m$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final d:I

.field private static final e:Landroidx/constraintlayout/compose/m;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final f:Landroidx/constraintlayout/compose/m;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final g:Landroidx/constraintlayout/compose/m;
    .annotation build Lqd/l;
    .end annotation
.end field


# instance fields
.field private final a:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Ljava/lang/Float;
    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .prologue
    .line 1
    new-instance v0, Landroidx/constraintlayout/compose/m$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/constraintlayout/compose/m;->c:Landroidx/constraintlayout/compose/m$a;

    .line 8
    new-instance v1, Landroidx/constraintlayout/compose/m;

    .line 10
    const-string v2, "spread"

    .line 12
    const/4 v3, 0x0

    .line 13
    const/4 v4, 0x2

    .line 14
    invoke-direct {v1, v2, v3, v4, v3}, Landroidx/constraintlayout/compose/m;-><init>(Ljava/lang/String;Ljava/lang/Float;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 17
    sput-object v1, Landroidx/constraintlayout/compose/m;->e:Landroidx/constraintlayout/compose/m;

    .line 19
    new-instance v1, Landroidx/constraintlayout/compose/m;

    .line 21
    const-string v2, "spread_inside"

    .line 23
    invoke-direct {v1, v2, v3, v4, v3}, Landroidx/constraintlayout/compose/m;-><init>(Ljava/lang/String;Ljava/lang/Float;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 26
    sput-object v1, Landroidx/constraintlayout/compose/m;->f:Landroidx/constraintlayout/compose/m;

    .line 28
    const/high16 v1, 0x3f000000    # 0.5f

    .line 30
    invoke-virtual {v0, v1}, Landroidx/constraintlayout/compose/m$a;->a(F)Landroidx/constraintlayout/compose/m;

    .line 33
    move-result-object v0

    .line 34
    sput-object v0, Landroidx/constraintlayout/compose/m;->g:Landroidx/constraintlayout/compose/m;

    .line 36
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/Float;)V
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Float;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Landroidx/constraintlayout/compose/m;->a:Ljava/lang/String;

    iput-object p2, p0, Landroidx/constraintlayout/compose/m;->b:Ljava/lang/Float;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/Float;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    const/4 p2, 0x0

    .line 3
    :cond_0
    invoke-direct {p0, p1, p2}, Landroidx/constraintlayout/compose/m;-><init>(Ljava/lang/String;Ljava/lang/Float;)V

    return-void
.end method

.method public static final synthetic a()Landroidx/constraintlayout/compose/m;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/constraintlayout/compose/m;->g:Landroidx/constraintlayout/compose/m;

    .line 3
    return-object v0
.end method

.method public static final synthetic b()Landroidx/constraintlayout/compose/m;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/constraintlayout/compose/m;->e:Landroidx/constraintlayout/compose/m;

    .line 3
    return-object v0
.end method

.method public static final synthetic c()Landroidx/constraintlayout/compose/m;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/constraintlayout/compose/m;->f:Landroidx/constraintlayout/compose/m;

    .line 3
    return-object v0
.end method


# virtual methods
.method public final d()Ljava/lang/Float;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/m;->b:Ljava/lang/Float;

    .line 3
    return-object v0
.end method

.method public final e()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/m;->a:Ljava/lang/String;

    .line 3
    return-object v0
.end method
