.class public final Landroidx/compose/material3/y30$k$c;
.super Ljava/lang/Object;
.source "TabRow.kt"

# interfaces
.implements Landroidx/compose/material3/x20;
.implements Landroidx/compose/material3/g30;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/y30$k;->d(Landroidx/compose/runtime/h0;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000S\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005*\u0001\u0000\u0008\n\u0018\u00002\u00020\u00012\u00020\u0002JD\u0010\r\u001a\u00020\u0003*\u00020\u00032/\u0010\u000c\u001a+\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\t0\u0008\u0012\u0004\u0012\u00020\n0\u0004\u00a2\u0006\u0002\u0008\u000bH\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eJ#\u0010\u0013\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u001d\u0010\u0017\u001a\u00020\u00162\u000c\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\t0\u0008H\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0018R#\u0010\u001d\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\t0\u00080\u00198\u0006\u00a2\u0006\u000c\n\u0004\u0008\r\u0010\u001a\u001a\u0004\u0008\u001b\u0010\u001c\u00a8\u0006\u001e"
    }
    d2 = {
        "androidx/compose/material3/y30$k$c",
        "Landroidx/compose/material3/x20;",
        "Landroidx/compose/material3/g30;",
        "Landroidx/compose/ui/g0;",
        "Lkotlin/Function4;",
        "Landroidx/compose/ui/layout/h1;",
        "Landroidx/compose/ui/layout/e1;",
        "Landroidx/compose/ui/unit/c;",
        "",
        "Landroidx/compose/material3/f30;",
        "Landroidx/compose/ui/layout/g1;",
        "Lkotlin/ExtensionFunctionType;",
        "measure",
        "a",
        "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function4;)Landroidx/compose/ui/g0;",
        "",
        "selectedTabIndex",
        "",
        "matchContentSize",
        "b",
        "(Landroidx/compose/ui/g0;IZ)Landroidx/compose/ui/g0;",
        "positions",
        "",
        "c",
        "(Ljava/util/List;)V",
        "Landroidx/compose/runtime/e5;",
        "Landroidx/compose/runtime/e5;",
        "f",
        "()Landroidx/compose/runtime/e5;",
        "tabPositions",
        "material3"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final a:Landroidx/compose/runtime/e5;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/e5<",
            "Ljava/util/List<",
            "Landroidx/compose/material3/f30;",
            ">;>;"
        }
    .end annotation
.end field

.field final synthetic b:Landroidx/compose/animation/core/z0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/z0<",
            "Landroidx/compose/ui/unit/i;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroidx/compose/animation/core/z0;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/z0<",
            "Landroidx/compose/ui/unit/i;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/y30$k$c;->b:Landroidx/compose/animation/core/z0;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    sget-object p1, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 8
    const/4 v0, 0x2

    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-static {p1, v1, v0, v1}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 13
    move-result-object p1

    .line 14
    iput-object p1, p0, Landroidx/compose/material3/y30$k$c;->a:Landroidx/compose/runtime/e5;

    .line 16
    return-void
.end method

.method public static synthetic e(Lkotlin/jvm/functions/Function4;Landroidx/compose/material3/y30$k$c;Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;Landroidx/compose/ui/unit/c;)Landroidx/compose/ui/layout/g1;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/material3/y30$k$c;->g(Lkotlin/jvm/functions/Function4;Landroidx/compose/material3/y30$k$c;Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;Landroidx/compose/ui/unit/c;)Landroidx/compose/ui/layout/g1;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final g(Lkotlin/jvm/functions/Function4;Landroidx/compose/material3/y30$k$c;Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;Landroidx/compose/ui/unit/c;)Landroidx/compose/ui/layout/g1;
    .locals 0

    .prologue
    .line 1
    iget-object p1, p1, Landroidx/compose/material3/y30$k$c;->a:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {p1}, Landroidx/compose/runtime/e5;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p0, p2, p3, p4, p1}, Lkotlin/jvm/functions/Function4;->H(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Landroidx/compose/ui/layout/g1;

    .line 13
    return-object p0
.end method


# virtual methods
.method public a(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function4;)Landroidx/compose/ui/g0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/g0;",
            "Lkotlin/jvm/functions/Function4<",
            "-",
            "Landroidx/compose/ui/layout/h1;",
            "-",
            "Landroidx/compose/ui/layout/e1;",
            "-",
            "Landroidx/compose/ui/unit/c;",
            "-",
            "Ljava/util/List<",
            "Landroidx/compose/material3/f30;",
            ">;+",
            "Landroidx/compose/ui/layout/g1;",
            ">;)",
            "Landroidx/compose/ui/g0;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/e40;

    .line 3
    invoke-direct {v0, p2, p0}, Landroidx/compose/material3/e40;-><init>(Lkotlin/jvm/functions/Function4;Landroidx/compose/material3/y30$k$c;)V

    .line 6
    invoke-static {p1, v0}, Landroidx/compose/ui/layout/v0;->a(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;)Landroidx/compose/ui/g0;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public b(Landroidx/compose/ui/g0;IZ)Landroidx/compose/ui/g0;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/t20;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/y30$k$c;->a:Landroidx/compose/runtime/e5;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/y30$k$c;->b:Landroidx/compose/animation/core/z0;

    .line 7
    invoke-direct {v0, v1, p2, p3, v2}, Landroidx/compose/material3/t20;-><init>(Landroidx/compose/runtime/d9;IZLandroidx/compose/animation/core/z0;)V

    .line 10
    invoke-interface {p1, v0}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public c(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/compose/material3/f30;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/y30$k$c;->a:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method public final f()Landroidx/compose/runtime/e5;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/runtime/e5<",
            "Ljava/util/List<",
            "Landroidx/compose/material3/f30;",
            ">;>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/y30$k$c;->a:Landroidx/compose/runtime/e5;

    .line 3
    return-object v0
.end method
