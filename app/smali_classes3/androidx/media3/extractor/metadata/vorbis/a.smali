.class public final Landroidx/media3/extractor/metadata/vorbis/a;
.super Ljava/lang/Object;
.source "VorbisComment.java"

# interfaces
.implements Landroidx/media3/common/g1$a;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    invoke-static {p1}, Lcom/google/common/base/c;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 7
    move-result-object p1

    .line 8
    iput-object p1, p0, Landroidx/media3/extractor/metadata/vorbis/a;->a:Ljava/lang/String;

    .line 10
    iput-object p2, p0, Landroidx/media3/extractor/metadata/vorbis/a;->b:Ljava/lang/String;

    .line 12
    return-void
.end method


# virtual methods
.method public c(Landroidx/media3/common/f1$b;)V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/metadata/vorbis/a;->a:Ljava/lang/String;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    const/16 v1, 0xa

    .line 8
    const/4 v2, -0x1

    .line 9
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 12
    move-result v3

    .line 13
    sparse-switch v3, :sswitch_data_0

    .line 16
    goto/16 :goto_0

    .line 18
    :sswitch_0
    const-string v3, "ARTIST"

    .line 20
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 23
    move-result v0

    .line 24
    if-nez v0, :cond_0

    .line 26
    goto/16 :goto_0

    .line 28
    :cond_0
    const/16 v2, 0x9

    .line 30
    goto/16 :goto_0

    .line 32
    :sswitch_1
    const-string v3, "ALBUMARTIST"

    .line 34
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 37
    move-result v0

    .line 38
    if-nez v0, :cond_1

    .line 40
    goto/16 :goto_0

    .line 42
    :cond_1
    const/16 v2, 0x8

    .line 44
    goto/16 :goto_0

    .line 46
    :sswitch_2
    const-string v3, "DISCNUMBER"

    .line 48
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 51
    move-result v0

    .line 52
    if-nez v0, :cond_2

    .line 54
    goto :goto_0

    .line 55
    :cond_2
    const/4 v2, 0x7

    .line 56
    goto :goto_0

    .line 57
    :sswitch_3
    const-string v3, "DESCRIPTION"

    .line 59
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 62
    move-result v0

    .line 63
    if-nez v0, :cond_3

    .line 65
    goto :goto_0

    .line 66
    :cond_3
    const/4 v2, 0x6

    .line 67
    goto :goto_0

    .line 68
    :sswitch_4
    const-string v3, "TITLE"

    .line 70
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 73
    move-result v0

    .line 74
    if-nez v0, :cond_4

    .line 76
    goto :goto_0

    .line 77
    :cond_4
    const/4 v2, 0x5

    .line 78
    goto :goto_0

    .line 79
    :sswitch_5
    const-string v3, "GENRE"

    .line 81
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 84
    move-result v0

    .line 85
    if-nez v0, :cond_5

    .line 87
    goto :goto_0

    .line 88
    :cond_5
    const/4 v2, 0x4

    .line 89
    goto :goto_0

    .line 90
    :sswitch_6
    const-string v3, "ALBUM"

    .line 92
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 95
    move-result v0

    .line 96
    if-nez v0, :cond_6

    .line 98
    goto :goto_0

    .line 99
    :cond_6
    const/4 v2, 0x3

    .line 100
    goto :goto_0

    .line 101
    :sswitch_7
    const-string v3, "TRACKNUMBER"

    .line 103
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 106
    move-result v0

    .line 107
    if-nez v0, :cond_7

    .line 109
    goto :goto_0

    .line 110
    :cond_7
    const/4 v2, 0x2

    .line 111
    goto :goto_0

    .line 112
    :sswitch_8
    const-string v3, "TOTALDISCS"

    .line 114
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 117
    move-result v0

    .line 118
    if-nez v0, :cond_8

    .line 120
    goto :goto_0

    .line 121
    :cond_8
    const/4 v2, 0x1

    .line 122
    goto :goto_0

    .line 123
    :sswitch_9
    const-string v3, "TOTALTRACKS"

    .line 125
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 128
    move-result v0

    .line 129
    if-nez v0, :cond_9

    .line 131
    goto :goto_0

    .line 132
    :cond_9
    const/4 v2, 0x0

    .line 133
    :goto_0
    packed-switch v2, :pswitch_data_0

    .line 136
    goto :goto_1

    .line 137
    :pswitch_0
    iget-object v0, p0, Landroidx/media3/extractor/metadata/vorbis/a;->b:Ljava/lang/String;

    .line 139
    invoke-virtual {p1, v0}, Landroidx/media3/common/f1$b;->S(Ljava/lang/CharSequence;)Landroidx/media3/common/f1$b;

    .line 142
    return-void

    .line 143
    :pswitch_1
    iget-object v0, p0, Landroidx/media3/extractor/metadata/vorbis/a;->b:Ljava/lang/String;

    .line 145
    invoke-virtual {p1, v0}, Landroidx/media3/common/f1$b;->Q(Ljava/lang/CharSequence;)Landroidx/media3/common/f1$b;

    .line 148
    return-void

    .line 149
    :pswitch_2
    iget-object v0, p0, Landroidx/media3/extractor/metadata/vorbis/a;->b:Ljava/lang/String;

    .line 151
    invoke-static {v0, v1}, Lcom/google/common/primitives/l;->H(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 154
    move-result-object v0

    .line 155
    if-eqz v0, :cond_a

    .line 157
    invoke-virtual {p1, v0}, Landroidx/media3/common/f1$b;->b0(Ljava/lang/Integer;)Landroidx/media3/common/f1$b;

    .line 160
    return-void

    .line 161
    :pswitch_3
    iget-object v0, p0, Landroidx/media3/extractor/metadata/vorbis/a;->b:Ljava/lang/String;

    .line 163
    invoke-virtual {p1, v0}, Landroidx/media3/common/f1$b;->a0(Ljava/lang/CharSequence;)Landroidx/media3/common/f1$b;

    .line 166
    return-void

    .line 167
    :pswitch_4
    iget-object v0, p0, Landroidx/media3/extractor/metadata/vorbis/a;->b:Ljava/lang/String;

    .line 169
    invoke-virtual {p1, v0}, Landroidx/media3/common/f1$b;->u0(Ljava/lang/CharSequence;)Landroidx/media3/common/f1$b;

    .line 172
    return-void

    .line 173
    :pswitch_5
    iget-object v0, p0, Landroidx/media3/extractor/metadata/vorbis/a;->b:Ljava/lang/String;

    .line 175
    invoke-virtual {p1, v0}, Landroidx/media3/common/f1$b;->g0(Ljava/lang/CharSequence;)Landroidx/media3/common/f1$b;

    .line 178
    return-void

    .line 179
    :pswitch_6
    iget-object v0, p0, Landroidx/media3/extractor/metadata/vorbis/a;->b:Ljava/lang/String;

    .line 181
    invoke-virtual {p1, v0}, Landroidx/media3/common/f1$b;->R(Ljava/lang/CharSequence;)Landroidx/media3/common/f1$b;

    .line 184
    return-void

    .line 185
    :pswitch_7
    iget-object v0, p0, Landroidx/media3/extractor/metadata/vorbis/a;->b:Ljava/lang/String;

    .line 187
    invoke-static {v0, v1}, Lcom/google/common/primitives/l;->H(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 190
    move-result-object v0

    .line 191
    if-eqz v0, :cond_a

    .line 193
    invoke-virtual {p1, v0}, Landroidx/media3/common/f1$b;->x0(Ljava/lang/Integer;)Landroidx/media3/common/f1$b;

    .line 196
    return-void

    .line 197
    :pswitch_8
    iget-object v0, p0, Landroidx/media3/extractor/metadata/vorbis/a;->b:Ljava/lang/String;

    .line 199
    invoke-static {v0, v1}, Lcom/google/common/primitives/l;->H(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 202
    move-result-object v0

    .line 203
    if-eqz v0, :cond_a

    .line 205
    invoke-virtual {p1, v0}, Landroidx/media3/common/f1$b;->v0(Ljava/lang/Integer;)Landroidx/media3/common/f1$b;

    .line 208
    return-void

    .line 209
    :pswitch_9
    iget-object v0, p0, Landroidx/media3/extractor/metadata/vorbis/a;->b:Ljava/lang/String;

    .line 211
    invoke-static {v0, v1}, Lcom/google/common/primitives/l;->H(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 214
    move-result-object v0

    .line 215
    if-eqz v0, :cond_a

    .line 217
    invoke-virtual {p1, v0}, Landroidx/media3/common/f1$b;->w0(Ljava/lang/Integer;)Landroidx/media3/common/f1$b;

    .line 220
    :cond_a
    :goto_1
    return-void

    .line 13
    :sswitch_data_0
    .sparse-switch
        -0x7357db54 -> :sswitch_9
        -0xcdfdf46 -> :sswitch_8
        -0x6c103cc -> :sswitch_7
        0x3b7864f -> :sswitch_6
        0x4091163 -> :sswitch_5
        0x4c22a38 -> :sswitch_4
        0x198917dc -> :sswitch_3
        0x3b34911e -> :sswitch_2
        0x681d2256 -> :sswitch_1
        0x7395d347 -> :sswitch_0
    .end sparse-switch

    .line 133
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4
    .param p1    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    const/4 v1, 0x0

    .line 6
    if-eqz p1, :cond_2

    .line 8
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    move-result-object v2

    .line 12
    const-class v3, Landroidx/media3/extractor/metadata/vorbis/a;

    .line 14
    if-eq v3, v2, :cond_1

    .line 16
    goto :goto_0

    .line 17
    :cond_1
    check-cast p1, Landroidx/media3/extractor/metadata/vorbis/a;

    .line 19
    iget-object v2, p0, Landroidx/media3/extractor/metadata/vorbis/a;->a:Ljava/lang/String;

    .line 21
    iget-object v3, p1, Landroidx/media3/extractor/metadata/vorbis/a;->a:Ljava/lang/String;

    .line 23
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 26
    move-result v2

    .line 27
    if-eqz v2, :cond_2

    .line 29
    iget-object v2, p0, Landroidx/media3/extractor/metadata/vorbis/a;->b:Ljava/lang/String;

    .line 31
    iget-object p1, p1, Landroidx/media3/extractor/metadata/vorbis/a;->b:Ljava/lang/String;

    .line 33
    invoke-virtual {v2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 36
    move-result p1

    .line 37
    if-eqz p1, :cond_2

    .line 39
    return v0

    .line 40
    :cond_2
    :goto_0
    return v1
.end method

.method public hashCode()I
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/metadata/vorbis/a;->a:Ljava/lang/String;

    .line 3
    const/16 v1, 0x20f

    .line 5
    const/16 v2, 0x1f

    .line 7
    invoke-static {v0, v1, v2}, Landroidx/compose/foundation/text/modifiers/k0;->a(Ljava/lang/String;II)I

    .line 10
    move-result v0

    .line 11
    iget-object v1, p0, Landroidx/media3/extractor/metadata/vorbis/a;->b:Ljava/lang/String;

    .line 13
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 16
    move-result v1

    .line 17
    add-int/2addr v1, v0

    .line 18
    return v1
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "VC: "

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Landroidx/media3/extractor/metadata/vorbis/a;->a:Ljava/lang/String;

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    const-string v1, "="

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    iget-object v1, p0, Landroidx/media3/extractor/metadata/vorbis/a;->b:Ljava/lang/String;

    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    move-result-object v0

    .line 27
    return-object v0
.end method
