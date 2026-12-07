.class final Landroidx/compose/ui/draw/w;
.super Ljava/lang/Object;
.source "DrawModifier.kt"

# interfaces
.implements Landroidx/compose/ui/draw/h;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u00c2\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010\u0006\u001a\u0004\u0008\u0007\u0010\u0008R\u001a\u0010\u000f\u001a\u00020\n8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u000b\u0010\u000c\u001a\u0004\u0008\r\u0010\u000eR\u001a\u0010\u0015\u001a\u00020\u00108\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0011\u0010\u0012\u001a\u0004\u0008\u0013\u0010\u0014\u00a8\u0006\u0016"
    }
    d2 = {
        "Landroidx/compose/ui/draw/w;",
        "Landroidx/compose/ui/draw/h;",
        "<init>",
        "()V",
        "Lo0/n;",
        "b",
        "J",
        "e",
        "()J",
        "size",
        "Landroidx/compose/ui/unit/x;",
        "c",
        "Landroidx/compose/ui/unit/x;",
        "getLayoutDirection",
        "()Landroidx/compose/ui/unit/x;",
        "layoutDirection",
        "Landroidx/compose/ui/unit/e;",
        "d",
        "Landroidx/compose/ui/unit/e;",
        "a",
        "()Landroidx/compose/ui/unit/e;",
        "density",
        "ui"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final a:Landroidx/compose/ui/draw/w;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final b:J

.field private static final c:Landroidx/compose/ui/unit/x;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final d:Landroidx/compose/ui/unit/e;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/draw/w;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/ui/draw/w;->a:Landroidx/compose/ui/draw/w;

    .line 8
    sget-object v0, Lo0/n;->b:Lo0/n$a;

    .line 10
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    invoke-static {}, Lo0/n;->a()J

    .line 16
    move-result-wide v0

    .line 17
    sput-wide v0, Landroidx/compose/ui/draw/w;->b:J

    .line 19
    sget-object v0, Landroidx/compose/ui/unit/x;->Ltr:Landroidx/compose/ui/unit/x;

    .line 21
    sput-object v0, Landroidx/compose/ui/draw/w;->c:Landroidx/compose/ui/unit/x;

    .line 23
    const/high16 v0, 0x3f800000    # 1.0f

    .line 25
    invoke-static {v0, v0}, Landroidx/compose/ui/unit/g;->a(FF)Landroidx/compose/ui/unit/e;

    .line 28
    move-result-object v0

    .line 29
    sput-object v0, Landroidx/compose/ui/draw/w;->d:Landroidx/compose/ui/unit/e;

    .line 31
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
.method public a()Landroidx/compose/ui/unit/e;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/draw/w;->d:Landroidx/compose/ui/unit/e;

    .line 3
    return-object v0
.end method

.method public e()J
    .locals 2

    .prologue
    .line 1
    sget-wide v0, Landroidx/compose/ui/draw/w;->b:J

    .line 3
    return-wide v0
.end method

.method public getLayoutDirection()Landroidx/compose/ui/unit/x;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/draw/w;->c:Landroidx/compose/ui/unit/x;

    .line 3
    return-object v0
.end method
