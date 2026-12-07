.class public final Lc0/c2;
.super Ljava/lang/Object;
.source "ProgressIndicatorTokens.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\r\u0008\u00c1\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010\u0006\u001a\u0004\u0008\u0007\u0010\u0008R\u0017\u0010\u000e\u001a\u00020\n8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000b\u0010\u000c\u001a\u0004\u0008\u0005\u0010\rR\u0017\u0010\u0010\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000f\u0010\u0006\u001a\u0004\u0008\u000b\u0010\u0008R\u0017\u0010\u0012\u001a\u00020\n8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0011\u0010\u000c\u001a\u0004\u0008\u000f\u0010\rR\u0017\u0010\u0014\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0013\u0010\u0006\u001a\u0004\u0008\u0011\u0010\u0008R\u0017\u0010\u0016\u001a\u00020\n8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0015\u0010\u000c\u001a\u0004\u0008\u0013\u0010\r\u00a8\u0006\u0017"
    }
    d2 = {
        "Lc0/c2;",
        "",
        "<init>",
        "()V",
        "Lc0/u;",
        "b",
        "Lc0/u;",
        "a",
        "()Lc0/u;",
        "ActiveIndicatorColor",
        "Lc0/j2;",
        "c",
        "Lc0/j2;",
        "()Lc0/j2;",
        "ActiveShape",
        "d",
        "StopColor",
        "e",
        "StopShape",
        "f",
        "TrackColor",
        "g",
        "TrackShape",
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


# static fields
.field public static final a:Lc0/c2;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final b:Lc0/u;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final c:Lc0/j2;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final d:Lc0/u;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final e:Lc0/j2;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final f:Lc0/u;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final g:Lc0/j2;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final h:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lc0/c2;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Lc0/c2;->a:Lc0/c2;

    .line 8
    sget-object v0, Lc0/u;->Primary:Lc0/u;

    .line 10
    sput-object v0, Lc0/c2;->b:Lc0/u;

    .line 12
    sget-object v1, Lc0/j2;->CornerFull:Lc0/j2;

    .line 14
    sput-object v1, Lc0/c2;->c:Lc0/j2;

    .line 16
    sput-object v0, Lc0/c2;->d:Lc0/u;

    .line 18
    sput-object v1, Lc0/c2;->e:Lc0/j2;

    .line 20
    sget-object v0, Lc0/u;->SecondaryContainer:Lc0/u;

    .line 22
    sput-object v0, Lc0/c2;->f:Lc0/u;

    .line 24
    sput-object v1, Lc0/c2;->g:Lc0/j2;

    .line 26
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
.method public final a()Lc0/u;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lc0/c2;->b:Lc0/u;

    .line 3
    return-object v0
.end method

.method public final b()Lc0/j2;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lc0/c2;->c:Lc0/j2;

    .line 3
    return-object v0
.end method

.method public final c()Lc0/u;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lc0/c2;->d:Lc0/u;

    .line 3
    return-object v0
.end method

.method public final d()Lc0/j2;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lc0/c2;->e:Lc0/j2;

    .line 3
    return-object v0
.end method

.method public final e()Lc0/u;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lc0/c2;->f:Lc0/u;

    .line 3
    return-object v0
.end method

.method public final f()Lc0/j2;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lc0/c2;->g:Lc0/j2;

    .line 3
    return-object v0
.end method
