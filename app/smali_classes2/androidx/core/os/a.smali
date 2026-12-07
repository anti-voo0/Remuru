.class public abstract Landroidx/core/os/a;
.super Ljava/lang/Object;
.source "Profiling.kt"


# annotations
.annotation build Landroidx/annotation/x0;
    api = 0x23
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/core/os/a$a;,
        Landroidx/core/os/a$b;,
        Landroidx/core/os/a$c;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u00087\u0018\u0000 \t2\u00020\u0001:\u0003\u0006\t\nB\u0011\u0008\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0006\u0010\u0007\u001a\u0004\u0008\u0006\u0010\u0008\u0082\u0001\u0002\u000b\u000c\u00a8\u0006\r"
    }
    d2 = {
        "Landroidx/core/os/a;",
        "",
        "",
        "value",
        "<init>",
        "(I)V",
        "a",
        "I",
        "()I",
        "b",
        "c",
        "Landroidx/core/os/a$b;",
        "Landroidx/core/os/a$c;",
        "core_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final b:Landroidx/core/os/a$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final c:Landroidx/core/os/a;
    .annotation build Lkotlin/jvm/JvmField;
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final d:Landroidx/core/os/a;
    .annotation build Lkotlin/jvm/JvmField;
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# instance fields
.field private final a:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/core/os/a$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/core/os/a;->b:Landroidx/core/os/a$a;

    .line 8
    new-instance v0, Landroidx/core/os/a$b;

    .line 10
    invoke-direct {v0}, Landroidx/core/os/a$b;-><init>()V

    .line 13
    sput-object v0, Landroidx/core/os/a;->c:Landroidx/core/os/a;

    .line 15
    new-instance v0, Landroidx/core/os/a$c;

    .line 17
    invoke-direct {v0}, Landroidx/core/os/a$c;-><init>()V

    .line 20
    sput-object v0, Landroidx/core/os/a;->d:Landroidx/core/os/a;

    .line 22
    return-void
.end method

.method private constructor <init>(I)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput p1, p0, Landroidx/core/os/a;->a:I

    return-void
.end method

.method public synthetic constructor <init>(ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/core/os/a;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/core/os/a;->a:I

    .line 3
    return v0
.end method
