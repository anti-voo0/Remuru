.class public final Landroidx/compose/foundation/text/input/internal/selection/p0;
.super Ljava/lang/Object;
.source "TextPreparedSelection.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/foundation/text/input/internal/selection/p0$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTextPreparedSelection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextPreparedSelection.kt\nandroidx/compose/foundation/text/input/internal/selection/TextPreparedSelectionKt\n+ 2 TransformedTextFieldState.kt\nandroidx/compose/foundation/text/input/internal/TransformedTextFieldStateKt\n*L\n1#1,587:1\n744#2,23:588\n*S KotlinDebug\n*F\n+ 1 TextPreparedSelection.kt\nandroidx/compose/foundation/text/input/internal/selection/TextPreparedSelectionKt\n*L\n492#1:588,23\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0016\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a\'\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0001\u00a2\u0006\u0004\u0008\u0006\u0010\u0007\u00a8\u0006\u0008"
    }
    d2 = {
        "",
        "proposedCursor",
        "cursor",
        "Landroidx/compose/foundation/text/input/internal/n7;",
        "transformedTextFieldState",
        "Landroidx/compose/foundation/text/input/internal/selection/c;",
        "a",
        "(IILandroidx/compose/foundation/text/input/internal/n7;)J",
        "foundation"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nTextPreparedSelection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextPreparedSelection.kt\nandroidx/compose/foundation/text/input/internal/selection/TextPreparedSelectionKt\n+ 2 TransformedTextFieldState.kt\nandroidx/compose/foundation/text/input/internal/TransformedTextFieldStateKt\n*L\n1#1,587:1\n744#2,23:588\n*S KotlinDebug\n*F\n+ 1 TextPreparedSelection.kt\nandroidx/compose/foundation/text/input/internal/selection/TextPreparedSelectionKt\n*L\n492#1:588,23\n*E\n"
    }
.end annotation


# direct methods
.method public static final a(IILandroidx/compose/foundation/text/input/internal/n7;)J
    .locals 6
    .param p2    # Landroidx/compose/foundation/text/input/internal/n7;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    const/4 v0, -0x1

    .line 2
    if-ne p0, v0, :cond_0

    .line 4
    invoke-static {p1}, Landroidx/compose/foundation/text/input/internal/selection/c;->d(I)J

    .line 7
    move-result-wide p0

    .line 8
    return-wide p0

    .line 9
    :cond_0
    const/4 v0, 0x1

    .line 10
    if-le p0, p1, :cond_1

    .line 12
    move p1, v0

    .line 13
    goto :goto_0

    .line 14
    :cond_1
    const/4 p1, 0x0

    .line 15
    :goto_0
    invoke-virtual {p2, p0}, Landroidx/compose/foundation/text/input/internal/n7;->z(I)J

    .line 18
    move-result-wide v1

    .line 19
    invoke-virtual {p2, v1, v2}, Landroidx/compose/foundation/text/input/internal/n7;->D(J)J

    .line 22
    move-result-wide v3

    .line 23
    invoke-static {v1, v2}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 26
    move-result p2

    .line 27
    if-eqz p2, :cond_2

    .line 29
    invoke-static {v3, v4}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 32
    move-result p2

    .line 33
    if-eqz p2, :cond_2

    .line 35
    sget-object p2, Landroidx/compose/foundation/text/input/internal/r3;->Untransformed:Landroidx/compose/foundation/text/input/internal/r3;

    .line 37
    goto :goto_1

    .line 38
    :cond_2
    invoke-static {v1, v2}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 41
    move-result p2

    .line 42
    if-nez p2, :cond_3

    .line 44
    invoke-static {v3, v4}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 47
    move-result p2

    .line 48
    if-nez p2, :cond_3

    .line 50
    sget-object p2, Landroidx/compose/foundation/text/input/internal/r3;->Replacement:Landroidx/compose/foundation/text/input/internal/r3;

    .line 52
    goto :goto_1

    .line 53
    :cond_3
    invoke-static {v1, v2}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 56
    move-result p2

    .line 57
    if-eqz p2, :cond_4

    .line 59
    invoke-static {v3, v4}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 62
    move-result p2

    .line 63
    if-nez p2, :cond_4

    .line 65
    sget-object p2, Landroidx/compose/foundation/text/input/internal/r3;->Insertion:Landroidx/compose/foundation/text/input/internal/r3;

    .line 67
    goto :goto_1

    .line 68
    :cond_4
    sget-object p2, Landroidx/compose/foundation/text/input/internal/r3;->Deletion:Landroidx/compose/foundation/text/input/internal/r3;

    .line 70
    :goto_1
    sget-object v1, Landroidx/compose/foundation/text/input/internal/selection/p0$a;->a:[I

    .line 72
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 75
    move-result p2

    .line 76
    aget p2, v1, p2

    .line 78
    if-eq p2, v0, :cond_c

    .line 80
    const/4 v0, 0x2

    .line 81
    if-eq p2, v0, :cond_b

    .line 83
    const/4 v0, 0x3

    .line 84
    const-wide v1, 0xffffffffL

    .line 89
    const/16 v5, 0x20

    .line 91
    if-eq p2, v0, :cond_9

    .line 93
    const/4 v0, 0x4

    .line 94
    if-ne p2, v0, :cond_8

    .line 96
    if-eqz p1, :cond_6

    .line 98
    shr-long p1, v3, v5

    .line 100
    long-to-int p1, p1

    .line 101
    if-ne p0, p1, :cond_5

    .line 103
    sget-object p1, Landroidx/compose/foundation/text/input/internal/p7;->Start:Landroidx/compose/foundation/text/input/internal/p7;

    .line 105
    invoke-static {p0, p1}, Landroidx/compose/foundation/text/input/internal/selection/c;->e(ILandroidx/compose/foundation/text/input/internal/p7;)J

    .line 108
    move-result-wide p0

    .line 109
    return-wide p0

    .line 110
    :cond_5
    and-long p0, v3, v1

    .line 112
    long-to-int p0, p0

    .line 113
    sget-object p1, Landroidx/compose/foundation/text/input/internal/p7;->End:Landroidx/compose/foundation/text/input/internal/p7;

    .line 115
    invoke-static {p0, p1}, Landroidx/compose/foundation/text/input/internal/selection/c;->e(ILandroidx/compose/foundation/text/input/internal/p7;)J

    .line 118
    move-result-wide p0

    .line 119
    return-wide p0

    .line 120
    :cond_6
    and-long p1, v3, v1

    .line 122
    long-to-int p1, p1

    .line 123
    if-ne p0, p1, :cond_7

    .line 125
    sget-object p1, Landroidx/compose/foundation/text/input/internal/p7;->End:Landroidx/compose/foundation/text/input/internal/p7;

    .line 127
    invoke-static {p0, p1}, Landroidx/compose/foundation/text/input/internal/selection/c;->e(ILandroidx/compose/foundation/text/input/internal/p7;)J

    .line 130
    move-result-wide p0

    .line 131
    return-wide p0

    .line 132
    :cond_7
    shr-long p0, v3, v5

    .line 134
    long-to-int p0, p0

    .line 135
    sget-object p1, Landroidx/compose/foundation/text/input/internal/p7;->Start:Landroidx/compose/foundation/text/input/internal/p7;

    .line 137
    invoke-static {p0, p1}, Landroidx/compose/foundation/text/input/internal/selection/c;->e(ILandroidx/compose/foundation/text/input/internal/p7;)J

    .line 140
    move-result-wide p0

    .line 141
    return-wide p0

    .line 142
    :cond_8
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    .line 144
    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 147
    throw p0

    .line 148
    :cond_9
    if-eqz p1, :cond_a

    .line 150
    and-long p0, v3, v1

    .line 152
    long-to-int p0, p0

    .line 153
    sget-object p1, Landroidx/compose/foundation/text/input/internal/p7;->Start:Landroidx/compose/foundation/text/input/internal/p7;

    .line 155
    invoke-static {p0, p1}, Landroidx/compose/foundation/text/input/internal/selection/c;->e(ILandroidx/compose/foundation/text/input/internal/p7;)J

    .line 158
    move-result-wide p0

    .line 159
    return-wide p0

    .line 160
    :cond_a
    shr-long p0, v3, v5

    .line 162
    long-to-int p0, p0

    .line 163
    sget-object p1, Landroidx/compose/foundation/text/input/internal/p7;->End:Landroidx/compose/foundation/text/input/internal/p7;

    .line 165
    invoke-static {p0, p1}, Landroidx/compose/foundation/text/input/internal/selection/c;->e(ILandroidx/compose/foundation/text/input/internal/p7;)J

    .line 168
    move-result-wide p0

    .line 169
    return-wide p0

    .line 170
    :cond_b
    invoke-static {p0}, Landroidx/compose/foundation/text/input/internal/selection/c;->d(I)J

    .line 173
    move-result-wide p0

    .line 174
    return-wide p0

    .line 175
    :cond_c
    if-eqz p1, :cond_d

    .line 177
    sget-object p1, Landroidx/compose/foundation/text/input/internal/p7;->Start:Landroidx/compose/foundation/text/input/internal/p7;

    .line 179
    goto :goto_2

    .line 180
    :cond_d
    sget-object p1, Landroidx/compose/foundation/text/input/internal/p7;->End:Landroidx/compose/foundation/text/input/internal/p7;

    .line 182
    :goto_2
    invoke-static {p0, p1}, Landroidx/compose/foundation/text/input/internal/selection/c;->e(ILandroidx/compose/foundation/text/input/internal/p7;)J

    .line 185
    move-result-wide p0

    .line 186
    return-wide p0
.end method
