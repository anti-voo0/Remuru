.class public abstract Landroidx/compose/ui/text/font/y;
.super Ljava/lang/Object;
.source "FontFamily.kt"


# annotations
.annotation build Landroidx/compose/runtime/z2;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/ui/text/font/y$a;,
        Landroidx/compose/ui/text/font/y$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u00087\u0018\u0000 \u000c2\u00020\u0001:\u0002\u000c\u0006B\u0011\u0008\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u001d\u0010\u0003\u001a\u00020\u00028\u0007\u00a2\u0006\u0012\n\u0004\u0008\u0006\u0010\u0007\u0012\u0004\u0008\n\u0010\u000b\u001a\u0004\u0008\u0008\u0010\t\u0082\u0001\u0003\r\u000e\u000f\u00a8\u0006\u0010"
    }
    d2 = {
        "Landroidx/compose/ui/text/font/y;",
        "",
        "",
        "canLoadSynchronously",
        "<init>",
        "(Z)V",
        "a",
        "Z",
        "l",
        "()Z",
        "m",
        "()V",
        "b",
        "Landroidx/compose/ui/text/font/w;",
        "Landroidx/compose/ui/text/font/a1;",
        "Landroidx/compose/ui/text/font/n1;",
        "ui-text"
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
.field public static final b:Landroidx/compose/ui/text/font/y$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final c:I

.field private static final d:Landroidx/compose/ui/text/font/n1;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final e:Landroidx/compose/ui/text/font/z0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final f:Landroidx/compose/ui/text/font/z0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final g:Landroidx/compose/ui/text/font/z0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final h:Landroidx/compose/ui/text/font/z0;
    .annotation build Lqd/l;
    .end annotation
.end field


# instance fields
.field private final a:Z


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/text/font/y$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/ui/text/font/y;->b:Landroidx/compose/ui/text/font/y$a;

    .line 8
    new-instance v0, Landroidx/compose/ui/text/font/p;

    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-direct {v0, v1}, Landroidx/compose/ui/text/font/n1;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 14
    sput-object v0, Landroidx/compose/ui/text/font/y;->d:Landroidx/compose/ui/text/font/n1;

    .line 16
    new-instance v0, Landroidx/compose/ui/text/font/z0;

    .line 18
    const-string v1, "sans-serif"

    .line 20
    const-string v2, "FontFamily.SansSerif"

    .line 22
    invoke-direct {v0, v1, v2}, Landroidx/compose/ui/text/font/z0;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 25
    sput-object v0, Landroidx/compose/ui/text/font/y;->e:Landroidx/compose/ui/text/font/z0;

    .line 27
    new-instance v0, Landroidx/compose/ui/text/font/z0;

    .line 29
    const-string v1, "serif"

    .line 31
    const-string v2, "FontFamily.Serif"

    .line 33
    invoke-direct {v0, v1, v2}, Landroidx/compose/ui/text/font/z0;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 36
    sput-object v0, Landroidx/compose/ui/text/font/y;->f:Landroidx/compose/ui/text/font/z0;

    .line 38
    new-instance v0, Landroidx/compose/ui/text/font/z0;

    .line 40
    const-string v1, "monospace"

    .line 42
    const-string v2, "FontFamily.Monospace"

    .line 44
    invoke-direct {v0, v1, v2}, Landroidx/compose/ui/text/font/z0;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 47
    sput-object v0, Landroidx/compose/ui/text/font/y;->g:Landroidx/compose/ui/text/font/z0;

    .line 49
    new-instance v0, Landroidx/compose/ui/text/font/z0;

    .line 51
    const-string v1, "cursive"

    .line 53
    const-string v2, "FontFamily.Cursive"

    .line 55
    invoke-direct {v0, v1, v2}, Landroidx/compose/ui/text/font/z0;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 58
    sput-object v0, Landroidx/compose/ui/text/font/y;->h:Landroidx/compose/ui/text/font/z0;

    .line 60
    return-void
.end method

.method private constructor <init>(Z)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-boolean p1, p0, Landroidx/compose/ui/text/font/y;->a:Z

    return-void
.end method

.method public synthetic constructor <init>(ZLkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/ui/text/font/y;-><init>(Z)V

    return-void
.end method

.method public static final synthetic b()Landroidx/compose/ui/text/font/z0;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/text/font/y;->h:Landroidx/compose/ui/text/font/z0;

    .line 3
    return-object v0
.end method

.method public static final synthetic c()Landroidx/compose/ui/text/font/n1;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/text/font/y;->d:Landroidx/compose/ui/text/font/n1;

    .line 3
    return-object v0
.end method

.method public static final synthetic e()Landroidx/compose/ui/text/font/z0;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/text/font/y;->g:Landroidx/compose/ui/text/font/z0;

    .line 3
    return-object v0
.end method

.method public static final synthetic i()Landroidx/compose/ui/text/font/z0;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/text/font/y;->e:Landroidx/compose/ui/text/font/z0;

    .line 3
    return-object v0
.end method

.method public static final synthetic j()Landroidx/compose/ui/text/font/z0;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/text/font/y;->f:Landroidx/compose/ui/text/font/z0;

    .line 3
    return-object v0
.end method

.method public static synthetic m()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method


# virtual methods
.method public final l()Z
    .locals 1
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->ERROR:Lkotlin/DeprecationLevel;
        message = "Unused property that has no meaning. Do not use."
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/text/font/y;->a:Z

    .line 3
    return v0
.end method
