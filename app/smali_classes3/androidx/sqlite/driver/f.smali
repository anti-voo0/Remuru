.class public abstract Landroidx/sqlite/driver/f;
.super Ljava/lang/Object;
.source "SupportSQLiteStatement.android.kt"

# interfaces
.implements Lu3/f;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/sqlite/driver/f$a;,
        Landroidx/sqlite/driver/f$b;,
        Landroidx/sqlite/driver/f$c;,
        Landroidx/sqlite/driver/f$d;,
        Landroidx/sqlite/driver/f$e;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0008\n\u0002\u0010\u000b\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u00080\u0018\u0000 \t2\u00020\u0001:\u0005\u000b\u0017\u000e\t\u0012B\u0019\u0008\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\u0008H\u0004\u00a2\u0006\u0004\u0008\t\u0010\nR\u001a\u0010\u0003\u001a\u00020\u00028\u0004X\u0084\u0004\u00a2\u0006\u000c\n\u0004\u0008\u000b\u0010\u000c\u001a\u0004\u0008\u000b\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00048\u0004X\u0084\u0004\u00a2\u0006\u000c\n\u0004\u0008\u000e\u0010\u000f\u001a\u0004\u0008\u000e\u0010\u0010R\"\u0010\u0014\u001a\u00020\u00118\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0012\u0010\u0013\u001a\u0004\u0008\u0014\u0010\u0015\"\u0004\u0008\u0012\u0010\u0016\u0082\u0001\u0004\u0018\u0019\u001a\u001b\u00a8\u0006\u001c"
    }
    d2 = {
        "Landroidx/sqlite/driver/f;",
        "Lu3/f;",
        "Lv3/d;",
        "db",
        "",
        "sql",
        "<init>",
        "(Lv3/d;Ljava/lang/String;)V",
        "",
        "d",
        "()V",
        "a",
        "Lv3/d;",
        "()Lv3/d;",
        "b",
        "Ljava/lang/String;",
        "()Ljava/lang/String;",
        "",
        "c",
        "Z",
        "isClosed",
        "()Z",
        "(Z)V",
        "e",
        "Landroidx/sqlite/driver/f$b;",
        "Landroidx/sqlite/driver/f$c;",
        "Landroidx/sqlite/driver/f$d;",
        "Landroidx/sqlite/driver/f$e;",
        "sqlite-framework"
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
.field public static final d:Landroidx/sqlite/driver/f$a;
    .annotation build Lqd/l;
    .end annotation
.end field


# instance fields
.field private final a:Lv3/d;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private c:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/sqlite/driver/f$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/sqlite/driver/f;->d:Landroidx/sqlite/driver/f$a;

    .line 8
    return-void
.end method

.method private constructor <init>(Lv3/d;Ljava/lang/String;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Landroidx/sqlite/driver/f;->a:Lv3/d;

    .line 4
    iput-object p2, p0, Landroidx/sqlite/driver/f;->b:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(Lv3/d;Ljava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/sqlite/driver/f;-><init>(Lv3/d;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method protected final a()Lv3/d;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/sqlite/driver/f;->a:Lv3/d;

    .line 3
    return-object v0
.end method

.method protected final b()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/sqlite/driver/f;->b:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method protected final c(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/sqlite/driver/f;->c:Z

    .line 3
    return-void
.end method

.method protected final d()V
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/sqlite/driver/f;->c:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    const/16 v0, 0x15

    .line 8
    const-string v1, "statement is closed"

    .line 10
    invoke-static {v0, v1}, Lu3/b;->b(ILjava/lang/String;)Ljava/lang/Void;

    .line 13
    const/4 v0, 0x0

    .line 14
    throw v0
.end method

.method protected final isClosed()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/sqlite/driver/f;->c:Z

    .line 3
    return v0
.end method
