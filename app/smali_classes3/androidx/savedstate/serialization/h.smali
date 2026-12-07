.class public final Landroidx/savedstate/serialization/h;
.super Ljava/lang/Object;
.source "SavedStateConfiguration.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/savedstate/serialization/h$a;,
        Landroidx/savedstate/serialization/h$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u000e\u0018\u0000 \u00132\u00020\u0001:\u0002\n\u000eB\'\u0008\u0002\u0012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\n\u0010\u000b\u001a\u0004\u0008\u000c\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000e\u0010\u000f\u001a\u0004\u0008\n\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000c\u0010\u0011\u001a\u0004\u0008\u000e\u0010\u0012\u00a8\u0006\u0014"
    }
    d2 = {
        "Landroidx/savedstate/serialization/h;",
        "",
        "Lkotlinx/serialization/modules/f;",
        "serializersModule",
        "",
        "classDiscriminatorMode",
        "",
        "encodeDefaults",
        "<init>",
        "(Lkotlinx/serialization/modules/f;IZ)V",
        "a",
        "Lkotlinx/serialization/modules/f;",
        "c",
        "()Lkotlinx/serialization/modules/f;",
        "b",
        "I",
        "()I",
        "Z",
        "()Z",
        "d",
        "savedstate_release"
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
.field public static final d:Landroidx/savedstate/serialization/h$b;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final e:Landroidx/savedstate/serialization/h;
    .annotation build Lkotlin/jvm/JvmField;
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# instance fields
.field private final a:Lkotlinx/serialization/modules/f;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:I

.field private final c:Z


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .prologue
    .line 1
    new-instance v0, Landroidx/savedstate/serialization/h$b;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/savedstate/serialization/h;->d:Landroidx/savedstate/serialization/h$b;

    .line 8
    new-instance v1, Landroidx/savedstate/serialization/h;

    .line 10
    const/4 v5, 0x7

    .line 11
    const/4 v6, 0x0

    .line 12
    const/4 v2, 0x0

    .line 13
    const/4 v3, 0x0

    .line 14
    const/4 v4, 0x0

    .line 15
    invoke-direct/range {v1 .. v6}, Landroidx/savedstate/serialization/h;-><init>(Lkotlinx/serialization/modules/f;IZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 18
    sput-object v1, Landroidx/savedstate/serialization/h;->e:Landroidx/savedstate/serialization/h;

    .line 20
    return-void
.end method

.method private constructor <init>(Lkotlinx/serialization/modules/f;IZ)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Landroidx/savedstate/serialization/h;->a:Lkotlinx/serialization/modules/f;

    .line 4
    iput p2, p0, Landroidx/savedstate/serialization/h;->b:I

    .line 5
    iput-boolean p3, p0, Landroidx/savedstate/serialization/h;->c:Z

    return-void
.end method

.method synthetic constructor <init>(Lkotlinx/serialization/modules/f;IZILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    and-int/lit8 p5, p4, 0x1

    if-eqz p5, :cond_0

    .line 6
    invoke-static {}, Landroidx/savedstate/serialization/i;->d()Lkotlinx/serialization/modules/f;

    move-result-object p1

    :cond_0
    and-int/lit8 p5, p4, 0x2

    if-eqz p5, :cond_1

    const/4 p2, 0x2

    :cond_1
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_2

    const/4 p3, 0x0

    .line 7
    :cond_2
    invoke-direct {p0, p1, p2, p3}, Landroidx/savedstate/serialization/h;-><init>(Lkotlinx/serialization/modules/f;IZ)V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlinx/serialization/modules/f;IZLkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Landroidx/savedstate/serialization/h;-><init>(Lkotlinx/serialization/modules/f;IZ)V

    return-void
.end method


# virtual methods
.method public final a()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/savedstate/serialization/h;->b:I

    .line 3
    return v0
.end method

.method public final b()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/savedstate/serialization/h;->c:Z

    .line 3
    return v0
.end method

.method public final c()Lkotlinx/serialization/modules/f;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/savedstate/serialization/h;->a:Lkotlinx/serialization/modules/f;

    .line 3
    return-object v0
.end method
