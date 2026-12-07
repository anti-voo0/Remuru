.class public final Landroidx/compose/foundation/draganddrop/e;
.super Ljava/lang/Object;
.source "AndroidDragAndDropSource.android.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAndroidDragAndDropSource.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidDragAndDropSource.android.kt\nandroidx/compose/foundation/draganddrop/CacheDrawScopeDragShadowCallback\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,96:1\n1#2:97\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0001\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0015\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\u0008\u000c\u0010\rR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010\u0010\u00a8\u0006\u0012"
    }
    d2 = {
        "Landroidx/compose/foundation/draganddrop/e;",
        "",
        "<init>",
        "()V",
        "Landroidx/compose/ui/graphics/drawscope/f;",
        "drawScope",
        "",
        "f",
        "(Landroidx/compose/ui/graphics/drawscope/f;)V",
        "Landroidx/compose/ui/draw/k;",
        "scope",
        "Landroidx/compose/ui/draw/r;",
        "c",
        "(Landroidx/compose/ui/draw/k;)Landroidx/compose/ui/draw/r;",
        "Landroidx/compose/ui/graphics/layer/c;",
        "a",
        "Landroidx/compose/ui/graphics/layer/c;",
        "graphicsLayer",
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

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nAndroidDragAndDropSource.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidDragAndDropSource.android.kt\nandroidx/compose/foundation/draganddrop/CacheDrawScopeDragShadowCallback\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,96:1\n1#2:97\n*E\n"
    }
.end annotation


# static fields
.field public static final b:I = 0x8


# instance fields
.field private a:Landroidx/compose/ui/graphics/layer/c;
    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static a(Landroidx/compose/ui/graphics/drawscope/c;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/ui/graphics/drawscope/c;->d6()V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method public static synthetic b(Landroidx/compose/foundation/draganddrop/e;Landroidx/compose/ui/graphics/drawscope/c;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/draganddrop/e;->e(Landroidx/compose/foundation/draganddrop/e;Landroidx/compose/ui/graphics/drawscope/c;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final d(Landroidx/compose/ui/graphics/drawscope/c;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/ui/graphics/drawscope/c;->d6()V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method private static final e(Landroidx/compose/foundation/draganddrop/e;Landroidx/compose/ui/graphics/drawscope/c;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/draganddrop/e;->a:Landroidx/compose/ui/graphics/layer/c;

    .line 3
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 6
    invoke-static {p1, p0}, Landroidx/compose/ui/graphics/layer/e;->a(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/layer/c;)V

    .line 9
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    return-object p0
.end method


# virtual methods
.method public final c(Landroidx/compose/ui/draw/k;)Landroidx/compose/ui/draw/r;
    .locals 9
    .param p1    # Landroidx/compose/ui/draw/k;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/draw/k;->G()Landroidx/compose/ui/graphics/layer/c;

    .line 4
    move-result-object v1

    .line 5
    new-instance v6, Landroidx/compose/foundation/draganddrop/c;

    .line 7
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 10
    const/4 v7, 0x7

    .line 11
    const/4 v8, 0x0

    .line 12
    const/4 v2, 0x0

    .line 13
    const/4 v3, 0x0

    .line 14
    const-wide/16 v4, 0x0

    .line 16
    move-object v0, p1

    .line 17
    invoke-static/range {v0 .. v8}, Landroidx/compose/ui/draw/k;->S(Landroidx/compose/ui/draw/k;Landroidx/compose/ui/graphics/layer/c;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/x;JLkotlin/jvm/functions/Function1;ILjava/lang/Object;)V

    .line 20
    iput-object v1, p0, Landroidx/compose/foundation/draganddrop/e;->a:Landroidx/compose/ui/graphics/layer/c;

    .line 22
    new-instance p1, Landroidx/compose/foundation/draganddrop/d;

    .line 24
    invoke-direct {p1, p0}, Landroidx/compose/foundation/draganddrop/d;-><init>(Landroidx/compose/foundation/draganddrop/e;)V

    .line 27
    invoke-virtual {v0, p1}, Landroidx/compose/ui/draw/k;->O(Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/draw/r;

    .line 30
    move-result-object p1

    .line 31
    return-object p1
.end method

.method public final f(Landroidx/compose/ui/graphics/drawscope/f;)V
    .locals 1
    .param p1    # Landroidx/compose/ui/graphics/drawscope/f;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/draganddrop/e;->a:Landroidx/compose/ui/graphics/layer/c;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-static {p1, v0}, Landroidx/compose/ui/graphics/layer/e;->a(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/layer/c;)V

    .line 8
    return-void

    .line 9
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 11
    const-string v0, "No cached drag shadow. Check if the drag source node was rendered first"

    .line 13
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 16
    throw p1
.end method
