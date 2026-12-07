.class public final Lkotlinx/serialization/internal/u0;
.super Lkotlinx/serialization/internal/l2;
.source "InlineClassDescriptor.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nInlineClassDescriptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InlineClassDescriptor.kt\nkotlinx/serialization/internal/InlineClassDescriptor\n+ 2 PluginGeneratedSerialDescriptor.kt\nkotlinx/serialization/internal/PluginGeneratedSerialDescriptorKt\n*L\n1#1,44:1\n111#2,10:45\n*S KotlinDebug\n*F\n+ 1 InlineClassDescriptor.kt\nkotlinx/serialization/internal/InlineClassDescriptor\n*L\n22#1:45,10\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0007\u0008\u0001\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0010\u0005\u001a\u0006\u0012\u0002\u0008\u00030\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u000bH\u0096\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000fR\u001a\u0010\u0012\u001a\u00020\r8\u0016X\u0096D\u00a2\u0006\u000c\n\u0004\u0008\u0010\u0010\u0011\u001a\u0004\u0008\u0012\u0010\u0013\u00a8\u0006\u0014"
    }
    d2 = {
        "Lkotlinx/serialization/internal/u0;",
        "Lkotlinx/serialization/internal/l2;",
        "",
        "name",
        "Lkotlinx/serialization/internal/p0;",
        "generatedSerializer",
        "<init>",
        "(Ljava/lang/String;Lkotlinx/serialization/internal/p0;)V",
        "",
        "hashCode",
        "()I",
        "",
        "other",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "m",
        "Z",
        "isInline",
        "()Z",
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

.annotation build Lkotlin/PublishedApi;
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nInlineClassDescriptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InlineClassDescriptor.kt\nkotlinx/serialization/internal/InlineClassDescriptor\n+ 2 PluginGeneratedSerialDescriptor.kt\nkotlinx/serialization/internal/PluginGeneratedSerialDescriptorKt\n*L\n1#1,44:1\n111#2,10:45\n*S KotlinDebug\n*F\n+ 1 InlineClassDescriptor.kt\nkotlinx/serialization/internal/InlineClassDescriptor\n*L\n22#1:45,10\n*E\n"
    }
.end annotation


# instance fields
.field private final m:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;Lkotlinx/serialization/internal/p0;)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlinx/serialization/internal/p0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lkotlinx/serialization/internal/p0<",
            "*>;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "name"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "generatedSerializer"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const/4 v0, 0x1

    .line 12
    invoke-direct {p0, p1, p2, v0}, Lkotlinx/serialization/internal/l2;-><init>(Ljava/lang/String;Lkotlinx/serialization/internal/p0;I)V

    .line 15
    iput-boolean v0, p0, Lkotlinx/serialization/internal/u0;->m:Z

    .line 17
    return-void
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 5
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    if-ne p0, p1, :cond_0

    .line 3
    goto/16 :goto_1

    .line 5
    :cond_0
    instance-of v0, p1, Lkotlinx/serialization/internal/u0;

    .line 7
    const/4 v1, 0x0

    .line 8
    if-nez v0, :cond_1

    .line 10
    goto/16 :goto_2

    .line 12
    :cond_1
    invoke-virtual {p0}, Lkotlinx/serialization/internal/l2;->h()Ljava/lang/String;

    .line 15
    move-result-object v0

    .line 16
    move-object v2, p1

    .line 17
    check-cast v2, Lkotlinx/serialization/descriptors/f;

    .line 19
    invoke-interface {v2}, Lkotlinx/serialization/descriptors/f;->h()Ljava/lang/String;

    .line 22
    move-result-object v3

    .line 23
    invoke-static {v0, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 26
    move-result v0

    .line 27
    if-nez v0, :cond_2

    .line 29
    goto :goto_2

    .line 30
    :cond_2
    check-cast p1, Lkotlinx/serialization/internal/u0;

    .line 32
    iget-boolean v0, p1, Lkotlinx/serialization/internal/u0;->m:Z

    .line 34
    if-eqz v0, :cond_7

    .line 36
    invoke-virtual {p0}, Lkotlinx/serialization/internal/l2;->t()[Lkotlinx/serialization/descriptors/f;

    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {p1}, Lkotlinx/serialization/internal/l2;->t()[Lkotlinx/serialization/descriptors/f;

    .line 43
    move-result-object p1

    .line 44
    invoke-static {v0, p1}, Ljava/util/Arrays;->equals([Ljava/lang/Object;[Ljava/lang/Object;)Z

    .line 47
    move-result p1

    .line 48
    if-eqz p1, :cond_7

    .line 50
    invoke-virtual {p0}, Lkotlinx/serialization/internal/l2;->e()I

    .line 53
    move-result p1

    .line 54
    invoke-interface {v2}, Lkotlinx/serialization/descriptors/f;->e()I

    .line 57
    move-result v0

    .line 58
    if-eq p1, v0, :cond_3

    .line 60
    goto :goto_2

    .line 61
    :cond_3
    invoke-virtual {p0}, Lkotlinx/serialization/internal/l2;->e()I

    .line 64
    move-result p1

    .line 65
    move v0, v1

    .line 66
    :goto_0
    if-ge v0, p1, :cond_6

    .line 68
    invoke-virtual {p0, v0}, Lkotlinx/serialization/internal/l2;->d(I)Lkotlinx/serialization/descriptors/f;

    .line 71
    move-result-object v3

    .line 72
    invoke-interface {v3}, Lkotlinx/serialization/descriptors/f;->h()Ljava/lang/String;

    .line 75
    move-result-object v3

    .line 76
    invoke-interface {v2, v0}, Lkotlinx/serialization/descriptors/f;->d(I)Lkotlinx/serialization/descriptors/f;

    .line 79
    move-result-object v4

    .line 80
    invoke-interface {v4}, Lkotlinx/serialization/descriptors/f;->h()Ljava/lang/String;

    .line 83
    move-result-object v4

    .line 84
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 87
    move-result v3

    .line 88
    if-nez v3, :cond_4

    .line 90
    goto :goto_2

    .line 91
    :cond_4
    invoke-virtual {p0, v0}, Lkotlinx/serialization/internal/l2;->d(I)Lkotlinx/serialization/descriptors/f;

    .line 94
    move-result-object v3

    .line 95
    invoke-interface {v3}, Lkotlinx/serialization/descriptors/f;->U()Lkotlinx/serialization/descriptors/n;

    .line 98
    move-result-object v3

    .line 99
    invoke-interface {v2, v0}, Lkotlinx/serialization/descriptors/f;->d(I)Lkotlinx/serialization/descriptors/f;

    .line 102
    move-result-object v4

    .line 103
    invoke-interface {v4}, Lkotlinx/serialization/descriptors/f;->U()Lkotlinx/serialization/descriptors/n;

    .line 106
    move-result-object v4

    .line 107
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 110
    move-result v3

    .line 111
    if-nez v3, :cond_5

    .line 113
    goto :goto_2

    .line 114
    :cond_5
    add-int/lit8 v0, v0, 0x1

    .line 116
    goto :goto_0

    .line 117
    :cond_6
    :goto_1
    const/4 p1, 0x1

    .line 118
    return p1

    .line 119
    :cond_7
    :goto_2
    return v1
.end method

.method public hashCode()I
    .locals 1

    .prologue
    .line 1
    invoke-super {p0}, Lkotlinx/serialization/internal/l2;->hashCode()I

    .line 4
    move-result v0

    .line 5
    mul-int/lit8 v0, v0, 0x1f

    .line 7
    return v0
.end method

.method public isInline()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lkotlinx/serialization/internal/u0;->m:Z

    .line 3
    return v0
.end method
