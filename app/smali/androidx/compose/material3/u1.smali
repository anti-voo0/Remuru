.class final Landroidx/compose/material3/u1;
.super Ljava/lang/Object;
.source "AppBarDsl.kt"

# interfaces
.implements Landroidx/compose/material3/r1;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/material3/u1$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAppBarDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppBarDsl.kt\nandroidx/compose/material3/AppBarOverflowStateImpl\n+ 2 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n*L\n1#1,403:1\n78#2:404\n111#2,2:405\n78#2:407\n111#2,2:408\n*S KotlinDebug\n*F\n+ 1 AppBarDsl.kt\nandroidx/compose/material3/AppBarOverflowStateImpl\n*L\n270#1:404\n270#1:405,2\n271#1:407\n271#1:408,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u000b\u0008\u0002\u0018\u0000 \t2\u00020\u0001:\u0001\u0006B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003R+\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048V@VX\u0096\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008\u0006\u0010\u0007\u001a\u0004\u0008\u0006\u0010\u0008\"\u0004\u0008\t\u0010\nR+\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048V@VX\u0096\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008\u000c\u0010\u0007\u001a\u0004\u0008\r\u0010\u0008\"\u0004\u0008\u000c\u0010\n\u00a8\u0006\u000f"
    }
    d2 = {
        "Landroidx/compose/material3/u1;",
        "Landroidx/compose/material3/r1;",
        "<init>",
        "()V",
        "",
        "<set-?>",
        "a",
        "Landroidx/compose/runtime/c5;",
        "()I",
        "c",
        "(I)V",
        "totalItemCount",
        "b",
        "d",
        "visibleItemCount",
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

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nAppBarDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppBarDsl.kt\nandroidx/compose/material3/AppBarOverflowStateImpl\n+ 2 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n*L\n1#1,403:1\n78#2:404\n111#2,2:405\n78#2:407\n111#2,2:408\n*S KotlinDebug\n*F\n+ 1 AppBarDsl.kt\nandroidx/compose/material3/AppBarOverflowStateImpl\n*L\n270#1:404\n270#1:405,2\n271#1:407\n271#1:408,2\n*E\n"
    }
.end annotation


# static fields
.field public static final c:Landroidx/compose/material3/u1$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final d:Landroidx/compose/runtime/saveable/d0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/saveable/d0<",
            "Landroidx/compose/material3/u1;",
            "*>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# instance fields
.field private final a:Landroidx/compose/runtime/c5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/compose/runtime/c5;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/u1$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/material3/u1;->c:Landroidx/compose/material3/u1$a;

    .line 8
    new-instance v0, Landroidx/compose/material3/s1;

    .line 10
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 13
    new-instance v1, Landroidx/compose/material3/t1;

    .line 15
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 18
    invoke-static {v0, v1}, Landroidx/compose/runtime/saveable/g0;->e(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/saveable/d0;

    .line 21
    move-result-object v0

    .line 22
    sput-object v0, Landroidx/compose/material3/u1;->d:Landroidx/compose/runtime/saveable/d0;

    .line 24
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const/4 v0, 0x0

    .line 5
    invoke-static {v0}, Landroidx/compose/runtime/b8;->b(I)Landroidx/compose/runtime/c5;

    .line 8
    move-result-object v1

    .line 9
    iput-object v1, p0, Landroidx/compose/material3/u1;->a:Landroidx/compose/runtime/c5;

    .line 11
    invoke-static {v0}, Landroidx/compose/runtime/b8;->b(I)Landroidx/compose/runtime/c5;

    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Landroidx/compose/material3/u1;->b:Landroidx/compose/runtime/c5;

    .line 17
    return-void
.end method

.method public static synthetic e(Landroidx/compose/runtime/saveable/h0;Landroidx/compose/material3/u1;)Ljava/util/List;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/material3/u1;->g(Landroidx/compose/runtime/saveable/h0;Landroidx/compose/material3/u1;)Ljava/util/List;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic f(Ljava/util/List;)Landroidx/compose/material3/u1;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/material3/u1;->h(Ljava/util/List;)Landroidx/compose/material3/u1;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final g(Landroidx/compose/runtime/saveable/h0;Landroidx/compose/material3/u1;)Ljava/util/List;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p1, Landroidx/compose/material3/u1;->a:Landroidx/compose/runtime/c5;

    .line 3
    invoke-interface {p0}, Landroidx/compose/runtime/b3;->h()I

    .line 6
    move-result p0

    .line 7
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 10
    move-result-object p0

    .line 11
    iget-object p1, p1, Landroidx/compose/material3/u1;->b:Landroidx/compose/runtime/c5;

    .line 13
    invoke-interface {p1}, Landroidx/compose/runtime/b3;->h()I

    .line 16
    move-result p1

    .line 17
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 20
    move-result-object p1

    .line 21
    filled-new-array {p0, p1}, [Ljava/lang/Integer;

    .line 24
    move-result-object p0

    .line 25
    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->Q([Ljava/lang/Object;)Ljava/util/List;

    .line 28
    move-result-object p0

    .line 29
    return-object p0
.end method

.method private static final h(Ljava/util/List;)Landroidx/compose/material3/u1;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/u1;

    .line 3
    invoke-direct {v0}, Landroidx/compose/material3/u1;-><init>()V

    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 10
    move-result-object v1

    .line 11
    check-cast v1, Ljava/lang/Number;

    .line 13
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 16
    move-result v1

    .line 17
    invoke-virtual {v0, v1}, Landroidx/compose/material3/u1;->c(I)V

    .line 20
    const/4 v1, 0x1

    .line 21
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 24
    move-result-object p0

    .line 25
    check-cast p0, Ljava/lang/Number;

    .line 27
    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    .line 30
    move-result p0

    .line 31
    invoke-virtual {v0, p0}, Landroidx/compose/material3/u1;->b(I)V

    .line 34
    return-object v0
.end method

.method public static final synthetic i()Landroidx/compose/runtime/saveable/d0;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/material3/u1;->d:Landroidx/compose/runtime/saveable/d0;

    .line 3
    return-object v0
.end method


# virtual methods
.method public a()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/u1;->a:Landroidx/compose/runtime/c5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/b3;->h()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public b(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/u1;->b:Landroidx/compose/runtime/c5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/c5;->o(I)V

    .line 6
    return-void
.end method

.method public c(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/u1;->a:Landroidx/compose/runtime/c5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/c5;->o(I)V

    .line 6
    return-void
.end method

.method public d()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/u1;->b:Landroidx/compose/runtime/c5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/b3;->h()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method
