.class final Landroidx/savedstate/serialization/c;
.super Lkotlinx/serialization/encoding/a;
.source "SavedStateDecoder.android.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u00c2\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008R\u001a\u0010\u000e\u001a\u00020\t8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\n\u0010\u000b\u001a\u0004\u0008\u000c\u0010\r\u00a8\u0006\u000f"
    }
    d2 = {
        "Landroidx/savedstate/serialization/c;",
        "Lkotlinx/serialization/encoding/a;",
        "<init>",
        "()V",
        "Lkotlinx/serialization/descriptors/f;",
        "descriptor",
        "",
        "u",
        "(Lkotlinx/serialization/descriptors/f;)I",
        "Lkotlinx/serialization/modules/f;",
        "e",
        "Lkotlinx/serialization/modules/f;",
        "a",
        "()Lkotlinx/serialization/modules/f;",
        "serializersModule",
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
.field public static final d:Landroidx/savedstate/serialization/c;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final e:Lkotlinx/serialization/modules/f;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/savedstate/serialization/c;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/savedstate/serialization/c;->d:Landroidx/savedstate/serialization/c;

    .line 8
    invoke-static {}, Lkotlinx/serialization/modules/k;->a()Lkotlinx/serialization/modules/f;

    .line 11
    move-result-object v0

    .line 12
    sput-object v0, Landroidx/savedstate/serialization/c;->e:Lkotlinx/serialization/modules/f;

    .line 14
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
.method public a()Lkotlinx/serialization/modules/f;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/savedstate/serialization/c;->e:Lkotlinx/serialization/modules/f;

    .line 3
    return-object v0
.end method

.method public u(Lkotlinx/serialization/descriptors/f;)I
    .locals 1
    .param p1    # Lkotlinx/serialization/descriptors/f;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "descriptor"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const/4 p1, -0x1

    .line 7
    return p1
.end method
