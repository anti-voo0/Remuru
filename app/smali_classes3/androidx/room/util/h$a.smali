.class public final Landroidx/room/util/h$a;
.super Ljava/lang/Object;
.source "FtsTableInfo.android.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/room/util/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\u00082\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007\u00a2\u0006\u0004\u0008\t\u0010\nJ\u001f\u0010\r\u001a\u00020\u00082\u0006\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007\u00a2\u0006\u0004\u0008\r\u0010\u000e\u00a8\u0006\u000f"
    }
    d2 = {
        "Landroidx/room/util/h$a;",
        "",
        "<init>",
        "()V",
        "Lv3/d;",
        "database",
        "",
        "tableName",
        "Landroidx/room/util/h;",
        "b",
        "(Lv3/d;Ljava/lang/String;)Landroidx/room/util/h;",
        "Lu3/c;",
        "connection",
        "a",
        "(Lu3/c;Ljava/lang/String;)Landroidx/room/util/h;",
        "room-runtime"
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


# virtual methods
.method public final a(Lu3/c;Ljava/lang/String;)Landroidx/room/util/h;
    .locals 2
    .param p1    # Lu3/c;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "connection"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "tableName"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-static {p1, p2}, Landroidx/room/util/u;->f(Lu3/c;Ljava/lang/String;)Ljava/util/Set;

    .line 14
    move-result-object v0

    .line 15
    invoke-static {p1, p2}, Landroidx/room/util/u;->g(Lu3/c;Ljava/lang/String;)Ljava/util/Set;

    .line 18
    move-result-object p1

    .line 19
    new-instance v1, Landroidx/room/util/h;

    .line 21
    invoke-direct {v1, p2, v0, p1}, Landroidx/room/util/h;-><init>(Ljava/lang/String;Ljava/util/Set;Ljava/util/Set;)V

    .line 24
    return-object v1
.end method

.method public final b(Lv3/d;Ljava/lang/String;)Landroidx/room/util/h;
    .locals 1
    .param p1    # Lv3/d;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "database"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "tableName"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    new-instance v0, Landroidx/sqlite/driver/d;

    .line 13
    invoke-direct {v0, p1}, Landroidx/sqlite/driver/d;-><init>(Lv3/d;)V

    .line 16
    invoke-virtual {p0, v0, p2}, Landroidx/room/util/h$a;->a(Lu3/c;Ljava/lang/String;)Landroidx/room/util/h;

    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method
