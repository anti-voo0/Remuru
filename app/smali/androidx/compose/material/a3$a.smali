.class public final Landroidx/compose/material/a3$a;
.super Ljava/lang/Object;
.source "Drawer.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/compose/material/a3;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003JC\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00070\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00080\u00062\u000c\u0010\u000c\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\n\u00a2\u0006\u0004\u0008\u000f\u0010\u0010\u00a8\u0006\u0011"
    }
    d2 = {
        "Landroidx/compose/material/a3$a;",
        "",
        "<init>",
        "()V",
        "Landroidx/compose/ui/unit/e;",
        "density",
        "Lkotlin/Function1;",
        "Landroidx/compose/material/b3;",
        "",
        "confirmStateChange",
        "Landroidx/compose/animation/core/n;",
        "",
        "animationSpec",
        "Landroidx/compose/runtime/saveable/d0;",
        "Landroidx/compose/material/a3;",
        "c",
        "(Landroidx/compose/ui/unit/e;Lkotlin/jvm/functions/Function1;Landroidx/compose/animation/core/n;)Landroidx/compose/runtime/saveable/d0;",
        "material"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static synthetic a(Landroidx/compose/runtime/saveable/h0;Landroidx/compose/material/a3;)Landroidx/compose/material/b3;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/material/a3$a;->d(Landroidx/compose/runtime/saveable/h0;Landroidx/compose/material/a3;)Landroidx/compose/material/b3;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static b(Landroidx/compose/ui/unit/e;Lkotlin/jvm/functions/Function1;Landroidx/compose/animation/core/n;Landroidx/compose/material/b3;)Landroidx/compose/material/a3;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material/a3;

    .line 3
    invoke-direct {v0, p3, p0, p1, p2}, Landroidx/compose/material/a3;-><init>(Landroidx/compose/material/b3;Landroidx/compose/ui/unit/e;Lkotlin/jvm/functions/Function1;Landroidx/compose/animation/core/n;)V

    .line 6
    return-object v0
.end method

.method private static final d(Landroidx/compose/runtime/saveable/h0;Landroidx/compose/material/a3;)Landroidx/compose/material/b3;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/material/a3;->l()Landroidx/compose/material/z;

    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Landroidx/compose/material/z;->y()Ljava/lang/Object;

    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Landroidx/compose/material/b3;

    .line 11
    return-object p0
.end method

.method private static final e(Landroidx/compose/ui/unit/e;Lkotlin/jvm/functions/Function1;Landroidx/compose/animation/core/n;Landroidx/compose/material/b3;)Landroidx/compose/material/a3;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material/a3;

    .line 3
    invoke-direct {v0, p3, p0, p1, p2}, Landroidx/compose/material/a3;-><init>(Landroidx/compose/material/b3;Landroidx/compose/ui/unit/e;Lkotlin/jvm/functions/Function1;Landroidx/compose/animation/core/n;)V

    .line 6
    return-object v0
.end method


# virtual methods
.method public final c(Landroidx/compose/ui/unit/e;Lkotlin/jvm/functions/Function1;Landroidx/compose/animation/core/n;)Landroidx/compose/runtime/saveable/d0;
    .locals 2
    .param p1    # Landroidx/compose/ui/unit/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/animation/core/n;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/unit/e;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/material/b3;",
            "Ljava/lang/Boolean;",
            ">;",
            "Landroidx/compose/animation/core/n<",
            "Ljava/lang/Float;",
            ">;)",
            "Landroidx/compose/runtime/saveable/d0<",
            "Landroidx/compose/material/a3;",
            "Landroidx/compose/material/b3;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material/y2;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    new-instance v1, Landroidx/compose/material/z2;

    .line 8
    invoke-direct {v1, p1, p2, p3}, Landroidx/compose/material/z2;-><init>(Landroidx/compose/ui/unit/e;Lkotlin/jvm/functions/Function1;Landroidx/compose/animation/core/n;)V

    .line 11
    invoke-static {v0, v1}, Landroidx/compose/runtime/saveable/g0;->e(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/saveable/d0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method
