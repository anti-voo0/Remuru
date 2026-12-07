.class public interface abstract Lkotlinx/serialization/encoding/d;
.super Ljava/lang/Object;
.source "Decoding.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lkotlinx/serialization/encoding/d$a;,
        Lkotlinx/serialization/encoding/d$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0006\n\u0002\u0010\u0005\n\u0002\u0008\u0002\n\u0002\u0010\u000c\n\u0002\u0008\u0002\n\u0002\u0010\n\n\u0002\u0008\u0004\n\u0002\u0010\t\n\u0002\u0008\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0002\n\u0002\u0010\u0006\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008f\u0018\u0000 32\u00020\u0001:\u00013J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u000f\u0010\u0008\u001a\u00020\u0007H\u0017\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H&\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000cJ\u001f\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\nH&\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\nH&\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\nH&\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\nH&\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u001f\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\nH&\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u001f\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\nH&\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u001f\u0010 \u001a\u00020\u001f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\nH&\u00a2\u0006\u0004\u0008 \u0010!J\u001f\u0010#\u001a\u00020\"2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\nH&\u00a2\u0006\u0004\u0008#\u0010$J\u001f\u0010&\u001a\u00020%2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\nH&\u00a2\u0006\u0004\u0008&\u0010\'J\u001f\u0010)\u001a\u00020(2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\nH&\u00a2\u0006\u0004\u0008)\u0010*JE\u0010/\u001a\u00028\u0000\"\n\u0008\u0000\u0010+*\u0004\u0018\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\n2\u000c\u0010-\u001a\u0008\u0012\u0004\u0012\u00028\u00000,2\n\u0008\u0002\u0010.\u001a\u0004\u0018\u00018\u0000H&\u00a2\u0006\u0004\u0008/\u00100JG\u00101\u001a\u0004\u0018\u00018\u0000\"\u0008\u0008\u0000\u0010+*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\n2\u000e\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000,2\n\u0008\u0002\u0010.\u001a\u0004\u0018\u00018\u0000H\'\u00a2\u0006\u0004\u00081\u00100R\u0014\u00105\u001a\u0002028&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u00083\u00104\u00a8\u00066"
    }
    d2 = {
        "Lkotlinx/serialization/encoding/d;",
        "",
        "Lkotlinx/serialization/descriptors/f;",
        "descriptor",
        "",
        "c",
        "(Lkotlinx/serialization/descriptors/f;)V",
        "",
        "j",
        "()Z",
        "",
        "u",
        "(Lkotlinx/serialization/descriptors/f;)I",
        "t",
        "index",
        "A",
        "(Lkotlinx/serialization/descriptors/f;I)Z",
        "",
        "z",
        "(Lkotlinx/serialization/descriptors/f;I)B",
        "",
        "q",
        "(Lkotlinx/serialization/descriptors/f;I)C",
        "",
        "C",
        "(Lkotlinx/serialization/descriptors/f;I)S",
        "e",
        "(Lkotlinx/serialization/descriptors/f;I)I",
        "",
        "d",
        "(Lkotlinx/serialization/descriptors/f;I)J",
        "",
        "x",
        "(Lkotlinx/serialization/descriptors/f;I)F",
        "",
        "D",
        "(Lkotlinx/serialization/descriptors/f;I)D",
        "",
        "h",
        "(Lkotlinx/serialization/descriptors/f;I)Ljava/lang/String;",
        "Lkotlinx/serialization/encoding/f;",
        "k",
        "(Lkotlinx/serialization/descriptors/f;I)Lkotlinx/serialization/encoding/f;",
        "T",
        "Lkotlinx/serialization/e;",
        "deserializer",
        "previousValue",
        "o",
        "(Lkotlinx/serialization/descriptors/f;ILkotlinx/serialization/e;Ljava/lang/Object;)Ljava/lang/Object;",
        "i",
        "Lkotlinx/serialization/modules/f;",
        "a",
        "()Lkotlinx/serialization/modules/f;",
        "serializersModule",
        "kotlinx-serialization-core"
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
.field public static final a:Lkotlinx/serialization/encoding/d$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final b:I = -0x1

.field public static final c:I = -0x3


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lkotlinx/serialization/encoding/d$a;->a:Lkotlinx/serialization/encoding/d$a;

    .line 3
    sput-object v0, Lkotlinx/serialization/encoding/d;->a:Lkotlinx/serialization/encoding/d$a;

    .line 5
    return-void
.end method


# virtual methods
.method public abstract A(Lkotlinx/serialization/descriptors/f;I)Z
    .param p1    # Lkotlinx/serialization/descriptors/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method

.method public abstract C(Lkotlinx/serialization/descriptors/f;I)S
    .param p1    # Lkotlinx/serialization/descriptors/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method

.method public abstract D(Lkotlinx/serialization/descriptors/f;I)D
    .param p1    # Lkotlinx/serialization/descriptors/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method

.method public abstract a()Lkotlinx/serialization/modules/f;
    .annotation build Lqd/l;
    .end annotation
.end method

.method public abstract c(Lkotlinx/serialization/descriptors/f;)V
    .param p1    # Lkotlinx/serialization/descriptors/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method

.method public abstract d(Lkotlinx/serialization/descriptors/f;I)J
    .param p1    # Lkotlinx/serialization/descriptors/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method

.method public abstract e(Lkotlinx/serialization/descriptors/f;I)I
    .param p1    # Lkotlinx/serialization/descriptors/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method

.method public abstract h(Lkotlinx/serialization/descriptors/f;I)Ljava/lang/String;
    .param p1    # Lkotlinx/serialization/descriptors/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation
.end method

.method public abstract i(Lkotlinx/serialization/descriptors/f;ILkotlinx/serialization/e;Ljava/lang/Object;)Ljava/lang/Object;
    .param p1    # Lkotlinx/serialization/descriptors/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlinx/serialization/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lkotlinx/serialization/descriptors/f;",
            "I",
            "Lkotlinx/serialization/e<",
            "+TT;>;TT;)TT;"
        }
    .end annotation

    .annotation runtime Lkotlinx/serialization/g;
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end method

.method public abstract j()Z
    .annotation runtime Lkotlinx/serialization/g;
    .end annotation
.end method

.method public abstract k(Lkotlinx/serialization/descriptors/f;I)Lkotlinx/serialization/encoding/f;
    .param p1    # Lkotlinx/serialization/descriptors/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation
.end method

.method public abstract o(Lkotlinx/serialization/descriptors/f;ILkotlinx/serialization/e;Ljava/lang/Object;)Ljava/lang/Object;
    .param p1    # Lkotlinx/serialization/descriptors/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlinx/serialization/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lkotlinx/serialization/descriptors/f;",
            "I",
            "Lkotlinx/serialization/e<",
            "+TT;>;TT;)TT;"
        }
    .end annotation
.end method

.method public abstract q(Lkotlinx/serialization/descriptors/f;I)C
    .param p1    # Lkotlinx/serialization/descriptors/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method

.method public abstract t(Lkotlinx/serialization/descriptors/f;)I
    .param p1    # Lkotlinx/serialization/descriptors/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method

.method public abstract u(Lkotlinx/serialization/descriptors/f;)I
    .param p1    # Lkotlinx/serialization/descriptors/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method

.method public abstract x(Lkotlinx/serialization/descriptors/f;I)F
    .param p1    # Lkotlinx/serialization/descriptors/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method

.method public abstract z(Lkotlinx/serialization/descriptors/f;I)B
    .param p1    # Lkotlinx/serialization/descriptors/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method
