.class public final Landroidx/constraintlayout/compose/a;
.super Ljava/lang/Object;
.source "ConstraintScopeCommon.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0004\u0008\u00c0\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\t\u0010\u0008\u00a8\u0006\n"
    }
    d2 = {
        "Landroidx/constraintlayout/compose/a;",
        "",
        "<init>",
        "()V",
        "",
        "index",
        "",
        "a",
        "(I)Ljava/lang/String;",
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
.field public static final a:Landroidx/constraintlayout/compose/a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final b:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/constraintlayout/compose/a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/constraintlayout/compose/a;->a:Landroidx/constraintlayout/compose/a;

    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public final a(I)Ljava/lang/String;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "top"

    .line 3
    if-eqz p1, :cond_1

    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq p1, v1, :cond_0

    .line 8
    return-object v0

    .line 9
    :cond_0
    const-string p1, "bottom"

    .line 11
    return-object p1

    .line 12
    :cond_1
    return-object v0
.end method

.method public final b(I)Ljava/lang/String;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const/4 v0, -0x2

    .line 2
    const-string v1, "start"

    .line 4
    if-eq p1, v0, :cond_3

    .line 6
    const/4 v0, -0x1

    .line 7
    if-eq p1, v0, :cond_2

    .line 9
    if-eqz p1, :cond_1

    .line 11
    const/4 v0, 0x1

    .line 12
    if-eq p1, v0, :cond_0

    .line 14
    return-object v1

    .line 15
    :cond_0
    const-string p1, "right"

    .line 17
    return-object p1

    .line 18
    :cond_1
    const-string p1, "left"

    .line 20
    return-object p1

    .line 21
    :cond_2
    const-string p1, "end"

    .line 23
    return-object p1

    .line 24
    :cond_3
    return-object v1
.end method
