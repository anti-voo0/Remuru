.class public final Landroidx/compose/material/y7$a;
.super Ljava/lang/Object;
.source "SwipeToDismiss.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/compose/material/y7;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J-\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00050\u00082\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u00a2\u0006\u0004\u0008\n\u0010\u000b\u00a8\u0006\u000c"
    }
    d2 = {
        "Landroidx/compose/material/y7$a;",
        "",
        "<init>",
        "()V",
        "Lkotlin/Function1;",
        "Landroidx/compose/material/z7;",
        "",
        "confirmStateChange",
        "Landroidx/compose/runtime/saveable/d0;",
        "Landroidx/compose/material/y7;",
        "c",
        "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/saveable/d0;",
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

.method public static a(Lkotlin/jvm/functions/Function1;Landroidx/compose/material/z7;)Landroidx/compose/material/y7;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material/y7;

    .line 3
    invoke-direct {v0, p1, p0}, Landroidx/compose/material/y7;-><init>(Landroidx/compose/material/z7;Lkotlin/jvm/functions/Function1;)V

    .line 6
    return-object v0
.end method

.method public static b(Landroidx/compose/runtime/saveable/h0;Landroidx/compose/material/y7;)Landroidx/compose/material/z7;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/material/em;->t()Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Landroidx/compose/material/z7;

    .line 7
    return-object p0
.end method

.method private static final d(Landroidx/compose/runtime/saveable/h0;Landroidx/compose/material/y7;)Landroidx/compose/material/z7;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/material/em;->t()Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Landroidx/compose/material/z7;

    .line 7
    return-object p0
.end method

.method private static final e(Lkotlin/jvm/functions/Function1;Landroidx/compose/material/z7;)Landroidx/compose/material/y7;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material/y7;

    .line 3
    invoke-direct {v0, p1, p0}, Landroidx/compose/material/y7;-><init>(Landroidx/compose/material/z7;Lkotlin/jvm/functions/Function1;)V

    .line 6
    return-object v0
.end method


# virtual methods
.method public final c(Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/saveable/d0;
    .locals 2
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/material/z7;",
            "Ljava/lang/Boolean;",
            ">;)",
            "Landroidx/compose/runtime/saveable/d0<",
            "Landroidx/compose/material/y7;",
            "Landroidx/compose/material/z7;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material/w7;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    new-instance v1, Landroidx/compose/material/x7;

    .line 8
    invoke-direct {v1, p1}, Landroidx/compose/material/x7;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 11
    invoke-static {v0, v1}, Landroidx/compose/runtime/saveable/g0;->e(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/saveable/d0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method
